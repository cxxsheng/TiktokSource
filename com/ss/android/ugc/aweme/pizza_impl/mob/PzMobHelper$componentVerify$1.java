package com.ss.android.ugc.aweme.pizza_impl.mob;

import X.AbstractC1790870waw;
import X.C1790680wad;
import X.C1790720wah;
import X.C968690bCq;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaAddStrategyOptimizeMobAB;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper$componentVerify$1", f = "PzMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PzMobHelper$componentVerify$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $apiState;
    public final /* synthetic */ PzComponent $component;
    public final /* synthetic */ String $dataHash;
    public final /* synthetic */ int $dataSource;
    public final /* synthetic */ String $domainName;
    public final /* synthetic */ String $id;
    public final /* synthetic */ boolean $isMainThread;
    public final /* synthetic */ int $isPreCheck;
    public final /* synthetic */ C968690bCq $registryVerifyMobParams;
    public final /* synthetic */ C1790720wah $strategyVerifyMobParams;
    public final /* synthetic */ String $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzMobHelper$componentVerify$1(String str, int i, int i2, String str2, String str3, String str4, C968690bCq c968690bCq, int i3, boolean z, PzComponent pzComponent, C1790720wah c1790720wah, Continuation<? super PzMobHelper$componentVerify$1> continuation) {
        super(2, continuation);
        this.$domainName = str;
        this.$dataSource = i;
        this.$apiState = i2;
        this.$dataHash = str2;
        this.$id = str3;
        this.$type = str4;
        this.$registryVerifyMobParams = c968690bCq;
        this.$isPreCheck = i3;
        this.$isMainThread = z;
        this.$component = pzComponent;
        this.$strategyVerifyMobParams = c1790720wah;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzMobHelper$componentVerify$1(this.$domainName, this.$dataSource, this.$apiState, this.$dataHash, this.$id, this.$type, this.$registryVerifyMobParams, this.$isPreCheck, this.$isMainThread, this.$component, this.$strategyVerifyMobParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        AbstractC1790870waw abstractC1790870waw;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("domain", this.$domainName);
            eventMapBuilderNewBuilder.appendParam("config_from", this.$dataSource);
            eventMapBuilderNewBuilder.appendParam("api_state", this.$apiState);
            eventMapBuilderNewBuilder.appendParam("hash", this.$dataHash);
            eventMapBuilderNewBuilder.appendParam("component_id", this.$id);
            eventMapBuilderNewBuilder.appendParam("component_type", this.$type);
            eventMapBuilderNewBuilder.appendParam("register_verify_result", this.$registryVerifyMobParams.LIZ);
            eventMapBuilderNewBuilder.appendParam("only_verify_register", this.$registryVerifyMobParams.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("register_cost_time", this.$registryVerifyMobParams.LIZJ);
            eventMapBuilderNewBuilder.appendParam("cause", this.$registryVerifyMobParams.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("is_pre_check", this.$isPreCheck);
            eventMapBuilderNewBuilder.appendParam("is_main_thread", Boxing.boxBoolean(this.$isMainThread));
            C1790680wad c1790680wad = this.$component.LIZIZ;
            if (c1790680wad != null && (abstractC1790870waw = c1790680wad.LJIIIIZZ) != null) {
                str = abstractC1790870waw.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("call_from", str);
            C1790720wah c1790720wah = this.$strategyVerifyMobParams;
            if (c1790720wah != null) {
                eventMapBuilderNewBuilder.appendParam("strategy_verify_result", c1790720wah.LIZ);
                eventMapBuilderNewBuilder.appendParam("strategy_id", c1790720wah.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("in_white_list", c1790720wah.LIZJ);
                eventMapBuilderNewBuilder.appendParam("strategy_cost_time", c1790720wah.LIZLLL);
                if (((Boolean) PizzaAddStrategyOptimizeMobAB.LIZ.getValue()).booleanValue()) {
                    eventMapBuilderNewBuilder.appendParam("strategy_id_list", c1790720wah.LJ);
                }
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            PzMobHelper.LJI("pz_component_verify", mapBuilder);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
