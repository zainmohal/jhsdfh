public class LabDemo {

    public static void main(String[] args) {

        Date d1 = new Date(10,5,2025);
        Date d2 = new Date(15,6,2025);

        // Creating objects using different constructors
        Lab lab1 = new Lab();
        Lab lab2 = new Lab("CUI", "Software Engineering");
        Lab lab3 = new Lab("CUI", "Computer Science", "B");

        Lab lab4 = new Lab("CUI", "Computer Science", "C",
                "CuiLab", 40, 10, d1);

        // Copy constructor
        Lab lab5 = new Lab(lab4);

        // Booking
        lab4.bookComputers(5);

        // Cancellation
        lab4.cancelBooking(3);

        // Compare labs
        System.out.println("\nAre Lab4 and Lab5 equal? : " + lab4.equals(lab5));

        // lab details
        System.out.println(lab1);
        System.out.println(lab2);
        System.out.println(lab3);
        System.out.println(lab4);
        System.out.println(lab5);

        // Total labs
        System.out.println("\nTotal Lab Objects Created : " + Lab.getTotalLabs());
    }
}