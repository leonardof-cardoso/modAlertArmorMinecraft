# Set Mod para Minecraft 1.8.9

Mod que permite trocar rapidamente entre diferentes sets de armadura e itens usando teclas de atalho (F1-F5).

## Instalação

1. Baixe o arquivo `.jar` compilado
2. Coloque na pasta `mods` do seu Minecraft
3. Certifique-se de ter o Forge 1.8.9 instalado

## Como Usar

- **F1**: Equipa Set 1
- **F2**: Equipa Set 2
- **F3**: Equipa Set 3
- **F4**: Equipa Set 4
- **F5**: Equipa Set 5

Os sets podem ser configurados editando o arquivo `KeyInputHandler.java`

## Compilando

Utilize Gradle para compilar:

```
gradlew build
```

O arquivo `.jar` gerado estará em `build/libs/`

## Customização

Para adicionar seus próprios sets, edite o método `equipSet()` em `KeyInputHandler.java` e defina quais itens cada F-key deve equipar.
