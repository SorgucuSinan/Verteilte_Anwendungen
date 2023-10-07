package de.berlin.htw.boundary;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;

import de.berlin.htw.boundary.dto.Orders;
import de.berlin.htw.control.OrderService;

/**
 * @author Alexander Stanik [stanik@htw-berlin.de]
 */
@Path("/users/{id}")
public class UserResource {

    @Inject
    OrderService service;

    @GET
    @Path("/orders")
    @Produces("application/json")
    public Orders filterOrdersByName(
            @PathParam("id") String userId, 
            @QueryParam("name") String name) {
        
        return service.getOrdersByName(userId, name);
    }

}