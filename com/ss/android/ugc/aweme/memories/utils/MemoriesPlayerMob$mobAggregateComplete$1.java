package com.ss.android.ugc.aweme.memories.utils;

import X.C676990QaE;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobAggregateComplete$1", f = "MemoriesPlayerMob.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MemoriesPlayerMob$mobAggregateComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $count;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ C676990QaE $info;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesPlayerMob$mobAggregateComplete$1(C676990QaE c676990QaE, long j, long j2, Continuation<? super MemoriesPlayerMob$mobAggregateComplete$1> continuation) {
        super(2, continuation);
        this.$info = c676990QaE;
        this.$duration = j;
        this.$count = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesPlayerMob$mobAggregateComplete$1(this.$info, this.$duration, this.$count, continuation);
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
            final C676990QaE c676990QaE = this.$info;
            final long j = this.$duration;
            final long j2 = this.$count;
            CreativeMonitorExperiment.LJII("aggregate_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobAggregateComplete$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("album", c676990QaE.LJI);
                    creativeMobEvent.appendParam("type", c676990QaE.LJFF.name());
                    creativeMobEvent.appendParam("duration", j);
                    creativeMobEvent.appendParam("count", j2);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
