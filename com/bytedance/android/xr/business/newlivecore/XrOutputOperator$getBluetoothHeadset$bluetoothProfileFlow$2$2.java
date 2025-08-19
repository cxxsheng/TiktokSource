package com.bytedance.android.xr.business.newlivecore;

import android.bluetooth.BluetoothProfile;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2", f = "XrOutputOperator.kt", i = {}, l = {505}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2 extends SuspendLambda implements Function2<FlowCollector<? super BluetoothProfile>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2(Continuation<? super XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2 xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2 = new XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2(continuation);
        xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2.L$0 = obj;
        return xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super BluetoothProfile> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.label = 1;
            if (flowCollector.emit(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
