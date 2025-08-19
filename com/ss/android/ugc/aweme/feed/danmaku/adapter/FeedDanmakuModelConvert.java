package com.ss.android.ugc.aweme.feed.danmaku.adapter;

import X.C0XAI;
import X.C527380KfV;
import Y.AObjectS148S0100000_8;
import Y.AObjectS149S0100000_9;
import Y.AObjectS158S0100000_20;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DanmakuParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class FeedDanmakuModelConvert implements IDanmakuQModelCovert<VideoItemParams> {
    public static volatile FeedDanmakuModelConvert LIZ;

    public static FeedDanmakuModelConvert LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedDanmakuModelConvert.class) {
                if (LIZ == null) {
                    LIZ = new FeedDanmakuModelConvert();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert
    public final Class<VideoItemParams> h5() {
        return VideoItemParams.class;
    }

    public FeedDanmakuModelConvert() {
        new C527380KfV("qm_convert");
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuQModelCovert
    public final C0XAI LIZ(final QContext qContext, QModel qModel) {
        final VideoItemParams source = (VideoItemParams) qModel;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(source, "source");
        return new C0XAI(qContext) { // from class: X.0tLe
            public final Aweme a;
            public final /* synthetic */ QContext c;

            @Override // X.C0XAI
            public final boolean eW0() {
                return true;
            }

            @Override // X.C0XAI
            public final Map<String, String> getMobExtra() {
                return null;
            }

            @Override // X.C0XAI
            public final boolean isLandScape() {
                return false;
            }

            @Override // X.C0XAI, com.ss.android.ugc.aweme.kiwi.model.QModel
            public final int modelType() {
                return 0;
            }

            @Override // X.C0XAI
            public final QModel Lk1() {
                return this.b;
            }

            @Override // X.C0XAI
            public final Aweme getAweme() {
                return this.a;
            }

            @Override // X.C0XAI
            public final Fragment LJJLIL() {
                return this.b.feedItemFragment;
            }

            @Override // X.C0XAI
            public final int RM0() {
                return this.b.LJIJ();
            }

            @Override // X.C0XAI
            public final Fragment getFragment() {
                return this.b.fragment;
            }

            @Override // X.C0XAI
            public final int getPageType() {
                return this.b.getPageType();
            }

            @Override // X.C0XAI
            public final Boolean CU() {
                VideoItemParams videoItemParams = this.b;
                return videoItemParams.mBaseFeedPlayerView.isCopyRightLongVideoAndNeedShowBackground(videoItemParams.getAweme());
            }

            @Override // X.C0XAI
            public final void LJIIIZ() {
                this.b.mFeedContext.feedPlayerContext().LJJIJIL(null, true);
            }

            @Override // X.C0XAI
            public final String cy0() {
                String paymentEntranceKey = this.b.LJJ().getPaymentEntranceKey();
                Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
                return paymentEntranceKey;
            }

            @Override // X.C0XAI
            public final FragmentActivity getActivity() {
                Activity activityP = this.b.mFeedContext.getActivityP();
                Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                return (FragmentActivity) activityP;
            }

            @Override // X.C0XAI
            public final String getEventType() {
                String eventType = this.b.LJJ().getEventType();
                if (eventType == null) {
                    return "";
                }
                return eventType;
            }

            @Override // X.C0XAI
            public final String getPreviousPage() {
                String previousPage = this.b.LJJ().getPreviousPage();
                if (previousPage == null) {
                    return "";
                }
                return previousPage;
            }

            @Override // X.C0XAI
            public final String getSourceId() {
                return this.b.forwardOriginAweme.getAid();
            }

            @Override // X.C0XAI
            public final String ha1() {
                String accountType = this.b.LJJ().getAccountType();
                if (accountType == null) {
                    return "danmaku";
                }
                return accountType;
            }

            @Override // X.C0XAI
            public final boolean lb1() {
                BaseFeedPlayerView baseFeedPlayerView = this.b.mBaseFeedPlayerView;
                if (baseFeedPlayerView == null || !baseFeedPlayerView.LJIIL()) {
                    return false;
                }
                return true;
            }

            @Override // X.C0XAI
            public final DanmakuParam x71() {
                return this.b.LJJ().getDanmakuParam();
            }

            @Override // X.C0XAI
            public final ISimPlayer LLIIJLIL() {
                return this.b.mFeedContext.feedPlayerContext().LJIIJ().LLIIJLIL();
            }

            @Override // X.C0XAI
            public final boolean isPlaying() {
                return this.b.mFeedContext.feedPlayerContext().LJIJJLI(this.b.getAweme());
            }

            @Override // X.C0XAI
            public final void tryResumePlay() {
                this.b.mFeedContext.feedPlayerContext().LJJIL(this.b.getAweme());
            }

            @Override // X.C0XAI
            public final boolean isValid() {
                C1025120cfr c1025120cfr;
                if (!(this.b.mFeedContext.getActivityP() instanceof FragmentActivity) || (c1025120cfr = this.b.feedItemFragment) == null || !c1025120cfr.isAdded() || c1025120cfr.getActivity() == null) {
                    return false;
                }
                return true;
            }

            @Override // X.C0XAI
            public final boolean rK() {
                QLiveData<Boolean> qLiveData;
                QContext qContext2 = this.c;
                C1025120cfr feedItemFragment = this.b.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext2.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                    return Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE);
                }
                return false;
            }

            @Override // X.C0XAI
            public final void Z10(Rect rect) {
                View videoView;
                BaseFeedPlayerView feedPlayerView;
                Intrinsics.checkNotNullParameter(rect, "rect");
                IFeedPlayerAbility feedPlayerAbility = this.b.getFeedPlayerAbility();
                if (feedPlayerAbility != null && (feedPlayerView = feedPlayerAbility.getFeedPlayerView()) != null) {
                    videoView = feedPlayerView.getVideoView();
                } else {
                    videoView = null;
                }
                if (videoView != null) {
                    C848670XAw.LIZIZ(videoView, rect, false);
                } else {
                    rect.set(0, 0, 0, 0);
                }
            }

            @Override // X.C0XAI
            public final void jc1(Rect rect) {
                BaseFeedPlayerView feedPlayerView;
                Intrinsics.checkNotNullParameter(rect, "rect");
                IFeedPlayerAbility feedPlayerAbility = this.b.getFeedPlayerAbility();
                if (feedPlayerAbility != null && (feedPlayerView = feedPlayerAbility.getFeedPlayerView()) != null) {
                    FeedScreenAdaptVn feedScreenAdaptVn = FeedScreenAdaptVn.LJII;
                    FeedScreenAdaptVn feedScreenAdaptVn2 = FeedScreenAdaptVn.LJII;
                    boolean zLJIIL = feedPlayerView.LJIIL();
                    View videoView = feedPlayerView.getVideoView();
                    Intrinsics.checkNotNullExpressionValue(videoView, "getVideoView(...)");
                    Aweme aweme = this.b.getAweme();
                    Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                    String eventType = this.b.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    int[] iArrLJFF = feedScreenAdaptVn2.LJFF(videoView, aweme, eventType, zLJIIL);
                    rect.set(iArrLJFF[0], iArrLJFF[1], iArrLJFF[2], iArrLJFF[3]);
                }
            }

            {
                this.c = qContext;
                this.a = this.b.getAweme();
            }

            @Override // X.C0XAI
            public final void DG0(Fragment lifecycleOwner, C01WW observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                QContext qContext2 = this.c;
                C1025120cfr feedItemFragment = this.b.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext2.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM == null) {
                    return;
                }
                feedItemFragmentVM.N5.observe(lifecycleOwner, observer);
            }

            @Override // X.C0XAI
            public final void Me1(Fragment lifecycleOwner, AObjectS158S0100000_20 observer) {
                C949103gc c949103gc;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                Fragment fragmentP = this.b.mFeedContext.getFragmentP();
                if (fragmentP != null && (c949103gc = (C949103gc) ViewModelProviders.of(fragmentP).get(Reflection.getOrCreateKotlinClass(C949103gc.class))) != null) {
                    c949103gc.c.observe(lifecycleOwner, new AObjectS170S0100000_33(observer, 166), true);
                }
            }

            @Override // X.C0XAI
            public final void Sw0(LifecycleOwner lifecycleOwner, View.OnLayoutChangeListener layoutChangeListener) {
                View videoView;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(layoutChangeListener, "layoutChangeListener");
                lifecycleOwner.getLifecycle().addObserver(new C1214090hae(this.b, layoutChangeListener, lifecycleOwner));
                BaseFeedPlayerView feedPlayerView = this.b.getFeedPlayerAbility().getFeedPlayerView();
                if (feedPlayerView != null && (videoView = feedPlayerView.getVideoView()) != null) {
                    videoView.addOnLayoutChangeListener(layoutChangeListener);
                }
            }

            @Override // X.C0XAI
            public final void TL0(LifecycleOwner lifecycleOwner, AObjectS148S0100000_8 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                QContext qContext2 = this.c;
                C1025120cfr feedItemFragment = this.b.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext2.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM == null) {
                    return;
                }
                feedItemFragmentVM.Q6.observe(lifecycleOwner, observer);
            }

            @Override // X.C0XAI
            public final void Wb1(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                QContext qContext2 = this.c;
                C1025120cfr feedItemFragment = this.b.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext2.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM == null) {
                    return;
                }
                feedItemFragmentVM.O6.observe(lifecycleOwner, observer);
            }

            @Override // X.C0XAI
            public final void XM0(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                QContext qContext2 = this.c;
                C1025120cfr feedItemFragment = this.b.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext2.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM == null) {
                    return;
                }
                feedItemFragmentVM.P6.observe(lifecycleOwner, observer);
            }

            @Override // X.C0XAI
            public final void nY0(Fragment lifecycleOwner, AObjectS149S0100000_9 observer) {
                C949103gc c949103gc;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                Fragment fragmentP = this.b.mFeedContext.getFragmentP();
                if (fragmentP != null && fragmentP.isAdded() && (c949103gc = (C949103gc) ViewModelProviders.of(fragmentP).get(Reflection.getOrCreateKotlinClass(C949103gc.class))) != null) {
                    c949103gc.b.observe(lifecycleOwner, new AObjectS149S0100000_9(observer, 3), true);
                }
            }

            @Override // X.C0XAI
            public final void vR(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 observer) {
                QLiveData<C1690660tzJ> qLiveData;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                QContext qContext2 = this.c;
                C1025120cfr feedItemFragment = this.b.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext2.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.L4) != null) {
                    qLiveData.observe(lifecycleOwner, new AObserverS263S0100000_33(observer, 102));
                }
            }

            @Override // X.C0XAI
            public final void wA0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer) {
                QLiveData<Boolean> qLiveData;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(observer, "observer");
                QContext qContext2 = this.c;
                C1025120cfr feedItemFragment = this.b.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext2.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                    qLiveData.observe(lifecycleOwner, observer);
                }
            }
        };
    }
}
