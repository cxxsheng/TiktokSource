package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import X.AbstractC1673680tXv;
import X.C146D;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import Y.AObjectS146S0100000_6;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AsyncFeedVideoSubLokiController extends AbstractC1673680tXv {
    public final ConcurrentHashMap<Runnable, Long> d;
    public final AObjectS146S0100000_6 e;

    @Override // X.AbstractC1673680tXv
    public final boolean LJIIIIZZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final X.InterfaceC21510018zv r12) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController.LJI(X.18zv):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC374620Efh r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController$onLifecycle$1
            if (r0 == 0) goto L4e
            r4 = r7
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController$onLifecycle$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController$onLifecycle$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3e
            if (r1 != r0) goto L54
            java.lang.Object r6 = r4.L$1
            java.lang.Object r1 = r4.L$0
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController r1 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController) r1
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            boolean r0 = r6 instanceof X.C215149191s
            if (r0 == 0) goto L34
            java.util.concurrent.ConcurrentHashMap<java.lang.Runnable, java.lang.Long> r0 = r1.d
            r0.clear()
        L31:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L34:
            boolean r0 = r6 instanceof X.C1674810tZk
            if (r0 == 0) goto L31
            Y.AObjectS146S0100000_6 r0 = r1.e
            r0.onChanged(r6)
            goto L31
        L3e:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.L$1 = r6
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L4c
            return r2
        L4c:
            r1 = r5
            goto L28
        L4e:
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController$onLifecycle$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController$onLifecycle$1
            r4.<init>(r5, r7)
            goto L12
        L54:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController.LIZIZ(X.0Efh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncFeedVideoSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider, Function1<? super InterfaceC21510018zv, Boolean> isEnterClearedProvider) {
        super(provider, lokiProvider, isEnterClearedProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
        this.d = new ConcurrentHashMap<>();
        this.e = new AObjectS146S0100000_6(this, 117);
    }
}
