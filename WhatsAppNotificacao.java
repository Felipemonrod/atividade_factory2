// NOVO Concrete Product - Notificacao por WhatsApp
// Adicionado sem modificar nenhuma classe existente (OCP - Aberto/Fechado)
public class WhatsAppNotificacao implements Notificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("[WHATSAPP] Enviando mensagem: " + mensagem);
    }
}
