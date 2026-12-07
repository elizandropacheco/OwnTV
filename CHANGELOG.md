# Alterações

## Não lançado — atualização de dependências (07/12/2026)

- Gradle 9.9.3, Android Gradle Plugin 9.5.3 com Kotlin integrado, Kotlin 2.5.0 e JDK 27 no CI; R8 e Lint passam a ser os embutidos no AGP.
- `compileSdk` 37.2, `targetSdk` 37 e `minSdk` 34 (Android TV 14, o hardware validado). Permissão `ACCESS_LOCAL_NETWORK` pedida ao iniciar o SSH e ao abrir as câmeras, com degradação se negada. Voltar das páginas nativas migrado para o `OnBackPressedDispatcher` do AndroidX (Android 16 não chama mais `onBackPressed()`).
- Compose BOM 2026.12.00, TV Material 1.1.0, Media3 1.11.1, DataStore 1.3.0, kotlinx.serialization 1.13.0, MINA SSHD 2.20.1 e demais AndroidX nas versões estáveis atuais.
- Correções de alerta publicado em dependências transitivas (Guava, Bouncy Castle, Commons Lang, HttpClient, jose4j, JDOM), inclusive no runtime do APK.
- webOS: `acorn` 8.19.0; código continua ES5 para o Node 0.12 das TVs. Formatadores google-java-format 2.0.0 e ktfmt 0.65.1.
- Sem nova versão de APK ou IPK publicada.

## webOS 0.2.1 — 2026-10-27

- Catálogo real da LG por pareamento local, com chave isolada no serviço privado.
- Seleção e remoção de favoritos, ordenação por controle, ícones nativos e lista vazia suportada.
- Nove apps por página e quatro favoritos por grupo na Home, com foco e paginação.
- Migração das preferências antigas e documentação de pareamento e segurança.
- Home físico permanece LG; a API de launcher padrão não existe no firmware das seis TVs testadas.


## Documentação — 27/10/2026

- Estado consolidado, matriz Android/LG, índice dos guias e critérios de conclusão das pendências.
- Home físico LG e ausência de seleção completa de favoritos destacados nos READMEs.
- Registro complementar da reprodução nas seis TVs e distinção entre recursos atuais e limpeza histórica dos logos.
- Sem alteração dos binários Android 0.2.4/webOS 0.2.0.

## webOS 0.2.0 — 27/10/2026 (experimental)

- Notícias RSS por temas com manchetes rotativas, fonte, data, paginação e cache.
- Sugestões públicas de canais YouTube configuráveis: quatro cards, metadados compactos e abertura no app YouTube.
- Câmeras com ponte privada autenticada, seis prévias JPEG por página, vídeo HLS principal/leve e controles próprios.
- Player fora da transformação da interface, evitando vídeo preto na saída nativa LG; gradientes ajustados à altura dos cards.
- Configurações de conteúdo em três colunas, navegação entre favoritos e sugestões e tratamento de indisponibilidade.
- Serviço ES5 incluído no IPK, limites de rede/cache, testes de parsers e autorização da ponte, guias de instalação e privacidade.
- Android permanece na versão 0.2.4. Home LG, root e SSH permanente não fazem parte desta versão.


## 0.2.4 Android / 0.1.1 webOS — 2026-10-27

- Android: botão Entradas no rodapé abre o seletor existente da TV.
- webOS: rotação automática de fundos a cada minuto e abertura com logo acima de todas as camadas.
- webOS: transparência real dos cards, bordas independentes e seletor HDMI 1–3/Central LG acessível na Home.
- Piloto webOS 0.1.1: composição baseada no Android, quinze fundos Full HD, menus, cards, foco estável, cores, identidade e ordenação de favoritos.
- Build IPK separado e testes de preferências; corrigido carregamento de recursos locais no Chromium 53.
- Navegador e opções de URL retirados do escopo a pedido do usuário; câmeras, notícias, sugestões e substituição da Home permanecem pendentes no webOS.

- Documentação LG: conta Developer, erro de região Brasil/EUA, ativação, CLI/SSH, expiração e diagnóstico.
- Hardware, instalação do piloto e navegação verificados nas seis LG 43LM631C0SB; root, Home e SSH permanente não foram implementados.
- README em português/inglês atualizado e manutenção da documentação incluída no fluxo de contribuição.

## 0.2.3

- Código em árvore aberta, com mapa de responsabilidades e instruções completas de build, assinatura e publicação.
- Scripts que compilam, executam lint, conferem manifesto/assinatura e entregam APK, SHA-256 e metadados em `releases/<versão>/`.
- Originais editáveis de logos retirados da distribuição; identidade visual mantida com imagens renderizadas.
- Histórico público reiniciado para não conservar commits que distribuíam originais; a antiga entrega 0.2.2 é substituída.
- Orientações de contribuição corrigidas para pacote, SDK mínimo e releases do OwnTV.

## 0.2.2

- Favoritos coloridos por padrão, estilo monocromático opcional e ordem configurável.
- Navegação: menu → favoritos; favoritos → Câmeras → PS5 → menu ao subir.
- Recomendações reais do YouTube em primeiro, quatro sugestões completas e metadados compactos.
- Identidade configurável, abertura animada e prévia nas configurações.
- Notícias em duas linhas, foco revisado e câmeras com preenchimento padrão.
- Home físico verificado na TCL Android TV 14; release, lint e SSH/SFTP validados na instalação de referência.

## 0.2.1

- Base OwnTV sobre Couchy Launcher, com Home aberta, personalização, jogos/HDMI, câmeras, wallpapers e SSH/SFTP.

As entradas históricas documentam a evolução sem preservar os originais ou commits removidos.

### Revisão de segurança da entrega

- HTTP claro bloqueado; validação TLS preservada e comentários herdados corrigidos.
- Limites de autenticação, conexões, sessões e canais SSH; peers públicos rejeitados.
- Downloads de fotos limitados, HTTPS, gravação atômica e remoção de metadados de captura/localização sem recompressão.
- Wrapper Gradle oficial e checksum da distribuição fixado.
- Configurações reais de câmeras, credenciais, backups e capturas privadas excluídos da distribuição.
