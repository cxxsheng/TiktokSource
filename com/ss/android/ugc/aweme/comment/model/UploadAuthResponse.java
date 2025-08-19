package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class UploadAuthResponse implements Serializable {

    @SerializedName("expired_time")
    public long expiredTime;

    @SerializedName("live_video_upload_auth")
    public UploadAuthResponseLiveVideo liveVideoAuth;

    @SerializedName("access_key")
    public String accessKey = "";

    @SerializedName("secret_key")
    public String secretKey = "";

    @SerializedName("session_token")
    public String sessionToken = "";

    @SerializedName("service_id")
    public String serviceId = "";

    @SerializedName("upload_domain")
    public String uploadDomain = "";

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final long getExpiredTime() {
        return this.expiredTime;
    }

    public final UploadAuthResponseLiveVideo getLiveVideoAuth() {
        return this.liveVideoAuth;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final String getUploadDomain() {
        return this.uploadDomain;
    }

    public final void setAccessKey(String str) {
        this.accessKey = str;
    }

    public final void setExpiredTime(long j) {
        this.expiredTime = j;
    }

    public final void setLiveVideoAuth(UploadAuthResponseLiveVideo uploadAuthResponseLiveVideo) {
        this.liveVideoAuth = uploadAuthResponseLiveVideo;
    }

    public final void setSecretKey(String str) {
        this.secretKey = str;
    }

    public final void setServiceId(String str) {
        this.serviceId = str;
    }

    public final void setSessionToken(String str) {
        this.sessionToken = str;
    }

    public final void setUploadDomain(String str) {
        this.uploadDomain = str;
    }
}
