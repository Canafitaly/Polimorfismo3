import model.EmailNotifcacao;
import model.Notificacao;
import model.PushNotificacao;
import model.SMSNotificacao;
import java.util.ArrayList;

void main() {
    ArrayList<Notificacao> notificacao= new ArrayList<Notificacao>();

    notificacao.add(new EmailNotifcacao("pedrohmachado@gmail.com"));
    notificacao.add(new PushNotificacao("132e9e39i3e39TVBOX"));
    notificacao.add(new SMSNotificacao("9 9458 5423"));

    notificacao.get(0).enviar(" email de cliente bla bla bla");

    notificacao.get(1).enviar("enviando filme para ser trasmitido");

    notificacao.get(2).enviar("voce deve 43,34 R$ a operadora");
}
