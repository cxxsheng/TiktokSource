package com.ss.android.ugc.aweme.flux.core.data;

import X.C791740Uuv;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$processIntentInner$6", f = "FluxDataCoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FluxDataCoreViewModel$processIntentInner$6 extends SuspendLambda implements Function2<C791740Uuv, Continuation<? super C791740Uuv>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public FluxDataCoreViewModel$processIntentInner$6(Continuation<? super FluxDataCoreViewModel$processIntentInner$6> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FluxDataCoreViewModel$processIntentInner$6 fluxDataCoreViewModel$processIntentInner$6 = new FluxDataCoreViewModel$processIntentInner$6(continuation);
        fluxDataCoreViewModel$processIntentInner$6.L$0 = obj;
        return fluxDataCoreViewModel$processIntentInner$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C791740Uuv c791740Uuv, Continuation<? super C791740Uuv> continuation) {
        return ((BaseContinuationImpl) create(c791740Uuv, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return C791740Uuv.LIZ((C791740Uuv) this.L$0, null, null, false, 13);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
