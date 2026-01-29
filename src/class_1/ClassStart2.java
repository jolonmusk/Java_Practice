package class_1;

public class ClassStart2 {
    static void main() {

        String[] Students = {"학생1", "학생2", "학생3"};
        int[] studentsAges = {15, 16, 17};
        int[] studentGrades = {70, 80, 90};

        for(int i = 0; i < Students.length; i++){
            System.out.println("이름:" + Students[i] + " 나이:" + studentsAges[i] + " 성적:" + studentGrades[i] );
        }

    }
}
