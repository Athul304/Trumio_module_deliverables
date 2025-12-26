//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
class Student{
    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }


    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}

public class Main {
    public static void main(String[] args) {


//        List <Integer> nums= new ArrayList<>();
//        nums.add(43);
//        nums.add(31);
//        nums.add(72);
//        nums.add(29);
//        Collections.sort(nums,com);
//        System.out.println(nums);
        Comparator<Student> com = new Comparator<Student>(){
            public int compare(Student i, Student j){
                if(i.age>j.age){
                    return 1;
                }
                else{
                    return -1;
                }
            }

        };
        List <Student> names= new ArrayList<>();
        names.add(new Student(21,"Athul"));
        names.add(new Student(42,"Athul"));
        names.add(new Student(18,"Athul"));
        names.add(new Student(40,"Athul"));
//        Collections.sort(nums,com);
        Collections.sort(names,com);
        for (Student s: names){
            System.out.println(s);
        }
    }
}
