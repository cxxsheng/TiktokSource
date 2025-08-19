package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatcall;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatCallState extends C05I4 {
    public final ChatCallContent content;
    public final Message msg;
    public final boolean showMsgBubble;

    public final ChatCallState copy(ChatCallContent chatCallContent, Message message, boolean z) {
        return new ChatCallState(chatCallContent, message, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatCallState)) {
            return false;
        }
        ChatCallState chatCallState = (ChatCallState) obj;
        return Intrinsics.areEqual(this.content, chatCallState.content) && Intrinsics.areEqual(this.msg, chatCallState.msg) && this.showMsgBubble == chatCallState.showMsgBubble;
    }

    public int hashCode() {
        ChatCallContent chatCallContent = this.content;
        int iHashCode = (chatCallContent == null ? 0 : chatCallContent.hashCode()) * 31;
        Message message = this.msg;
        return ((iHashCode + (message != null ? message.hashCode() : 0)) * 31) + (this.showMsgBubble ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatCallState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", showMsgBubble=");
        sb.append(this.showMsgBubble);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ChatCallContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public final boolean getShowMsgBubble() {
        return this.showMsgBubble;
    }

    public ChatCallState() {
        this(null, null, false);
    }

    public ChatCallState(ChatCallContent chatCallContent, Message message, boolean z) {
        this.content = chatCallContent;
        this.msg = message;
        this.showMsgBubble = z;
    }
}
