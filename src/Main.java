//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    String[] brands = {"NIKE", "ADIDAS", "REEBOK"};
    String[] quarters = {"Q1", "Q2", "Q3", "Q4"};
    int[][] quarterlySales = {{100, 150, 70}, {88, 92, 103}, {75, 45, 90}, {65, 95, 175}};


    int[] totals = new int[brands.length];
    double[] averages = new double[brands.length];
    int[] minimums = new int[brands.length];
    int[] maximums = new int[brands.length];


    for (int brandName = 0; brandName < brands.length; brandName++) {
        minimums[brandName] = quarterlySales[0][brandName];
        maximums[brandName] = quarterlySales[0][brandName];

        for (int quarterYear= 0; quarterYear < quarters.length; quarterYear++) {
            int activeSales = quarterlySales[quarterYear][brandName];


            totals[brandName] +=  activeSales;
            if (activeSales < minimums[brandName]) {
                minimums[brandName] = activeSales;
            }

            if (activeSales> maximums[brandName]) {
                maximums[brandName] = activeSales;
            }
        }
        averages[brandName] = (double) totals[brandName] / quarters.length;
    }


    System.out.println("ULTIMATE SHOE SALES");
    System.out.println("------------------------------------------------------------------");
    System.out.printf("%-15s %-15s %-15s %-15s%n", "QUARTER", "NIKE", "ADIDAS", "REEBOK");
    System.out.println("------------------------------------------------------------------");


    for (int i = 0; i < quarters.length; i++) {
        System.out.printf("%-15s ", quarters[i]);
        for (int j = 0; j < brands.length; j++) {
            System.out.printf("%-15d ", quarterlySales[i][j]);
        }
        System.out.println();
    }

    System.out.println("------------------------------------------------------------------");


    System.out.printf("%-15s ", "TOTAL:");
    for (int total : totals) {
        System.out.printf("%-15d ", total);
    }
    System.out.println();


    System.out.printf("%-15s ", "AVERAGE:");
    for (double avg : averages) {
        System.out.printf("%-15.1f ", avg);
    }
    System.out.println();


    System.out.printf("%-15s ", "MIN:");
    for (int min : minimums) {
        System.out.printf("%-15d ", min);
    }
    System.out.println();


    System.out.printf("%-15s ", "MAX:");
    for (int max : maximums) {
        System.out.printf("%-15d ", max);
    }
    System.out.println();

    System.out.println("------------------------------------------------------------------");
}