package com.application.dto;
 
import lombok.Data;
 
@Data
public class AddressDetailsDTO {
    private String doorNo;
    private String street;
    private String landmark;
    private String area;
    private Integer cityId; // <-- Newly added field
    private Integer mandalId; // <-- Newly added field
    private Integer districtId; // <-- Newly added field
    private Integer pincode;
    private Integer stateId;
    private int createdBy;
    
}