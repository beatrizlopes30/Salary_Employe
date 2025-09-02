package application;

public abstract class Funcionario {
    private String name;
    private Double salarioBase;

    public Funcionario(String name, Double salarioBase) {
        this.name = name;
        this.salarioBase = salarioBase;
    }

    public Double getSalarioBase() {
        return salarioBase;
    }
    public void setSalarioBase(Double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract Double calcularSalario();
}
