package com.ss.android.ugc.aweme.detail.pocket;

import X.AbstractC1696680u91;
import X.C0LMC;
import X.C1024360ced;
import X.C1399340mPR;
import X.C1691750u14;
import X.C545980LMr;
import X.InterfaceC1362450lRw;
import X.InterfaceC1696780u9B;
import X.InterfaceC1698140uBN;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.services.IDescLayerMaskService;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public abstract class PocketVideoListFragmentPanel<K extends FlowAwemeSet, VM extends AbstractC1696680u91<K>> extends C0LMC implements InterfaceC1698140uBN, InterfaceC1362450lRw {
    public final PocketVideoPlayDetailPageFragment<K, VM> C2;
    public boolean G2;
    public PopupToast H2;
    public C1691750u14 P2;
    public final Lazy T2;
    public final C1399340mPR V2;

    @Override // X.C0LMC
    public final void g() {
    }

    @Override // X.InterfaceC1698140uBN
    public abstract /* synthetic */ void onDialogEvent(boolean z);

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    public void w(float f) {
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isNotAllowPageSelectToLoadLatest() {
        if (TextUtils.equals("from_playlet_video", this.param.getFrom()) && this.v1 && !this.u1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public boolean isTwoRefreshResult() {
        if (TextUtils.equals("from_playlet_video", this.param.getFrom()) && this.mFullFeedRefresh) {
            return true;
        }
        return false;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroy() {
        super.onDestroy();
        this.C2.hW().removeOnDialogAppearanceCallback(this);
        InterfaceC1696780u9B<Aweme, K, VM> pocketComponent = this.C2.getPocketComponent();
        if (pocketComponent != null) {
            pocketComponent.bx(this);
        }
        PopupToast popupToast = this.H2;
        if (popupToast != null) {
            popupToast.onDestroy();
        }
    }

    public boolean hasDialogShowing() {
        if (!this.mDialogShowingManager.isSharePanelShowing(true) && !this.mDialogShowingManager.isCommentPanelShowing(true) && !this.mDialogShowingManager.isLongPressLayerShowing(true) && !this.mDialogShowingManager.isCoCreatorPanelShowing(true) && !this.mDialogShowingManager.isAnyDanmakuPanelShowing(true) && !this.G2) {
            return false;
        }
        return true;
    }

    @Subscribe
    public final void onEvent(C545980LMr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.G2 = event.LIZ;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.C2.hW().addOnDialogAppearanceCallback(this);
        InterfaceC1696780u9B<Aweme, K, VM> pocketComponent = this.C2.getPocketComponent();
        if (pocketComponent != null) {
            pocketComponent.qd1(this);
        }
        setReportPlayTimeWhenFinishingWithSharedPlayer(true);
    }

    public final boolean u(Fragment fragment) {
        ServiceManager serviceManager;
        IDescLayerMaskService iDescLayerMaskService;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (serviceManager = ServiceManager.get()) == null || (iDescLayerMaskService = (IDescLayerMaskService) serviceManager.getService(IDescLayerMaskService.class)) == null) {
            return false;
        }
        return iDescLayerMaskService.LIZIZ(activity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0mPR] */
    public PocketVideoListFragmentPanel(PocketVideoPlayDetailPageFragment<K, VM> pocketFragment, FeedParam feedParam) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(pocketFragment, "pocketFragment");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.C2 = pocketFragment;
        this.T2 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33((PocketVideoListFragmentPanel) this, 245));
        this.V2 = new FeedPlayContextObserver(this) { // from class: X.0mPR
            public final /* synthetic */ PocketVideoListFragmentPanel<K, VM> a;

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.F0 | FeedPlayContextObserver.C0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            {
                this.a = this;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a.w(param.LJFF());
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(param, "param");
                PocketVideoListFragmentPanel<K, VM> pocketVideoListFragmentPanel = this.a;
                pocketVideoListFragmentPanel.v(pocketVideoListFragmentPanel.getCurrentAweme(), this.a.getEventType(), param.LJII(), param);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        FragmentActivity fragmentActivity;
        super.onViewCreated(view, bundle);
        getViewPager().LJFF(new ViewPager.SimpleOnPageChangeListener(this) { // from class: X.0u7q
            public final /* synthetic */ PocketVideoListFragmentPanel<K, VM> a;

            {
                this.a = this;
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 0) {
                    this.a.getViewPager().setDisableScroll(false);
                    this.a.getViewPager().setCanTouch(true);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                super.onPageSelected(i);
                PopupToast popupToast = this.a.H2;
                if (popupToast != null) {
                    popupToast.hidePopupToast();
                }
                C1691750u14 c1691750u14 = this.a.P2;
                if (c1691750u14 != null) {
                    c1691750u14.l = false;
                }
            }
        });
        FeedPlayerContext feedPlayerContext = feedPlayerContext();
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        feedPlayerContext.observer(fragment, this.V2);
        Activity activity = getActivity();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            this.P2 = (C1691750u14) ViewModelProviders.of(fragmentActivity).get(C1691750u14.class);
        }
    }

    public final void x(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        List<Aweme> items = getAdapter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        int iIndexOf = items.indexOf(aweme);
        if (iIndexOf < 0) {
            return;
        }
        if (z) {
            getAdapter().getItems().get(iIndexOf).setPlaySlideMethod("click_panel");
            MobTracker mobTracker = MobTracker.INSTANCE;
            String eventType = getEventType();
            if (eventType == null) {
                eventType = "";
            }
            mobTracker.getClass();
            MobTracker.LIZJ(eventType, "play_video_method", "click_panel");
        }
        getViewPager().setCurrentItem(iIndexOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.String r11, int r12, com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel.v(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int, com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam):void");
    }

    @Override // X.InterfaceC1362450lRw
    public void VN(View view, Aweme item, String label, Map<String, ? extends Object> map, Aweme aweme) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(label, "label");
        x(item, true);
    }
}
