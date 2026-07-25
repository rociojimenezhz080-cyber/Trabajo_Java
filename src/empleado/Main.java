package empleado;

public class Main {

	public static void main(String[] args) {
		
		Empleado emp = new Empleado(1, "Alessandro", 20, 1300.0);
		emp.metodos();
		
		System.out.println("-------------------------------------------------");
		
		Docente Maestro = new Docente(2, "Juan", 30, 1500.0, "Matematicas", 3);
		Maestro.clases();

	}

}
