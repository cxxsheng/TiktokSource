package com.ss.android.ugc.aweme.im.sdk.module.session.expire;

import X.C1858320yLj;
import X.InterfaceC1858370yLo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LastMessageExpiredHandler implements InterfaceC1858370yLo {
    public static final Lazy<Long> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(661));
    public static final C1858320yLj LIZIZ = new C1858320yLj(7, 0, 0, false);

    @Override // X.InterfaceC1858370yLo
    public final void LIZIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }

    @Override // X.InterfaceC1858370yLo
    public final boolean LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1858320yLj c1858320yLjLIZJ = SessionExpiredHelper.LIZJ(conversation);
        if (c1858320yLjLIZJ == null) {
            c1858320yLjLIZJ = LIZIZ;
        }
        long createdAt = 0;
        if (conversation.getUnreadCount() > 0) {
            Message lastMessage = conversation.getLastMessage();
            if (lastMessage != null) {
                createdAt = lastMessage.getCreatedAt();
            }
            if (createdAt + (c1858320yLjLIZJ.LIZIZ() * 86400000) < LIZ.getValue().longValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
