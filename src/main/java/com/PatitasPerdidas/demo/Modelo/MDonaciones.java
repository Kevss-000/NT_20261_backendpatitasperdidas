package com.PatitasPerdidas.demo.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "donaciones")

public class MDonaciones {
    @Id
    @Column(length = 100,nullable = false)
    private String montodonaciones;
    @Column(length = 50,nullable = false)
    private String fecdonaciones;
    @Column(length = 1000,nullable = false)
    private String desdonaciones;
    @Column(length = 15,nullable = false)
    private String idusuario;
    @Column(length = 5,nullable = false)
    private String activo;

    public MDonaciones(String montodonaciones,String fecdonaciones, String desdonaciones,String idusuario,String activo){
        this.montodonaciones= montodonaciones;
        this.fecdonaciones= fecdonaciones;
        this.desdonaciones= desdonaciones;
        this.idusuario= idusuario;
        this.activo= activo;
    }

    public MDonaciones(){

    }

    public String getMontodonaciones() {return montodonaciones;}

    public void setMontodonaciones(String montodonaciones) {this.montodonaciones = montodonaciones;}

    public String getFecdonaciones() {return fecdonaciones;}

    public void setFecdonaciones(String fecdonaciones) {this.fecdonaciones = fecdonaciones;}

    public String getDesdonaciones() {return desdonaciones;}

    public void setDesdonaciones(String desdonaciones) {this.desdonaciones = desdonaciones;}

    public String getIdusuario() {return idusuario;}

    public void setIdusuario(String idusuario) {this.idusuario = idusuario;}

    public String getActivo() {return activo;}

    public void setActivo(String activo) {this.activo = activo;}
}
