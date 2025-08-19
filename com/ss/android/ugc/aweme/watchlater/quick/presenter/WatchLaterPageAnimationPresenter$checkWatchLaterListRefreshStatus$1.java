package com.ss.android.ugc.aweme.watchlater.quick.presenter;

import X.C1499105n8;
import X.RunnableC565100LzF;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1", f = "WatchLaterPageAnimationPresenter.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $totalNum;
    public int label;
    public final /* synthetic */ WatchLaterPageAnimationPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1(WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter, int i, Continuation<? super WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = watchLaterPageAnimationPresenter;
        this.$totalNum = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1(this.this$0, this.$totalNum, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Integer> nextLiveData3;
        NextLiveData<Integer> nextLiveData4;
        C2Feed c2FeedV;
        MutableLiveData<List<Aweme>> mutableLiveData;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        C2FeedState c2FeedState = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1 watchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1 = new WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, watchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<Aweme> list = (List) obj;
        WatchLaterRecommendVM watchLaterRecommendVMX = this.this$0.X();
        if (watchLaterRecommendVMX != null) {
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            watchLaterRecommendVMX.a = !z;
        }
        WatchLaterRecommendVM watchLaterRecommendVMX2 = this.this$0.X();
        if (watchLaterRecommendVMX2 != null && (mutableLiveData = watchLaterRecommendVMX2.d) != null) {
            mutableLiveData.setValue(list);
        }
        WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter = this.this$0;
        C2Feed c2FeedV2 = watchLaterPageAnimationPresenter.V();
        if (c2FeedV2 != null) {
            c2FeedState = c2FeedV2.p;
        }
        if (c2FeedState == C2FeedState.EMPTY && (c2FeedV = watchLaterPageAnimationPresenter.V()) != null) {
            c2FeedV.LJJIII(C2FeedState.INITIAL);
        }
        if (this.$totalNum == 0 && (list == null || list.isEmpty())) {
            WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter2 = this.this$0;
            RunnableC565100LzF runnableC565100LzF = new RunnableC565100LzF(watchLaterPageAnimationPresenter2);
            watchLaterPageAnimationPresenter2.l = runnableC565100LzF;
            if (watchLaterPageAnimationPresenter2.n) {
                runnableC565100LzF.run();
            }
        } else if (this.$totalNum == 0 && list != null && !list.isEmpty()) {
            C1499105n8 c1499105n8U = this.this$0.U();
            if (c1499105n8U != null && (nextLiveData4 = c1499105n8U.h) != null) {
                nextLiveData4.setValue(Boxing.boxInt(4));
            }
        } else if (this.$totalNum != 0 && (list == null || list.isEmpty())) {
            C1499105n8 c1499105n8U2 = this.this$0.U();
            if (c1499105n8U2 != null && (nextLiveData3 = c1499105n8U2.h) != null) {
                nextLiveData3.setValue(Boxing.boxInt(6));
            }
            WatchLaterRecommendVM.f.storeLong("watch_later_rec_timestamp", System.currentTimeMillis());
        } else {
            C1499105n8 c1499105n8U3 = this.this$0.U();
            if (c1499105n8U3 != null && (nextLiveData2 = c1499105n8U3.c) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boxing.boxBoolean(true))) {
                return Unit.INSTANCE;
            }
            C1499105n8 c1499105n8U4 = this.this$0.U();
            if (c1499105n8U4 != null && (nextLiveData = c1499105n8U4.h) != null) {
                nextLiveData.setValue(Boxing.boxInt(5));
            }
        }
        return Unit.INSTANCE;
    }
}
