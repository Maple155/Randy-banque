package com.banque.centralisateur.ejb;

import com.banque.centralisateur.model.CompteDepot;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.List;
import java.util.ArrayList;

@Stateless
public class CompteDepotEJB {

    private static final String DOTNET_API = "http://localhost:5240/api/comptedepot";
    private final Client client = ClientBuilder.newClient();
    private final ObjectMapper mapper = new ObjectMapper();

    // Récupérer un compte par ID
    public CompteDepot getCompteDepot(int id) {
        try {
            String json = client.target(DOTNET_API + "/" + id)
                                .request(MediaType.APPLICATION_JSON)
                                .get(String.class);
            return mapper.readValue(json, CompteDepot.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Récupérer tous les comptes
    public List<CompteDepot> getAllComptes() {
        try {
            String json = client.target(DOTNET_API)
                                .request(MediaType.APPLICATION_JSON)
                                .get(String.class);
            return mapper.readValue(json, new TypeReference<List<CompteDepot>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<CompteDepot> getComptesByClient(int clientId) {
        try {
            String json = client.target(DOTNET_API + "/by-client/" + clientId)
                                .request(MediaType.APPLICATION_JSON)
                                .get(String.class);
            return mapper.readValue(json, new TypeReference<List<CompteDepot>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public CompteDepot getComptesByNumero(String numero) {
        try {
            String json = client.target(DOTNET_API + "/by-numero/" + numero)
                                .request(MediaType.APPLICATION_JSON)
                                .get(String.class);
            return mapper.readValue(json, CompteDepot.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public CompteDepot createCompteDepot(CompteDepot compte) {
        try {
            String jsonRequest = mapper.writeValueAsString(compte);
            String jsonResponse = client.target(DOTNET_API)
                                        .request(MediaType.APPLICATION_JSON)
                                        .post(jakarta.ws.rs.client.Entity.json(jsonRequest), String.class);
            return mapper.readValue(jsonResponse, CompteDepot.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Mettre à jour un compte
    public boolean updateCompteDepot(int id, CompteDepot compte) {
        try {
            String jsonRequest = mapper.writeValueAsString(compte);
            jakarta.ws.rs.core.Response response = client.target(DOTNET_API + "/" + id)
                                                          .request(MediaType.APPLICATION_JSON)
                                                          .put(jakarta.ws.rs.client.Entity.json(jsonRequest));
            return response.getStatus() == 204;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer un compte
    public boolean deleteCompteDepot(int id) {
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
