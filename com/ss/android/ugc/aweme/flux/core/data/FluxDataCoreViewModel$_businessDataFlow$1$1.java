package com.ss.android.ugc.aweme.flux.core.data;

import X.C791740Uuv;
import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$_businessDataFlow$1$1", f = "FluxDataCoreViewModel.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {MotionEventCompat.AXIS_GENERIC_16, 60, 71, 77, 84}, m = "invokeSuspend", n = {"lastState", "currentState", "lastState", "currentState", "lastState", "currentState", "lastState", "currentState"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes13.dex */
public final class FluxDataCoreViewModel$_businessDataFlow$1$1 extends SuspendLambda implements Function3<C791740Uuv, C791740Uuv, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ FluxDataCoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxDataCoreViewModel$_businessDataFlow$1$1(FluxDataCoreViewModel fluxDataCoreViewModel, Continuation<? super FluxDataCoreViewModel$_businessDataFlow$1$1> continuation) {
        super(3, continuation);
        this.this$0 = fluxDataCoreViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(C791740Uuv c791740Uuv, C791740Uuv c791740Uuv2, Continuation<? super Unit> continuation) {
        FluxDataCoreViewModel$_businessDataFlow$1$1 fluxDataCoreViewModel$_businessDataFlow$1$1 = new FluxDataCoreViewModel$_businessDataFlow$1$1(this.this$0, continuation);
        fluxDataCoreViewModel$_businessDataFlow$1$1.L$0 = c791740Uuv;
        fluxDataCoreViewModel$_businessDataFlow$1$1.L$1 = c791740Uuv2;
        return fluxDataCoreViewModel$_businessDataFlow$1$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$_businessDataFlow$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
