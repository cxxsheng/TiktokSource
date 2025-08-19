package com.ss.android.ugc.aweme.localize.core.sync.single;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode", f = "SingleSyncNode.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "startSync", n = {"successTables", "netCount", "successSyncNodeResp"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class SingleSyncNode$startSync$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SingleSyncNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSyncNode$startSync$1(SingleSyncNode singleSyncNode, Continuation<? super SingleSyncNode$startSync$1> continuation) {
        super(continuation);
        this.this$0 = singleSyncNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
