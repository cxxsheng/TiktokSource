package com.ss.android.ugc.aweme.localize.core.datacheck.report;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager", f = "LocalizeDataReportManager.kt", i = {0}, l = {77}, m = "reportTable-0E7RQCE", n = {"table"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LocalizeDataReportManager$reportTable$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LocalizeDataReportManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeDataReportManager$reportTable$1(LocalizeDataReportManager localizeDataReportManager, Continuation<? super LocalizeDataReportManager$reportTable$1> continuation) {
        super(continuation);
        this.this$0 = localizeDataReportManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJ = this.this$0.LJ(null, false, this);
        return objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJ : Result.m1865boximpl(objLJ);
    }
}
