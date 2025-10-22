create database formulario;
use formulario;

create table persona(
    id int primary key auto_increment,
    nombre varchar(45) not null,
    apellido varchar(45) not null,
    correo varchar(30) not null,
    telefono int not null,
    fecha_nacimiento date not null
);

select * from persona;