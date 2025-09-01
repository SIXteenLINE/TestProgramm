package sftpclient;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class Methods {
    public static void viewAll(Map<String, String> map) {
        if (map.isEmpty()) {
            System.out.println("Пусто");
        } else {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                System.out.println("Домен: "+ entry.getKey() + " -> IP: " + entry.getValue());
            }
        }
    }

    public static void findByDomain(Map<String, String> map, String domain) {
        if (map.containsKey(domain)) {
            System.out.println("Домен: " + domain + " -> IP: " + map.get(domain));
        } else {
            System.out.println("Нету такого IP с таким доменом");
        }
    }

    public static void findByIP(Map<String, String> map, String ip) {
        boolean found = false;

        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue().equals(ip)) {
                System.out.println("IP: " + ip + " -> Домен: " + entry.getKey());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Нету такого домена с таким IP");
        }
    }

    public static boolean addPair(Map<String, String> map, Scanner scanner) {
        String domain;
        String ip;

        System.out.println("<Введите домен:");
        domain = scanner.nextLine();

        if (map.containsKey(domain)) {
            System.out.println("Такой домен уже существует");
            return false;
        }
        System.out.println("Введите IP:");
        ip = scanner.nextLine();

        if (!IpValidator.isValidIpv4(ip)) {
            System.out.println("Неверно введен IP ");
            return false;
        }

        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue().equals(ip)) {
                System.out.println("Такой IP уже существует");
                return false;
            }
        }

        map.put(domain, ip);
        System.out.println("IP и Домен были добавлены ");
        return true;
    }

    public static boolean deletePair(Map<String, String> map, Scanner scanner) {
        String domain;
        String ip;
        int numForChoice;
        System.out.println("Вы хотите удалить по IP или Домену ? \n" + "1) Ip \n" + "2) Домен \n");
        numForChoice = Integer.parseInt(scanner.nextLine());
        if (numForChoice != 1 && numForChoice != 2) {
            System.out.println("Вы ввели некоректное число");
            return false;
        }
        if (numForChoice == 1) {
            System.out.println("Введите IP: ");
            ip = scanner.nextLine();
            if (!IpValidator.isValidIpv4(ip)) {
                System.out.println("Неверно введен IP ");
                return false;
            }

            String keyToRemove = null;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue().equals(ip)) {
                    keyToRemove = entry.getKey();
                    break;
                }
            }
            if (keyToRemove != null) {
                map.remove(keyToRemove);
                System.out.println("Данные удалены");
            } else {
                System.out.println("Такой IP не найден");
                return false;
            }

        } else if (numForChoice == 2) {
            System.out.println("Введите Домен: ");
            domain = scanner.nextLine();
            if (map.containsKey(domain)) {
                map.remove(domain);
                System.out.println("Данные удалены:");
            } else {
                System.out.println("Не найдена пара");
                return false;
            }
        }
        return true;
    }
}
