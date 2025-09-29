package model;

import java.util.Arrays;

public class Student_list {
    private Student[] std_list;
    private int size;

    public Student_list(){
        std_list = new Student[4];
        size = 0;
    }
    
    private void inc_capacity(){
        if (size>= std_list.length){
            std_list = Arrays.copyOf(std_list, std_list.length * 2);
        }
    }

    public void add_std(Student... std) {
        for (Student s : std) {
            inc_capacity();
            std_list[size++] = s;
        }
    }

    public String remove_std(String seat_num) {
        for (int i = 0; i < size; i++) {
            if (std_list[i].get_seat_num().equals(seat_num)) {
                for(int j =i ; j<size; j++){
                    std_list[j] = std_list[j+1];
                }
                std_list[--size] = null;
                return "Student is successfully removed";
            }
        }
        return "Student not found";
    }

    public Student search_std(String seat_num){
        for(int i=0; i<size; i++){
            if(std_list[i].get_seat_num().equals(seat_num))
            return std_list[i];
        }
        return null;
    }

    public Student update_std(String seat_num, String new_name){
        Student s = search_std(seat_num);
        if(s != null){
            s.setname(new_name);
            return s;
        }
        return null;
    }

    public boolean replace_std(String seat_num, Student new_std){
        for(int i=0 ; i <size; i++){
            if(std_list[i].get_seat_num().equals(seat_num)){
                std_list[i] = new_std;
                return true;
            }
        }
        return false;
    }

     public void sortByName() {
       for (int i = 0; i < size - 1; i++)
            for (int j = 0; j < size - i - 1; j++)
                if (std_list[j].getname().compareToIgnoreCase(std_list[j + 1].getname()) > 0) {
                    Student tmp = std_list[j];
                    std_list[j] = std_list[j + 1];
                    std_list[j + 1] = tmp;
                }
    }

    public void sortBySeatNum() {
        for (int i = 0; i < size - 1; i++)
            for (int j = 0; j < size - i - 1; j++)
                if (std_list[j].get_seat_num().compareToIgnoreCase(std_list[j + 1].get_seat_num()) > 0) {
                    Student tmp = std_list[j];
                    std_list[j] = std_list[j + 1];
                    std_list[j + 1] = tmp;
                }
    }


    @Override
    public String toString() {
        String result = "";
        for (int i=0; i<size; i++) {
            result += std_list[i] + "\n";
        }
        return result;
    }
}
