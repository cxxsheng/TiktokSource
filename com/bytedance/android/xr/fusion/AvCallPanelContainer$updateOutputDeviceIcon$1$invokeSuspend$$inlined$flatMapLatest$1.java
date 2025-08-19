package com.bytedance.android.xr.fusion;

import X.AbstractC1814050xCK;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.bytedance.android.xr.fusion.AvCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1", f = "AvCallPanelContainer.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AvCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super AbstractC1814050xCK>, IXRLiveCore, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public AvCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super AbstractC1814050xCK> flowCollector, IXRLiveCore iXRLiveCore, Continuation<? super Unit> continuation) {
        AvCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1 avCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1 = new AvCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1(continuation);
        avCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1.L$0 = flowCollector;
        avCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1.L$1 = iXRLiveCore;
        return avCallPanelContainer$updateOutputDeviceIcon$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            StateFlow<AbstractC1814050xCK> currentDevice = ((IXRLiveCore) this.L$1).getCurrentDevice();
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, currentDevice, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
