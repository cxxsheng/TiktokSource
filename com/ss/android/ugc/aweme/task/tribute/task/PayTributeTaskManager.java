package com.ss.android.ugc.aweme.task.tribute.task;

import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class PayTributeTaskManager {
    public static long LIZ = System.currentTimeMillis();
    public static final ConcurrentHashMap<String, PayTributeTask> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> LIZJ = new ConcurrentHashMap<>();

    public static void LIZ() {
        ThreadUtilsKt.runOnMainThread(AFLambdaS323S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r4, com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTaskConfData r5) {
        /*
            java.lang.String r0 = "token"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "conf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask> r3 = com.ss.android.ugc.aweme.task.tribute.task.PayTributeTaskManager.LIZIZ
            boolean r0 = r3.containsKey(r4)
            if (r0 == 0) goto L3f
            java.lang.Object r2 = r3.get(r4)
            com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask r2 = (com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask) r2
            if (r2 == 0) goto L2e
        L1a:
            Y.ACallableS412S0100000_25 r1 = new Y.ACallableS412S0100000_25
            r0 = 18
            r1.<init>(r2, r0)
            bolts.Task.callInBackground(r1)
            kotlin.jvm.internal.ALambdaS856S0100000_25 r1 = new kotlin.jvm.internal.ALambdaS856S0100000_25
            r0 = 369(0x171, float:5.17E-43)
            r1.<init>(r2, r0)
            com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt.runOnMainThread(r1)
        L2e:
            r3.remove(r4)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.task.tribute.task.PayTributeTaskManager.LIZJ
            java.lang.String r0 = r5.getTimerTaskKey()
            if (r0 != 0) goto L3b
            java.lang.String r0 = ""
        L3b:
            r1.remove(r0, r4)
            return
        L3f:
            com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask r2 = new com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask
            r2.<init>(r4, r5)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.tribute.task.PayTributeTaskManager.LIZIZ(java.lang.String, com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTaskConfData):void");
    }
}
