package ${package}.product;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * DTOs (records) para separar el modelo de persistencia del contrato de la API.
 */
public class ProductDtos {

    /** Payload de entrada para crear/actualizar productos, con validación. */
    public record ProductRequest(
            @NotBlank(message = "El nombre es obligatorio")
            @Size(max = 255, message = "El nombre no puede superar 255 caracteres")
            String name,

            @Size(max = 500, message = "La descripción no puede superar 500 caracteres")
            String description,

            @NotNull(message = "El precio es obligatorio")
            @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
            BigDecimal price
    ) {
    }

    /** Representación de salida expuesta por la API. */
    public record ProductResponse(
            Long id,
            String name,
            String description,
            BigDecimal price
    ) {
        public static ProductResponse from(Product product) {
            return new ProductResponse(
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getPrice()
            );
        }
    }
}
