package br.com.institutofigaro.backend.db_figaro.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="Usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Integer id;

    @Column (name = "nome")
    private String nome;

    @Column (name = "email")
    private String email;

    @Column (name = "senha")
    private String senha;

    @ManyToMany
    @JoinTable (
        name = "usuario_workshop",
        joinColumns = @JoinColumn (name = "usuario_id"),
        inverseJoinColumns = @JoinColumn (name = "workshop_id")
    )
    private List<Workshop> workshops;

    @ManyToOne 
    @JoinColumn (name = "adm_id")
    private Adm adm;

    public Usuario() {
    }

    public Usuario(Integer id, String nome, String email, String senha, List<Workshop> workshops, Adm adm) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.workshops = workshops;
        this.adm = adm;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public List<Workshop> getWorkshops() {
        return workshops;
    }

    public void setWorkshops(List<Workshop> workshops) {
        this.workshops = workshops;
    }

    public Adm getAdm() {
        return adm;
    }

    public void setAdm(Adm adm) {
        this.adm = adm;
    }
}
