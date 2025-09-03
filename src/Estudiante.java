public class Estudiante {
    private String nombre;
    private short edad;

    private Curso curso;

    public Estudiante() {
        this.nombre = "";
        this.edad = 0;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public short getEdad() {
        return edad;
    }
    public void setEdad(short edad) {
        this.edad = edad;
    }

    public Curso getCurso() {
        return curso;
    }
    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public void ImprimirEstudiante(){
        System.out.println("Nombre : "+nombre);
        System.out.println("Edad   : "+edad);
        System.out.println("Curso  : "+curso.getNombreCurso());
    }

    public boolean EstudianJuntos(){
        return (this.curso.getNombreCurso().equals(this.curso.getNombreCurso()));
    }
}

