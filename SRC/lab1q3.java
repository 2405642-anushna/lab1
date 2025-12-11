public class lab1q3 {
    public static void main(String[] args) {

        int dayno = 3;

        switch (dayno) {
            case 1:
                System.out.println("Week Day: Sunday");
                break;
            case 2:
                System.out.println("Week Day: Monday");
                break;
            case 3:
                System.out.println("Week Day: Tuesday");
                break;
            case 4:
                System.out.println("Week Day: Wednesday");
                break;
            case 5:
                System.out.println("Week Day: Thursday");
                break;
            case 6:
                System.out.println("Week Day: Friday");
                break;
            case 7:
                System.out.println("Week Day: Saturday");
                break;
            default:
                System.out.println("Invalid day number");
        }
    }
}
