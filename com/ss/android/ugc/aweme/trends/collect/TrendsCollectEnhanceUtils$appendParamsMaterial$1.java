package com.ss.android.ugc.aweme.trends.collect;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.trends.collect.TrendsCollectEnhanceUtils", f = "TrendsCollectEnhanceUtils.kt", i = {0, 0, 0}, l = {74}, m = "appendParamsMaterial", n = {"this", "$this$appendParamsMaterial", "paramsMaterial"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes22.dex */
public final class TrendsCollectEnhanceUtils$appendParamsMaterial$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TrendsCollectEnhanceUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsCollectEnhanceUtils$appendParamsMaterial$1(TrendsCollectEnhanceUtils trendsCollectEnhanceUtils, Continuation<? super TrendsCollectEnhanceUtils$appendParamsMaterial$1> continuation) {
        super(continuation);
        this.this$0 = trendsCollectEnhanceUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
