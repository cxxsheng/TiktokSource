package com.ss.android.ugc.aweme.slides.presenter;

import X.C1655810t56;
import X.C1656480t6B;
import X.C512270JwE;
import X.InterfaceC1657860t8P;
import Y.AObjectS170S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.aweme.slides.experiment.StorySlidesPhotosExperimentManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MemoriesHorizonPresenter extends C1656480t6B {
    public final Lazy H1;

    @Override // X.C1656480t6B
    public final boolean B0() {
        QLiveData<Boolean> qLiveData;
        if (!(this.k instanceof MemoriesAweme) || this.G) {
            return false;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.H1.getValue();
        if ((feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.i6) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) || !getQContext().lifecycleOwner().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return false;
        }
        return true;
    }

    @Override // X.C1656480t6B
    public final void z0() {
        Fragment fragment;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            InterfaceC1657860t8P interfaceC1657860t8P = this.r;
            if (interfaceC1657860t8P != null) {
                interfaceC1657860t8P.fs(fragment, new AObjectS170S0100000_33(this, 384));
            }
            InterfaceC1657860t8P interfaceC1657860t8P2 = this.r;
            if (interfaceC1657860t8P2 != null) {
                interfaceC1657860t8P2.nl0(fragment, new AObjectS170S0100000_33(this, 385));
            }
            ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).E.observe(fragment, new C512270JwE(new ALambdaS917S0100000_33(this, 609)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesHorizonPresenter(View holderRootView) {
        super(holderRootView);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        this.H1 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 999));
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final void v0(boolean z) {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.H1.getValue();
        if (feedItemFragmentVM == null || (qLiveData = feedItemFragmentVM.i6) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            super.v0(z);
        }
    }

    @Override // X.C1656480t6B, com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final void o0(boolean z) {
        int i;
        QLiveData<Integer> qLiveData;
        if (z) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aweme.photosCurPos = this.H;
            }
            C1655810t56 c1655810t56 = this.f;
            if (c1655810t56 != null && (qLiveData = c1655810t56.z) != null) {
                qLiveData.setValue(Integer.valueOf(this.H));
            }
            i = this.H;
        } else {
            i = -1;
        }
        this.x1 = i;
    }

    @Override // X.C1656480t6B, com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final CommonHorizonConfig W(VideoItemParams videoItemParams) {
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.FEED);
        Lazy lazy = StorySlidesPhotosExperimentManager.LIZ;
        builder.scrollAnimationDuration(((Number) StorySlidesPhotosExperimentManager.LIZIZ.getValue()).longValue());
        builder.clipPlayDuration(2500L);
        builder.progressInterval(300L);
        builder.showStickerTag(true);
        builder.pinchEnabled(true);
        builder.dragEnabled(true);
        boolean z = false;
        builder.stopByDrag(false);
        if (b0() > 0) {
            z = true;
        }
        builder.autoPlay(z);
        builder.useMusicBeatsDriver(true);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        d0(commonHorizonConfigBuild);
        return commonHorizonConfigBuild;
    }
}
