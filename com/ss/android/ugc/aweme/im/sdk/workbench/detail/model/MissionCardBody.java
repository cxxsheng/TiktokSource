package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class MissionCardBody implements Serializable {

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("mission_id")
    public String missionId;

    @SerializedName("mission_source")
    public Integer missionSource;

    @SerializedName("mission_card_style_attention_info")
    public MissionCardStyle1 style1;

    @SerializedName("mission_card_style_list_info")
    public MissionCardStyle2 style2;

    @SerializedName("mission_card_style_normal_info")
    public MissionCardStyle3 style3;

    @SerializedName("mission_card_style_activity_info")
    public MissionCardStyle4 style4;

    @SerializedName("show_type")
    public Integer taskStyle;

    @SerializedName("unread")
    public boolean unreadDot;

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getMissionId() {
        return this.missionId;
    }

    public final Integer getMissionSource() {
        return this.missionSource;
    }

    public final MissionCardStyle1 getStyle1() {
        return this.style1;
    }

    public final MissionCardStyle2 getStyle2() {
        return this.style2;
    }

    public final MissionCardStyle3 getStyle3() {
        return this.style3;
    }

    public final MissionCardStyle4 getStyle4() {
        return this.style4;
    }

    public final Integer getTaskStyle() {
        return this.taskStyle;
    }

    public final boolean getUnreadDot() {
        return this.unreadDot;
    }

    public int hashCode() {
        String str = this.missionId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setMissionId(String str) {
        this.missionId = str;
    }

    public final void setMissionSource(Integer num) {
        this.missionSource = num;
    }

    public final void setStyle1(MissionCardStyle1 missionCardStyle1) {
        this.style1 = missionCardStyle1;
    }

    public final void setStyle2(MissionCardStyle2 missionCardStyle2) {
        this.style2 = missionCardStyle2;
    }

    public final void setStyle3(MissionCardStyle3 missionCardStyle3) {
        this.style3 = missionCardStyle3;
    }

    public final void setStyle4(MissionCardStyle4 missionCardStyle4) {
        this.style4 = missionCardStyle4;
    }

    public final void setTaskStyle(Integer num) {
        this.taskStyle = num;
    }

    public final void setUnreadDot(boolean z) {
        this.unreadDot = z;
    }

    public boolean equals(Object obj) {
        MissionCardBody missionCardBody;
        String str;
        if (obj instanceof MissionCardBody) {
            missionCardBody = (MissionCardBody) obj;
        } else {
            missionCardBody = null;
        }
        if (missionCardBody == null || (str = missionCardBody.missionId) == null || !str.equals(this.missionId)) {
            return false;
        }
        return true;
    }
}
