package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public class CommitRemarkNameResponse {

    @SerializedName("is_cert")
    public boolean isCert;

    @SerializedName("remark_name")
    public String remarkName;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final boolean LIZ() {
        if (this.statusCode == 0) {
            return true;
        }
        return false;
    }
}
