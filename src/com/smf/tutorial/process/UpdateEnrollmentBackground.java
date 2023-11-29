package com.smf.tutorial.process;

import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.openbravo.dal.service.OBCriteria;
import org.openbravo.dal.service.OBDal;
import org.openbravo.scheduling.ProcessBundle;
import org.openbravo.service.db.DalBaseProcess;

import com.smf.tutorial.data.StudentEnrollment;

public class UpdateEnrollmentBackground extends DalBaseProcess {
  private static final Logger LOG = Logger.getLogger(UpdateEnrollmentBackground.class);

  @Override
  protected void doExecute(ProcessBundle bundle) throws Exception {
    try {
      Date now = new Date();

      // Create a criteria to fetch all student enrollments
      final OBCriteria<StudentEnrollment> STUDENTSCOURSE = OBDal.getInstance()
          .createCriteria(StudentEnrollment.class);
      final List<StudentEnrollment> STUDENTSCOURSELIST = STUDENTSCOURSE.list();

      for (StudentEnrollment studentCourse : STUDENTSCOURSELIST) {
        // Check if the course end date is less than the current one
        if (studentCourse.getEndCourseDate().getTime() < now.getTime()) {
          // Remove the student enrollment
          OBDal.getInstance().remove(studentCourse);
          OBDal.getInstance().flush();
        }
      }
    } catch (Exception e) {
      LOG.error(
          "Unexpected error calculating and updating the Expiration Date: " + e.getMessage(), e);
    }
  }
}
