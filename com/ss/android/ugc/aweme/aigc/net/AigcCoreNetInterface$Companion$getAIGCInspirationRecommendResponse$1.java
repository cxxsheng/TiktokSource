package com.ss.android.ugc.aweme.aigc.net;

import com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface$Companion", f = "AigcCoreNet.kt", i = {}, l = {52}, m = "getAIGCInspirationRecommendResponse", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcCoreNetInterface$Companion$getAIGCInspirationRecommendResponse$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AigcCoreNetInterface.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcCoreNetInterface$Companion$getAIGCInspirationRecommendResponse$1(AigcCoreNetInterface.Companion companion, Continuation<? super AigcCoreNetInterface$Companion$getAIGCInspirationRecommendResponse$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, 0, 0, null, this);
    }
}
