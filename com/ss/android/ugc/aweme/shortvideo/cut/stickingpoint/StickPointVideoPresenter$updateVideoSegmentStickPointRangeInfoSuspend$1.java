package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter", f = "StickPointVideoPresenter.kt", i = {0, 0, 0}, l = {546}, m = "updateVideoSegmentStickPointRangeInfoSuspend", n = {"this", "it", "seekIndex"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes6.dex */
public final class StickPointVideoPresenter$updateVideoSegmentStickPointRangeInfoSuspend$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ StickPointVideoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickPointVideoPresenter$updateVideoSegmentStickPointRangeInfoSuspend$1(StickPointVideoPresenter stickPointVideoPresenter, Continuation<? super StickPointVideoPresenter$updateVideoSegmentStickPointRangeInfoSuspend$1> continuation) {
        super(continuation);
        this.this$0 = stickPointVideoPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILIIL(0, 0, this);
    }
}
