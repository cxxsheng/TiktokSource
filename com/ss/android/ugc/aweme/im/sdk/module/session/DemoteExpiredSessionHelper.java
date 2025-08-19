package com.ss.android.ugc.aweme.im.sdk.module.session;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.DemoteExpiredSessionExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public final class DemoteExpiredSessionHelper {
    public static long LIZ;
    public static boolean LIZIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(659));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(657));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(658));

    static {
        LIZ(true);
    }

    public static boolean LIZIZ(long j) {
        if (LIZIZ) {
            if (DemoteExpiredSessionExperiment.LIZ() > 0 && j > 0 && j < ((Number) LIZLLL.getValue()).longValue()) {
                return true;
            }
            return false;
        }
        if (DemoteExpiredSessionExperiment.LIZ() > 0 && j > 0 && j < ((Number) LJ.getValue()).longValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Conversation conversation) {
        long unreadCount;
        boolean z;
        if (conversation != null) {
            unreadCount = conversation.getUnreadCount();
        } else {
            unreadCount = 0;
        }
        if (unreadCount <= 0 || conversation == null) {
            return false;
        }
        long unreadDemoteTime = conversation.getUnreadDemoteTime();
        boolean zLIZIZ = LIZIZ(unreadDemoteTime);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("demoteSession: conversationId = ");
        sb.append(conversation.getConversationId());
        sb.append(", lastMessage is null: ");
        if (conversation.getLastMessage() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", unreadCount = ");
        sb.append(conversation.getUnreadCount());
        sb.append(", demoteTime = ");
        sb.append(unreadDemoteTime);
        sb.append(", needDemote = ");
        sb.append(zLIZIZ);
        IMLog.i("DemoteExpiredSessionHelper", StringBuilderCache.release(sb));
        if (!zLIZIZ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(boolean r10) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper.LIZ(boolean):void");
    }
}
