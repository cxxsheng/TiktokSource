package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility", f = "PreConnectAbility.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "toHosts", n = {"$this$toHosts", "hosts"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class PreConnectAbility$toHosts$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PreConnectAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectAbility$toHosts$1(PreConnectAbility preConnectAbility, Continuation<? super PreConnectAbility$toHosts$1> continuation) {
        super(continuation);
        this.this$0 = preConnectAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
