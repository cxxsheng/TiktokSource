package com.ss.android.ugc.aweme.usercenter.internal.logic;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportRowManager", f = "UCReportRowManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {92, 95, 101}, m = "request", n = {"table", "list", "cursor", "count", "table", "list", "cursor", "count"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes54.dex */
public final class UCReportRowManager$request$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UCReportRowManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCReportRowManager$request$1(UCReportRowManager uCReportRowManager, Continuation<? super UCReportRowManager$request$1> continuation) {
        super(continuation);
        this.this$0 = uCReportRowManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, 0, null, null, this);
    }
}
