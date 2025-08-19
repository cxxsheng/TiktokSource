package com.bytedance.android.xr.business.newlivecore;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator", f = "XrOutputOperator.kt", i = {0, 1}, l = {339, 341}, m = "checkAudioRoute", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes45.dex */
public final class XrOutputOperator$checkAudioRoute$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ XrOutputOperator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$checkAudioRoute$1(XrOutputOperator xrOutputOperator, Continuation<? super XrOutputOperator$checkAudioRoute$1> continuation) {
        super(continuation);
        this.this$0 = xrOutputOperator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
