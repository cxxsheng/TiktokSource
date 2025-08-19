package com.ss.android.ugc.aweme.tools.infini.erase.logic;

import X.InterfaceC1375750lnO;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class UploadSourceManager {
    public final String LIZ;
    public CompositeDisposable LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final HashMap<String, ArrayList<InterfaceC1375750lnO>> LIZIZ() {
        return (HashMap) this.LIZLLL.getValue();
    }

    public UploadSourceManager(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = creationId;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(186));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(965));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(658));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C1375760lnP r13, X.InterfaceC1375750lnO r14) {
        /*
            r12 = this;
            java.lang.String r0 = "requestParams"
            r9 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = r9.LIZ
            int r0 = r0.length()
            r3 = 1
            r5 = 0
            if (r0 != 0) goto L19
            if (r14 == 0) goto L18
            r9.LIZIZ()
            r14.onError()
        L18:
            return
        L19:
            r8 = r12
            kotlin.Lazy r0 = r8.LJ
            java.lang.Object r1 = r0.getValue()
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.String r0 = r9.LIZIZ()
            java.lang.Object r1 = r1.get(r0)
            X.0RtZ r1 = (X.C714460RtZ) r1
            r2 = 0
            if (r1 == 0) goto L3d
            if (r14 == 0) goto L3c
            r9.LIZIZ()
            r0 = 23
            X.C714460RtZ.LIZ(r1, r3, r2, r0)
            r14.onSuccess()
        L3c:
            return
        L3d:
            java.lang.String r4 = r9.LIZIZ()
            if (r14 == 0) goto L5e
            java.util.HashMap r0 = r8.LIZIZ()
            java.lang.Object r0 = r0.get(r4)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto L79
            java.util.HashMap r1 = r8.LIZIZ()
            X.0lnO[] r0 = new X.InterfaceC1375750lnO[r3]
            r0[r5] = r14
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            r1.put(r4, r0)
        L5e:
            kotlin.Lazy r0 = r8.LIZJ
            java.lang.Object r1 = r0.getValue()
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.String r0 = r9.LIZIZ()
            java.lang.Object r0 = r1.get(r0)
            io.reactivex.disposables.Disposable r0 = (io.reactivex.disposables.Disposable) r0
            if (r0 == 0) goto L7d
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto L7d
            return
        L79:
            r0.add(r14)
            goto L5e
        L7d:
            long r5 = java.lang.System.currentTimeMillis()
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r1 = "tool_performance_erase_upload_source"
            r0 = 10
            java.lang.String r10 = com.ss.android.ugc.aweme.shortvideo.aigc.manager.AigcEcgMonitor.LIZJ(r1, r3, r2, r0)
            X.0loK r0 = new X.0loK
            r0.<init>()
            io.reactivex.Observable r1 = io.reactivex.Observable.create(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS7S1300100_29 r4 = new kotlin.jvm.internal.ALambdaS7S1300100_29
            r11 = 2
            r4.<init>(r5, r7, r8, r9, r10, r11)
            Y.AConsumerS116S0100000_29 r2 = new Y.AConsumerS116S0100000_29
            r0 = 130(0x82, float:1.82E-43)
            r2.<init>(r4, r0)
            kotlin.jvm.internal.ALambdaS7S1300100_29 r4 = new kotlin.jvm.internal.ALambdaS7S1300100_29
            r11 = 3
            r4.<init>(r5, r7, r8, r9, r10, r11)
            Y.AConsumerS116S0100000_29 r1 = new Y.AConsumerS116S0100000_29
            r0 = 130(0x82, float:1.82E-43)
            r1.<init>(r4, r0)
            io.reactivex.disposables.Disposable r2 = r3.subscribe(r2, r1)
            kotlin.Lazy r0 = r8.LIZJ
            java.lang.Object r1 = r0.getValue()
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.String r0 = r9.LIZIZ()
            r1.put(r0, r2)
            io.reactivex.disposables.CompositeDisposable r0 = r8.LIZIZ
            if (r0 == 0) goto Lea
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isDisposed()
            if (r0 != 0) goto Lea
            io.reactivex.disposables.CompositeDisposable r0 = r8.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        Le6:
            r0.add(r2)
            return
        Lea:
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r8.LIZIZ = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto Le6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.erase.logic.UploadSourceManager.LIZ(X.0lnP, X.0lnO):void");
    }
}
