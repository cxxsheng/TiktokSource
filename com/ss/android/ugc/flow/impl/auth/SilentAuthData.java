package com.ss.android.ugc.flow.impl.auth;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class SilentAuthData implements Serializable {

    @SerializedName("access_token")
    public String accessToken;

    @SerializedName("expire_time")
    public Long expireTime;

    @SerializedName("open_id")
    public String openId;

    @SerializedName("sec_user_id")
    public String secUserId;

    @SerializedName("user_id")
    public String userId;

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Long getExpireTime() {
        return this.expireTime;
    }

    public final String getOpenId() {
        return this.openId;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setAccessToken(String str) {
        this.accessToken = str;
    }

    public final void setExpireTime(Long l) {
        this.expireTime = l;
    }

    public final void setOpenId(String str) {
        this.openId = str;
    }

    public final void setSecUserId(String str) {
        this.secUserId = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }
}
