package com.bytedance.kmp.launcher;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.launcher.GatewayHttpImpl", f = "GateWayRpcInitTask.kt", i = {}, l = {100}, m = "executeRequest", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GatewayHttpImpl$executeRequest$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GatewayHttpImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GatewayHttpImpl$executeRequest$1(GatewayHttpImpl gatewayHttpImpl, Continuation<? super GatewayHttpImpl$executeRequest$1> continuation) {
        super(continuation);
        this.this$0 = gatewayHttpImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
