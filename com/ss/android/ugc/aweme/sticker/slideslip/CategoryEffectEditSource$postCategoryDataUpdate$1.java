package com.ss.android.ugc.aweme.sticker.slideslip;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.slideslip.CategoryEffectEditSource", f = "CategoryEffectEditSource.kt", i = {0, 0, 0, 0, 0, 1}, l = {166, 143}, m = "postCategoryDataUpdate", n = {"this", "categoryEffectModel", "extraLiveDataKey", "$this$withLock_u24default$iv", "forceUpdate", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0"})
/* loaded from: classes2.dex */
public final class CategoryEffectEditSource$postCategoryDataUpdate$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CategoryEffectEditSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryEffectEditSource$postCategoryDataUpdate$1(CategoryEffectEditSource categoryEffectEditSource, Continuation<? super CategoryEffectEditSource$postCategoryDataUpdate$1> continuation) {
        super(continuation);
        this.this$0 = categoryEffectEditSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIJ(null, false, null, this);
    }
}
