package main.java.com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NewsSubject newsSubject = NewsSubject.getInstance();

        while (true) {
            System.out.println("\n--- Sistema de Notícias ---");
            System.out.println("1 - Adicionar usuário");
            System.out.println("2 - Remover usuário");
            System.out.println("3 - Publicar notícia");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            int option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    System.out.print("Nome do usuário: ");
                    String name = scanner.nextLine();
                    User user = new User(name);
                    newsSubject.subscribe(user);
                    System.out.println("Usuário " + name + " adicionado!");
                    break;

                case 2:
                    System.out.print("Nome do usuário para remover: ");
                    String removeName = scanner.nextLine();
                    newsSubject.unsubscribeIfExists(removeName);
                    break;

                case 3:
                    System.out.print("Título da notícia: ");
                    String title = scanner.nextLine();
                    System.out.print("Categoria (Tecnologia/Esportes/Entretenimento): ");
                    String category = scanner.nextLine();
                    News news = NewsFactory.createNews(title, category);
                    newsSubject.addNews(news);
                    break;

                case 4:
                    System.out.println("Encerrando sistema...");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
