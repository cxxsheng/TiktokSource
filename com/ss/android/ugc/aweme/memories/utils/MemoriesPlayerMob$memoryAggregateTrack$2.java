package com.ss.android.ugc.aweme.memories.utils;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$memoryAggregateTrack$2", f = "MemoriesPlayerMob.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MemoriesPlayerMob$memoryAggregateTrack$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $albumKey;
    public final /* synthetic */ Function1<EventMapBuilder, Unit> $appendParams;
    public final /* synthetic */ long $count;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ String $stage;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MemoriesPlayerMob$memoryAggregateTrack$2(String str, long j, long j2, String str2, Function1<? super EventMapBuilder, Unit> function1, Continuation<? super MemoriesPlayerMob$memoryAggregateTrack$2> continuation) {
        super(2, continuation);
        this.$stage = str;
        this.$duration = j;
        this.$count = j2;
        this.$albumKey = str2;
        this.$appendParams = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesPlayerMob$memoryAggregateTrack$2(this.$stage, this.$duration, this.$count, this.$albumKey, this.$appendParams, continuation);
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
            final String str = this.$stage;
            final long j = this.$duration;
            final long j2 = this.$count;
            final String str2 = this.$albumKey;
            final Function1<EventMapBuilder, Unit> function1 = this.$appendParams;
            CreativeMonitorExperiment.LJII("memory_aggregate_track", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$memoryAggregateTrack$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("period", str);
                    creativeMobEvent.appendParam("duration", j);
                    creativeMobEvent.appendParam("count", j2);
                    creativeMobEvent.appendParam("album", str2);
                    function1.invoke(creativeMobEvent);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
