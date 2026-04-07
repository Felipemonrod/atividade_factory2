// NOVO Concrete Creator - Fabrica de notificacoes WhatsApp
// Adicionado sem modificar nenhuma classe existente (OCP - Aberto/Fechado)
public class WhatsAppNotificacaoFactory extends NotificacaoFactory {
    @Override
    public Notificacao criarNotificacao() {
        return new WhatsAppNotificacao();
    }
}
