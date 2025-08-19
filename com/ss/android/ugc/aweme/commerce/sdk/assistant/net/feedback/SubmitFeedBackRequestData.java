package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SubmitFeedBackRequestData {

    @SerializedName("conversation_id")
    public final String conversationId;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("ext")
    public final ExtRequestInfo ext;

    @SerializedName("feed_back_content")
    public final String feedBackContent;

    @SerializedName("feed_back_status")
    public final int feedBackStatus;

    @SerializedName("feed_back_title")
    public final String feedBackTitle;

    @SerializedName("msg_content")
    public final String msgContent;

    @SerializedName("msg_id")
    public final String msgId;

    @SerializedName("msg_query")
    public final String msgQuery;

    @SerializedName("msg_query_id")
    public final String msgQueryId;

    @SerializedName("scene_type")
    public final int sceneType;

    @SerializedName("session_id")
    public final String sessionId;

    public final SubmitFeedBackRequestData copy(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, ExtRequestInfo extRequestInfo) {
        return new SubmitFeedBackRequestData(str, i, str2, str3, str4, str5, str6, str7, str8, i2, str9, extRequestInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubmitFeedBackRequestData)) {
            return false;
        }
        SubmitFeedBackRequestData submitFeedBackRequestData = (SubmitFeedBackRequestData) obj;
        return Intrinsics.areEqual(this.msgId, submitFeedBackRequestData.msgId) && this.feedBackStatus == submitFeedBackRequestData.feedBackStatus && Intrinsics.areEqual(this.conversationId, submitFeedBackRequestData.conversationId) && Intrinsics.areEqual(this.sessionId, submitFeedBackRequestData.sessionId) && Intrinsics.areEqual(this.msgContent, submitFeedBackRequestData.msgContent) && Intrinsics.areEqual(this.feedBackTitle, submitFeedBackRequestData.feedBackTitle) && Intrinsics.areEqual(this.feedBackContent, submitFeedBackRequestData.feedBackContent) && Intrinsics.areEqual(this.msgQueryId, submitFeedBackRequestData.msgQueryId) && Intrinsics.areEqual(this.msgQuery, submitFeedBackRequestData.msgQuery) && this.sceneType == submitFeedBackRequestData.sceneType && Intrinsics.areEqual(this.enterFrom, submitFeedBackRequestData.enterFrom) && Intrinsics.areEqual(this.ext, submitFeedBackRequestData.ext);
    }

    public int hashCode() {
        String str = this.msgId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.feedBackStatus) * 31;
        String str2 = this.conversationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.msgContent;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.feedBackTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.feedBackContent;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.msgQueryId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.msgQuery;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.sceneType) * 31;
        String str9 = this.enterFrom;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ExtRequestInfo extRequestInfo = this.ext;
        return iHashCode9 + (extRequestInfo != null ? extRequestInfo.hashCode() : 0);
    }

    public String toString() {
        return "SubmitFeedBackRequestData(msgId=" + this.msgId + ", feedBackStatus=" + this.feedBackStatus + ", conversationId=" + this.conversationId + ", sessionId=" + this.sessionId + ", msgContent=" + this.msgContent + ", feedBackTitle=" + this.feedBackTitle + ", feedBackContent=" + this.feedBackContent + ", msgQueryId=" + this.msgQueryId + ", msgQuery=" + this.msgQuery + ", sceneType=" + this.sceneType + ", enterFrom=" + this.enterFrom + ", ext=" + this.ext + ')';
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final ExtRequestInfo getExt() {
        return this.ext;
    }

    public final String getFeedBackContent() {
        return this.feedBackContent;
    }

    public final int getFeedBackStatus() {
        return this.feedBackStatus;
    }

    public final String getFeedBackTitle() {
        return this.feedBackTitle;
    }

    public final String getMsgContent() {
        return this.msgContent;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public final String getMsgQuery() {
        return this.msgQuery;
    }

    public final String getMsgQueryId() {
        return this.msgQueryId;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public SubmitFeedBackRequestData() {
        this(null, 1, null, null, null, null, null, null, null, 1, null, null);
    }

    public SubmitFeedBackRequestData(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, ExtRequestInfo extRequestInfo) {
        this.msgId = str;
        this.feedBackStatus = i;
        this.conversationId = str2;
        this.sessionId = str3;
        this.msgContent = str4;
        this.feedBackTitle = str5;
        this.feedBackContent = str6;
        this.msgQueryId = str7;
        this.msgQuery = str8;
        this.sceneType = i2;
        this.enterFrom = str9;
        this.ext = extRequestInfo;
    }
}
