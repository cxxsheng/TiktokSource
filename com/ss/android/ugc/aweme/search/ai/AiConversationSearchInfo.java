package com.ss.android.ugc.aweme.search.ai;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiConversationSearchInfo implements Serializable {

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_rank")
    public Integer conversationRank;

    @SerializedName("search_id")
    public String searchId;

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Integer getConversationRank() {
        return this.conversationRank;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationRank(Integer num) {
        this.conversationRank = num;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }
}
