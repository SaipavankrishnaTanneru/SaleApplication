package com.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for representing StudentConcessionType data.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentConcessionDetailsDTO {

    private int studentConcessionTypeId;

       private int academicYearId;

//    private int studentAdmissionId;

    private float concessionAmount;

    private int concessionIssuedBy; // Likely an employee or user ID

    private int concessionAuthorisedBy; // Likely an employee or user ID

    /**
     * The ID for the related ConcessionType entity.
     */
    private Integer concessionTypeId;

    /**
     * The ID for the related ConcessionReason entity.
     */
    private Integer concessionReasonId;
    private Integer CreatedBy;
    
}