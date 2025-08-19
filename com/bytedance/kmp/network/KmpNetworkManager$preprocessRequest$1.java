package com.bytedance.kmp.network;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.network.KmpNetworkManager", f = "KmpNetworkManager.kt", i = {0}, l = {168}, m = "preprocessRequest", n = {"processedRequestBuilder"}, s = {"L$0"})
/* loaded from: classes47.dex */
public final class KmpNetworkManager$preprocessRequest$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ KmpNetworkManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmpNetworkManager$preprocessRequest$1(KmpNetworkManager kmpNetworkManager, Continuation<? super KmpNetworkManager$preprocessRequest$1> continuation) {
        super(continuation);
        this.this$0 = kmpNetworkManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
