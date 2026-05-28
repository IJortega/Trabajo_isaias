class Empleado {
    
    private String nombre;
    private double salario;

    
    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    
    public double getSalario() {
        return salario;
    }

    
    public String getNombre() {
        return nombre;
    }

    
    public double calcularSalarioAnual() {
        return this.salario* 12;
    }
}
public class Main {
    public static void main(String[] args) {

        
        Empleado empleado1 = new Empleado("Humberto Yepes", 200000);

        
        System.out.println("Nombre: " + empleado1.getNombre());
        System.out.println("Salario mensual: $" + empleado1.getSalario());
        System.out.println("Salario anual: $" + empleado1.calcularSalarioAnual());
    }
}