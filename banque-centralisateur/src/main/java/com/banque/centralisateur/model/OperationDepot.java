package com.banque.centralisateur.model;

import jakarta.persistence.*;
import java.sql.Date;

@Entity
@Table(name = "operation_depot")
public class OperationDepot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "montant", nullable = false)
    private double montant;

    @Column(name = "date_operation", nullable = false)
    private Date dateOperation;

    @Column(name = "compte_id", nullable = false)
    private int compte_id;

    public OperationDepot() {
    }

    public OperationDepot(int id, double montant, Date dateOperation, int compteId) {
        this.id = id;
        this.montant = montant;
        this.dateOperation = dateOperation;
        this.compte_id = compteId;
    }

    public OperationDepot(double montant, Date dateOperation, int compteId) {
        this.montant = montant;
        this.dateOperation = dateOperation;
        this.compte_id = compteId;
    }
        
    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public Date getDateOperation() { return dateOperation; }
    public void setDateOperation(Date dateOperation) { this.dateOperation = dateOperation; }
}
