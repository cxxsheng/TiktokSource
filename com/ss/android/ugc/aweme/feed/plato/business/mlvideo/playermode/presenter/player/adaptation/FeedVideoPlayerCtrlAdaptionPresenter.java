package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.adaptation;

import X.C1179004cb;
import Y.AObserverS238S0100000_4;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.abs.BaseFeedVideoPlayerCtrlPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes45.dex */
public final class FeedVideoPlayerCtrlAdaptionPresenter extends BaseFeedVideoPlayerCtrlPresenter {
    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        ((FeedItemFragmentVM) this.x.getValue()).Q5.observe(fragment, new C1179004cb(new ALambdaS888S0100000_4(this, 222)));
        ((FeedItemFragmentVM) this.x.getValue()).N5.observe(fragment, new AObserverS238S0100000_4(this, 45));
        ((FeedItemFragmentVM) this.x.getValue()).b.observe(fragment, new AObserverS238S0100000_4(this, 46));
    }
}
