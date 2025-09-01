package sftpclient;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, String> map = new TreeMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите адрес сервера:");
        String host = scanner.nextLine();

        System.out.println("Введите порт:");
        int port = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите логин:");
        String user = scanner.nextLine();

        System.out.println("Введите пароль:");
        String password = scanner.nextLine();

        String remotePath = "addresses.txt";
        String localPath = "addresses.txt";

        try {
            SftpService.downloadFile(host, port, user, password, remotePath, localPath);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        map = FileService.loadFile(localPath);

        while (true) {

            System.out.println("Выберите действие:\n" +
                    "1) Показать все\n" +
                    "2) Найти IP по домену\n" +
                    "3) Найти домен по IP\n" +
                    "4) Добавить пару\n" +
                    "5) Удалить по IP или домену\n" +
                    "6) Сохранить и выйти\n");
            String input = scanner.nextLine();
            switch (input) {
                case "1":
                    System.out.println("Выбран пункт 1: показать все");
                    Methods.viewAll(map);
                    break;
                case "2":
                    System.out.println("Выбран пункт 2: найти IP по домену");
                    System.out.println("Введите домен:");
                    String domain = scanner.nextLine();
                    Methods.findByDomain(map, domain);
                    break;
                case "3":
                    System.out.println("Выбран пункт 3: найти домен по IP");
                    System.out.println("Введите IP:");
                    String ip = scanner.nextLine();
                    if (!IpValidator.isValidIpv4(ip)) {
                        System.out.println("Неверный формат IP ");
                        break;
                    }
                    Methods.findByIP(map, ip);
                    break;
                case "4":
                    System.out.println("Выбран пункт 4: добавить пару");
                    Methods.addPair(map, scanner);
                    break;
                case "5":
                    System.out.println("Выбран пункт 5: удалить по IP или домену");
                    Methods.deletePair(map, scanner);
                    break;
                case "6":
                    FileService.saveFile("addresses.txt", map);
                    try {
                        SftpService.uploadFile(host, port, user, password, localPath, remotePath);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Файл сохранён на сервере. Выход...");
                    return;
                default:
                    System.out.println("Неверный ввод, попробуйте снова");
            }
        }
    }
}
