package com.ss.android.ugc.aweme.video.qos;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes3.dex */
public class QOSCredential implements Serializable {

    @SerializedName("access_key")
    public String accessKey;

    @SerializedName("current_time")
    public String currentTime;

    @SerializedName("expired_time")
    public String expiredTime;
    public String region;

    @SerializedName("secret_key")
    public String secretKey;

    @SerializedName("security_token")
    public String securityToken;
    public String service;

    public String getAccessKey() {
        return this.accessKey;
    }

    public String getCurrentTime() {
        return this.currentTime;
    }

    public String getExpiredTime() {
        return this.expiredTime;
    }

    public String getRegion() {
        return this.region;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getSecurityToken() {
        return this.securityToken;
    }

    public String getService() {
        return this.service;
    }

    public int hashCode() {
        return Objects.hash(this.accessKey, this.secretKey, this.service, this.region, this.securityToken, this.expiredTime, this.currentTime);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenResponse{accessKey='");
        sb.append(this.accessKey);
        sb.append('\'');
        sb.append(", secretKey='");
        sb.append(this.secretKey);
        sb.append('\'');
        sb.append(", service='");
        sb.append(this.service);
        sb.append('\'');
        sb.append(", region='");
        sb.append(this.region);
        sb.append('\'');
        sb.append(", securityToken='");
        sb.append(this.securityToken);
        sb.append('\'');
        sb.append(", expiredTime='");
        sb.append(this.expiredTime);
        sb.append('\'');
        sb.append(", currentTime='");
        sb.append(this.currentTime);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAccessKey(String str) {
        this.accessKey = str;
    }

    public void setCurrentTime(String str) {
        this.currentTime = str;
    }

    public void setExpiredTime(String str) {
        this.expiredTime = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setSecretKey(String str) {
        this.secretKey = str;
    }

    public void setSecurityToken(String str) {
        this.securityToken = str;
    }

    public void setService(String str) {
        this.service = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QOSCredential qOSCredential = (QOSCredential) obj;
        if (Objects.equals(this.accessKey, qOSCredential.accessKey) && Objects.equals(this.secretKey, qOSCredential.secretKey) && Objects.equals(this.service, qOSCredential.service) && Objects.equals(this.region, qOSCredential.region) && Objects.equals(this.securityToken, qOSCredential.securityToken) && Objects.equals(this.expiredTime, qOSCredential.expiredTime) && Objects.equals(this.currentTime, qOSCredential.currentTime)) {
            return true;
        }
        return false;
    }
}
