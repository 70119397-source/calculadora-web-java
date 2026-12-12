const display = document.getElementById('display');
const expresion = document.getElementById('expresion');
const alertaError = document.getElementById('mensaje-error');
const listaHistorial = document.getElementById('lista-historial');
const btnLimpiarHistorial = document.getElementById('btn-limpiar-historial');
const contadorOps = document.getElementById('contador-ops');

let valorActual = '0';
let primerOperando = null;
let operacionActual = null;
let reiniciarPantalla = false;
let totalOperaciones = 0;

const simbolos = {
    sumar: '+',
    restar: '−',
    multiplicar: '×',
    dividir: '÷'
};

function mostrarError(texto) {
    alertaError.textContent = `⚠ ${texto}`;
    alertaError.hidden = false;
}

function ocultarError() {
    alertaError.hidden = true;
    alertaError.textContent = '';
}

function actualizarPantalla() {
    display.textContent = valorActual;
}

function actualizarContador() {
    contadorOps.textContent = totalOperaciones === 1
        ? '1 operación'
        : `${totalOperaciones} operaciones`;
}

function ingresarNumero(digito) {
    ocultarError();
    if (reiniciarPantalla) {
        valorActual = digito === '.' ? '0.' : digito;
        reiniciarPantalla = false;
        actualizarPantalla();
        return;
    }
    if (digito === '.' && valorActual.includes('.')) return;
    if (valorActual === '0' && digito !== '.') {
        valorActual = digito;
    } else {
        valorActual += digito;
    }
    actualizarPantalla();
}

function seleccionarOperacion(op) {
    ocultarError();
    primerOperando = parseFloat(valorActual);
    operacionActual = op;
    expresion.textContent = `${primerOperando} ${simbolos[op]}`;
    reiniciarPantalla = true;
}

async function ejecutarCalculo() {
    if (operacionActual === null || primerOperando === null) return;

    const segundoOperando = parseFloat(valorActual);
    const simbolo = simbolos[operacionActual];

    try {
        const url = `/api/calcular?a=${encodeURIComponent(primerOperando)}&b=${encodeURIComponent(segundoOperando)}&op=${encodeURIComponent(operacionActual)}`;
        const respuesta = await fetch(url);
        const datos = await respuesta.json();

        if (!respuesta.ok) {
            mostrarError(datos.error || 'Error al realizar el cálculo.');
            return;
        }

        const resultadoFormateado = Number.isInteger(datos.resultado)
            ? datos.resultado.toString()
            : Number(datos.resultado.toFixed(6)).toString();

        expresion.textContent = `${primerOperando} ${simbolo} ${segundoOperando} =`;
        valorActual = resultadoFormateado;
        actualizarPantalla();
        agregarAlHistorial(`${primerOperando} ${simbolo} ${segundoOperando}`, resultadoFormateado);

        primerOperando = null;
        operacionActual = null;
        reiniciarPantalla = true;
    } catch (error) {
        mostrarError('No se pudo conectar con el servidor Java.');
    }
}

function limpiarTodo() {
    ocultarError();
    valorActual = '0';
    primerOperando = null;
    operacionActual = null;
    reiniciarPantalla = false;
    expresion.innerHTML = ' ';
    actualizarPantalla();
}

function borrarUltimo() {
    ocultarError();
    if (reiniciarPantalla) return;
    valorActual = valorActual.length > 1 ? valorActual.slice(0, -1) : '0';
    actualizarPantalla();
}

function agregarAlHistorial(formula, resultado) {
    const itemVacio = listaHistorial.querySelector('.vacio');
    if (itemVacio) itemVacio.remove();

    totalOperaciones++;
    actualizarContador();

    const hora = new Date().toLocaleTimeString('es-PE', { hour: '2-digit', minute: '2-digit' });
    const li = document.createElement('li');
    li.className = 'item-op';
    li.title = 'Haz clic para reutilizar este resultado';
    li.innerHTML = `
        <span class="op-formula">${formula} = <strong>${resultado}</strong></span>
        <span class="op-hora">${hora}</span>
    `;

    li.addEventListener('click', () => {
        ocultarError();
        valorActual = resultado;
        reiniciarPantalla = false;
        actualizarPantalla();
    });

    listaHistorial.prepend(li);
}

document.querySelectorAll('.btn-numero').forEach(btn => {
    btn.addEventListener('click', () => ingresarNumero(btn.dataset.num));
});

document.querySelectorAll('.btn-operador').forEach(btn => {
    btn.addEventListener('click', () => seleccionarOperacion(btn.dataset.op));
});

document.querySelector('[data-accion="calcular"]').addEventListener('click', ejecutarCalculo);
document.querySelector('[data-accion="limpiar"]').addEventListener('click', limpiarTodo);
document.querySelector('[data-accion="borrar"]').addEventListener('click', borrarUltimo);

btnLimpiarHistorial.addEventListener('click', () => {
    totalOperaciones = 0;
    actualizarContador();
    listaHistorial.innerHTML = `
        <li class="vacio">
            <span class="vacio-icono">🧾</span>
            <p>Aún no hay cálculos.</p>
            <small>Las operaciones procesadas en Java aparecerán aquí.</small>
        </li>
    `;
});

// Soporte para teclado físico
document.addEventListener('keydown', (e) => {
    if (e.key >= '0' && e.key <= '9') ingresarNumero(e.key);
    else if (e.key === '.') ingresarNumero('.');
    else if (e.key === '+') seleccionarOperacion('sumar');
    else if (e.key === '-') seleccionarOperacion('restar');
    else if (e.key === '*') seleccionarOperacion('multiplicar');
    else if (e.key === '/') {
        e.preventDefault();
        seleccionarOperacion('dividir');
    } else if (e.key === 'Enter' || e.key === '=') {
        e.preventDefault();
        ejecutarCalculo();
    } else if (e.key === 'Backspace') borrarUltimo();
    else if (e.key === 'Escape') limpiarTodo();
});