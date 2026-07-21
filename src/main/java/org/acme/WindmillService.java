package org.acme;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import oracle.jdbc.OracleTypes;

@ApplicationScoped
public class WindmillService {

    @Inject
    DataSource dataSource;

    public List<ProjectWindow> getProjectWindows() throws Exception {

        List<ProjectWindow> results = new ArrayList<>();

        try (
            var conn = dataSource.getConnection();
            var stmt = conn.prepareCall(
                "{ call Windmill.GetProjectWindows(?) }"
            )
        ) {

            stmt.registerOutParameter(
                1,
                OracleTypes.CURSOR
            );

            stmt.execute();

            try (ResultSet rs = (ResultSet) stmt.getObject(1)) {

                while (rs.next()) {

                    var startDate = rs.getDate("START_DATE");
                    var endDate = rs.getDate("END_DATE");

                    results.add(
                        new ProjectWindow(
                            rs.getString("PROJECT_CODE"),
                            startDate == null ? null : startDate.toLocalDate(),
                            endDate == null ? null : endDate.toLocalDate()
                        )
                    );
                }
            }
        }

        return results;
    }

    public List<ProjectTasks> getProjectTasks(String projectCode) throws Exception {

        List<ProjectTasks> results = new ArrayList<>();

        try (
            var conn = dataSource.getConnection();
            var stmt = conn.prepareCall(
                "{ call Windmill.GetProjectTasks(?, ?) }"
            )
        ) {

            stmt.setString(1, projectCode);

            stmt.registerOutParameter(
                2,
                OracleTypes.CURSOR
            );

            stmt.execute();

            try (ResultSet rs = (ResultSet) stmt.getObject(2)) {

                while (rs.next()) {

                    results.add(
                        new ProjectTasks(
                            rs.getInt("TASK_ID"),
                            rs.getString("TASK_DESC"),
                            "Y".equals(rs.getString("TASK_COMPLETED"))
                        )
                    );
                }
            }
        }

        return results;
    }

    public void updateBatchStatus(
            String projectCode,
            String status) throws Exception {

        try (
            var conn = dataSource.getConnection();
            var stmt = conn.prepareCall(
                "{ call Windmill.UpdateBatchStatus(?, ?) }"
            )
        ) {

            stmt.setString(1, projectCode);
            stmt.setString(2, status);

            stmt.execute();
        }
    }

    public void addEligiblePortfolios(String projectCode) throws Exception {

        try (
            var conn = dataSource.getConnection();
            var stmt = conn.prepareCall(
                "{ call Windmill.AddEligibleportfolios(?) }"
            )
        ) {

            stmt.setString(1, projectCode);

            stmt.execute();
        }
    }

    public List<EligiblePortfolioReview> reviewEligiblePortfolios(String projectCode) throws Exception {

        List<EligiblePortfolioReview> results = new ArrayList<>();

        try (
            var conn = dataSource.getConnection();
            var stmt = conn.prepareCall(
                "{ call Windmill.reviewEligiblePortfolios(?, ?) }"
            )
        ) {

            stmt.setString(1, projectCode);

            stmt.registerOutParameter(
                2,
                OracleTypes.CURSOR
            );

            stmt.execute();

            try (ResultSet rs = (ResultSet) stmt.getObject(2)) {

                while (rs.next()) {

                    results.add(
                        new EligiblePortfolioReview(
                            rs.getString("PRODUCT_TYPE"),
                            rs.getInt("PORTFOLIOS_ADDED"),
                            rs.getLong("TOTAL_ELECTED_AMOUNT")
                        )
                    );
                }
            }
        }

        return results;
    }


}