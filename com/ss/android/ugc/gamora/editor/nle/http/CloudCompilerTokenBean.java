package com.ss.android.ugc.gamora.editor.nle.http;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CloudCompilerTokenBean {

    @SerializedName("access_key_id")
    public final String accessKeyId;

    @SerializedName("current_time")
    public final String currentTime;

    @SerializedName("expired_time")
    public final String expired;

    @SerializedName("secret_access_key")
    public final String secretAccessKey;

    @SerializedName("session_token")
    public final String sessionToken;

    public final CloudCompilerTokenBean copy(String str, String str2, String str3, String str4, String str5) {
        return new CloudCompilerTokenBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudCompilerTokenBean)) {
            return false;
        }
        CloudCompilerTokenBean cloudCompilerTokenBean = (CloudCompilerTokenBean) obj;
        return Intrinsics.areEqual(this.accessKeyId, cloudCompilerTokenBean.accessKeyId) && Intrinsics.areEqual(this.secretAccessKey, cloudCompilerTokenBean.secretAccessKey) && Intrinsics.areEqual(this.sessionToken, cloudCompilerTokenBean.sessionToken) && Intrinsics.areEqual(this.expired, cloudCompilerTokenBean.expired) && Intrinsics.areEqual(this.currentTime, cloudCompilerTokenBean.currentTime);
    }

    public int hashCode() {
        String str = this.accessKeyId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secretAccessKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionToken;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.expired;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.currentTime;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudCompilerTokenBean(accessKeyId=");
        sb.append(this.accessKeyId);
        sb.append(", secretAccessKey=");
        sb.append(this.secretAccessKey);
        sb.append(", sessionToken=");
        sb.append(this.sessionToken);
        sb.append(", expired=");
        sb.append(this.expired);
        sb.append(", currentTime=");
        sb.append(this.currentTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    public final String getCurrentTime() {
        return this.currentTime;
    }

    public final String getExpired() {
        return this.expired;
    }

    public final String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public CloudCompilerTokenBean() {
        this(null, null, null, null, null);
    }

    public CloudCompilerTokenBean(String str, String str2, String str3, String str4, String str5) {
        this.accessKeyId = str;
        this.secretAccessKey = str2;
        this.sessionToken = str3;
        this.expired = str4;
        this.currentTime = str5;
    }
}
