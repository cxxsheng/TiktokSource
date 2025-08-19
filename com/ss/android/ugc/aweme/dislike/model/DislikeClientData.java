package com.ss.android.ugc.aweme.dislike.model;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes28.dex */
public final class DislikeClientData implements Serializable {

    @SerializedName("feed_survey")
    public String feedSurvey;

    @SerializedName("feel_good_token")
    public String feelGoodToken;

    @SerializedName("freq")
    public HashMap<String, Integer> freq;

    @SerializedName("options")
    public List<Object> options;

    @SerializedName("pop_up_min_progress")
    public int popUpMinProgress;

    @SerializedName("project_id")
    public String projectId;

    @SerializedName("question_version")
    public String questionVersion;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("send_cnt")
    public String sendCnt;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("theme")
    public String theme;

    @SerializedName("user")
    public FeelGoodUser user;

    @SerializedName("question_id")
    public String questionId = "";

    @SerializedName("parent_id")
    public Integer parentId = 0;

    @SerializedName("freq_strategy")
    public Integer freqStrategy = 0;

    @SerializedName("pop_up_max_progress")
    public int popUpMaxProgress = 100;

    @SerializedName("show_action_area")
    public Boolean showActionArea = Boolean.FALSE;

    @SerializedName("survey_style")
    public Integer surveyStyle = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra = new Extra();

    public final Extra getExtra() {
        return this.extra;
    }

    public final String getFeedSurvey() {
        return this.feedSurvey;
    }

    public final String getFeelGoodToken() {
        return this.feelGoodToken;
    }

    public final HashMap<String, Integer> getFreq() {
        return this.freq;
    }

    public final Integer getFreqStrategy() {
        return this.freqStrategy;
    }

    public final List<Object> getOptions() {
        return this.options;
    }

    public final Integer getParentId() {
        return this.parentId;
    }

    public final int getPopUpMaxProgress() {
        return this.popUpMaxProgress;
    }

    public final int getPopUpMinProgress() {
        return this.popUpMinProgress;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getQuestionId() {
        return this.questionId;
    }

    public final String getQuestionVersion() {
        return this.questionVersion;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getSendCnt() {
        return this.sendCnt;
    }

    public final Boolean getShowActionArea() {
        return this.showActionArea;
    }

    public final Integer getSurveyStyle() {
        return this.surveyStyle;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final FeelGoodUser getUser() {
        return this.user;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setFeedSurvey(String str) {
        this.feedSurvey = str;
    }

    public final void setFeelGoodToken(String str) {
        this.feelGoodToken = str;
    }

    public final void setFreq(HashMap<String, Integer> map) {
        this.freq = map;
    }

    public final void setFreqStrategy(Integer num) {
        this.freqStrategy = num;
    }

    public final void setOptions(List<Object> list) {
        this.options = list;
    }

    public final void setParentId(Integer num) {
        this.parentId = num;
    }

    public final void setPopUpMaxProgress(int i) {
        this.popUpMaxProgress = i;
    }

    public final void setPopUpMinProgress(int i) {
        this.popUpMinProgress = i;
    }

    public final void setProjectId(String str) {
        this.projectId = str;
    }

    public final void setQuestionId(String str) {
        this.questionId = str;
    }

    public final void setQuestionVersion(String str) {
        this.questionVersion = str;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setSendCnt(String str) {
        this.sendCnt = str;
    }

    public final void setShowActionArea(Boolean bool) {
        this.showActionArea = bool;
    }

    public final void setSurveyStyle(Integer num) {
        this.surveyStyle = num;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTheme(String str) {
        this.theme = str;
    }

    public final void setUser(FeelGoodUser feelGoodUser) {
        this.user = feelGoodUser;
    }
}
