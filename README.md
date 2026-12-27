# Akin Raven B++ — projeto de extensão

Projeto auxiliar para Minecraft Java 1.8.9 / Forge. A intenção é preservar o Raven B++ original e desenvolver recursos visuais independentes, começando por um contador de FPS.

## Estado
- [x] Estrutura inicial do repositório
- [x] Overlay de FPS (cliente)
- [ ] Integração testada com o JAR Raven B++ fornecido
- [ ] Menu de configuração integrado ao menu original

## Importante
O arquivo recebido é um JAR compilado, com classes `.class`, Mixin e coremod (`FMLCorePlugin` / `MixinTweaker`). Ele não contém o projeto-fonte Java completo. Portanto, este repositório é um módulo auxiliar inicial, não uma reconstrução nem uma edição já integrada do Raven B++.

Não substitua o JAR original ainda. Faça backup e teste primeiro em uma instância separada do Forge 1.8.9.

## Compilar
Este projeto usa ForgeGradle 2.1 e Java 8. Abra com Gradle compatível com Forge 1.8.9 e execute `gradlew build` (ou `gradle build`). O JAR gerado fica em `build/libs/`.

## Instalação para teste
Copie o JAR compilado para a pasta `mods` de uma instância de teste com Forge 1.8.9. Não misture com outros clientes/mods até verificar compatibilidade.
