package com.ss.android.ugc.flow.impl.auth;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthHelper", f = "FlowAwemeAuthHelper.kt", i = {0, 0, 1}, l = {130, 136}, m = "executeSilentAuth", n = {"this", "oldAuthData", "this"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes44.dex */
public final class FlowAwemeAuthHelper$executeSilentAuth$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FlowAwemeAuthHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowAwemeAuthHelper$executeSilentAuth$1(FlowAwemeAuthHelper flowAwemeAuthHelper, Continuation<? super FlowAwemeAuthHelper$executeSilentAuth$1> continuation) {
        super(continuation);
        this.this$0 = flowAwemeAuthHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
