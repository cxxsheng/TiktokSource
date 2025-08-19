package com.ss.android.ugc.aweme.openplatform.im.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler", f = "IMShareHandler.kt", i = {}, l = {138}, m = "requestScopeRight", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IMShareHandler$requestScopeRight$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMShareHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareHandler$requestScopeRight$1(IMShareHandler iMShareHandler, Continuation<? super IMShareHandler$requestScopeRight$1> continuation) {
        super(continuation);
        this.this$0 = iMShareHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(this);
    }
}
