package com.ss.android.ugc.aweme.aigc.net.server;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.server.AigcProcessServerImpl", f = "AigcProcessServerImpl.kt", i = {}, l = {30, MotionEventCompat.AXIS_GENERIC_2, MotionEventCompat.AXIS_GENERIC_4}, m = "aiProcess", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcProcessServerImpl$aiProcess$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AigcProcessServerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcProcessServerImpl$aiProcess$1(AigcProcessServerImpl aigcProcessServerImpl, Continuation<? super AigcProcessServerImpl$aiProcess$1> continuation) {
        super(continuation);
        this.this$0 = aigcProcessServerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
