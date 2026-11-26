package org.example.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "Equipo")
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "categoria")
    private String categoria;

    @Column(name = "disponible")
    private Boolean disponible;

    @OneToMany( mappedBy = "equipo")
    private List<Compra> compras = new ArrayList<>();

    public void addCompra(Compra compra){
        compra.setEquipo(this);
        this.compras.add(compra);
    }

    public void removeCompra(Compra compra){
        compra.setEquipo(null);
        this.compras.remove(compra);
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", disponible=" + disponible +
                '}';
    }
}