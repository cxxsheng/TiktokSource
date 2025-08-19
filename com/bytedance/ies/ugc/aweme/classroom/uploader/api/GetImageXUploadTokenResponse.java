package com.bytedance.ies.ugc.aweme.classroom.uploader.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class GetImageXUploadTokenResponse implements Serializable {

    @SerializedName("access_key")
    public final String accessKey;

    @SerializedName("expire_time")
    public final Long expireTime;

    @SerializedName("secret_key")
    public final String secretKey;

    @SerializedName("session_token")
    public final String sessionToken;

    public final GetImageXUploadTokenResponse copy(String str, String str2, String str3, Long l) {
        return new GetImageXUploadTokenResponse(str, str2, str3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetImageXUploadTokenResponse)) {
            return false;
        }
        GetImageXUploadTokenResponse getImageXUploadTokenResponse = (GetImageXUploadTokenResponse) obj;
        return Intrinsics.areEqual(this.accessKey, getImageXUploadTokenResponse.accessKey) && Intrinsics.areEqual(this.secretKey, getImageXUploadTokenResponse.secretKey) && Intrinsics.areEqual(this.sessionToken, getImageXUploadTokenResponse.sessionToken) && Intrinsics.areEqual(this.expireTime, getImageXUploadTokenResponse.expireTime);
    }

    public int hashCode() {
        String str = this.accessKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secretKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionToken;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.expireTime;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetImageXUploadTokenResponse(accessKey=");
        sb.append(this.accessKey);
        sb.append(", secretKey=");
        sb.append(this.secretKey);
        sb.append(", sessionToken=");
        sb.append(this.sessionToken);
        sb.append(", expireTime=");
        sb.append(this.expireTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final Long getExpireTime() {
        return this.expireTime;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public GetImageXUploadTokenResponse() {
        this(null, null, "", 0L);
    }

    public GetImageXUploadTokenResponse(String str, String str2, String str3, Long l) {
        this.accessKey = str;
        this.secretKey = str2;
        this.sessionToken = str3;
        this.expireTime = l;
    }
}
