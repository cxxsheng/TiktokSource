package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware;

import X.C2202131B0m;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1", f = "PadRefreshHistoryDataMiddleware.kt", i = {0, 0}, l = {49, 55}, m = "doRefresh", n = {"this", "dispatcher"}, s = {"L$0", "L$1"})
/* loaded from: classes42.dex */
public final class PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C2202131B0m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$1(C2202131B0m c2202131B0m, Continuation<? super PadRefreshHistoryDataMiddlewareKt$PadRefreshHistoryDataMiddleware$1$doRefresh$1> continuation) {
        super(continuation);
        this.this$0 = c2202131B0m;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
