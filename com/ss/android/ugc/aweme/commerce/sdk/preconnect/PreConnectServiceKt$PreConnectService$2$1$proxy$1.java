package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt$PreConnectService$2$1", f = "PreConnectService.kt", i = {0}, l = {438}, m = "proxy", n = {"this"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PreConnectServiceKt$PreConnectService$2$1$proxy$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PreConnectServiceKt$PreConnectService$2.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectServiceKt$PreConnectService$2$1$proxy$1(PreConnectServiceKt$PreConnectService$2.AnonymousClass1 anonymousClass1, Continuation<? super PreConnectServiceKt$PreConnectService$2$1$proxy$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
