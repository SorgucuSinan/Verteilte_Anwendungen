package de.berlin.htw.boundary.filter;

import java.io.IOException;

import jakarta.inject.Inject;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.PreMatching;
import jakarta.ws.rs.ext.Provider;

import org.jboss.logging.Logger;

/**
 * @author Alexander Stanik [stanik@htw-berlin.de]
 */
@Provider
@PreMatching
public class LoggingRequestFilter implements ContainerRequestFilter {
    
    @Inject
    Logger logger;

    @Override
    public void filter(ContainerRequestContext requestContext)
            throws IOException {
        logger.info("Request Method = " + requestContext.getMethod());
    }

}
