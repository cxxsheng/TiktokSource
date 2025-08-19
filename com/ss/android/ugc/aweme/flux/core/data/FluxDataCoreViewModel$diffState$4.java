package com.ss.android.ugc.aweme.flux.core.data;

import com.ss.android.ugc.aweme.flux.core.data.FluxComponentDataAction;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$diffState$4", f = "FluxDataCoreViewModel.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FluxDataCoreViewModel$diffState$4 extends SuspendLambda implements Function2<Set<? extends String>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FluxDataCoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxDataCoreViewModel$diffState$4(FluxDataCoreViewModel fluxDataCoreViewModel, Continuation<? super FluxDataCoreViewModel$diffState$4> continuation) {
        super(2, continuation);
        this.this$0 = fluxDataCoreViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FluxDataCoreViewModel$diffState$4 fluxDataCoreViewModel$diffState$4 = new FluxDataCoreViewModel$diffState$4(this.this$0, continuation);
        fluxDataCoreViewModel$diffState$4.L$0 = obj;
        return fluxDataCoreViewModel$diffState$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Set<? extends String> set, Continuation<? super Unit> continuation) {
        return invoke2((Set<String>) set, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Set<String> set, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Set set = (Set) this.L$0;
            FluxDataCoreViewModel fluxDataCoreViewModel = this.this$0;
            FluxComponentDataAction.DestroyComponentsData destroyComponentsData = new FluxComponentDataAction.DestroyComponentsData(set);
            this.label = 1;
            if (fluxDataCoreViewModel.cl1(destroyComponentsData, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
