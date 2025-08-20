-- Autores
INSERT INTO autores (id, nombre, anio_nacimiento, anio_muerte) VALUES
 (1, 'Gabriel Garcia Marquez', 1927, 2014),
 (2, 'Isabel Allende', 1942, NULL),
 (3, 'Julio Cortazar', 1914, 1984);

-- Libros (autor_id referencia a los ids anteriores)
INSERT INTO libros (id, titulo, idioma, autor_id) VALUES
 (1, 'Cien años de soledad', 'es', 1),
 (2, 'El amor en los tiempos del cólera', 'es', 1),
 (3, 'La casa de los espíritus', 'es', 2),
 (4, 'Rayuela', 'es', 3),
 (5, 'Of Love and Other Demons', 'en', 1);
