package singleton;

public class Pagamentos {


    private Pagamentos(){}

    private static Pagamentos pagamento = new  Pagamentos();

    public static Pagamentos getInstance(){
        return pagamento;
    }

    private Float salario;

    public Float getSalario() {
        return salario;
    }

    public void setSalario(Float salario) {
        this.salario = salario;
    }


}
