package com.bytedance.im.core.internal;

import X.InterfaceC1723430uqA;
import com.bytedance.im.core.model.Conversation;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class Internal {
    public static final Internal LIZ = new Internal();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(9));

    @JvmStatic
    public static final InterfaceC1723430uqA LIZ() {
        LIZ.getClass();
        return (DefaultBridge) LIZIZ.getValue();
    }

    public static final class DefaultBridge implements InterfaceC1723430uqA {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(94));
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(93));

        @Override // X.InterfaceC1723430uqA
        public final long LIZ(Conversation conversation) {
            boolean z;
            long lastMessageIndex;
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            String conversationId = conversation.getConversationId();
            if (conversationId != null && conversationId.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return conversation.getLastMessageIndex() + 1;
            }
            Long l = (Long) ((ConcurrentHashMap) this.LIZIZ.getValue()).get(conversation.getConversationId());
            if (l != null) {
                lastMessageIndex = l.longValue();
            } else {
                lastMessageIndex = 0;
            }
            if (lastMessageIndex < conversation.getLastMessageIndex()) {
                lastMessageIndex = conversation.getLastMessageIndex();
            }
            long j = lastMessageIndex + 1;
            ((ConcurrentHashMap) this.LIZIZ.getValue()).put(conversation.getConversationId(), Long.valueOf(j));
            return j;
        }

        @Override // X.InterfaceC1723430uqA
        public final long LIZIZ(Conversation conversation) {
            boolean z;
            long lastMessageOrderIndex;
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            String conversationId = conversation.getConversationId();
            if (conversationId != null && conversationId.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return conversation.getLastMessageOrderIndex() + 1;
            }
            Long l = (Long) ((ConcurrentHashMap) this.LIZ.getValue()).get(conversation.getConversationId());
            if (l != null) {
                lastMessageOrderIndex = l.longValue();
            } else {
                lastMessageOrderIndex = 0;
            }
            if (lastMessageOrderIndex < conversation.getLastMessageOrderIndex()) {
                lastMessageOrderIndex = conversation.getLastMessageOrderIndex();
            }
            long j = lastMessageOrderIndex + 1;
            ((ConcurrentHashMap) this.LIZ.getValue()).put(conversation.getConversationId(), Long.valueOf(j));
            return j;
        }
    }
}
