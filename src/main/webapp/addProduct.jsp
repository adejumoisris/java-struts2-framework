<%@ taglib prefix="s" uri="/struts-tags" %>
<%--
  Created by IntelliJ IDEA.
  User: deca
  Date: 11/09/2025
  Time: 3:42 pm
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> Add New Product </title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div align="center">
    <h2>Add New Product</h2>
    <s:form action="addAction" class="formTable">
        <s:textfield name="productId" label="Product Id" class="formTextField"/>
        <s:textfield name="productName" label="Product Name" class="formTextField"/>
        <s:textfield name="productCategory" label="Product Category" class="formTextField"/>
        <s:textfield name="productPrice" label="Product Price" class="formTextField"/>
        <s:submit value="Add Product" class="actionBtn"/>
    </s:form>
</div>

</body>
</html>
