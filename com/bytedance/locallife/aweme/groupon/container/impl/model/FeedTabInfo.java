package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C962920b3X;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedTabInfo {

    @SerializedName("bottom_bar")
    public final C962920b3X bottomBar;

    @SerializedName("click_item_top")
    public final boolean clickItemTop;

    @SerializedName("live_filter_info")
    public final String filterInfo;

    @SerializedName("is_cache_tab_data")
    public boolean isCacheTabData;

    @SerializedName("is_fixed")
    public final boolean isFixed;

    @SerializedName("red_dot")
    public final GrouponRedDotStruct redDot;

    @SerializedName("tab_icon")
    public final TabIconInfo tabIcon;

    @SerializedName("tab_id")
    public final int tabId;

    @SerializedName("tab_name")
    public final String tabName;

    public final FeedTabInfo copy(int i, String str, TabIconInfo tabIconInfo, String str2, boolean z, boolean z2, boolean z3, C962920b3X c962920b3X, GrouponRedDotStruct grouponRedDotStruct) {
        return new FeedTabInfo(i, str, tabIconInfo, str2, z, z2, z3, c962920b3X, grouponRedDotStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedTabInfo)) {
            return false;
        }
        FeedTabInfo feedTabInfo = (FeedTabInfo) obj;
        return this.tabId == feedTabInfo.tabId && Intrinsics.areEqual(this.tabName, feedTabInfo.tabName) && Intrinsics.areEqual(this.tabIcon, feedTabInfo.tabIcon) && Intrinsics.areEqual(this.filterInfo, feedTabInfo.filterInfo) && this.clickItemTop == feedTabInfo.clickItemTop && this.isCacheTabData == feedTabInfo.isCacheTabData && this.isFixed == feedTabInfo.isFixed && Intrinsics.areEqual(this.bottomBar, feedTabInfo.bottomBar) && Intrinsics.areEqual(this.redDot, feedTabInfo.redDot);
    }

    public int hashCode() {
        int i = this.tabId * 31;
        String str = this.tabName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        TabIconInfo tabIconInfo = this.tabIcon;
        int iHashCode2 = (iHashCode + (tabIconInfo == null ? 0 : tabIconInfo.hashCode())) * 31;
        String str2 = this.filterInfo;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.clickItemTop ? 1231 : 1237)) * 31) + (this.isCacheTabData ? 1231 : 1237)) * 31) + (this.isFixed ? 1231 : 1237)) * 31;
        C962920b3X c962920b3X = this.bottomBar;
        int iHashCode4 = (iHashCode3 + (c962920b3X == null ? 0 : c962920b3X.hashCode())) * 31;
        GrouponRedDotStruct grouponRedDotStruct = this.redDot;
        return iHashCode4 + (grouponRedDotStruct != null ? grouponRedDotStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTabInfo(tabId=");
        sb.append(this.tabId);
        sb.append(", tabName=");
        sb.append(this.tabName);
        sb.append(", tabIcon=");
        sb.append(this.tabIcon);
        sb.append(", filterInfo=");
        sb.append(this.filterInfo);
        sb.append(", clickItemTop=");
        sb.append(this.clickItemTop);
        sb.append(", isCacheTabData=");
        sb.append(this.isCacheTabData);
        sb.append(", isFixed=");
        sb.append(this.isFixed);
        sb.append(", bottomBar=");
        sb.append(this.bottomBar);
        sb.append(", redDot=");
        sb.append(this.redDot);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C962920b3X getBottomBar() {
        return this.bottomBar;
    }

    public final boolean getClickItemTop() {
        return this.clickItemTop;
    }

    public final String getFilterInfo() {
        return this.filterInfo;
    }

    public final GrouponRedDotStruct getRedDot() {
        return this.redDot;
    }

    public final TabIconInfo getTabIcon() {
        return this.tabIcon;
    }

    public final int getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final boolean isCacheTabData() {
        return this.isCacheTabData;
    }

    public final boolean isFixed() {
        return this.isFixed;
    }

    public FeedTabInfo() {
        this(FeedTab.RECOMMEND.getTabId(), null, null, null, false, false, false, null, null);
    }

    public final void setCacheTabData(boolean z) {
        this.isCacheTabData = z;
    }

    public FeedTabInfo(int i, String str, TabIconInfo tabIconInfo, String str2, boolean z, boolean z2, boolean z3, C962920b3X c962920b3X, GrouponRedDotStruct grouponRedDotStruct) {
        this.tabId = i;
        this.tabName = str;
        this.tabIcon = tabIconInfo;
        this.filterInfo = str2;
        this.clickItemTop = z;
        this.isCacheTabData = z2;
        this.isFixed = z3;
        this.bottomBar = c962920b3X;
        this.redDot = grouponRedDotStruct;
    }
}
