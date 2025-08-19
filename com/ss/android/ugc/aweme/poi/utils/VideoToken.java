package com.ss.android.ugc.aweme.poi.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VideoToken implements Serializable {

    @SerializedName("access_key_id")
    public final String accessKeyID;

    @SerializedName("expired_time")
    public final String expiredTime;

    @SerializedName("secret_access_key")
    public final String secretKeyID;

    @SerializedName("session_token")
    public final String sessionToken;

    @SerializedName("space_name")
    public final String spaceName;

    public final VideoToken copy(String str, String str2, String str3, String str4, String str5) {
        return new VideoToken(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoToken)) {
            return false;
        }
        VideoToken videoToken = (VideoToken) obj;
        return Intrinsics.areEqual(this.accessKeyID, videoToken.accessKeyID) && Intrinsics.areEqual(this.secretKeyID, videoToken.secretKeyID) && Intrinsics.areEqual(this.sessionToken, videoToken.sessionToken) && Intrinsics.areEqual(this.spaceName, videoToken.spaceName) && Intrinsics.areEqual(this.expiredTime, videoToken.expiredTime);
    }

    public int hashCode() {
        String str = this.accessKeyID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secretKeyID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionToken;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.spaceName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.expiredTime;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoToken(accessKeyID=");
        sb.append(this.accessKeyID);
        sb.append(", secretKeyID=");
        sb.append(this.secretKeyID);
        sb.append(", sessionToken=");
        sb.append(this.sessionToken);
        sb.append(", spaceName=");
        sb.append(this.spaceName);
        sb.append(", expiredTime=");
        sb.append(this.expiredTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccessKeyID() {
        return this.accessKeyID;
    }

    public final String getExpiredTime() {
        return this.expiredTime;
    }

    public final String getSecretKeyID() {
        return this.secretKeyID;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final String getSpaceName() {
        return this.spaceName;
    }

    public VideoToken() {
        this(null, null, null, null, null);
    }

    public VideoToken(String str, String str2, String str3, String str4, String str5) {
        this.accessKeyID = str;
        this.secretKeyID = str2;
        this.sessionToken = str3;
        this.spaceName = str4;
        this.expiredTime = str5;
    }
}
