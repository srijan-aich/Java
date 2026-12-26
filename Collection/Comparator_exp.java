import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Students { // implements Comparable<Students> (other way to sort the list of students)
    String name;
    int age;

    public Students(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String toString(){
        return "Name: " + name + ", Age: " + age;
    }

    //public int compareTo(Students that){
    //    if(this.age > that.age) // compares the ages of the students
    //        return 1;  // returns 1 if the age of this is greater than that of that
    //    else 
    //        return -1; // returns -1 if the age of this is less than
    //}
}

public class Comparator_exp{
    public static void main(String args[]){

        Comparator<Students> com  = new Comparator<Students>()
        {
            public int compare(Students a, Students b)
            {
                if(a.age > b.age) // compares the ages of the students
                    return 1;  // returns 1 if the age of a is greater than that of b
                else 
                    return -1; // returns -1 if the age of a is less than that of b
            }
        };

        //Comparator<Students> com  = ( a, b) -> i.age > b.age? 1 : -1; // using lambda expression to compare the ages of the students

         

        List<Students> students = new ArrayList<>();
        students.add(new Students("Alice", 20));
        students.add(new Students("Bob", 22));
        students.add(new Students("Charlie", 19));
        students.add(new Students("David", 21));

        Collections.sort(students, com); // sorts the list using the custom comparator

        //Collections.sort(students); // sorts the list using the compareTo method of the Students class

        for(Students s : students){
            System.out.println(s); // prints the sorted list of students
        }

    }
}