package co.edu.uniquindio;

public interface Notificador {
        ResultadoEnvio enviar(Noticia noticia);

        TipoNotificacion getTipo();
    }
