package com.ibm.digicusthub.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name="customer_details")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String firstName;
    private String middleName;
    private String lastName;

    private Date dob;

    private String gender;

    @Column(unique = true)
    private String panCardDetails;

    @Column(unique = true)
    private String aadharCardDetails;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String mobNo;

    private boolean isMobileVerified;
    private boolean isEmailVerified;

    @Lob
    @Column(name="aadhar_docs", columnDefinition = "LONGBLOB")
    private byte[] aadharDocs;

    @Lob
    @Column(name="pancard_docs", columnDefinition = "LONGBLOB")
    private byte[] pancardDocs;

    @Lob
    @Column(name="addressVerification_docs", columnDefinition = "LONGBLOB")
    private byte[] addressDocs;

    @Lob
    @Column(name="signature", columnDefinition = "LONGBLOB")
    private byte[] signature;


    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<OtpDetailsEntity> otpDetails;


	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}


	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}


	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}


	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	/**
	 * @return the middleName
	 */
	public String getMiddleName() {
		return middleName;
	}


	/**
	 * @param middleName the middleName to set
	 */
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}


	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}


	/**
	 * @param lastName the lastName to set
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	/**
	 * @return the dob
	 */
	public Date getDob() {
		return dob;
	}


	/**
	 * @param dob the dob to set
	 */
	public void setDob(Date dob) {
		this.dob = dob;
	}


	/**
	 * @return the gender
	 */
	public String getGender() {
		return gender;
	}


	/**
	 * @param gender the gender to set
	 */
	public void setGender(String gender) {
		this.gender = gender;
	}


	/**
	 * @return the panCardDetails
	 */
	public String getPanCardDetails() {
		return panCardDetails;
	}


	/**
	 * @param panCardDetails the panCardDetails to set
	 */
	public void setPanCardDetails(String panCardDetails) {
		this.panCardDetails = panCardDetails;
	}


	/**
	 * @return the aadharCardDetails
	 */
	public String getAadharCardDetails() {
		return aadharCardDetails;
	}


	/**
	 * @param aadharCardDetails the aadharCardDetails to set
	 */
	public void setAadharCardDetails(String aadharCardDetails) {
		this.aadharCardDetails = aadharCardDetails;
	}


	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}


	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}


	/**
	 * @return the mobNo
	 */
	public String getMobNo() {
		return mobNo;
	}


	/**
	 * @param mobNo the mobNo to set
	 */
	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}


	/**
	 * @return the isMobileVerified
	 */
	public boolean isMobileVerified() {
		return isMobileVerified;
	}


	/**
	 * @param isMobileVerified the isMobileVerified to set
	 */
	public void setMobileVerified(boolean isMobileVerified) {
		this.isMobileVerified = isMobileVerified;
	}


	/**
	 * @return the isEmailVerified
	 */
	public boolean isEmailVerified() {
		return isEmailVerified;
	}


	/**
	 * @param isEmailVerified the isEmailVerified to set
	 */
	public void setEmailVerified(boolean isEmailVerified) {
		this.isEmailVerified = isEmailVerified;
	}


	/**
	 * @return the aadharDocs
	 */
	public byte[] getAadharDocs() {
		return aadharDocs;
	}


	/**
	 * @param aadharDocs the aadharDocs to set
	 */
	public void setAadharDocs(byte[] aadharDocs) {
		this.aadharDocs = aadharDocs;
	}


	/**
	 * @return the pancardDocs
	 */
	public byte[] getPancardDocs() {
		return pancardDocs;
	}


	/**
	 * @param pancardDocs the pancardDocs to set
	 */
	public void setPancardDocs(byte[] pancardDocs) {
		this.pancardDocs = pancardDocs;
	}


	/**
	 * @return the addressDocs
	 */
	public byte[] getAddressDocs() {
		return addressDocs;
	}


	/**
	 * @param addressDocs the addressDocs to set
	 */
	public void setAddressDocs(byte[] addressDocs) {
		this.addressDocs = addressDocs;
	}


	/**
	 * @return the signature
	 */
	public byte[] getSignature() {
		return signature;
	}


	/**
	 * @param signature the signature to set
	 */
	public void setSignature(byte[] signature) {
		this.signature = signature;
	}


	/**
	 * @return the otpDetails
	 */
	public List<OtpDetailsEntity> getOtpDetails() {
		return otpDetails;
	}


	/**
	 * @param otpDetails the otpDetails to set
	 */
	public void setOtpDetails(List<OtpDetailsEntity> otpDetails) {
		this.otpDetails = otpDetails;
	}


	public CustomerDetailsEntity(long id, String firstName, String middleName, String lastName, Date dob, String gender,
			String panCardDetails, String aadharCardDetails, String email, String mobNo, boolean isMobileVerified,
			boolean isEmailVerified, byte[] aadharDocs, byte[] pancardDocs, byte[] addressDocs, byte[] signature,
			List<OtpDetailsEntity> otpDetails) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.dob = dob;
		this.gender = gender;
		this.panCardDetails = panCardDetails;
		this.aadharCardDetails = aadharCardDetails;
		this.email = email;
		this.mobNo = mobNo;
		this.isMobileVerified = isMobileVerified;
		this.isEmailVerified = isEmailVerified;
		this.aadharDocs = aadharDocs;
		this.pancardDocs = pancardDocs;
		this.addressDocs = addressDocs;
		this.signature = signature;
		this.otpDetails = otpDetails;
	}


	public CustomerDetailsEntity() {
		super();
		// TODO Auto-generated constructor stub
	}




}
