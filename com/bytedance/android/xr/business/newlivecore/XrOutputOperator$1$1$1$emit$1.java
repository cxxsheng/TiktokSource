package com.bytedance.android.xr.business.newlivecore;

import com.bytedance.android.xr.business.newlivecore.XrOutputOperator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1$1", f = "XrOutputOperator.kt", i = {0}, l = {715}, m = "emit", n = {"it"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class XrOutputOperator$1$1$1$emit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ XrOutputOperator.AnonymousClass1.C00771.C00781<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XrOutputOperator$1$1$1$emit$1(XrOutputOperator.AnonymousClass1.C00771.C00781<? super T> c00781, Continuation<? super XrOutputOperator$1$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c00781;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
