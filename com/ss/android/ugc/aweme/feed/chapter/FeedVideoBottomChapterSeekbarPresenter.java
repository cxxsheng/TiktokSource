package com.ss.android.ugc.aweme.feed.chapter;

import X.C09AM;
import X.C1025120cfr;
import X.C1672480tVz;
import X.C1679780thl;
import X.C513840Jyl;
import X.C818150VwQ;
import X.ViewTreeObserverOnGlobalLayoutListenerC1669900tRp;
import Y.AObjectS170S0100000_33;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.feed.ChapterCoCreatorCompatPadExp;
import com.ss.android.ugc.aweme.feed.chapter.FeedVideoBottomChapterSeekbarModule;
import com.ss.android.ugc.aweme.feed.chapter.FeedVideoBottomChapterSeekbarPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class FeedVideoBottomChapterSeekbarPresenter extends C818150VwQ {
    public final Function0<Integer> a;
    public ChapterOuterSeekBar b;
    public final Lazy c;
    public final Lazy d;
    public boolean e;
    public int f;
    public int g;
    public final ViewTreeObserverOnGlobalLayoutListenerC1669900tRp h;
    public final AObjectS170S0100000_33 i;
    public final AObjectS170S0100000_33 j;
    public final AObjectS170S0100000_33 k;

    public final FeedItemFragmentVM U() {
        return (FeedItemFragmentVM) this.c.getValue();
    }

    public final boolean V() {
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable()) {
            Disposable disposable = ChapterUtil.LIZ;
            if (ChapterUtil.LJFF(this.videoItemParams.getAweme())) {
                return true;
            }
        }
        int i = C1672480tVz.LIZ;
        if (C1672480tVz.LIZ(this.videoItemParams.getAweme(), this.videoItemParams.getEventType())) {
            return true;
        }
        return false;
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        MutableLiveData<Float> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Pair<Float, String>> qLiveData3;
        super.unBindSafe();
        if (!V()) {
            return;
        }
        T(false);
        FeedItemFragmentVM feedItemFragmentVMU = U();
        if (feedItemFragmentVMU != null && (qLiveData3 = feedItemFragmentVMU.v2) != null) {
            qLiveData3.removeObserver(this.i);
        }
        FeedItemFragmentVM feedItemFragmentVMU2 = U();
        if (feedItemFragmentVMU2 != null && (qLiveData2 = feedItemFragmentVMU2.b) != null) {
            qLiveData2.removeObserver(this.k);
        }
        FeedItemFragmentVM feedItemFragmentVMU3 = U();
        if (feedItemFragmentVMU3 != null && (qLiveData = feedItemFragmentVMU3.s6) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        C1679780thl c1679780thl = (C1679780thl) this.d.getValue();
        if (c1679780thl != null && (mutableLiveData = c1679780thl.n) != null) {
            mutableLiveData.removeObserver(this.j);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVMU;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        super.observeVM(fragment);
        if (fragment != null && (feedItemFragmentVMU = U()) != null && (mutableLiveDataYk1 = feedItemFragmentVMU.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C513840Jyl(new ALambdaS917S0100000_33(this, 261)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tRp] */
    public FeedVideoBottomChapterSeekbarPresenter(Function0<Integer> originalVisibilityProvider) {
        Intrinsics.checkNotNullParameter(originalVisibilityProvider, "originalVisibilityProvider");
        this.a = originalVisibilityProvider;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 292));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 260));
        this.h = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0tRp
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                BaseFeedPlayerView baseFeedPlayerView;
                View videoView;
                BaseFeedPlayerView baseFeedPlayerView2;
                View videoView2;
                int iIntValue;
                if (ChapterCoCreatorCompatPadExp.LIZ()) {
                    if (IPadCommonServiceDelegate.INSTANCE.isInPadLandscapeMode()) {
                        iIntValue = 8;
                    } else {
                        iIntValue = this.a.a.invoke().intValue();
                    }
                    if (iIntValue != this.a.getView().getVisibility()) {
                        this.a.getQContext().getUiManager().setVisibility(FeedVideoBottomChapterSeekbarModule.class, iIntValue);
                    }
                }
                if (!ChapterSeekBarOptExperiment.LIZ() && !C2219761BnX.LIZ()) {
                    VideoItemParams videoItemParams = this.a.videoItemParams;
                    if (videoItemParams != null && (baseFeedPlayerView2 = videoItemParams.mBaseFeedPlayerView) != null && (videoView2 = baseFeedPlayerView2.getVideoView()) != null) {
                        int bottom = videoView2.getBottom();
                        FeedVideoBottomChapterSeekbarPresenter feedVideoBottomChapterSeekbarPresenter = this.a;
                        if (feedVideoBottomChapterSeekbarPresenter.f == bottom) {
                            return;
                        }
                        feedVideoBottomChapterSeekbarPresenter.f = bottom;
                        C1214150hak.LJIIIIZZ(feedVideoBottomChapterSeekbarPresenter.getView(), bottom);
                        this.a.getView().requestLayout();
                        return;
                    }
                    return;
                }
                VideoItemParams videoItemParams2 = this.a.videoItemParams;
                if (videoItemParams2 != null && (baseFeedPlayerView = videoItemParams2.mBaseFeedPlayerView) != null && (videoView = baseFeedPlayerView.getVideoView()) != null) {
                    int top = videoView.getTop();
                    FeedVideoBottomChapterSeekbarPresenter feedVideoBottomChapterSeekbarPresenter2 = this.a;
                    if (feedVideoBottomChapterSeekbarPresenter2.g == top) {
                        return;
                    }
                    feedVideoBottomChapterSeekbarPresenter2.g = top;
                    C1214150hak.LJIIIIZZ(feedVideoBottomChapterSeekbarPresenter2.getView(), top - C1672480tVz.LIZ);
                    this.a.getView().requestLayout();
                }
            }
        };
        this.i = new AObjectS170S0100000_33(this, 162);
        this.j = new AObjectS170S0100000_33(this, 164);
        this.k = new AObjectS170S0100000_33(this, 163);
    }

    public final void T(boolean z) {
        BaseFeedPlayerView baseFeedPlayerView;
        View videoView;
        ViewTreeObserver viewTreeObserver;
        BaseFeedPlayerView baseFeedPlayerView2;
        View videoView2;
        ViewTreeObserver viewTreeObserver2;
        if (z) {
            if (!this.e) {
                this.e = true;
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && (baseFeedPlayerView2 = videoItemParams.mBaseFeedPlayerView) != null && (videoView2 = baseFeedPlayerView2.getVideoView()) != null && (viewTreeObserver2 = videoView2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.h);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.e) {
            return;
        }
        this.e = false;
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 == null || (baseFeedPlayerView = videoItemParams2.mBaseFeedPlayerView) == null || (videoView = baseFeedPlayerView.getVideoView()) == null || (viewTreeObserver = videoView.getViewTreeObserver()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.h);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        MutableLiveData<Float> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Pair<Float, String>> qLiveData3;
        super.onBindSafe(qModel);
        Aweme aweme = this.videoItemParams.getAweme();
        if (!V()) {
            return;
        }
        this.b = (ChapterOuterSeekBar) getQuery().viewNullable();
        if (C1672480tVz.LIZIZ(aweme)) {
            T(true);
        }
        ChapterOuterSeekBar chapterOuterSeekBar = this.b;
        if (chapterOuterSeekBar != null) {
            chapterOuterSeekBar.LJ(aweme);
        }
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable()) {
            ChapterOuterSeekBar chapterOuterSeekBar2 = this.b;
            if (chapterOuterSeekBar2 != null) {
                chapterOuterSeekBar2.setProgressColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f06068e));
            }
            ChapterOuterSeekBar chapterOuterSeekBar3 = this.b;
            if (chapterOuterSeekBar3 != null) {
                chapterOuterSeekBar3.LJFF(aweme);
            }
        }
        FeedItemFragmentVM feedItemFragmentVMU = U();
        if (feedItemFragmentVMU != null && (qLiveData3 = feedItemFragmentVMU.v2) != null) {
            C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            qLiveData3.observe(feedItemFragment, this.i);
        }
        FeedItemFragmentVM feedItemFragmentVMU2 = U();
        if (feedItemFragmentVMU2 != null && (qLiveData2 = feedItemFragmentVMU2.b) != null) {
            C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData2.observe(feedItemFragment2, this.k);
        }
        FeedItemFragmentVM feedItemFragmentVMU3 = U();
        if (feedItemFragmentVMU3 != null && (qLiveData = feedItemFragmentVMU3.s6) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        C1679780thl c1679780thl = (C1679780thl) this.d.getValue();
        if (c1679780thl != null && (mutableLiveData = c1679780thl.n) != null) {
            mutableLiveData.observe(this.videoItemParams.feedItemFragment, this.j);
        }
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onChapterSeekBarEvent(C09AM event) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, this.videoItemParams.getAweme().getAid())) {
            return;
        }
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable() && event.LIZJ) {
            ChapterOuterSeekBar chapterOuterSeekBar = this.b;
            if (chapterOuterSeekBar != null) {
                chapterOuterSeekBar.setProgressColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f06068e));
            }
            ChapterOuterSeekBar chapterOuterSeekBar2 = this.b;
            if (chapterOuterSeekBar2 != null) {
                chapterOuterSeekBar2.LJFF(this.videoItemParams.getAweme());
            }
            ChapterOuterSeekBar chapterOuterSeekBar3 = this.b;
            if (chapterOuterSeekBar3 != null) {
                chapterOuterSeekBar3.LJ(this.videoItemParams.getAweme());
            }
        }
        if (event.LIZIZ) {
            getView().setVisibility(0);
            T(true);
            FeedItemFragmentVM feedItemFragmentVMU = U();
            if (feedItemFragmentVMU != null && (qLiveData2 = feedItemFragmentVMU.s6) != null) {
                qLiveData2.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        getView().setVisibility(8);
        T(false);
        FeedItemFragmentVM feedItemFragmentVMU2 = U();
        if (feedItemFragmentVMU2 == null || (qLiveData = feedItemFragmentVMU2.s6) == null) {
            return;
        }
        qLiveData.setValue(Boolean.FALSE);
    }
}
