package com.banque.centralisateur.ejb;

import com.banque.centralisateur.model.OperationDepot;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.List;
import java.util.ArrayList;

@Stateless
public class OperationDepotEJB {

    private static final String DOTNET_API = "http://localhost:5240/api/operationdepot";
    private final Client client = ClientBuilder.newClient();
    private final ObjectMapper mapper = new ObjectMapper();

    // Récupérer une opération par ID
    public OperationDepot getOperation(int id) {
        try {
            String json = client.target(DOTNET_API + "/" + id)
                    .request(MediaType.APPLICATION_JSON)
                    .get(String.class);
            return mapper.readValue(json, OperationDepot.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Récupérer toutes les opérations
    public List<OperationDepot> getAllOperations() {
        try {
            String json = client.target(DOTNET_API)
                    .request(MediaType.APPLICATION_JSON)
                    .get(String.class);
            return mapper.readValue(json, new TypeReference<List<OperationDepot>>() {
            });
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Récupérer les opérations par compte
    public List<OperationDepot> getOperationsByCompte(int compteId) {
        try {
            String json = client.target(DOTNET_API + "/by-compte/" + compteId)
                    .request(MediaType.APPLICATION_JSON)
                    .get(String.class);
            return mapper.readValue(json, new TypeReference<List<OperationDepot>>() {
            });
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Récupérer le solde actuel d'un compte
    public double getSolde(int compteId) {
        try {
            String json = client.target(DOTNET_API + "/solde/" + compteId)
                    .request(MediaType.APPLICATION_JSON)
                    .get(String.class);
            return Double.parseDouble(json);
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0; 
        }
    }

    // Créer une nouvelle opération
    public OperationDepot createOperation(OperationDepot operation) {
        try {
            String jsonRequest = mapper.writeValueAsString(operation);
            String jsonResponse = client.target(DOTNET_API)
                    .request(MediaType.APPLICATION_JSON)
                    .post(jakarta.ws.rs.client.Entity.json(jsonRequest), String.class);
            return mapper.readValue(jsonResponse, OperationDepot.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Mettre à jour une opération
    public boolean updateOperation(int id, OperationDepot operation) {
        try {
            String jsonRequest = mapper.writeValueAsString(operation);
            jakarta.ws.rs.core.Response response = client.target(DOTNET_API + "/" + id)
                    .request(MediaType.APPLICATION_JSON)
                    .put(jakarta.ws.rs.client.Entity.json(jsonRequest));
            return response.getStatus() == 204;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une opération
    public boolean deleteOperation(int id) {
        try {
            jakarta.ws.rs.core.Response response = client.target(DOTNET_API + "/" + id)
                    .request()
                    .delete();
            return response.getStatus() == 204;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
