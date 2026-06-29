const formulario = document.getElementById("formulario");

formulario.addEventListener("submit", function(e) {
  e.preventDefault();

  limpiarErrores();

  let valido = true;

  const nombre     = document.getElementById("nombre").value.trim();
  const descripcion = document.getElementById("descripcion").value.trim();
  const condicion  = document.querySelector('input[name="condicion"]:checked');
  const categoria  = document.getElementById("categoria").value;
  const confirmar  = document.getElementById("confirmar").checked;

  // Validamos el nombre con 
  if (nombre === "") {
    mostrarError("nombre", "El nombre del producto es obligatorio.");
    valido = false;
  } else if (nombre.length < 3) {
    mostrarError("nombre", "El nombre debe tener al menos 3 caracteres.");
    valido = false;
  }

  // Validar descripción
  if (descripcion === "") {
    mostrarError("descripcion", "La descripción es obligatoria.");
    valido = false;
  }

  // Validar radio
  if (!condicion) {
    mostrarError("condicion", "Selecciona la condición del artículo.");
    valido = false;
  }

  // Validar select
  if (categoria === "") {
    mostrarError("categoria", "Selecciona una categoría.");
    valido = false;
  }

  if (!confirmar) {
    mostrarError("confirmar", "Debes confirmar la autenticidad del artículo.");
    valido = false;
  }

  if (valido) {
    agregarFila(nombre, categoria, condicion.value, descripcion);
    formulario.reset();
  }
});

function mostrarError(campo, mensaje) {
  const input = document.getElementById(campo);
  const errorDiv = document.getElementById("error-" + campo);
  if (input) input.classList.add("error-input");
  if (errorDiv) errorDiv.textContent = mensaje;
}

function limpiarErrores() {
  const inputs = formulario.querySelectorAll("input[type='text'], textarea, select");
  inputs.forEach(function(input) {
    input.classList.remove("error-input");
  });
  const errores = formulario.querySelectorAll(".mensaje-error");
  errores.forEach(function(e) {
    e.textContent = "";
  });
}
// no me funcionaba esta parte y usé IA para entenderle, solo que se me sigue enredando la parte de la fila ;__;
function agregarFila(nombre, categoria, condicion, descripcion) {
  document.getElementById("sin-registros").style.display = "none";
  const tabla = document.getElementById("tabla");
  tabla.style.display = "table";

  const fila = document.createElement("tr");
  fila.innerHTML =
    "<​td>" + nombre + "<​/td>" +
    "<​td>" + categoria + "<​/td>" +
    "<​td>" + condicion + "<​/td>" +
    "<​td>" + descripcion + "<​/td>";

  document.getElementById("cuerpo-tabla").appendChild(fila);
}