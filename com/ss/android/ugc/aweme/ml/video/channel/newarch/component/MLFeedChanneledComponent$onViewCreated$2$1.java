package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLFeedChanneledComponent$onViewCreated$2$1", f = "MLFeedChanneledComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MLFeedChanneledComponent$onViewCreated$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MLFeedChanneledComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLFeedChanneledComponent$onViewCreated$2$1(MLFeedChanneledComponent mLFeedChanneledComponent, Continuation<? super MLFeedChanneledComponent$onViewCreated$2$1> continuation) {
        super(2, continuation);
        this.this$0 = mLFeedChanneledComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLFeedChanneledComponent$onViewCreated$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0060  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            if (r0 != 0) goto L78
            kotlin.ResultKt.throwOnFailure(r6)
            com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLFeedChanneledComponent r2 = r5.this$0
            java.util.List r1 = r2.LJJIIJZLJL()     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L60
            java.lang.String r0 = "1009FeedChanneled 3.channeledData 上屏: "
            X.C21331418Td.LIZ(r0, r1)     // Catch: java.lang.Throwable -> L62
            com.ss.android.ugc.aweme.ml.video.channel.newarch.data.DataProcessManager.LIZIZ(r1)     // Catch: java.lang.Throwable -> L62
            kotlin.Lazy r0 = r2.b     // Catch: java.lang.Throwable -> L62
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L62
            X.1B4Q r0 = (X.C1B4Q) r0     // Catch: java.lang.Throwable -> L62
            r0.LIZIZ()     // Catch: java.lang.Throwable -> L62
            X.0ME3 r0 = r2.LJIILIIL()     // Catch: java.lang.Throwable -> L62
            X.1B4h r0 = r0.getDataContext()     // Catch: java.lang.Throwable -> L62
            r0.clear()     // Catch: java.lang.Throwable -> L62
            kotlin.Lazy r0 = r2.b     // Catch: java.lang.Throwable -> L62
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L62
            X.1B4Q r0 = (X.C1B4Q) r0     // Catch: java.lang.Throwable -> L62
            java.util.List r0 = r0.LIZ(r1)     // Catch: java.lang.Throwable -> L62
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r0)     // Catch: java.lang.Throwable -> L62
            X.0ME3 r0 = r2.LJIILIIL()     // Catch: java.lang.Throwable -> L62
            X.1B4h r0 = r0.getDataContext()     // Catch: java.lang.Throwable -> L62
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L62
            X.0ME3 r0 = r2.LJIILIIL()     // Catch: java.lang.Throwable -> L62
            X.0Le9 r0 = r0.getViewContext()     // Catch: java.lang.Throwable -> L62
            X.1B63 r0 = r0.LIZ     // Catch: java.lang.Throwable -> L62
            if (r0 == 0) goto L60
            r0.LJ()     // Catch: java.lang.Throwable -> L62
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L62
        L5c:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L62
            goto L75
        L60:
            r0 = 0
            goto L5c
        L62:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ml.vi.cha1.new9.com3.MLFeedChanneledComponent$onViewCreated$2$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L75:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L78:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLFeedChanneledComponent$onViewCreated$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
