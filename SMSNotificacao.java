// Concrete Product - Notificacao por SMS
public class SMSNotificacao implements Notificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("[SMS] Enviando mensagem: " + mensagem);
    }
}
