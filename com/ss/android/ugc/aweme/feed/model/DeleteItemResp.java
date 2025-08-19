package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes45.dex */
public class DeleteItemResp extends BaseResponse {

    @SerializedName("second_verify_type")
    public String secondVerifyType;

    @SerializedName("soft_delete_not_allow_reason")
    public String softDeleteNotAllowReason;

    public String getSecondVerifyType() {
        return this.secondVerifyType;
    }

    public String getSoftDeleteNotAllowReason() {
        return this.softDeleteNotAllowReason;
    }

    public void setSecondVerifyType(String str) {
        this.secondVerifyType = str;
    }

    public void setSoftDeleteNotAllowReason(String str) {
        this.softDeleteNotAllowReason = str;
    }
}
