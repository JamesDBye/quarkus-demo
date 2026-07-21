package org.acme;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/windmill")
public class WindmillResource {

    @Inject
    WindmillService service;

    @GET
    public List<ProjectWindow> getProjectWindows()
            throws Exception {

        return service.getProjectWindows();
    }

    @GET
    @Path("/projects/{projectCode}/tasks")
    public List<ProjectTasks> getProjectTasks(
            @PathParam("projectCode") String projectCode)
            throws Exception {

        return service.getProjectTasks(projectCode);
    }

    @GET
    @Path("/projects/{projectCode}/eligible-portfolios/review")
    public List<EligiblePortfolioReview> reviewEligiblePortfolios(
            @PathParam("projectCode") String projectCode)
            throws Exception {

        return service.reviewEligiblePortfolios(projectCode);
    }

    @POST
    @Path("/projects/status")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response updateBatchStatus(UpdateBatchStatusRequest request)
            throws Exception {

        service.updateBatchStatus(
            request.projectCode(),
            request.status());

        return Response.noContent().build();
    }

    @POST
    @Path("/projects/{projectCode}/eligible-portfolios")
    public Response addEligiblePortfolios(
            @PathParam("projectCode") String projectCode)
            throws Exception {

        service.addEligiblePortfolios(projectCode);

    return Response.noContent().build();
    }
}