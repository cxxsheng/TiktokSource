package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class AuthInfo {

    @SerializedName("auth_code")
    public Integer authCode;

    @SerializedName("auth_msg")
    public String authMsg;

    @SerializedName("open_id")
    public String openId;

    public final Integer LIZ() {
        return this.authCode;
    }

    public final String LIZIZ() {
        return this.openId;
    }
}
