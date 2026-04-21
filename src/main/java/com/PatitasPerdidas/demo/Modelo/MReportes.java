package com.PatitasPerdidas.demo.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Reportes")
public class MReportes {
    @Id
    @Column(length = 50,nullable = false)
    private String tiporeporte;
    @Column(length = 50,nullable = false)
    private String fechareporte;
    @Column(length = 50,nullable = false)
    private String estareporte;
    @Column(length = 15,nullable = false)
    private String idusuario;
    @Column(length = 5,nullable = false)
    private String activo;

    public MReportes(String tiporeporte,String fechareporte,String estareporte,String idusuario,String activo){
        this.tiporeporte = tiporeporte;
        this.fechareporte = fechareporte;
        this.estareporte = estareporte;
        this.idusuario = idusuario;
        this.activo = activo;
    }

    public MReportes(){

    }

    public String getTiporeporte() {return tiporeporte;}

    public void setTiporeporte(String tiporeporte) {this.tiporeporte = tiporeporte;}

    public String getFechareporte() {return fechareporte;}

    public void setFechareporte(String fechareporte) {this.fechareporte = fechareporte;}

    public String getEstareporte() {return estareporte;}

    public void setEstareporte(String estareporte) {this.estareporte = estareporte;}

    public String getIdusuario() {return idusuario;}

    public void setIdusuario(String idusuario) {this.idusuario = idusuario;}

    public String getActivo() {return activo;}

    public void setActivo(String activo) {this.activo = activo;}
}
