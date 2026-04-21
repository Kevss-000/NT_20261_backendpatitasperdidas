package com.PatitasPerdidas.demo.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mascota")
public class MMascota {
    @Id
    @Column(length = 100,nullable = false)
    private String nommascota;
    @Column(length = 50,nullable = false)
    private String razamascota;
    @Column(length = 50,nullable = false)
    private String tipomascota;
    @Column(length = 50,nullable = false)
    private String edadmascota;
    @Column(length = 1000,nullable = false)
    private String desmascota;
    @Column(length = 15,nullable = false)
    private String idusuario;
    @Column(length = 5,nullable = false)
    private String activo;



    public MMascota(String nommascota,String razamascota,String tipomascota,String edadmascota, String desmascota, String activo, String idusuario){
        this.nommascota = nommascota;
        this.razamascota = razamascota;
        this.tipomascota = tipomascota;
        this.edadmascota = edadmascota;
        this.desmascota = desmascota;
        this.idusuario = idusuario;
        this.activo= activo;


    }
    public MMascota(){

    }

    public String getNommascota() {return nommascota;}

    public void setNommascota(String nommascota) {this.nommascota = nommascota;}

    public String getRazamascota() {return razamascota;}

    public void setRazamascota(String razamascota) {this.razamascota = razamascota;}

    public String getTipomascota() {return tipomascota;}

    public void setTipomascota(String tipomascota) {this.tipomascota = tipomascota;}

    public String getEdadmascota() {return edadmascota;}

    public void setEdadmascota(String edadmascota) {this.edadmascota = edadmascota;}

    public String getDesmascota() {return desmascota;}

    public void setDesmascota(String desmascota) {this.desmascota = desmascota;}

    public String getIdusuario() {return idusuario;}

    public void setIdusuario(String idusuario) {this.idusuario = idusuario;}

    public String getActivo() {return activo;}

    public void setActivo(String activo) {this.activo = activo;}
}
