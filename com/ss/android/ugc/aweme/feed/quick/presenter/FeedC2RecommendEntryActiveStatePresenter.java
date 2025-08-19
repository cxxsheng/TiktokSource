package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C514190JzK;
import Y.AObserverS273S0100000_46;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.FeedC2EntryLongPressPopupWindow;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedC2RecommendEntryActiveStatePresenter extends FeedKtAsyncPresenter {
    public C2LongClickFrameLayout q;
    public FrameLayout r;
    public FeedItemFragmentVM s;
    public FeedC2EntryLongPressPopupWindow u;
    public float[] v;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10031t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 447));
    public final Function1<Float, Unit> w = new ALambdaS930S0100000_46(this, 419);
    public final Function0<Unit> x = new ALambdaS877S0100000_46(this, 451);
    public final Function0<Unit> y = new ALambdaS877S0100000_46(this, 450);
    public final Function0<Unit> z = new ALambdaS877S0100000_46(this, 449);

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS877S0100000_46(this, 446));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        MutableLiveData<String> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.s = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.u4) != null) {
            qLiveData2.observe(fragment, new AObserverS273S0100000_46(this, 15));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.s;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.w4) != null) {
            qLiveData.observe(fragment, new AObserverS273S0100000_46(this, 16));
        }
        C2AcViewModel c2AcViewModel = (C2AcViewModel) this.f10031t.getValue();
        if (c2AcViewModel != null && (mutableLiveData = c2AcViewModel.s) != null) {
            mutableLiveData.observe(fragment, new C514190JzK(new ALambdaS930S0100000_46(this, 418)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS877S0100000_46(this, 448));
    }
}
