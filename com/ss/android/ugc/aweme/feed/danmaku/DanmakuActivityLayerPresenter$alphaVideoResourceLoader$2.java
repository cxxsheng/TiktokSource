package com.ss.android.ugc.aweme.feed.danmaku;

import X.C1743760vMx;
import X.C848190X9a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$alphaVideoResourceLoader$2", f = "DanmakuActivityLayerPresenter.kt", i = {2, 2}, l = {149, 153, 161, 162}, m = "invokeSuspend", n = {"file", "orientationDir"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class DanmakuActivityLayerPresenter$alphaVideoResourceLoader$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1743760vMx>, Object> {
    public final /* synthetic */ C848190X9a $context;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ DanmakuActivityLayerPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuActivityLayerPresenter$alphaVideoResourceLoader$2(C848190X9a c848190X9a, DanmakuActivityLayerPresenter danmakuActivityLayerPresenter, Continuation<? super DanmakuActivityLayerPresenter$alphaVideoResourceLoader$2> continuation) {
        super(2, continuation);
        this.$context = c848190X9a;
        this.this$0 = danmakuActivityLayerPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuActivityLayerPresenter$alphaVideoResourceLoader$2(this.$context, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1743760vMx> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$alphaVideoResourceLoader$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
