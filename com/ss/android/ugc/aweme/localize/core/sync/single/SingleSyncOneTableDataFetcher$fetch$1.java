package com.ss.android.ugc.aweme.localize.core.sync.single;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncOneTableDataFetcher", f = "SingleSyncOneTableDataFetcher.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "fetch", n = {"this", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes54.dex */
public final class SingleSyncOneTableDataFetcher$fetch$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SingleSyncOneTableDataFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSyncOneTableDataFetcher$fetch$1(SingleSyncOneTableDataFetcher singleSyncOneTableDataFetcher, Continuation<? super SingleSyncOneTableDataFetcher$fetch$1> continuation) {
        super(continuation);
        this.this$0 = singleSyncOneTableDataFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
