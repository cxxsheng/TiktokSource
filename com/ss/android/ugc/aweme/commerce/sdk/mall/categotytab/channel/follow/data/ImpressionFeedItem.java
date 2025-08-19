package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ImpressionFeedItem {

    @SerializedName("id")
    public final String id;

    @SerializedName("type")
    public final String type;

    public final ImpressionFeedItem copy(String str, String str2) {
        return new ImpressionFeedItem(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImpressionFeedItem)) {
            return false;
        }
        ImpressionFeedItem impressionFeedItem = (ImpressionFeedItem) obj;
        return Intrinsics.areEqual(this.type, impressionFeedItem.type) && Intrinsics.areEqual(this.id, impressionFeedItem.id);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionFeedItem(type=");
        sb.append(this.type);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public ImpressionFeedItem() {
        this(null, null);
    }

    public ImpressionFeedItem(String str, String str2) {
        this.type = str;
        this.id = str2;
    }
}
