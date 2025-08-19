package com.bytedance.android.xr.business.newlivecore;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1", f = "XrOutputOperator.kt", i = {}, l = {499}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1 extends SuspendLambda implements Function2<ProducerScope<? super BluetoothProfile>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BluetoothAdapter $bluetoothAdapter;
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1(BluetoothAdapter bluetoothAdapter, Context context, Continuation<? super XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1> continuation) {
        super(2, continuation);
        this.$bluetoothAdapter = bluetoothAdapter;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1 xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1 = new XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1(this.$bluetoothAdapter, this.$context, continuation);
        xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1.L$0 = obj;
        return xrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super BluetoothProfile> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            this.$bluetoothAdapter.getProfileProxy(this.$context, new BluetoothProfile.ServiceListener() { // from class: X.0953
                @Override // android.bluetooth.BluetoothProfile.ServiceListener
                public final void onServiceDisconnected(int i2) {
                    if (i2 == 1) {
                        producerScope.mo3514trySendJP2dKIU(null);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.bluetooth.BluetoothProfile.ServiceListener
                public final void onServiceConnected(int i2, BluetoothProfile bluetoothProfile) {
                    if (i2 == 1) {
                        objectRef.element = bluetoothProfile;
                        producerScope.mo3514trySendJP2dKIU(bluetoothProfile);
                    }
                }
            }, 1);
            ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(objectRef, (Ref.ObjectRef<BluetoothProfile>) this.$bluetoothAdapter, (BluetoothAdapter) 11);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS529S0200000_4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
