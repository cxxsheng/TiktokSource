package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TagInfo {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("type")
    public final Integer type;

    public final TagInfo copy(Integer num, String str) {
        return new TagInfo(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagInfo)) {
            return false;
        }
        TagInfo tagInfo = (TagInfo) obj;
        return Intrinsics.areEqual(this.type, tagInfo.type) && Intrinsics.areEqual(this.content, tagInfo.content);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.content;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagInfo(type=");
        sb.append(this.type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getType() {
        return this.type;
    }

    public TagInfo() {
        this(null, null);
    }

    public TagInfo(Integer num, String str) {
        this.type = num;
        this.content = str;
    }
}
