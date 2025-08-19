package com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module;

import X.C1229440hzP;
import X.C1664670tJO;
import X.C1690660tzJ;
import X.C20273214Ed;
import X.C556270Ll0;
import X.InterfaceC1664700tJR;
import Y.ACListenerS19S0200000_6;
import Y.AObserverS270S0100000_40;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnEntryAnimation;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnExitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUiStyle;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.BtnActionInfo;
import com.ss.ugc.aweme.BtnContainerStyle;
import com.ss.ugc.aweme.BtnTriggerStrategy;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class FeedBottomBtnTemplatePresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int z = 0;
    public final IFeedBottomBtnAbility q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9806t;
    public int u;
    public int v;
    public final Function0<Unit> w;
    public long x;
    public C1664670tJO y;

    public void LJJJJZ(TriggerStrategy triggerStrategy, BtnShowResult result) {
        Intrinsics.checkNotNullParameter(triggerStrategy, "triggerStrategy");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    public void LJJJLIIL(boolean z2) {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public Map<String, String> provideShowTrackParams() {
        return IFeedBottomBtnPresenter.DefaultImpls.provideShowTrackParams(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJIJL() {
        C1664670tJO c1664670tJO = this.y;
        if (c1664670tJO != null) {
            c1664670tJO.LIZ();
            c1664670tJO.LJI(null, false);
            this.y = null;
        }
        this.x = 0L;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        if (this.x != 0) {
            if (System.currentTimeMillis() - this.x < PageSessionHandleDelay.DEFAULT && Intrinsics.areEqual(this.h, "homepage_hot")) {
                C1229440hzP.LIZ(LJJIJLIJ(), "feed_button");
            }
            this.x = 0L;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJJ() {
        this.g = null;
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.14Eb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.q.LIZIZ();
            }
        });
        C1664670tJO c1664670tJO = this.y;
        if (c1664670tJO != null) {
            c1664670tJO.LIZ();
            c1664670tJO.LJI(null, false);
            this.y = null;
        }
        this.x = 0L;
    }

    public void LJJJJLL() {
        Integer numValueOf;
        BtnTriggerStrategy btnTriggerStrategy;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            return;
        }
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ = this.q.LIZ(awemeLJJIJLIJ);
        if (commonBtnBasicInfoStructLIZ != null && (btnTriggerStrategy = commonBtnBasicInfoStructLIZ.triggerStrategy) != null) {
            numValueOf = Integer.valueOf(btnTriggerStrategy.animation);
        } else {
            numValueOf = null;
        }
        int value = BtnEntryAnimation.DEFAULT.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            C556270Ll0.LIZIZ(this.r, getView());
        } else {
            int value2 = BtnEntryAnimation.NONE.getValue();
            if (numValueOf == null || numValueOf.intValue() == value2) {
                getView().setVisibility(0);
            } else {
                getView().setVisibility(0);
            }
        }
        View view = getView();
        final Function0<Unit> function0 = this.w;
        TimonTransmit.android_view_View_postDelayed(view, new Runnable(function0) { // from class: X.14Ec
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(function0, "function");
                this.a = function0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, 5000L);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Aweme awemeLJJIJLIJ;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        BtnTriggerStrategy btnTriggerStrategy;
        List<Integer> list;
        C1664670tJO c1664670tJO = this.y;
        if (c1664670tJO != null) {
            c1664670tJO.LIZ();
            c1664670tJO.LJI(null, false);
            this.y = null;
        }
        if (!this.f9806t && this.q.isActivated() && (awemeLJJIJLIJ = LJJIJLIJ()) != null && (commonBtnBasicInfoStructLIZ = this.q.LIZ(awemeLJJIJLIJ)) != null && (btnTriggerStrategy = commonBtnBasicInfoStructLIZ.triggerStrategy) != null && btnTriggerStrategy.stayTime > 0 && (list = btnTriggerStrategy.triggerActions) != null && list.contains(Integer.valueOf(TriggerStrategy.STAY_TIME.getValue()))) {
            C1664670tJO c1664670tJO2 = new C1664670tJO(TimeUnit.SECONDS.toMillis(btnTriggerStrategy.stayTime), new InterfaceC1664700tJR() { // from class: com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter$startStayTimer$1
                @Override // X.InterfaceC1664700tJR
                public final void LIZ() {
                }

                @Override // X.InterfaceC1664700tJR
                public final void onStart() {
                }

                @Override // X.InterfaceC1664700tJR
                public final void onFinish() {
                    FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = this.LIZ;
                    if (feedBottomBtnTemplatePresenter.f9806t) {
                        return;
                    }
                    feedBottomBtnTemplatePresenter.getQuery().LJJ(new ALambdaS871S0100000_40(this.LIZ, 104));
                }
            });
            c1664670tJO2.LJII();
            this.y = c1664670tJO2;
        }
        this.x = 0L;
        if (ViewLeakFixV3.LIZ()) {
            lifecycleOwner = LJJIZ().feedItemFragment;
        } else {
            Context context = getQContext().context();
            if (!(context instanceof AppCompatActivity)) {
                return;
            } else {
                lifecycleOwner = (ComponentActivity) context;
            }
        }
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJJJL(QModel qModel) {
        this.f9806t = false;
        this.u = 0;
        this.v = 0;
        this.x = 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void onHolderPauseP(C1690660tzJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onHolderPauseP(data);
        C1664670tJO c1664670tJO = this.y;
        if (c1664670tJO != null) {
            c1664670tJO.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void onHolderResumeP(C1690660tzJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onHolderResumeP(data);
        C1664670tJO c1664670tJO = this.y;
        if (c1664670tJO != null) {
            c1664670tJO.LJFF();
        }
    }

    public void LJJJZ(TriggerStrategy triggerStrategy) {
        Intrinsics.checkNotNullParameter(triggerStrategy, "triggerStrategy");
        this.q.showBtn(new ALambdaS513S0200000_40(this, triggerStrategy, 9));
    }

    public FeedBottomBtnTemplatePresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
        this.r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.w = new ALambdaS871S0100000_40(this, 102);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded() && fragment.getActivity() != null && isVideoItemParamInitialized()) {
            try {
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
                if (feedItemFragmentVM != null) {
                    feedItemFragmentVM.A4.observe(fragment, new AObserverS270S0100000_40(this, 1));
                    feedItemFragmentVM.C4.observe(fragment, new AObserverS270S0100000_40(this, 2));
                    feedItemFragmentVM.v2.observe(fragment, new AObserverS270S0100000_40(this, 3));
                    LJJIZ().mFeedContext.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.13uC
                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                        public final long getFeedPlayerContextFlags() {
                            return FeedPlayContextObserver.F0;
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
                        public final void yF(boolean z2) {
                            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z2);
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
                            CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
                            List<Integer> list;
                            Intrinsics.checkNotNullParameter(param, "param");
                            Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                            if (awemeLJJIJLIJ != null && Intrinsics.areEqual(param.getId(), awemeLJJIJLIJ.getAid())) {
                                FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = this.a;
                                if (!feedBottomBtnTemplatePresenter.f9806t && (commonBtnBasicInfoStructLIZ = feedBottomBtnTemplatePresenter.q.LIZ(awemeLJJIJLIJ)) != null) {
                                    FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter2 = this.a;
                                    BtnTriggerStrategy btnTriggerStrategy = commonBtnBasicInfoStructLIZ.triggerStrategy;
                                    if (btnTriggerStrategy != null && (list = btnTriggerStrategy.triggerActions) != null && list.contains(Integer.valueOf(TriggerStrategy.VIDEO_PLAY_COMPLETED.getValue()))) {
                                        feedBottomBtnTemplatePresenter2.LJJJZ(TriggerStrategy.VIDEO_PLAY_COMPLETED);
                                    }
                                }
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Xu(FeedPlayProgressParam param, String str, boolean z2) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }
                    });
                    feedItemFragmentVM.u1.observe(fragment, new AObserverS270S0100000_40(this, 4));
                    feedItemFragmentVM.f10067t.observe(fragment, new AObserverS270S0100000_40(this, 5));
                    feedItemFragmentVM.b.observe(fragment, new AObserverS270S0100000_40(this, 6));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bot1.fra1.tem.mod.fee264", "obsvm", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJIL(final View view, QModel qModel) {
        Aweme aweme;
        final CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(qModel instanceof VideoItemParams) || (aweme = ((VideoItemParams) qModel).getAweme()) == null || (commonBtnBasicInfoStructLIZ = this.q.LIZ(aweme)) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.14Ef
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<BtnUnit> list;
                Object obj;
                Object next;
                List<BtnUnit> list2;
                BtnUnit btnUnit;
                C14F2 c14f2LIZ;
                FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter = this.a;
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = commonBtnBasicInfoStructLIZ;
                View view2 = view;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView");
                FeedBottomBtnTemplateView feedBottomBtnTemplateView = (FeedBottomBtnTemplateView) view2;
                C1044620dBJ.LJJJLL(feedBottomBtnTemplatePresenter.getView(), feedBottomBtnTemplatePresenter.r);
                feedBottomBtnTemplatePresenter.getView().setAlpha(1.0f);
                int i = commonBtnBasicInfoStruct.btnUiStyle;
                if (i == BtnUiStyle.SINGLE.getValue()) {
                    List<BtnUnit> list3 = commonBtnBasicInfoStruct.buttons;
                    if (list3 != null && (btnUnit = (BtnUnit) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null && (c14f2LIZ = C20275414Ez.LIZ(btnUnit)) != null) {
                        feedBottomBtnTemplateView.LIZLLL(c14f2LIZ, new ACListenerS19S0200000_6(feedBottomBtnTemplatePresenter, c14f2LIZ, 86));
                        BtnContainerStyle btnContainerStyle = btnUnit.containerStyle;
                        if (btnContainerStyle != null && btnContainerStyle.gradientType == 1) {
                            feedBottomBtnTemplatePresenter.u = 1;
                        }
                    }
                } else if (i == BtnUiStyle.DOUBLE.getValue() && (list = commonBtnBasicInfoStruct.buttons) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        obj = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BtnUnit) next).position == 1) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    BtnUnit btnUnit2 = (BtnUnit) next;
                    if (btnUnit2 != null) {
                        BtnContainerStyle btnContainerStyle2 = btnUnit2.containerStyle;
                        if (btnContainerStyle2 != null && btnContainerStyle2.gradientType == 1) {
                            feedBottomBtnTemplatePresenter.u = 1;
                        }
                        C14F1 c14f1LIZ = C14F0.LIZ(btnUnit2);
                        if (c14f1LIZ != null && (list2 = commonBtnBasicInfoStruct.buttons) != null) {
                            Iterator<T> it2 = list2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next2 = it2.next();
                                if (((BtnUnit) next2).position == 2) {
                                    obj = next2;
                                    break;
                                }
                            }
                            BtnUnit btnUnit3 = (BtnUnit) obj;
                            if (btnUnit3 != null) {
                                BtnContainerStyle btnContainerStyle3 = btnUnit3.containerStyle;
                                if (btnContainerStyle3 != null && btnContainerStyle3.gradientType == 1) {
                                    feedBottomBtnTemplatePresenter.v = 1;
                                }
                                C14F1 c14f1LIZ2 = C14F0.LIZ(btnUnit3);
                                if (c14f1LIZ2 != null) {
                                    feedBottomBtnTemplateView.LIZJ(c14f1LIZ, new ACListenerS19S0200000_6(feedBottomBtnTemplatePresenter, c14f1LIZ, 87), c14f1LIZ2, new ACListenerS19S0200000_6(feedBottomBtnTemplatePresenter, c14f1LIZ2, 88));
                                }
                            }
                        }
                    }
                }
                if (commonBtnBasicInfoStructLIZ.triggerStrategy == null) {
                    this.a.LJJJZ(TriggerStrategy.DIRECT_SHOW);
                }
            }
        });
    }

    public void LJJJJLI(View view, C20273214Ed config) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.x = System.currentTimeMillis();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BtnActionInfo btnClickAction = config.LIZ;
        Intrinsics.checkNotNullParameter(btnClickAction, "btnClickAction");
        if (btnClickAction.clickAction == 0 && (str = btnClickAction.schema) != null) {
            SmartRouter.buildRoute(context, str).open();
        }
    }

    public final void LJJJLL(View view, BtnUnitType btnUnitType, C20273214Ed config, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btnUnitType, "btnUnitType");
        Intrinsics.checkNotNullParameter(config, "config");
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        LJJJJLI(view, config);
        boolean z2 = true;
        if (config.LIZ.behaviorType != 1) {
            z2 = false;
        }
        this.q.LIZJ(z2, btnUnitType, map);
        if (config.LIZIZ == BtnExitType.DEFAULT_EXIT_ANIMATION) {
            C556270Ll0.LIZ(getView(), new ALambdaS871S0100000_40(this, 103));
        }
    }
}
