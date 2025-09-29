package model;

public class Student{
    private String name;
    private String seat_num;
    private Course_list course;

    public Student(String name, String seat_num, int sem){
        this.name = name;
        this.seat_num = seat_num;
        this.course = new Course_list();
        this.course.semester(sem);
    }

    public String getname(){
        return name;
    }

    public String get_seat_num(){
        return seat_num;
    }

    public void setname(String name){
        this.name = name;
    }

    public void set_seat_num(String seat_num){
        this.seat_num = seat_num;
    }

    public Course_list get_course(){
        return course;
    }

    @Override 
    public String toString(){
        return "STUDENT NAME: " + name + "\nSEAT NUMBER: " + seat_num + "\nCOURSES: \n" + course;
    }
}