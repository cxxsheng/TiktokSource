package com.ss.android.ugc.aweme.localize.core.recovery;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.recovery.LocalizeRecovery", f = "LocalizeRecovery.kt", i = {1, 1, 1}, l = {30, MotionEventCompat.AXIS_GENERIC_13}, m = "tryReset", n = {"this", "resetTables", "table"}, s = {"L$0", "L$1", "L$3"})
/* loaded from: classes54.dex */
public final class LocalizeRecovery$tryReset$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LocalizeRecovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeRecovery$tryReset$1(LocalizeRecovery localizeRecovery, Continuation<? super LocalizeRecovery$tryReset$1> continuation) {
        super(continuation);
        this.this$0 = localizeRecovery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
