package com.ss.android.ugc.aweme.ad.comment.fragment.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class FeedBackModel implements Serializable {

    @SerializedName("append_feedback")
    public FeedBackModel appendFeedback;

    @SerializedName("append_time")
    public String appendTime;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("digg_count")
    public int diggCount;

    @SerializedName("disable_llm_check")
    public boolean disableLlmCheck;

    @SerializedName("feedback_detail")
    public String feedBackDetail;

    @SerializedName("feedback_id")
    public long feedBackId;

    @SerializedName("grade")
    public int grade;

    @SerializedName("id")
    public int id;

    @SerializedName("image_list")
    public List<String> imageList;
    public boolean isReportLlmHighlight;
    public String llmExtractHighlight;
    public int position;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public List<String> reason;

    @SerializedName("reply_count")
    public long replyCount;

    @SerializedName("user")
    public User user;

    @SerializedName("user_digged")
    public boolean userDigged;

    public final FeedBackModel getAppendFeedback() {
        return this.appendFeedback;
    }

    public final String getAppendTime() {
        return this.appendTime;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final int getDiggCount() {
        return this.diggCount;
    }

    public final boolean getDisableLlmCheck() {
        return this.disableLlmCheck;
    }

    public final String getFeedBackDetail() {
        return this.feedBackDetail;
    }

    public final long getFeedBackId() {
        return this.feedBackId;
    }

    public final int getGrade() {
        return this.grade;
    }

    public final int getId() {
        return this.id;
    }

    public final List<String> getImageList() {
        return this.imageList;
    }

    public final String getLlmExtractHighlight() {
        return this.llmExtractHighlight;
    }

    public final int getPosition() {
        return this.position;
    }

    public final List<String> getReason() {
        return this.reason;
    }

    public final long getReplyCount() {
        return this.replyCount;
    }

    public final User getUser() {
        return this.user;
    }

    public final boolean getUserDigged() {
        return this.userDigged;
    }

    public final boolean isReportLlmHighlight() {
        return this.isReportLlmHighlight;
    }

    public final void setAppendFeedback(FeedBackModel feedBackModel) {
        this.appendFeedback = feedBackModel;
    }

    public final void setAppendTime(String str) {
        this.appendTime = str;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setDiggCount(int i) {
        this.diggCount = i;
    }

    public final void setDisableLlmCheck(boolean z) {
        this.disableLlmCheck = z;
    }

    public final void setFeedBackDetail(String str) {
        this.feedBackDetail = str;
    }

    public final void setFeedBackId(long j) {
        this.feedBackId = j;
    }

    public final void setGrade(int i) {
        this.grade = i;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setImageList(List<String> list) {
        this.imageList = list;
    }

    public final void setLlmExtractHighlight(String str) {
        this.llmExtractHighlight = str;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setReason(List<String> list) {
        this.reason = list;
    }

    public final void setReplyCount(long j) {
        this.replyCount = j;
    }

    public final void setReportLlmHighlight(boolean z) {
        this.isReportLlmHighlight = z;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public final void setUserDigged(boolean z) {
        this.userDigged = z;
    }
}
