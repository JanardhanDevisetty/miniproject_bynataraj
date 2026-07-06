package com.nt.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name ="TRAVALER_INFO")
@NoArgsConstructor
@AllArgsConstructor
public class Traveller {
	@Id
	@SequenceGenerator(name = "gen1",sequenceName = "TID_SEQ",initialValue = 100,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
	private Integer tid;
	
	@Column(length=30)
	private String tname;
	@Column(length=30)
	private String taddrs;
	
	private LocalDate dob;
	
	private Long mobileno;
	
	
	
	
	
}
