package com.ss.android.ugc.aweme.social.familiarrecommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel", f = "FamiliarRecommendTabViewModel.kt", i = {0, 1, 2}, l = {79, 82, 88}, m = "refreshToNotEmpty", n = {"this", "this", "listData"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes54.dex */
public final class FamiliarRecommendTabViewModel$refreshToNotEmpty$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FamiliarRecommendTabViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarRecommendTabViewModel$refreshToNotEmpty$1(FamiliarRecommendTabViewModel familiarRecommendTabViewModel, Continuation<? super FamiliarRecommendTabViewModel$refreshToNotEmpty$1> continuation) {
        super(continuation);
        this.this$0 = familiarRecommendTabViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.hl1(this);
    }
}
