# Observer Pattern Demo

## Descrição do Projeto
Este projeto é uma implementação didática do **padrão de projeto Observer** em Java. O sistema simula um serviço de notícias, no qual diferentes usuários podem se inscrever para receber notificações sempre que uma nova notícia é publicada.

O objetivo é demonstrar como o Observer Pattern permite que objetos (observadores) sejam notificados automaticamente quando o estado de outro objeto (sujeito) muda, promovendo baixo acoplamento e maior flexibilidade no código.

---

## Estrutura do Projeto

``` 
ObserverPatternDemo/
└─ src/
└─ main/
└─ java/
└─ com/
└─ example/
├─ Main.java
├─ NewsSubject.java
├─ Observer.java
└─ User.java
README.md
```

- **Observer.java**: Interface que define o método `update` que será chamado para notificar os observadores.
- **NewsSubject.java**: Classe que mantém a lista de observadores e notifica todos quando uma nova notícia é adicionada.
- **User.java**: Implementação da interface Observer, representando os usuários que recebem notificações.
- **Main.java**: Classe principal para executar o projeto e testar a funcionalidade.

---

## Como Executar

1. Abra o projeto no IntelliJ IDEA.
2. Compile o projeto (`Build > Build Project`).
3. Execute a classe `Main`.
4. Observe o console exibindo as notificações para cada usuário inscrito quando uma nova notícia é publicada.

---



