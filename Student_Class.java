public class Student_Class{
    String name;
    int rollno;
    int marks[]=new int[5];
    Student_Class(String n,int r,int[] m){
        name=n;
        rollno=r;
        marks=m;
    }
    public void display(){
        System.out.println("Name:"+name);
        System.out.println("Roll no:" + rollno);
        for(int marksprint:marks){
        System.out.println("Marks:" + marksprint);
    }}
    public void totalMarks(){
        int total=0;
        for(int r:marks){
            total+=r;
        }
        System.out.println("Total Mark:"+total);
    }
    public static void main(String[] args) {
        int marks1[]={1,2,3,4,5};
        Student_Class s1=new Student_Class("Dinesh", 17,marks1);
        int marks2[] = { 10, 20, 30, 40, 50 };
         Student_Class s2 = new Student_Class("Dineshkumar", 18, marks2);
       s1.display();
       s1.totalMarks();
       s2.display();
       s2.totalMarks();
     
   
    }
}