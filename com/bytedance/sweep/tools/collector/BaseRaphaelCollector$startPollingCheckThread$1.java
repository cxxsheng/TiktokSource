package com.bytedance.sweep.tools.collector;

import X.C1261800ipb;
import X.C1262850irI;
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
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.sweep.tools.collector.BaseRaphaelCollector$startPollingCheckThread$1", f = "BaseRaphaelCollector.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes21.dex */
public final class BaseRaphaelCollector$startPollingCheckThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $dumpInterval;
    public int label;
    public final /* synthetic */ BaseRaphaelCollector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRaphaelCollector$startPollingCheckThread$1(BaseRaphaelCollector baseRaphaelCollector, int i, Continuation<? super BaseRaphaelCollector$startPollingCheckThread$1> continuation) {
        super(2, continuation);
        this.this$0 = baseRaphaelCollector;
        this.$dumpInterval = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseRaphaelCollector$startPollingCheckThread$1(this.this$0, this.$dumpInterval, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            BaseRaphaelCollector baseRaphaelCollector = this.this$0;
            if (!baseRaphaelCollector.LJIIIIZZ) {
                baseRaphaelCollector.LJIIIIZZ = baseRaphaelCollector.LJI();
                BaseRaphaelCollector baseRaphaelCollector2 = this.this$0;
                if (baseRaphaelCollector2.LJIIIIZZ) {
                    baseRaphaelCollector2.stop(null);
                }
                BaseRaphaelCollector baseRaphaelCollector3 = this.this$0;
                C1261800ipb c1261800ipb = baseRaphaelCollector3.LIZIZ;
                Intrinsics.checkNotNull(c1261800ipb);
                baseRaphaelCollector3.LIZJ(c1261800ipb.LIZ, C1262850irI.LIZIZ("high_mem"), false);
                j = this.$dumpInterval;
                this.label = 1;
            } else {
                return Unit.INSTANCE;
            }
        } while (DelayKt.delay(j, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
