package com.bytedance.android.xr.business.newlivecore;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1", f = "XrOutputOperator.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class XrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super BluetoothProfile>, Boolean, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BluetoothAdapter $bluetoothAdapter$inlined;
    public final /* synthetic */ Context $context$inlined;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1(Continuation continuation, BluetoothAdapter bluetoothAdapter, Context context) {
        super(3, continuation);
        this.$bluetoothAdapter$inlined = bluetoothAdapter;
        this.$context$inlined = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super BluetoothProfile> flowCollector, Boolean bool, Continuation<? super Unit> continuation) {
        XrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1 xrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1 = new XrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1(continuation, this.$bluetoothAdapter$inlined, this.$context$inlined);
        xrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1.L$0 = flowCollector;
        xrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1.L$1 = bool;
        return xrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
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
            boolean zBooleanValue = ((Boolean) this.L$1).booleanValue();
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bluetooth permission change: ");
            sb.append(zBooleanValue);
            xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
            if (zBooleanValue) {
                flowFlowOf = FlowKt.onStart(FlowKt.callbackFlow(new XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1(this.$bluetoothAdapter$inlined, this.$context$inlined, null)), new XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$2(null));
            } else {
                flowFlowOf = FlowKt.flowOf((Object) null);
            }
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
