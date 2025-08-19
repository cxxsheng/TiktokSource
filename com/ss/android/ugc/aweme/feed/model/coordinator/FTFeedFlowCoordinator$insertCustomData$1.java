package com.ss.android.ugc.aweme.feed.model.coordinator;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator", f = "FTFeedFlowCoordinator.kt", i = {0, 0, 0, 0, 0}, l = {153}, m = "insertCustomData$familiar_tab_release", n = {"this", "context", "insertDataList", "nonVideoBlocks", "processor"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5"})
/* loaded from: classes17.dex */
public final class FTFeedFlowCoordinator$insertCustomData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FTFeedFlowCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTFeedFlowCoordinator$insertCustomData$1(FTFeedFlowCoordinator fTFeedFlowCoordinator, Continuation<? super FTFeedFlowCoordinator$insertCustomData$1> continuation) {
        super(continuation);
        this.this$0 = fTFeedFlowCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, this);
    }
}
