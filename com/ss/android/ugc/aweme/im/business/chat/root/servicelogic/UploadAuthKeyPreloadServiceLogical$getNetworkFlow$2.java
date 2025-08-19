package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1833650xhw;
import X.C1833660xhx;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$getNetworkFlow$2", f = "UploadAuthKeyPreloadServiceLogical.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class UploadAuthKeyPreloadServiceLogical$getNetworkFlow$2 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ UploadAuthKeyPreloadServiceLogical this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadAuthKeyPreloadServiceLogical$getNetworkFlow$2(UploadAuthKeyPreloadServiceLogical uploadAuthKeyPreloadServiceLogical, Continuation<? super UploadAuthKeyPreloadServiceLogical$getNetworkFlow$2> continuation) {
        super(2, continuation);
        this.this$0 = uploadAuthKeyPreloadServiceLogical;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UploadAuthKeyPreloadServiceLogical$getNetworkFlow$2 uploadAuthKeyPreloadServiceLogical$getNetworkFlow$2 = new UploadAuthKeyPreloadServiceLogical$getNetworkFlow$2(this.this$0, continuation);
        uploadAuthKeyPreloadServiceLogical$getNetworkFlow$2.L$0 = obj;
        return uploadAuthKeyPreloadServiceLogical$getNetworkFlow$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0xhw, android.content.BroadcastReceiver] */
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
            C1833660xhx.LIZ(producerScope, Boxing.boxBoolean(this.this$0.LJIIZILJ()));
            final UploadAuthKeyPreloadServiceLogical uploadAuthKeyPreloadServiceLogical = this.this$0;
            ?? r3 = new BroadcastReceiver() { // from class: X.0xhw
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(Intent intent) {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    C1833660xhx.LIZ(producerScope, Boolean.valueOf(uploadAuthKeyPreloadServiceLogical.LJIIZILJ()));
                }
            };
            Context context = (Context) this.this$0.getInjectionAware().LIZ(Context.class, null);
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, r3, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
            ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(this.this$0, (C1833650xhw) r3, 85);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS561S0200000_36, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
