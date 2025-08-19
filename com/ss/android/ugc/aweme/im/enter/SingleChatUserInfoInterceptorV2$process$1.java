package com.ss.android.ugc.aweme.im.enter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.enter.SingleChatUserInfoInterceptorV2", f = "EnterChatInterceptors.kt", i = {0, 0, 1, 1, 2, 2}, l = {622, 631, 646}, m = "process", n = {"this", "engine", "this", "engine", "this", "engine"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes29.dex */
public final class SingleChatUserInfoInterceptorV2$process$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SingleChatUserInfoInterceptorV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatUserInfoInterceptorV2$process$1(SingleChatUserInfoInterceptorV2 singleChatUserInfoInterceptorV2, Continuation<? super SingleChatUserInfoInterceptorV2$process$1> continuation) {
        super(continuation);
        this.this$0 = singleChatUserInfoInterceptorV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
