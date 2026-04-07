// Cliente - usa as fabricas sem conhecer as classes concretas dos produtos
// Note que apenas o cliente (Main) precisou conhecer a nova fabrica;
// nenhuma classe ja existente (Notificacao, NotificacaoFactory, fabricas
// concretas anteriores) foi modificada - este e o Princípio Aberto/Fechado
// em acao, naturalmente favorecido pelo Factory Method.
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Notificacoes (Factory Method + OCP) ===\n");

        NotificacaoFactory emailFactory    = new EmailNotificacaoFactory();
        NotificacaoFactory smsFactory      = new SMSNotificacaoFactory();
        NotificacaoFactory pushFactory     = new PushNotificacaoFactory();
        NotificacaoFactory whatsappFactory = new WhatsAppNotificacaoFactory(); // NOVA

        emailFactory.notificar("Bem-vindo ao nosso sistema!");
        smsFactory.notificar("Seu codigo de verificacao e 1234.");
        pushFactory.notificar("Voce tem uma nova mensagem no app.");
        whatsappFactory.notificar("Sua compra foi confirmada via WhatsApp!");
    }
}
