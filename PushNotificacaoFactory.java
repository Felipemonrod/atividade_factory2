// Concrete Creator - Fabrica de notificacoes Push
public class PushNotificacaoFactory extends NotificacaoFactory {
    @Override
    public Notificacao criarNotificacao() {
        return new PushNotificacao();
    }
}
