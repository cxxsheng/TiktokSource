package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ImageXAuthData implements Serializable {

    @SerializedName("access_key")
    public final String accessKey;

    @SerializedName("current_time")
    public final long currentTime;

    @SerializedName("expired_time")
    public final long expiredTime;

    @SerializedName("secret_key")
    public final String secretKey;

    @SerializedName("service_id")
    public final String serviceId;

    @SerializedName("session_token")
    public final String sessionToken;

    @SerializedName("upload_domain")
    public final String uploadDomain;

    public final ImageXAuthData copy(String str, String str2, String str3, long j, long j2, String str4, String str5) {
        return new ImageXAuthData(str, str2, str3, j, j2, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageXAuthData)) {
            return false;
        }
        ImageXAuthData imageXAuthData = (ImageXAuthData) obj;
        return Intrinsics.areEqual(this.accessKey, imageXAuthData.accessKey) && Intrinsics.areEqual(this.secretKey, imageXAuthData.secretKey) && Intrinsics.areEqual(this.sessionToken, imageXAuthData.sessionToken) && this.expiredTime == imageXAuthData.expiredTime && this.currentTime == imageXAuthData.currentTime && Intrinsics.areEqual(this.serviceId, imageXAuthData.serviceId) && Intrinsics.areEqual(this.uploadDomain, imageXAuthData.uploadDomain);
    }

    public int hashCode() {
        String str = this.accessKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secretKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionToken;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.expiredTime;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.currentTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str4 = this.serviceId;
        int iHashCode4 = (i2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.uploadDomain;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageXAuthData(accessKey=");
        sb.append(this.accessKey);
        sb.append(", secretKey=");
        sb.append(this.secretKey);
        sb.append(", sessionToken=");
        sb.append(this.sessionToken);
        sb.append(", expiredTime=");
        sb.append(this.expiredTime);
        sb.append(", currentTime=");
        sb.append(this.currentTime);
        sb.append(", serviceId=");
        sb.append(this.serviceId);
        sb.append(", uploadDomain=");
        sb.append(this.uploadDomain);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final long getCurrentTime() {
        return this.currentTime;
    }

    public final long getExpiredTime() {
        return this.expiredTime;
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

    public ImageXAuthData() {
        this(null, null, null, 0L, 0L, null, null);
    }

    public ImageXAuthData(String str, String str2, String str3, long j, long j2, String str4, String str5) {
        this.accessKey = str;
        this.secretKey = str2;
        this.sessionToken = str3;
        this.expiredTime = j;
        this.currentTime = j2;
        this.serviceId = str4;
        this.uploadDomain = str5;
    }
}
