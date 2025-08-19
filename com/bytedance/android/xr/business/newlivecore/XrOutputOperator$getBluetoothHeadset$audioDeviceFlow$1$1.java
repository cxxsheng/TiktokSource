package com.bytedance.android.xr.business.newlivecore;

import X.C1824430xT4;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1", f = "XrOutputOperator.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends AudioDeviceInfo>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AudioManager $audioManager;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1(AudioManager audioManager, Continuation<? super XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1> continuation) {
        super(2, continuation);
        this.$audioManager = audioManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1 xrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1 = new XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1(this.$audioManager, continuation);
        xrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1.L$0 = obj;
        return xrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends AudioDeviceInfo>> producerScope, Continuation<? super Unit> continuation) {
        return invoke2((ProducerScope<? super List<AudioDeviceInfo>>) producerScope, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProducerScope<? super List<AudioDeviceInfo>> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0xT4, android.media.AudioDeviceCallback] */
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
            invokeSuspend$sendDevice(producerScope, this.$audioManager);
            final AudioManager audioManager = this.$audioManager;
            ?? r3 = new AudioDeviceCallback() { // from class: X.0xT4
                @Override // android.media.AudioDeviceCallback
                public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                    super.onAudioDevicesAdded(audioDeviceInfoArr);
                    XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1.invokeSuspend$sendDevice(producerScope, audioManager);
                }

                @Override // android.media.AudioDeviceCallback
                public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                    super.onAudioDevicesRemoved(audioDeviceInfoArr);
                    XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1.invokeSuspend$sendDevice(producerScope, audioManager);
                }
            };
            this.$audioManager.registerAudioDeviceCallback(r3, null);
            ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(this.$audioManager, (C1824430xT4) r3, 27);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS561S0200000_36, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public static final void invokeSuspend$sendDevice(ProducerScope<? super List<AudioDeviceInfo>> producerScope, AudioManager audioManager) {
        AudioDeviceInfo[] devices = audioManager.getDevices(2);
        if (devices == null) {
            devices = new AudioDeviceInfo[0];
        }
        producerScope.mo3514trySendJP2dKIU(ArraysKt___ArraysKt.toList(devices));
    }
}
