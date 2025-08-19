package com.ss.android.ugc.flow.impl.auth;

import X.C090Z;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class SilentAuthRequest implements Serializable {
    public static final C090Z Companion = new Object() { // from class: X.090Z
    };

    @SerializedName("old_access_token")
    public String accessToken;

    @SerializedName("code")
    public String authCode;

    @SerializedName("old_open_id")
    public String openId;

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getAuthCode() {
        return this.authCode;
    }

    public final String getOpenId() {
        return this.openId;
    }

    public final void setAccessToken(String str) {
        this.accessToken = str;
    }

    public final void setAuthCode(String str) {
        this.authCode = str;
    }

    public final void setOpenId(String str) {
        this.openId = str;
    }
}
