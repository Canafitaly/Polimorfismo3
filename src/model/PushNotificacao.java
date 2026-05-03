package model;

public class PushNotificacao implements Notificacao{
    private String tokendispositivo;


    public PushNotificacao(String tokendispositivo) {
        this.tokendispositivo = tokendispositivo;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("enviando notificao para o dispositivo: "+ tokendispositivo+ "\n mensagem: "+mensagem);
    }
}
