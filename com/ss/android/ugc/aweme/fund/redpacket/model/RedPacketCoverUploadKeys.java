package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class RedPacketCoverUploadKeys implements Serializable {

    @SerializedName("secret_access_key")
    public String SecretKey;

    @SerializedName("access_key_id")
    public final String accessKey;

    @SerializedName("expire_at")
    public final Long expireTime;

    @SerializedName("space_name")
    public final String spaceName;

    @SerializedName("session_token")
    public final String token;

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final Long getExpireTime() {
        return this.expireTime;
    }

    public final String getSecretKey() {
        return this.SecretKey;
    }

    public final String getSpaceName() {
        return this.spaceName;
    }

    public final String getToken() {
        return this.token;
    }

    public RedPacketCoverUploadKeys() {
        this(null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketCoverUploadKeys(accessKey=");
        sb.append(this.accessKey);
        sb.append(", SecretKey=");
        sb.append(this.SecretKey);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", spaceName=");
        sb.append(this.spaceName);
        sb.append(", expireTime=");
        sb.append(this.expireTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setSecretKey(String str) {
        this.SecretKey = str;
    }

    public RedPacketCoverUploadKeys(String str, String str2, String str3, String str4, Long l) {
        this.accessKey = str;
        this.SecretKey = str2;
        this.token = str3;
        this.spaceName = str4;
        this.expireTime = l;
    }
}
