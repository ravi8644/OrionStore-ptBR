# Orion Store — tradução brasileira

Esta é uma versão traduzida para **português brasileiro (pt-BR)** do Orion Store.

## Baixar o APK

O APK está disponível na página de [releases](https://github.com/ravi8644/OrionStore-ptBR/releases). O download recomendado é o [OrionStore-ptBR-v3.5.6-sounds.apk](https://github.com/ravi8644/OrionStore-ptBR/releases/latest/download/OrionStore-ptBR-v3.5.6-sounds.apk).

A versão `3.5.6-ptBR` traduz as telas, configurações, mensagens, busca, destaques, player de música, botões e demais textos do aplicativo. Os efeitos sonoros originais também foram restaurados no APK release.

## Atualização

O pacote Android continua sendo `com.orion.store` e o `versionCode` foi aumentado para esta versão. O Android permite atualização somente quando a nova versão usa a mesma chave criptográfica da instalação existente.

O APK traduzido release publicado anteriormente foi assinado por uma chave temporária do GitHub Actions, que não está disponível para reutilização. Por isso, essa nova versão pode exigir uma desinstalação única. As próximas releases desta linha usarão a chave estável criada para este repositório e poderão ser instaladas por cima.

## Alterações desta tradução

- Tradução das strings Android para português brasileiro.
- Tradução dos textos que estavam diretamente no código Kotlin.
- Inclusão do idioma `pt-BR` na configuração de idiomas.
- Restauração dos 20 efeitos sonoros originais: cliques, navegação, atualização, download, instalação e ações do usuário.
- Compilação em modo release com minificação e redução de recursos.
- Preservação do pacote e das funcionalidades originais.

## Código-fonte

O código-fonte desta tradução está neste [repositório público](https://github.com/ravi8644/OrionStore-ptBR). O projeto original é desenvolvido por [RookieEnough/Orion-Store](https://github.com/RookieEnough/Orion-Store). Esta tradução é uma distribuição comunitária independente.

## Compilação

O projeto usa Kotlin, Jetpack Compose e Android Gradle Plugin. Para gerar o APK release localmente, configure o Android SDK exigido pelo projeto e execute:

```bash
./gradlew :app:assembleRelease
```

O APK será gerado em `app/build/outputs/apk/release/app-release.apk`.

## Licença

Consulte os arquivos de licença e os avisos de terceiros do projeto original.
