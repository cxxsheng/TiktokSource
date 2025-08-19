package com.ss.android.ugc.aweme.aggregation.viewholder.playerprovider;

import X.AbstractC1653290t12;
import X.C1025120cfr;
import X.C1282270jMc;
import X.C1323200kQd;
import X.C1653580t1V;
import X.C1653690t1g;
import X.C1653860t1x;
import X.C927860a8z;
import X.InterfaceC1384330m1E;
import X.InterfaceC1653560t1T;
import X.InterfaceC1653680t1f;
import X.InterfaceC1653790t1q;
import X.InterfaceC1654910t3e;
import X.InterfaceC20176913qO;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.aggregation.module.FeedAggregatedRootModule;
import com.ss.android.ugc.aweme.aggregation.viewholder.playerprovider.AggregatedListPlayerAbilityProvider;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AggregatedListPlayerAbilityProvider extends AbstractC1653290t12 {
    public final VideoViewHolderProducerParams LIZIZ;
    public final Function0<InterfaceC1384330m1E> LIZJ;
    public FeedAggregatedRootModule LIZLLL;
    public final Function0<InterfaceC1654910t3e> LJ;
    public VideoViewHolderProducerParams LJFF;
    public QGroupPresenter LJI;
    public C1323200kQd LJII;

    @Override // X.InterfaceC1653550t1S
    public final FeedPlayerModule LJIJ() {
        return null;
    }

    @Override // X.InterfaceC1653550t1S
    public final InterfaceC1653560t1T LJIILJJIL() {
        return new C1653690t1g() { // from class: X.0t1p
            @Override // X.C1653690t1g, X.InterfaceC1653560t1T
            public final View getCoverView() {
                IFeedViewHolder currentViewHolder;
                InterfaceC1972307hG interfaceC1972307hG;
                InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LIZ.LJ.invoke();
                if (interfaceC1654910t3eInvoke != null) {
                    currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
                } else {
                    currentViewHolder = null;
                }
                if (!(currentViewHolder instanceof InterfaceC1972307hG) || (interfaceC1972307hG = (InterfaceC1972307hG) currentViewHolder) == null) {
                    return null;
                }
                return interfaceC1972307hG.getCoverView();
            }
        };
    }

    @Override // X.InterfaceC1653550t1S
    public final QGroupPresenter LJIIJJI() {
        QGroupPresenter qGroupPresenter = this.LJI;
        if (qGroupPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlayGroupPresenter");
            return null;
        }
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final Surface getSurface() {
        BaseFeedPlayerView feedPlayerView = getFeedPlayerView();
        if (feedPlayerView != null) {
            return feedPlayerView.getSurface();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final View getVideoView() {
        BaseFeedPlayerView feedPlayerView = getFeedPlayerView();
        if (feedPlayerView != null) {
            return feedPlayerView.getVideoView();
        }
        return null;
    }

    @Override // X.InterfaceC1653550t1S
    public final void LIZ() {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LJ.invoke();
        IFeedViewHolder currentViewHolder = null;
        if (interfaceC1654910t3eInvoke != null) {
            currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
        }
        if ((currentViewHolder instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolder) != null) {
            baseFeedVideoViewHolder.j.LIZ();
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final void onScrollEnd() {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LJ.invoke();
        IFeedViewHolder currentViewHolder = null;
        if (interfaceC1654910t3eInvoke != null) {
            currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
        }
        if ((currentViewHolder instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolder) != null) {
            baseFeedVideoViewHolder.LJJIII();
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final void onScrolling() {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LJ.invoke();
        IFeedViewHolder currentViewHolder = null;
        if (interfaceC1654910t3eInvoke != null) {
            currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
        }
        if ((currentViewHolder instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolder) != null) {
            baseFeedVideoViewHolder.LJJIIJ();
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final boolean LJIILIIL() {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LJ.invoke();
        IFeedViewHolder currentViewHolder = null;
        if (interfaceC1654910t3eInvoke != null) {
            currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
        }
        if ((currentViewHolder instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolder) != null && baseFeedVideoViewHolder.j.LJIILIIL()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJIJJ() {
        this.LJI = new QGroupPresenter();
        this.LIZIZ.LJIIJJI.getClass();
        QGroupPresenter qGroupPresenter = this.LJI;
        VideoViewHolderProducerParams videoViewHolderProducerParams = null;
        if (qGroupPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlayGroupPresenter");
            qGroupPresenter = null;
        }
        VideoViewHolderProducerParams videoViewHolderProducerParams2 = this.LJFF;
        if (videoViewHolderProducerParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProducerParams");
        } else {
            videoViewHolderProducerParams = videoViewHolderProducerParams2;
        }
        C1653860t1x.LIZ(qGroupPresenter, videoViewHolderProducerParams.LJ, true);
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final BaseFeedPlayerView getFeedPlayerView() {
        IFeedViewHolder currentViewHolder;
        BaseFeedPlayerView baseFeedPlayerView;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LJ.invoke();
        IFeedPlayerView feedPlayerView = null;
        if (interfaceC1654910t3eInvoke != null) {
            currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
        } else {
            currentViewHolder = null;
        }
        if ((currentViewHolder instanceof IFeedViewHolder) && currentViewHolder != null) {
            feedPlayerView = currentViewHolder.getFeedPlayerView();
        }
        if (!(feedPlayerView instanceof BaseFeedPlayerView) || (baseFeedPlayerView = (BaseFeedPlayerView) feedPlayerView) == null) {
            return this.LJII;
        }
        return baseFeedPlayerView;
    }

    @Override // X.InterfaceC1653550t1S
    public final InterfaceC1653790t1q LIZIZ(final View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new InterfaceC1653790t1q() { // from class: X.0t1m
            @Override // X.InterfaceC1653790t1q
            public final void LIZIZ(QUIModule rootModule, List subModules) {
                Intrinsics.checkNotNullParameter(rootModule, "rootModule");
                Intrinsics.checkNotNullParameter(subModules, "subModules");
            }

            @Override // X.InterfaceC1653790t1q
            public final List<QUIModule> LIZ(QUIModule rootModule) {
                Intrinsics.checkNotNullParameter(rootModule, "rootModule");
                AggregatedListPlayerAbilityProvider aggregatedListPlayerAbilityProvider = this.LIZ;
                aggregatedListPlayerAbilityProvider.LIZLLL = new FeedAggregatedRootModule(rootView, aggregatedListPlayerAbilityProvider.LIZIZ, aggregatedListPlayerAbilityProvider.LIZJ);
                FeedAggregatedRootModule feedAggregatedRootModule = this.LIZ.LIZLLL;
                if (feedAggregatedRootModule != null) {
                    return CollectionsKt__CollectionsKt.arrayListOf(feedAggregatedRootModule);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final void LJ(InterfaceC20176913qO interfaceC20176913qO) {
        BaseFeedPlayerView feedPlayerView = getFeedPlayerView();
        if (feedPlayerView != null) {
            feedPlayerView.LIZ(interfaceC20176913qO);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility
    public final void LJII(InterfaceC20176913qO interfaceC20176913qO) {
        BaseFeedPlayerView feedPlayerView = getFeedPlayerView();
        if (feedPlayerView != null) {
            feedPlayerView.LJJIFFI(interfaceC20176913qO);
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJIIJ(InterfaceC1653680t1f interfaceC1653680t1f) {
        QGroupPresenter qGroupPresenter = this.LJI;
        if (qGroupPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlayGroupPresenter");
            qGroupPresenter = null;
        }
        qGroupPresenter.unbind();
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJI(boolean z) {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LJ.invoke();
        IFeedViewHolder currentViewHolder = null;
        if (interfaceC1654910t3eInvoke != null) {
            currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
        }
        if ((currentViewHolder instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolder) != null) {
            baseFeedVideoViewHolder.LJJII(z);
        }
    }

    @Override // X.InterfaceC1653550t1S
    public final boolean LJIILL(Aweme aweme) {
        IFeedViewHolder currentViewHolder;
        Aweme aweme2;
        if (C1282270jMc.LIZ(aweme)) {
            InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LJ.invoke();
            String aid = null;
            if (interfaceC1654910t3eInvoke != null) {
                currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
            } else {
                currentViewHolder = null;
            }
            if ((currentViewHolder instanceof IFeedViewHolder) && currentViewHolder != null && (aweme2 = currentViewHolder.getAweme()) != null) {
                aid = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aweme.getAid())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AggregatedListPlayerAbilityProvider(VideoViewHolderProducerParams mParams, Function0<? extends InterfaceC1384330m1E> ability) {
        Intrinsics.checkNotNullParameter(mParams, "mParams");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZIZ = mParams;
        this.LIZJ = ability;
        this.LJ = new ALambdaS864S0100000_33(this, 152);
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJFF(boolean z, boolean z2) {
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.LJ.invoke();
        IFeedViewHolder currentViewHolder = null;
        if (interfaceC1654910t3eInvoke != null) {
            currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
        }
        if ((currentViewHolder instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolder) != null) {
            baseFeedVideoViewHolder.onPageResume(z, z2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0kQd, com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView] */
    @Override // X.InterfaceC1653550t1S
    public final BaseFeedPlayerView LJIIIZ(ViewGroup rootView, VideoViewHolder videoViewHolder, VideoViewHolderProducerParams params, InterfaceC20176913qO listener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(params, "params");
        ?? r0 = new BaseFeedPlayerView() { // from class: X.0kQd
            @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
            public final void LIZ(InterfaceC20176913qO interfaceC20176913qO) {
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
            public final VideoSurfaceHolder LJ() {
                return null;
            }

            @Override // X.InterfaceC1653220t0v
            public final IPlayer.VideoMediaMeta LJFF() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
            public final void LJJIFFI(InterfaceC20176913qO interfaceC20176913qO) {
            }

            @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
            public final int getContentType() {
                return 3;
            }

            @Override // X.InterfaceC1653220t0v
            public final long getCurrentPosition() {
                return 0L;
            }

            @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
            public final Surface getSurface() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
            public final View getVideoView() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
            public final boolean isTextureAvailable() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
            public final void makeTexturePaused(boolean z) {
            }

            @Override // X.InterfaceC1653220t0v
            public final void pause() {
            }

            @Override // X.InterfaceC1653220t0v
            public final void release() {
            }

            @Override // X.InterfaceC1653220t0v
            public final void resume() {
            }

            @Override // X.InterfaceC1653220t0v
            public final void stopSamplePlayProgress() {
            }
        };
        this.LJII = r0;
        return r0;
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJIIZILJ(IFeedViewHolder viewHolder, VideoViewHolderProducerParams params, BaseFeedPlayerView feedPlayerView, FrameLayout videoContainer) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(feedPlayerView, "feedPlayerView");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        this.LJFF = params;
    }

    @Override // X.InterfaceC1653550t1S
    public final void LJIILLIIL(Aweme aweme, int i, IFeedViewHolder viewHolder, VideoViewHolderProducerParams params, C1025120cfr feedItemFragment, FeedItemFragmentVM feedVM, C927860a8z pausedSate, C1653580t1V firstInstanceState, InterfaceC1653680t1f videoItemModel, View quickRootView) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(feedVM, "feedVM");
        Intrinsics.checkNotNullParameter(pausedSate, "pausedSate");
        Intrinsics.checkNotNullParameter(firstInstanceState, "firstInstanceState");
        Intrinsics.checkNotNullParameter(videoItemModel, "videoItemModel");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        QGroupPresenter qGroupPresenter = this.LJI;
        if (qGroupPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlayGroupPresenter");
            qGroupPresenter = null;
        }
        qGroupPresenter.bind(videoItemModel, quickRootView, null);
    }
}
