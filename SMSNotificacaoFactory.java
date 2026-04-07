// Concrete Creator - Fabrica de notificacoes por SMS
public class SMSNotificacaoFactory extends NotificacaoFactory {
    @Override
    public Notificacao criarNotificacao() {
        return new SMSNotificacao();
    }
}
