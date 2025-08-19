package com.ss.android.ugc.pendant_base.safe_zone;

import O.O;
import X.C14HE;
import X.C1516505pw;
import X.C1677560teB;
import X.C1690660tzJ;
import X.C1BTA;
import X.C21629519e6;
import X.C303490BoG;
import X.C825120WIh;
import X.C825130WIi;
import X.C920003bv;
import X.InterfaceC1129910fOs;
import X.InterfaceC1659530tB6;
import Y.AContinuationS673S0100000_25;
import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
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
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent;
import com.ss.android.ugc.pendant.safe_zone.SafeZoneArea;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.safe_zone.PendantSafeZoneFeedComponent;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class PendantSafeZoneFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PendantSafeZoneFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
    }

    public final int LJJZ() {
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Activity activityP = this.a.getActivityP();
        c14he.getClass();
        return C14HE.LJIIIZ(activityP);
    }

    public final void LJLIL() {
        Aweme aweme;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View recommendLiveRootView;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null && aweme.isLive()) {
            IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
            if (currentViewHolderP2 != null && (recommendLiveRootView = currentViewHolderP2.getRecommendLiveRootView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(recommendLiveRootView, R.id.ug2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            LJLJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS498S0200000_25((ISafeZoneComponent) GoldPendantService.INSTANCE.query(ISafeZoneComponent.class), this, 83));
        }
    }

    public final void LJLJI() {
        Aweme aweme;
        final VideoViewHolder videoViewHolder;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        final FrameLayout frameLayout = null;
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        if (C1677560teB.LIZ(aweme)) {
            ALog.i("PendantSafeZone_", "updateSafeZone, isAntiAddiction");
            return;
        }
        IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
        if (currentViewHolderP2 instanceof VideoViewHolder) {
            videoViewHolder = (VideoViewHolder) currentViewHolderP2;
            if (videoViewHolder != null) {
                frameLayout = videoViewHolder.C;
            }
        } else {
            videoViewHolder = null;
        }
        View viewLJL = LJL(videoViewHolder, R.id.ig__res_0x7f0a3aac);
        View viewLJL2 = LJL(videoViewHolder, R.id.v_3);
        final int statusBarHeight = UIUtils.getStatusBarHeight(getContext());
        final int iLIZ = C303490BoG.LIZ(getContext());
        final ISafeZoneComponent iSafeZoneComponent = (ISafeZoneComponent) GoldPendantService.INSTANCE.query(ISafeZoneComponent.class);
        LJLJJLL(viewLJL, new ALambdaS498S0200000_25(iSafeZoneComponent, this, 84));
        LJLJJLL(viewLJL2, new Function1<Float, Unit>() { // from class: com.ss.android.ugc.pendant_base.safe_zone.PendantSafeZoneFeedComponent$updateSafeZone$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                float fRoundToInt;
                float fFloatValue;
                Float fValueOf;
                final float fFloatValue2 = f.floatValue();
                View view = frameLayout;
                String strCurrentShowTab = null;
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4il_res_0x7f0ac604);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() > 0) {
                    fRoundToInt = fFloatValue2;
                } else {
                    fRoundToInt = fFloatValue2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                C2RecommendPreRenderAb.LIZ.getClass();
                if (C2RecommendPreRenderAb.LIZ() && C2RecommendFeedNewEntryExp.LJFF() && C2RecommendNewEntryLongPressDragExp.LIZJ() && !C1516505pw.LIZ()) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        strCurrentShowTab = topTabAbility.currentShowTab(true);
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot")) {
                        PendantSafeZoneFeedComponent pendantSafeZoneFeedComponent = this;
                        VideoViewHolder videoViewHolder2 = videoViewHolder;
                        pendantSafeZoneFeedComponent.getClass();
                        View viewLJL3 = PendantSafeZoneFeedComponent.LJL(videoViewHolder2, R.id.be6);
                        if (viewLJL3 != null && (fValueOf = Float.valueOf(viewLJL3.getY())) != null) {
                            fFloatValue = fValueOf.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        fRoundToInt = fFloatValue2 - fFloatValue;
                    }
                }
                final PendantSafeZoneFeedComponent pendantSafeZoneFeedComponent2 = this;
                final int i = iLIZ;
                final int i2 = statusBarHeight;
                pendantSafeZoneFeedComponent2.getClass();
                C1BTA.LIZIZ.LJ(new Runnable() { // from class: X.03qZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height;
                        if (fFloatValue2 <= 0.0f) {
                            return;
                        }
                        final boolean z = true;
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                        View viewLIZIZ = C1021840caZ.LIZIZ();
                        if (viewLIZIZ != null) {
                            height = viewLIZIZ.getHeight();
                        } else {
                            height = 0;
                        }
                        if ((((i - i2) - height) - fFloatValue2) - (iRoundToInt * 1.5d) <= 0.0d) {
                            z = false;
                        }
                        final PendantSafeZoneFeedComponent pendantSafeZoneFeedComponent3 = pendantSafeZoneFeedComponent2;
                        Task.callInBackground(new Callable() { // from class: X.03qa
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Keva.getRepo("pendant_default_position_exp").storeBoolean("is_enough", z);
                                boolean z2 = z;
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("is_enough", z2);
                                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("incentive_right_safe_zone", jSONObject, "com.ss.android.ugc.pendant_base.safe_zone.PendantSafeZoneFeedComponent", "com.ss.android.ugc.pendant_base.safe_zone.PendantSafeZoneFeedComponent", "mobRightSafeZoneEvent", "(Z)V", "0");
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.pen.saf9.pen5", "mrisafzone", "java/lang/Throwable", ProfileManager.VERSION);
                                    ALog.e("PendantSafeZone_", O.C("mobRightSafeZoneEvent is called, error msg = ", th.getMessage()));
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                ISafeZoneComponent iSafeZoneComponent2 = iSafeZoneComponent;
                if (iSafeZoneComponent2 != null) {
                    ISafeZoneComponent.DefaultImpls.updateSafeZone$default(iSafeZoneComponent2, this.a.getActivityP(), true, true, false, new SafeZoneArea(null, Float.valueOf(VideoPendantPosition.LIZ()), null, Float.valueOf(fRoundToInt)), new SafeZoneArea(null, null, Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.LJJZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.LJJZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), 0L, 72, null);
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendantSafeZoneFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        LJLIL();
        LJLJI();
        InterfaceC1129910fOs interfaceC1129910fOs = (InterfaceC1129910fOs) GoldPendantService.INSTANCE.query(InterfaceC1129910fOs.class);
        if (interfaceC1129910fOs != null) {
            interfaceC1129910fOs.LLII();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        LJLIL();
        LJLJI();
        Task.delay(500L).continueWith(new AContinuationS673S0100000_25(this, 8), Task.UI_THREAD_EXECUTOR);
        InterfaceC1129910fOs interfaceC1129910fOs = (InterfaceC1129910fOs) GoldPendantService.INSTANCE.query(InterfaceC1129910fOs.class);
        if (interfaceC1129910fOs != null) {
            interfaceC1129910fOs.LLII();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            this.a.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.0mM3
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.B0 | FeedPlayContextObserver.C0;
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
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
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
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
    }

    public static View LJL(VideoViewHolder videoViewHolder, int i) {
        Aweme aweme;
        FrameLayout frameLayout;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (videoViewHolder != null) {
            aweme = videoViewHolder.getAweme();
        } else {
            aweme = null;
        }
        if (videoViewHolder != null) {
            frameLayout = videoViewHolder.C;
        } else {
            frameLayout = null;
        }
        if (!(frameLayout instanceof ViewGroup)) {
            frameLayout = null;
        }
        if (frameLayout == null) {
            return null;
        }
        if (C21629519e6.LJJJIL(aweme)) {
            try {
                Iterator<View> it = new C825130WIi(frameLayout).iterator();
                while (true) {
                    C825120WIh c825120WIh = (C825120WIh) it;
                    if (c825120WIh.hasNext()) {
                        view = (View) c825120WIh.next();
                        if (view.getId() == R.id.vac) {
                            break;
                        }
                    } else {
                        view = null;
                        break;
                    }
                }
                if (view == null) {
                    return null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.saf9.pen5", "gv", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("PendantSafeZone_", O.C("findViewById error:", e.getMessage()));
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, i);
    }

    public final void LJLJJLL(final View view, final Function1<? super Float, Unit> function1) {
        boolean z;
        if (view == null) {
            ALog.w("PendantSafeZone_", "updateSafeZoneMargin, view=null");
            return;
        }
        if (this.a.getActivityP() == null) {
            ALog.w("PendantSafeZone_", "updateSafeZoneMargin, curActivity=null");
            return;
        }
        if (view.getX() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z && view.getY() == 0.0f) {
            ALog.w("PendantSafeZone_", "updateSafeZoneMargin delay");
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0fKH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJLJJLL(view, function1);
                }
            }, 100L);
        } else {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0fKG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLIZ;
                    View viewFindViewById;
                    int statusBarHeight = UIUtils.getStatusBarHeight(this.a.getContext());
                    Activity activityP = this.a.a.getActivityP();
                    if (activityP != null && (viewFindViewById = activityP.findViewById(android.R.id.content)) != null) {
                        iLIZ = viewFindViewById.getHeight();
                    } else {
                        iLIZ = C303490BoG.LIZ(this.a.getContext());
                    }
                    float y = (iLIZ - statusBarHeight) - view.getY();
                    Function1<Float, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Float.valueOf(y));
                    }
                }
            }, 100L);
        }
    }
}
