package com.test1;

public class PropFlowAdd {
	private long addId;
	private long flowId;
	private String addedBy;
	private String addedString;
	private String flowName;
	private String description;
	private String version;
	private String status;
	private long componentCount;
	private String approvalStatus;
	private String approvedBy;
	private String approvedString;
	private String remarks;

	public PropFlowAdd() {

	}

	public PropFlowAdd(long addId, long flowId, String addedBy, String addedString, String flowName, String description,
			String version, String status, long componentCount, String approvalStatus, String approvedBy,
			String approvedString, String remarks) {
		super();
		this.addId = addId;
		this.flowId = flowId;
		this.addedBy = addedBy;
		this.addedString = addedString;
		this.flowName = flowName;
		this.description = description;
		this.version = version;
		this.status = status;
		this.componentCount = componentCount;
		this.approvalStatus = approvalStatus;
		this.approvedBy = approvedBy;
		this.approvedString = approvedString;
		this.remarks = remarks;
	}

	public long getAddId() {
		return addId;
	}

	public void setAddId(long addId) {
		this.addId = addId;
	}

	public long getFlowId() {
		return flowId;
	}

	public void setFlowId(long flowId) {
		this.flowId = flowId;
	}

	public String getAddedBy() {
		return addedBy;
	}

	public void setAddedBy(String addedBy) {
		this.addedBy = addedBy;
	}

	public String getAddedString() {
		return addedString;
	}

	public void setAddedString(String addedString) {
		this.addedString = addedString;
	}

	public String getFlowName() {
		return flowName;
	}

	public void setFlowName(String flowName) {
		this.flowName = flowName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public long getComponentCount() {
		return componentCount;
	}

	public void setComponentCount(long componentCount) {
		this.componentCount = componentCount;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedString() {
		return approvedString;
	}

	public void setApprovedString(String approvedString) {
		this.approvedString = approvedString;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
