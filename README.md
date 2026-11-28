# SV EXPRESS
Frontend universitario de envíos nacionales. HTML5, CSS3, JavaScript y Bootstrap 5 por CDN.

## Ejecutar en Windows
1. Extrae el ZIP. En Visual Studio selecciona Archivo > Abrir > Carpeta y elige SV-Express.
2. Abre una terminal en esa carpeta. Con Python 3 instalado ejecuta `py -m http.server 8000` (o `python -m http.server 8000`).
3. Abre http://localhost:8000/login.html en Edge o Chrome. Mantén la terminal abierta. Ctrl+C detiene el servidor.
No requiere Java, MySQL ni npm. Se recomienda internet para Bootstrap; los estilos propios permiten trabajar sin CDN.

## Cuentas ficticias
admin, empleado, cliente; contraseña común: Demo1234. También se admite el correo de cada cuenta (admin@example.test, empleado@example.test, ana@example.test).

## Flujo
Registra cliente, registra envío seleccionando remitente, copia guía, actualiza estado, consulta seguimiento e historial. El administrador crea cuentas vinculadas a clientes o empleados existentes. El cliente ve únicamente envíos donde es remitente registrado. Los estados avanzan secuencialmente; no se eliminan registros.

## Archivos
login.html y dashboard.html: entradas. pages/: módulos. css/styles.css: identidad y responsive. js/store.js: persistencia y reglas. js/app.js: vistas, formularios y navegación.

## Limitaciones
Datos de prueba en localStorage, sesión en sessionStorage. No hay seguridad real, sincronización entre equipos ni backend. No usar datos personales reales ni contraseñas reales. Para reiniciar, cierra sesión y elimina la clave sv-express-v1 del almacenamiento local desde herramientas del navegador. No abras los HTML directamente como file://; usa un servidor local.
