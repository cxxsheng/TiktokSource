package com.bytedance.ies.ugc.aweme.evil.pipeline;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync", f = "CoroutineSync.kt", i = {0, 0, 0, 1}, l = {81, 85}, m = "withKey", n = {"key", "block", "$this$withLock$iv", "key"}, s = {"L$0", "L$1", "L$2", "L$0"})
/* loaded from: classes45.dex */
public final class CoroutineSync$withKey$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CoroutineSync this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineSync$withKey$1(CoroutineSync coroutineSync, Continuation continuation) {
        super(continuation);
        this.this$0 = coroutineSync;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
