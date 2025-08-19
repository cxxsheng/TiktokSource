package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC547520LSp;
import X.C1021920cah;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes6.dex */
public final class MsgReachHandlerRecord {
    public final String LIZ;
    public final C1021920cah LIZIZ;
    public final MsgReachHandler LIZJ;
    public final ConflatedEventBus<AbstractC547520LSp> LIZLLL;
    public final Flow<IndexedValue<AbstractC547520LSp>> LJ;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$start$1
            if (r0 == 0) goto L24
            r5 = r7
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$start$1 r5 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$start$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L38
            if (r0 != r3) goto L30
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord r0 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord) r0
            goto L2a
        L24:
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$start$1 r5 = new com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$start$1
            r5.<init>(r6, r7)
            goto L12
        L2a:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L2e
            goto L70
        L2e:
            r2 = move-exception
            goto L7e
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler r0 = r6.LIZJ     // Catch: java.lang.Throwable -> L7c
            r0.LJIIL()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r2 = "MsgReachComponent"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = "MsgReachHandlerRecord of "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = r6.LIZ     // Catch: java.lang.Throwable -> L7c
            r1.append(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = " started"
            r1.append(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7c
            com.ss.android.agilelogger.ALog.e(r2, r0)     // Catch: java.lang.Throwable -> L7c
            kotlinx.coroutines.flow.Flow<kotlin.collections.IndexedValue<X.0LSp>> r2 = r6.LJ     // Catch: java.lang.Throwable -> L7c
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$start$2 r1 = new com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$start$2     // Catch: java.lang.Throwable -> L7c
            r0 = 0
            r1.<init>(r6, r0)     // Catch: java.lang.Throwable -> L7c
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L7c
            r5.label = r3     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.collectLatest(r2, r1, r5)     // Catch: java.lang.Throwable -> L7c
            if (r0 != r4) goto L6f
            return r4
        L6f:
            r0 = r6
        L70:
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler r1 = r0.LIZJ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r1.LJIILJJIL(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7c:
            r2 = move-exception
            r0 = r6
        L7e:
            com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler r1 = r0.LIZJ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r1.LJIILJJIL(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.AbstractC547520LSp r4) {
        /*
            r3 = this;
            java.lang.String r0 = "updateData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0cah r1 = r3.LIZIZ
            java.lang.String r2 = r3.LIZ
            r1.getClass()
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBottomBarCompatibleAB.LIZ()
            if (r0 == 0) goto L72
            boolean r0 = r1.LIZ
            if (r0 == 0) goto L5a
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            java.util.List r1 = r0.LJFF()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L3e
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3e
        L32:
            X.0ca2 r2 = r4.LIZ
            if (r2 == 0) goto L3d
            r1 = 17
            java.lang.String r0 = r3.LIZ
            com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt.LJ(r2, r1, r0)
        L3d:
            return
        L3e:
            java.util.Iterator r1 = r1.iterator()
        L42:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r1.next()
            X.1BNK r0 = (X.C1BNK) r0
            java.lang.String r0 = r0.LIZLLL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L42
            goto Lf1
        L5a:
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            java.util.List r1 = r0.LJ()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Ld7
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld7
            goto L32
        L72:
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            java.util.List r1 = r0.LJFF()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto La1
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La1
        L89:
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            java.util.List r1 = r0.LJ()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lbc
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lbc
            goto L32
        La1:
            java.util.Iterator r1 = r1.iterator()
        La5:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r0 = r1.next()
            X.1BNK r0 = (X.C1BNK) r0
            java.lang.String r0 = r0.LIZLLL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto La5
            goto Lf1
        Lbc:
            java.util.Iterator r1 = r1.iterator()
        Lc0:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r1.next()
            X.1BNK r0 = (X.C1BNK) r0
            java.lang.String r0 = r0.LIZLLL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lc0
            goto Lf1
        Ld7:
            java.util.Iterator r1 = r1.iterator()
        Ldb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r1.next()
            X.1BNK r0 = (X.C1BNK) r0
            java.lang.String r0 = r0.LIZLLL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Ldb
        Lf1:
            com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus<X.0LSp> r0 = r3.LIZLLL
            r0.LIZ(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord.LIZIZ(X.0LSp):void");
    }

    public MsgReachHandlerRecord(String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = tabId;
        C1021920cah c1021920cah = new C1021920cah(z);
        this.LIZIZ = c1021920cah;
        this.LIZJ = new MsgReachHandler(tabId, c1021920cah);
        ConflatedEventBus<AbstractC547520LSp> conflatedEventBus = new ConflatedEventBus<>(null);
        this.LIZLLL = conflatedEventBus;
        this.LJ = FlowKt.onEach(FlowKt.withIndex(FlowKt.filterNotNull(FlowKt.scan(conflatedEventBus.LIZIZ, null, new MsgReachHandlerRecord$processFlow$1(null)))), new MsgReachHandlerRecord$processFlow$2(this, null));
    }
}
