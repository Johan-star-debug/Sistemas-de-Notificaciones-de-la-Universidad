package co.edu.uniquindio;
import java.time.LocalDateTime;
    public class ResultadoEnvio {

        private boolean exito;
        private String mensaje;
        private LocalDateTime fechaEnvio;
        private String codigoError;

        public ResultadoEnvio(boolean exito, String mensaje) {
            this.exito = exito;
            this.mensaje = mensaje;
            this.fechaEnvio = LocalDateTime.now();
        }

        public boolean isExito() {
            return exito;
        }

        public String getMensaje() {
            return mensaje;
        }

        public LocalDateTime getFechaEnvio() {
            return fechaEnvio;
        }

        public String getCodigoError() {
            return codigoError;
        }

        public void setCodigoError(String codigoError) {
            this.codigoError = codigoError;
        }
    }
