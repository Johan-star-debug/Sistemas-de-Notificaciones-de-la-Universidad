package co.edu.uniquindio;
class PushNotificador {
    private String idDispositivo;

    public void PushNotificador(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    public PushNotificador(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    public ResultadoEnvio enviar(Noticia noticia) {
        System.out.println("Enviando Push a dispositivo " + idDispositivo + ": " + noticia.getTitulo());
        return new ResultadoEnvio(true, "Notificación push enviada");
    }
    public TipoNotificacion getTipo() {
        return TipoNotificacion.PUSH;
    }
}