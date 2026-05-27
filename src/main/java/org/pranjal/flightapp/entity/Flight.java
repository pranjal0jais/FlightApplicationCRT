package org.pranjal.flightapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.aspectj.bridge.IMessage;
import org.hibernate.validator.constraints.Length;

@Entity
@Data
@Table(name = "flights")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Length(max = 30, message = "Carrier max length 30 characters")
    @NotBlank
    @Column(length = 30)
    private String carrier;

    @Length(max = 50, message = "Source max length 50 characters")
    @NotBlank
    @Column(length = 50)
    private String source;

    @Length(max = 50, message = "Destination max length 50 characters")
    @NotBlank
    @Column(length = 50)
    private String destination;

    @Min(value = 1, message = "Minimum value of cost should be greater than 0")
    @NotNull
    private double cost;
}
