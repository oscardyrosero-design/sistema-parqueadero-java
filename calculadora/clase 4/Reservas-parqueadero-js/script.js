const cupos = document.querySelectorAll(".cupo");
const libresSpan = document.getElementById("libres");
const ocupadosSpan = document.getElementById("ocupados");
const botonFiltro = document.getElementById("filtro");

let filtroActivo = false;

function actualizarContador() {
    const libres = document.querySelectorAll(".libre").length;
    const ocupados = document.querySelectorAll(".ocupado").length;

    libresSpan.textContent = libres;
    ocupadosSpan.textContent = ocupados;
}

cupos.forEach(cupo => {
    cupo.addEventListener("click", () => {

        if (cupo.classList.contains("ocupado")) {
            alert("Este cupo ya está ocupado");
        } else {
            cupo.classList.remove("libre");
            cupo.classList.add("ocupado");
            alert("Cupo reservado exitosamente");
            actualizarContador();
        }

    });
});

botonFiltro.addEventListener("click", () => {
    filtroActivo = !filtroActivo;

    cupos.forEach(cupo => {
        if (filtroActivo && cupo.classList.contains("ocupado")) {
            cupo.classList.add("oculto");
        } else {
            cupo.classList.remove("oculto");
        }
    });

    botonFiltro.textContent = filtroActivo 
        ? "Mostrar todos" 
        : "Mostrar solo disponibles";
});
// Seleccionamos todos los cupos
const cupos = document.querySelectorAll(".cupo");

// Función para actualizar el contador
function actualizarContador() {
    const libres = document.querySelectorAll(".libre").length;
    const ocupados = document.querySelectorAll(".ocupado").length;

    libresSpan.textContent = libres;
    ocupadosSpan.textContent = ocupados;
}