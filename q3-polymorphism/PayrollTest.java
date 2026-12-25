// Name: Ahmed Vida | Student ID: 22480524 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "E001", 5000.0),
            new HourlyEmployee("Kojo Asare", "E002", 25.0, 170.0),
            new CommissionEmployee("Efua Boateng", "E003", 3000.0, 20000.0, 0.05),
            new Intern("Yaw Owusu", "E004")
        };
        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (Ama): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom 15%% bonus (Ama): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15.0));
    }
}
