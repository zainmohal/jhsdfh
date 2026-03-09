public class Lab {

    private static int counter = 0;
    private static final String ID_PREFIX = "LAB";

    private String id;
    private String universityName;
    private String departmentName;
    private String sectionName;
    private String labName;
    private int totalComputers;
    private int bookedComputers;
    private Date labDate;

    // Default Constructor
    public Lab(){
        this("CUI", "Computer Science", "A", "CuiLab", 30, 0, new Date(1,1,2025));
    }

    // Cnstr 1
    public Lab(String universityName, String departmentName){
        this(universityName, departmentName, "A", "CuiLab", 30, 0, new Date(1,1,2025));
    }

    // Cnstr 2
    public Lab(String universityName, String departmentName, String sectionName){
        this(universityName, departmentName, sectionName, "CuiLab", 30, 0, new Date(1,1,2025));
    }

    // Full Constructor
    public Lab(String universityName, String departmentName, String sectionName,
               String labName, int totalComputers, int bookedComputers, Date labDate){

        counter++;
        this.id = generateID();

        this.universityName = universityName;
        this.departmentName = departmentName;
        this.sectionName = sectionName;
        this.labName = labName;
        this.totalComputers = totalComputers;
        this.bookedComputers = bookedComputers;
        this.labDate = new Date(labDate);
    }

    // Copy Constructor
    public Lab(Lab other){
        counter++;
        this.id = generateID();

        this.universityName = other.universityName;
        this.departmentName = other.departmentName;
        this.sectionName = other.sectionName;
        this.labName = other.labName;
        this.totalComputers = other.totalComputers;
        this.bookedComputers = other.bookedComputers;
        this.labDate = new Date(other.labDate);
    }

    // Generate ID
    private String generateID(){
        return ID_PREFIX + counter;
    }

    public static int getTotalLabs(){
        return counter;
    }

    // Booking computers
    public void bookComputers(int count){
        if(bookedComputers + count <= totalComputers){
            bookedComputers += count;
            System.out.println(count + " computers successfully BOOKED.");
        }
        else{
            System.out.println("Booking failed. Not enough computers available.");
        }
    }

    // Cancel booking
    public void cancelBooking(int count){
        if(count <= bookedComputers){
            bookedComputers -= count;
            System.out.println(count + " computers booking CANCELLED.");
        }
        else{
            System.out.println("Cancellation failed.");
        }
    }

    // Available computers
    public int availableComputers(){
        return totalComputers - bookedComputers;
    }

    // equals
    public boolean equals(Lab other){
        return this.departmentName.equals(other.departmentName) &&
               this.sectionName.equals(other.sectionName) &&
               this.labName.equals(other.labName);
    }


    public String toString(){

        return "\n------------------------------------------\n" +
               "               LAB DETAILS                \n" +
               "------------------------------------------\n" +
               "Lab ID           : " + id + "\n" +
               "University       : " + universityName + "\n" +
               "Department       : " + departmentName + "\n" +
               "Section          : " + sectionName + "\n" +
               "Lab Name         : " + labName + "\n" +
               "Total Computers  : " + totalComputers + "\n" +
               "Booked Computers : " + bookedComputers + "\n" +
               "Available PCs    : " + availableComputers() + "\n" +
               "Scheduled Date   : " + labDate + "\n" +
               "------------------------------------------";
    }
}