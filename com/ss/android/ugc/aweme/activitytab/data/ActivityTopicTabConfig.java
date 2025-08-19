package com.ss.android.ugc.aweme.activitytab.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes47.dex */
public final class ActivityTopicTabConfig implements Serializable {

    @SerializedName("activity_id")
    public String activityId = "";

    @SerializedName("activity_type")
    public Integer activityType = 0;

    @SerializedName("bottom_tab_theme")
    public int bottomTabTheme;

    @SerializedName("bubble_array")
    public List<ActivityTabBubbleUiRes> bubbleConfig;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("extra_info")
    public ExtraInfo extraInfo;

    @SerializedName("badge_array")
    public List<ActivityTabLabelUiRes> labelUiConfig;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("top_bar_item_config")
    public ActivityTabBarConfig tabBarUiConfig;

    @SerializedName("activity_tab_theme")
    public int tabTheme;

    @SerializedName("top_tab_theme")
    public int topTabTheme;

    public final String getActivityId() {
        return this.activityId;
    }

    public final Integer getActivityType() {
        return this.activityType;
    }

    public final int getBottomTabTheme() {
        return this.bottomTabTheme;
    }

    public final List<ActivityTabBubbleUiRes> getBubbleConfig() {
        return this.bubbleConfig;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final List<ActivityTabLabelUiRes> getLabelUiConfig() {
        return this.labelUiConfig;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final ActivityTabBarConfig getTabBarUiConfig() {
        return this.tabBarUiConfig;
    }

    public final int getTabTheme() {
        return this.tabTheme;
    }

    public final int getTopTabTheme() {
        return this.topTabTheme;
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setActivityType(Integer num) {
        this.activityType = num;
    }

    public final void setBottomTabTheme(int i) {
        this.bottomTabTheme = i;
    }

    public final void setBubbleConfig(List<ActivityTabBubbleUiRes> list) {
        this.bubbleConfig = list;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setExtraInfo(ExtraInfo extraInfo) {
        this.extraInfo = extraInfo;
    }

    public final void setLabelUiConfig(List<ActivityTabLabelUiRes> list) {
        this.labelUiConfig = list;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setTabBarUiConfig(ActivityTabBarConfig activityTabBarConfig) {
        this.tabBarUiConfig = activityTabBarConfig;
    }

    public final void setTabTheme(int i) {
        this.tabTheme = i;
    }

    public final void setTopTabTheme(int i) {
        this.topTabTheme = i;
    }
}
