
import java.util.*;
public class Rectangle_Class {
    int length;
    int breadth;
    Rectangle_Class(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
    }
    public int Area(){
        return length*breadth;
    }
    
    public int perimeter() {
        return 2*(length+breadth);
    }
    

public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();

    Rectangle_Class r=new Rectangle_Class(a,b);
    System.out.println(r.Area());
    System.out.println(r.perimeter());
}}
