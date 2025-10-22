# Endpoints

Guardar Persona (POST) -> http://localhost:8080/api/personas

{
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan.perez@email.com",
  "telefono": "123456789",
  "fecha_nacimiento": "1990-05-15"
}

Listar todas las personas (GET) -> http://localhost:8080/api/personas

Actualizar persona por ID (PUT) -> http://localhost:8080/api/personas/1

{
  "nombre": "María Belén",
  "apellido": "González",
  "correo": "mariabelen@example.com",
  "telefono": "1199887766",
  "fecha_nacimiento": "1995-07-20"
}

Eliminar persona por ID (DELETE) -> http://localhost:8080/api/personas/1
