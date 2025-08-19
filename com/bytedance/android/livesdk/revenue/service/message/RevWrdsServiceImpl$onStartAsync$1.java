package com.bytedance.android.livesdk.revenue.service.message;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl", f = "RevWrdsServiceImpl.kt", i = {}, l = {30}, m = "onStartAsync", n = {}, s = {})
/* loaded from: classes27.dex */
public final class RevWrdsServiceImpl$onStartAsync$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RevWrdsServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevWrdsServiceImpl$onStartAsync$1(RevWrdsServiceImpl revWrdsServiceImpl, Continuation<? super RevWrdsServiceImpl$onStartAsync$1> continuation) {
        super(continuation);
        this.this$0 = revWrdsServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
