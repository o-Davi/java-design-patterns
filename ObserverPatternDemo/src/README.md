# Sistema de Notícias - Observer, Factory e Singleton

## Descrição do Projeto
Este projeto é uma implementação completa de padrões de projeto em Java, demonstrando:

- **Observer**: Usuários se inscrevem e recebem notificações automaticamente quando uma notícia é publicada.
- **Factory**: Criação de notícias através de uma fábrica, permitindo fácil expansão de tipos de notícias.
- **Singleton**: Garantia de que exista apenas uma instância do sistema de notícias.

O sistema permite adicionar/remover usuários, publicar notícias de diferentes categorias (Tecnologia, Esportes, Entretenimento) e ver todos os usuários recebendo notificações em tempo real.

---

## Como Executar

1. Abra o projeto no IntelliJ IDEA.
2. Compile o projeto (`Build > Build Project`).
3. Execute a classe `Main`.
4. Interaja pelo console usando as opções do menu.

---
## Diagrama UML 
```mermaid
classDiagram
    class Observer {
        <<interface>>
        +update(News news)
    }

    class User {
        -String name
        +User(String name)
        +update(News news)
        +getName() String
    }

    class News {
        -String title
        -String category
        +getTitle() String
        +getCategory() String
    }

    class NewsFactory {
        +createNews(String title, String category) News
    }

    class NewsSubject {
        -List~Observer~ observers
        -static NewsSubject instance
        +getInstance() NewsSubject
        +subscribe(Observer observer)
        +unsubscribe(Observer observer)
        +addNews(News news)
        +notifyObservers(News news)
    }

    Observer <|.. User
    NewsSubject --> Observer : notifica
    NewsSubject --> News
    NewsFactory --> News
```
---


## Funcionalidades

- Adicionar e remover usuários.
- Publicar notícias em diferentes categorias.
- Usuários recebem notificações automaticamente.
- Expansível com novas categorias de notícias ou tipos de notificações.
- Uso combinado de padrões de projeto para demonstrar boas práticas de design.

---

## Tecnologias Utilizadas

- Java 17
- IntelliJ IDEA
