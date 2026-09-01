<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- registrarNino.jsp — elemento JSP con formulario HTML --%>
<form action="registrarNino" method="post">
    <input type="text" name="nombre" placeholder="Nombre del niño" required>
    <input type="number" name="edad" placeholder="Edad" required>
    <input type="text" name="grupo" placeholder="Grupo (ej: Grupo A)" required>
    <input type="text" name="acudiente" placeholder="Acudiente" required>
    <button type="submit">Guardar</button>
</form>