package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history;

import X.C1204280hKp;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.android.cachalot.core.model.FeedModel;

/* loaded from: classes20.dex */
public final class SearchAiHistoryModel {
    public static final C1204280hKp Companion = new Object() { // from class: X.0hKp
    };

    @SerializedName("client_id")
    public String clientId;

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_rank")
    public Integer conversationRank;

    @SerializedName("create_time")
    public Long createTime;
    public transient SearchAiHistoryModelExt ext;

    @SerializedName("message")
    public FeedModel message;

    @SerializedName("send_status")
    public String sendStatus;

    @SerializedName("type")
    public Integer type;

    public final String getClientId() {
        return this.clientId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Integer getConversationRank() {
        return this.conversationRank;
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final SearchAiHistoryModelExt getExt() {
        return this.ext;
    }

    public final FeedModel getMessage() {
        return this.message;
    }

    public final String getSendStatus() {
        return this.sendStatus;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setClientId(String str) {
        this.clientId = str;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationRank(Integer num) {
        this.conversationRank = num;
    }

    public final void setCreateTime(Long l) {
        this.createTime = l;
    }

    public final void setExt(SearchAiHistoryModelExt searchAiHistoryModelExt) {
        this.ext = searchAiHistoryModelExt;
    }

    public final void setMessage(FeedModel feedModel) {
        this.message = feedModel;
    }

    public final void setSendStatus(String str) {
        this.sendStatus = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
