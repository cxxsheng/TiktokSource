package com.ss.android.ugc.aweme.usercenter.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes54.dex */
public class PrivacyIdlModel extends BaseIdlModel {
    public transient String a;

    @SerializedName("uid")
    public String originUid;

    public final String getDecryptedUid() {
        return this.a;
    }

    public final String getOriginUid() {
        return this.originUid;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String str = this.originUid;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setDecryptedUid(String str) {
        this.a = str;
    }

    public final void setOriginUid(String str) {
        this.originUid = str;
    }
}
