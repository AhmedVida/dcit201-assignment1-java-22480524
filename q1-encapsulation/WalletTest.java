// Name: Ahmed Vida | Student ID: 22480524 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0209876543", "5678");
        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 1000, "1234"));
        System.out.println("Withdrawal above balance: " + ama.withdraw(10000, "1234"));
        System.out.println("Withdrawal above daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("PIN changed: " + ama.changePin("1234", "4321"));
        try {
            new MoMoWallet("Invalid", "241234567", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone caught: " + ex.getMessage());
        }
        System.out.println(ama);
        System.out.println(kojo);
    }
}
