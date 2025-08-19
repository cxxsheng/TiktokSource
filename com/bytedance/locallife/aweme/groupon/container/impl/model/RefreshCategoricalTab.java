package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task.UpdateTabData;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public final class RefreshCategoricalTab {

    @SerializedName("current_tab")
    public String currentTab;

    @SerializedName("feed_tabs")
    public List<String> feedTabs;

    @SerializedName("refresh_tabs_info")
    public UpdateTabData refreshTabsInfo;

    @SerializedName("tab_list")
    public List<Integer> tabList;

    @SerializedName("tab_nodes")
    public List<FeedTabInfo> tabNodes;

    public final String getCurrentTab() {
        return this.currentTab;
    }

    public final List<String> getFeedTabs() {
        return this.feedTabs;
    }

    public final UpdateTabData getRefreshTabsInfo() {
        return this.refreshTabsInfo;
    }

    public final List<Integer> getTabList() {
        return this.tabList;
    }

    public final List<FeedTabInfo> getTabNodes() {
        return this.tabNodes;
    }

    public final void setCurrentTab(String str) {
        this.currentTab = str;
    }

    public final void setFeedTabs(List<String> list) {
        this.feedTabs = list;
    }

    public final void setRefreshTabsInfo(UpdateTabData updateTabData) {
        this.refreshTabsInfo = updateTabData;
    }

    public final void setTabList(List<Integer> list) {
        this.tabList = list;
    }

    public final void setTabNodes(List<FeedTabInfo> list) {
        this.tabNodes = list;
    }
}
