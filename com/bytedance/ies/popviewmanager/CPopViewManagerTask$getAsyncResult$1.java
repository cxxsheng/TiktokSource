package com.bytedance.ies.popviewmanager;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.CPopViewManagerTask", f = "CPopViewManagerTask.kt", i = {0, 0, 0, 0}, l = {390}, m = "getAsyncResult", n = {"this", "$this$getAsyncResult", "context", "asyncTask"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes35.dex */
public final class CPopViewManagerTask$getAsyncResult$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CPopViewManagerTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CPopViewManagerTask$getAsyncResult$1(CPopViewManagerTask cPopViewManagerTask, Continuation<? super CPopViewManagerTask$getAsyncResult$1> continuation) {
        super(continuation);
        this.this$0 = cPopViewManagerTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, null, this);
    }
}
