package com.ss.android.ugc.aweme.openplatform.im.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler", f = "IMShareMicroAppHandler.kt", i = {}, l = {92}, m = "requestCardMsg", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IMShareMicroAppHandler$requestCardMsg$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMShareMicroAppHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareMicroAppHandler$requestCardMsg$1(IMShareMicroAppHandler iMShareMicroAppHandler, Continuation<? super IMShareMicroAppHandler$requestCardMsg$1> continuation) {
        super(continuation);
        this.this$0 = iMShareMicroAppHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILJJIL(null, this);
    }
}
