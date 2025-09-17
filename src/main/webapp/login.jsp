<%--
  Created by IntelliJ IDEA.
  User: deca
  Date: 11/09/2025
  Time: 1:06 pm
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
  <head>
    <title>Login Form</title>
    <link rel="stylesheet" href="style.css">
  </head>
  <body>

  <div align="center">
    <h2>Login</h2>
    <s:form action="loginAction" class="loginForm">
      <s:textfield name="userName" label="User Name" class="formTextField" />
      <s:password name="password" label="Password" class="formTextField" />
      <s:submit value="Login" class="actionBtn" />
    </s:form>
  </div>
  
  </body>
</html>
