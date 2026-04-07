// Creator (Criador) - Classe abstrata que declara o Factory Method
public abstract class NotificacaoFactory {

    // Factory Method - cada subclasse define qual produto sera criado
    public abstract Notificacao criarNotificacao();

    // Operacao que utiliza o Factory Method (codigo cliente desacoplado)
    public void notificar(String mensagem) {
        Notificacao notificacao = criarNotificacao();
        notificacao.enviar(mensagem);
    }
}
