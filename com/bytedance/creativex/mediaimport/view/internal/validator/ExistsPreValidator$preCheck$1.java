package com.bytedance.creativex.mediaimport.view.internal.validator;

import X.C0LRL;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.validator.ExistsPreValidator", f = "PreValidators.kt", i = {0, 0}, l = {21}, m = "preCheck$suspendImpl", n = {"$this", "visible"}, s = {"L$0", "Z$0"})
/* loaded from: classes6.dex */
public final class ExistsPreValidator$preCheck$1<DATA> extends ContinuationImpl {
    public Object L$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0LRL<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExistsPreValidator$preCheck$1(C0LRL<DATA> c0lrl, Continuation<? super ExistsPreValidator$preCheck$1> continuation) {
        super(continuation);
        this.this$0 = c0lrl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C0LRL.LIZ(this.this$0, null, false, this);
    }
}
