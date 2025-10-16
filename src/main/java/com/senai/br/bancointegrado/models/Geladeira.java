package com.senai.br.bancointegrado.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="geladeira")
public class Geladeira{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="receitas")
    private String receitas;

    @Column(name="tipos_receitas")
    private String tipoReceitas;

    public Geladeira() {
    }

    public Geladeira(Integer id, String receitas, String tipoReceitas) {
        this.id = id;
        this.receitas = receitas;
        this.tipoReceitas = tipoReceitas;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReceitas() {
        return receitas;
    }

    public void setReceitas(String receitas) {
        this.receitas = receitas;
    }

    public String getTipoReceitas() {
        return tipoReceitas;
    }

    public void setTipoReceitas(String tipoReceitas) {
        this.tipoReceitas = tipoReceitas;
    }


}
