# Sorteio de Números

Aplicativo desktop em Java Swing para sortear números de um intervalo sem repetir os resultados. A janela de apresentação pode ocupar uma segunda tela, enquanto a janela de controle permite definir o intervalo, acompanhar os números sorteados, remover um resultado e reiniciar a lista.

## Capturas de tela

![Tela de apresentação aguardando o sorteio](docs/apresentacao.png)

![Janela de controle do Sorteio de Números](docs/controle.png)

## Recursos

- Sorteio animado de números em um intervalo configurável.
- Histórico de resultados, com remoção de números e reinício dos sorteios.
- Seleção de uma imagem própria para a tela de apresentação.
- Preferência da imagem salva no computador e carregada na próxima execução. A imagem permanece fora do repositório.

## Compilar e executar

Use um JDK 17 ou superior e Maven 3.9.

    mvn clean package
    java -jar target/sorteio-de-numeros.jar

Em uma IDE Java com suporte a Maven, importe a pasta pelo pom.xml e execute a classe sorteio.SorteioDeNumeros. O aplicativo usa somente a biblioteca Swing incluída no JDK.

## Usar uma imagem na tela de apresentação

Na janela de controle, clique em Selecionar imagem e escolha um arquivo PNG, JPEG, GIF ou BMP. A imagem aparece na tela de apresentação enquanto ela aguarda o próximo resultado. Usar tela sem imagem retorna à tela inicial neutra.

O caminho da imagem selecionada fica salvo nas preferências do usuário neste computador. Para usar o aplicativo em outro computador, selecione a imagem novamente.

## Licença

O código-fonte é distribuído sob a licença Apache 2.0 (LICENSE).
