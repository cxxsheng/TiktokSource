package com.bytedance.ies.ezresult;

import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ezresult.EzResultSupportFragment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezresult.EzResultSupportFragment$Companion", f = "EzResultSupportFragment.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "getOrInstall", n = {"fm", "f"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class EzResultSupportFragment$Companion$getOrInstall$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EzResultSupportFragment.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzResultSupportFragment$Companion$getOrInstall$1(EzResultSupportFragment.Companion companion, Continuation<? super EzResultSupportFragment$Companion$getOrInstall$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, false, this);
    }
}
