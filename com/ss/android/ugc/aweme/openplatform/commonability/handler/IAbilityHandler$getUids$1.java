package com.ss.android.ugc.aweme.openplatform.commonability.handler;

import X.C544540LHd;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.commonability.handler.IAbilityHandler$DefaultImpls", f = "IAbilityHandler.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "getUids", n = {"openIds", "callback"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class IAbilityHandler$getUids$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public IAbilityHandler$getUids$1(Continuation<? super IAbilityHandler$getUids$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C544540LHd.LIZ(null, null, null, this);
    }
}
