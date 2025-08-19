package com.bytedance.android.xr.fusion;

import X.C1824450xT6;
import X.InterfaceC1818890xK8;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.bytedance.android.xr.fusion.AvCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1", f = "AvCallPanelContainer.kt", i = {}, l = {2191}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class AvCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1 extends SuspendLambda implements Function2<ProducerScope<? super IXRLiveCore>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public AvCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1(Continuation<? super AvCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AvCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1 avCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1 = new AvCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1(continuation);
        avCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1.L$0 = obj;
        return avCallPanelContainer$updateOutputDeviceIcon$1$currentDevices$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super IXRLiveCore> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0xT6, java.lang.Object] */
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
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
            xRLiveCoreController.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null) {
                ChannelResult.m3524boximpl(producerScope.mo3514trySendJP2dKIU(iXRLiveCore));
            }
            ?? r2 = new InterfaceC1818890xK8() { // from class: X.0xT6
                @Override // X.InterfaceC1818890xK8
                public final void LIZ(IXRLiveCore liveCore) {
                    Intrinsics.checkNotNullParameter(liveCore, "liveCore");
                    producerScope.mo3514trySendJP2dKIU(liveCore);
                }
            };
            xRLiveCoreController.getClass();
            XRLiveCoreController.h.add(r2);
            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36((C1824450xT6) r2, 81);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS867S0100000_36, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
