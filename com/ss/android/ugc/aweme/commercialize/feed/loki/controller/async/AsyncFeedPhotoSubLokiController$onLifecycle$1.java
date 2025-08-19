package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController", f = "AsyncFeedPhotoSubLokiController.kt", i = {0, 0}, l = {69}, m = "onLifecycle", n = {"this", "lifecycle"}, s = {"L$0", "L$1"})
/* loaded from: classes28.dex */
public final class AsyncFeedPhotoSubLokiController$onLifecycle$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AsyncFeedPhotoSubLokiController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncFeedPhotoSubLokiController$onLifecycle$1(AsyncFeedPhotoSubLokiController asyncFeedPhotoSubLokiController, Continuation<? super AsyncFeedPhotoSubLokiController$onLifecycle$1> continuation) {
        super(continuation);
        this.this$0 = asyncFeedPhotoSubLokiController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
