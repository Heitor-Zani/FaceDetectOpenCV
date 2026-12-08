# Face Detection com Java e OpenCV

Projeto de detecção facial em imagens desenvolvido em Java utilizando a biblioteca OpenCV e o algoritmo Haar Cascade.

## Sobre o projeto

Este projeto foi desenvolvido como parte das atividades acadêmicas do curso de Ciência da Computação, com o objetivo de aplicar conhecimentos de programação, visão computacional e processamento digital de imagens.

A aplicação realiza a detecção de rostos em imagens, destacando as regiões identificadas por meio de retângulos verdes.

## Funcionalidades

- Leitura e carregamento de imagens.
- Conversão de imagens para escala de cinza.
- Detecção de rostos utilizando Haar Cascade.
- Definição dinâmica do tamanho mínimo de detecção conforme a largura da imagem.
- Identificação visual das faces por meio de retângulos verdes.
- Salvamento da imagem processada.

## Tecnologias utilizadas

- Java 17
- OpenCV 4.9.0
- Maven
- Haar Cascade Classifier

## Estrutura do projeto

```text
FaceDetectOpenCV/
├── src/
│   └── main/
│       └── java/
│           └── FaceDetection.java
├── foto_teste.jpg
├── haarcascade_frontalface_default.xml
├── pom.xml
└── README.md
```

## Como executar

1. Instale o Java JDK 17 ou superior.
2. Instale o Maven.
3. Clone este repositório.
4. Verifique se os arquivos `foto_teste.jpg` e `haarcascade_frontalface_default.xml` estão na raiz do projeto.
5. Abra o terminal na pasta do projeto.
6. Compile e execute a aplicação:

```bash
mvn compile
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass="FaceDetection"
```

Após a execução, a imagem processada será salva como `resultado.jpg` na raiz do projeto.

## Objetivo

Projeto desenvolvido para praticar programação Java, processamento digital de imagens e utilização da biblioteca OpenCV em aplicações de visão computacional.
