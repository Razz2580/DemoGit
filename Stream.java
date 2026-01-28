import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Stream {

    public static void main(String[] args) {

        Function<String,String> fun=x->x.substring(0,3);
        Function<List<Student>,List<Student>> statsWithPri= li->{
            List<Student> result= new ArrayList<>();
            for( Student st:li){
                if(fun.apply(st.getName()).equalsIgnoreCase("pri")) {
                    result.add(st);
                }
            }
            return result;
        };

        Student s1= new Student(1,"Priya");
        Student s2= new Student(3,"Priyanshu");
        Student s3= new Student(2,"Piyush");

        List<Student> stu=Arrays.asList(s1,s2,s3);

      List<Student> filteredSt= statsWithPri.apply(stu);
        System.out.println(filteredSt);

       }
    }

