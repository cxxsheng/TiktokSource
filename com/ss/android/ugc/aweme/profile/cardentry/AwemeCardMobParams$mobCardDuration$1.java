package com.ss.android.ugc.aweme.profile.cardentry;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.cardentry.AwemeCardMobParams$mobCardDuration$1", f = "AwemeCardMobParams.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AwemeCardMobParams$mobCardDuration$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $initOrUpdate;
    public final /* synthetic */ long $start;
    public final /* synthetic */ int $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCardMobParams$mobCardDuration$1(boolean z, long j, int i, Continuation<? super AwemeCardMobParams$mobCardDuration$1> continuation) {
        super(2, continuation);
        this.$initOrUpdate = z;
        this.$start = j;
        this.$type = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeCardMobParams$mobCardDuration$1(this.$initOrUpdate, this.$start, this.$type, continuation);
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
            eventMapBuilderNewBuilder.appendParam("is_init", this.$initOrUpdate ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("duration", (System.nanoTime() - this.$start) / 1000000);
            eventMapBuilderNewBuilder.appendParam("type", this.$type);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("card_entry_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.AwemeCardMobParams", "com.ss.android.ugc.aweme.profile.cardentry.AwemeCardMobParams$mobCardDuration$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
