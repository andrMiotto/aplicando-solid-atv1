import model.Pedido;
import repository.SalvarBanco;
import service.CalcularFrete;
import service.EnviarConfirmacaoEmail;
import service.ProcessadorDePedido;

public class Main {

    public static void main(String[] args) {

        ProcessadorDePedido servico = new ProcessadorDePedido();
        Pedido pedido = new Pedido("PED-123", 600.00, 5, "cliente@email.com");

        try {
            double total = servico.processar(pedido);
            System.out.println(
                    "Resultado final: Pedido processado com sucesso! Total: R$ " + total
            );
        } catch (Exception e) {
            System.out.println("Erro ao processar pedido: " + e.getMessage());
        }



        CalcularFrete calcularFrete = new CalcularFrete();
        double valorFinal = calcularFrete.calcularValorFinal(pedido);

        SalvarBanco salvarNoBancoDeDados = new SalvarBanco();
        salvarNoBancoDeDados.salvarNoBancoDeDados(pedido, valorFinal);

        EnviarConfirmacaoEmail enviarConfirmacaoPorEmail = new EnviarConfirmacaoEmail();
        enviarConfirmacaoPorEmail.enviarConfirmacaoPorEmail(pedido.getEmailCliente(), pedido.getId());






    }




}