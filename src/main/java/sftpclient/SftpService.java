package sftpclient;

import com.jcraft.jsch.*;

public class SftpService {

    public static void downloadFile(String host, int port, String username, String password, String remotePath, String localPath) throws Exception {
        JSch jsch = new JSch();
        Session session = null;
        Channel channel = null;
        ChannelSftp sftp = null;

        try {
            session = jsch.getSession(username, host, port);
            session.setPassword(password);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();
            channel = session.openChannel("sftp");
            channel.connect();
            sftp = (ChannelSftp) channel;
            sftp.get(remotePath, localPath);
        } catch (JSchException e) {
            System.out.println("Ошибка подключения (логин/пароль/хост недоступен) " + e.getMessage());
        } catch (SftpException e) {
            System.out.println("Ошибка при скачивании (файл не найден или нет прав) " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Неизвестная ошибка " + e.getMessage());
        } finally {
            if (sftp != null) {
                sftp.disconnect();
            }
            if (channel != null) {
                channel.disconnect();
            }
            if (session != null) {
                session.disconnect();
            }
        }
    }

    public static void uploadFile(String host, int port, String username, String password, String remotePath, String localPath) throws Exception {
        JSch jsch = new JSch();
        Session session = null;
        Channel channel = null;
        ChannelSftp sftp = null;

        try {
            session = jsch.getSession(username, host, port);
            session.setPassword(password);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();
            channel = session.openChannel("sftp");
            channel.connect();
            sftp = (ChannelSftp) channel;
            sftp.put(remotePath, localPath);
        } catch (JSchException e) {
            System.out.println("Ошибка подключения (логин/пароль/хост недоступен) " + e.getMessage());
        } catch (SftpException e) {
            System.out.println("Ошибка при загрузке (файл не найден или нет прав) " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Неизвестная ошибка " + e.getMessage());
        } finally {
            if (sftp != null) {
                sftp.disconnect();
            }
            if (channel != null) {
                channel.disconnect();
            }
            if (session != null) {
                session.disconnect();
            }
        }
    }
}
