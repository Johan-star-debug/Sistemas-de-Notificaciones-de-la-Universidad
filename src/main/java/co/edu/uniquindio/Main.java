package co.edu.uniquindio;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        GestorNotificaciones gestor = new GestorNotificaciones();

        // Registrar notificadores
        gestor.registrarNotificador(TipoNotificacion.CORREO, (Notificador) new CorreoNotificador("test@uniquindio.edu.co"));
        gestor.registrarNotificador(TipoNotificacion.SMS, new SMSNotificador("3001234567"));
        gestor.registrarNotificador(TipoNotificacion.PUSH, (Notificador) new PushNotificador("device123"));

        // Crear noticia
        Noticia noticia = gestor.crearNoticia(
                "Evento académico",
                "Se realizará una conferencia mañana"
        );

        // Enviar a todos
        gestor.enviarNoticiaATodos(noticia);

        // Ver estado
        System.out.println(noticia);
    }
}