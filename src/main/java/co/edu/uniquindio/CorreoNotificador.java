package co.edu.uniquindio;

public class CorreoNotificador {
        private String email;

        public CorreoNotificador(String email) {
            this.email = email;
        }
        public ResultadoEnvio enviar(Noticia noticia) {
            System.out.println("Enviando correo a " + email + ": " + noticia.getTitulo());
            return new ResultadoEnvio(true, "Correo enviado correctamente");
        }
        public TipoNotificacion getTipo() {
            return TipoNotificacion.CORREO;
        }
    }
