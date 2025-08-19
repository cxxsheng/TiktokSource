package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.C0G27;
import X.C20193913t8;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.listen.v2.experiment.LACompilationExperimentKt;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$doLoadMoreDownwards$1", f = "ListenAwemeRecommendFlow.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ListenAwemeRecommendFlow$doLoadMoreDownwards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public int label;
    public final /* synthetic */ ListenAwemeRecommendFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeRecommendFlow$doLoadMoreDownwards$1(ListenAwemeRecommendFlow listenAwemeRecommendFlow, HashMap<String, Object> map, Continuation<? super ListenAwemeRecommendFlow$doLoadMoreDownwards$1> continuation) {
        super(2, continuation);
        this.this$0 = listenAwemeRecommendFlow;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenAwemeRecommendFlow$doLoadMoreDownwards$1(this.this$0, this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ListenAwemeRecommendFlow listenAwemeRecommendFlow = this.this$0;
            HashMap<String, Object> map = this.$extras;
            this.label = 1;
            obj = listenAwemeRecommendFlow.Jl1("load_more", map, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FeedItemList feedItemList = (FeedItemList) obj;
        if (feedItemList != null) {
            ListenAwemeRecommendFlow listenAwemeRecommendFlow2 = this.this$0;
            C0G27.LIZ(feedItemList);
            List<Aweme> items = feedItemList.getItems();
            if (items != null) {
                listLIZIZ = C20193913t8.LIZIZ(1, items, LACompilationExperimentKt.LIZ());
            } else {
                listLIZIZ = null;
            }
            if (feedItemList.getHasMore() != 1) {
                z = false;
            }
            listenAwemeRecommendFlow2.yl1(listLIZIZ, z);
        } else {
            this.this$0.xl1();
        }
        this.this$0.E = null;
        return Unit.INSTANCE;
    }
}
