package za.ac.tut.web;

import java.io.IOException;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.model.bl.StudentFacadeLocal;
import za.ac.tut.model.entity.Student;

public class ControllerServlet extends HttpServlet {

    @EJB
    private StudentFacadeLocal studentFacade;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");
        String url = "menu.html";

        if (op == null) {
            forward(request, response, url);
            return;
        }

        if (!isAllowed(request, op)) {
            forward(request, response, "access_denied.jsp");
            return;
        }

        if (op.equals("add_student")) {
            Long id = Long.parseLong(request.getParameter("id"));
            String name = request.getParameter("name");
            Integer mark = Integer.parseInt(request.getParameter("mark"));

            Student student = new Student(id, name, mark);
            studentFacade.create(student);

            url = "add_student_outcome.jsp";
        } else if (op.equals("view_students")) {
            List<Student> students = studentFacade.findAll();
            request.setAttribute("students", students);

            url = "view_students_outcome.jsp";
        } else if (op.equals("view_passed")) {
            List<Student> students = studentFacade.getPassedStudents();
            request.setAttribute("students", students);

            url = "view_students_outcome.jsp";
        } else if (op.equals("view_failed")) {
            List<Student> students = studentFacade.getFailedStudents();
            request.setAttribute("students", students);

            url = "view_students_outcome.jsp";
        } else if (op.equals("pass_rate")) {
            Double passRate = studentFacade.getPassRate();
            request.setAttribute("passRate", passRate);

            url = "view_pass_rate_outcome.jsp";
        } else if (op.equals("avg_mark")) {
            Double avgMark = studentFacade.getAvgMark();
            request.setAttribute("avgMark", avgMark);

            url = "view_avg_mark_outcome.jsp";
        } else if (op.equals("best_student")) {
            Student student = studentFacade.getBestStudent();
            request.setAttribute("student", student);

            url = "view_best_student_outcome.jsp";
        } else if (op.equals("range")) {
            Integer minMark = Integer.parseInt(request.getParameter("minMark"));
            Integer maxMark = Integer.parseInt(request.getParameter("maxMark"));

            if (minMark > maxMark) {
                Integer temp = minMark;
                minMark = maxMark;
                maxMark = temp;
            }

            List<Student> students = studentFacade.getStudentsWithinMarksRange(minMark, maxMark);
            request.setAttribute("students", students);

            url = "view_students_outcome.jsp";
        }

        forward(request, response, url);
    }

    private boolean isAllowed(HttpServletRequest request, String op) {
        if (op.equals("add_student") || op.equals("view_students")) {
            return request.isUserInRole("tutor") || request.isUserInRole("lecturer");
        }

        if (op.equals("view_passed")
                || op.equals("view_failed")
                || op.equals("pass_rate")
                || op.equals("avg_mark")
                || op.equals("best_student")
                || op.equals("range")) {
            return request.isUserInRole("lecturer");
        }

        return false;
    }

    private void forward(HttpServletRequest request, HttpServletResponse response, String url)
            throws ServletException, IOException {
        RequestDispatcher disp = request.getRequestDispatcher(url);
        disp.forward(request, response);
    }
}
