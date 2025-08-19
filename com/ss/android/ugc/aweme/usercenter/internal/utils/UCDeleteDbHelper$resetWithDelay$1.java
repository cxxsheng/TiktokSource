package com.ss.android.ugc.aweme.usercenter.internal.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.utils.UCDeleteDbHelper", f = "UCDeleteDbHelper.kt", i = {0}, l = {55, 57}, m = "resetWithDelay", n = {"block"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class UCDeleteDbHelper$resetWithDelay$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UCDeleteDbHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCDeleteDbHelper$resetWithDelay$1(UCDeleteDbHelper uCDeleteDbHelper, Continuation<? super UCDeleteDbHelper$resetWithDelay$1> continuation) {
        super(continuation);
        this.this$0 = uCDeleteDbHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
