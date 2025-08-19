package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment", f = "EcomPreConnectExperiment.kt", i = {}, l = {48}, m = "needMatchPortrait", n = {}, s = {})
/* loaded from: classes54.dex */
public final class EcomPreConnectExperiment$needMatchPortrait$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public EcomPreConnectExperiment$needMatchPortrait$1(Continuation<? super EcomPreConnectExperiment$needMatchPortrait$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EcomPreConnectExperiment.LIZJ(this);
    }
}
