package com.ss.android.ugc.aweme.openplatform.im.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHtmlHandler", f = "IMShareHtmlHandler.kt", i = {0, 0, 0}, l = {58}, m = "doShare", n = {"this", "activity", "response"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class IMShareHtmlHandler$doShare$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMShareHtmlHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareHtmlHandler$doShare$1(IMShareHtmlHandler iMShareHtmlHandler, Continuation<? super IMShareHtmlHandler$doShare$1> continuation) {
        super(continuation);
        this.this$0 = iMShareHtmlHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
