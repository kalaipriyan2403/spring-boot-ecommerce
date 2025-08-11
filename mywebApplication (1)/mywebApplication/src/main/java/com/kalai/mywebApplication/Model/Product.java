package com.kalai.mywebApplication.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Component
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int prodId;
    private String prodName;
    private String prodBrand;
    private String proddesc;
    private BigDecimal pordcost;
    private int prodQuantity;
    private String  prodAvailable;
    @JsonFormat(shape =JsonFormat.Shape.STRING,pattern = "dd-MM-yyyy")
    private Date prodReleaseDate;
    private String prodCategory;

    @Override
    public String toString() {
        return "Product{" +
                "prodId=" + prodId +
                ", prodName='" + prodName + '\'' +
                ", prodBrand='" + prodBrand + '\'' +
                ", proddesc='" + proddesc + '\'' +
                ", pordcost=" + pordcost +
                ", prodQuantity=" + prodQuantity +
                ", prodAvailable=" + prodAvailable +
                ", prodReleaseDate=" + prodReleaseDate +
                ", prodCategory='" + prodCategory + '\'' +
                '}';
    }
}
