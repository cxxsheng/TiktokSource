package com.ss.android.ugc.aweme.openplatform.webjsb.xbridge;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod", f = "JoinGroupMethod.kt", i = {0}, l = {60}, m = "checkAccountMatchCurUser", n = {"openId"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class JoinGroupMethod$checkAccountMatchCurUser$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ JoinGroupMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JoinGroupMethod$checkAccountMatchCurUser$1(JoinGroupMethod joinGroupMethod, Continuation<? super JoinGroupMethod$checkAccountMatchCurUser$1> continuation) {
        super(continuation);
        this.this$0 = joinGroupMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
