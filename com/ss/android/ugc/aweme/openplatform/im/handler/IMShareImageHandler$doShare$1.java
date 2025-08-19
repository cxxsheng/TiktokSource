package com.ss.android.ugc.aweme.openplatform.im.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareImageHandler", f = "IMShareImageHandler.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {81, 90, 100}, m = "doShare", n = {"this", "activity", "response", "this", "activity", "response", "mediaUri", "this", "activity", "response"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class IMShareImageHandler$doShare$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMShareImageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareImageHandler$doShare$1(IMShareImageHandler iMShareImageHandler, Continuation<? super IMShareImageHandler$doShare$1> continuation) {
        super(continuation);
        this.this$0 = iMShareImageHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
