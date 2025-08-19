package com.ss.android.ugc.aweme.player.base;

import X.C1025120cfr;
import X.C1282270jMc;
import X.C1653580t1V;
import X.C1653770t1o;
import X.C1653860t1x;
import X.C1654600t39;
import X.C1670630tT0;
import X.C1965407g9;
import X.C2387591IRu;
import X.C927860a8z;
import X.C928780aAT;
import X.InterfaceC1653550t1S;
import X.InterfaceC1653560t1T;
import X.InterfaceC1653680t1f;
import X.InterfaceC1653790t1q;
import X.InterfaceC20176913qO;
import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.experiment.FirstVideoUseSurfaceViewExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionViewHolder;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeVideoCalcOptExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class DefaultFeedPlayerAbilityProvider implements InterfaceC1653550t1S {
    public VideoViewHolderProducerParams LIZ;
    public FeedItemFragmentVM LIZIZ;
    public C927860a8z LIZJ;
    public Context LIZLLL;
    public QGroupPresenter LJII;
    public BaseFeedPlayerView LJIIIIZZ;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(701));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(702));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 901));
    public final C1653770t1o LJIIIZ = new InterfaceC1653790t1q() { // from class: X.0t1o
        @Override // X.InterfaceC1653790t1q
        public final void LIZIZ(QUIModule rootModule, List subModules) {
            Intrinsics.checkNotNullParameter(rootModule, "rootModule");
            Intrinsics.checkNotNullParameter(subModules, "subModules");
        }

        @Override // X.InterfaceC1653790t1q
        public final List<QUIModule> LIZ(QUIModule rootModule) {
            Intrinsics.checkNotNullParameter(rootModule, "rootModule");
            return CollectionsKt__CollectionsJVMKt.listOf(this.LIZ.LJFF.getValue());
        }
    };

    @Override // X.InterfaceC1653550t1S
    public final void bind() {
    }

    @Override // X.InterfaceC1653550t1S
    public final QGroupPresenter LJIIJJI() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final BaseFeedPlayerView getFeedPlayerView() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1653550t1S
    public final InterfaceC20176913qO LJIJI() {
        return LIZJ().i;
    }

    public final FeedPlayerPresenter LIZJ() {
        return (FeedPlayerPresenter) this.LJI.getValue();
    }

    @Override // X.InterfaceC1653550t1S
    public InterfaceC1653560t1T LJIILJJIL() {
        return (InterfaceC1653560t1T) this.LJ.getValue();
    }

    @Override // X.InterfaceC1653550t1S
    public final FeedPlayerModule LJIJ() {
        return (FeedPlayerModule) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final Surface getSurface() {
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            return baseFeedPlayerView.getSurface();
        }
        return null;
    }

    @Override // X.InterfaceC1653550t1S
    public final VideoSurfaceHolder getSurfaceHolder() {
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            return baseFeedPlayerView.LJ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final View getVideoView() {
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            return baseFeedPlayerView.getVideoView();
        }
        return null;
    }

    @Override // X.InterfaceC1653550t1S
    public final void onDestroyView() {
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.release();
        }
        BaseFeedPlayerView baseFeedPlayerView2 = this.LJIIIIZZ;
        if (baseFeedPlayerView2 != null) {
            baseFeedPlayerView2.LJIILJJIL();
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final void LIZ() {
        VideoSurfaceHolder videoSurfaceHolderLJ;
        BaseFeedPlayerView baseFeedPlayerView = LIZJ().e;
        if (baseFeedPlayerView != null && (videoSurfaceHolderLJ = baseFeedPlayerView.LJ()) != null) {
            videoSurfaceHolderLJ.LIZ();
        }
    }

    @Override // X.InterfaceC1653550t1S
    public void LJIJJ() {
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.LIZ;
        if (videoViewHolderProducerParams != null) {
            QGroupPresenter qGroupPresenter = new QGroupPresenter();
            this.LJII = qGroupPresenter;
            Intrinsics.checkNotNull(qGroupPresenter);
            C1653860t1x.LIZ(qGroupPresenter, videoViewHolderProducerParams.LJ, false);
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final void onScrolling() {
        BaseFeedPlayerView baseFeedPlayerView;
        BaseFeedPlayerView baseFeedPlayerView2 = this.LJIIIIZZ;
        if (baseFeedPlayerView2 != null && baseFeedPlayerView2.LJIIL() && (baseFeedPlayerView = this.LJIIIIZZ) != null) {
            baseFeedPlayerView.LJIJJLI();
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final boolean LJIILIIL() {
        FeedItemFragmentVM feedItemFragmentVM;
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            Intrinsics.checkNotNull(baseFeedPlayerView);
            if (baseFeedPlayerView.LJIIL() && (feedItemFragmentVM = this.LIZIZ) != null) {
                Intrinsics.checkNotNull(feedItemFragmentVM);
                if (feedItemFragmentVM.e6.getValue() != null) {
                    FeedItemFragmentVM feedItemFragmentVM2 = this.LIZIZ;
                    Intrinsics.checkNotNull(feedItemFragmentVM2);
                    if (!Intrinsics.areEqual(feedItemFragmentVM2.e6.getValue(), Boolean.TRUE)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // X.InterfaceC1653550t1S
    public final void onScrollEnd() {
        BaseFeedPlayerView baseFeedPlayerView;
        MutableLiveData<Boolean> mutableLiveData;
        BaseFeedPlayerView baseFeedPlayerView2 = this.LJIIIIZZ;
        if (baseFeedPlayerView2 != null && baseFeedPlayerView2.LJIIL()) {
            FeedItemFragmentVM feedItemFragmentVM = this.LIZIZ;
            if ((feedItemFragmentVM == null || (mutableLiveData = feedItemFragmentVM.e6) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) && (baseFeedPlayerView = this.LJIIIIZZ) != null) {
                baseFeedPlayerView.LJIJJ();
            }
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final InterfaceC1653790t1q LIZIZ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final void LJ(InterfaceC20176913qO interfaceC20176913qO) {
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.LIZ(interfaceC20176913qO);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final void LJII(InterfaceC20176913qO interfaceC20176913qO) {
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.LJJIFFI(interfaceC20176913qO);
        }
    }

    @Override // X.InterfaceC1653550t1S
    public boolean LJIILL(Aweme aweme) {
        return C1282270jMc.LIZ(aweme);
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJI(boolean z) {
        BaseFeedPlayerView baseFeedPlayerView;
        BaseFeedPlayerView baseFeedPlayerView2 = this.LJIIIIZZ;
        if (baseFeedPlayerView2 != null && baseFeedPlayerView2.LJIIL() && (baseFeedPlayerView = this.LJIIIIZZ) != null) {
            baseFeedPlayerView.LJIJI(z);
        }
    }

    @Override // X.InterfaceC1653550t1S
    public void LJIIL(int i) {
        C928780aAT.LIZ(false, this.LJIIIIZZ, i, this.LIZIZ, this.LIZLLL);
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.LJJ();
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJIIJ(InterfaceC1653680t1f interfaceC1653680t1f) {
        View view;
        BaseFeedPlayerView baseFeedPlayerView;
        BaseFeedPlayerView baseFeedPlayerView2;
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.LIZ;
        if (videoViewHolderProducerParams != null && (baseFeedPlayerView2 = this.LJIIIIZZ) != null) {
            if (videoViewHolderProducerParams.LJIILIIL) {
                videoViewHolderProducerParams.LJIILIIL = false;
                baseFeedPlayerView2.LJJI();
            }
            if (videoViewHolderProducerParams.LJIILJJIL) {
                videoViewHolderProducerParams.LJIILJJIL = false;
                interfaceC1653680t1f.Jb1(false);
            }
        }
        C927860a8z c927860a8z = this.LIZJ;
        if (c927860a8z != null) {
            c927860a8z.LIZ = false;
        }
        BaseFeedPlayerView baseFeedPlayerView3 = this.LJIIIIZZ;
        if (baseFeedPlayerView3 != null) {
            baseFeedPlayerView3.makeTexturePaused(false);
        }
        BaseFeedPlayerView baseFeedPlayerView4 = this.LJIIIIZZ;
        if (baseFeedPlayerView4 != null) {
            baseFeedPlayerView4.unBind();
        }
        VideoViewHolderProducerParams videoViewHolderProducerParams2 = this.LIZ;
        if (videoViewHolderProducerParams2 != null && (view = videoViewHolderProducerParams2.LIZ) != null && (baseFeedPlayerView = this.LJIIIIZZ) != null) {
            baseFeedPlayerView.LJIIZILJ(view);
        }
        QGroupPresenter qGroupPresenter = this.LJII;
        if (qGroupPresenter != null) {
            qGroupPresenter.unbind();
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJFF(boolean z, boolean z2) {
        VideoSurfaceHolder videoSurfaceHolderLJ;
        BaseFeedPlayerView baseFeedPlayerView = LIZJ().e;
        if (baseFeedPlayerView != null && (videoSurfaceHolderLJ = baseFeedPlayerView.LJ()) != null) {
            videoSurfaceHolderLJ.LJFF(z, z2);
        }
    }

    @Override // X.InterfaceC1653550t1S
    public void LJIIIIZZ(String eventType, Aweme aweme, int i) {
        View videoView;
        BaseFeedPlayerView baseFeedPlayerView;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1670630tT0.LIZ.getClass();
        if (!C1670630tT0.LIZJ(aweme) || !LandscapeVideoCalcOptExp.LIZ()) {
            BaseFeedPlayerView baseFeedPlayerView2 = this.LJIIIIZZ;
            if (baseFeedPlayerView2 != null) {
                videoView = baseFeedPlayerView2.getVideoView();
            } else {
                videoView = null;
            }
            C2387591IRu.LJ(17, videoView);
        }
        C928780aAT.LIZ(true, this.LJIIIIZZ, i, this.LIZIZ, this.LIZLLL);
        if (C1965407g9.LIZ(eventType)) {
            C927860a8z c927860a8z = this.LIZJ;
            if (c927860a8z != null && c927860a8z.LIZ && (baseFeedPlayerView = this.LJIIIIZZ) != null && (videoSurfaceHolderLJ = baseFeedPlayerView.LJ()) != null) {
                videoSurfaceHolderLJ.resume();
            }
            C927860a8z c927860a8z2 = this.LIZJ;
            if (c927860a8z2 != null) {
                c927860a8z2.LIZ = false;
            }
        }
        BaseFeedPlayerView baseFeedPlayerView3 = this.LJIIIIZZ;
        if (baseFeedPlayerView3 != null) {
            baseFeedPlayerView3.LJIL(i);
        }
    }

    @Override // X.InterfaceC1653550t1S
    public BaseFeedPlayerView LJIIIZ(ViewGroup rootView, VideoViewHolder videoViewHolder, VideoViewHolderProducerParams params, InterfaceC20176913qO listener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(params, "params");
        C1654600t39.LIZ.getClass();
        BaseFeedPlayerView baseFeedPlayerViewLIZ = C1654600t39.LIZ(rootView, videoViewHolder, params, listener);
        this.LJIIIIZZ = baseFeedPlayerViewLIZ;
        Intrinsics.checkNotNull(baseFeedPlayerViewLIZ);
        return baseFeedPlayerViewLIZ;
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJIIZILJ(IFeedViewHolder viewHolder, VideoViewHolderProducerParams params, BaseFeedPlayerView feedPlayerView, FrameLayout videoContainer) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(feedPlayerView, "feedPlayerView");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        this.LIZ = params;
        FeedPlayerPresenter feedPlayerPresenterLIZJ = LIZJ();
        BaseFeedPageParams baseFeedPageParams = params.LJI;
        feedPlayerPresenterLIZJ.getClass();
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "<set-?>");
        feedPlayerPresenterLIZJ.g = baseFeedPageParams;
        FeedPlayerPresenter feedPlayerPresenterLIZJ2 = LIZJ();
        feedPlayerPresenterLIZJ2.getClass();
        feedPlayerPresenterLIZJ2.a = videoContainer;
        FeedPlayerPresenter feedPlayerPresenterLIZJ3 = LIZJ();
        feedPlayerPresenterLIZJ3.getClass();
        feedPlayerPresenterLIZJ3.b = params;
        FeedPlayerPresenter feedPlayerPresenterLIZJ4 = LIZJ();
        feedPlayerPresenterLIZJ4.getClass();
        feedPlayerPresenterLIZJ4.d = viewHolder;
        FeedPlayerPresenter feedPlayerPresenterLIZJ5 = LIZJ();
        feedPlayerPresenterLIZJ5.getClass();
        feedPlayerPresenterLIZJ5.e = feedPlayerView;
        LIZJ().T();
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJIILLIIL(Aweme aweme, int i, IFeedViewHolder viewHolder, VideoViewHolderProducerParams params, C1025120cfr feedItemFragment, FeedItemFragmentVM feedVM, C927860a8z pausedSate, C1653580t1V firstInstanceState, InterfaceC1653680t1f videoItemModel, View quickRootView) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(feedVM, "feedVM");
        Intrinsics.checkNotNullParameter(pausedSate, "pausedSate");
        Intrinsics.checkNotNullParameter(firstInstanceState, "firstInstanceState");
        Intrinsics.checkNotNullParameter(videoItemModel, "videoItemModel");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        BaseFeedPlayerView baseFeedPlayerView = this.LJIIIIZZ;
        if (baseFeedPlayerView != null) {
            baseFeedPlayerView.LJIILLIIL(params.LIZ, aweme);
        }
        BaseFeedPlayerView baseFeedPlayerView2 = this.LJIIIIZZ;
        if (baseFeedPlayerView2 != null) {
            baseFeedPlayerView2.LJJIIJ(feedItemFragment);
        }
        this.LIZIZ = feedVM;
        this.LIZLLL = params.LIZ.getContext();
        this.LIZJ = pausedSate;
        QGroupPresenter qGroupPresenter = this.LJII;
        if (qGroupPresenter != null) {
            qGroupPresenter.bind(videoItemModel, quickRootView, null);
        }
        BaseFeedPlayerView baseFeedPlayerView3 = this.LJIIIIZZ;
        if (baseFeedPlayerView3 != null && firstInstanceState.LIZ) {
            firstInstanceState.LIZ = false;
            if (TextUtils.equals(params.LJIIIIZZ, "homepage_hot") && i == 0) {
                FirstVideoUseSurfaceViewExp.LIZ.getClass();
                Lazy lazy = FirstVideoUseSurfaceViewExp.LIZIZ;
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    params.LJIILJJIL = true;
                    videoItemModel.Jb1(true);
                }
                boolean zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
                if (!Config.getInstance().isUseSurfaceView() && !Config.getInstance().isUseSurfaceControl()) {
                    z = false;
                } else {
                    z = true;
                }
                boolean z2 = viewHolder instanceof AntiAddictionViewHolder;
                if (zBooleanValue && !z && !z2) {
                    params.LJIILIIL = true;
                    baseFeedPlayerView3.LJJI();
                }
            }
        }
    }
}
