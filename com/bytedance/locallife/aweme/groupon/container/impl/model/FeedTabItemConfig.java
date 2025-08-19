package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedTabItemConfig {

    @SerializedName("recycler_view_pool_size")
    public final int recyclerViewPoolSize;

    @SerializedName("tab_id")
    public final Integer tabId;

    public final FeedTabItemConfig copy(Integer num, int i) {
        return new FeedTabItemConfig(num, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedTabItemConfig)) {
            return false;
        }
        FeedTabItemConfig feedTabItemConfig = (FeedTabItemConfig) obj;
        return Intrinsics.areEqual(this.tabId, feedTabItemConfig.tabId) && this.recyclerViewPoolSize == feedTabItemConfig.recyclerViewPoolSize;
    }

    public int hashCode() {
        Integer num = this.tabId;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.recyclerViewPoolSize;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTabItemConfig(tabId=");
        sb.append(this.tabId);
        sb.append(", recyclerViewPoolSize=");
        sb.append(this.recyclerViewPoolSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getRecyclerViewPoolSize() {
        return this.recyclerViewPoolSize;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public FeedTabItemConfig() {
        this(Integer.valueOf(FeedTab.RECOMMEND.getTabId()), 5);
    }

    public FeedTabItemConfig(Integer num, int i) {
        this.tabId = num;
        this.recyclerViewPoolSize = i;
    }
}
