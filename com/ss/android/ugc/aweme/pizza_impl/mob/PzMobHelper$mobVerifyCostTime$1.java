package com.ss.android.ugc.aweme.pizza_impl.mob;

import X.C1790480waJ;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper$mobVerifyCostTime$1", f = "PzMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PzMobHelper$mobVerifyCostTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PzComponent $component;
    public final /* synthetic */ int $costTime;
    public final /* synthetic */ C1790480waJ $strategy;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzMobHelper$mobVerifyCostTime$1(PzComponent pzComponent, C1790480waJ c1790480waJ, int i, Continuation<? super PzMobHelper$mobVerifyCostTime$1> continuation) {
        super(2, continuation);
        this.$component = pzComponent;
        this.$strategy = c1790480waJ;
        this.$costTime = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzMobHelper$mobVerifyCostTime$1(this.$component, this.$strategy, this.$costTime, continuation);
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
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("component_id", this.$component.id());
            eventMapBuilderNewBuilder.appendParam("component_type", this.$component.type());
            eventMapBuilderNewBuilder.appendParam("domain", this.$component.domain());
            eventMapBuilderNewBuilder.appendParam("strategy_id", this.$strategy.LIZJ());
            eventMapBuilderNewBuilder.appendParam("strategy_type", this.$strategy.LJ());
            eventMapBuilderNewBuilder.appendParam("cost_time", this.$costTime);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            PzMobHelper.LJI("pz_strategy_verify_cost_time", mapBuilder);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
