package com.ss.android.ugc.aweme.memories.utils;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil", f = "AnnualMemoryDataUtil.kt", i = {}, l = {NitaOptAB.OPEN_ALL}, m = "queryAnnualData", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AnnualMemoryDataUtil$queryAnnualData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AnnualMemoryDataUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnualMemoryDataUtil$queryAnnualData$1(AnnualMemoryDataUtil annualMemoryDataUtil, Continuation<? super AnnualMemoryDataUtil$queryAnnualData$1> continuation) {
        super(continuation);
        this.this$0 = annualMemoryDataUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
