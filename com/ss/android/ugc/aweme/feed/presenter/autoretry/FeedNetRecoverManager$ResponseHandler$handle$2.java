package com.ss.android.ugc.aweme.feed.presenter.autoretry;

import X.C1020510cYQ;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$ResponseHandler$handle$2", f = "FeedNetRecoverManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FeedNetRecoverManager$ResponseHandler$handle$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedNetRecoverManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedNetRecoverManager$ResponseHandler$handle$2(FeedNetRecoverManager feedNetRecoverManager, Continuation<? super FeedNetRecoverManager$ResponseHandler$handle$2> continuation) {
        super(2, continuation);
        this.this$0 = feedNetRecoverManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedNetRecoverManager$ResponseHandler$handle$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (this.this$0.i instanceof C1020510cYQ) {
                str = "open";
            } else {
                str = "load_more";
            }
            eventMapBuilderNewBuilder.appendParam("type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("rec_feed_recover_hit_no_network", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager", "com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager$ResponseHandler$handle$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
