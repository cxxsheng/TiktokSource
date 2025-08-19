package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask", f = "PreConnectInitTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10, MotionEventCompat.AXIS_GENERIC_13}, m = "runEcPreConnect", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectInitTask$runEcPreConnect$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PreConnectInitTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectInitTask$runEcPreConnect$1(PreConnectInitTask preConnectInitTask, Continuation<? super PreConnectInitTask$runEcPreConnect$1> continuation) {
        super(continuation);
        this.this$0 = preConnectInitTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
