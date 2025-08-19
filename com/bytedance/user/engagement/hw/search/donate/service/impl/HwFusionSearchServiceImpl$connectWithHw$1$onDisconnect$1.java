package com.bytedance.user.engagement.hw.search.donate.service.impl;

import X.C463080Hz5;
import X.C463420Hzd;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.bytedance.user.engagement.hw.search.donate.service.impl.HwFusionSearchServiceImpl$connectWithHw$1$onDisconnect$1", f = "HwFusionSearchServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class HwFusionSearchServiceImpl$connectWithHw$1$onDisconnect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function3<Integer, String, Long, Unit> $callback;
    public final /* synthetic */ AtomicBoolean $hasCallback;
    public final /* synthetic */ long $startTimeStamp;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HwFusionSearchServiceImpl$connectWithHw$1$onDisconnect$1(AtomicBoolean atomicBoolean, long j, Function3<? super Integer, ? super String, ? super Long, Unit> function3, Continuation<? super HwFusionSearchServiceImpl$connectWithHw$1$onDisconnect$1> continuation) {
        super(2, continuation);
        this.$hasCallback = atomicBoolean;
        this.$startTimeStamp = j;
        this.$callback = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HwFusionSearchServiceImpl$connectWithHw$1$onDisconnect$1(this.$hasCallback, this.$startTimeStamp, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$hasCallback.compareAndSet(false, true)) {
                C463080Hz5.LIZ("HwFusionSearchServiceImpl", "[onDisconnect]hasCallback is false");
                long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTimeStamp;
                C463420Hzd.a.LJJI(2, jCurrentTimeMillis, "hw_service_connect_failed");
                this.$callback.invoke(Boxing.boxInt(2), "hw_service_connect_failed", Boxing.boxLong(jCurrentTimeMillis));
            } else {
                C463080Hz5.LIZ("HwFusionSearchServiceImpl", "[onDisconnect]hasCallback is true");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
