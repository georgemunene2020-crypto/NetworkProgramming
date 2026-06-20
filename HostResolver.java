// File: HostResolver.java
import java.net.*;
import java.util.Scanner;

public class HostResolver {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter domain: ");
        String domain = sc.nextLine();

        try {
            InetAddress[] addresses = InetAddress.getAllByName(domain); // DNS resolution.
            for (InetAddress a : addresses) {
                System.out.println("Host: " + a.getHostName());
                System.out.println("IP: " + a.getHostAddress());
                System.out.println("Type: " + (a instanceof Inet4Address ? "IPv4" : "IPv6"));
            }
        } catch (UnknownHostException e) {
            System.out.println("Host cannot be resolved.");
        }
    }
}