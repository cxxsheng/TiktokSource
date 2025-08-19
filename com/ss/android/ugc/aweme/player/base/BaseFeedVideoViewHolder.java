package com.ss.android.ugc.aweme.player.base;

import X.C1025120cfr;
import X.C1318760kJT;
import X.C1653580t1V;
import X.C1690660tzJ;
import X.C927860a8z;
import X.InterfaceC1652660t01;
import X.InterfaceC1653550t1S;
import X.InterfaceC1653560t1T;
import X.InterfaceC1653570t1U;
import X.InterfaceC1653680t1f;
import X.InterfaceC1653790t1q;
import X.InterfaceC1972307hG;
import X.InterfaceC20091213cZ;
import X.InterfaceC20176913qO;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BaseFeedVideoViewHolder extends BaseFeedViewHolder implements InterfaceC20091213cZ, InterfaceC1972307hG {
    public final VideoViewHolderProducerParams h;
    public final ArrayList<InterfaceC1653790t1q> i;
    public final InterfaceC1653550t1S j;
    public BaseFeedPlayerView k;
    public InterfaceC1653680t1f l;

    /* renamed from: m, reason: collision with root package name */
    public int f11601m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    public abstract String LJIILJJIL();

    public <T extends InterfaceC1652660t01> InterfaceC1652660t01 LJIIZILJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return null;
    }

    public abstract View LJJ();

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    public final IFeedPlayerAbility getFeedPlayerAbility() {
        return this.j;
    }

    public BaseFeedPlayerView LJIILIIL() {
        return this.j.getFeedPlayerView();
    }

    public List<InterfaceC1652660t01> LJIJJLI() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJJIII() {
        this.j.onScrollEnd();
    }

    public final void LJJIIJ() {
        this.j.onScrolling();
    }

    public FeedPlayerModule getInnerPlayerModule() {
        return this.j.LJIJ();
    }

    @Override // X.InterfaceC20091213cZ
    public final Surface getSurface() {
        return this.j.getSurface();
    }

    public InterfaceC20176913qO getSurfaceLifecycleListener() {
        return this.j.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onDestroyView() {
        this.j.onDestroyView();
    }

    public void onViewHolderUnSelected() {
        this.j.LJIIL(this.f11601m);
    }

    public final BaseFeedPlayerView LJIL() {
        BaseFeedPlayerView baseFeedPlayerView = this.k;
        if (baseFeedPlayerView != null) {
            return baseFeedPlayerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBaseFeedPlayerView");
        return null;
    }

    public View getCoverView() {
        return ((InterfaceC1653560t1T) this.n.getValue()).getCoverView();
    }

    public FeedCoverModule getInnerCoverModule() {
        return ((InterfaceC1653560t1T) this.n.getValue()).LIZJ();
    }

    public void unBind() {
        this.j.LJIIJ(this.l);
        ((InterfaceC1653560t1T) this.n.getValue()).unBind();
        DPlayerFeedUtilsKt.LJIILIIL(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handleResumeP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handleResumeP(this, c1690660tzJ);
    }

    public final void LJJII(boolean z) {
        this.j.LJI(z);
    }

    public void bind(Aweme aweme) {
        this.j.bind();
        BaseFeedPlayerView feedPlayerView = this.j.getFeedPlayerView();
        if (feedPlayerView != null) {
            this.k = feedPlayerView;
        }
    }

    public void onViewHolderSelected(int i) {
        this.f11601m = i;
        InterfaceC1653550t1S interfaceC1653550t1S = this.j;
        String strLJIILJJIL = LJIILJJIL();
        Aweme aweme = getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        interfaceC1653550t1S.LJIIIIZZ(strLJIILJJIL, aweme, i);
    }

    public void onPageResume(boolean z, boolean z2) {
        this.j.LJFF(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme, int i) {
        InterfaceC1653680t1f interfaceC1653680t1f = this.l;
        if (interfaceC1653680t1f != null) {
            InterfaceC1653550t1S interfaceC1653550t1S = this.j;
            VideoViewHolderProducerParams videoViewHolderProducerParams = this.h;
            C1025120cfr mFeedItemFragment = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment, "mFeedItemFragment");
            FeedItemFragmentVM feedVM = getFeedVM();
            Intrinsics.checkNotNullExpressionValue(feedVM, "getFeedVM(...)");
            interfaceC1653550t1S.LJIILLIIL(aweme, i, this, videoViewHolderProducerParams, mFeedItemFragment, feedVM, (C927860a8z) this.o.getValue(), (C1653580t1V) this.p.getValue(), interfaceC1653680t1f, LJJ());
            InterfaceC1653560t1T interfaceC1653560t1T = (InterfaceC1653560t1T) this.n.getValue();
            VideoViewHolderProducerParams videoViewHolderProducerParams2 = this.h;
            C1025120cfr mFeedItemFragment2 = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment2, "mFeedItemFragment");
            FeedItemFragmentVM feedVM2 = getFeedVM();
            Intrinsics.checkNotNullExpressionValue(feedVM2, "getFeedVM(...)");
            interfaceC1653560t1T.LIZ(this, videoViewHolderProducerParams2, mFeedItemFragment2, feedVM2, (C927860a8z) this.o.getValue(), (C1653580t1V) this.p.getValue(), interfaceC1653680t1f, LJJ());
        }
    }

    public BaseFeedVideoViewHolder(VideoViewHolderProducerParams params, ArrayList<InterfaceC1653790t1q> mBuildSubModuleListeners, InterfaceC1653550t1S mFeedPlayerAbilityProvider) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mBuildSubModuleListeners, "mBuildSubModuleListeners");
        Intrinsics.checkNotNullParameter(mFeedPlayerAbilityProvider, "mFeedPlayerAbilityProvider");
        this.h = params;
        this.i = mBuildSubModuleListeners;
        this.j = mFeedPlayerAbilityProvider;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 900));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(967));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(700));
    }

    public final void LJJIFFI(InterfaceC1653570t1U interfaceC1653570t1U, FrameLayout videoContainer, VideoItemParams videoItemModel, View rootView) {
        VideoViewHolder videoViewHolder;
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        Intrinsics.checkNotNullParameter(videoItemModel, "videoItemModel");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.l = videoItemModel;
        InterfaceC1653550t1S interfaceC1653550t1S = this.j;
        InterfaceC1653790t1q interfaceC1653790t1qLIZIZ = interfaceC1653550t1S.LIZIZ(rootView);
        if (interfaceC1653790t1qLIZIZ != null && interfaceC1653570t1U != null) {
            interfaceC1653570t1U.LJIILIIL(interfaceC1653790t1qLIZIZ);
        }
        Iterator<InterfaceC1653790t1q> it = this.i.iterator();
        while (it.hasNext()) {
            InterfaceC1653790t1q next = it.next();
            if (interfaceC1653570t1U != null) {
                interfaceC1653570t1U.LJIILIIL(next);
            }
        }
        InterfaceC20176913qO surfaceLifecycleListener = getSurfaceLifecycleListener();
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.h;
        if (this instanceof VideoViewHolder) {
            videoViewHolder = (VideoViewHolder) this;
        } else {
            videoViewHolder = null;
        }
        BaseFeedPlayerView baseFeedPlayerViewLJIIIZ = interfaceC1653550t1S.LJIIIZ(videoContainer, videoViewHolder, videoViewHolderProducerParams, surfaceLifecycleListener);
        interfaceC1653550t1S.LJIIZILJ(this, this.h, baseFeedPlayerViewLJIIIZ, videoContainer);
        C1318760kJT mDataCenter = this.a;
        Intrinsics.checkNotNullExpressionValue(mDataCenter, "mDataCenter");
        baseFeedPlayerViewLJIIIZ.LJJIII(mDataCenter);
        interfaceC1653550t1S.LJIJJ();
        BaseFeedPlayerView feedPlayerView = interfaceC1653550t1S.getFeedPlayerView();
        if (feedPlayerView != null) {
            this.k = feedPlayerView;
        }
        InterfaceC1653790t1q interfaceC1653790t1qLIZIZ2 = ((InterfaceC1653560t1T) this.n.getValue()).LIZIZ(rootView);
        if (interfaceC1653790t1qLIZIZ2 != null && interfaceC1653570t1U != null) {
            interfaceC1653570t1U.LJIILIIL(interfaceC1653790t1qLIZIZ2);
        }
    }
}
