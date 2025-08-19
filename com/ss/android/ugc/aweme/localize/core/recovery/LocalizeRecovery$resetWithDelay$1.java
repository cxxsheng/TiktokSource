package com.ss.android.ugc.aweme.localize.core.recovery;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery", f = "LocalizeRecovery.kt", i = {0}, l = {78, 79, 80}, m = "resetWithDelay", n = {"block"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LocalizeRecovery$resetWithDelay$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LocalizeRecovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeRecovery$resetWithDelay$1(LocalizeRecovery localizeRecovery, Continuation<? super LocalizeRecovery$resetWithDelay$1> continuation) {
        super(continuation);
        this.this$0 = localizeRecovery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this, null);
    }
}
