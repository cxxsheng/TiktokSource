package com.ss.android.ugc.aweme.openplatform.api.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes47.dex */
public final class VerifyObject implements Serializable {

    @SerializedName("verify_openid")
    public String verifyOpenId;

    @SerializedName("verify_scope")
    public String verifyScope;

    @SerializedName("verify_tic")
    public String verifyTic;

    public final String getVerifyOpenId() {
        return this.verifyOpenId;
    }

    public final String getVerifyScope() {
        return this.verifyScope;
    }

    public final String getVerifyTic() {
        return this.verifyTic;
    }

    public final void setVerifyOpenId(String str) {
        this.verifyOpenId = str;
    }

    public final void setVerifyScope(String str) {
        this.verifyScope = str;
    }

    public final void setVerifyTic(String str) {
        this.verifyTic = str;
    }
}
