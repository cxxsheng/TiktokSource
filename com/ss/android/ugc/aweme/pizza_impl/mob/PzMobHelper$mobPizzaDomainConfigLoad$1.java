package com.ss.android.ugc.aweme.pizza_impl.mob;

import X.C0UMM;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper$mobPizzaDomainConfigLoad$1", f = "PzMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PzMobHelper$mobPizzaDomainConfigLoad$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $costTime;
    public final /* synthetic */ int $dataSource;
    public final /* synthetic */ String $domain;
    public final /* synthetic */ C0UMM $from;
    public final /* synthetic */ long $fromColdBootTime;
    public final /* synthetic */ boolean $isMainThread;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzMobHelper$mobPizzaDomainConfigLoad$1(String str, long j, int i, C0UMM c0umm, boolean z, long j2, Continuation<? super PzMobHelper$mobPizzaDomainConfigLoad$1> continuation) {
        super(2, continuation);
        this.$domain = str;
        this.$costTime = j;
        this.$dataSource = i;
        this.$from = c0umm;
        this.$isMainThread = z;
        this.$fromColdBootTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzMobHelper$mobPizzaDomainConfigLoad$1(this.$domain, this.$costTime, this.$dataSource, this.$from, this.$isMainThread, this.$fromColdBootTime, continuation);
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
            String str = this.$domain;
            long j = this.$costTime;
            int i = this.$dataSource;
            C0UMM c0umm = this.$from;
            boolean z = this.$isMainThread;
            long j2 = this.$fromColdBootTime;
            eventMapBuilderNewBuilder.appendParam("domain", str);
            eventMapBuilderNewBuilder.appendParam("cost_time", j);
            eventMapBuilderNewBuilder.appendParam("config_from", i);
            eventMapBuilderNewBuilder.appendParam("call_from", c0umm.LIZ);
            eventMapBuilderNewBuilder.appendParam("is_main_thread", Boxing.boxBoolean(z));
            eventMapBuilderNewBuilder.appendParam("time_from_cold_boot", j2);
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("msg", c0umm.LIZIZ);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            PzMobHelper.LJI("pz_domain_config_load", mapBuilder);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
