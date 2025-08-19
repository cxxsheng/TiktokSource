package com.ss.android.ugc.aweme.openplatform.entity;

import X.C2250741CwP;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class DYContactCheckEnterGroupResponse {
    public static final C2250741CwP Companion = new Object() { // from class: X.1CwP
    };

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("group_type")
    public String groupType;

    @SerializedName("member_status")
    public Integer memberStatus;

    @SerializedName("message")
    public String message;

    @SerializedName("owner_id")
    public String ownerId;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final Integer getMemberStatus() {
        return this.memberStatus;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getOwnerId() {
        return this.ownerId;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setMemberStatus(Integer num) {
        this.memberStatus = num;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setOwnerId(String str) {
        this.ownerId = str;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
