package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import X.C1DGR;
import com.bytedance.retrofit2.Retrofit;
import com.ss.android.agilelogger.ALog;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureLiveInit$2$1", f = "ServerPaidDataMessageChannel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class ServerPaidDataMessageChannel$ensureLiveInit$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1DGR $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerPaidDataMessageChannel$ensureLiveInit$2$1(C1DGR c1dgr, Continuation<? super ServerPaidDataMessageChannel$ensureLiveInit$2$1> continuation) {
        super(2, continuation);
        this.$it = c1dgr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServerPaidDataMessageChannel$ensureLiveInit$2$1(this.$it, continuation);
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
            C1DGR messageDecoder = this.$it;
            Retrofit retrofit = MessagePlatform.LIZ;
            Intrinsics.checkNotNullParameter(messageDecoder, "messageDecoder");
            ((CopyOnWriteArrayList) MessagePlatform.LIZJ).add(messageDecoder);
            ALog.i("ServerPaidDataMessageChannel", "injectSupportMessageDecoder to MessagePlatform");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
