package com.test1;

public class DocHoldValidationObject {
	private long holdId;
	private String documentId;
	private String documentType;
	private String ownerName;
	private String businessUnit;
	private String holdReason;
	private String holdCategory;
	private String isLegalHold;
	private String holdStartDate;
	private String holdEndDate;
	private String validatorName;
	private String validatorString;
	private String validationStatus;

	public DocHoldValidationObject() {

	}

	public DocHoldValidationObject(long holdId, String documentId, String documentType, String ownerName,
			String businessUnit, String holdReason, String holdCategory, String isLegalHold, String holdStartDate,
			String holdEndDate, String validatorName, String validatorString, String validationStatus) {
		super();
		this.holdId = holdId;
		this.documentId = documentId;
		this.documentType = documentType;
		this.ownerName = ownerName;
		this.businessUnit = businessUnit;
		this.holdReason = holdReason;
		this.holdCategory = holdCategory;
		this.isLegalHold = isLegalHold;
		this.holdStartDate = holdStartDate;
		this.holdEndDate = holdEndDate;
		this.validatorName = validatorName;
		this.validatorString = validatorString;
		this.validationStatus = validationStatus;
	}

	public long getHoldId() {
		return holdId;
	}

	public void setHoldId(long holdId) {
		this.holdId = holdId;
	}

	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getDocumentType() {
		return documentType;
	}

	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getBusinessUnit() {
		return businessUnit;
	}

	public void setBusinessUnit(String businessUnit) {
		this.businessUnit = businessUnit;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public String getHoldCategory() {
		return holdCategory;
	}

	public void setHoldCategory(String holdCategory) {
		this.holdCategory = holdCategory;
	}

	public String getIsLegalHold() {
		return isLegalHold;
	}

	public void setIsLegalHold(String isLegalHold) {
		this.isLegalHold = isLegalHold;
	}

	public String getHoldStartDate() {
		return holdStartDate;
	}

	public void setHoldStartDate(String holdStartDate) {
		this.holdStartDate = holdStartDate;
	}

	public String getHoldEndDate() {
		return holdEndDate;
	}

	public void setHoldEndDate(String holdEndDate) {
		this.holdEndDate = holdEndDate;
	}

	public String getValidatorName() {
		return validatorName;
	}

	public void setValidatorName(String validatorName) {
		this.validatorName = validatorName;
	}

	public String getValidatorString() {
		return validatorString;
	}

	public void setValidatorString(String validatorString) {
		this.validatorString = validatorString;
	}

	public String getValidationStatus() {
		return validationStatus;
	}

	public void setValidationStatus(String validationStatus) {
		this.validationStatus = validationStatus;
	}

}
