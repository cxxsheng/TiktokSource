package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class UploadAuthResponseLiveVideo implements Serializable {

    @SerializedName("expired_time")
    public long expiredTime;

    @SerializedName("access_key")
    public String accessKey = "";

    @SerializedName("secret_key")
    public String secretKey = "";

    @SerializedName("session_token")
    public String sessionToken = "";

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final long getExpiredTime() {
        return this.expiredTime;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final void setAccessKey(String str) {
        this.accessKey = str;
    }

    public final void setExpiredTime(long j) {
        this.expiredTime = j;
    }

    public final void setSecretKey(String str) {
        this.secretKey = str;
    }

    public final void setSessionToken(String str) {
        this.sessionToken = str;
    }
}
