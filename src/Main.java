import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();

        Curso curso1 = new Curso();
        Estudiante estudiante1 = new Estudiante();

        System.out.printf("Digite el nombre del estudiante : ");
        estudiante1.setNombre(sc.nextLine());
        System.out.printf("Digite el edad del estudiante   : ");
        estudiante1.setEdad(sc.nextShort());
        sc.nextLine();
        System.out.printf("Digite el curso del estudiante  : ");
        curso1.setNombreCurso(sc.nextLine());
        System.out.println();


        Curso curso2 = new Curso();
        Estudiante estudiante2 = new Estudiante();

        System.out.printf("Digite el nombre del estudiante : ");
        estudiante1.setNombre(sc.nextLine());
        System.out.printf("Digite el edad del estudiante   : ");
        estudiante1.setEdad(sc.nextShort());
        sc.nextLine();
        System.out.printf("Digite el curso del estudiante  : ");
        curso2.setNombreCurso(sc.nextLine());
        System.out.println();

        estudiante1.ImprimirEstudiante();
        estudiante1.setCurso(curso2);
        estudiante2.ImprimirEstudiante();
        estudiante2.setCurso(curso2);

        if(estudiante1.getCurso().equals(curso1.getNombreCurso())){}

    }
}