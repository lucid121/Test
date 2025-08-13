//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String Months[] = {"JAN", "FEB", "MAR"};
        String Cities[] = {"JHB",
                "DEN",
                "CTN",
                "PE"};
        String speedkmdisplay[][] = {{"128km", "135km", "139km"},
                {"155km", "129km", "175km"},
                {"129km", "130km", "185km"},
                {"195km", "155km", "221km"}};

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("***********************************");
        System.out.println("SPEEDING FINES REPORT");
        System.out.println("***********************************");

        System.out.printf("%10s", "");
        for (int i = 0; i < Months.length; i++) {
            System.out.printf("%10s", Months[i]);
        }
        System.out.println();


        for (int i = 0; i < Cities.length; i++) {
            System.out.printf("%10s", Cities[i]);
            for (int j = 0; j < speedkmdisplay[i].length; j++) {
                System.out.printf("%10s", speedkmdisplay[i][j]);
            }
            System.out.println();
        }


        System.out.println();
        System.out.println("***********************************" );
        System.out.println("SPEEDING FINES STATISTICS");
        System.out.println("***********************************");
        System.out.println("Maximum speed captured: " + speedkmdisplay[3][2]);
        System.out.println("Maximum speed captured: " + speedkmdisplay[0][0]);
        System.out.println("***********************************");






    }}