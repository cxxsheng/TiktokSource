package com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils;

import X.C03RD;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes12.dex */
public final class AppLogEventObserver {
    public static final CopyOnWriteArrayList<C03RD> LIZ = new CopyOnWriteArrayList<>();

    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r5, org.json.JSONObject r6) {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.AppLogLancetFilterExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            java.util.concurrent.CopyOnWriteArrayList<X.03RD> r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.AppLogEventObserver.LIZ
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L21:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.03RD r0 = (X.C03RD) r0
            boolean r0 = r0.LJJLIIIIJ(r5, r6)
            if (r0 == 0) goto L21
            r3.add(r1)
            goto L21
        L38:
            r0 = 1
            if (r4 == r0) goto L3e
            r0 = 3
            if (r4 != r0) goto L46
        L3e:
            boolean r0 = r3.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L75
        L46:
            kotlin.jvm.internal.ALambdaS178S1100000_1 r2 = new kotlin.jvm.internal.ALambdaS178S1100000_1
            r0 = 27
            r2.<init>(r5, r6, r0)
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L76
            java.util.Iterator r1 = r3.iterator()
        L57:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r1.next()
            X.03RD r0 = (X.C03RD) r0
            boolean r0 = r0.LJIL()
            if (r0 == 0) goto L57
        L69:
            java.util.concurrent.ExecutorService r1 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getBackgroundExecutor()
            X.03RF r0 = new X.03RF
            r0.<init>(r2)
            r1.execute(r0)
        L75:
            return
        L76:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.AppLogEventObserverExecAsyncOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L69
            r2.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.AppLogEventObserver.LIZ(java.lang.String, org.json.JSONObject):void");
    }
}
