package application;

public class Programador extends Funcionario{
    public Programador(String name, Double salarioBase) {
        super(name, salarioBase);
    }

    @Override
    public Double calcularSalario() {
        return getSalarioBase() + getSalarioBase()*0.2;
    }
}