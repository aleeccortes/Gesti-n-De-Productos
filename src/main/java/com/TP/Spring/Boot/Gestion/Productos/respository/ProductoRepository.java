package com.TP.Spring.Boot.Gestion.Productos.respository;

import com.TP.Spring.Boot.Gestion.Productos.model.Categoria;
import com.TP.Spring.Boot.Gestion.Productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto,Long> {

    List<Producto> findByCategoria(Categoria categoria);

}
