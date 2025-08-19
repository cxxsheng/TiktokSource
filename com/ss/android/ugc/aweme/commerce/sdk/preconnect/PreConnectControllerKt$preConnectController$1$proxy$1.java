package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1", f = "PreConnectController.kt", i = {0}, l = {91}, m = "proxy", n = {"this"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PreConnectControllerKt$preConnectController$1$proxy$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PreConnectControllerKt$preConnectController$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectControllerKt$preConnectController$1$proxy$1(PreConnectControllerKt$preConnectController$1 preConnectControllerKt$preConnectController$1, Continuation<? super PreConnectControllerKt$preConnectController$1$proxy$1> continuation) {
        super(continuation);
        this.this$0 = preConnectControllerKt$preConnectController$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
