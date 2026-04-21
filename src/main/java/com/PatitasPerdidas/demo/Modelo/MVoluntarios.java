package com.PatitasPerdidas.demo.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "voluntarios")

public class MVoluntarios {
    @Id
    @Column(length = 1000,nullable = false)
    private String desvoluntarios;
    @Column(length = 50,nullable = false)
    private String fecvoluntarios;
    @Column(length = 50,nullable = false)
    private String horavoluntarios;
    @Column(length = 15,nullable = false)
    private String idusuario;
    @Column(length = 5,nullable = false)
    private String activo;

    public MVoluntarios(String desvoluntarios,String fecvoluntarios,String horavoluntarios,String idusuario, String activo){
        this.desvoluntarios= desvoluntarios;
        this.fecvoluntarios= fecvoluntarios;
        this.horavoluntarios= horavoluntarios;
        this.idusuario= idusuario;
        this.activo=activo;
    }

    public MVoluntarios(){

    }

    public String getDesvoluntarios() {return desvoluntarios;}

    public void setDesvoluntarios(String desvoluntarios) {this.desvoluntarios = desvoluntarios;}

    public String getFecvoluntarios() {return fecvoluntarios;}

    public void setFecvoluntarios(String fecvoluntarios) {this.fecvoluntarios = fecvoluntarios;}

    public String getHoravoluntarios() {return horavoluntarios;}

    public void setHoravoluntarios(String horavoluntarios) {this.horavoluntarios = horavoluntarios;}

    public String getIdusuario() {return idusuario;}

    public void setIdusuario(String idusuario) {this.idusuario = idusuario;}

    public String getActivo() {return activo;}

    public void setActivo(String activo) {this.activo = activo;}
}
