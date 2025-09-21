package singleton;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PagamentosTest {

    @Test
    public void deveRegistrarPagamentoCorretamente() {
        Pagamentos pagamento = Pagamentos.getInstance();
        pagamento.setSalario(2500.0f);
        assertEquals(Float.valueOf(2500.0f), pagamento.getSalario());
    }

}
