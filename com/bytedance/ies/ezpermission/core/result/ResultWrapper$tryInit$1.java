package com.bytedance.ies.ezpermission.core.result;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezpermission.core.result.ResultWrapper", f = "ResultWrapper.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12, MotionEventCompat.AXIS_GENERIC_14, 48}, m = "tryInit", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ResultWrapper$tryInit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ResultWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultWrapper$tryInit$1(ResultWrapper resultWrapper, Continuation<? super ResultWrapper$tryInit$1> continuation) {
        super(continuation);
        this.this$0 = resultWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
