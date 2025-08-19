package com.ss.android.ugc.aweme.payment.qpresenter;

import X.C20279914Gs;
import X.C818150VwQ;
import X.InterfaceC1666610tMW;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedPaymentMaskLayoutPresenter extends C818150VwQ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(796));

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        T(getView());
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.getDoAdaptation().observe(fragment, new AObserverS238S0100000_4(this, 95));
        feedItemFragmentVM.w5.observe(fragment, new AObserverS238S0100000_4(this, 96));
    }

    public final void T(View view) {
        C20279914Gs c20279914Gs;
        InterfaceC1666610tMW interfaceC1666610tMW;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.mFeedAllScreenHelper != null && (interfaceC1666610tMW = videoItemParams.feedShareComponent) != null && interfaceC1666610tMW.r3()) {
            c20279914Gs = this.videoItemParams.mFeedAllScreenHelper;
            Intrinsics.checkNotNull(c20279914Gs);
        } else {
            c20279914Gs = (C20279914Gs) this.a.getValue();
        }
        c20279914Gs.LJIJJLI(getQContext().context(), this.videoItemParams.getAweme(), view, VideoViewHolder.LJJJZ(this.videoItemParams), VideoViewHolder.LJJLIIIIJ(this.videoItemParams), this.videoItemParams.getEventType());
    }
}
