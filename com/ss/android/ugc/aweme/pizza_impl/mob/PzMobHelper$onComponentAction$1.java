package com.ss.android.ugc.aweme.pizza_impl.mob;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper$onComponentAction$1", f = "PzMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PzMobHelper$onComponentAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $actionType;
    public final /* synthetic */ String $domain;
    public final /* synthetic */ String $fromState;
    public final /* synthetic */ String $id;
    public final /* synthetic */ boolean $recordDb;
    public final /* synthetic */ int $result;
    public final /* synthetic */ long $stayTime;
    public final /* synthetic */ String $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzMobHelper$onComponentAction$1(int i, String str, String str2, String str3, String str4, String str5, long j, boolean z, Continuation<? super PzMobHelper$onComponentAction$1> continuation) {
        super(2, continuation);
        this.$result = i;
        this.$actionType = str;
        this.$id = str2;
        this.$type = str3;
        this.$domain = str4;
        this.$fromState = str5;
        this.$stayTime = j;
        this.$recordDb = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzMobHelper$onComponentAction$1(this.$result, this.$actionType, this.$id, this.$type, this.$domain, this.$fromState, this.$stayTime, this.$recordDb, continuation);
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
            eventMapBuilderNewBuilder.appendParam("result", this.$result);
            eventMapBuilderNewBuilder.appendParam("action", this.$actionType);
            eventMapBuilderNewBuilder.appendParam("component_id", this.$id);
            eventMapBuilderNewBuilder.appendParam("component_type", this.$type);
            eventMapBuilderNewBuilder.appendParam("domain", this.$domain);
            eventMapBuilderNewBuilder.appendParam("from_state", this.$fromState);
            eventMapBuilderNewBuilder.appendParam("stay_time", this.$stayTime);
            eventMapBuilderNewBuilder.appendParam("record_db", Boxing.boxBoolean(this.$recordDb));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            PzMobHelper.LJI("pz_component_action", mapBuilder);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
