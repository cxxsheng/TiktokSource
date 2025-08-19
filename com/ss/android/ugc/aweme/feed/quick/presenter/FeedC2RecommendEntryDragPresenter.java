package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C514200JzL;
import Y.AObserverS273S0100000_46;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.FeedRightScaleView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedC2RecommendEntryDragPresenter extends FeedKtAsyncPresenter {
    public FeedRightScaleView q;
    public FrameLayout r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public C2LongClickFrameLayout f10032t;
    public FeedItemFragmentVM u;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 452));
    public AnimatorSet w;
    public AnimatorSet x;
    public float[] y;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        MutableLiveData<Pair<String, LeftSlideStatus>> mutableLiveData;
        QLiveData<Boolean> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.u = feedItemFragmentVM2;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.o4) != null) {
            qLiveData2.observe(fragment, new AObserverS273S0100000_46(this, 17));
        }
        C2AcViewModel c2AcViewModel = (C2AcViewModel) this.v.getValue();
        if (c2AcViewModel != null && (mutableLiveData = c2AcViewModel.r) != null) {
            mutableLiveData.observe(fragment, new C514200JzL(new ALambdaS930S0100000_46(this, 421)));
        }
        if (C2RecommendNewEntryLongPressDragExp.LIZ() && (feedItemFragmentVM = this.u) != null && (qLiveData = feedItemFragmentVM.r4) != null) {
            qLiveData.observe(fragment, new AObserverS273S0100000_46(this, 18));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS877S0100000_46(this, 453));
    }
}
