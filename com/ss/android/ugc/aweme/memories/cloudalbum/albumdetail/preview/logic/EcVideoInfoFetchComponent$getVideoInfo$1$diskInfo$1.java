package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic;

import X.C1294680jgd;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1", f = "EcVideoInfoFetchComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EcVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1294680jgd>, Object> {
    public final /* synthetic */ String $assetId;
    public int label;
    public final /* synthetic */ EcVideoInfoFetchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1(EcVideoInfoFetchComponent ecVideoInfoFetchComponent, String str, Continuation<? super EcVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = ecVideoInfoFetchComponent;
        this.$assetId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1(this.this$0, this.$assetId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1294680jgd> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            if (r0 != 0) goto L64
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent r0 = r7.this$0
            kotlin.Lazy r0 = r0.d
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoDiskCache r3 = (com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoDiskCache) r3
            java.lang.String r1 = r7.$assetId
            java.lang.Object r5 = r3.LIZ
            monitor-enter(r5)
            if (r1 == 0) goto L23
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L23
            r0 = 0
            goto L24
        L23:
            r0 = 1
        L24:
            r6 = 0
            if (r0 == 0) goto L29
            monitor-exit(r5)
            return r6
        L29:
            java.lang.String r1 = X.C0HJ8.LIZIZ(r1)     // Catch: java.lang.Throwable -> L61
            kotlin.Lazy r0 = r3.LIZIZ     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            X.0jg1 r0 = (X.C1294300jg1) r0     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            X.0jfu r0 = r0.LJI(r1)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            if (r0 == 0) goto L5d
            java.lang.String r2 = r0.LIZ()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            kotlin.Lazy r0 = r3.LIZJ     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            com.google.gson.Gson r1 = (com.google.gson.Gson) r1     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            java.lang.Class<X.0jgd> r0 = X.C1294680jgd.class
            java.lang.Object r6 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L61
            goto L5d
        L4e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.mem1.clo2.alb.pre2.log1.ecv1"
            java.lang.String r2 = "g"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L61
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L61
        L5d:
            X.0jgd r6 = (X.C1294680jgd) r6     // Catch: java.lang.Throwable -> L61
            monitor-exit(r5)
            return r6
        L61:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent$getVideoInfo$1$diskInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
