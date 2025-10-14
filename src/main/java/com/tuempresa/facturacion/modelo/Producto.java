package com.tuempresa.facturacion.modelo;
 
import java.math.*;

import javax.persistence.*;

import org.openxava.annotations.*;

import lombok.*;
 
@Entity @Getter @Setter
public class Producto {
 
    @Id @Column(length=9)
    int numero;
 
    @Column(length=50) @Required
    String descripcion;
    
    //Código para el Combobox
    @ManyToOne( 
            fetch=FetchType.LAZY, 
            optional=true) 
        @DescriptionsList 
        Categoria categoria; 
    
    //Uso de anotaciones
    @Money 
    BigDecimal precio; 
     
    @Files
    @Column(length=32) 
    String fotos;
     
    @TextArea 
    String observaciones;
}