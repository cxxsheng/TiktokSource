package com.bytedance.android.livesdk.revenue.service.message;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl", f = "RevMessageManagerServiceImpl.kt", i = {0, 1, 1, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_4, MotionEventCompat.AXIS_GENERIC_5, MotionEventCompat.AXIS_GENERIC_6}, m = "onStartAsync", n = {"this", "this", "roomContext", "this", "original"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes27.dex */
public final class RevMessageManagerServiceImpl$onStartAsync$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RevMessageManagerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevMessageManagerServiceImpl$onStartAsync$1(RevMessageManagerServiceImpl revMessageManagerServiceImpl, Continuation<? super RevMessageManagerServiceImpl$onStartAsync$1> continuation) {
        super(continuation);
        this.this$0 = revMessageManagerServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
