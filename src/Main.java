import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();

        Candidate candidate = new Candidate(name,
              percentage,
              backlogs,
              graduationYear
        );

        Job job = new Job(
            "Infosys",
            "Java Developer",
            65.0,
            0,
            2026
        );

        boolean percentagePass = 
        candidate.getPercentage()>= job.getMinimumPercentage();
        boolean backlogsPass = 
        candidate.getBacklogs() <= job.getMaximumBacklogs();
        boolean yearPass = 
        candidate.getGraduationYear() == job.getRequiredGraduationYear();
        boolean eligible = percentagePass && backlogsPass && yearPass;

         System.out.println("===================================");
         System.out.println("PLACEMENT ELIGIBILITY RESULT");
         System.out.println("===================================");

         System.out.println();
        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        System.out.println();


         String res="";
         res= percentagePass ? "Pass" : "Fail";
         System.out.println("Percentage         : " + percentagePass);

           System.out.println("Backlogs            : " +
            (backlogsPass ? "Pass" : "Fail"));

        System.out.println("Graduation Year    : " +
            (yearPass ? "Pass" : "Fail"));

        System.out.println("========================================");

        System.out.println("Final Result   : " +
            (eligible ? "Eligible" : "Not Eligible"));

        sc.close();

    }
}