package com.ss.android.ugc.aweme.material.service;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.material.service.GeneralVegaServiceImpl", f = "GeneralVegaServiceImpl.kt", i = {0}, l = {103}, m = "getComplianceInfo", n = {"vegaType"}, s = {"L$0"})
/* loaded from: classes22.dex */
public final class GeneralVegaServiceImpl$getComplianceInfo$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GeneralVegaServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralVegaServiceImpl$getComplianceInfo$1(GeneralVegaServiceImpl generalVegaServiceImpl, Continuation<? super GeneralVegaServiceImpl$getComplianceInfo$1> continuation) {
        super(continuation);
        this.this$0 = generalVegaServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, null, this);
    }
}
