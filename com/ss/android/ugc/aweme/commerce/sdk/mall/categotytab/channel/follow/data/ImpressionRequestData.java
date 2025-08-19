package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImpressionRequestData {

    @SerializedName("biz_identity")
    public final Map<String, Object> bizIdentity;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("feed")
    public final List<ImpressionFeedItem> feed;

    @SerializedName("is_native_mall")
    public final int isNativeMall;

    public final ImpressionRequestData copy(List<ImpressionFeedItem> list, String str, int i, Map<String, ? extends Object> map) {
        return new ImpressionRequestData(list, str, i, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImpressionRequestData)) {
            return false;
        }
        ImpressionRequestData impressionRequestData = (ImpressionRequestData) obj;
        return Intrinsics.areEqual(this.feed, impressionRequestData.feed) && Intrinsics.areEqual(this.enterFrom, impressionRequestData.enterFrom) && this.isNativeMall == impressionRequestData.isNativeMall && Intrinsics.areEqual(this.bizIdentity, impressionRequestData.bizIdentity);
    }

    public int hashCode() {
        List<ImpressionFeedItem> list = this.feed;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.enterFrom;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.isNativeMall) * 31;
        Map<String, Object> map = this.bizIdentity;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionRequestData(feed=");
        sb.append(this.feed);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", isNativeMall=");
        sb.append(this.isNativeMall);
        sb.append(", bizIdentity=");
        sb.append(this.bizIdentity);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getBizIdentity() {
        return this.bizIdentity;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final List<ImpressionFeedItem> getFeed() {
        return this.feed;
    }

    public final int isNativeMall() {
        return this.isNativeMall;
    }

    public ImpressionRequestData() {
        this(null, null, 1, null);
    }

    public ImpressionRequestData(List<ImpressionFeedItem> list, String str, int i, Map<String, ? extends Object> map) {
        this.feed = list;
        this.enterFrom = str;
        this.isNativeMall = i;
        this.bizIdentity = map;
    }
}
