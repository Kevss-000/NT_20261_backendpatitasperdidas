package com.PatitasPerdidas.demo.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ubicaciones")
public class MUbicaciones {
    @Id
    @Column(length = 100,nullable = false)
    private String ciuubicaciones;
    @Column(length = 100,nullable = false)
    private String zonubicaciones;
    @Column(length = 50,nullable = false)
    private String diubicaciones;
    @Column(length = 15,nullable = false)
    private String idreporte;
    @Column(length = 5,nullable = false)
    private String activo;

    public MUbicaciones(String ciuubicaciones, String zonubicaciones, String diubicaciones, String idreporte, String activo){
        this.ciuubicaciones= ciuubicaciones;
        this.zonubicaciones= zonubicaciones;
        this.diubicaciones= diubicaciones;
        this.idreporte = idreporte;
        this.activo= activo;
    }

    public MUbicaciones(){

    }

    public String getCiuubicaciones() {return ciuubicaciones;}

    public void setCiuubicaciones(String ciuubicaciones) {this.ciuubicaciones = ciuubicaciones;}

    public String getZonubicaciones() {return zonubicaciones;}

    public void setZonubicaciones(String zonubicaciones) {this.zonubicaciones = zonubicaciones;}

    public String getDiubicaciones() {return diubicaciones;}

    public void setDiubicaciones(String diubicaciones) {this.diubicaciones = diubicaciones;}

    public String getIdreporte() {return idreporte;}

    public void setIdreporte(String idreporte) {this.idreporte = idreporte;}

    public String getActivo() {return activo;}

    public void setActivo(String activo) {this.activo = activo;}
}
