package empleado;

public class Empleado {
	    int no;
	    String nombre;
	    int edad;
	    double salario;
	    
	    //CONSTRUCTOR
	    public 	Empleado(){
	        this.no = 0;
	        this.nombre = "";
	        this.edad = 0;
	        this.salario = 0.0;
	    }
	    //CONSTRUCTOR DE VARIANZA
	    public Empleado(int no, String nombre,int edad, double salario ){
	        this.no = no;
	        this.nombre = nombre;
	        this.edad = edad;
	        this.salario = salario;
	    }
	    //METODO GET AND SET
	    public int getno(){
	        return no;
	    }
	    public String getnombre(){
	        return nombre;
	    }
	    public int getEdad() {
	    	return edad;
	    }
	    public double getsalario() {
	    	return salario;
	    }
	    //METODO SET
	    public void set(int no){
	        this.no = no;
	    }
	    public void setTipo(String nombre){
	        this. nombre = nombre;
	    }
	    public void setEdad(int edad) {
	    	this.edad=edad;
	    }
	    public void setSalario(double salario) {
	    	this.salario = salario;
	    }
	    //METODOS ADICIONALES
	    public void metodos(){
	        System.out.println("El empleado " + getnombre() + " de " + getEdad() +" años "+ "  tiene un salario de " + getsalario());
	    }
	    
}
