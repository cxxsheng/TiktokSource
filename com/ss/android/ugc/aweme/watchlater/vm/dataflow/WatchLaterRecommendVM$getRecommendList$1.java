package com.ss.android.ugc.aweme.watchlater.vm.dataflow;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM", f = "WatchLaterRecommendVM.kt", i = {0, 1}, l = {MotionEventCompat.AXIS_GENERIC_8, MotionEventCompat.AXIS_GENERIC_10}, m = "getRecommendList", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class WatchLaterRecommendVM$getRecommendList$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ WatchLaterRecommendVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterRecommendVM$getRecommendList$1(WatchLaterRecommendVM watchLaterRecommendVM, Continuation<? super WatchLaterRecommendVM$getRecommendList$1> continuation) {
        super(continuation);
        this.this$0 = watchLaterRecommendVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.al1(this);
    }
}
