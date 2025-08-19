package com.ss.android.ugc.aweme.lvideo.theater;

import X.C2390009Hz;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.view.SkeletonShimmerView;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2$observePageState$1$2", f = "LVTheaterPageFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageFragmentV2$observePageState$1$2 extends SuspendLambda implements Function2<PageState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTheaterPageFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageFragmentV2$observePageState$1$2(LVTheaterPageFragmentV2 lVTheaterPageFragmentV2, Continuation<? super LVTheaterPageFragmentV2$observePageState$1$2> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageFragmentV2$observePageState$1$2 lVTheaterPageFragmentV2$observePageState$1$2 = new LVTheaterPageFragmentV2$observePageState$1$2(this.this$0, continuation);
        lVTheaterPageFragmentV2$observePageState$1$2.L$0 = obj;
        return lVTheaterPageFragmentV2$observePageState$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PageState pageState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(pageState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DmtStatusView dmtStatusView;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        DmtStatusView dmtStatusView2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PageState pageState = (PageState) this.L$0;
            int i = C2390009Hz.LIZ[pageState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        DmtStatusView dmtStatusView3 = this.this$0.l;
                        if (dmtStatusView3 != null) {
                            dmtStatusView3.reset(true);
                        }
                    } else {
                        DmtStatusView dmtStatusView4 = this.this$0.l;
                        if (dmtStatusView4 != null) {
                            dmtStatusView4.showError(false);
                        }
                    }
                } else {
                    DmtStatusView dmtStatusView5 = this.this$0.l;
                    if (dmtStatusView5 != null) {
                        dmtStatusView5.showEmpty(true);
                    }
                }
            } else {
                DmtStatusView dmtStatusView6 = this.this$0.l;
                if ((dmtStatusView6 == null || !dmtStatusView6.hasLoadSuccess()) && (dmtStatusView = this.this$0.l) != null) {
                    dmtStatusView.showLoading();
                }
            }
            if (pageState != PageState.Loading || ((dmtStatusView2 = this.this$0.l) != null && dmtStatusView2.hasLoadSuccess())) {
                SkeletonShimmerView skeletonShimmerView = this.this$0.d;
                if (skeletonShimmerView != null) {
                    skeletonShimmerView.LIZJ();
                }
            } else {
                SkeletonShimmerView skeletonShimmerView2 = this.this$0.d;
                if (skeletonShimmerView2 != null) {
                    skeletonShimmerView2.LIZIZ();
                }
            }
            if (pageState != PageState.Refresh && (doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) this.this$0._$_findCachedViewById(R.id.sy__res_0x7f0a7cee)) != null) {
                doubleBallSwipeRefreshLayout.setRefreshing(false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
