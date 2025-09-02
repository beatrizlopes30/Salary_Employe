package application;

public class Gerente extends Funcionario{

    public Gerente(String name, Double salarioBase) {
        super(name, salarioBase);
    }


    @Override
    public Double calcularSalario() {
        return getSalarioBase() + getSalarioBase()*0.1;
    }
}
