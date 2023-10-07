package de.berlin.htw.boundary;

import jakarta.inject.Inject;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import jakarta.ws.rs.core.UriInfo;

import de.berlin.htw.control.GreetingService;

/**
 * @author Alexander Stanik [stanik@htw-berlin.de]
 */
@Path("/protected")
public class ProtectedResource {

    @Context
    UriInfo uri;
    
    @Inject
    GreetingService service;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response getSecretInformation(@Context final SecurityContext sec) {
        final String greeting = service.getGeeting(sec.getUserPrincipal());
        if (sec.isSecure() && sec.isUserInRole("ADMIN")) {
            return Response.ok(greeting + "you are accessing " + uri.getPath())
                .build();
        } else {
            throw new ForbiddenException("You don't have admin privileges!");
        }
    }

}