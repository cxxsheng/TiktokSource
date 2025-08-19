package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1833660xhx;
import X.C1833690xi0;
import android.net.ConnectivityManager;
import android.net.Network;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1", f = "UploadAuthKeyPreloadServiceLogical.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ConnectivityManager $connectivityManager;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ UploadAuthKeyPreloadServiceLogical this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1(UploadAuthKeyPreloadServiceLogical uploadAuthKeyPreloadServiceLogical, ConnectivityManager connectivityManager, Continuation<? super UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = uploadAuthKeyPreloadServiceLogical;
        this.$connectivityManager = connectivityManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1 uploadAuthKeyPreloadServiceLogical$getNetworkFlow$1 = new UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1(this.this$0, this.$connectivityManager, continuation);
        uploadAuthKeyPreloadServiceLogical$getNetworkFlow$1.L$0 = obj;
        return uploadAuthKeyPreloadServiceLogical$getNetworkFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0xi0, android.net.ConnectivityManager$NetworkCallback] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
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
            ?? r5 = new ConnectivityManager.NetworkCallback() { // from class: X.0xi0
                public AsyncContext _async_context;

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onUnavailable() {
                    super.onUnavailable();
                    C1833660xhx.LIZ(producerScope, Boolean.FALSE);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(Network network) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        Intrinsics.checkNotNullParameter(network, "network");
                        super.onAvailable(network);
                        C1833660xhx.LIZ(producerScope, Boolean.TRUE);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            ConnectivityManager connectivityManager = this.$connectivityManager;
            if (connectivityManager == 0) {
                unit = null;
            } else {
                try {
                    connectivityManager.registerDefaultNetworkCallback(r5);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.UploadAuthKeyPreloadServiceLogical$getNetworkFlow$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
            ALambdaS310S0300000_36 aLambdaS310S0300000_36 = new ALambdaS310S0300000_36(producerScope, (ProducerScope<? super Boolean>) this.$connectivityManager, (ConnectivityManager) r5, (C1833690xi0) 21);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS310S0300000_36, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
