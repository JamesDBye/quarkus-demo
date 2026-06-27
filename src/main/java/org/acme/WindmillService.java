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

            try (ResultSet rs =
                     (ResultSet) stmt.getObject(1)) {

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
}

