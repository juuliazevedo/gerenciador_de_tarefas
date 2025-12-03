O projeto consiste em um gerenciador de tarefas no modelo CRUD que permite cadastrar, listar, atualizar e excluir tarefas. Foi desenvolvido na linguagem Java, seguido de estruturas de pacotes organizadas (service,repository,model) e boas práticas de POO. Para a interação, o usuário usa apenas o console, sem a necessidade de instalar aplicativos externos.

O funcionamento é por meio de um menu de operações, o usuário digita o número referente a operação que deseja realizar dentre as opções CRUD e logo após o método é chamado, assim realizando-se a operação escolhida. 

## Como executar
* 1- Abrir o projeto: gerenciadorDeTarefas_crud
* 2- Conferir o SDK: selecionar ou baixar caso não tenha instalado
* 3- Localizar a main: arquivo Main.java dentro da pasta app
* 4- Adicionar as classes do CRUD: localizadas no model, repository e service, e copiá-las dentro da pasta do projeto
* 5- Executar o programa: clicar no Run do arquivo Main.java

## Tecnologias usadas
* Linguagem: Java 25.0.1
* SDK: Oracle OpenJDK 25.0.1
* Bibliotecas:
    * java.util.Scanner = Para entrada de dados do usuário (via console)
    * java.util.ArrayList = Para armazenamento em memória
    * java.time.LocalDate = Para manipulação de datas
* IDE: IntelliJ IDEA (recomendada)
* Git

## Compilação e execução
* Via terminal:
    * Compilar = javac -d out src/main/java/**/*.java
    * Executar = java -cp out main.java.app.Main

## Autora -> Maria Júlia de Lima Azevedo


