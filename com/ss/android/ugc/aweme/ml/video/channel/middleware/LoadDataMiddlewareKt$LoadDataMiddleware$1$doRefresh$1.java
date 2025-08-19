package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1", f = "LoadDataMiddleware.kt", i = {0, 0, 0, 0}, l = {106, 116}, m = "doRefresh", n = {"this", "data", "dispatcher", "action"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes42.dex */
public final class LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LoadDataMiddlewareKt$LoadDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$1(LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1, Continuation<? super LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$1> continuation) {
        super(continuation);
        this.this$0 = loadDataMiddlewareKt$LoadDataMiddleware$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
