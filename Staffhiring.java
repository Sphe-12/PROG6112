public class Staffhiring extends Staff {

    public Staffhiring(int staffNumber, String staffLocation) {
        super(staffNumber, staffLocation);
    }

    @Override
    public String getStaffHiringProcess() {
        if (staffNumber < 20) {
            return "YES";
        } else {
            return "NO";
        }
    }

    public void printStaffHiring() {
        System.out.println("\nSTAFF HIRING REPORT");
        System.out.println("LOCATION: " + getStaffLocation());
        System.out.println("STAFF NUMBER: " + getStaffNumber());
        System.out.println("HIRE STAFF: " + getStaffHiringProcess());
    }
}
