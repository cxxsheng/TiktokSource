package com.ss.android.ugc.aweme.emoji.smallemoji.online.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class OnlineSmallEmojiRes implements Serializable {

    @SerializedName("create_time")
    public final String createTime;

    @SerializedName("id")
    public final int id;

    @SerializedName("md5")
    public final String md5;

    @SerializedName("resource_url")
    public final String resourceUrl;

    @SerializedName("update_time")
    public final String updateTime;

    public final OnlineSmallEmojiRes copy(int i, String str, String str2, String str3, String str4) {
        return new OnlineSmallEmojiRes(i, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineSmallEmojiRes)) {
            return false;
        }
        OnlineSmallEmojiRes onlineSmallEmojiRes = (OnlineSmallEmojiRes) obj;
        return this.id == onlineSmallEmojiRes.id && Intrinsics.areEqual(this.createTime, onlineSmallEmojiRes.createTime) && Intrinsics.areEqual(this.updateTime, onlineSmallEmojiRes.updateTime) && Intrinsics.areEqual(this.resourceUrl, onlineSmallEmojiRes.resourceUrl) && Intrinsics.areEqual(this.md5, onlineSmallEmojiRes.md5);
    }

    public int hashCode() {
        int i = this.id * 31;
        String str = this.createTime;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.updateTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resourceUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.md5;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlineSmallEmojiRes(id=");
        sb.append(this.id);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", updateTime=");
        sb.append(this.updateTime);
        sb.append(", resourceUrl=");
        sb.append(this.resourceUrl);
        sb.append(", md5=");
        sb.append(this.md5);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public OnlineSmallEmojiRes(int i, String str, String str2, String str3, String str4) {
        this.id = i;
        this.createTime = str;
        this.updateTime = str2;
        this.resourceUrl = str3;
        this.md5 = str4;
    }
}
