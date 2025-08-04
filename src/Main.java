import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee e=new Employee();
//        e.setEmployeeName("Sunil");
//        e.setEmployeeAddress("Mumbai");
//        e.setEmployeeDesignation("Backend Dev");
//        e.setEmployeeDOB("03/11/2003");
//        e.setEmployeeSalary(200);
//
//        System.out.println(e);

        int i=10;
        switch(i)
        {
            case 5:
                System.out.println("Five");
                break;

            case 10:
                System.out.println("Ten");
                break;

            case 15:
                System.out.println("Fifteen");
                break;

        }
        e.printEmployee(1);


    }
}