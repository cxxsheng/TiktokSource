package com.bytedance.android.ug.expore.suggestion.oppo.card;

import X.C463730I0i;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ug.expore.suggestion.oppo.card.DailyRecommendStrategy", f = "DailyRecommendStrategy.kt", i = {0, 0, 0, 0}, l = {135}, m = "dispatchUpdateData", n = {"this", "card", "messageList", "currentMessage"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes3.dex */
public final class DailyRecommendStrategy$dispatchUpdateData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C463730I0i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyRecommendStrategy$dispatchUpdateData$1(C463730I0i c463730I0i, Continuation<? super DailyRecommendStrategy$dispatchUpdateData$1> continuation) {
        super(continuation);
        this.this$0 = c463730I0i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(null, this);
    }
}
