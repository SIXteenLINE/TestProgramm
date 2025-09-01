package sftpclient;

public class TestSftp {

    public static void main(String[] args) {
        String host = "localhost";
        int port = 2222;
        String username = "testuser";
        String password = "password";
        String remotePath = "upload/test.txt";
        String localPath = "C:\\Users\\daplu\\Downloads\\test.txt";

        try {
            SftpService.downloadFile(host, port, username, password, remotePath, localPath);
            System.out.println("Файл успешно скачан в: " + localPath);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            SftpService.uploadFile(host, port, username, password,  localPath, remotePath);
            System.out.println("Файл успешно выгружен в: " + remotePath);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

