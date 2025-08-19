package com.ss.android.ugc.aweme.feed.snapshot;

import X.C03HC;
import X.C1057303y4;
import X.C1267060iy5;
import X.C1677580teD;
import X.C1BRK;
import X.C20073113Ze;
import X.C20226413yN;
import X.C20226613yP;
import X.C20226713yQ;
import X.C20226813yR;
import X.C20279914Gs;
import X.InterfaceC1671040tTf;
import X.InterfaceC20227013yT;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.SurfaceViewWrapper;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SnapShotGestureController {
    public volatile boolean LIZ;
    public C1057303y4 LIZIZ;
    public DoubleColorBallAnimationView LIZJ;
    public LoadMoreFrameLayout LIZLLL;
    public VerticalViewPager LJ;
    public FlippableViewPager LJFF;
    public ScrollableViewPager LJI;
    public VideoPinchViewContainer LJII;
    public View LJIIIIZZ;
    public FeedItemFragmentVM LJIIIZ;
    public IFeedPlayerView LJIIJ;
    public ViewGroup LJIIJJI;
    public final Map<View, Integer> LJIIL = new LinkedHashMap();
    public final C20226813yR LJIILIIL = new InterfaceC1671040tTf() { // from class: X.13yR
        @Override // X.InterfaceC1671040tTf
        public final void LIZ(int i, int i2, int i3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on Vertical PageScrollChange: scrollX: ");
            sb.append(i);
            sb.append(" scrollY: ");
            sb.append(i2);
            C1267060iy5.LIZ(StringBuilderCache.release(sb));
            C1057303y4 c1057303y4 = this.LIZ.LIZIZ;
            if (c1057303y4 != null) {
                c1057303y4.scrollTo(i, i2);
            }
        }
    };
    public final C20226713yQ LJIILJJIL = new InterfaceC20227013yT() { // from class: X.13yQ
        @Override // X.InterfaceC20227013yT
        public final void LIZ(int i, int i2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on SideBar PageScrollChange: scrollX: ");
            sb.append(i);
            sb.append(" scrollY: ");
            sb.append(i2);
            C1267060iy5.LIZ(StringBuilderCache.release(sb));
            C1057303y4 c1057303y4 = this.LIZ.LIZIZ;
            if (c1057303y4 != null) {
                c1057303y4.scrollTo(i, i2);
            }
        }
    };
    public final C20226613yP LJIILL = new InterfaceC20227013yT() { // from class: X.13yP
        @Override // X.InterfaceC20227013yT
        public final void LIZ(int i, int i2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on Horizontal PageScrollChange: scrollX: ");
            sb.append(i);
            sb.append(" scrollY: ");
            sb.append(i2);
            C1267060iy5.LIZ(StringBuilderCache.release(sb));
            C1057303y4 c1057303y4 = this.LIZ.LIZIZ;
            if (c1057303y4 != null) {
                c1057303y4.scrollTo(i, i2);
            }
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class QuitAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ QuitAction[] $VALUES;
        public static final QuitAction C2_PREVIEW;
        public static final QuitAction CACHE_DATA_NOT_SUPPORT;
        public static final QuitAction MAIN_ACTIVITY_DESTROY;
        public static final QuitAction MAIN_ACTIVITY_PAUSE;
        public static final QuitAction NETWORK_DATA_NOT_SUPPORT;
        public static final QuitAction NOT_CACHE_DATA;
        public static final QuitAction PLAY_FAILED;
        public static final QuitAction PULL_REFRESH;
        public static final QuitAction SNAPSHOT_NOT_PLAY;
        public static final QuitAction SPLASH_AD;
        public static final QuitAction SURFACE_DESTROYED;
        public static final QuitAction TAB_CHANGED;
        public static final QuitAction TOP_TAB_BACKGROUND_AVOID;
        public static final QuitAction VIEW_HOLDER_UNSELECTED;
        public final String reason;

        public static EnumEntries<QuitAction> getEntries() {
            return $ENTRIES;
        }

        public final String getReason() {
            return this.reason;
        }

        public static QuitAction[] values() {
            return (QuitAction[]) $VALUES.clone();
        }

        static {
            QuitAction quitAction = new QuitAction("NETWORK_DATA_NOT_SUPPORT", 0, "网络播放，数据不支持");
            NETWORK_DATA_NOT_SUPPORT = quitAction;
            QuitAction quitAction2 = new QuitAction("CACHE_DATA_NOT_SUPPORT", 1, "缓存播放，数据不支持");
            CACHE_DATA_NOT_SUPPORT = quitAction2;
            QuitAction quitAction3 = new QuitAction("NOT_CACHE_DATA", 2, "未获取到缓存");
            NOT_CACHE_DATA = quitAction3;
            QuitAction quitAction4 = new QuitAction("SNAPSHOT_NOT_PLAY", 3, "快照未起播，页面不可见");
            SNAPSHOT_NOT_PLAY = quitAction4;
            QuitAction quitAction5 = new QuitAction("SPLASH_AD", 4, "开屏广告");
            SPLASH_AD = quitAction5;
            QuitAction quitAction6 = new QuitAction("PLAY_FAILED", 5, "播放失败");
            PLAY_FAILED = quitAction6;
            QuitAction quitAction7 = new QuitAction("SURFACE_DESTROYED", 6, "surface destroy");
            SURFACE_DESTROYED = quitAction7;
            QuitAction quitAction8 = new QuitAction("TAB_CHANGED", 7, "tab changed");
            TAB_CHANGED = quitAction8;
            QuitAction quitAction9 = new QuitAction("TOP_TAB_BACKGROUND_AVOID", 8, "顶tab背景避让");
            TOP_TAB_BACKGROUND_AVOID = quitAction9;
            QuitAction quitAction10 = new QuitAction("MAIN_ACTIVITY_DESTROY", 9, "MainActivity onDestroy");
            MAIN_ACTIVITY_DESTROY = quitAction10;
            QuitAction quitAction11 = new QuitAction("MAIN_ACTIVITY_PAUSE", 10, "MainActivity onPause");
            MAIN_ACTIVITY_PAUSE = quitAction11;
            QuitAction quitAction12 = new QuitAction("C2_PREVIEW", 11, "C2预览");
            C2_PREVIEW = quitAction12;
            QuitAction quitAction13 = new QuitAction("PULL_REFRESH", 12, "下拉刷新");
            PULL_REFRESH = quitAction13;
            QuitAction quitAction14 = new QuitAction("VIEW_HOLDER_UNSELECTED", 13, "ViewHolder onUnSelected");
            VIEW_HOLDER_UNSELECTED = quitAction14;
            QuitAction[] quitActionArr = {quitAction, quitAction2, quitAction3, quitAction4, quitAction5, quitAction6, quitAction7, quitAction8, quitAction9, quitAction10, quitAction11, quitAction12, quitAction13, quitAction14};
            $VALUES = quitActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(quitActionArr);
        }

        public static QuitAction valueOf(String str) {
            return (QuitAction) Enum.valueOf(QuitAction.class, str);
        }

        public QuitAction(String str, int i, String str2) {
            this.reason = str2;
        }
    }

    public final boolean LIZIZ() {
        if (SurfaceSnapShotAB.LIZIZ() && !this.LIZ) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        VideoPinchViewContainer videoPinchViewContainer;
        if (!this.LIZ && SnapShotPlayer.LIZLLL && (videoPinchViewContainer = this.LJII) != null && videoPinchViewContainer.getTranslationX() == 0.0f) {
            C1267060iy5.LIZ("translate feed surface...");
            videoPinchViewContainer.setTranslationX(UIUtils.getScreenWidth(videoPinchViewContainer.getContext()) * 3.0f);
        }
    }

    public final void LIZ(QuitAction action) {
        String aid;
        C1BRK homepageContainerAbility;
        QLiveData<Boolean> qLiveData;
        View videoView;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!LIZIZ() && this.LIZIZ != null) {
            this.LIZ = true;
            C20226413yN.LIZ.getClass();
            C20226413yN.LIZ("backToNormalPlayMode");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("return to normal play mode for reason: ");
            sb.append(action.getReason());
            sb.append(' ');
            C1267060iy5.LIZ(StringBuilderCache.release(sb));
            C1267060iy5.LIZ("SnapShotUtil.setSnapShotViewWrapper");
            C1677580teD.LIZ(null, SurfaceSnapShotAB.LIZ().getEnableCollection());
            Aweme aweme2 = SnapShotPlayer.LJII;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C20073113Ze.LJFF(aid);
            VideoPinchViewContainer videoPinchViewContainer = this.LJII;
            if (videoPinchViewContainer != null) {
                C1267060iy5.LIZ("restore feed video translationX");
                IFeedPlayerView iFeedPlayerView = this.LJIIJ;
                if (iFeedPlayerView != null && (videoView = iFeedPlayerView.getVideoView()) != null && (aweme = SnapShotPlayer.LJII) != null) {
                    C1267060iy5.LIZ("tryResizeVideoAndCover for feed video");
                    ((C20279914Gs) SnapShotManager.LIZIZ.getValue()).LJIJJ(videoPinchViewContainer.getContext(), aweme, videoView, this.LJIIIIZZ, videoPinchViewContainer.getHeight(), videoPinchViewContainer.getWidth(), "");
                }
                if (videoPinchViewContainer.getTranslationX() != 0.0f) {
                    videoPinchViewContainer.setTranslationX(0.0f);
                }
            }
            C1267060iy5.LIZ("snapShotQuitLiveData set value...");
            FeedItemFragmentVM feedItemFragmentVM = this.LJIIIZ;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.c) != null) {
                qLiveData.setValue(Boolean.TRUE);
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.13yM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceViewWrapper surfaceViewWrapper;
                    SurfaceView surfaceView;
                    C1267060iy5.LIZ("remove snapshot view and container...");
                    SnapShotGestureController snapShotGestureController = this.a;
                    ViewGroup viewGroup = snapShotGestureController.LJIIJJI;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, snapShotGestureController.LIZIZ);
                    }
                    SnapShotGestureController snapShotGestureController2 = this.a;
                    ViewGroup viewGroup2 = snapShotGestureController2.LJIIJJI;
                    if (viewGroup2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, snapShotGestureController2.LIZJ);
                    }
                    WeakReference<SurfaceViewWrapper> weakReference = SnapShotPlayer.LJFF;
                    if (weakReference != null && (surfaceViewWrapper = weakReference.get()) != null && (surfaceView = surfaceViewWrapper.a) != null) {
                        surfaceView.setVisibility(8);
                    }
                    SnapShotGestureController snapShotGestureController3 = this.a;
                    snapShotGestureController3.LIZJ = null;
                    snapShotGestureController3.LIZIZ = null;
                    snapShotGestureController3.LJIIJJI = null;
                    snapShotGestureController3.LIZLLL = null;
                }
            });
            for (Map.Entry entry : ((LinkedHashMap) this.LJIIL).entrySet()) {
                View view = (View) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (!Intrinsics.areEqual(view, this.LJFF) || (homepageContainerAbility = EzHomePage.INSTANCE.getHomepageContainerAbility()) == null || !homepageContainerAbility.up0()) {
                    view.setBackgroundColor(iIntValue);
                }
            }
            C1267060iy5.LIZ("remove listeners...");
            ScrollableViewPager scrollableViewPager = this.LJI;
            if (scrollableViewPager != null) {
                scrollableViewPager.setOnPageScrollChangeListener(null);
            }
            FlippableViewPager flippableViewPager = this.LJFF;
            if (flippableViewPager != null) {
                flippableViewPager.setOnPageScrollChangeListener(null);
            }
            VerticalViewPager verticalViewPager = this.LJ;
            if (verticalViewPager != null) {
                C20226813yR c20226813yR = this.LJIILIIL;
                if (verticalViewPager.C4.contains(c20226813yR)) {
                    verticalViewPager.C4.remove(c20226813yR);
                }
            }
            SnapShotFeedDataMonitor.LJ.clear();
            boolean z = SnapShotAdUtil.LIZ;
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZ.removeObserver(SnapShotAdUtil.LIZJ);
            this.LJFF = null;
            this.LJI = null;
            this.LJII = null;
            this.LJ = null;
            this.LJIIIIZZ = null;
            this.LJIIJ = null;
            SnapShotPlayer.LJII = null;
            if (ViewLeakFixV3.LIZ()) {
                this.LJIIIZ = null;
            }
        }
    }
}
