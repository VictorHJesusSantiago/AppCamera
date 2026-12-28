# Auditoria de seguranca - AppCamera

Data: 08/12/2026. Revisao de seguranca do app Android, configuracoes de build, CI, recursos, testes e documentacao. O inventario arquivo a arquivo esta em `docs/AUDIT_FILE_COVERAGE.tsv`.

## Resultado

Nao foram encontrados problemas CRITICAL ou HIGH conhecidos em aberto nos 33 arquivos de primeira parte revisados nesta passagem. As correcoes de permissao, URI MediaStore, grants temporarios, limpeza em cancelamento e bloqueio de capturas concorrentes descritas em `CLAUDE.md` foram conferidas no codigo. A captura continua delegada ao app de camera do dispositivo; o AppCamera declara apenas `WRITE_EXTERNAL_STORAGE` com limite ate API 28 e nao declara permissao de rede.

Corrigida uma afirmacao de privacidade excessiva nos READMEs em ingles, espanhol e portugues: o AppCamera nao tem cliente de rede, mas nao controla a sincronizacao feita pelo app externo de camera, galeria, Android ou servicos de backup. A documentacao agora explicita esse limite.

## Riscos restantes

1. **MEDIUM - midia publica.** Fotos e videos sao gravados em colecoes publicas do MediaStore para aparecer na galeria. Outros apps com acesso a midia podem ler esses arquivos.
2. **MEDIUM - sincronizacao externa.** A camera delegada, a galeria ou o sistema pode sincronizar a midia segundo as configuracoes e a conta do dispositivo; o AppCamera nao controla isso.
3. **MEDIUM - publicacao durante a captura.** As linhas do MediaStore nao usam `IS_PENDING`; um arquivo parcial pode ficar visivel enquanto a camera externa grava. Validar o comportamento antes de alterar, pois a escrita e delegada.
4. **MEDIUM - permissao legada.** A negacao de `WRITE_EXTERNAL_STORAGE` em API 24-28 recebe uma mensagem generica e nao diferencia negacao permanente.
5. **MEDIUM - resultado externo.** A Activity confia em `RESULT_OK` e nao verifica se a URI foi preenchida com conteudo legivel e nao vazio. A integracao depende de apps de camera de fabricantes distintos.
6. **MEDIUM - cadeia de build.** `gradle-wrapper.properties` fixa Gradle 8.10.2 via HTTPS, e o CI valida o wrapper JAR; nao ha `distributionSha256Sum` para a distribuicao baixada. O CI tambem nao executa auditoria automatizada de vulnerabilidades de dependencias.
7. **LOW - cobertura de comportamento.** Os testes atuais sao smoke tests; nao exercitam grants, cancelamento, falha de lancamento nem as variacoes dos apps externos.
8. **LOW - interface e estado.** A pre-visualizacao anterior nao e restaurada apos rotacao; textos da Activity estao fixos em portugues; minificacao R8 esta desativada.

## Verificacoes

- 15 arquivos XML passaram pelo parser XML local.
- `git -c core.whitespace=cr-at-eol diff --check` passou; Git emitiu somente avisos de normalizacao LF/CRLF.
- O workflow `.github/workflows/ci.yml` valida o Gradle Wrapper, executa `testDebugUnitTest` e `lintDebug` em JDK 17.
- Build, testes Android e lint nao foram executados nesta passagem: o caminho `sdk.dir` de `local.properties` nao existe neste ambiente. CI hospedado e auditoria de vulnerabilidades de dependencias nao foram executados.

## Cobertura do inventario local

O indice registra 54 caminhos atuais, incluindo este relatorio e a propria linha de autoexclusao: 31 leitura completa, 3 varreduras estaticas integrais dos READMEs e 19 entradas somente por metadados para cache local, arquivos binarios e `local.properties` ignorado. O hash do indice e mantido no inventario global `AUDIT_FILE_INVENTORY.tsv.gz` e no resumo do workspace.
