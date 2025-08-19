package com.ss.android.ugc.aweme.watchlater.quick.presenter;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1", f = "WatchLaterPageAnimationPresenter.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Aweme>>, Object> {
    public int label;
    public final /* synthetic */ WatchLaterPageAnimationPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1(WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter, Continuation<? super WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1> continuation) {
        super(2, continuation);
        this.this$0 = watchLaterPageAnimationPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1$list$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Aweme>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Aweme> listBl1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ArrayList arrayList = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            WatchLaterRecommendVM watchLaterRecommendVMX = this.this$0.X();
            if (watchLaterRecommendVMX != null) {
                this.label = 1;
                obj = watchLaterRecommendVMX.al1(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return arrayList;
        }
        List list = (List) obj;
        if (list != null) {
            WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter = this.this$0;
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                Aweme aweme = (Aweme) obj2;
                WatchLaterDataFlow watchLaterDataFlowW = watchLaterPageAnimationPresenter.W();
                if (watchLaterDataFlowW != null && (listBl1 = watchLaterDataFlowW.bl1()) != null) {
                    Iterator<T> it = listBl1.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(aweme.getAid(), ((Aweme) next).getAid())) {
                            if (next == null) {
                            }
                        }
                    }
                }
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
