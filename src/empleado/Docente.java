package empleado;

public class Docente extends Empleado{
	String curso;
	int grado;
	
	public Docente() {
		super ();
		this.curso = "";
		this.grado = 0;
	}
	 public Docente(int no, String nombre, int edad, double salario, String curso, int grado) {
		 super(no,nombre,edad,salario);
		 this.curso = curso;
		 this.grado = grado;
	 }
	 
	 public String getCurso() {
		 return curso;
	 }
	 public int getGrado() {
		 return grado;
	 }
	 public void setCurso(String curso) {
		 this.curso = curso;
	 }
	 public void setGrado(int grado) {
		 this.grado = grado;
	 }
	 public void clases() {
		 System.out.println("El docente  " + getnombre() + " esta dando clases en el curso de  "+ getCurso()+ " en el grado de "+ getGrado() );
	 }

}
