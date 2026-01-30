#  Urna Eletrônica com Java RMI

## Descrição
Projeto de uma urna eletrônica distribuída, desenvolvido em Java RMI, permitindo a
comunicação entre cliente e servidor para o registro e a apuração de votos.

O sistema aplica conceitos de redes e sistemas distribuídos, simulando o funcionamento
básico de uma urna eletrônica.

## Tecnologias Utilizadas
- Java (JDK 21)
- Java RMI
- Programação Cliente-Servidor
- Sistemas Distribuídos

## Objetivos
- Aplicar conceitos de Java RMI
- Implementar comunicação remota entre cliente e servidor
- Simular o processo de votação e apuração de votos
- Projeto com fins acadêmicos (CETEJ33 - Redes)

## Estrutura do Projeto
src
├──local.redes
    ├── Candidato.java
    ├── ClienteUrna.java
    ├── EleicaoInterface.java
    └── ServidorEleicao.java

## Como Executar

1 - Iniciar o serviço: rmiregistry
2 - Executar o servidor: java local.redes.ServidorEleicao
3 - Executar em seguida: java local.redes.ClienteUrna


