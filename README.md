Inicialmente, foram criados os pacotes necessários para organizar o projeto, separando cada classe de acordo com sua responsabilidade específica. A partir da análise do código original, foi possível identificar que uma única classe concentrava múltiplas responsabilidades, o que motivou a reorganização da estrutura conforme a atividade solicitava.

Em seguida, cada classe foi ajustada individualmente. Os códigos que antes estavam concentrados em um único arquivo foram redistribuídos para seus respectivos pacotes, realizando as correções necessárias para que cada classe desempenhasse apenas uma função específica dentro do sistema.

No final as classes responsáveis pela notificação (EnviarConfirmacaoEmail) e pela persistência dos dados (SalvarBanco) foram instanciadas na classe main. Com isso, o sistema passou a funcionar corretamente, apresentando o seguinte resultado de execução:

Resultado final: Pedido processado com sucesso! Total: R$ 690.0
Pedido PED-123 finalizado (Valor: R$690.0) e salvo no BD.
Email de confirmação enviado para:cliente@email.com | Pedido:PED-123

