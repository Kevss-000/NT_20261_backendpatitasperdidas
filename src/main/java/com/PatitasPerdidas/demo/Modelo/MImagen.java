package com.PatitasPerdidas.demo.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "imagen")

public class MImagen {
    @Id
    @Column(length = 1000, nullable = false)
    private String urlimagen;
    @Column(length = 1000, nullable = false)
    private String desimagen;
    @Column(length = 15, nullable = false)
    private String idreportes;
    @Column(length = 5,nullable = false)
    private String activo;

    public MImagen(String urlimagen, String desimagen,String idreportes,String activo){
        this.urlimagen = urlimagen;
        this.desimagen = desimagen;
        this.idreportes = idreportes;
        this.activo= activo;
    }

    public MImagen(){

    }

    public String getUrlimagen() {return urlimagen;}

    public void setUrlimagen(String urlimagen) {this.urlimagen = urlimagen;}

    public String getDesimagen() {return desimagen;}

    public void setDesimagen(String desimagen) {this.desimagen = desimagen;}

    public String getIdreportes() {return idreportes;}

    public void setIdreportes(String idreportes) {this.idreportes = idreportes;}

    public String getActivo() {return activo;}

    public void setActivo(String activo) {this.activo = activo;}
}
