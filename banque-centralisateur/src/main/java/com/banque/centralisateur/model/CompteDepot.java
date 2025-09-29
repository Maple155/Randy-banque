package com.banque.centralisateur.model;

import jakarta.persistence.*;
import java.sql.Date;

import com.banque.entity.Client;

@Entity
@Table(name = "compte_depot")
public class CompteDepot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true)
    private String numero;

    @Column(name = "code_secret", nullable = false)
    private String codeSecret;

    @Column(name = "date_ouverture", nullable = false)
    private Date dateOuverture;

    @Column(name = "client_id", nullable = false)
    private int client;
    
    public CompteDepot() {
    }

    public CompteDepot(String numero, String codeSecret, Date dateOuverture, int client) {
        this.numero = numero;
        this.codeSecret = codeSecret;
        this.dateOuverture = dateOuverture;
        this.client = client;
    }

    public CompteDepot(int id, String numero, String codeSecret, Date dateOuverture, int client) {
        this.id = id;
        this.numero = numero;
        this.codeSecret = codeSecret;
        this.dateOuverture = dateOuverture;
        this.client = client;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getCodeSecret() { return codeSecret; }
    public void setCodeSecret(String codeSecret) { this.codeSecret = codeSecret; }

    public Date getDateOuverture() { return dateOuverture; }
    public void setDateOuverture(Date dateOuverture) { this.dateOuverture = dateOuverture; }

    public int getClient() { return client; }
    public void setClient(int client) { this.client = client; }
}
