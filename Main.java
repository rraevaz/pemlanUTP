import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GymSystem gymSystem = new GymSystem();

        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split(" ");
            String perintah = parts[0];

            if (perintah.equals("ADD")) {
                gymSystem.addMember(parts[1], parts[2], parts[3]);
            } else if (perintah.equals("TOPUP")) {
                gymSystem.topUp(parts[1], Integer.parseInt(parts[2]));
            } else if (perintah.equals("BUY")) {
                gymSystem.buy(parts[1], parts[2], Integer.parseInt(parts[3]));
            } else if (perintah.equals("CHECK")) {
                gymSystem.check(parts[1]);
            } else if (perintah.equals("COUNT")) {
                System.out.println("Total member: " + gymSystem.count());
            }
        }

        sc.close();
    }
}