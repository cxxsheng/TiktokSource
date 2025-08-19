package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* loaded from: classes6.dex */
public abstract class UseCase<P, R> {
    public final CoroutineDispatcher LIZ;

    public abstract Object LIZ(P p, Continuation<? super R> continuation);

    public UseCase() {
        ImThreadManager imThreadManager = ImThreadManager.LIZ;
        ExecutorCoroutineDispatcher dispatcher = ImThreadManager.LIZIZ();
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.LIZ = dispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(P r7, kotlin.coroutines.Continuation<? super kotlin.Result<? extends R>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase$invoke$1
            if (r0 == 0) goto L20
            r5 = r8
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase$invoke$1 r5 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase$invoke$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L2e
            if (r0 != r3) goto L26
            goto L42
        L20:
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase$invoke$1 r5 = new com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase$invoke$1
            r5.<init>(r6, r8)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = r6.LIZ     // Catch: java.lang.Exception -> L4c
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase$invoke$2 r1 = new com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase$invoke$2     // Catch: java.lang.Exception -> L4c
            r0 = 0
            r1.<init>(r6, r7, r0)     // Catch: java.lang.Exception -> L4c
            r5.label = r3     // Catch: java.lang.Exception -> L4c
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)     // Catch: java.lang.Exception -> L4c
            if (r1 != r4) goto L45
            return r4
        L42:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L4c
        L45:
            kotlin.Result r1 = (kotlin.Result) r1     // Catch: java.lang.Exception -> L4c
            java.lang.Object r0 = r1.m1875unboximpl()     // Catch: java.lang.Exception -> L4c
            return r0
        L4c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.bu.chatthemesettingpge.use39"
            java.lang.String r0 = "inv12ialu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase.LIZIZ(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
