package com.ss.android.ugc.aweme.comment.model;

import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentGroupChatModel implements Serializable {
    public String conversationId;
    public Long conversationShortId;
    public String groupName;

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Long getConversationShortId() {
        return this.conversationShortId;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationShortId(Long l) {
        this.conversationShortId = l;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }
}
