package com.ss.android.ugc.aweme.back_ground_play.datasource;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow", f = "BgPlayAwemeRecommendFlow.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "request", n = {"this"}, s = {"L$0"})
/* loaded from: classes20.dex */
public final class BgPlayAwemeRecommendFlow$request$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BgPlayAwemeRecommendFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgPlayAwemeRecommendFlow$request$1(BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow, Continuation<? super BgPlayAwemeRecommendFlow$request$1> continuation) {
        super(continuation);
        this.this$0 = bgPlayAwemeRecommendFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.al1(null, null, this);
    }
}
