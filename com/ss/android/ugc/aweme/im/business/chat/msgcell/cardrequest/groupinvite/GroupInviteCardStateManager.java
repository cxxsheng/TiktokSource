package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.groupinvite;

import X.AbstractC787990Uos;
import X.C787980Uor;
import X.C788020Uov;
import X.RunnableC788010Uou;
import android.os.Handler;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class GroupInviteCardStateManager extends AbstractC787990Uos {
    public static final GroupInviteCardStateManager LIZJ = new GroupInviteCardStateManager();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(678));

    public final void LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String requestId = String.valueOf(message.getMsgId());
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        LinkedHashMap linkedHashMap = (LinkedHashMap) AbstractC787990Uos.LIZ;
        LruCache lruCache = (LruCache) linkedHashMap.get("GroupCardStateManager");
        if (lruCache != null) {
            C788020Uov c788020Uov = (C788020Uov) lruCache.get(requestId);
            if (c788020Uov == null) {
                c788020Uov = new C788020Uov();
            }
            c788020Uov.LIZJ = message;
            c788020Uov.LIZ = "GroupCardStateManager";
            c788020Uov.LIZIZ = requestId;
            lruCache.put(requestId, c788020Uov);
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) AbstractC787990Uos.LIZIZ;
            C787980Uor c787980Uor = (C787980Uor) linkedHashMap2.get(c788020Uov.LIZ);
            if (c787980Uor != null) {
                LruCache lruCache2 = (LruCache) linkedHashMap.get(c788020Uov.LIZ);
                if (lruCache2 != null) {
                    lruCache2.get(c788020Uov.LIZIZ);
                }
                if (System.currentTimeMillis() - c787980Uor.LIZLLL < 1000) {
                    C787980Uor c787980Uor2 = (C787980Uor) linkedHashMap2.get(c788020Uov.LIZ);
                    if (c787980Uor2 != null) {
                        RunnableC788010Uou runnableC788010Uou = c787980Uor2.LIZJ;
                        Handler handler = c787980Uor2.LIZIZ;
                        runnableC788010Uou.LIZ(c788020Uov, Boolean.FALSE);
                        QmiHandler.removeCallbacks2(handler, runnableC788010Uou);
                        handler.postDelayed(runnableC788010Uou, 300L);
                        return;
                    }
                    return;
                }
                c787980Uor.LIZLLL = System.currentTimeMillis();
                C787980Uor c787980Uor3 = (C787980Uor) linkedHashMap2.get(c788020Uov.LIZ);
                if (c787980Uor3 == null) {
                    return;
                }
                RunnableC788010Uou runnableC788010Uou2 = new RunnableC788010Uou(this, c788020Uov.LIZ);
                runnableC788010Uou2.LIZ(c788020Uov, Boolean.FALSE);
                c787980Uor3.LIZIZ.postDelayed(runnableC788010Uou2, 300L);
                c787980Uor3.LIZJ = runnableC788010Uou2;
            }
        }
    }
}
