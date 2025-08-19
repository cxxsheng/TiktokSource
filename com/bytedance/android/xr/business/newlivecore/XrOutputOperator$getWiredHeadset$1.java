package com.bytedance.android.xr.business.newlivecore;

import X.C1814080xCN;
import X.C1824440xT5;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getWiredHeadset$1;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getWiredHeadset$1", f = "XrOutputOperator.kt", i = {}, l = {432}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$getWiredHeadset$1 extends SuspendLambda implements Function2<ProducerScope<? super C1814080xCN>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AudioManager $audioManager;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ XrOutputOperator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrOutputOperator$getWiredHeadset$1(AudioManager audioManager, XrOutputOperator xrOutputOperator, Continuation<? super XrOutputOperator$getWiredHeadset$1> continuation) {
        super(2, continuation);
        this.$audioManager = audioManager;
        this.this$0 = xrOutputOperator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XrOutputOperator$getWiredHeadset$1 xrOutputOperator$getWiredHeadset$1 = new XrOutputOperator$getWiredHeadset$1(this.$audioManager, this.this$0, continuation);
        xrOutputOperator$getWiredHeadset$1.L$0 = obj;
        return xrOutputOperator$getWiredHeadset$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super C1814080xCN> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0xT5, android.media.AudioDeviceCallback] */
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
            ?? r9 = new AudioDeviceCallback() { // from class: X.0xT5
                @Override // android.media.AudioDeviceCallback
                public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                    super.onAudioDevicesAdded(audioDeviceInfoArr);
                    XrOutputOperator$getWiredHeadset$1.invokeSuspend$sendDevice(producerScope, audioManager);
                }

                @Override // android.media.AudioDeviceCallback
                public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                    super.onAudioDevicesRemoved(audioDeviceInfoArr);
                    XrOutputOperator$getWiredHeadset$1.invokeSuspend$sendDevice(producerScope, audioManager);
                }
            };
            this.$audioManager.registerAudioDeviceCallback(r9, null);
            XrOutputOperator xrOutputOperator = this.this$0;
            ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(producerScope, (ProducerScope<? super C1814080xCN>) this.$audioManager, (AudioManager) 29);
            xrOutputOperator.getClass();
            ALambdaS155S0400000_36 aLambdaS155S0400000_36 = new ALambdaS155S0400000_36(this.$audioManager, (C1824440xT5) r9, this.this$0, XrOutputOperator.LIZJ(aLambdaS561S0200000_36), 2);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS155S0400000_36, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public static final void invokeSuspend$sendDevice(ProducerScope<? super C1814080xCN> producerScope, AudioManager audioManager) {
        AudioDeviceInfo[] devices = audioManager.getDevices(2);
        C1814080xCN c1814080xCN = null;
        if (devices != null) {
            boolean z = false;
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                int type = audioDeviceInfo.getType();
                if (type == 3 || type == 4 || type == 11 || type == 22 || type == 26) {
                    if (Build.VERSION.SDK_INT >= 26 && (audioDeviceInfo.getType() == 22 || audioDeviceInfo.getType() == 11)) {
                        z = true;
                    }
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getWiredHeadset: ");
                    sb.append(audioDeviceInfo);
                    xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
                    c1814080xCN = new C1814080xCN(z);
                }
            }
        }
        producerScope.mo3514trySendJP2dKIU(c1814080xCN);
    }
}
