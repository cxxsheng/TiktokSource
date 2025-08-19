package com.ss.android.ugc.aweme.payment.perf.lynx;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager", f = "LynxViewPreloadManager.kt", i = {0}, l = {107}, m = "initAnnieEnv", n = {"context"}, s = {"L$0"})
/* loaded from: classes13.dex */
public final class LynxViewPreloadManager$initAnnieEnv$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LynxViewPreloadManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxViewPreloadManager$initAnnieEnv$1(LynxViewPreloadManager lynxViewPreloadManager, Continuation<? super LynxViewPreloadManager$initAnnieEnv$1> continuation) {
        super(continuation);
        this.this$0 = lynxViewPreloadManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
