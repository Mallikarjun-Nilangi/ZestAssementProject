package com.zestIndia;

import com.zestIndia.dto.ProductRequest;
import com.zestIndia.dto.ProductResponse;
import com.zestIndia.entity.Product;
import com.zestIndia.repository.ProductRepository;
import com.zestIndia.services.Impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class ZestindiaAssessmentApplicationTests {


	@Mock
	private ProductRepository repository;

	@InjectMocks
	private ProductServiceImpl service;

	@Test
	void testCreateProduct() {

		ProductRequest request = new ProductRequest();
		request.setProductName("Test");

		Product saved = new Product();
		saved.setId(1L);
		saved.setProductName("Test");

//		when(repository.save(any(Product.class))).thenReturn(saved);
//
//		ProductResponse response = service.create(request);
//
//		assertEquals("Test", response.getProductName());
	}

}
