package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution;

import X.C03B7;
import X.C1319110kK2;
import X.C1690660tzJ;
import X.C16EO;
import X.C20118413gx;
import X.C2053207uJ;
import X.C2053307uK;
import X.C840650Wrc;
import X.InterfaceC1067450dm8;
import X.InterfaceC1659530tB6;
import X.InterfaceC2285111EPq;
import Y.AObjectS177S0100000_40;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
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
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedManualResolutionComponent extends AbsFeedComponent implements InterfaceC1067450dm8, FeedPlayContextObserver {
    public DuxPopupNotice j;
    public IDuxToastOperation k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public long f9976m;
    public long n;
    public int o;
    public final int p;
    public final long q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ManualResolution f9977t;
    public ManualResolution u;
    public final AObjectS177S0100000_40 v;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedManualResolutionComponent";
    }

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.W0;
    }

    public final ManualResolution LJL() {
        ManualResolution manualResolutionLJ = this.a.feedPlayerContext().LIZ.LJ();
        if (manualResolutionLJ == null) {
            return ManualResolution.Manual_Auto;
        }
        return manualResolutionLJ;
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
    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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
    public final void ip(FeedPlayCompletedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
        this.o = 0;
        this.n = 0L;
        this.s = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedManualResolutionComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(423));
        this.p = ResolutionSelectExperiment.LIZ().LIZ();
        this.q = ResolutionSelectExperiment.LIZ().LIZIZ();
        this.v = new AObjectS177S0100000_40(this, 43);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        FragmentActivity fragmentActivity;
        C2053307uK c2053307uKLIZ;
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null && (c2053307uKLIZ = C2053207uJ.LIZ(fragmentActivity)) != null && (nextLiveData = c2053307uKLIZ.a) != null) {
            nextLiveData.observe(fragmentActivity, this.v);
        }
        if (this.r) {
            this.a.feedPlayerContext().observerForever(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        DuxBasicPanel duxBasicPanel = ((C840650Wrc) this.l.getValue()).LIZ;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        DuxPopupNotice duxPopupNotice = this.j;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        IDuxToastOperation iDuxToastOperation = this.k;
        if (iDuxToastOperation != null) {
            iDuxToastOperation.dismiss();
        }
        this.o = 0;
        this.n = 0L;
        this.s = false;
        this.f9977t = null;
        this.u = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        FragmentActivity fragmentActivity;
        C2053307uK c2053307uKLIZ;
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null && (c2053307uKLIZ = C2053207uJ.LIZ(fragmentActivity)) != null && (nextLiveData = c2053307uKLIZ.a) != null) {
            nextLiveData.removeObserver(this.v);
        }
        if (this.r) {
            this.a.feedPlayerContext().removeObserverForever(this);
        }
        DuxPopupNotice duxPopupNotice = this.j;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        IDuxToastOperation iDuxToastOperation = this.k;
        if (iDuxToastOperation != null) {
            iDuxToastOperation.dismiss();
        }
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ(TeaAgent.getServerDeviceId(), "device_id", false, "default");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        params.LIZJ(aid, "group_id", false, "default");
        params.LIZJ(C16EO.LJ(getCurrentAweme()), "vduration", false, "default");
        params.LIZJ(getEventType(), "enter_from", false, "default");
        params.LIZJ(0, "is_landscape_status", false, "default");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void nj(FeedPlayBufferingParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onBuffering(this, param);
        if (!this.s) {
            return;
        }
        if (param.LIZJ()) {
            this.f9976m = System.currentTimeMillis();
            return;
        }
        if (this.f9976m <= 0) {
            return;
        }
        long jCurrentTimeMillis = this.n + (System.currentTimeMillis() - this.f9976m);
        this.n = jCurrentTimeMillis;
        this.f9976m = 0L;
        int i = this.o + 1;
        this.o = i;
        if (i <= this.p || jCurrentTimeMillis <= this.q) {
            return;
        }
        if (this.j == null) {
            FragmentActivity activity = LJJLIIJ();
            ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(this, 114);
            ALambdaS871S0100000_40 aLambdaS871S0100000_402 = new ALambdaS871S0100000_40(this, 115);
            final ALambdaS871S0100000_40 aLambdaS871S0100000_403 = new ALambdaS871S0100000_40(this, 116);
            Intrinsics.checkNotNullParameter(activity, "activity");
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.19DN
            });
            builder.setDuration(PageSessionHandleDelay.DEFAULT);
            builder.setCloseLastNotice(true);
            builder.setLeftTitle(activity.getResources().getString(R.string.__res_0x7f1119cc));
            View view = new View(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(0, 0));
            builder.setLeftView(view);
            builder.setRightTextAttrs(new ALambdaS475S0200000_2((Activity) activity, (Activity) aLambdaS871S0100000_40, (Function0<Unit>) 26));
            builder.setRightIconAttrs(new ALambdaS474S0200000_1((Activity) activity, (Activity) aLambdaS871S0100000_402, (Function0<Unit>) 21));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.11He
                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    aLambdaS871S0100000_403.invoke();
                }
            });
            this.j = builder.build();
        }
        DuxPopupNotice duxPopupNotice = this.j;
        if (duxPopupNotice != null) {
            duxPopupNotice.show();
        }
        this.o = 0;
        this.n = 0L;
        this.s = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
    }

    public final void LJJZ(ManualResolution manualResolution, ManualResolution manualResolution2) {
        if (manualResolution2 == null) {
            return;
        }
        this.f9977t = manualResolution;
        this.u = manualResolution2;
        this.a.feedPlayerContext().LIZ.LJJIJIIJIL(manualResolution2);
        OVideoResolutionUtils.LJ(manualResolution2);
        ManualResolution manualResolution3 = this.f9977t;
        if (manualResolution3 != null) {
            if (manualResolution2 == ManualResolution.Manual_Auto) {
                LJLIL(manualResolution3, manualResolution2);
                return;
            }
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            String string = LJJLIIJ().getResources().getString(R.string.__res_0x7f111bfe);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{OVideoResolutionUtils.LIZJ(manualResolution2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.k = C1319110kK2.LIZ(fragmentActivityLJJLIIJ, str);
            ManualResolution clarityNow = LJL();
            Intrinsics.checkNotNullParameter(clarityNow, "clarityNow");
            C20118413gx.LJI(this, clarityNow, manualResolution2, 1);
        }
    }

    public final void LJLIL(ManualResolution manualResolution, ManualResolution manualResolution2) throws Resources.NotFoundException {
        String string;
        if (manualResolution2 == ManualResolution.Manual_Auto) {
            string = LJJLIIJ().getResources().getString(R.string.__res_0x7f1119cd);
        } else {
            String string2 = LJJLIIJ().getResources().getString(R.string.__res_0x7f111bfd);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = String.format(string2, Arrays.copyOf(new Object[]{OVideoResolutionUtils.LIZJ(manualResolution2)}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
        }
        Intrinsics.checkNotNull(string);
        this.k = C1319110kK2.LIZ(LJJLIIJ(), string);
        C20118413gx.LIZIZ(this, manualResolution, manualResolution2);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) throws Resources.NotFoundException {
        ManualResolution manualResolution2;
        if (manualResolution != null && manualResolution == this.u && (manualResolution2 = this.f9977t) != null) {
            this.o = 0;
            this.n = 0L;
            this.s = false;
            if (manualResolution != ManualResolution.Manual_Auto) {
                LJLIL(manualResolution2, manualResolution);
                this.s = true;
            }
            this.f9977t = null;
            this.u = null;
        }
    }
}
