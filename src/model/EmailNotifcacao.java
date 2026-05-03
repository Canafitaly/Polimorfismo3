package model;

public class EmailNotifcacao implements Notificacao {
    private String endenreso;

    public EmailNotifcacao(String endenreso) {
        this.endenreso = endenreso;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("enviando a o email ("+this.endenreso+") \n a mensagem tal: "+mensagem);
    }
}
