package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor;

import X.C1847130y3g;
import X.InterfaceC2397151Ily;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class MonitorPipeLine<T, O> implements InterfaceC2397151Ily<T, O> {
    public void LIZJ(Throwable tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
    }

    public abstract Observable<O> LIZLLL(T t2, C1847130y3g c1847130y3g);

    public String LIZIZ() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        ((java.util.ArrayList) r3.LIZLLL).add(new X.C1853830yEU(r4));
     */
    @Override // X.InterfaceC2397151Ily
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<O> LIZ(T r11, final X.C1847130y3g r12) {
        /*
            r10 = this;
            java.lang.String r0 = "shareContext"
            r5 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.String r1 = r5.LIZIZ
            r6 = r10
            java.lang.String r4 = r6.LIZIZ()
            java.lang.String r0 = "processId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yEV> r0 = X.C1853850yEW.LIZ
            java.lang.Object r3 = r0.get(r1)
            if (r3 != 0) goto L2f
            X.0yEV r3 = new X.0yEV
            r3.<init>(r1)
            java.lang.Object r0 = r0.putIfAbsent(r1, r3)
            if (r0 == 0) goto L2f
            r3 = r0
        L2f:
            X.0yEV r3 = (X.C1853840yEV) r3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            monitor-enter(r3)
            r3.LIZIZ = r4     // Catch: java.lang.Throwable -> Laf
            java.util.List<X.0yEU> r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> Laf
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Laf
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Laf
        L3f:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Laf
            if (r0 == 0) goto L56
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Laf
            r0 = r1
            X.0yEU r0 = (X.C1853830yEU) r0     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = r0.LIZ     // Catch: java.lang.Throwable -> Laf
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)     // Catch: java.lang.Throwable -> Laf
            if (r0 == 0) goto L3f
            if (r1 != 0) goto L62
        L56:
            java.util.List<X.0yEU> r1 = r3.LIZLLL     // Catch: java.lang.Throwable -> Laf
            X.0yEU r0 = new X.0yEU     // Catch: java.lang.Throwable -> Laf
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Laf
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> Laf
            r1.add(r0)     // Catch: java.lang.Throwable -> Laf
        L62:
            monitor-exit(r3)
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            io.reactivex.Observable r3 = io.reactivex.Observable.just(r0)
            kotlin.jvm.internal.ALambdaS259S0300000_36 r2 = new kotlin.jvm.internal.ALambdaS259S0300000_36
            r0 = 16
            r2.<init>(r6, r11, r5, r0)
            Y.AFunctionS468S0100000_36 r1 = new Y.AFunctionS468S0100000_36
            r0 = 8
            r1.<init>(r2, r0)
            io.reactivex.Observable r2 = r3.flatMap(r1)
            kotlin.jvm.internal.ALambdaS44S0200100_36 r4 = new kotlin.jvm.internal.ALambdaS44S0200100_36
            r9 = 5
            r4.<init>(r5, r6, r7, r9)
            Y.AConsumerS123S0100000_36 r1 = new Y.AConsumerS123S0100000_36
            r0 = 72
            r1.<init>(r4, r0)
            io.reactivex.Observable r2 = r2.doOnNext(r1)
            kotlin.jvm.internal.ALambdaS44S0200100_36 r4 = new kotlin.jvm.internal.ALambdaS44S0200100_36
            r9 = 6
            r4.<init>(r5, r6, r7, r9)
            Y.AConsumerS123S0100000_36 r1 = new Y.AConsumerS123S0100000_36
            r0 = 72
            r1.<init>(r4, r0)
            io.reactivex.Observable r1 = r2.doOnError(r1)
            X.0yEY r0 = new X.0yEY
            r0.<init>()
            io.reactivex.Observable r1 = r1.doOnComplete(r0)
            java.lang.String r0 = "doOnComplete(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Laf:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine.LIZ(java.lang.Object, X.0y3g):io.reactivex.Observable");
    }
}
