import model.TrafficRule;
import service.TrafficRuleService;
import service.ViolationService;
import java.util.List;
import java.util.Scanner;

public class TrafficMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== 🚗 Traffic Violation System ===");

        System.out.print("Enter Vehicle Number: ");
        String vehicleNo = sc.nextLine();

        System.out.print("Enter Owner Name: ");
        String ownerName = sc.nextLine();

        System.out.print("Enter Owner Age: ");
        int ownerAge = sc.nextInt();
        sc.nextLine();

        int totalFine = 0; // 🔥 total fine accumulator
        boolean moreViolations = true;

        while (moreViolations) {

            List<TrafficRule> rules = TrafficRuleService.getAllRules();

            System.out.println("\nSelect Violation:");
            for (TrafficRule r : rules) {
                System.out.println(r.getRuleId() + ". " +
                        r.getRuleName() + " (₹" + r.getFine() + ")");
            }

            System.out.print("Enter Rule ID: ");
            int ruleId = sc.nextInt();
            sc.nextLine();

            int fine = ViolationService.recordViolation(
                    vehicleNo, ownerName, ownerAge, ruleId
            );

            totalFine += fine; // 🔥 ADD to total

            System.out.print("\nAdd another violation? (yes/no): ");
            if (!sc.nextLine().equalsIgnoreCase("yes")) {
                moreViolations = false;
            }
        }

        // 🔥 FINAL SUMMARY
        System.out.println("\n========== CHALLAN SUMMARY ==========");
        System.out.println("Vehicle No : " + vehicleNo);
        System.out.println("Owner Name : " + ownerName);
        System.out.println("Total Fine : ₹" + totalFine);
        System.out.println("=====================================");
        System.out.println("✅ All violations recorded. Thank you!");
    }
}
