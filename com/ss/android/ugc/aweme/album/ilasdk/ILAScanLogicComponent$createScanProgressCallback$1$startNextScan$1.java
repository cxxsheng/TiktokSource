package com.ss.android.ugc.aweme.album.ilasdk;

import androidx.lifecycle.Lifecycle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$createScanProgressCallback$1$startNextScan$1", f = "ILAScanLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAScanLogicComponent$createScanProgressCallback$1$startNextScan$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ILAScanLogicComponent $component;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAScanLogicComponent$createScanProgressCallback$1$startNextScan$1(ILAScanLogicComponent iLAScanLogicComponent, Continuation<? super ILAScanLogicComponent$createScanProgressCallback$1$startNextScan$1> continuation) {
        super(2, continuation);
        this.$component = iLAScanLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAScanLogicComponent$createScanProgressCallback$1$startNextScan$1(this.$component, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$component.getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) > 0) {
                this.$component.h = null;
                this.$component.Az0();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
