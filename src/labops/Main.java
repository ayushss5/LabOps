package labops;

public class Main {
    public static void main(String[]args){
        Equipment e1 = new Equipment(101,"Transformer","Electrical");
        Equipment e2 = new Equipment(155,"Hydraulic Press", "Mechanical");
        Equipment e3 = new Equipment(178,"Concrete Mixer","Civil");
        LabUser l1 = new LabUser(7069,"Ayush","CSE DATA SCIENCE");
        LabUser l2 = new LabUser(7065,"Priyanshu","CSE DATA SCIENCE");
        l1.displayDetails();
        l2.displayDetails();
        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
        System.out.println(Equipment.getTotal());
        System.out.println(e1.getName());
        e1.setName("PowerTranformer");
        e1.setCat("Mechanical");
        e1.displayDetails();
        System.out.println(l1.getID());
        System.out.println(l1.getName());
        System.out.println(l1.getDepartment());
        l1.setName("Cristiano");
        l1.displayDetails();

        Student s1 = new Student(7069,"Ayush","DS",3);
        System.out.println(s1.getID());
        System.out.println(s1.getDepartment());
        System.out.println(s1.getName());
        System.out.println(s1.getSemester());
        s1.displayDetails();
        s1.setName("Rahul");
        s1.setSemester(4);
        System.out.println(s1.getName());
        System.out.println(s1.getSemester());
        LabAssistant la1 = new LabAssistant(700,"Mbappe", "DS","Data Science");
        la1.displayDetails();
        System.out.println(la1.getAssignedLab());
        s1.setSemester(9);
        System.out.println(s1.getSemester());


        Equipment e10 = new Equipment(50, "Transformer", "Mechanical");
        Equipment e11 = new Equipment(-5,"Transformer", "Electrical");
        e11.displayDetails();
        e10.displayDetails();


    }

}
