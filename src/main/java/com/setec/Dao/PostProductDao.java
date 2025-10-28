package com.setec.Dao;

import org.springframework.web.multipart.MultipartFile;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostProductDao {
	private String name;
	private double price;
	private int qty;
	private MultipartFile imageFile;
}
