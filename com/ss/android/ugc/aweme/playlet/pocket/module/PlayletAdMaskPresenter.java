package com.ss.android.ugc.aweme.playlet.pocket.module;

import X.C03E7;
import X.C1695730u7U;
import X.C818150VwQ;
import Y.AObserverS235S0100000_1;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class PlayletAdMaskPresenter extends C818150VwQ {
    public final void T() {
        Aweme aweme = this.videoItemParams.getAweme();
        int i = 8;
        if (aweme == null) {
            getView().setVisibility(8);
            return;
        }
        View view = getView();
        if (aweme.isAd() && C1695730u7U.LJJIJIIJIL(aweme)) {
            i = 0;
        }
        view.setVisibility(i);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        T();
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.Q5.observe(fragment, new C03E7(new ALambdaS885S0100000_1(this, 245)));
        feedItemFragmentVM.N5.observe(fragment, new AObserverS235S0100000_1(this, 31));
    }
}
