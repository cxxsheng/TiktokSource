package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC816780VuD;
import X.C1679480thH;
import X.C20520115Bc;
import X.InterfaceC1659530tB6;
import X.InterfaceC2178708Ys;
import X.RunnableC1700800uFf;
import Y.ACListenerS18S0200000_4;
import Y.AObserverS393S0200000_24;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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
import com.ss.android.ugc.aweme.feed.model.RoomStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeManager;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.PadContinuePlayToastPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class PadContinuePlayToastPresenter extends AbstractC816780VuD {
    public static final ArrayList<Integer> u = CollectionsKt__CollectionsKt.arrayListOf(0, 4);
    public boolean n;
    public boolean o;
    public String p;
    public WeakReference<VideoItemParams> s;
    public boolean q = C20520115Bc.LIZIZ.LIZ();
    public final RunnableC1700800uFf r = new Runnable() { // from class: X.0uFf
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ALog.i("PadContinuePlayToast", "mShowButtonRunnable");
            PadContinuePlayToastPresenter padContinuePlayToastPresenter = this.a;
            padContinuePlayToastPresenter.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showNoticeView guideStyle=");
            ContinuedBroadcastGuideExperiment.LIZ.getClass();
            sb.append(ContinuedBroadcastGuideExperiment.LIZIZ());
            sb.append("，isShowNoticeView=");
            sb.append(padContinuePlayToastPresenter.n);
            sb.append("，this=");
            sb.append(padContinuePlayToastPresenter.hashCode());
            sb.append(", pageSelected=");
            sb.append(padContinuePlayToastPresenter.o);
            ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
            if (!padContinuePlayToastPresenter.n && padContinuePlayToastPresenter.o) {
                padContinuePlayToastPresenter.n = true;
                if (padContinuePlayToastPresenter.q) {
                    padContinuePlayToastPresenter.q = false;
                }
                C20520115Bc.LIZIZ.LJ();
                if (ContinuedBroadcastGuideExperiment.LIZIZ() == 1) {
                    Activity activity = padContinuePlayToastPresenter.videoItemParams.feedItemFragment.getActivity();
                    if (activity == null && (activity = padContinuePlayToastPresenter.videoItemParams.mFeedContext.getActivityP()) == null) {
                        return;
                    }
                    C1679480thH.LJ(ContinuedBroadcastGuideExperiment.LIZIZ(), padContinuePlayToastPresenter.p);
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.18Oo
                    });
                    builder.setUseButtonStyleAtEnd(true);
                    builder.setLeftTitle(ResUtilKt.getString(R.string.__res_0x7f111a22));
                    builder.setLeftIcon(R.drawable.__res_0x7f082d4e);
                    builder.setRightTitle(ResUtilKt.getString(R.string.__res_0x7f1164b7));
                    builder.setRightIconAttrs(new ALambdaS886S0100000_2(builder, 222));
                    builder.setPopViewClickAction(new ALambdaS917S0100000_33(padContinuePlayToastPresenter, 302));
                    builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0uFg
                        @Override // X.InterfaceC2285111EPq
                        public final void LIZJ(DuxPopupNotice obj) {
                            Intrinsics.checkNotNullParameter(obj, "obj");
                        }

                        @Override // X.InterfaceC2285111EPq
                        public final void LIZLLL(DuxPopupNotice obj) {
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
                    });
                    builder.setOutsideTouchable(true);
                    builder.build().show();
                    return;
                }
                VideoItemParams videoItemParams = padContinuePlayToastPresenter.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
                C816770VuC.LIZLLL(padContinuePlayToastPresenter, videoItemParams);
            }
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final PadContinuePlayToastPresenter$preloadPlayerListener$1 f10051t = new FeedPlayContextObserver() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.PadContinuePlayToastPresenter$preloadPlayerListener$1
        public long a;

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.D0;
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
        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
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
        public final void VC(FeedPlayProgressParam param, String str) {
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
            PadContinuePlayToastPresenter padContinuePlayToastPresenter = this.b;
            if (padContinuePlayToastPresenter.o && !padContinuePlayToastPresenter.n && param.LJ() > PageSessionHandleDelay.DEFAULT) {
                C20520115Bc c20520115Bc = C20520115Bc.LIZIZ;
                if (c20520115Bc.LIZLLL()) {
                    if (c20520115Bc.hasPadDevice() || this.b.q) {
                        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                        final PadContinuePlayToastPresenter padContinuePlayToastPresenter2 = this.b;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Pitaya isReady=");
                        sb.append(core.isReady());
                        ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
                        if (core.isReady()) {
                            if (System.currentTimeMillis() - this.a < 30000) {
                                return;
                            }
                            this.a = System.currentTimeMillis();
                            core.runTask("continued_broadcast_guide", null, new PTYTaskConfig(false, null, 3.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.PadContinuePlayToastPresenter$preloadPlayerListener$1$onPlayProgressChanged$1$1
                                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                                    Integer numValueOf;
                                    String string;
                                    String jSONString;
                                    String str2;
                                    JSONObject params;
                                    JSONObject params2;
                                    JSONObject params3;
                                    JSONObject jSONObject;
                                    JSONObject params4;
                                    JSONObject params5 = null;
                                    if (pTYTaskData != null && (params4 = pTYTaskData.getParams()) != null) {
                                        numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(params4, "is_show"));
                                    } else {
                                        numValueOf = null;
                                    }
                                    PadContinuePlayToastPresenter padContinuePlayToastPresenter3 = padContinuePlayToastPresenter2;
                                    if (pTYTaskData != null && (params3 = pTYTaskData.getParams()) != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(params3, MiPushMessage.KEY_EXTRA)) != null) {
                                        string = JSONObjectProtectorUtils.getString(jSONObject, "trigger_name");
                                    } else {
                                        string = null;
                                    }
                                    padContinuePlayToastPresenter3.p = string;
                                    if (z) {
                                        StringBuilder sb2 = new StringBuilder("runTask success=");
                                        sb2.append(z);
                                        sb2.append(", outputDataPTY=");
                                        if (pTYTaskData != null) {
                                            params2 = pTYTaskData.getParams();
                                        } else {
                                            params2 = null;
                                        }
                                        sb2.append(params2);
                                        sb2.append(", packageInfo=");
                                        sb2.append(FormatExtensionKtKt.toJSONString(pTYPackageInfo));
                                        ALog.i("PadContinuePlayToast", sb2.toString());
                                        if (numValueOf != null && numValueOf.intValue() == 1) {
                                            TimonTransmit.android_view_View_post(padContinuePlayToastPresenter2.W(), padContinuePlayToastPresenter2.r);
                                        } else {
                                            StringBuilder sb3 = new StringBuilder("HostSetupWatcher runTask success=");
                                            sb3.append(z);
                                            sb3.append(", outputDataPTY=");
                                            if (pTYTaskData != null) {
                                                params5 = pTYTaskData.getParams();
                                            }
                                            sb3.append(params5);
                                            ALog.e("PadContinuePlayToast", sb3.toString());
                                        }
                                    } else {
                                        StringBuilder sb4 = new StringBuilder("runTask error success=");
                                        sb4.append(z);
                                        sb4.append(", error=");
                                        if (pTYError != null) {
                                            jSONString = FormatExtensionKtKt.toJSONString(pTYError);
                                        } else {
                                            jSONString = null;
                                        }
                                        sb4.append(jSONString);
                                        sb4.append(" outputDataPTY=");
                                        if (pTYTaskData != null) {
                                            params5 = pTYTaskData.getParams();
                                        }
                                        sb4.append(params5);
                                        sb4.append(", packageInfo=");
                                        sb4.append(FormatExtensionKtKt.toJSONString(pTYPackageInfo));
                                        ALog.e("PadContinuePlayToast", sb4.toString());
                                    }
                                    Pair[] pairArr = new Pair[3];
                                    if (z) {
                                        str2 = "0";
                                    } else {
                                        str2 = ProfileManager.VERSION;
                                    }
                                    Pair pair = TuplesKt.to("success", str2);
                                    int i = 0;
                                    pairArr[0] = pair;
                                    if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                                        i = JSONObjectProtectorUtils.getInt(params, "is_show");
                                    }
                                    pairArr[1] = TuplesKt.to("is_show", String.valueOf(i));
                                    pairArr[2] = TuplesKt.to("trigger_name", padContinuePlayToastPresenter2.p);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_continued_broadcast_pitaya", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.quick.presenter.PadContinuePlayToastPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.PadContinuePlayToastPresenter$preloadPlayerListener$1$onPlayProgressChanged$1$1", "onResult", "(ZLcom/bytedance/pitaya/api/bean/PTYError;Lcom/bytedance/pitaya/api/bean/PTYTaskData;Lcom/bytedance/pitaya/api/bean/PTYPackageInfo;)V", "0");
                                }
                            });
                        }
                        this.b.X();
                    }
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    };

    public final DuxButton W() {
        View view = this.b;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.button.DuxButton");
        return (DuxButton) view;
    }

    public final void X() {
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterPreloadListener=");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null) {
            feedPlayerContext = interfaceC1659530tB6.feedPlayerContext();
        } else {
            feedPlayerContext = null;
        }
        sb.append(feedPlayerContext);
        ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB62 != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
            feedPlayerContext2.removeObserverForever(this.f10051t);
        }
    }

    public final void V() {
        String enterFrom;
        boolean z;
        Object obj;
        boolean z2;
        Object objValueOf;
        Integer num;
        String aid;
        Integer numValueOf;
        String string;
        String aid2;
        VideoItemParams videoItemParams;
        Aweme aweme;
        VideoItemParams videoItemParams2;
        Aweme aweme2;
        VideoItemParams videoItemParams3;
        Aweme aweme3;
        VideoItemParams videoItemParams4;
        Aweme aweme4;
        Integer num2;
        VideoItemParams videoItemParams5;
        Aweme aweme5;
        VideoItemParams videoItemParams6;
        InterfaceC2178708Ys interfaceC2178708YsLIZLLL;
        String enterFrom2;
        RoomStruct room;
        VideoItemParams videoItemParams7;
        InterfaceC2178708Ys interfaceC2178708YsLIZLLL2;
        Aweme aweme6 = this.j;
        JSONObject jSONObject = new JSONObject();
        WeakReference<VideoItemParams> weakReference = this.s;
        String requestId = null;
        if (weakReference != null && (videoItemParams7 = weakReference.get()) != null && (interfaceC2178708YsLIZLLL2 = videoItemParams7.LIZLLL()) != null) {
            enterFrom = interfaceC2178708YsLIZLLL2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        jSONObject.put("enter_from_on_cellphone", enterFrom);
        jSONObject.put("previous_page_on_cellphone", this.i);
        int iIntValue = 0;
        jSONObject.put("is_landscape_status_on_cellphone", 0);
        jSONObject.put("enter_method_on_cellphone", "more_pannel");
        Aweme aweme7 = this.j;
        if (aweme7 != null && aweme7.isLive()) {
            z = true;
        } else {
            z = false;
        }
        String str = "live";
        if (z) {
            obj = "live";
        } else {
            obj = UGCMonitor.TYPE_VIDEO;
        }
        jSONObject.put(Scene.SCENE_SERVICE, obj);
        Aweme aweme8 = this.j;
        if (aweme8 != null && aweme8.isLive()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = "";
        if (!z2) {
            objValueOf = "";
        } else {
            Aweme aweme9 = this.j;
            if (aweme9 != null && (room = aweme9.getRoom()) != null) {
                objValueOf = Long.valueOf(room.roomId);
            } else {
                objValueOf = null;
            }
        }
        jSONObject.put("room_id", objValueOf);
        Aweme aweme10 = this.j;
        if (aweme10 != null && !aweme10.isLive()) {
            Aweme aweme11 = this.j;
            if (aweme11 != null) {
                num = aweme11.duration;
            } else {
                num = null;
            }
        } else {
            num = 0;
        }
        jSONObject.put("item_duration", num);
        jSONObject.put("from_device_id", DeviceRegisterManager.getDeviceId());
        jSONObject.put("from_user_id", AccountService.LIZLLL().userService().getCurUserId());
        Aweme aweme12 = this.j;
        if (aweme12 != null) {
            aid = aweme12.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("item_id", aid);
        Aweme aweme13 = this.j;
        if (aweme13 != null) {
            numValueOf = Integer.valueOf(aweme13.getAwemeType());
        } else {
            numValueOf = null;
        }
        jSONObject.put("aweme_type", numValueOf);
        MultiDeviceResumeManager.LIZLLL(aweme6, 2, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Lazy lazy = MultiDeviceResumeUtils.LIZ;
        Activity activityActivityNullable = getQContext().activityNullable();
        if (activityActivityNullable == null) {
            activityActivityNullable = ActivityStack.getTopActivity();
        }
        MultiDeviceResumeUtils.LJ(activityActivityNullable, 2);
        Activity activityActivityNullable2 = getQContext().activityNullable();
        if (activityActivityNullable2 == null) {
            activityActivityNullable2 = ActivityStack.getTopActivity();
        }
        String strLIZJ = MultiDeviceResumeUtils.LIZJ(activityActivityNullable2, 2);
        WeakReference<VideoItemParams> weakReference2 = this.s;
        if (weakReference2 != null && (videoItemParams6 = weakReference2.get()) != null && (interfaceC2178708YsLIZLLL = videoItemParams6.LIZLLL()) != null && (enterFrom2 = interfaceC2178708YsLIZLLL.getEnterFrom()) != null) {
            str2 = enterFrom2;
        }
        WeakReference<VideoItemParams> weakReference3 = this.s;
        if (weakReference3 == null || (videoItemParams5 = weakReference3.get()) == null || (aweme5 = videoItemParams5.getAweme()) == null || !aweme5.isLive()) {
            str = UGCMonitor.TYPE_VIDEO;
        }
        String str3 = this.i;
        WeakReference<VideoItemParams> weakReference4 = this.s;
        if (weakReference4 != null && (videoItemParams4 = weakReference4.get()) != null && (aweme4 = videoItemParams4.getAweme()) != null && (num2 = aweme4.duration) != null) {
            iIntValue = num2.intValue();
        }
        String strValueOf = String.valueOf(iIntValue);
        WeakReference<VideoItemParams> weakReference5 = this.s;
        if (weakReference5 != null && (videoItemParams3 = weakReference5.get()) != null && (aweme3 = videoItemParams3.getAweme()) != null) {
            string = Integer.valueOf(aweme3.getAwemeType()).toString();
        } else {
            string = null;
        }
        WeakReference<VideoItemParams> weakReference6 = this.s;
        if (weakReference6 != null && (videoItemParams2 = weakReference6.get()) != null && (aweme2 = videoItemParams2.getAweme()) != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        WeakReference<VideoItemParams> weakReference7 = this.s;
        if (weakReference7 != null && (videoItemParams = weakReference7.get()) != null && (aweme = videoItemParams.getAweme()) != null) {
            requestId = aweme.getRequestId();
        }
        C1679480thH.LJIJJ(str2, "trans_pannel", str, str3, strValueOf, string, aid2, "0", ProfileManager.VERSION, requestId, strLIZJ, false);
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        ALog.i("PadContinuePlayToast", "bind");
        this.s = new WeakReference<>(videoItemParams);
        ALog.i("PadContinuePlayToast", "dismiss");
        W().setVisibility(8);
        TimonTransmit.android_view_View_removeCallbacks(W(), this.r);
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        ALog.i("PadContinuePlayToast", "observeVM");
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS393S0200000_24(this, fragment, 3));
        }
    }

    @Override // X.AbstractC816780VuD, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleModuleVisibility visibility=");
        sb.append(i);
        sb.append("， ");
        sb.append(this.videoItemParams.getAweme().getDesc());
        ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
        if (i != 0) {
            return false;
        }
        if (W().getVisibility() != 0) {
            W().setVisibility(0);
            DuxButton duxButtonW = W();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButtonW, new ACListenerS18S0200000_4(duxButtonW, this, 161));
            ALog.i("PadContinuePlayToast", "showBtn0");
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, FunctoolsKt.LIZJ(36));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 85));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0e7a
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showBtn0 ");
                    sb2.append(this.a.W().isShown());
                    ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb2));
                    if (this.a.W().isShown()) {
                        ContinuedBroadcastGuideExperiment.LIZ.getClass();
                        C1679480thH.LJ(ContinuedBroadcastGuideExperiment.LIZIZ(), this.a.p);
                    }
                }
            });
            valueAnimatorOfFloat.start();
        }
        return true;
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Integer num;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), this.f2351m.LIZ(videoItemParams), videoItemParams.getEventType(), null)) {
            ALog.i("PadContinuePlayToast", "shouldShow 命中主框架反转实验");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldShow awemeType=");
        sb.append(videoItemParams.getAweme().getAwemeType());
        sb.append(", duration=");
        sb.append(videoItemParams.getAweme().duration);
        ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
        if (!u.contains(Integer.valueOf(videoItemParams.getAweme().getAwemeType())) || (num = videoItemParams.getAweme().duration) == null || num.intValue() < 60000) {
            return false;
        }
        return true;
    }
}
