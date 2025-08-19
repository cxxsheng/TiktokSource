package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class TabList implements Serializable {

    @SerializedName("left_entrance")
    public EntranceData leftEntrance;

    @SerializedName("next_show_tab_config")
    public NextShowTabConfig nextShowTabConfig;

    @SerializedName("right_entrance")
    public EntranceData rightEntrance;

    @SerializedName("tab_list")
    public List<TabItemData> tabs;

    @SerializedName("track_data")
    public TrackerData trackerData;

    @SerializedName("ecom_scene_id")
    public String ecomSceneId = "";

    @SerializedName("default_tab_header_height")
    public Integer defaultTabHeaderHeight = 0;

    @SerializedName("default_tab_id")
    public String defaultTabId = "";

    @SerializedName("is_cold_launch_data")
    public Integer isColdLaunchData = 0;

    public final Integer getDefaultTabHeaderHeight() {
        return this.defaultTabHeaderHeight;
    }

    public final String getDefaultTabId() {
        return this.defaultTabId;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final EntranceData getLeftEntrance() {
        return this.leftEntrance;
    }

    public final NextShowTabConfig getNextShowTabConfig() {
        return this.nextShowTabConfig;
    }

    public final EntranceData getRightEntrance() {
        return this.rightEntrance;
    }

    public final List<TabItemData> getTabs() {
        return this.tabs;
    }

    public final TrackerData getTrackerData() {
        return this.trackerData;
    }

    public final Integer isColdLaunchData() {
        return this.isColdLaunchData;
    }

    public final void setColdLaunchData(Integer num) {
        this.isColdLaunchData = num;
    }

    public final void setDefaultTabHeaderHeight(Integer num) {
        this.defaultTabHeaderHeight = num;
    }

    public final void setDefaultTabId(String str) {
        this.defaultTabId = str;
    }

    public final void setEcomSceneId(String str) {
        this.ecomSceneId = str;
    }

    public final void setLeftEntrance(EntranceData entranceData) {
        this.leftEntrance = entranceData;
    }

    public final void setNextShowTabConfig(NextShowTabConfig nextShowTabConfig) {
        this.nextShowTabConfig = nextShowTabConfig;
    }

    public final void setRightEntrance(EntranceData entranceData) {
        this.rightEntrance = entranceData;
    }

    public final void setTabs(List<TabItemData> list) {
        this.tabs = list;
    }

    public final void setTrackerData(TrackerData trackerData) {
        this.trackerData = trackerData;
    }
}
