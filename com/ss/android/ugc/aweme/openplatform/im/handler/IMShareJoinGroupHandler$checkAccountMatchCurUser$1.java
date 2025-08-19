package com.ss.android.ugc.aweme.openplatform.im.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler", f = "IMShareJoinGroupHandler.kt", i = {0}, l = {145}, m = "checkAccountMatchCurUser", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class IMShareJoinGroupHandler$checkAccountMatchCurUser$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMShareJoinGroupHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareJoinGroupHandler$checkAccountMatchCurUser$1(IMShareJoinGroupHandler iMShareJoinGroupHandler, Continuation<? super IMShareJoinGroupHandler$checkAccountMatchCurUser$1> continuation) {
        super(continuation);
        this.this$0 = iMShareJoinGroupHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILIIL(this);
    }
}
