package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedTabConfig {

    @SerializedName("current_tab")
    public final int currentTab;

    @SerializedName("tabs")
    public final List<FeedTabInfo> tabInfoList;

    public final FeedTabConfig copy(int i, List<FeedTabInfo> list) {
        return new FeedTabConfig(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedTabConfig)) {
            return false;
        }
        FeedTabConfig feedTabConfig = (FeedTabConfig) obj;
        return this.currentTab == feedTabConfig.currentTab && Intrinsics.areEqual(this.tabInfoList, feedTabConfig.tabInfoList);
    }

    public int hashCode() {
        int i = this.currentTab * 31;
        List<FeedTabInfo> list = this.tabInfoList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTabConfig(currentTab=");
        sb.append(this.currentTab);
        sb.append(", tabInfoList=");
        sb.append(this.tabInfoList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCurrentTab() {
        return this.currentTab;
    }

    public final List<FeedTabInfo> getTabInfoList() {
        return this.tabInfoList;
    }

    public FeedTabConfig() {
        this(FeedTab.RECOMMEND.getTabId(), CollectionsKt__CollectionsKt.emptyList());
    }

    public FeedTabConfig(int i, List<FeedTabInfo> list) {
        this.currentTab = i;
        this.tabInfoList = list;
    }
}
