package com.bytedance.im.core.stranger;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StrangerBox {
    public final int LIZ;
    public final Conversation LIZIZ;
    public final Conversation LIZJ;
    public final List<Conversation> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrangerBox)) {
            return false;
        }
        StrangerBox strangerBox = (StrangerBox) obj;
        return this.LIZ == strangerBox.LIZ && Intrinsics.areEqual(this.LIZIZ, strangerBox.LIZIZ) && Intrinsics.areEqual(this.LIZJ, strangerBox.LIZJ) && Intrinsics.areEqual(this.LIZLLL, strangerBox.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Conversation conversation = this.LIZJ;
        return ((iHashCode + (conversation == null ? 0 : conversation.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrangerBox{totalUnread:");
        sb.append(this.LIZ);
        sb.append(", cid:");
        sb.append(this.LIZIZ.getConversationId());
        sb.append(", lastMsgId:");
        Message lastMessage = this.LIZIZ.getLastMessage();
        if (lastMessage != null) {
            lValueOf = Long.valueOf(lastMessage.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StrangerBox(int i, Conversation latestConversation, Conversation conversation, List<? extends Conversation> strangerConversationList) {
        Intrinsics.checkNotNullParameter(latestConversation, "latestConversation");
        Intrinsics.checkNotNullParameter(strangerConversationList, "strangerConversationList");
        this.LIZ = i;
        this.LIZIZ = latestConversation;
        this.LIZJ = conversation;
        this.LIZLLL = strangerConversationList;
    }
}
