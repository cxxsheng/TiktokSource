package com.ss.android.ugc.aweme.im.picker.business.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.ThirdRecommendDataSource", f = "ThirdRecommendDataSource.kt", i = {0, 0}, l = {24}, m = "getData", n = {"this", "count"}, s = {"L$0", "I$0"})
/* loaded from: classes31.dex */
public final class ThirdRecommendDataSource$getData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ThirdRecommendDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdRecommendDataSource$getData$1(ThirdRecommendDataSource thirdRecommendDataSource, Continuation<? super ThirdRecommendDataSource$getData$1> continuation) {
        super(continuation);
        this.this$0 = thirdRecommendDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, this);
    }
}
