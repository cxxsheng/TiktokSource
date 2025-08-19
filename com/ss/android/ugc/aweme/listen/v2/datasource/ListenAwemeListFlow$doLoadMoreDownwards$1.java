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

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeListFlow$doLoadMoreDownwards$1", f = "ListenAwemeListFlow.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ListenAwemeListFlow$doLoadMoreDownwards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public int label;
    public final /* synthetic */ ListenAwemeListFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeListFlow$doLoadMoreDownwards$1(ListenAwemeListFlow listenAwemeListFlow, HashMap<String, Object> map, Continuation<? super ListenAwemeListFlow$doLoadMoreDownwards$1> continuation) {
        super(2, continuation);
        this.this$0 = listenAwemeListFlow;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenAwemeListFlow$doLoadMoreDownwards$1(this.this$0, this.$extras, continuation);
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
            ListenAwemeListFlow listenAwemeListFlow = this.this$0;
            HashMap<String, Object> map = this.$extras;
            this.label = 1;
            obj = listenAwemeListFlow.Il1("load_more", map, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FeedItemList feedItemList = (FeedItemList) obj;
        if (feedItemList != null) {
            ListenAwemeListFlow listenAwemeListFlow2 = this.this$0;
            C0G27.LIZ(feedItemList);
            List<Aweme> items = feedItemList.getItems();
            if (items != null) {
                listLIZIZ = C20193913t8.LIZIZ(0, items, LACompilationExperimentKt.LIZ());
            } else {
                listLIZIZ = null;
            }
            if (feedItemList.getHasMore() != 1) {
                z = false;
            }
            listenAwemeListFlow2.yl1(listLIZIZ, z);
        } else {
            this.this$0.xl1();
        }
        this.this$0.A = null;
        return Unit.INSTANCE;
    }
}
