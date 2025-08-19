package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment", f = "EcomPreConnectExperiment.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "isEnable", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EcomPreConnectExperiment$isEnable$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public EcomPreConnectExperiment$isEnable$1(Continuation<? super EcomPreConnectExperiment$isEnable$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EcomPreConnectExperiment.LIZIZ(this);
    }
}
