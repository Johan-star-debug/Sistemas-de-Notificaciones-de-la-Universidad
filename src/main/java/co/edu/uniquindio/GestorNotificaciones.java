package co.edu.uniquindio;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

    public class GestorNotificaciones {

        private List<Noticia> noticias = new ArrayList<>();
        private Map<TipoNotificacion, Notificador> notificadores = new HashMap<>();

        public void registrarNotificador(TipoNotificacion tipo, Notificador notificador) {
            notificadores.put(tipo, notificador);
        }

        public Noticia crearNoticia(String titulo, String descripcion) {
            Noticia noticia = new Noticia(titulo, descripcion);
            noticias.add(noticia);
            return noticia;
        }

        public ResultadoEnvio enviarNoticia(Noticia noticia, TipoNotificacion tipo) {
            Notificador notificador = notificadores.get(tipo);

            if (notificador == null) {
                return new ResultadoEnvio(false, "No hay notificador registrado");
            }

            ResultadoEnvio resultado = notificador.enviar(noticia);

            actualizarEstadoNoticia(noticia, resultado.isExito()
                    ? EstadoNoticia.ENVIADA
                    : EstadoNoticia.NO_ENVIADA);

            return resultado;
        }

        public Map<TipoNotificacion, ResultadoEnvio> enviarNoticiaATodos(Noticia noticia) {
            Map<TipoNotificacion, ResultadoEnvio> resultados = new HashMap<>();

            for (Map.Entry<TipoNotificacion, Notificador> entry : notificadores.entrySet()) {
                ResultadoEnvio resultado = entry.getValue().enviar(noticia);
                resultados.put(entry.getKey(), resultado);
            }

            actualizarEstadoNoticia(noticia, EstadoNoticia.ENVIADA);
            return resultados;
        }

        public void actualizarEstadoNoticia(Noticia noticia, EstadoNoticia estado) {
            noticia.setEstado(estado);
        }

        public List<Noticia> obtenerNoticias() {
            return noticias;
        }
    }
