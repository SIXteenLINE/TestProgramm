package sftpclient;

public class IpValidator {
    public static boolean isValidIpv4(String ip) {
        String regex = "^(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])(\\.(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])){3}$";
        return ip.matches(regex);
    }
}
