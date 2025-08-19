package com.bytedance.android.shopping.abscontainer.commonbiz.data.remote;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.data.remote.CheckOrderRepository", f = "CheckOrderRepository.kt", i = {}, l = {16}, m = "checkPayStatus", n = {}, s = {})
/* loaded from: classes53.dex */
public final class CheckOrderRepository$checkPayStatus$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CheckOrderRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckOrderRepository$checkPayStatus$1(CheckOrderRepository checkOrderRepository, Continuation<? super CheckOrderRepository$checkPayStatus$1> continuation) {
        super(continuation);
        this.this$0 = checkOrderRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
