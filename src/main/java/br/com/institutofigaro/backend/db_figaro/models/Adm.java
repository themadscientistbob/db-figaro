package br.com.institutofigaro.backend.db_figaro.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Table (name="Adm")
public class Adm {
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

    @OneToMany(mappedBy = "adm", cascade = jakarta.persistence.CascadeType.ALL)
    private List<Workshop> Workshop = new ArrayList<>();

    @OneToMany (mappedBy = "adm", cascade = jakarta.persistence.CascadeType.ALL)
    private List<Usuario> Usuario = new ArrayList<>();

    public Adm() {
    }

    public Adm(Integer id, String nome, String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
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

    public List<Workshop> getWorkshop() {
        return Workshop;
    }

    public void setWorkshop(List<Workshop> workshop) {
        Workshop = workshop;
    }

    public List<Usuario> getUsuario() {
        return Usuario;
    }

    public void setUsuario(List<Usuario> usuario) {
        Usuario = usuario;
    }
}