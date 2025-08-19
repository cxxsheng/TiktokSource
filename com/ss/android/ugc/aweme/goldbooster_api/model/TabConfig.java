package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public final class TabConfig {

    @SerializedName("begin_time")
    public final long beginTime;

    @SerializedName("click_action")
    public final ClickAction clickAction;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("id")
    public final String id;

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    @SerializedName("need_login")
    public final boolean needLogin;

    @SerializedName("tab_icon")
    public final List<TabIcon> tabIcons;

    @SerializedName("tab_lottie")
    public final List<TabLottie> tabLotties;

    @SerializedName("tab_tips")
    public final List<TabTips> tapTips;

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final ClickAction getClickAction() {
        return this.clickAction;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final boolean getNeedLogin() {
        return this.needLogin;
    }

    public final List<TabIcon> getTabIcons() {
        return this.tabIcons;
    }

    public final List<TabLottie> getTabLotties() {
        return this.tabLotties;
    }

    public final List<TabTips> getTapTips() {
        return this.tapTips;
    }

    public TabConfig() {
        this(0L, 0L, null, false, null, null, null, null, null);
    }

    public TabConfig(long j, long j2, String str, boolean z, List<TabIcon> list, ClickAction clickAction, List<TabTips> list2, List<TabLottie> list3, Map<String, String> map) {
        this.beginTime = j;
        this.endTime = j2;
        this.id = str;
        this.needLogin = z;
        this.tabIcons = list;
        this.clickAction = clickAction;
        this.tapTips = list2;
        this.tabLotties = list3;
        this.logExtra = map;
    }
}
