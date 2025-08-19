package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import X.C1IR8;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes20.dex */
public final class AiStreamCommandData implements C1IR8 {

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_rank")
    public Integer conversationRank;

    @SerializedName("data")
    public CopyOnWriteArrayList<AiStreamCommand> data;

    @SerializedName("key")
    public String key;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("next_key")
    public String nextKey;
    public transient Map<String, Object> requestParams;
    public transient Integer retryRequestCount;

    @SerializedName("search_id")
    public String searchId;

    @SerializedName("search_keyword")
    public String searchKeyword;

    @SerializedName("search_unique_id")
    public String searchUniqueId;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("status_message")
    public String statusMessage;

    @Override // X.C1IR8
    public int ack() {
        return -2;
    }

    @Override // X.C1IR8
    public int resultStatus() {
        return 0;
    }

    @Override // X.C1IR8
    public void setReceivedTimeStamp(long j) {
    }

    @Override // X.C1IR8
    public int size() {
        return 0;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Integer getConversationRank() {
        return this.conversationRank;
    }

    public final CopyOnWriteArrayList<AiStreamCommand> getData() {
        return this.data;
    }

    public final String getKey() {
        return this.key;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final String getNextKey() {
        return this.nextKey;
    }

    public final Map<String, Object> getRequestParams() {
        return this.requestParams;
    }

    public final Integer getRetryRequestCount() {
        return this.retryRequestCount;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public final String getSearchUniqueId() {
        return this.searchUniqueId;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final boolean isError() {
        Integer num = this.statusCode;
        if (num != null && num.intValue() == 200) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiStreamCommandData(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationRank(Integer num) {
        this.conversationRank = num;
    }

    public final void setData(CopyOnWriteArrayList<AiStreamCommand> copyOnWriteArrayList) {
        this.data = copyOnWriteArrayList;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setNextKey(String str) {
        this.nextKey = str;
    }

    public final void setRequestParams(Map<String, Object> map) {
        this.requestParams = map;
    }

    public final void setRetryRequestCount(Integer num) {
        this.retryRequestCount = num;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setSearchKeyword(String str) {
        this.searchKeyword = str;
    }

    public final void setSearchUniqueId(String str) {
        this.searchUniqueId = str;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMessage(String str) {
        this.statusMessage = str;
    }
}
