package com.ss.android.ugc.aweme.record;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class PublishPopupResponse extends ModelChecker implements Serializable {

    @SerializedName("status_code")
    public Integer statusCode = 0;

    @SerializedName("status_msg")
    public String statusMsg = "";

    @SerializedName("need_popup")
    public Boolean needPopup = Boolean.FALSE;

    @SerializedName("schema")
    public String schema = "";

    @SerializedName("draft_schema")
    public String draftSchema = "";

    public final String getDraftSchema() {
        return this.draftSchema;
    }

    public final Boolean getNeedPopup() {
        return this.needPopup;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setDraftSchema(String str) {
        this.draftSchema = str;
    }

    public final void setNeedPopup(Boolean bool) {
        this.needPopup = bool;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
