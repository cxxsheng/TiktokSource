package com.ss.android.ugc.aweme.groot.legacy;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.groot.legacy.GrootFeedService", f = "GrootFeedService.kt", i = {}, l = {136}, m = "executeApiCall-0E7RQCE", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GrootFeedService$executeApiCall$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GrootFeedService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrootFeedService$executeApiCall$1(GrootFeedService grootFeedService, Continuation<? super GrootFeedService$executeApiCall$1> continuation) {
        super(continuation);
        this.this$0 = grootFeedService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJIIIIZZ = this.this$0.LJIIIIZZ(0, null, this);
        return objLJIIIIZZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJIIIIZZ : Result.m1865boximpl(objLJIIIIZZ);
    }
}
