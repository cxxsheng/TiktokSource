package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncLokiCommonController", f = "AsyncLokiCommonController.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "onBind", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AsyncLokiCommonController$onBind$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AsyncLokiCommonController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncLokiCommonController$onBind$1(AsyncLokiCommonController asyncLokiCommonController, Continuation<? super AsyncLokiCommonController$onBind$1> continuation) {
        super(continuation);
        this.this$0 = asyncLokiCommonController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
