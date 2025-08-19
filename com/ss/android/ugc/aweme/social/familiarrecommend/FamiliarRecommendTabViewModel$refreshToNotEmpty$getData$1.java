package com.ss.android.ugc.aweme.social.familiarrecommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel", f = "FamiliarRecommendTabViewModel.kt", i = {0}, l = {73}, m = "refreshToNotEmpty$getData", n = {"this$0"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class FamiliarRecommendTabViewModel$refreshToNotEmpty$getData$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public FamiliarRecommendTabViewModel$refreshToNotEmpty$getData$1(Continuation<? super FamiliarRecommendTabViewModel$refreshToNotEmpty$getData$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FamiliarRecommendTabViewModel.il1(null, this);
    }
}
