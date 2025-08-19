package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiConversationInfo implements Serializable {

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_rank")
    public Integer conversationRank;

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Integer getConversationRank() {
        return this.conversationRank;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationRank(Integer num) {
        this.conversationRank = num;
    }
}
