package com.ss.android.ugc.aweme.localize.core.sync.single;

import androidx.core.view.MotionEventCompat;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.single.DynamicSingleSyncPlanNode", f = "SingleSyncPlanNode.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "getSyncTables-gIAlu-s", n = {"this", "syncContext", "mobBuilder"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class DynamicSingleSyncPlanNode$getSyncTables$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DynamicSingleSyncPlanNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicSingleSyncPlanNode$getSyncTables$1(DynamicSingleSyncPlanNode dynamicSingleSyncPlanNode, Continuation<? super DynamicSingleSyncPlanNode$getSyncTables$1> continuation) {
        super(continuation);
        this.this$0 = dynamicSingleSyncPlanNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZ = this.this$0.LIZ(null, this);
        return objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZ : Result.m1865boximpl(objLIZ);
    }
}
