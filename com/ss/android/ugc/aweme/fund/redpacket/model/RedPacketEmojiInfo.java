package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketEmojiInfo implements Serializable {

    @SerializedName("cover_url")
    public final String coverUrl;

    @SerializedName("height")
    public final String height;

    @SerializedName("id")
    public final String id;

    @SerializedName("url")
    public String url;

    @SerializedName("width")
    public final String width;

    public final RedPacketEmojiInfo copy(String str, String str2, String str3, String width, String height) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        return new RedPacketEmojiInfo(str, str2, str3, width, height);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketEmojiInfo)) {
            return false;
        }
        RedPacketEmojiInfo redPacketEmojiInfo = (RedPacketEmojiInfo) obj;
        return Intrinsics.areEqual(this.id, redPacketEmojiInfo.id) && Intrinsics.areEqual(this.url, redPacketEmojiInfo.url) && Intrinsics.areEqual(this.coverUrl, redPacketEmojiInfo.coverUrl) && Intrinsics.areEqual(this.width, redPacketEmojiInfo.width) && Intrinsics.areEqual(this.height, redPacketEmojiInfo.height);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverUrl;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.width.hashCode()) * 31) + this.height.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketEmojiInfo(id=");
        sb.append(this.id);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getWidth() {
        return this.width;
    }

    public RedPacketEmojiInfo() {
        this(null, null, null, "300", "300");
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public RedPacketEmojiInfo(String str, String str2, String str3, String width, String height) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        this.id = str;
        this.url = str2;
        this.coverUrl = str3;
        this.width = width;
        this.height = height;
    }
}
