package com.eazybytes.loans.function;

import java.util.function.Consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.eazybytes.common.dto.MobileNumberUpdateDto;
import com.eazybytes.loans.service.ILoansService;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class LoanFunction {
	
	@Bean
	public Consumer<MobileNumberUpdateDto> updateLoanMobileNumber(ILoansService iLoansService)
	{
		return (mobileNumberUpdateDto) -> {
			 log.info("Received  updateLoanMobileNumber request  for the details: {}", mobileNumberUpdateDto);
			 iLoansService.updateMobileNumber(mobileNumberUpdateDto);
			
		};
	}
}
