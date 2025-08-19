package com.bytedance.oscar.api.director;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class CaseVersion {

    @SerializedName("case_id")
    public String caseId = "";
    public String version = "";

    public final String getCaseId() {
        return this.caseId;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setCaseId(String str) {
        this.caseId = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }
}
