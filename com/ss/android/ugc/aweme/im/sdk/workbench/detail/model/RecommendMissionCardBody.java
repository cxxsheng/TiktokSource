package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class RecommendMissionCardBody implements Serializable {

    @SerializedName("get_all_jump_schema")
    public String allJumpSchema;

    @SerializedName("mission_source")
    public Integer missionSource;

    @SerializedName("show_type")
    public Integer recommendStyle;

    @SerializedName("recommend_title")
    public String recommendTitle;

    @SerializedName("recommend_mission_icon_info")
    public List<RecommendMissionStyle2> styleIcon;

    @SerializedName("recommend_mission_normal_info")
    public List<RecommendMissionStyle1> styleNormal;

    public final String getAllJumpSchema() {
        return this.allJumpSchema;
    }

    public final Integer getMissionSource() {
        return this.missionSource;
    }

    public final Integer getRecommendStyle() {
        return this.recommendStyle;
    }

    public final String getRecommendTitle() {
        return this.recommendTitle;
    }

    public final List<RecommendMissionStyle2> getStyleIcon() {
        return this.styleIcon;
    }

    public final List<RecommendMissionStyle1> getStyleNormal() {
        return this.styleNormal;
    }

    public final void setAllJumpSchema(String str) {
        this.allJumpSchema = str;
    }

    public final void setMissionSource(Integer num) {
        this.missionSource = num;
    }

    public final void setRecommendStyle(Integer num) {
        this.recommendStyle = num;
    }

    public final void setRecommendTitle(String str) {
        this.recommendTitle = str;
    }

    public final void setStyleIcon(List<RecommendMissionStyle2> list) {
        this.styleIcon = list;
    }

    public final void setStyleNormal(List<RecommendMissionStyle1> list) {
        this.styleNormal = list;
    }
}
