package com.ss.android.ugc.aweme.goldbooster.time;

import com.bytedance.retrofit2.intercept.Interceptor;

/* loaded from: classes19.dex */
public final class TimeInterceptor implements Interceptor {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b3 A[EDGE_INSN: B:25:0x00b3->B:20:0x00b3 BREAK  A[LOOP:0: B:5:0x0028->B:27:0x0028], SYNTHETIC] */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r18) {
        /*
            r17 = this;
            java.lang.String r0 = "chain"
            r3 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.retrofit2.client.Request r2 = r3.request()
            long r9 = android.os.SystemClock.elapsedRealtime()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r9 = r9 / r0
            com.bytedance.retrofit2.SsResponse r8 = r3.proceed(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = r6 / r0
            java.util.List r0 = r8.headers()
            if (r0 == 0) goto Lb3
            java.util.Iterator r5 = r0.iterator()
        L28:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r2 = r5.next()
            com.bytedance.retrofit2.client.Header r2 = (com.bytedance.retrofit2.client.Header) r2
            java.lang.String r1 = r2.getName()
            java.lang.String r0 = "x-lite-server-time"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L28
            java.lang.String r1 = r2.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L67
            long r15 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Throwable -> L54
            goto L69
        L54:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.go.tim19.tim20"
            java.lang.String r2 = "palon"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L67:
            r15 = -1
        L69:
            long r13 = r6 - r9
            r1 = 0
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb3
            com.ss.android.ugc.aweme.goldbooster_api.time.IServerTimeService r12 = com.ss.android.ugc.aweme.downgradeimpl.DowngradeServerTimeServiceImpl.LIZJ()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.time.ITimeDiffHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r0)
            X.0fdP r12 = (X.InterfaceC1138920fdP) r12
            r0 = 2
            long r13 = r13 / r0
            long r13 = r13 + r15
            long r13 = r13 - r6
            long r2 = r12.LIZIZ()
            long r0 = r13 - r2
            long r3 = java.lang.Math.abs(r0)
            r1 = 10
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L28
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.just(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.computation()
            io.reactivex.Observable r2 = r1.observeOn(r0)
            com.ss.android.ugc.aweme.goldbooster.time.TimeInterceptor$calculateTime$1$1 r11 = new com.ss.android.ugc.aweme.goldbooster.time.TimeInterceptor$calculateTime$1$1
            r11.<init>()
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25
            r0 = 75
            r1.<init>(r11, r0)
            r2.subscribe(r1)
            goto L28
        Lb3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.time.TimeInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }
}
