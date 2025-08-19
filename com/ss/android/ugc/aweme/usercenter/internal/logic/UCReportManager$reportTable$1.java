package com.ss.android.ugc.aweme.usercenter.internal.logic;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager", f = "UCReportManager.kt", i = {0}, l = {74}, m = "reportTable-0E7RQCE", n = {"table"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class UCReportManager$reportTable$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UCReportManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCReportManager$reportTable$1(UCReportManager uCReportManager, Continuation<? super UCReportManager$reportTable$1> continuation) {
        super(continuation);
        this.this$0 = uCReportManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJFF = this.this$0.LJFF(null, false, this);
        return objLJFF == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJFF : Result.m1865boximpl(objLJFF);
    }
}
