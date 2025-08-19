package com.ss.android.ugc.aweme.live.feedpage;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.live.feedpage.LivePartialComponentV2$reportLog$1", f = "LivePartialCompenentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LivePartialComponentV2$reportLog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $refreshTimeGap;
    public final /* synthetic */ int $requestReason;
    public final /* synthetic */ long $stayTime;
    public int label;
    public final /* synthetic */ LivePartialComponentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePartialComponentV2$reportLog$1(int i, long j, long j2, LivePartialComponentV2 livePartialComponentV2, Continuation<? super LivePartialComponentV2$reportLog$1> continuation) {
        super(2, continuation);
        this.$requestReason = i;
        this.$stayTime = j;
        this.$refreshTimeGap = j2;
        this.this$0 = livePartialComponentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LivePartialComponentV2$reportLog$1(this.$requestReason, this.$stayTime, this.$refreshTimeGap, this.this$0, continuation);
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
            eventMapBuilderNewBuilder.appendParam("report_reason", this.$requestReason);
            long j = 1000;
            eventMapBuilderNewBuilder.appendParam("current_feed_stay_time", this.$stayTime / j);
            eventMapBuilderNewBuilder.appendParam("feed_refresh_time_gap", this.$refreshTimeGap / j);
            eventMapBuilderNewBuilder.appendParam("check_interval", this.this$0.r);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("live_refresh_strategy_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.feedpage.LivePartialComponentV2", "com.ss.android.ugc.aweme.live.feedpage.LivePartialComponentV2$reportLog$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
