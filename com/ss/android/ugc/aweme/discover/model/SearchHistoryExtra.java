package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchHistoryExtra implements Serializable {

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("search_id")
    public String searchId;

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }
}
