package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository", f = "PreloadRepository.kt", i = {0, 0, 0, 0}, l = {344}, m = "firstRefreshData", n = {"this", "outFlowParams", "params", "tryCount"}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes42.dex */
public final class PreloadRepository$firstRefreshData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PreloadRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadRepository$firstRefreshData$1(PreloadRepository preloadRepository, Continuation<? super PreloadRepository$firstRefreshData$1> continuation) {
        super(continuation);
        this.this$0 = preloadRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
