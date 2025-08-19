package com.ss.android.ugc.aweme.back_ground_play.datasource;

import X.C094A;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$doRefresh$1", f = "BgPlayAwemeRecommendFlow.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class BgPlayAwemeRecommendFlow$doRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgPlayAwemeRecommendFlow$doRefresh$1(HashMap<String, Object> map, Continuation<? super BgPlayAwemeRecommendFlow$doRefresh$1> continuation) {
        super(2, continuation);
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BgPlayAwemeRecommendFlow$doRefresh$1(this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow = BgPlayAwemeRecommendFlow.i;
            bgPlayAwemeRecommendFlow.a = 0L;
            bgPlayAwemeRecommendFlow.b = 0L;
            HashMap<String, Object> map = this.$extras;
            this.label = 1;
            obj = bgPlayAwemeRecommendFlow.al1("refresh", map, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FeedItemList feedItemList = (FeedItemList) obj;
        if (feedItemList != null) {
            C094A.LIZ(feedItemList);
            BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow2 = BgPlayAwemeRecommendFlow.i;
            Job job = bgPlayAwemeRecommendFlow2.c;
            if (job != null && job.isActive()) {
                Job job2 = bgPlayAwemeRecommendFlow2.c;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                feedItemList.getHasMore();
                bgPlayAwemeRecommendFlow2.getClass();
            }
            List<Aweme> items = feedItemList.getItems();
            feedItemList.getHasMore();
            if (items != null) {
                ((ArrayList) bgPlayAwemeRecommendFlow2.d).addAll(items);
            }
            bgPlayAwemeRecommendFlow2.h = true;
        } else {
            BgPlayAwemeRecommendFlow.i.getClass();
        }
        return Unit.INSTANCE;
    }
}
