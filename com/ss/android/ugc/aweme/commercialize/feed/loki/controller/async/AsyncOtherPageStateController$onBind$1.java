package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncOtherPageStateController", f = "AsyncOtherPageStateController.kt", i = {0}, l = {GsonReflectExperiment.GSON_REDEX_CACHE_NEED}, m = "onBind", n = {"this"}, s = {"L$0"})
/* loaded from: classes28.dex */
public final class AsyncOtherPageStateController$onBind$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AsyncOtherPageStateController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncOtherPageStateController$onBind$1(AsyncOtherPageStateController asyncOtherPageStateController, Continuation<? super AsyncOtherPageStateController$onBind$1> continuation) {
        super(continuation);
        this.this$0 = asyncOtherPageStateController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
