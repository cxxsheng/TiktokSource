package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes38.dex */
public final class MissionCardStyle4 extends AbsMissionCardStyle {

    @SerializedName("item_activity_info")
    public List<ItemActivityStyle1> activityInfos;

    @SerializedName("button")
    public List<MissionCardButtonBody> bottomButtons;

    @SerializedName("sub_title_info")
    public MissionCardSubTitleBody bottomTitleInfo;

    @SerializedName("mission_desc")
    public String desc;

    @SerializedName("icon")
    public String icon;

    @SerializedName("item_status_info")
    public List<ItemActivityStyle2> statusInfos;

    public final List<ItemActivityStyle1> getActivityInfos() {
        return this.activityInfos;
    }

    public final List<MissionCardButtonBody> getBottomButtons() {
        return this.bottomButtons;
    }

    public final MissionCardSubTitleBody getBottomTitleInfo() {
        return this.bottomTitleInfo;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final List<ItemActivityStyle2> getStatusInfos() {
        return this.statusInfos;
    }

    public final void setActivityInfos(List<ItemActivityStyle1> list) {
        this.activityInfos = list;
    }

    public final void setBottomButtons(List<MissionCardButtonBody> list) {
        this.bottomButtons = list;
    }

    public final void setBottomTitleInfo(MissionCardSubTitleBody missionCardSubTitleBody) {
        this.bottomTitleInfo = missionCardSubTitleBody;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setStatusInfos(List<ItemActivityStyle2> list) {
        this.statusInfos = list;
    }
}
