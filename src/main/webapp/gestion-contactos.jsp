<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="layout/header.jsp" %>

<div class="row g-4">
    <div class="col-12">
        <h1 class="mb-4">Registro de Contactos</h1>
    </div>

    <div class="col-md-7">
        <div class="row">
            <h4 class="text-secondary col-6">Lista de contactos registrados</h4>
            <a href="contacto" class="btn btn-primary col-6 text-center carga">
                <i class="bi bi-arrow-clockwise"></i> Cargar contactos
            </a>
        </div>

        <c:choose>
            <c:when test="${empty listaContactos}">
                <div class="alert alert-info text-center mt-4" role="alert">
                    <i class="bi bi-info-circle-fill"></i> No hay contactos registrados.
                </div>
            </c:when>

            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-striped table-hover mt-4 align-middle">
                        <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Nombre(s)</th>
                            <th>Apellidos</th>
                            <th>Teléfono</th>
                            <th>Teléfono alternativo</th>
                            <th>Correo electrónico</th>
                            <th>Red social</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${listaContactos}" var="contacto">
                            <tr>
                                <td><strong>${contacto.ID}</strong></td>
                                <td>${contacto.nombres}</td>
                                <td>${contacto.apellidos}</td>
                                <td>${contacto.telefono}</td>
                                <td>${contacto.telefonoAlternativo}</td>
                                <td>${contacto.correo}</td>
                                <td>${contacto.redSoscial}</td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <!-- Formulario -->
    <div class="col-md-5">
        <div class="card shadow-sm">
            <div class="card-body">
                <h4 class="card-title text-primary mb-4">
                    <i class="bi bi-person-plus-fill"></i> Registrar nuevo contacto
                </h4>

                <form action="contacto" method="POST">
                    <input type="hidden" name="action" value="create">


                    <div class="mb-3">
                        <label for="nombres" class="form-label">Nombre o nombres</label>
                        <input type="text" class="form-control" id="nombres" name="nombres"
                               placeholder="Ej: Juan Carlos" required>
                    </div>

                    <div class="mb-3">
                        <label for="apellidos" class="form-label">Apellidos</label>
                        <input type="text" class="form-control" id="apellidos" name="apellidos"
                               placeholder="Ej: Pérez López" required>
                    </div>

                    <div class="mb-3">
                        <label for="telefono" class="form-label">Teléfono</label>
                        <input type="tel" class="form-control" id="telefono" name="telefono"
                               placeholder="Ej: 7771234567" required>
                    </div>

                    <div class="mb-3">
                        <label for="telefonoAlternativo" class="form-label">Teléfono alternativo</label>
                        <input type="tel" class="form-control" id="telefonoAlternativo"
                               name="telefonoAlternativo" placeholder="Ej: 7779876543">
                    </div>

                    <div class="mb-3">
                        <label for="correo" class="form-label">Correo electrónico</label>
                        <input type="email" class="form-control" id="correo" name="correo"
                               placeholder="Ej: ejemplo@gmail.com" required>
                    </div>

                    <div class="mb-4">
                        <label for="redSocial" class="form-label">Red social</label>
                        <input type="text" class="form-control" id="redSocial" name="redSocial"
                               placeholder="Ej: @usuarioInstagram o Facebook">
                    </div>

                    <div class="d-grid">
                        <button type="submit" class="btn btn-primary carga">
                            <i class="bi bi-save"></i> Guardar contacto
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="layout/footer.jsp" %>