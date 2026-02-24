package com.ibm.digicusthub.dto;

import lombok.Data;

@Data
public class OtpValidateDTO {

    private int otpData;    // OTP entered by user
    private String otpType; // Type of OTP (email or mobile)
    private String identityData; // Email or mobile number associated with the OTP
	/**
	 * @return the otpData
	 */
	public int getOtpData() {
		return otpData;
	}
	/**
	 * @param otpData the otpData to set
	 */
	public void setOtpData(int otpData) {
		this.otpData = otpData;
	}
	/**
	 * @return the otpType
	 */
	public String getOtpType() {
		return otpType;
	}
	/**
	 * @param otpType the otpType to set
	 */
	public void setOtpType(String otpType) {
		this.otpType = otpType;
	}
	/**
	 * @return the identityData
	 */
	public String getIdentityData() {
		return identityData;
	}
	/**
	 * @param identityData the identityData to set
	 */
	public void setIdentityData(String identityData) {
		this.identityData = identityData;
	}
	public OtpValidateDTO(int otpData, String otpType, String identityData) {
		super();
		this.otpData = otpData;
		this.otpType = otpType;
		this.identityData = identityData;
	}
	public OtpValidateDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

    
}
