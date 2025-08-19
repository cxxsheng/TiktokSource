package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.C0G27;
import X.C20193913t8;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.listen.v2.experiment.LACompilationExperimentKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeListFlow$doRefresh$1", f = "ListenAwemeListFlow.kt", i = {}, l = {NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ListenAwemeListFlow$doRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public int label;
    public final /* synthetic */ ListenAwemeListFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeListFlow$doRefresh$1(ListenAwemeListFlow listenAwemeListFlow, HashMap<String, Object> map, Continuation<? super ListenAwemeListFlow$doRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = listenAwemeListFlow;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenAwemeListFlow$doRefresh$1(this.this$0, this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z3 = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ListenAwemeListFlow listenAwemeListFlow = this.this$0;
            listenAwemeListFlow.z = 0;
            HashMap<String, Object> map = this.$extras;
            this.label = 1;
            obj = listenAwemeListFlow.Il1("refresh", map, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FeedItemList feedItemList = (FeedItemList) obj;
        if (feedItemList != null) {
            ListenAwemeListFlow listenAwemeListFlow2 = this.this$0;
            C0G27.LIZ(feedItemList);
            Job job = listenAwemeListFlow2.A;
            if (job != null && job.isActive()) {
                z = true;
            } else {
                z = false;
            }
            List listLIZIZ = null;
            if (z) {
                Job job2 = listenAwemeListFlow2.A;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                if (feedItemList.getHasMore() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                listenAwemeListFlow2.yl1(null, z2);
            }
            List<Aweme> items = feedItemList.getItems();
            if (items != null) {
                listLIZIZ = C20193913t8.LIZIZ(0, items, LACompilationExperimentKt.LIZ());
            }
            if (feedItemList.getHasMore() != 1) {
                z3 = false;
            }
            listenAwemeListFlow2.Dl1(listLIZIZ, z3, false);
        } else {
            this.this$0.bC0();
        }
        return Unit.INSTANCE;
    }
}
