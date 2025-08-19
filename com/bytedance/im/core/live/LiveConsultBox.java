package com.bytedance.im.core.live;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LiveConsultBox {
    public final long LIZ;
    public final Conversation LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveConsultBox)) {
            return false;
        }
        LiveConsultBox liveConsultBox = (LiveConsultBox) obj;
        return this.LIZ == liveConsultBox.LIZ && Intrinsics.areEqual(this.LIZIZ, liveConsultBox.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Conversation conversation = this.LIZIZ;
        return i + (conversation == null ? 0 : conversation.hashCode());
    }

    public final String toString() {
        String conversationId;
        Message lastMessage;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveConsultBox{totalUnread:");
        sb.append(this.LIZ);
        sb.append(", cid:");
        Conversation conversation = this.LIZIZ;
        Long lValueOf = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        sb.append(", lastMsgId:");
        Conversation conversation2 = this.LIZIZ;
        if (conversation2 != null && (lastMessage = conversation2.getLastMessage()) != null) {
            lValueOf = Long.valueOf(lastMessage.getMsgId());
        }
        sb.append(lValueOf);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LiveConsultBox(long j, Conversation conversation) {
        this.LIZ = j;
        this.LIZIZ = conversation;
    }
}
