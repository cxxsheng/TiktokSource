package com.bytedance.android.window.shop.innerflow.repo;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo", f = "ECWindowInnerFlowRepo.kt", i = {0, 0}, l = {30, MotionEventCompat.AXIS_GENERIC_3}, m = "getInnerFlowDataSafely", n = {"this", "reqParam"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class ECWindowInnerFlowRepo$getInnerFlowDataSafely$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ECWindowInnerFlowRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowRepo$getInnerFlowDataSafely$1(ECWindowInnerFlowRepo eCWindowInnerFlowRepo, Continuation<? super ECWindowInnerFlowRepo$getInnerFlowDataSafely$1> continuation) {
        super(continuation);
        this.this$0 = eCWindowInnerFlowRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
