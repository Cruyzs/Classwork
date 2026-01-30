public class Student {
    private String name;
    private int gradeLevel;
    private String school;

    public Student(String a,int b,String c) {
        String name = a;
        int gradelevel = b;
        String school = c;
    }
    public Student(String a, int b){
        String name = a;
        int gradelevel = b;

        String school = "unknown";

    }
    public String studentInfo() {
        return name+" is in grade "+gradeLevel+" and goes to "+school;
    }
}
