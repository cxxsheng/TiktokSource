package com.bytedance.kmp.network;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.network.KmpNetworkManager", f = "KmpNetworkManager.kt", i = {0}, l = {180}, m = "postProcessResponse", n = {"processedResponseBuilder"}, s = {"L$0"})
/* loaded from: classes47.dex */
public final class KmpNetworkManager$postProcessResponse$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ KmpNetworkManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmpNetworkManager$postProcessResponse$1(KmpNetworkManager kmpNetworkManager, Continuation<? super KmpNetworkManager$postProcessResponse$1> continuation) {
        super(continuation);
        this.this$0 = kmpNetworkManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
