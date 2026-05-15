package co.edu.uniquindio;
    public class SMSNotificador implements Notificador {

        private String numeroTelefono;

        public SMSNotificador(String numeroTelefono) {
            this.numeroTelefono = numeroTelefono;
        }

        @Override
        public ResultadoEnvio enviar(Noticia noticia) {
            System.out.println("Enviando SMS a " + numeroTelefono + ": " + noticia.getTitulo());
            return new ResultadoEnvio(true, "SMS enviado correctamente");
        }

        @Override
        public TipoNotificacion getTipo() {
            return TipoNotificacion.SMS;
        }
    }
