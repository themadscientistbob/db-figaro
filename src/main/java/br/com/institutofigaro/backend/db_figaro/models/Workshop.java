package br.com.institutofigaro.backend.db_figaro.models;

import java.security.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="Workshop")
public class Workshop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Integer id;

    @Column (name = "nome")
    private String nome;

    @Column (name = "descricao")
    private String descricao;

    @Column (name = "vagas")
    private Integer vagas;

    @Column (name = "data")
    private Timestamp data;

    @Column (name = "imagem")
    private byte[] imagem;

    @ManyToMany(mappedBy = "workshops")
    private List<Usuario> usuarios = new ArrayList<>();

    @ManyToOne 
    @JoinColumn (name = "adm_id")
    private Adm adm;

    public Workshop() {
    }

    public Workshop(Integer id, String nome, String descricao, Integer vagas, Timestamp data, byte[] imagem, Adm adm, List<Usuario> usuarios) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.vagas = vagas;
        this.data = data;
        this.imagem = imagem;
        this.adm = adm;
        this.usuarios = usuarios;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getVagas() {
        return vagas;
    }

    public void setVagas(Integer vagas) {
        this.vagas = vagas;
    }

    public Timestamp getData() {
        return data;
    }

    public void setData(Timestamp data) {
        this.data = data;
    }

    public byte[] getImagem() {
        return imagem;
    }

    public void setImagem(byte[] imagem) {
        this.imagem = imagem;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public Adm getAdm() {
        return adm;
    }

    public void setAdm(Adm adm) {
        this.adm = adm;
    }
}