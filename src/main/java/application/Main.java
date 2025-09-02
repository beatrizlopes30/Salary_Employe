package application;

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Larissa",500.0);
        System.out.println(gerente.calcularSalario());
        Programador programador = new Programador("Lara",1000.0);
        System.out.println(programador.calcularSalario());
    }
}