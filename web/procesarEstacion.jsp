<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="logica.EstacionMeteorologica" %>
<%@ page import="logica.EstacionesCollection" %>
<%@ page import="java.util.ArrayList" %>
<%
    EstacionesCollection col = EstacionesCollection.getInstance();

    String nom = request.getParameter("nombre");
    String ciu = request.getParameter("ciudad");
    String temp = request.getParameter("temperatura");

    if(nom != null && ciu != null && temp != null){
        double t = Double.parseDouble(temp);
        EstacionMeteorologica e = new EstacionMeteorologica(nom,ciu,t);
        col.agregarEstacion(e);
    }

    ArrayList<EstacionMeteorologica> lista = col.getEstaciones();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Estaciones</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
    <h1>Estaciones Registradas</h1>

    <table border="1">
        <tr>
            <th>Nombre</th>
            <th>Ciudad</th>
            <th>Temperatura</th>
        </tr>
        <%
            for(int i=0; i<lista.size(); i++){
                EstacionMeteorologica est = lista.get(i);
        %>
        <tr>
            <td><%= est.getNombre() %></td>
            <td><%= est.getCiudad() %></td>
            <td><%= est.getTemperatura() %></td>
        </tr>
        <% } %>
    </table>

    <%
        if(!lista.isEmpty()){
            EstacionMeteorologica min = col.getMinima();
            EstacionMeteorologica max = col.getMaxima();
            double prom = col.getPromedio();
    %>
    <p>Mínima: <%= min.getCiudad() %> - <%= min.getTemperatura() %></p>
    <p>Máxima: <%= max.getCiudad() %> - <%= max.getTemperatura() %></p>
    <p>Promedio: <%= prom %></p>
    <% } %>

    <p><a href="index.html">Agregar otra</a></p>
</body>
</html>