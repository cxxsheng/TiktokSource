package com.bytedance.oscar.api.director;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class Data {

    @SerializedName("case_version")
    public CaseInfo caseInfo;
    public Session session;

    public final CaseInfo getCaseInfo() {
        return this.caseInfo;
    }

    public final Session getSession() {
        return this.session;
    }

    public final void setCaseInfo(CaseInfo caseInfo) {
        this.caseInfo = caseInfo;
    }

    public final void setSession(Session session) {
        this.session = session;
    }
}
