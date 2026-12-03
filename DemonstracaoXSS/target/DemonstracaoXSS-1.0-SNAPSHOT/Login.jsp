<%-- 
    Document   : Login
    Created on : 3 de dez. de 2026, 13:24:39
    Author     : User
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Portal Corporativo - Login</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background: #eef1f5;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }

        .login-container {
            background: white;
            width: 380px;
            padding: 35px;
            border-radius: 12px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            color: #243447;
            font-size: 25px;
        }

        p {
            text-align: center;
            color: #777;
            font-size: 14px;
        }

        label {
            display: block;
            margin-top: 20px;
            margin-bottom: 7px;
            color: #333;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }

        button {
            width: 100%;
            padding: 12px;
            margin-top: 25px;
            border: none;
            border-radius: 6px;
            background: #2563eb;
            color: white;
            font-size: 16px;
            cursor: pointer;
        }

        button:hover {
            background: #1d4ed8;
        }

        .footer {
            margin-top: 25px;
            font-size: 12px;
            color: #999;
            text-align: center;
        }
    </style>
</head>

<body>

    <div class="login-container">

        <h1>Portal Corporativo</h1>
        <p>Acesso ao sistema interno</p>

        <form action="#" method="POST">

            <label for="usuario">Usuário</label>
            <input type="text"
                   id="usuario"
                   name="usuario"
                   placeholder="Digite seu usuário">

            <label for="senha">Senha</label>
            <input type="password"
                   id="senha"
                   name="senha"
                   placeholder="Digite sua senha">

            <button type="submit">Entrar</button>

        </form>

        <div class="footer">
            Sistema interno - Acesso restrito
        </div>

    </div>

</body>
</html>
