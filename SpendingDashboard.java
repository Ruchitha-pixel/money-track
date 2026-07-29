import java.util.HashMap;

public class SpendingDashboard {

    public static void main(String[] args) {

        // Sample transaction data
        String[] merchants = {"Amazon", "Swiggy", "Uber", "Amazon", "Salary"};
        String[] categories = {"Shopping", "Food", "Travel", "Shopping", "Income"};
        String[] months = {"July", "July", "July", "August", "August"};
        double[] amounts = {8500, 650, 320, 1500, 40000};
        String[] types = {"Debit", "Debit", "Debit", "Debit", "Credit"};

        double totalExpense = 0;
        double totalCredit = 0;

        HashMap<String, Double> categoryWise = new HashMap<>();
        HashMap<String, Double> monthlyWise = new HashMap<>();
        HashMap<String, Double> merchantWise = new HashMap<>();

        for (int i = 0; i < amounts.length; i++) {

            if (types[i].equals("Debit")) {
                totalExpense += amounts[i];

                categoryWise.put(
                        categories[i],
                        categoryWise.getOrDefault(categories[i], 0.0) + amounts[i]);

                monthlyWise.put(
                        months[i],
                        monthlyWise.getOrDefault(months[i], 0.0) + amounts[i]);

                merchantWise.put(
                        merchants[i],
                        merchantWise.getOrDefault(merchants[i], 0.0) + amounts[i]);

            } else {
                totalCredit += amounts[i];
            }
        }

        System.out.println("===== Spending Dashboard =====");
        System.out.println("Total Expense : ₹" + totalExpense);
        System.out.println("Total Credit  : ₹" + totalCredit);

        System.out.println("\nCategory-wise Spending:");
        for (String key : categoryWise.keySet()) {
            System.out.println(key + " : ₹" + categoryWise.get(key));
        }

        System.out.println("\nMonthly Spending:");
        for (String key : monthlyWise.keySet()) {
            System.out.println(key + " : ₹" + monthlyWise.get(key));
        }

        System.out.println("\nTop Merchants:");
        for (String key : merchantWise.keySet()) {
            System.out.println(key + " : ₹" + merchantWise.get(key));
        }
    }
}