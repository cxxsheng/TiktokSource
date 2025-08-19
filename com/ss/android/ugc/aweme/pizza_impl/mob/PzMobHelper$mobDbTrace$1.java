package com.ss.android.ugc.aweme.pizza_impl.mob;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper$mobDbTrace$1", f = "PzMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PzMobHelper$mobDbTrace$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $cache;
    public final /* synthetic */ long $cost;
    public final /* synthetic */ String $domain;
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ int $fail;
    public final /* synthetic */ boolean $isQuery;
    public final /* synthetic */ String $method;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzMobHelper$mobDbTrace$1(Map<String, String> map, String str, boolean z, int i, long j, int i2, String str2, Continuation<? super PzMobHelper$mobDbTrace$1> continuation) {
        super(2, continuation);
        this.$extra = map;
        this.$method = str;
        this.$isQuery = z;
        this.$fail = i;
        this.$cost = j;
        this.$cache = i2;
        this.$domain = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzMobHelper$mobDbTrace$1(this.$extra, this.$method, this.$isQuery, this.$fail, this.$cost, this.$cache, this.$domain, continuation);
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
            eventMapBuilderNewBuilder.appendParam(this.$extra);
            eventMapBuilderNewBuilder.appendParam("method", this.$method);
            eventMapBuilderNewBuilder.appendParam("is_query", this.$isQuery ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("fail", this.$fail);
            eventMapBuilderNewBuilder.appendParam("cost", this.$cost);
            eventMapBuilderNewBuilder.appendParam("cache", this.$cache);
            eventMapBuilderNewBuilder.appendParam("domain", this.$domain);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            PzMobHelper.LJI("pz_db_trace", mapBuilder);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
