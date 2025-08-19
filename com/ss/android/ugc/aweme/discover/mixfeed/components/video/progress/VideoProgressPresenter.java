package com.ss.android.ugc.aweme.discover.mixfeed.components.video.progress;

import X.AbstractC870630Xys;
import X.C0YWY;
import X.C866660XsT;
import X.C866680XsV;
import X.C871930Y2i;
import X.C872240Y3n;
import X.InterfaceC864550Xp4;
import Y.AObjectS159S0100000_21;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRequestLayoutOptimize;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoProgressPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public VideoPlayerProgressbar e;
    public final AObjectS159S0100000_21 f;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C871930Y2i> qLiveData;
        super.onUnBind();
        C866680XsV c866680XsV = (C866680XsV) this.d.getValue();
        if (c866680XsV != null && (qLiveData = c866680XsV.d) != null) {
            qLiveData.removeObserver(this.f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoProgressPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 365));
        this.f = new AObjectS159S0100000_21(this, 191);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        C0YWY c0ywy;
        QLiveData<C871930Y2i> qLiveData;
        VideoPlayerProgressbar videoPlayerProgressbar;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        VideoPlayerProgressbar videoPlayerProgressbar2 = (VideoPlayerProgressbar) getQuery().find(R.id._4hu_res_0x7f0ac5e5).viewNullable();
        this.e = videoPlayerProgressbar2;
        if (videoPlayerProgressbar2 != null) {
            videoPlayerProgressbar2.setProgressbarThreshold(0L);
        }
        if (SearchRequestLayoutOptimize.LIZ() && (videoPlayerProgressbar = this.e) != null) {
            videoPlayerProgressbar.setUpdateProgressInterval(1000L);
        }
        SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
        if (searchVideoPlayerZk1 != null) {
            c0ywy = searchVideoPlayerZk1.LJI;
        } else {
            c0ywy = null;
        }
        VideoPlayerProgressbar videoPlayerProgressbar3 = this.e;
        if (videoPlayerProgressbar3 != null) {
            videoPlayerProgressbar3.setPlayVideoHelper(c0ywy);
        }
        C866680XsV c866680XsV = (C866680XsV) this.d.getValue();
        if (c866680XsV != null && (qLiveData = c866680XsV.d) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.f);
        }
    }
}
