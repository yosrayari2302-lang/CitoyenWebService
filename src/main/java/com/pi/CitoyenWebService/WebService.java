package com.pi.CitoyenWebService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;   // import ajouté

import java.util.List;
import java.util.Optional;

@Component                      // ajouté
@Path("/service")
public class WebService {
    @Autowired
    private CitoyenRepository citoyenRepository;

    // ... tes 4 méthodes restent identiques ...
    @GET
    @Path("/citoyens/{cin}")
    @Produces(MediaType.APPLICATION_JSON)
    public Citoyen getCitoyenbyCin(@PathParam("cin") String c){
        return citoyenRepository.findByCin(c);
    }

    @POST
    @Path("/citoyens")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Citoyen addCitoyen(Citoyen citoyen){
        return citoyenRepository.save(citoyen);
    }

    @GET
    @Path("/citoyens")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Citoyen> getByPrenom(@QueryParam("prenom") String prenom){
        return citoyenRepository.findByPrenom(prenom);
    }

    @PUT
    @Path("/citoyens/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Citoyen UpdateCitoyen(Citoyen citoyen, @PathParam("id") Long id){
        Optional<Citoyen> c = citoyenRepository.findById(id);
        if (c.isPresent()){
            citoyen.setId(c.get().getId());
            return citoyenRepository.save(citoyen);
        }
        else
            return null;
    }
}