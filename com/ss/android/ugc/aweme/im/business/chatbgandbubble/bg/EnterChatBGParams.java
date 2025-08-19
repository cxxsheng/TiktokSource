package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EnterChatBGParams implements Serializable {
    public final String conversationId;
    public final HashMap<String, String> mobext;

    public final EnterChatBGParams copy(String conversationId, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new EnterChatBGParams(conversationId, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterChatBGParams)) {
            return false;
        }
        EnterChatBGParams enterChatBGParams = (EnterChatBGParams) obj;
        return Intrinsics.areEqual(this.conversationId, enterChatBGParams.conversationId) && Intrinsics.areEqual(this.mobext, enterChatBGParams.mobext);
    }

    public int hashCode() {
        int iHashCode = this.conversationId.hashCode() * 31;
        HashMap<String, String> map = this.mobext;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterChatBGParams(conversationId=");
        sb.append(this.conversationId);
        sb.append(", mobext=");
        sb.append(this.mobext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final HashMap<String, String> getMobext() {
        return this.mobext;
    }

    public EnterChatBGParams(String conversationId, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.conversationId = conversationId;
        this.mobext = map;
    }
}
