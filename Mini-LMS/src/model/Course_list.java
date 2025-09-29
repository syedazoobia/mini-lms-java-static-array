package model;

import java.util.Arrays;

public class Course_list {
    String[] course_Name;
    String[] course_code;

    public void semester(int sem) {
        switch (sem) {

            case 1 -> {

                this.course_Name = new String[] { "PF", "PHYSICS", "CALCULUS", "ICT", "ENGLISH", "ISLAMIAT" };
                this.course_code = new String[] { "CS-111", "CS-112", "CS-113", "CS-114", "CS-115", "CS-116" };
            }

            case 2 -> {

                this.course_Name = new String[] { "OOPS", "DLD", "LINEAR ALGEBRA", "DS", "PST", "COMMUNICATION" };
                this.course_code = new String[] { "cCS-117", "CS-118", "CS-119", "CS-120", "CS-121", "CS-122" };
            }

            default -> {
                course_Name = new String[0];
                course_code = new String[0];
            }

        }
    }

    @Override
    public String toString(){
        return "COURSE NAME: " + Arrays.toString(course_Name) + "\nCOURSE CODE: " + Arrays.toString(course_code) + "\n";
    }

}
