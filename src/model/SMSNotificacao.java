package model;

public class SMSNotificacao implements Notificacao{
    private String numerotelefone;

    @Override
    public void enviar(String mensagem) {
        System.out.println("enviando SMS para: "+this.numerotelefone+"\n mensagem: "+mensagem);
    }

    public SMSNotificacao(String numerotelefone) {
        this.numerotelefone = numerotelefone;
    }
}
