package co.edu.uniquindio;

import java.time.LocalDateTime;
   public class Noticia {

     private static int contador = 1;

     private int id;
     private String titulo;
     private String descripcion;
     private EstadoNoticia estado;
     private LocalDateTime fechaCreacion;

     public Noticia(String titulo, String descripcion) {
       this.id = contador++;
       this.titulo = titulo;
       this.descripcion = descripcion;
       this.estado = EstadoNoticia.PENDIENTE;
       this.fechaCreacion = LocalDateTime.now();
     }

     public int getId() {
       return id;
     }

     public String getTitulo() {
       return titulo;
     }

     public String getDescripcion() {
       return descripcion;
     }

     public EstadoNoticia getEstado() {
       return estado;
     }

     public void setEstado(EstadoNoticia estado) {
       this.estado = estado;
     }

     @Override
     public String toString() {
       return "Noticia{" +
               "id=" + id +
               ", titulo='" + titulo + '\'' +
               ", estado=" + estado +
               '}';
     }
   }
