package com.ss.android.ugc.awemepushapi;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushGuideMessage implements Serializable {

    @SerializedName("festival_reward_info")
    public String festivalInfo;
    public double groupId;

    @SerializedName("guide_video_selected")
    public String guideVideo;
    public List<PushGuideHeaderContentModel> headerContentModels;
    public String originDataStr;

    @SerializedName("selections")
    public List<PushGuideSelection> selections;

    @SerializedName("layout_type")
    public int type;

    @SerializedName("selection_title")
    public String selectionTitle = "";

    @SerializedName("negative_btn_text")
    public String leftBtnText = "";

    @SerializedName("positive_btn_text")
    public String rightBtnText = "";
    public String extraStr = "";
    public String showReason = "";
    public String ruleId = "";
    public int iconResId = -1;

    public final String getExtraStr() {
        return this.extraStr;
    }

    public final String getFestivalInfo() {
        return this.festivalInfo;
    }

    public final double getGroupId() {
        return this.groupId;
    }

    public final String getGuideVideo() {
        return this.guideVideo;
    }

    public final List<PushGuideHeaderContentModel> getHeaderContentModels() {
        return this.headerContentModels;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final String getLeftBtnText() {
        return this.leftBtnText;
    }

    public final String getOriginDataStr() {
        return this.originDataStr;
    }

    public final String getRightBtnText() {
        return this.rightBtnText;
    }

    public final String getRuleId() {
        return this.ruleId;
    }

    public final String getSelectionTitle() {
        return this.selectionTitle;
    }

    public final List<PushGuideSelection> getSelections() {
        return this.selections;
    }

    public final String getShowReason() {
        return this.showReason;
    }

    public final int getType() {
        return this.type;
    }

    public final void setExtraStr(String str) {
        this.extraStr = str;
    }

    public final void setFestivalInfo(String str) {
        this.festivalInfo = str;
    }

    public final void setGroupId(double d) {
        this.groupId = d;
    }

    public final void setGuideVideo(String str) {
        this.guideVideo = str;
    }

    public final void setHeaderContentModels(List<PushGuideHeaderContentModel> list) {
        this.headerContentModels = list;
    }

    public final void setIconResId(int i) {
        this.iconResId = i;
    }

    public final void setLeftBtnText(String str) {
        this.leftBtnText = str;
    }

    public final void setOriginDataStr(String str) {
        this.originDataStr = str;
    }

    public final void setRightBtnText(String str) {
        this.rightBtnText = str;
    }

    public final void setSelectionTitle(String str) {
        this.selectionTitle = str;
    }

    public final void setSelections(List<PushGuideSelection> list) {
        this.selections = list;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setRuleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ruleId = str;
    }

    public final void setShowReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showReason = str;
    }
}
