package com.bytedance.kmp.performance;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.kmp.performance.KPerfPageLoadCollectorKt$KPerfPageLoadCollector$1$1", f = "KPerfPageLoadCollector.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class KPerfPageLoadCollectorKt$KPerfPageLoadCollector$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AutoCloseable $firstFrameTraceSubscription;
    public final /* synthetic */ AutoCloseable $fpsTraceSubscription;
    public final /* synthetic */ AutoCloseable $secondFrameTraceSubscription;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KPerfPageLoadCollectorKt$KPerfPageLoadCollector$1$1(AutoCloseable autoCloseable, AutoCloseable autoCloseable2, AutoCloseable autoCloseable3, Continuation<? super KPerfPageLoadCollectorKt$KPerfPageLoadCollector$1$1> continuation) {
        super(2, continuation);
        this.$firstFrameTraceSubscription = autoCloseable;
        this.$secondFrameTraceSubscription = autoCloseable2;
        this.$fpsTraceSubscription = autoCloseable3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KPerfPageLoadCollectorKt$KPerfPageLoadCollector$1$1(this.$firstFrameTraceSubscription, this.$secondFrameTraceSubscription, this.$fpsTraceSubscription, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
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
            this.label = 1;
            if (DelayKt.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$firstFrameTraceSubscription.close();
        this.$secondFrameTraceSubscription.close();
        this.$fpsTraceSubscription.close();
        return Unit.INSTANCE;
    }
}
