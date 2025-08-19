package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentReportInfo implements Serializable {

    @SerializedName("hide_insert_cids")
    public String hideInsertCids;

    @SerializedName("hide_toast_msg")
    public String hideToastMsg;

    public final String getHideInsertCids() {
        return this.hideInsertCids;
    }

    public final String getHideToastMsg() {
        return this.hideToastMsg;
    }

    public final void setHideInsertCids(String str) {
        this.hideInsertCids = str;
    }

    public final void setHideToastMsg(String str) {
        this.hideToastMsg = str;
    }
}
