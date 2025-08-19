package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import X.AbstractC1673680tXv;
import X.C146D;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AsyncLokiCommonController extends AbstractC1673680tXv {
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onBind$1
            if (r0 == 0) goto L5b
            r4 = r6
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onBind$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onBind$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L51
            if (r0 != r3) goto L61
            kotlin.ResultKt.throwOnFailure(r2)
        L22:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.innovation.AdFontProviderSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4c
            com.lynx.canvas.CanvasFontRegistry r2 = com.lynx.canvas.CanvasFontRegistry.GetInstance()
            X.0tY3 r0 = X.C1673760tY3.LIZ
            if (r0 != 0) goto L3f
            X.0tY3 r0 = new X.0tY3
            r0.<init>()
            X.C1673760tY3.LIZ = r0
        L3f:
            X.0tY3 r0 = X.C1673760tY3.LIZ
            java.lang.String r1 = "innovation_DouyinSansBold"
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.LIZ(r1)
        L49:
            r2.registerFont(r1, r0, r3, r3)
        L4c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4f:
            r0 = 0
            goto L49
        L51:
            kotlin.ResultKt.throwOnFailure(r2)
            r4.label = r3
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r1) goto L22
            return r1
        L5b:
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onBind$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onBind$1
            r4.<init>(r5, r6)
            goto L12
        L61:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC374620Efh r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onLifecycle$1
            if (r0 == 0) goto L48
            r4 = r9
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onLifecycle$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onLifecycle$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L48
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L38
            if (r1 != r0) goto Lab
            java.lang.Object r8 = r4.L$1
            X.0Efh r8 = (X.InterfaceC374620Efh) r8
            java.lang.Object r1 = r4.L$0
            X.0tXv r1 = (X.AbstractC1673680tXv) r1
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            boolean r0 = r8 instanceof X.C1673570tXk
            if (r0 == 0) goto La8
            X.0tXk r8 = (X.C1673570tXk) r8
            boolean r6 = r8.LIZ
            int r5 = r8.LIZIZ
            r1.getClass()
            goto L4e
        L38:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r7
            r4.L$1 = r8
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L46
            return r2
        L46:
            r1 = r7
            goto L2a
        L48:
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onLifecycle$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController$onLifecycle$1
            r4.<init>(r7, r9)
            goto L12
        L4e:
            X.0tXc r0 = r1.b     // Catch: java.lang.Throwable -> L7a
            X.191Z r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L78
            com.bytedance.ies.android.loki_api.event.ILokiBus r3 = r0.LIZ()     // Catch: java.lang.Throwable -> L7a
            if (r3 == 0) goto L78
            java.lang.String r2 = "onPanelShowEvent"
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7a
            r1.<init>()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = "value"
            org.json.JSONObject r1 = r1.put(r0, r6)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = "type"
            org.json.JSONObject r0 = r1.put(r0, r5)     // Catch: java.lang.Throwable -> L7a
            r3.LJ(r2, r0)     // Catch: java.lang.Throwable -> L7a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7a
        L74:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7a
            goto L8d
        L78:
            r0 = 0
            goto L74
        L7a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.f.lok.con2.asy.asy18"
            java.lang.String r2 = "senpanssta10"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L8d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "sendPanelShowStats: isShow "
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = "  type: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "AsyncLokiCommonController"
            com.bytedance.android.ug.Log.d(r0, r1)
        La8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lab:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController.LIZIZ(X.0Efh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncLokiCommonController(C146D provider, InterfaceC1673490tXc lokiProvider, Function1<? super InterfaceC21510018zv, Boolean> isEnterClearedProvider) {
        super(provider, lokiProvider, isEnterClearedProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
    }
}
