package com.PatitasPerdidas.demo.Modelo;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")

public class MUsuario {

    @Id
    @Column(name = "idusuario", length = 15,nullable = false)
    private String idusuario;
    @Column(length = 100,nullable = false )
    private String nomusuario;
    @Column(length = 50,nullable = false)
    private String dirusuario;
    @Column(length = 50,nullable = false)
    private String telusuario;
    @Column(length = 50,nullable = false)
    private String correousuario;
    @Column(length = 100,nullable = false)
    private String contrausuario;
    @Column(length = 5,nullable = false)
    private String activo;

    public MUsuario(String idusuario,String nomusuario,String dirusuario,String telusuario,String activo,String contrausuario,String correousuario){
        this.idusuario = idusuario;
        this.nomusuario = nomusuario;
        this.dirusuario = dirusuario;
        this.telusuario = telusuario;
        this.activo = activo;
        this.correousuario = correousuario;
        this.contrausuario = contrausuario;
    }
    public MUsuario(){
    }

    public String getIdusuario() {return idusuario;}

    public void setIdusuario(String idusuario) {this.idusuario = idusuario;}

    public String getTelusuario() {return telusuario;}

    public void setTelusuario(String telusuario) {this.telusuario = telusuario;}

    public String getActivo() {return activo;}

    public void setActivo(String activo) {this.activo = activo;}

    public String getDirusuario() {return dirusuario;}

    public void setDirusuario(String dirusuario) {this.dirusuario = dirusuario;}

    public String getNomusuario() {return nomusuario;}

    public void setNomusuario(String nomusuario) {this.nomusuario = nomusuario;}

    public String getCorreousuario() {return correousuario;}

    public void setCorreousuario(String correousuario) {this.correousuario = correousuario;}

    public String getContrausuario() {return contrausuario;}

    public void setContrausuario(String contrausuario) {this.contrausuario = contrausuario;}
}

