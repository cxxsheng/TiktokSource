package com.ixigua.create.publish.video.coverpick.cut;

import X.C1777370wFA;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.cut.CompleteEdit", f = "CompleteEdit.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "execute", n = {"this", "project", "code"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes30.dex */
public final class CompleteEdit$execute$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1777370wFA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompleteEdit$execute$1(C1777370wFA c1777370wFA, Continuation<? super CompleteEdit$execute$1> continuation) {
        super(continuation);
        this.this$0 = c1777370wFA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
