package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class SearchAiHistoryUpdateRequestItem {
    public transient String clientId;

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("search_id")
    public String searchId;

    public final String getClientId() {
        return this.clientId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final void setClientId(String str) {
        this.clientId = str;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }
}
