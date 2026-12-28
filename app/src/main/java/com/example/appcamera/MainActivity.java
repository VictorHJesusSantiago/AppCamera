package com.example.appcamera;

import android.Manifest;
import android.content.ClipData;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    private static final String STATE_PHOTO_URI = "photo_uri";
    private static final String STATE_VIDEO_URI = "video_uri";
    private static final String STATE_PENDING_PHOTO = "pending_photo";
    private static final String STATE_CAPTURE_IN_PROGRESS = "capture_in_progress";

    private ImageView imageView;
    private VideoView videoView;
    private Uri photoUri;
    private Uri videoUri;
    private boolean pendingPhoto = true;
    private boolean captureInProgress;
    private MaterialButton photoButton;
    private MaterialButton videoButton;

    private ActivityResultLauncher<String[]> permissionLauncher;
    private ActivityResultLauncher<Intent> photoCaptureLauncher;
    private ActivityResultLauncher<Intent> videoCaptureLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        applySystemBarInsets();

        if (savedInstanceState != null) {
            String savedPhotoUri = savedInstanceState.getString(STATE_PHOTO_URI);
            String savedVideoUri = savedInstanceState.getString(STATE_VIDEO_URI);
            photoUri = savedPhotoUri == null ? null : Uri.parse(savedPhotoUri);
            videoUri = savedVideoUri == null ? null : Uri.parse(savedVideoUri);
            pendingPhoto = savedInstanceState.getBoolean(STATE_PENDING_PHOTO, true);
            captureInProgress = savedInstanceState.getBoolean(STATE_CAPTURE_IN_PROGRESS, false);
        }

        permissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(), this::onPermissionsResult);
        photoCaptureLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(), result -> onCaptureResult(result, true));
        videoCaptureLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(), result -> onCaptureResult(result, false));

        imageView = findViewById(R.id.imageView);
        videoView = findViewById(R.id.videoView);
        photoButton = findViewById(R.id.btnCapturePhoto);
        videoButton = findViewById(R.id.btnRecordVideo);
        setCaptureControlsEnabled(!captureInProgress);

        photoButton.setOnClickListener(view -> checkPermissionsAndOpen(true));
        videoButton.setOnClickListener(view -> checkPermissionsAndOpen(false));
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        if (photoUri != null) outState.putString(STATE_PHOTO_URI, photoUri.toString());
        if (videoUri != null) outState.putString(STATE_VIDEO_URI, videoUri.toString());
        outState.putBoolean(STATE_PENDING_PHOTO, pendingPhoto);
        outState.putBoolean(STATE_CAPTURE_IN_PROGRESS, captureInProgress);
        super.onSaveInstanceState(outState);
    }

    private void applySystemBarInsets() {
        View root = findViewById(R.id.main);
        int left = root.getPaddingLeft();
        int top = root.getPaddingTop();
        int right = root.getPaddingRight();
        int bottom = root.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(left + bars.left, top + bars.top, right + bars.right, bottom + bars.bottom);
            return windowInsets;
        });
    }

    private void checkPermissionsAndOpen(boolean isPhoto) {
        if (captureInProgress) return;

        captureInProgress = true;
        setCaptureControlsEnabled(false);
        pendingPhoto = isPhoto;
        List<String> required = new ArrayList<>();
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            required.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }

        List<String> missing = new ArrayList<>();
        for (String permission : required) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                missing.add(permission);
            }
        }
        if (missing.isEmpty()) {
            launchPendingCapture();
        } else {
            permissionLauncher.launch(missing.toArray(new String[0]));
        }
    }

    private void onPermissionsResult(Map<String, Boolean> results) {
        for (Boolean granted : results.values()) {
            if (!Boolean.TRUE.equals(granted)) {
                finishCapture();
                Toast.makeText(this, "Permissão negada", Toast.LENGTH_LONG).show();
                return;
            }
        }
        launchPendingCapture();
    }

    private void launchPendingCapture() {
        if (pendingPhoto) capturePhoto();
        else captureVideo();
    }

    private Uri createOutputUri(boolean isPhoto) {
        String extension = isPhoto ? ".jpg" : ".mp4";
        String name = "AppCamera_" + System.currentTimeMillis() + extension;
        ContentValues values = new ContentValues();
        values.put(MediaStore.MediaColumns.MIME_TYPE, isPhoto ? "image/jpeg" : "video/mp4");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            values.put(MediaStore.MediaColumns.DISPLAY_NAME, name);
            String directory = isPhoto ? Environment.DIRECTORY_PICTURES : Environment.DIRECTORY_MOVIES;
            values.put(MediaStore.MediaColumns.RELATIVE_PATH, directory + "/AppCamera");
        } else {
            values.put(MediaStore.MediaColumns.TITLE, name);
        }

        Uri collection = isPhoto
                ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI
                : MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        return getContentResolver().insert(collection, values);
    }

    private void capturePhoto() {
        photoUri = createOutputUri(true);
        launchCaptureIntent(true, photoUri);
    }

    private void captureVideo() {
        videoUri = createOutputUri(false);
        launchCaptureIntent(false, videoUri);
    }

    private void launchCaptureIntent(boolean isPhoto, Uri outputUri) {
        if (outputUri == null) {
            finishCapture();
            Toast.makeText(this, "Não foi possível criar o arquivo de mídia", Toast.LENGTH_LONG).show();
            return;
        }

        Intent intent = new Intent(isPhoto ? MediaStore.ACTION_IMAGE_CAPTURE : MediaStore.ACTION_VIDEO_CAPTURE);
        intent.putExtra(MediaStore.EXTRA_OUTPUT, outputUri);
        intent.setClipData(ClipData.newUri(getContentResolver(), "capture-output", outputUri));
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
        if (!isPhoto) {
            intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1);
            intent.putExtra(MediaStore.EXTRA_DURATION_LIMIT, 60);
        }

        try {
            if (isPhoto) photoCaptureLauncher.launch(intent);
            else videoCaptureLauncher.launch(intent);
        } catch (SecurityException | android.content.ActivityNotFoundException exception) {
            deleteOutputUri(outputUri);
            clearOutputUri(isPhoto);
            finishCapture();
            Toast.makeText(this, "Nenhum aplicativo de câmera disponível", Toast.LENGTH_LONG).show();
        }
    }

    private void onCaptureResult(ActivityResult result, boolean isPhoto) {
        Uri outputUri = isPhoto ? photoUri : videoUri;
        finishCapture();
        if (result.getResultCode() != RESULT_OK || outputUri == null) {
            deleteOutputUri(outputUri);
            clearOutputUri(isPhoto);
            return;
        }

        if (isPhoto) {
            videoView.setVisibility(View.GONE);
            imageView.setVisibility(View.VISIBLE);
            imageView.setImageURI(outputUri);
            Toast.makeText(this, "Foto salva!", Toast.LENGTH_SHORT).show();
        } else {
            imageView.setVisibility(View.GONE);
            videoView.setVisibility(View.VISIBLE);
            videoView.setVideoURI(outputUri);
            videoView.start();
            Toast.makeText(this, "Vídeo salvo!", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteOutputUri(Uri uri) {
        if (uri != null) getContentResolver().delete(uri, null, null);
    }

    private void clearOutputUri(boolean isPhoto) {
        if (isPhoto) photoUri = null;
        else videoUri = null;
    }

    private void finishCapture() {
        captureInProgress = false;
        setCaptureControlsEnabled(true);
    }

    private void setCaptureControlsEnabled(boolean enabled) {
        if (photoButton != null) photoButton.setEnabled(enabled);
        if (videoButton != null) videoButton.setEnabled(enabled);
    }
}
