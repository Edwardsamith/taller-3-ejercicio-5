public class Curso {
    private String nombreCurso;
    private short creditosCurso;

    public Curso(){
        this.nombreCurso = "";
        this.creditosCurso = 0;
    }

    public String getNombreCurso(){
        return nombreCurso;
    }
    public void setNombreCurso(String nombreCurso){
        this.nombreCurso = nombreCurso;
    }

    public short getCreditosCurso(){
        return creditosCurso;
    }
    public void setCreditosCurso(short creditosCurso){
        this.creditosCurso = creditosCurso;
    }

}
