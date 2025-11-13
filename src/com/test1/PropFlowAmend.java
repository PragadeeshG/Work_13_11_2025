package com.test1;

public class PropFlowAmend {
	private long amendId;
	private long flowId;
	private String amendedBy;
	private String amendedString;
	private String previousVersion;
	private String newVersion;
	private String changeSummary;
	private String approvalStatus;
	private String approvedBy;
	private String approvedString;
	private String remarks;

	public PropFlowAmend() {

	}

	public PropFlowAmend(long amendId, long flowId, String amendedBy, String amendedString, String previousVersion,
			String newVersion, String changeSummary, String approvalStatus, String approvedBy, String approvedString,
			String remarks) {
		super();
		this.amendId = amendId;
		this.flowId = flowId;
		this.amendedBy = amendedBy;
		this.amendedString = amendedString;
		this.previousVersion = previousVersion;
		this.newVersion = newVersion;
		this.changeSummary = changeSummary;
		this.approvalStatus = approvalStatus;
		this.approvedBy = approvedBy;
		this.approvedString = approvedString;
		this.remarks = remarks;
	}

	public long getAmendId() {
		return amendId;
	}

	public void setAmendId(long amendId) {
		this.amendId = amendId;
	}

	public long getFlowId() {
		return flowId;
	}

	public void setFlowId(long flowId) {
		this.flowId = flowId;
	}

	public String getAmendedBy() {
		return amendedBy;
	}

	public void setAmendedBy(String amendedBy) {
		this.amendedBy = amendedBy;
	}

	public String getAmendedString() {
		return amendedString;
	}

	public void setAmendedString(String amendedString) {
		this.amendedString = amendedString;
	}

	public String getPreviousVersion() {
		return previousVersion;
	}

	public void setPreviousVersion(String previousVersion) {
		this.previousVersion = previousVersion;
	}

	public String getNewVersion() {
		return newVersion;
	}

	public void setNewVersion(String newVersion) {
		this.newVersion = newVersion;
	}

	public String getChangeSummary() {
		return changeSummary;
	}

	public void setChangeSummary(String changeSummary) {
		this.changeSummary = changeSummary;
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
