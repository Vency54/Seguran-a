/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package my.company.demonstracaoxss;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/avisos")
public class AvisosServlet extends HttpServlet {

    // Lista compartilhada entre os usuários da aplicação
   static final List<String> avisos =
        new CopyOnWriteArrayList<>();
   
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        var out = response.getWriter();

        out.println("""
            <!DOCTYPE html>
            <html lang="pt-BR">
            <head>
                <meta charset="UTF-8">
                <title>Avisos Corporativos</title>
                <style>
                    body {
                        font-family: Arial;
                        background: #eef1f5;
                        margin: 40px;
                    }

                    main {
                        background: white;
                        max-width: 700px;
                        margin: auto;
                        padding: 30px;
                        border-radius: 10px;
                    }

                    textarea {
                        width: 100%;
                        height: 100px;
                        box-sizing: border-box;
                    }

                    .aviso {
                        background: #f1f3f5;
                        padding: 15px;
                        margin-top: 15px;
                        border-radius: 6px;
                    }
                </style>
            </head>
            <body>
            <main>
                <h1>Portal Corporativo</h1>

                <h2>Publicar aviso</h2>

                <form method="POST">
                    <textarea name="aviso"
                        placeholder="Digite seu aviso..."
                        required></textarea>
                    <br><br>
                    <button type="submit">Publicar aviso</button>
                </form>

                <hr>

                <h2>Avisos publicados</h2>
            """);

        for (String aviso : avisos) {
            out.println("<div class='aviso'>");
            out.println(aviso);
            out.println("</div>");
        }

        out.println("""
            </main>
            </body>
            </html>
            """);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String aviso = request.getParameter("aviso");

        if (aviso != null && !aviso.isBlank()) {
            avisos.add(aviso);
        }

        response.sendRedirect(
            request.getContextPath() + "/avisos"
        );
    }
}