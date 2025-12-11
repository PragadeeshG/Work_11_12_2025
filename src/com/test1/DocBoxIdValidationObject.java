package com.test1;

public class DocBoxIdValidationObject {
	private long boxId;
	private String storageBoxCode;
	private String warehouseLocation;
	private String rackNumber;
	private String shelfNumber;
	private String department;
	private String assignedTo;
	private String boxCreationDate;
	private String lastAuditDate;
	private String isSealed;
	private String isTampered;
	private String validatorName;
	private String validatorString;
	private String validationStatus;

	public DocBoxIdValidationObject() {

	}

	public DocBoxIdValidationObject(long boxId, String storageBoxCode, String warehouseLocation, String rackNumber,
			String shelfNumber, String department, String assignedTo, String boxCreationDate, String lastAuditDate,
			String isSealed, String isTampered, String validatorName, String validatorString, String validationStatus) {
		super();
		this.boxId = boxId;
		this.storageBoxCode = storageBoxCode;
		this.warehouseLocation = warehouseLocation;
		this.rackNumber = rackNumber;
		this.shelfNumber = shelfNumber;
		this.department = department;
		this.assignedTo = assignedTo;
		this.boxCreationDate = boxCreationDate;
		this.lastAuditDate = lastAuditDate;
		this.isSealed = isSealed;
		this.isTampered = isTampered;
		this.validatorName = validatorName;
		this.validatorString = validatorString;
		this.validationStatus = validationStatus;
	}

	public long getBoxId() {
		return boxId;
	}

	public void setBoxId(long boxId) {
		this.boxId = boxId;
	}

	public String getStorageBoxCode() {
		return storageBoxCode;
	}

	public void setStorageBoxCode(String storageBoxCode) {
		this.storageBoxCode = storageBoxCode;
	}

	public String getWarehouseLocation() {
		return warehouseLocation;
	}

	public void setWarehouseLocation(String warehouseLocation) {
		this.warehouseLocation = warehouseLocation;
	}

	public String getRackNumber() {
		return rackNumber;
	}

	public void setRackNumber(String rackNumber) {
		this.rackNumber = rackNumber;
	}

	public String getShelfNumber() {
		return shelfNumber;
	}

	public void setShelfNumber(String shelfNumber) {
		this.shelfNumber = shelfNumber;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public String getBoxCreationDate() {
		return boxCreationDate;
	}

	public void setBoxCreationDate(String boxCreationDate) {
		this.boxCreationDate = boxCreationDate;
	}

	public String getLastAuditDate() {
		return lastAuditDate;
	}

	public void setLastAuditDate(String lastAuditDate) {
		this.lastAuditDate = lastAuditDate;
	}

	public String getIsSealed() {
		return isSealed;
	}

	public void setIsSealed(String isSealed) {
		this.isSealed = isSealed;
	}

	public String getIsTampered() {
		return isTampered;
	}

	public void setIsTampered(String isTampered) {
		this.isTampered = isTampered;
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
