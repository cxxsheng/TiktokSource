package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes20.dex */
public final class FeelGoodInfo implements Serializable {

    @SerializedName("icon")
    public FeedbackEntranceIconStruct icon;

    @SerializedName("feelgood_lynx_entrance_schema")
    public String lynxEntranceSchema;

    @SerializedName("params")
    public Map<String, String> params;

    @SerializedName("show_entrance")
    public boolean showEntrance;

    @SerializedName("show_entrance_type")
    public int showEntranceType;

    @SerializedName("show_tips_card_index")
    public int showTipsCardIndex;

    @SerializedName("show_tips_duration_ms")
    public long showTipsDuration = 5000;

    @SerializedName("show_tips_start_delay_ms")
    public long showTipsStartDelay;

    @SerializedName("show_tips_type")
    public int showTipsType;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName("survey_task")
    public SearchSurveyTask surveyTask;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final FeedbackEntranceIconStruct getIcon() {
        return this.icon;
    }

    public final String getLynxEntranceSchema() {
        return this.lynxEntranceSchema;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final boolean getShowEntrance() {
        return this.showEntrance;
    }

    public final int getShowEntranceType() {
        return this.showEntranceType;
    }

    public final int getShowTipsCardIndex() {
        return this.showTipsCardIndex;
    }

    public final long getShowTipsDuration() {
        return this.showTipsDuration;
    }

    public final long getShowTipsStartDelay() {
        return this.showTipsStartDelay;
    }

    public final int getShowTipsType() {
        return this.showTipsType;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final SearchSurveyTask getSurveyTask() {
        return this.surveyTask;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setIcon(FeedbackEntranceIconStruct feedbackEntranceIconStruct) {
        this.icon = feedbackEntranceIconStruct;
    }

    public final void setLynxEntranceSchema(String str) {
        this.lynxEntranceSchema = str;
    }

    public final void setParams(Map<String, String> map) {
        this.params = map;
    }

    public final void setShowEntrance(boolean z) {
        this.showEntrance = z;
    }

    public final void setShowEntranceType(int i) {
        this.showEntranceType = i;
    }

    public final void setShowTipsCardIndex(int i) {
        this.showTipsCardIndex = i;
    }

    public final void setShowTipsDuration(long j) {
        this.showTipsDuration = j;
    }

    public final void setShowTipsStartDelay(long j) {
        this.showTipsStartDelay = j;
    }

    public final void setShowTipsType(int i) {
        this.showTipsType = i;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setSurveyTask(SearchSurveyTask searchSurveyTask) {
        this.surveyTask = searchSurveyTask;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
