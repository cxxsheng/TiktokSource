package com.ss.android.ugc.aweme.mate.apply;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyEzPagingSource", f = "MateApplyEzPagingSource.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "requestApplyList", n = {"result", "isRefresh"}, s = {"L$0", "Z$0"})
/* loaded from: classes14.dex */
public final class MateApplyEzPagingSource$requestApplyList$1 extends ContinuationImpl {
    public Object L$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MateApplyEzPagingSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyEzPagingSource$requestApplyList$1(MateApplyEzPagingSource mateApplyEzPagingSource, Continuation<? super MateApplyEzPagingSource$requestApplyList$1> continuation) {
        super(continuation);
        this.this$0 = mateApplyEzPagingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
