package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AnonymousClass0857;
import X.C090Q;
import X.C094Z;
import X.C1025120cfr;
import X.C1229410hzM;
import X.C1229440hzP;
import X.C1296900jkD;
import X.C1296910jkE;
import X.C1320800kMl;
import X.C1400170mQm;
import X.C14BS;
import X.C1693090u3E;
import X.C1694890u68;
import X.C1697090u9g;
import X.C1697760uAl;
import X.C1699130uCy;
import X.C1699230uD8;
import X.C16EO;
import X.C1700060uET;
import X.C19273410Lp;
import X.C193I;
import X.C1IUN;
import X.InterfaceC1659530tB6;
import Y.ACListenerS63S0100000_26;
import Y.AObjectS166S0100000_29;
import Y.AObserverS238S0100000_4;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.experiment.CompilationPlayFinishExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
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
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMixPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.CompilationPlayFinishSettings;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.experiment.MixOneKeyAddOnPanelExperiment;
import com.ss.android.ugc.aweme.mix.service.IMixInternalService;
import com.ss.android.ugc.aweme.payment.trackevent.IsTrailer;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedBottomMixPresenter extends FeedBottomBasePresenter implements ByteXGenericLifecycleObserver {
    public static final ArrayList<String> I;
    public C1700060uET B;
    public long C;
    public int D;
    public int E;
    public float F;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f10023t;
    public DuxImageView u;
    public TextView v;
    public DuxTextView w;
    public LinearLayout x;
    public DuxImageView y;
    public int z = -1;
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 273));
    public final C1400170mQm G = new FeedPlayContextObserver() { // from class: X.0mQm
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.C0 | FeedPlayContextObserver.F0;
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
        public final void j9(FeedFirstFrameParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            FeedBottomMixPresenter feedBottomMixPresenter = this.a;
            feedBottomMixPresenter.E = 0;
            feedBottomMixPresenter.F = 0.0f;
            feedBottomMixPresenter.D = 0;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void ip(FeedPlayCompletedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (!C21629519e6.LJJJIL(this.a.LJJIJLIJ())) {
                this.a.E++;
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam param) {
            String aid;
            int duration;
            Video video;
            Intrinsics.checkNotNullParameter(param, "param");
            if (!C21629519e6.LJJJIL(this.a.LJJIJLIJ())) {
                String strLIZJ = param.LIZJ();
                Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(strLIZJ, aid)) {
                    float f = 100;
                    this.a.F = param.LJFF() / f;
                    Aweme awemeLJJIJLIJ2 = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null && (video = awemeLJJIJLIJ2.getVideo()) != null) {
                        duration = video.getDuration();
                    } else {
                        duration = 0;
                    }
                    if (duration < ((C1400180mQn) CompilationPlayFinishSettings.LIZIZ.getValue()).LIZIZ() * 1000 || param.LIZLLL() - ((param.LIZLLL() * param.LJFF()) / f) > ((C1400180mQn) r5.getValue()).LIZJ() * 1000) {
                        return;
                    }
                    this.a.LJJLL();
                }
            }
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
    public final AObjectS166S0100000_29 H = new AObjectS166S0100000_29(this, 134);

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJJJLL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final String LJJJJLI() {
        return BottomBarName.COMPILATION_DETAIL.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIJJI() {
        LJJLIIIJJIZ(16.0f, 16.0f);
    }

    static {
        new Object() { // from class: X.0uDe
        };
        I = new ArrayList<>();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        if (this.C != 0 && Intrinsics.areEqual(this.h, "homepage_hot")) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.C;
            String nameValue = BottomBarName.COMPILATION_DETAIL.getNameValue();
            if (jCurrentTimeMillis < PageSessionHandleDelay.DEFAULT) {
                C1229440hzP.LIZ(LJJIJLIJ(), nameValue);
            }
        }
        this.C = 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        if (CompilationPlayFinishExperiment.LIZ()) {
            String eventType = LJJIZ().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (C1699130uCy.LJJI(eventType)) {
                getQuery().LJJ(new ALambdaS860S0100000_29(this, 330));
            }
        }
    }

    public final void LJJLL() {
        if (!getView().isShown()) {
            return;
        }
        if (CompilationPlayFinishExperiment.LIZIZ()) {
            LJJLJLI();
            return;
        }
        if (!CompilationPlayFinishExperiment.LIZ()) {
            return;
        }
        DuxTextView duxTextView = this.w;
        if (duxTextView != null && duxTextView.getVisibility() == 0) {
            return;
        }
        LJJLJ(true);
        LJJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        ComponentActivity componentActivity;
        Fragment fragment;
        Lifecycle lifecycle;
        LJJJZ();
        Context context = getQContext().context();
        if (context instanceof AppCompatActivity) {
            componentActivity = (ComponentActivity) context;
        } else {
            componentActivity = null;
        }
        LifecycleOwner lifecycleOwnerLIZIZ = AnonymousClass0857.LIZIZ(componentActivity, LJJIZ());
        if (lifecycleOwnerLIZIZ != null && (lifecycle = lifecycleOwnerLIZIZ.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        if (CompilationPlayFinishExperiment.LIZ()) {
            String eventType = LJJIZ().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (C1699130uCy.LJJI(eventType)) {
                if (ViewLeakFixV3.LIZ()) {
                    fragment = LJJIZ().feedItemFragment;
                } else {
                    fragment = LJJIZ().fragment;
                }
                if (fragment != null) {
                    getQuery().LJJ(new ALambdaS554S0200000_29(this, fragment, 35));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
        String strLJJJJLI;
        FragmentActivity fragmentActivity;
        LiveData liveData;
        QLiveData<String> qLiveData;
        MixStruct mixInfo;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (mixInfo = awemeLJJIJLIJ.getMixInfo()) != null && C1699130uCy.LJIIL(mixInfo)) {
            strLJJJJLI = "video_playlist";
        } else {
            strLJJJJLI = LJJJJLI();
        }
        C1700060uET c1700060uET = this.B;
        if (c1700060uET != null && (qLiveData = c1700060uET.a) != null) {
            qLiveData.postValue(strLJJJJLI);
        }
        if (FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(strLJJJJLI)) {
            Context context = getQContext().context();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            DetailPagePanelViewModel detailPagePanelViewModelLIZIZ = C1229410hzM.LIZIZ(fragmentActivity);
            if (detailPagePanelViewModelLIZIZ != null && (liveData = (LiveData) detailPagePanelViewModelLIZIZ.C.getValue()) != null) {
                liveData.postValue(strLJJJJLI);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIJ() {
        String strLJJJJLI;
        String aid;
        Long l;
        AwemeRawAd awemeRawAdLIZIZ;
        MixStruct mixInfo;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (mixInfo = awemeLJJIJLIJ.getMixInfo()) != null && C1699130uCy.LJIIL(mixInfo)) {
            strLJJJJLI = "video_playlist";
        } else {
            strLJJJJLI = LJJJJLI();
        }
        String str = this.h;
        if (str == null) {
            str = "";
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        Context context = null;
        if (awemeLJJIJLIJ3 != null) {
            l = awemeLJJIJLIJ3.authorUserId;
        } else {
            l = null;
        }
        C1320800kMl.LIZJ(str, strLJJJJLI, aid, String.valueOf(l), null, new ALambdaS917S0100000_33(this, 292));
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ4)) != null && awemeRawAdLIZIZ.isPlaylet()) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            QContext qContext = getQContext();
            if (qContext != null) {
                context = qContext.context();
            }
            iFeedRawAdLogServiceLJLLI.LJJLI(context, LJJIJLIJ(), "click", "bar", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIJILLIZJL() {
        String strLJJJJLI;
        String aid;
        Long l;
        MixStruct mixInfo;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (mixInfo = awemeLJJIJLIJ.getMixInfo()) != null && C1699130uCy.LJIIL(mixInfo)) {
            strLJJJJLI = "video_playlist";
        } else {
            strLJJJJLI = LJJJJLI();
        }
        String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(R.id.z0q).LJJIJIL());
        String strLJJIIZ = C16EO.LJJIIZ(this.i, LJJIJLIJ());
        String str = "";
        if (strLJJIIZ == null) {
            strLJJIIZ = "";
        }
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            l = awemeLJJIJLIJ3.authorUserId;
        } else {
            l = null;
        }
        C1320800kMl.LJ(str, strLJJJJLI, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, new ALambdaS917S0100000_33(this, 293));
    }

    public final void LJJLJLI() {
        Long lValueOf;
        DuxTextView duxTextView;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo2;
        MixStatisStruct mixStatisStruct2;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Long lValueOf2 = null;
        if (awemeLJJIJLIJ != null && (mixInfo2 = awemeLJJIJLIJ.getMixInfo()) != null && (mixStatisStruct2 = mixInfo2.statis) != null) {
            lValueOf = Long.valueOf(mixStatisStruct2.currentEpisode);
        } else {
            lValueOf = null;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (mixInfo = awemeLJJIJLIJ2.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            lValueOf2 = Long.valueOf(mixStatisStruct.updatedToEpisode);
        }
        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return;
        }
        final Keva repo = Keva.getRepo("mix_next_episode");
        if (!repo.getBoolean("popup_tip", false) && (duxTextView = this.w) != null) {
            TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.0hg2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeedBottomMixPresenter feedBottomMixPresenter = this.a;
                    DuxTextView duxTextView2 = feedBottomMixPresenter.w;
                    if (duxTextView2 != null) {
                        Keva keva = repo;
                        DuxPopover.Builder builder = new DuxPopover.Builder(feedBottomMixPresenter.getQContext().activity());
                        builder.setAutoDismissDelayMillis(5000L);
                        builder.setBubbleText("点击观看下集内容");
                        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                        builder.LJIJ = -1;
                        builder.setArrowOffset(TypedValue.applyDimension(1, 1000, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        DuxPopover duxPopoverBuild = builder.build();
                        float measuredWidth = duxPopoverBuild.getMeasuredWidth() - (duxTextView2.getWidth() / 2);
                        int i = DuxPopoverLayout.C;
                        duxPopoverBuild.setXOffset(-((int) ((measuredWidth - DuxPopoverLayout.E) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
                        duxPopoverBuild.show(duxTextView2, 48, false);
                        keva.storeBoolean("popup_tip", true);
                    }
                }
            });
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        String str;
        String str2;
        String str3;
        MixStruct mixInfo;
        String aid;
        MixStruct mixInfo2;
        MixStruct mixInfo3;
        String aid2;
        MixStruct mixInfo4;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str4 = null;
        if (awemeLJJIJLIJ != null && (mixInfo4 = awemeLJJIJLIJ.getMixInfo()) != null) {
            str = mixInfo4.mixId;
        } else {
            str = null;
        }
        C1699230uD8 c1699230uD8LIZ = C1296900jkD.LIZ(str, "mix_video_play");
        c1699230uD8LIZ.LJIIIIZZ();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (aid2 = awemeLJJIJLIJ2.getAid()) != null && !Intrinsics.areEqual(c1699230uD8LIZ, C1296900jkD.LIZJ) && c1699230uD8LIZ.LJIIIZ()) {
            c1699230uD8LIZ.LIZ = aid2;
        }
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (mixInfo3 = awemeLJJIJLIJ3.getMixInfo()) != null) {
            str2 = mixInfo3.mixId;
        } else {
            str2 = null;
        }
        c1699230uD8LIZ.LJI(str2);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (mixInfo2 = awemeLJJIJLIJ4.getMixInfo()) != null) {
            str3 = mixInfo2.mixId;
        } else {
            str3 = null;
        }
        C1296910jkE c1296910jkELIZIZ = C1296900jkD.LIZIZ(str3, "mix_video_play");
        c1296910jkELIZIZ.LIZIZ();
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null && (aid = awemeLJJIJLIJ5.getAid()) != null && !Intrinsics.areEqual(c1296910jkELIZIZ, C1296900jkD.LIZLLL) && c1296910jkELIZIZ.LIZLLL > 0) {
            c1296910jkELIZIZ.LIZ = aid;
        }
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null && (mixInfo = awemeLJJIJLIJ6.getMixInfo()) != null) {
            str4 = mixInfo.mixId;
        }
        c1296910jkELIZIZ.LIZ(str4);
    }

    public final void LJJLIL() {
        String str;
        String aid;
        String authorUid;
        String mixId;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        String string;
        int i = this.z;
        if (i != 0) {
            if (i != 1) {
                return;
            } else {
                str = "last_video";
            }
        } else {
            str = "next_video";
        }
        String str2 = this.h;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", str2);
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = "";
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        if (awemeLJJIJLIJ == null || (authorUid = awemeLJJIJLIJ.getAuthorUid()) == null) {
            authorUid = "";
        }
        pairArr[2] = TuplesKt.to("author_id", authorUid);
        if (awemeLJJIJLIJ == null || (mixId = awemeLJJIJLIJ.getMixId()) == null) {
            mixId = "";
        }
        pairArr[3] = TuplesKt.to("compilation_id", mixId);
        if (awemeLJJIJLIJ != null && (mixInfo = awemeLJJIJLIJ.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str3 = string;
        }
        pairArr[4] = TuplesKt.to("compilation_order", str3);
        pairArr[5] = TuplesKt.to("button_type", str);
        HashMap<? extends String, ? extends String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(mapHashMapOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_next_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnMob", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnMob", "mobNextShow", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() throws JSONException {
        int i;
        String str;
        String str2;
        String authorUid;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ;
        String strValueOf;
        String strValueOf2;
        Long lValueOf;
        Long lValueOf2;
        long j;
        MixStruct mixInfo;
        Integer numValueOf;
        String aid2;
        MixStruct mixInfo2;
        MixStruct mixInfo3;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (mixInfo3 = awemeLJJIJLIJ.getMixInfo()) != null) {
            i = mixInfo3.mixPicType;
        } else {
            i = 0;
        }
        if (i != 1) {
            if (i != 2) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = "picture";
            }
        } else {
            str = "video_pic_mix";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        Context context = null;
        if (awemeLJJIJLIJ2 != null && (mixInfo2 = awemeLJJIJLIJ2.getMixInfo()) != null) {
            str2 = mixInfo2.mixId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", str2);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            authorUid = awemeLJJIJLIJ3.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null) {
            aid = awemeLJJIJLIJ4.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("mix_pic_type", str);
        MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, LJJIJLIJ(), null, 2);
        eventMapBuilderNewBuilder.appendParam("enter_method", UGCMonitor.TYPE_VIDEO);
        String strValueOf3 = "";
        if (Intrinsics.areEqual(LJJIZ().getEventType(), "general_search")) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_id", C1IUN.LIZJ.getSearchId(""));
            Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null) {
                aid2 = awemeLJJIJLIJ5.getAid();
            } else {
                aid2 = null;
            }
            jSONObject.put("search_result_id", aid2);
            eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null && (mixInfo = awemeLJJIJLIJ6.getMixInfo()) != null) {
            if (C1694890u68.LIZJ(mixInfo)) {
                eventMapBuilderNewBuilder.appendParam("compilation_name", mixInfo.mixName);
                Aweme awemeLJJIJLIJ7 = LJJIJLIJ();
                if (awemeLJJIJLIJ7 != null) {
                    numValueOf = Integer.valueOf(awemeLJJIJLIJ7.getSeriesPaidStatus());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("payment_status", numValueOf);
                eventMapBuilderNewBuilder.appendParam("mix_id", mixInfo.mixId);
                eventMapBuilderNewBuilder.appendParam("mix_name", mixInfo.mixName);
                eventMapBuilderNewBuilder.appendParam("mix_category", "compilation");
            }
            eventMapBuilderNewBuilder.appendParam("is_contain_vipvideo", C1699130uCy.LJFF(mixInfo) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("is_playlet_compilation", C1699130uCy.LJIJ(mixInfo) ? 1 : 0);
        }
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        Aweme awemeLJJIJLIJ8 = LJJIJLIJ();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        iAdAppendLogServiceLJIIIIZZ.LJI(awemeLJJIJLIJ8, eventMapBuilderNewBuilder);
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (c1697760uAl.LJIIL(LJJIJLIJ())) {
            String value = IsTrailer.NO.getValue();
            if (!c1697760uAl.LJI(LJJIJLIJ()) || c1697760uAl.LJIILLIIL(LJJIJLIJ())) {
                strValueOf = "";
                strValueOf2 = "";
            } else {
                value = IsTrailer.YES.getValue();
                PreviewConfig previewConfigLIZIZ = C1693090u3E.LIZIZ(LJJIJLIJ());
                if (previewConfigLIZIZ != null) {
                    lValueOf = Long.valueOf(previewConfigLIZIZ.startTime / 1000);
                } else {
                    lValueOf = null;
                }
                strValueOf3 = String.valueOf(lValueOf);
                PreviewConfig previewConfigLIZIZ2 = C1693090u3E.LIZIZ(LJJIJLIJ());
                if (previewConfigLIZIZ2 != null) {
                    lValueOf2 = Long.valueOf(previewConfigLIZIZ2.endTime / 1000);
                } else {
                    lValueOf2 = null;
                }
                strValueOf2 = String.valueOf(lValueOf2);
                PreviewConfig previewConfigLIZIZ3 = C1693090u3E.LIZIZ(LJJIJLIJ());
                long j2 = 0;
                if (previewConfigLIZIZ3 != null) {
                    j = previewConfigLIZIZ3.endTime;
                } else {
                    j = 0;
                }
                PreviewConfig previewConfigLIZIZ4 = C1693090u3E.LIZIZ(LJJIJLIJ());
                if (previewConfigLIZIZ4 != null) {
                    j2 = previewConfigLIZIZ4.startTime;
                }
                strValueOf = String.valueOf((j - j2) / 1000);
            }
            eventMapBuilderNewBuilder.appendParam("is_trailer", value);
            eventMapBuilderNewBuilder.appendParam("try_starttime", strValueOf3);
            eventMapBuilderNewBuilder.appendParam("try_endtime", strValueOf2);
            eventMapBuilderNewBuilder.appendParam("trytime", strValueOf);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Map<String, String> mapLJII = C1697090u9g.LJII(LJJIZ().getEventType(), "show_compilation_entrance", MapsKt__MapsKt.emptyMap(), LJJIJLIJ(), null, Boolean.FALSE);
        if (mapLJII != null) {
            mapBuilder.putAll(mapLJII);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_compilation_entrance", mapBuilder, "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMixPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMixPresenter", "mobShowRealImpl", "()V", "0");
        Aweme awemeLJJIJLIJ9 = LJJIJLIJ();
        if (awemeLJJIJLIJ9 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ9)) != null && awemeRawAdLIZIZ.isPlaylet()) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            QContext qContext = getQContext();
            if (qContext != null) {
                context = qContext.context();
            }
            iFeedRawAdLogServiceLJLLI.LJJLI(context, LJJIJLIJ(), "othershow", "bar", null);
        }
        LJJLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        C1700060uET c1700060uET;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C1700060uET c1700060uET2;
        QLiveData<C090Q> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            c1700060uET = (C1700060uET) ViewModelProviders.of(activity).get(C1700060uET.class);
        } else {
            c1700060uET = null;
        }
        this.B = c1700060uET;
        if (MixOneKeyAddOnPanelExperiment.LIZ() && (c1700060uET2 = this.B) != null && (qLiveData = c1700060uET2.c) != null) {
            qLiveData.observe(fragment, new AObserverS238S0100000_4(this, 47));
        }
        if (CompilationPlayFinishExperiment.LIZ()) {
            String eventType = LJJIZ().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (C1699130uCy.LJJI(eventType) && (interfaceC1659530tB6 = LJJIZ().mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.observer(fragment, this.G);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIIJ(View view) {
        String str;
        MixStruct mixInfo;
        String str2;
        int i;
        QLiveData qLiveData;
        MixStruct mixInfo2;
        MixStruct mixInfo3;
        MixStruct mixInfo4;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String aid = null;
        if (awemeLJJIJLIJ != null && (mixInfo4 = awemeLJJIJLIJ.getMixInfo()) != null) {
            str = mixInfo4.mixId;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        FlsUIService flsUIServiceLIZ = C14BS.LIZIZ.LIZ();
        Fragment fragment = LJJIZ().fragment;
        C19273410Lp c19273410Lp = new C19273410Lp();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            mixInfo = awemeLJJIJLIJ2.getMixInfo();
        } else {
            mixInfo = null;
        }
        c19273410Lp.LIZ = mixInfo;
        if (flsUIServiceLIZ.LJ(fragment, c19273410Lp)) {
            return;
        }
        float f = this.E + this.F;
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        String str3 = this.h;
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (mixInfo3 = awemeLJJIJLIJ4.getMixInfo()) != null) {
            str2 = mixInfo3.mixId;
        } else {
            str2 = null;
        }
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null) {
            aid = awemeLJJIJLIJ5.getAid();
        }
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null && (mixInfo2 = awemeLJJIJLIJ6.getMixInfo()) != null) {
            i = mixInfo2.mixType;
        } else {
            i = -1;
        }
        Integer numValueOf = Integer.valueOf(i);
        String str4 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        MixEventExportExtensionKt.LIZJ(awemeLJJIJLIJ3, numValueOf, str3, str2, aid, str4);
        this.C = System.currentTimeMillis();
        LJJLIIIJLLLLLLLZ();
        Mix2BtnViewModel mix2BtnViewModel = (Mix2BtnViewModel) this.A.getValue();
        if (mix2BtnViewModel != null && (qLiveData = (QLiveData) mix2BtnViewModel.a.getValue()) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
    }

    public final void LJJLIIJ(String clickType) {
        String aid;
        String mixId;
        String authorUid;
        String string;
        String authorUid2;
        Aweme fromAweme;
        String aid2;
        Aweme fromAweme2;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        float f = this.E + this.F;
        String str = this.h;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", str);
        pairArr[1] = TuplesKt.to("click_type", clickType);
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = "";
        }
        pairArr[2] = TuplesKt.to("group_id", aid);
        if (awemeLJJIJLIJ == null || (mixId = awemeLJJIJLIJ.getMixId()) == null) {
            mixId = "";
        }
        pairArr[3] = TuplesKt.to("compilation_id", mixId);
        if (awemeLJJIJLIJ == null || (authorUid = awemeLJJIJLIJ.getAuthorUid()) == null) {
            authorUid = "";
        }
        pairArr[4] = TuplesKt.to("author_id", authorUid);
        if (awemeLJJIJLIJ == null || (mixInfo = awemeLJJIJLIJ.getMixInfo()) == null || (mixStatisStruct = mixInfo.statis) == null || (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
            string = "";
        }
        pairArr[5] = TuplesKt.to("compilation_order", string);
        HashMap<? extends String, ? extends String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        mapHashMapOf.put("click_moment", str3);
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.getFromAweme() != null) {
            mapHashMapOf.put("compilation_play_scene", "compilation_play_out");
            if (awemeLJJIJLIJ == null || (((fromAweme2 = awemeLJJIJLIJ.getFromAweme()) == null || (authorUid2 = fromAweme2.getAuthorUid()) == null) && (authorUid2 = awemeLJJIJLIJ.getAuthorUid()) == null)) {
                authorUid2 = "";
            }
            mapHashMapOf.put("feed_author_id", authorUid2);
            if (awemeLJJIJLIJ != null && (((fromAweme = awemeLJJIJLIJ.getFromAweme()) != null && (aid2 = fromAweme.getAid()) != null) || (aid2 = awemeLJJIJLIJ.getAid()) != null)) {
                str2 = aid2;
            }
            mapHashMapOf.put("feed_group_id", str2);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(mapHashMapOf);
        MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, awemeLJJIJLIJ, null, 2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_next_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnMob", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnMob", "mobNextClick", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [android.animation.ObjectAnimator[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.animation.ObjectAnimator] */
    public final void LJJLJ(boolean z) {
        Long lValueOf;
        Long lValueOf2;
        ViewGroup.LayoutParams layoutParams;
        ObjectAnimator objectAnimatorOfFloat;
        String aid;
        RelativeLayout.LayoutParams layoutParams2;
        RelativeLayout.LayoutParams layoutParams3;
        LinearLayout linearLayout;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo2;
        MixStatisStruct mixStatisStruct2;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        AttributeSet attributeSetOfFloat = null;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (awemeLJJIJLIJ != null && (mixInfo2 = awemeLJJIJLIJ.getMixInfo()) != null && (mixStatisStruct2 = mixInfo2.statis) != null) {
            lValueOf = Long.valueOf(mixStatisStruct2.currentEpisode);
        } else {
            lValueOf = null;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (mixInfo = awemeLJJIJLIJ2.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            lValueOf2 = Long.valueOf(mixStatisStruct.updatedToEpisode);
        } else {
            lValueOf2 = null;
        }
        int i = 0;
        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
            this.z = 1;
            DuxImageView duxImageView = this.y;
            if (duxImageView != null) {
                LinearLayout linearLayout2 = this.s;
                if (linearLayout2 != null && linearLayout2.indexOfChild(duxImageView) != -1 && (linearLayout = this.s) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, duxImageView);
                }
                this.y = null;
            }
            LinearLayout linearLayout3 = this.s;
            if (linearLayout3 != null) {
                layoutParams4 = linearLayout3.getLayoutParams();
            }
            if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                layoutParams3.addRule(0, R.id.f_a);
            }
            TextView textView = this.v;
            if (textView == null || textView.getVisibility() != 0) {
                LJJLIL();
            }
            DuxImageView duxImageView2 = this.u;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(0);
            }
            TextView textView2 = this.v;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            DuxTextView duxTextView = this.w;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            DmtTextView dmtTextView = this.f10023t;
            if (dmtTextView != null) {
                dmtTextView.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
            }
            LinearLayout linearLayout4 = this.x;
            if (linearLayout4 != null) {
                ViewExtensionsKt.makeGone(linearLayout4);
            }
            TextView textView3 = this.v;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f111b11);
            }
            TextView textView4 = this.v;
            if (textView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS63S0100000_26(this, 21));
                return;
            }
            return;
        }
        this.z = 0;
        if (this.y == null) {
            DuxImageView duxImageView3 = new DuxImageView(getQContext().context(), attributeSetOfFloat, 6, i);
            duxImageView3.setImageResource(R.drawable.__res_0x7f0813e6);
            float f = 20;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView3, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            LinearLayout linearLayout5 = this.s;
            if (linearLayout5 != null) {
                linearLayout5.addView(duxImageView3);
            }
            this.y = duxImageView3;
        }
        View viewLJJIJL = getQuery().LJIIJ(R.id.r_a_res_0x7f0a78d4).LJJIJL();
        if (viewLJJIJL != null) {
            layoutParams = viewLJJIJL.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.addRule(0, R.id.el9);
        }
        DuxImageView duxImageView4 = this.u;
        if (duxImageView4 != null) {
            duxImageView4.setVisibility(8);
        }
        TextView textView5 = this.v;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        LinearLayout linearLayout6 = this.x;
        if (linearLayout6 != null) {
            ViewExtensionsKt.makeGone(linearLayout6);
        }
        DuxTextView duxTextView2 = this.w;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        DuxTextView duxTextView3 = this.w;
        if (duxTextView3 != null) {
            duxTextView3.setText(R.string.__res_0x7f111b16);
        }
        DmtTextView dmtTextView2 = this.f10023t;
        if (dmtTextView2 != null) {
            dmtTextView2.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (aid = awemeLJJIJLIJ3.getAid()) != null) {
            I.add(aid);
        }
        if (!z) {
            return;
        }
        DuxImageView duxImageView5 = this.y;
        if (duxImageView5 != null) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView5, "alpha", 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = null;
        }
        DuxTextView duxTextView4 = this.w;
        if (duxTextView4 != null) {
            attributeSetOfFloat = ObjectAnimator.ofFloat(duxTextView4, "alpha", 0.0f, 1.0f);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.playTogether(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat, attributeSetOfFloat}));
        animatorSet.start();
        LJJLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        String str;
        boolean z;
        Aweme awemeLJJIJLIJ;
        Aweme awemeLJJIJLIJ2;
        RelativeLayout.LayoutParams layoutParams;
        LinearLayout linearLayout;
        String aid;
        MixStruct mixInfo;
        if (LJJIJLIJ() == null) {
            return;
        }
        LJJJIL(getView(), qModel);
        getQuery().LJIL(R.id.kj8, AFLambdaS356S0000000_4.get$arr$(312));
        getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f111b14);
        getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id.z0q).LJJIJLIJ(0);
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.z0q);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 == null || (mixInfo = awemeLJJIJLIJ3.getMixInfo()) == null || (str = mixInfo.mixName) == null) {
            str = "";
        }
        asyncQueryLJIIJ.LJJIII(str);
        this.s = (LinearLayout) getQuery().LJIIJ(R.id.q1z).LJJIJL();
        this.u = (DuxImageView) getQuery().LJIIJ(R.id.z0k).LJJIJL();
        this.f10023t = (DmtTextView) getQuery().LJIIJ(R.id.z0q).LJJIJL();
        this.v = (TextView) getQuery().LJIIJ(R.id.f_a).LJJIJL();
        this.w = (DuxTextView) getQuery().LJIIJ(R.id.el9).LJJIJL();
        this.x = (LinearLayout) getQuery().LJIIJ(R.id.etz).LJJIJL();
        DuxTextView duxTextView = this.w;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS63S0100000_26(this, 20));
        }
        getQuery().LJJ(new ALambdaS835S0100000_4(this, 274));
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (aid = awemeLJJIJLIJ4.getAid()) != null && !I.contains(aid)) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        if ((!z || CompilationPlayFinishExperiment.LIZIZ()) && (awemeLJJIJLIJ = LJJIJLIJ()) != null && !C1699130uCy.LJIIJJI(awemeLJJIJLIJ) && (awemeLJJIJLIJ2 = LJJIJLIJ()) != null && !awemeLJJIJLIJ2.hasPromotion()) {
            LJJLJ(false);
        } else {
            this.z = -1;
            DuxImageView duxImageView = this.y;
            if (duxImageView != null) {
                LinearLayout linearLayout2 = this.s;
                if (linearLayout2 != null && linearLayout2.indexOfChild(duxImageView) != -1 && (linearLayout = this.s) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, duxImageView);
                }
                this.y = null;
            }
            DuxImageView duxImageView2 = this.u;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(0);
            }
            TextView textView = this.v;
            if (textView != null) {
                textView.setVisibility(8);
            }
            DuxTextView duxTextView2 = this.w;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            DmtTextView dmtTextView = this.f10023t;
            if (dmtTextView != null) {
                dmtTextView.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
            }
        }
        if (LJJIZ().feedItemFragment.getActivity() != null) {
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).J5.postValue(Boolean.TRUE);
        }
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null) {
            IMixInternalService iMixInternalService = C1699130uCy.LIZ;
            MixStruct mixInfo2 = awemeLJJIJLIJ5.getMixInfo();
            if (mixInfo2 != null && C1699130uCy.LIZLLL(mixInfo2) && AccountProxyService.userService().isMe(awemeLJJIJLIJ5.getAuthorUid())) {
                LinearLayout linearLayout3 = this.s;
                if (linearLayout3 != null) {
                    layoutParams2 = linearLayout3.getLayoutParams();
                }
                if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.addRule(0, R.id.etz);
                }
                LinearLayout linearLayout4 = this.x;
                if (linearLayout4 != null) {
                    ViewExtensionsKt.LJIIIIZZ(linearLayout4);
                }
            } else {
                LinearLayout linearLayout5 = this.x;
                if (linearLayout5 != null) {
                    ViewExtensionsKt.makeGone(linearLayout5);
                }
            }
        }
        C094Z.LIZLLL((TextView) getQuery().LJIIJ(R.id.kk0).LJJIJL(), 13.0f, 1.15f, 1.3f);
        C094Z.LIZLLL(this.f10023t, 13.0f, 1.15f, 1.3f);
        C094Z.LIZLLL(this.v, 13.0f, 1.15f, 1.3f);
        C094Z.LIZLLL(this.w, 12.0f, 1.17f, 1.25f);
    }

    public static void LJJLIIIJLJLI(EventMapBuilder eventMapBuilder, Aweme aweme) {
        JSONObject logExtraJSONObject;
        String strOptString;
        String strOptString2;
        String str;
        if (aweme != null && aweme.isAd() && C193I.LJIIIIZZ(aweme)) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            String strOptString3 = null;
            if (awemeRawAdLIZIZ != null) {
                logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject();
            } else {
                logExtraJSONObject = null;
            }
            if (logExtraJSONObject != null) {
                strOptString = logExtraJSONObject.optString("compilation_id", "");
            } else {
                strOptString = null;
            }
            eventMapBuilder.appendParam("mix_id", strOptString);
            if (logExtraJSONObject != null) {
                strOptString2 = logExtraJSONObject.optString("playlet_id", "");
            } else {
                strOptString2 = null;
            }
            eventMapBuilder.appendParam("series_id", strOptString2);
            if (logExtraJSONObject != null) {
                strOptString3 = logExtraJSONObject.optString("author_ies_user_id", "");
            }
            eventMapBuilder.appendParam("author_ies_user_id", strOptString3);
            if (AwemeAdRankUtilsKt.LIZ(aweme)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilder.appendParam("is_soft_ad", str);
        }
    }
}
