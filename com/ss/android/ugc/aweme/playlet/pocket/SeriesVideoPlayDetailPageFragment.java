package com.ss.android.ugc.aweme.playlet.pocket;

import X.AbstractC1023460cdB;
import X.C03O8;
import X.C05Z9;
import X.C08HZ;
import X.C0LMC;
import X.C0M2O;
import X.C1067490dmC;
import X.C1114070ezK;
import X.C1114080ezL;
import X.C1281950jM6;
import X.C1298800jnH;
import X.C1299050jng;
import X.C1312210k8u;
import X.C1345300l0H;
import X.C1351460lAD;
import X.C135L;
import X.C1397250mM4;
import X.C1397840mN1;
import X.C1680080tiF;
import X.C1681050tjo;
import X.C1681590tkg;
import X.C1691120u03;
import X.C1691240u0F;
import X.C1692520u2J;
import X.C1692870u2s;
import X.C1692920u2x;
import X.C1692960u31;
import X.C1693640u47;
import X.C1693810u4O;
import X.C1693940u4b;
import X.C1693980u4f;
import X.C1694240u55;
import X.C1694610u5g;
import X.C1694880u67;
import X.C1694940u6D;
import X.C1695090u6S;
import X.C1695110u6U;
import X.C1695620u7J;
import X.C1695910u7m;
import X.C1695920u7n;
import X.C1696010u7w;
import X.C1696080u83;
import X.C1696470u8g;
import X.C1696480u8h;
import X.C1696530u8m;
import X.C1696590u8s;
import X.C1696630u8w;
import X.C1697090u9g;
import X.C1697210u9s;
import X.C1697220u9t;
import X.C1697640uAZ;
import X.C1697810uAq;
import X.C1698650uCC;
import X.C1BTL;
import X.C2045207t1;
import X.C2128408Fj;
import X.C550870LcI;
import X.C554320Lhr;
import X.C566100M2b;
import X.C786100Ulp;
import X.C857520Xdj;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC1351250l9s;
import X.InterfaceC1696360u8V;
import X.InterfaceC1696390u8Y;
import X.InterfaceC566110M2c;
import Y.ACListenerS32S0300000_33;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS166S0100000_29;
import Y.AObjectS170S0100000_33;
import Y.AObjectS65S0110000_33;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOptConfigExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.continueplay.OptAllSceneStrategy;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.ab.PlayletStartOptExp;
import com.ss.android.ugc.aweme.entertainment.basement.apm.ApmLifeState;
import com.ss.android.ugc.aweme.entertainment.basement.apm.EntertainmentApm;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.exp.PlayletPerfDegradeExp;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.experiment.SeekBarDragHideBottomTabAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.PlayletAdInsertExp;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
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
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DefaultFeedBottomModuleWrapper;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.payment.api.IPaymentUIService;
import com.ss.android.ugc.aweme.payment.experiment.HarWithSeriesVipExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseRefreshSetting;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInnerUseAnniexCardExperment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.service.PaymentUIService;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletPageAppWidgetGuideHolder;
import com.ss.android.ugc.aweme.playlet.exp.PlayletInnerMoreSeriesEntryExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletSkipInsertAdExp;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletAppWidgetGuideStyleV3StrategyExp;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletInnerRequestParamsFix;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesDialogAutoCloseExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesNextInsertRecommendSetting;
import com.ss.android.ugc.aweme.playlet.guide_dialog.PlayletTabGuideUtil;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXSeriesPocketDialog;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletAdBottomModule;
import com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule;
import com.ss.android.ugc.aweme.playlet.setting.PlayletChooseEpisodePreRenderExp;
import com.ss.android.ugc.aweme.playlet.setting.PlayletChooseEpisodePreloadExp;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPageStatusBarImmersiveExperiment;
import com.ss.android.ugc.aweme.playlet.uimodule.PlayletBottomRootModule;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EntButtonInfo;
import com.ss.ugc.aweme.InteractiveConfig;
import com.ss.ugc.aweme.PaidSeriesVipEntranceConfig;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.SeriesInteractive;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SeriesUIConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS205S1100000_29;
import kotlin.jvm.internal.ALambdaS307S0300000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class SeriesVideoPlayDetailPageFragment extends PocketVideoPlayDetailPageFragment<SeriesFlowDataSet, SeriesViewModel> {
    public DmtTextView C1;
    public boolean C2;
    public boolean G2;
    public RemoteImageView H1;
    public long H2;
    public DuxTextView L0;
    public View L1;
    public PlayletVideoParam P0;
    public View P1;
    public boolean P2;
    public View T1;
    public Integer T2;
    public String V0;
    public View V1;
    public Float V2;
    public SeriesStructV2 b1;
    public InterceptMoveFrameLayout b2;
    public SeriesStructV2 g1;
    public ImmersionBar g2;
    public Long p1;
    public Aweme p2;
    public Float u2;
    public View v1;
    public boolean v4;
    public Aweme w4;
    public RemoteImageView x1;
    public int x4;
    public DmtTextView y1;
    public String y2;
    public boolean y4;
    public Aweme z4;
    public long u1 = -1;
    public String v2 = "";
    public final HashMap<String, Float> x2 = new HashMap<>();
    public final QUIManager o3 = new QUIManager();
    public final QUIManager C3 = new QUIManager();
    public final QUIManager G3 = new QUIManager();
    public final QUIManager H3 = new QUIManager();
    public final C786100Ulp P3 = new C786100Ulp();
    public final PlayletPageAppWidgetGuideHolder V3 = new PlayletPageAppWidgetGuideHolder(0);
    public boolean b4 = true;
    public boolean k4 = true;
    public final Lazy l4 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 548));
    public final Lazy m4 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 617));
    public final Lazy n4 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 618));
    public final Lazy o4 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 619));
    public final Lazy p4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 626));
    public final Lazy q4 = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 354));
    public final Lazy r4 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 966));
    public final C1397250mM4 s4 = new FeedPlayContextObserver() { // from class: X.0mM4
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.C0;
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
        public final void Pz(FeedPlayProgressParam param) {
            String aid;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.a;
            String str = seriesVideoPlayDetailPageFragment.v2;
            Aweme aweme = seriesVideoPlayDetailPageFragment.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(str, aid)) {
                SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment2 = this.a;
                seriesVideoPlayDetailPageFragment2.x2.put(seriesVideoPlayDetailPageFragment2.v2, Float.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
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
    public final C1695910u7m t4 = new FeedPlayContextObserver() { // from class: X.0u7m
        public final AtomicBoolean a = new AtomicBoolean(true);

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.C0 | FeedPlayContextObserver.z0 | FeedPlayContextObserver.E0 | FeedPlayContextObserver.A0;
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
        public final void LLLJ(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
            if (this.a.get()) {
                C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(this.b.V0, "series_play_page");
                c1696230u8ILIZIZ.getClass();
                if (!Intrinsics.areEqual(c1696230u8ILIZIZ, C1298800jnH.LIZIZ) && c1696230u8ILIZIZ.LJIILL() && c1696230u8ILIZIZ.LJJ == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1696230u8ILIZIZ.LJJ = jCurrentTimeMillis;
                    c1696230u8ILIZIZ.LJIILJJIL(jCurrentTimeMillis, "render_ready", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("render_ready", ProfileManager.VERSION)), true);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam param) {
            String string;
            FeedPlayerContext feedPlayerContext;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
            if (this.a.getAndSet(false)) {
                String eventType = this.b.q.getEventType();
                Aweme currentAweme = this.b.getCurrentAweme();
                if (currentAweme == null || (string = Long.valueOf(currentAweme.getSeriesCurrentEpisode()).toString()) == null) {
                    string = "";
                }
                MobTrackerChain.Companion.LIZIZ(eventType, "series_detail_source_episode", string);
                C0LMC c0lmc = this.b.u;
                if (c0lmc != null && (feedPlayerContext = c0lmc.feedPlayerContext()) != null) {
                    feedPlayerContext.removeObserverForever(this);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void qe(FeedPlayPrepareParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, param);
            if (this.a.get()) {
                C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(this.b.V0, "series_play_page");
                c1696230u8ILIZIZ.getClass();
                if (!Intrinsics.areEqual(c1696230u8ILIZIZ, C1298800jnH.LIZIZ) && c1696230u8ILIZIZ.LJIILL() && c1696230u8ILIZIZ.LJIL == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1696230u8ILIZIZ.LJIL = jCurrentTimeMillis;
                    c1696230u8ILIZIZ.LJIILJJIL(jCurrentTimeMillis, "play_prepare", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("play_prepare", ProfileManager.VERSION)), true);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam param) {
            String originPlayletId;
            String previousPage;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
            if (this.a.get()) {
                ColdStartManager.LJIIJJI = true;
            }
            if (this.a.get() && ((Boolean) PlayletStartOptExp.LJIIIZ.getValue()).booleanValue()) {
                C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(this.b.V0, "series_play_page");
                c1696230u8ILIZIZ.getClass();
                if (!Intrinsics.areEqual(c1696230u8ILIZIZ, C1298800jnH.LIZIZ) && c1696230u8ILIZIZ.LJIILL() && c1696230u8ILIZIZ.LJJIJLIJ == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1696230u8ILIZIZ.LJJIJLIJ = jCurrentTimeMillis;
                    c1696230u8ILIZIZ.LJIILJJIL(jCurrentTimeMillis, "first_frame", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("playlet_is_first_frame_show", "true")), true);
                }
                PlayletVideoParam playletVideoParam = this.b.P0;
                String eventType = null;
                if (playletVideoParam != null) {
                    originPlayletId = playletVideoParam.getOriginPlayletId();
                } else {
                    originPlayletId = null;
                }
                ColdStartManager coldStartManager = ColdStartManager.LIZ;
                boolean zLJI = ColdStartManager.LJI(originPlayletId);
                PlayletVideoParam playletVideoParam2 = this.b.P0;
                if (playletVideoParam2 != null) {
                    previousPage = playletVideoParam2.getPreviousPage();
                } else {
                    previousPage = null;
                }
                PlayletVideoParam playletVideoParam3 = this.b.P0;
                if (playletVideoParam3 != null) {
                    eventType = playletVideoParam3.getEventType();
                }
                coldStartManager.LJIIIZ(previousPage, eventType, "playlet_first_frame", zLJI);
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
    public final C1397840mN1 u4 = new FeedPlayContextObserver() { // from class: X.0mN1
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.I0;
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
        public final void cI(FeedPlayFailedParam param) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.a;
            MediaError mediaErrorLIZJ = param.LIZJ();
            if (mediaErrorLIZJ != null) {
                numValueOf = Integer.valueOf(mediaErrorLIZJ.errorCode);
            } else {
                numValueOf = null;
            }
            seriesVideoPlayDetailPageFragment.T2 = numValueOf;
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

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/playlet/pocket/SeriesVideoPlayDetailPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SeriesVideoPlayDetailPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment
    public final void lW() {
    }

    @Override // X.C1351240l9r
    public final void back() {
        this.V3.LJ(PlayletAppWidgetGuideSource.LEAVE_PLAYLET_PAGE, new ALambdaS864S0100000_33(this, 962));
    }

    @Override // X.C1351240l9r
    public final void dW() {
        if (!PlayletPerfExp.LIZ().LJIIIIZZ()) {
            super.dW();
        }
    }

    public final C1698650uCC vW() {
        return (C1698650uCC) this.r4.getValue();
    }

    public final C1691240u0F wW() {
        return (C1691240u0F) this.n4.getValue();
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        FeedParam param = this.q;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        SeriesVideoListFragmentPanel seriesVideoListFragmentPanel = new SeriesVideoListFragmentPanel(this, param);
        this.u = seriesVideoListFragmentPanel;
        return seriesVideoListFragmentPanel;
    }

    public final SeriesViewModel getViewModel() {
        C857520Xdj c857520Xdj = C857520Xdj.LIZ;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        boolean zIsShareViewModel = isShareViewModel();
        c857520Xdj.getClass();
        return (SeriesViewModel) C857520Xdj.LJ(fragmentActivityRequireActivity, null, zIsShareViewModel).get(SeriesViewModel.class);
    }

    public final boolean isShareViewModel() {
        String previousPage;
        FeedParam feedParam = this.q;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        return TextUtils.equals(previousPage, "playlet_detail");
    }

    @Override // X.C1351240l9r
    public final DmtStatusView AV() {
        if (PlayletPerfExp.LIZ().LJIIIIZZ()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                return new C566100M2b(activity, null, 0);
            }
            DmtStatusView dmtStatusViewAV = super.AV();
            Intrinsics.checkNotNullExpressionValue(dmtStatusViewAV, "createStatusView(...)");
            return dmtStatusViewAV;
        }
        DmtStatusView dmtStatusViewAV2 = super.AV();
        Intrinsics.checkNotNullExpressionValue(dmtStatusViewAV2, "createStatusView(...)");
        return dmtStatusViewAV2;
    }

    public final boolean AW() {
        String previousPage;
        if (((Boolean) SeriesNextInsertRecommendSetting.LIZ.getValue()).booleanValue()) {
            PlayletVideoParam playletVideoParam = this.P0;
            if (playletVideoParam != null) {
                previousPage = playletVideoParam.getPreviousPage();
            } else {
                previousPage = null;
            }
            if (Intrinsics.areEqual(previousPage, "gold_page")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment
    public final InterfaceC1696390u8Y<Aweme, SeriesFlowDataSet, SeriesViewModel> kW() {
        if (C1695110u6U.LIZ()) {
            final FragmentActivity activity = getActivity();
            final ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 546);
            return new InterfaceC1696390u8Y<Aweme, SeriesFlowDataSet, SeriesViewModel>(activity, aLambdaS859S0100000_28) { // from class: X.0u8a
                public final FragmentActivity LIZ;
                public final Function0<VideoItemParams> LIZIZ;

                @Override // X.InterfaceC1696390u8Y
                public final InterfaceC1696360u8V<Aweme, SeriesFlowDataSet, SeriesViewModel> LIZ(Bundle bundle) {
                    AnnieXSeriesPocketDialog.Companion.getClass();
                    AnnieXSeriesPocketDialog annieXSeriesPocketDialog = new AnnieXSeriesPocketDialog();
                    annieXSeriesPocketDialog.arguments = bundle;
                    annieXSeriesPocketDialog.setOuterActivity(this.LIZ);
                    annieXSeriesPocketDialog.setVideoItemParamsGetter(this.LIZIZ);
                    return annieXSeriesPocketDialog;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZ = activity;
                    this.LIZIZ = aLambdaS859S0100000_28;
                }
            };
        }
        final FragmentActivity activity2 = getActivity();
        final ALambdaS859S0100000_28 aLambdaS859S0100000_282 = new ALambdaS859S0100000_28(this, 547);
        return new InterfaceC1696390u8Y<Aweme, SeriesFlowDataSet, SeriesViewModel>(activity2, aLambdaS859S0100000_282) { // from class: X.0u8T
            public final FragmentActivity LIZ;
            public final Function0<VideoItemParams> LIZIZ;

            @Override // X.InterfaceC1696390u8Y
            public final InterfaceC1696360u8V<Aweme, SeriesFlowDataSet, SeriesViewModel> LIZ(Bundle bundle) {
                SeriesPocketDialog.Companion.getClass();
                SeriesPocketDialog seriesPocketDialog = new SeriesPocketDialog();
                seriesPocketDialog.setArguments(bundle);
                seriesPocketDialog.setOuterActivity(this.LIZ);
                seriesPocketDialog.setVideoItemParamsGetter(this.LIZIZ);
                return seriesPocketDialog;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = activity2;
                this.LIZIZ = aLambdaS859S0100000_282;
            }
        };
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        ApmLifeState apmLifeState = ApmLifeState.ON_FRAGMENT_RESUME;
        EntertainmentApm.LIZ(apmLifeState);
        super.onResume();
        EntertainmentApm.LIZIZ(apmLifeState);
        if (PlayletPerfDegradeExp.LIZ().LIZLLL()) {
            vW().LIZ(new Runnable() { // from class: X.0u8f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.V3.LIZLLL();
                }
            });
        } else {
            this.V3.LIZLLL();
        }
        PlayletPageAppWidgetGuideHolder playletPageAppWidgetGuideHolder = this.V3;
        playletPageAppWidgetGuideHolder.getClass();
        playletPageAppWidgetGuideHolder.LIZJ = C1114080ezL.LIZ();
    }

    public final void sW() throws Throwable {
        ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(this, 963);
        if (PlayletPerfDegradeExp.LIZ().LIZIZ()) {
            vW().LIZ(new C08HZ(aLambdaS864S0100000_33));
        } else {
            aLambdaS864S0100000_33.invoke();
        }
    }

    @Override // X.C1351240l9r
    public final void UV() {
        String aid;
        String str;
        String previousPage = this.q.getPreviousPage();
        String str2 = this.V0;
        Aweme aweme = getAweme();
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        String enterMethodValue = this.q.getEnterMethodValue();
        Aweme currentAweme = getCurrentAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlet");
        if (previousPage == null) {
            previousPage = "";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("ce_content_id", str2);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("end_method", "left_back");
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethodValue);
        C1697090u9g.LJIILJJIL("playlet", "click_close_playlet", eventMapBuilderNewBuilder.builder(), currentAweme, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment
    public final boolean nW() {
        PlayletVideoParam playletVideoParam;
        PlayletVideoParam playletVideoParam2;
        String previousPage;
        if (!PlayletPerfDegradeExp.LIZ().LJ() && (playletVideoParam = this.P0) != null && playletVideoParam.isShowDialogPlayletList() && ((Boolean) SeriesDialogAutoCloseExperiment.LIZIZ.getValue()).booleanValue() && ((playletVideoParam2 = this.P0) == null || !playletVideoParam2.getStartFromNextEpisode() || !ABManager.getInstance().getBooleanValue(true, "not_auto_open_next_episode_series_panel", 31744, false))) {
            PlayletVideoParam playletVideoParam3 = this.P0;
            if (playletVideoParam3 != null) {
                previousPage = playletVideoParam3.getPreviousPage();
            } else {
                previousPage = null;
            }
            if (!ColdStartManager.LJFF(previousPage)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() {
        /*
            r7 = this;
            super.onPause()
            X.0KJj r6 = new X.0KJj
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.p2
            java.lang.String r5 = ""
            if (r0 == 0) goto L11
            java.lang.String r4 = r0.getSeriesId()
            if (r4 != 0) goto L12
        L11:
            r4 = r5
        L12:
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r7.p2
            if (r3 == 0) goto L3d
            com.ss.ugc.aweme.SeriesStructV2 r0 = r3.seriesInfo
            if (r0 == 0) goto L3d
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r0.stats
            if (r0 == 0) goto L3d
            long r1 = r0.currentEpisode
        L20:
            java.lang.String r0 = r3.getAid()
            if (r0 == 0) goto L27
            r5 = r0
        L27:
            r6.<init>(r4, r1, r5)
            r6.LIZ()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r6)
            com.ss.android.ugc.aweme.playlet.center.widget.PlayletPageAppWidgetGuideHolder r1 = r7.V3
            io.reactivex.disposables.Disposable r0 = r1.LIZIZ
            if (r0 == 0) goto L39
            r0.dispose()
        L39:
            r0 = 0
            r1.LIZIZ = r0
            return
        L3d:
            r1 = 0
            if (r3 == 0) goto L27
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment.onPause():void");
    }

    public final boolean zW() {
        String aid;
        Aweme aweme;
        C0LMC c0lmc = this.u;
        Aweme currentAweme = getCurrentAweme();
        String seriesId = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        int indexByAid = c0lmc.getIndexByAid(aid);
        Aweme aweme2 = getAweme();
        if (aweme2 != null && aweme2.isAd()) {
            C0LMC c0lmc2 = this.u;
            if (c0lmc2 != null) {
                aweme = c0lmc2.getItem(indexByAid - 1);
            } else {
                aweme = null;
            }
        } else {
            aweme = getAweme();
        }
        String str = jW().B;
        if (aweme != null) {
            seriesId = aweme.getSeriesId();
        }
        return !Intrinsics.areEqual(str, seriesId);
    }

    @Override // X.C1351240l9r
    public final void PV() {
        ImageView imageView = OV().c;
        if (imageView != null) {
            ViewExtensionsKt.LJIIIIZZ(imageView);
        }
        View view = OV().d;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        View mCameraView = this.n;
        Intrinsics.checkNotNullExpressionValue(mCameraView, "mCameraView");
        ViewExtensionsKt.makeGone(mCameraView);
        ImageView imageView2 = OV().c;
        if (imageView2 != null) {
            imageView2.setBackground(null);
            imageView2.setImageDrawable(ContextCompat.getDrawable(imageView2.getContext(), R.drawable.__res_0x7f08421d));
            int iDip2Px = (int) UIUtils.dip2Px(imageView2.getContext(), 6.5f);
            if (C1BTL.LIZIZ.enable("playlet")) {
                iDip2Px = UnitUtils.dp2px(60.0d);
            }
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = UnitExtKt.LIZIZ(32);
                marginLayoutParams.height = UnitExtKt.LIZIZ(32);
                marginLayoutParams.rightMargin = iDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
                imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView2.setPadding(0, 0, 0, 0);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    @Override // X.C1351240l9r
    public final void XV() {
        String previousPage;
        EnterData enterData;
        String innerEnterMethod = null;
        if (PlayletStartOptExp.LIZIZ()) {
            QLiveData.Companion.getClass();
            QLiveData.sExecutor = null;
            PlayletBootSchedule.LIZ.clear();
            PlayletBootSchedule.LIZIZ.clear();
        }
        vW().LIZJ();
        if (getContext() != null) {
            String previousPage2 = this.q.getPreviousPage();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            if (ColdStartManager.LIZLLL(context, previousPage2)) {
                return;
            }
        }
        super.XV();
        if (getCurrentAweme() != null && !getCurrentAweme().isAd() && C1697640uAZ.LIZIZ(getCurrentAweme())) {
            Aweme currentAweme = getCurrentAweme();
            Intrinsics.checkNotNullExpressionValue(currentAweme, "getCurrentAweme(...)");
            C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
            if (!c1692520u2J.LIZLLL(currentAweme) || c1692520u2J.LJII(currentAweme)) {
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null && currentAweme2.playletCardType == 1) {
                    return;
                }
                PlayletVideoParam playletVideoParam = this.P0;
                if (playletVideoParam != null) {
                    previousPage = playletVideoParam.getPreviousPage();
                } else {
                    previousPage = null;
                }
                if (!TextUtils.equals(previousPage, "homepage_hot")) {
                    return;
                }
                PlayletVideoParam playletVideoParam2 = this.P0;
                if (playletVideoParam2 != null && (enterData = playletVideoParam2.getEnterData()) != null) {
                    innerEnterMethod = enterData.getInnerEnterMethod();
                }
                if (!TextUtils.equals(innerEnterMethod, "debar")) {
                    return;
                }
                C1696530u8m c1696530u8m = new C1696530u8m();
                c1696530u8m.LIZ = getAweme();
                EventBusWrapper.post(c1696530u8m);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        int iIntValue;
        MutableLiveData<Object> mutableLiveData;
        IPaymentUIService iPaymentUIServiceLJIILL;
        Class clsLJIIJJI;
        this.u.feedPlayerContext().removeObserverForever(this.s4);
        this.u.feedPlayerContext().removeObserverForever(this.u4);
        C2045207t1.LIZIZ = true;
        Map<String, String> map = C1299050jng.LIZ;
        EventBusWrapper.unregister(this);
        if (PlayletStartOptExp.LIZIZ()) {
            QLiveData.Companion.getClass();
            QLiveData.sExecutor = null;
            PlayletBootSchedule.LIZ.clear();
            PlayletBootSchedule.LIZIZ.clear();
        }
        vW().LIZJ();
        this.C3.unbind(PlayletAdBottomModule.class);
        this.H3.unbind(PlayletBottomRootModule.class);
        if (((Boolean) this.q4.getValue()).booleanValue()) {
            QUIManager qUIManager = this.o3;
            DefaultFeedBottomModuleWrapper.LJIIIIZZ().LJII();
            Intrinsics.checkNotNull(null);
            qUIManager.unbind(null);
        }
        if (PlayletInnerUseAnniexCardExperment.LIZIZ("playlet") && (iPaymentUIServiceLJIILL = PaymentUIService.LJIILL()) != null && (clsLJIIJJI = iPaymentUIServiceLJIILL.LJIIJJI()) != null) {
            this.G3.unbind(clsLJIIJJI);
        }
        if (isShareViewModel()) {
            jW().dm1();
        }
        SeriesViewModel seriesViewModelJW = jW();
        if (seriesViewModelJW != null && (mutableLiveData = seriesViewModelJW.y2) != null) {
            mutableLiveData.setValue(null);
        }
        if (((Boolean) PlayletAdInsertExp.LIZ.getValue()).booleanValue() && isShareViewModel() && SettingsManager.getInstance().getBooleanValue("enable_clear_ad_data", true)) {
            Integer value = jW().g2.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            IMExtKt.setValueSafely(jW().g2, Integer.valueOf(iIntValue + 1));
        }
        super.onDestroyView();
    }

    public final void LW() {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String aid;
        Aweme aweme;
        AdPlayletExtraInfo adPlayletExtraInfo;
        AdPlayletExtraInfo adPlayletExtraInfo2;
        Aweme aweme2;
        Aweme aweme3;
        String trackParamsExtra;
        SeriesStructV2 seriesStructV2;
        SeriesStructV2 seriesStructV22;
        SeriesStructV2 seriesStructV23;
        SeriesUIConfig seriesUIConfig;
        PaidSeriesVipEntranceConfig paidSeriesVipEntranceConfig;
        List<EntButtonInfo> list;
        View view = getView();
        EntButtonInfo entButtonInfo = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_g_res_0x7f0abe1c);
        } else {
            textView = null;
        }
        View view2 = getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._00w_res_0x7f0aafb4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        Aweme aweme4 = getAweme();
        if (aweme4 != null && !aweme4.isAd()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        C0LMC c0lmc = this.u;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        int indexByAid = c0lmc.getIndexByAid(aid);
        Aweme aweme5 = getAweme();
        if (aweme5 != null && aweme5.isAd()) {
            C0LMC c0lmc2 = this.u;
            if (c0lmc2 != null) {
                aweme = c0lmc2.getItem(indexByAid - 1);
            } else {
                aweme = null;
            }
        } else {
            aweme = getAweme();
        }
        this.z4 = aweme;
        if (aweme != null && (seriesStructV23 = aweme.seriesInfo) != null && (seriesUIConfig = seriesStructV23.seriesUiConfig) != null && (paidSeriesVipEntranceConfig = seriesUIConfig.paidSeriesVipEntranceConfig) != null && (list = paidSeriesVipEntranceConfig.upperRightButtons) != null) {
            entButtonInfo = (EntButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        Aweme aweme6 = getAweme();
        if ((aweme6 != null && !aweme6.isAd()) || zW() || (((adPlayletExtraInfo = getAweme().getAdPlayletExtraInfo()) != null && adPlayletExtraInfo.getAdBlockType() == 1 && !((Boolean) PlayletSkipInsertAdExp.LIZIZ.getValue()).booleanValue()) || ((((adPlayletExtraInfo2 = getAweme().getAdPlayletExtraInfo()) == null || adPlayletExtraInfo2.getAdBlockType() != 1) && !((Boolean) PlayletSkipInsertAdExp.LIZJ.getValue()).booleanValue()) || (((aweme2 = this.z4) != null && (seriesStructV22 = aweme2.seriesInfo) != null && !C1694940u6D.LJIIJ(seriesStructV22)) || ((aweme3 = this.z4) != null && (seriesStructV2 = aweme3.seriesInfo) != null && C1694940u6D.LJIIJJI(seriesStructV2)))))) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        AdPlayletExtraInfo adPlayletExtraInfo3 = getAweme().getAdPlayletExtraInfo();
        if (adPlayletExtraInfo3 != null && adPlayletExtraInfo3.getAdBlockType() == 1 && !((Boolean) PlayletSkipInsertAdExp.LIZIZ.getValue()).booleanValue()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        AdPlayletExtraInfo adPlayletExtraInfo4 = getAweme().getAdPlayletExtraInfo();
        if ((adPlayletExtraInfo4 != null && adPlayletExtraInfo4.getAdBlockType() == 1) || ((Boolean) PlayletSkipInsertAdExp.LIZJ.getValue()).booleanValue()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0, C1345300l0H.LIZ(), UnitUtils.dp2px(28.0d), 0);
            if (entButtonInfo != null && !TextUtils.isEmpty(entButtonInfo.text)) {
                if (textView != null) {
                    textView.setText(entButtonInfo.text);
                    try {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(entButtonInfo.textColor));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ser30", "updateRightTopSkipAd", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        textView.setTextColor(-1);
                    }
                }
                HashMap map = new HashMap();
                PlayletVideoParam playletVideoParam = this.P0;
                if (playletVideoParam != null && (trackParamsExtra = playletVideoParam.getTrackParamsExtra()) != null && trackParamsExtra.length() > 0) {
                    AhaUtil.Companion.getClass();
                    JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(trackParamsExtra);
                    if (jSONObjectString2JSONObject != null) {
                        map.put("play_video_type", jSONObjectString2JSONObject.optString("play_video_type"));
                    }
                }
                map.put("ce_paid_entrance", CePaidEntrance.MIDROLL_AD_TOP_RIGHT_AD_FREE.getValue());
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS32S0300000_33(entButtonInfo, map, this, 6));
                }
                EW("ce_vmembercontent_button_show");
                return;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x02fe  */
    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment.onDestroy():void");
    }

    @Override // X.C1351240l9r
    public final InterfaceC1351250l9s zV(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        return new SeriesDetailOperator(jW());
    }

    @Override // X.C1351240l9r
    public void onDislikeAwemeEvent(C1351460lAD c1351460lAD) {
        super.onDislikeAwemeEvent(c1351460lAD);
        if (c1351460lAD != null) {
            if (c1351460lAD.LJFF == 8 || c1351460lAD.LJFF == 7) {
                uW(c1351460lAD.LIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
        this.P2 = true;
        this.P3.LIZ(getContext(), getCurrentAweme(), i);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment
    public final void oW(PocketDialogShowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (getFragmentManager() == null || !this.b4) {
            return;
        }
        InterfaceC1696360u8V<Aweme, SeriesFlowDataSet, SeriesViewModel> interfaceC1696360u8VHW = hW();
        FragmentManager fragmentManager = getFragmentManager();
        Intrinsics.checkNotNull(fragmentManager);
        interfaceC1696360u8VHW.show(fragmentManager, getCurrentAweme(), type);
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0u8X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> pocketComponent = this.a.getPocketComponent();
                    if (pocketComponent != null) {
                        pocketComponent.hF0(this.a.jW().u.getValue(), false);
                    }
                }
            }, 350L);
        }
    }

    @Subscribe
    public final void onVideoPaySuccessEvent(C1114070ezK event) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        if (PlayletAppWidgetGuideStyleV3StrategyExp.LIZ()) {
            String str = event.LIZ;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                string = Integer.valueOf(activity.hashCode()).toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(str, string)) {
                this.V3.LIZJ(event);
            }
        }
    }

    public final void uW(boolean z) {
        if (PlayletPerfDegradeExp.LIZ().LIZ()) {
            if (z) {
                View view = this.U;
                if (view != null) {
                    view.setAlpha(0.0f);
                    return;
                }
                return;
            }
            View view2 = this.U;
            if (view2 == null) {
                return;
            }
            view2.setAlpha(1.0f);
            return;
        }
        if (z) {
            View view3 = this.U;
            if (view3 != null) {
                C2128408Fj.LIZ(view3.getAlpha(), 0.0f, view3);
                return;
            }
            return;
        }
        View view4 = this.U;
        if (view4 == null) {
            return;
        }
        C2128408Fj.LIZ(view4.getAlpha(), 1.0f, view4);
    }

    @Subscribe
    public final void updateCollectStatus(C1696630u8w playletAddCollectEvent) {
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        Intrinsics.checkNotNullParameter(playletAddCollectEvent, "playletAddCollectEvent");
        String str = playletAddCollectEvent.LIZ;
        if (str != null && (seriesStructV2 = this.b1) != null && Intrinsics.areEqual(str, seriesStructV2.seriesId) && playletAddCollectEvent.LIZJ) {
            SeriesStructV2 seriesStructV22 = this.b1;
            if (seriesStructV22 != null && (seriesStatusStruct = seriesStructV22.status) != null) {
                seriesStatusStruct.isCollected = playletAddCollectEvent.LIZIZ;
            }
            SeriesViewModel viewModel = getViewModel();
            SeriesStructV2 seriesStructV23 = this.b1;
            if (seriesStructV23 == null) {
                viewModel.getClass();
            } else {
                viewModel.H0.setValue(seriesStructV23);
            }
        }
    }

    public final void BW(String str) {
        String previousPage;
        String seriesId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlet");
        PlayletVideoParam playletVideoParam = this.P0;
        String str2 = "";
        if (playletVideoParam == null || (previousPage = playletVideoParam.getPreviousPage()) == null) {
            previousPage = "";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        PlayletVideoParam playletVideoParam2 = this.P0;
        if (playletVideoParam2 != null && (seriesId = playletVideoParam2.getSeriesId()) != null) {
            str2 = seriesId;
        }
        eventMapBuilderNewBuilder.appendParam("series_id", str2);
        eventMapBuilderNewBuilder.appendParam("view_name", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_bottom_load_error_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment", "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment", "mobPlayletBottomLoadErrorEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void CW(String str) {
        Long lValueOf;
        Object next;
        List<Aweme> items = this.u.getAdapter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        Iterator<T> it = items.iterator();
        while (true) {
            lValueOf = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme = (Aweme) next;
        FeedParam feedParam = this.q;
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1691120u03("", feedParam, aweme));
        c03o8.LIZ(new C1692870u2s(aweme, ""));
        c03o8.LIZ(new C1692920u2x(aweme, ""));
        c03o8.LIZ(new C1692960u31("", aweme));
        Map<String, String> mapLIZIZ = c03o8.LIZIZ();
        if (aweme != null) {
            lValueOf = Long.valueOf(aweme.getSeriesCurrentEpisode());
        }
        mapLIZIZ.put("ce_episode_ranks", String.valueOf(lValueOf));
        C1697090u9g.LJIILJJIL("playlet", "ce_playahead_success", mapLIZIZ, null, null);
    }

    public final void EW(String str) {
        String seriesFromGroupId;
        String trackParamsExtra;
        HashMap map = new HashMap();
        PlayletVideoParam playletVideoParam = this.P0;
        SeriesStructV2 seriesStructV2 = null;
        if (playletVideoParam != null && (trackParamsExtra = playletVideoParam.getTrackParamsExtra()) != null && trackParamsExtra.length() > 0) {
            AhaUtil.Companion.getClass();
            JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(trackParamsExtra);
            if (jSONObjectString2JSONObject != null) {
                map.put("play_video_type", jSONObjectString2JSONObject.optString("play_video_type"));
            }
        }
        PlayletVideoParam playletVideoParam2 = this.P0;
        if (playletVideoParam2 == null || (seriesFromGroupId = playletVideoParam2.getSeriesFromGroupId()) == null) {
            seriesFromGroupId = "";
        }
        map.put("from_group_id", seriesFromGroupId);
        map.put("ce_paid_entrance", CePaidEntrance.MIDROLL_AD_TOP_RIGHT_AD_FREE.getValue());
        Aweme aweme = this.z4;
        if (aweme != null) {
            seriesStructV2 = aweme.seriesInfo;
        }
        C1697090u9g.LJIILL("playlet", str, map, seriesStructV2, null, aweme);
    }

    public final void KW(View view) {
        SeriesStructV2 seriesStructV2;
        SeriesInteractive seriesInteractive;
        InteractiveConfig interactiveConfig;
        if (!((Boolean) PlayletInnerMoreSeriesEntryExp.LIZ.getValue()).booleanValue() || ((seriesStructV2 = this.g1) != null && (seriesInteractive = seriesStructV2.seriesInteractive) != null && (interactiveConfig = seriesInteractive.interactiveConfig) != null && interactiveConfig.hideFindTopTab)) {
            View view2 = this.V1;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.V1;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.V1;
        if (view4 != null) {
            ViewExtensionFunctionsKt.setMargin(view4, 0, C1345300l0H.LIZ(), 0, 0);
        }
        this.L1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xt9);
        this.P1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xt8);
        View view5 = this.L1;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new View.OnClickListener() { // from class: X.04hR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    ViewEventTracker.onViewClick(view6);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view6);
                    } else {
                        OperateMonitor.onClick(view6, ViewOnClickListenerC1209004hR.class.getName());
                        LIZ(this, view6);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1209004hR viewOnClickListenerC1209004hR, View view6) {
                    String simpleName;
                    viewOnClickListenerC1209004hR.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1209004hR.toString());
                            sb.append(',');
                            if (view6 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view6.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.SeriesVideoPlayDetailPageFragment$updateDiscoverTab$1", "com_ss_android_ugc_aweme_playlet_pocket_SeriesVideoPlayDetailPageFragment$updateDiscoverTab$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C05Z9.LIZJ("watch");
        C05Z9.LIZJ("find");
        View view6 = this.P1;
        if (view6 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS40S0100000_2(this, 3355));
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment
    public final void initBottomView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ALambdaS307S0300000_33 aLambdaS307S0300000_33 = new ALambdaS307S0300000_33(this, (SeriesVideoPlayDetailPageFragment) view, (View) new ALambdaS864S0100000_33(this, 964), (Function0<Unit>) 11);
        if (PlayletPerfDegradeExp.LIZ().LIZIZ()) {
            FeedParam param = this.q;
            Intrinsics.checkNotNullExpressionValue(param, "param");
            if (C1696080u83.LIZ(param, this.P0, jW()) != null) {
                vW().LIZ(new C08HZ(aLambdaS307S0300000_33));
                return;
            }
        }
        aLambdaS307S0300000_33.invoke();
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment
    public final void mW(long j) {
        String previousPage;
        String seriesFeedGroupId;
        String enterSource;
        String trackParamsExtra;
        String str = this.V0;
        Aweme aweme = getAweme();
        FeedParam feedParam = this.q;
        String seriesFromGroupId = null;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        PlayletVideoParam playletVideoParam = this.P0;
        if (playletVideoParam != null) {
            seriesFeedGroupId = playletVideoParam.getSeriesFeedGroupId();
        } else {
            seriesFeedGroupId = null;
        }
        PlayletVideoParam playletVideoParam2 = this.P0;
        if (playletVideoParam2 != null) {
            enterSource = playletVideoParam2.getEnterSource();
        } else {
            enterSource = null;
        }
        PlayletVideoParam playletVideoParam3 = this.P0;
        if (playletVideoParam3 == null || !playletVideoParam3.isXTabPage()) {
            enterSource = null;
        }
        PlayletVideoParam playletVideoParam4 = this.P0;
        if (playletVideoParam4 != null) {
            trackParamsExtra = playletVideoParam4.getTrackParamsExtra();
        } else {
            trackParamsExtra = null;
        }
        PlayletVideoParam playletVideoParam5 = this.P0;
        if (playletVideoParam5 != null) {
            seriesFromGroupId = playletVideoParam5.getSeriesFromGroupId();
        }
        C1695090u6S.LJFF(str, j, "playlet", aweme, previousPage, seriesFeedGroupId, enterSource, trackParamsExtra, seriesFromGroupId, 96);
    }

    @Subscribe
    public final void onPlayerControllerRenderFirstFrameEvent(C1681590tkg c1681590tkg) {
        Aweme aweme;
        Aweme currentAweme;
        String aid;
        Aweme aweme2;
        String aid2 = null;
        if (c1681590tkg != null && (aweme = c1681590tkg.LIZ) != null && aweme.getAid() != null && (currentAweme = getCurrentAweme()) != null && currentAweme.getAid() != null) {
            if (c1681590tkg != null && (aweme2 = c1681590tkg.LIZ) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                aid2 = currentAweme2.getAid();
            }
            if (TextUtils.equals(aid, aid2)) {
                this.C2 = true;
                IW(this.u.feedPlayerContext().LJIIJ().getCurrentPosition());
                vW().LIZIZ();
            }
        }
        if (this.u1 <= 0) {
            this.u1 = System.currentTimeMillis();
            PlayletTabGuideUtil.INSTANCE.preloadBackGuideConfigData();
        }
    }

    public final void yW(String str) {
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView instanceof C566100M2b) {
            C566100M2b c566100M2b = (C566100M2b) dmtStatusView;
            if (c566100M2b != null) {
                C1696010u7w c1696010u7w = C1696010u7w.LIZ;
                final ALambdaS205S1100000_29 aLambdaS205S1100000_29 = new ALambdaS205S1100000_29(this, str, 5);
                c1696010u7w.getClass();
                Context context = c566100M2b.getContext();
                c566100M2b.reset();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c566100M2b);
                ((ArrayList) c566100M2b.a).clear();
                ((ArrayList) c566100M2b.b).clear();
                Intrinsics.checkNotNull(context);
                c566100M2b.LIZ(new C550870LcI(context), new C0M2O(context), new InterfaceC566110M2c() { // from class: X.0u8i
                    @Override // X.InterfaceC566110M2c
                    public final View LIZ() {
                        return aLambdaS205S1100000_29.invoke();
                    }
                });
                c566100M2b.setUseScreenHeight(UtilityKotlinExtentionsKt.LJIIJ(52));
                c566100M2b.updateColorMode(1);
                c566100M2b.setForceDarkTheme(Boolean.TRUE);
                return;
            }
            return;
        }
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getActivity());
        DmtStatusView mStatusView = this.c;
        Intrinsics.checkNotNullExpressionValue(mStatusView, "mStatusView");
        builder.setErrorView(tW(mStatusView, str));
        dmtStatusView.setBuilder(builder);
    }

    public final void FW(C1693640u47 c1693640u47) {
        int iHashCode;
        String previousPage;
        boolean z;
        Set<Integer> linkedHashSet;
        String str = null;
        if ((c1693640u47 instanceof C1693940u4b) && c1693640u47 != null) {
            C1693940u4b c1693940u4b = (C1693940u4b) c1693640u47;
            String str2 = c1693940u4b.LJ;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            if (Intrinsics.areEqual(str2, String.valueOf(iHashCode))) {
                String str3 = c1693940u4b.LJIIZILJ;
                SeriesStructV2 value = jW().H0.getValue();
                if (value != null) {
                    str = value.seriesId;
                }
                if (Intrinsics.areEqual(str3, str)) {
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("enter_from", "playlet");
                    PlayletVideoParam playletVideoParam = this.P0;
                    String str4 = "";
                    if (playletVideoParam == null || (previousPage = playletVideoParam.getPreviousPage()) == null) {
                        previousPage = "";
                    }
                    pairArr[1] = TuplesKt.to("previous_page", previousPage);
                    pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, "load_multiple_series_video");
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
                    c1695620u7J.LJFF(getCurrentAweme(), c1693640u47, mapMutableMapOf);
                    if (c1693640u47.LIZLLL == OrderType.PLAY_AHEAD.getType()) {
                        String str5 = c1693640u47.LIZIZ;
                        if (str5 != null) {
                            CW(str5);
                        }
                        if (!Intrinsics.areEqual(c1693940u4b.LIZIZ, getCurrentAweme().getAid())) {
                            return;
                        }
                    }
                    if (PaymentRePurchaseExperiment.LIZ() && ((Boolean) PaymentRePurchaseRefreshSetting.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(c1693640u47.LJI, Boolean.FALSE) && !Intrinsics.areEqual(c1693640u47.LJIIIZ, Boolean.TRUE)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!C1693810u4O.LIZ(c1693640u47.LIZLLL) && !z) {
                        if (TextUtils.isEmpty(c1693940u4b.LIZIZ)) {
                            c1695620u7J.LIZIZ(c1693940u4b.LIZ(), getCurrentAweme(), mapMutableMapOf);
                        }
                    } else {
                        String str6 = c1693940u4b.LIZIZ;
                        if (str6 == null) {
                            str6 = "";
                        }
                        GW(this, str6, true, false, null, 12);
                    }
                    HashMap<String, Set<Integer>> value2 = jW().C1.getValue();
                    if (value2 != null && value2.containsKey(c1693940u4b.LJIIZILJ)) {
                        HashMap<String, Set<Integer>> value3 = jW().C1.getValue();
                        if (value3 != null && (linkedHashSet = value3.get(c1693940u4b.LJIIZILJ)) != null) {
                            linkedHashSet.addAll(c1693940u4b.LJFF);
                        } else {
                            linkedHashSet = new LinkedHashSet<>();
                        }
                        HashMap<String, Set<Integer>> value4 = jW().C1.getValue();
                        if (value4 != null) {
                            String str7 = c1693940u4b.LJIIZILJ;
                            if (str7 != null) {
                                str4 = str7;
                            }
                            value4.put(str4, linkedHashSet);
                        }
                        jW().C1.setValue(jW().C1.getValue());
                    } else {
                        MutableLiveData<HashMap<String, Set<Integer>>> mutableLiveData = jW().C1;
                        HashMap<String, Set<Integer>> map = new HashMap<>();
                        String str8 = c1693940u4b.LJIIZILJ;
                        if (str8 != null) {
                            str4 = str8;
                        }
                        map.put(str4, CollectionsKt___CollectionsKt.toMutableSet(c1693940u4b.LJFF));
                        mutableLiveData.setValue(map);
                    }
                    jW().bm1();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void JW(com.ss.ugc.aweme.SeriesStructV2 r10) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment.JW(com.ss.ugc.aweme.SeriesStructV2):void");
    }

    @Override // X.C1351240l9r
    public final void initArguments(Bundle bundle) {
        Serializable serializable;
        String enterMethod;
        String seriesId;
        String tabName;
        String entrance;
        String userId;
        String seriesId2;
        SeriesStructV2 seriesInfo;
        Long lValueOf;
        Float xTabPageVideoProgress;
        String seriesFromGroupId;
        String transferParams;
        String bizParam;
        String enterMethod2;
        String previousPage;
        String seriesFromGroupId2;
        Float forceResumePlayVideoProgress;
        PlayletVideoParam playletVideoParam;
        String feedGroupIdForPlayletVideo;
        String anchorLogExtra;
        String logExtra;
        String trackParamsExtra;
        super.initArguments(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (serializable = arguments.getSerializable("playlet_video_list_params")) != null) {
            PlayletVideoParam playletVideoParam2 = (PlayletVideoParam) serializable;
            this.P0 = playletVideoParam2;
            FeedParam feedParam = this.q;
            String eventType = playletVideoParam2.getEventType();
            if (eventType == null) {
                eventType = "playlet";
            }
            feedParam.setEnterFrom(eventType);
            FeedParam feedParam2 = this.q;
            PlayletVideoParam playletVideoParam3 = this.P0;
            String str = "";
            if (playletVideoParam3 == null || (enterMethod = playletVideoParam3.getEnterMethod()) == null) {
                enterMethod = "";
            }
            feedParam2.setEnterMethodValue(enterMethod);
            FeedParam feedParam3 = this.q;
            PlayletVideoParam playletVideoParam4 = this.P0;
            String previousPage2 = null;
            if (playletVideoParam4 != null) {
                seriesId = playletVideoParam4.getSeriesId();
            } else {
                seriesId = null;
            }
            feedParam3.setSeriesId(seriesId);
            FeedParam feedParam4 = this.q;
            PlayletVideoParam playletVideoParam5 = this.P0;
            if (playletVideoParam5 != null) {
                tabName = playletVideoParam5.getTabName();
            } else {
                tabName = null;
            }
            feedParam4.setTabName(tabName);
            FeedParam feedParam5 = this.q;
            PlayletVideoParam playletVideoParam6 = this.P0;
            if (playletVideoParam6 == null || (entrance = playletVideoParam6.getEntrance()) == null) {
                entrance = "";
            }
            feedParam5.setPlayletEntrance(entrance);
            FeedParam feedParam6 = this.q;
            PlayletVideoParam playletVideoParam7 = this.P0;
            if (playletVideoParam7 == null || (userId = playletVideoParam7.getUserId()) == null) {
                userId = "";
            }
            feedParam6.setUid(userId);
            HashMap<String, String> map = this.q.logExtra;
            if (map != null) {
                PlayletVideoParam playletVideoParam8 = this.P0;
                if (playletVideoParam8 == null || (trackParamsExtra = playletVideoParam8.getTrackParamsExtra()) == null) {
                    trackParamsExtra = "";
                }
                map.put("track_params", trackParamsExtra);
            }
            HashMap<String, String> map2 = this.q.logExtra;
            if (map2 != null) {
                PlayletVideoParam playletVideoParam9 = this.P0;
                if (playletVideoParam9 == null || (logExtra = playletVideoParam9.getLogExtra()) == null) {
                    logExtra = "";
                }
                map2.put("log_extra", logExtra);
            }
            HashMap<String, String> map3 = this.q.logExtra;
            if (map3 != null) {
                PlayletVideoParam playletVideoParam10 = this.P0;
                if (playletVideoParam10 == null || (anchorLogExtra = playletVideoParam10.getAnchorLogExtra()) == null) {
                    anchorLogExtra = "";
                }
                map3.put("anchor_log_extra", anchorLogExtra);
            }
            PlayletVideoParam playletVideoParam11 = this.P0;
            if (playletVideoParam11 != null) {
                seriesId2 = playletVideoParam11.getSeriesId();
            } else {
                seriesId2 = null;
            }
            this.V0 = seriesId2;
            PlayletVideoParam playletVideoParam12 = this.P0;
            if (playletVideoParam12 != null) {
                seriesInfo = playletVideoParam12.getSeriesInfo();
            } else {
                seriesInfo = null;
            }
            this.b1 = seriesInfo;
            if (this.g1 == null && seriesInfo != null && seriesInfo.seriesInteractive != null) {
                this.g1 = seriesInfo;
            }
            PlayletVideoParam playletVideoParam13 = this.P0;
            if (playletVideoParam13 != null) {
                lValueOf = Long.valueOf(playletVideoParam13.getEnterEpisodeNum());
            } else {
                lValueOf = null;
            }
            this.p1 = lValueOf;
            PlayletVideoParam playletVideoParam14 = this.P0;
            if (playletVideoParam14 != null) {
                xTabPageVideoProgress = playletVideoParam14.getXTabPageVideoProgress();
            } else {
                xTabPageVideoProgress = null;
            }
            this.u2 = xTabPageVideoProgress;
            PlayletVideoParam playletVideoParam15 = this.P0;
            if (playletVideoParam15 != null && (feedGroupIdForPlayletVideo = playletVideoParam15.getFeedGroupIdForPlayletVideo()) != null) {
                str = feedGroupIdForPlayletVideo;
            }
            this.y2 = str;
            PlayletVideoParam playletVideoParam16 = this.P0;
            int inspireTypeByGoldTask = 0;
            if (playletVideoParam16 != null && playletVideoParam16.isXTabPage() && (playletVideoParam = this.P0) != null) {
                playletVideoParam.getEnterSource();
            }
            PlayletVideoParam playletVideoParam17 = this.P0;
            if (playletVideoParam17 != null && playletVideoParam17.getIsForceResumePlay()) {
                PlayletVideoParam playletVideoParam18 = this.P0;
                if (playletVideoParam18 != null) {
                    forceResumePlayVideoProgress = playletVideoParam18.getForceResumePlayVideoProgress();
                } else {
                    forceResumePlayVideoProgress = null;
                }
                this.V2 = forceResumePlayVideoProgress;
            }
            PlayletVideoParam playletVideoParam19 = this.P0;
            if (playletVideoParam19 != null) {
                seriesFromGroupId = playletVideoParam19.getSeriesFromGroupId();
            } else {
                seriesFromGroupId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(seriesFromGroupId)) {
                FeedParam feedParam7 = this.q;
                PlayletVideoParam playletVideoParam20 = this.P0;
                if (playletVideoParam20 != null) {
                    seriesFromGroupId2 = playletVideoParam20.getSeriesFromGroupId();
                } else {
                    seriesFromGroupId2 = null;
                }
                feedParam7.setFromGroupId(seriesFromGroupId2);
            }
            FeedParam feedParam8 = this.q;
            PlayletVideoParam playletVideoParam21 = this.P0;
            if (playletVideoParam21 != null) {
                transferParams = playletVideoParam21.getTransferParams();
            } else {
                transferParams = null;
            }
            feedParam8.setPlayletSchemaTransferParams(transferParams);
            FeedParam feedParam9 = this.q;
            PlayletVideoParam playletVideoParam22 = this.P0;
            if (playletVideoParam22 != null) {
                bizParam = playletVideoParam22.getBizParam();
            } else {
                bizParam = null;
            }
            feedParam9.setPlayletSchemaBizParam(bizParam);
            FeedParam feedParam10 = this.q;
            PlayletVideoParam playletVideoParam23 = this.P0;
            if (playletVideoParam23 != null) {
                inspireTypeByGoldTask = playletVideoParam23.getInspireTypeByGoldTask();
            }
            feedParam10.setInspireTypeByGoldTask(inspireTypeByGoldTask);
            FeedParam feedParam11 = this.q;
            PlayletVideoParam playletVideoParam24 = this.P0;
            if (playletVideoParam24 != null) {
                enterMethod2 = playletVideoParam24.getEnterMethod();
            } else {
                enterMethod2 = null;
            }
            feedParam11.setEnterMethodValue(enterMethod2);
            C1697220u9t c1697220u9t = C1697210u9s.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("previousPage:");
            PlayletVideoParam playletVideoParam25 = this.P0;
            if (playletVideoParam25 != null) {
                previousPage = playletVideoParam25.getPreviousPage();
            } else {
                previousPage = null;
            }
            sb.append(previousPage);
            String strRelease = StringBuilderCache.release(sb);
            c1697220u9t.getClass();
            C1697220u9t.LIZIZ(strRelease);
            FeedParam feedParam12 = this.q;
            PlayletVideoParam playletVideoParam26 = this.P0;
            if (playletVideoParam26 != null) {
                previousPage2 = playletVideoParam26.getPreviousPage();
            }
            feedParam12.setPreviousPage(previousPage2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment.onPageSelected(int):void");
    }

    public final void IW(long j) {
        PlayletVideoParam playletVideoParam;
        JSONObject jSONObjectString2JSONObject;
        InterfaceC1067450dm8 trackNode;
        String string;
        String str;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (playletVideoParam = this.P0) != null && playletVideoParam.isSharePlayer() && !StringExtKt.isNotNullOrEmpty(playletVideoParam.getHighlighAwemeId()) && !this.y4 && this.C2 && this.G2) {
            if (StringExtKt.isNotNullOrEmpty(playletVideoParam.getTrackParamsExtra())) {
                AhaUtil.Companion.getClass();
                jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(playletVideoParam.getTrackParamsExtra());
            } else {
                jSONObjectString2JSONObject = null;
            }
            IFeedViewHolder curFeedViewHolder = this.u.getCurFeedViewHolder();
            if (curFeedViewHolder != null) {
                trackNode = curFeedViewHolder.getTrackNode();
            } else {
                trackNode = null;
            }
            VideoPlayEvent videoPlayEvent = new VideoPlayEvent();
            videoPlayEvent.LJJJJJ(currentAweme);
            videoPlayEvent.LIZJ = "playlet";
            videoPlayEvent.LJJLIIIJJIZ = playletVideoParam.getPreviousPage();
            videoPlayEvent.LJLJJI = playletVideoParam.getSeriesFeedGroupId();
            videoPlayEvent.LJL = "default";
            InterfaceC1067480dmB.h1.getClass();
            videoPlayEvent.LJIJJ(C1067490dmC.LIZJ(trackNode), new String[0]);
            SeriesStructV2 seriesStructV2 = currentAweme.seriesInfo;
            if (seriesStructV2 != null && C1694880u67.LIZIZ(seriesStructV2)) {
                videoPlayEvent.LIZLLL("mix_id", seriesStructV2.seriesId);
                videoPlayEvent.LIZLLL("mix_category", "playlet");
                videoPlayEvent.LIZLLL("mix_name", seriesStructV2.seriesName);
                videoPlayEvent.LIZLLL("payment_status", String.valueOf(currentAweme.getSeriesPaidStatus()));
            }
            if (MobExp.LIZ()) {
                for (Map.Entry entry : ((HashMap) MobTrackerChain.Companion.LJFF("playlet", "video_play", null, false, 28)).entrySet()) {
                    videoPlayEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
                }
            } else {
                MobTracker.INSTANCE.getClass();
                Map mapLJII = MobTracker.LJII(currentAweme, "playlet", false);
                if (mapLJII != null) {
                    for (Map.Entry entry2 : mapLJII.entrySet()) {
                        videoPlayEvent.LIZLLL((String) entry2.getKey(), (String) entry2.getValue());
                    }
                }
            }
            if (jSONObjectString2JSONObject != null) {
                videoPlayEvent.LIZLLL("feed_group_id", jSONObjectString2JSONObject.optString("feed_group_id"));
            }
            videoPlayEvent.LIZLLL("play_video_method", "top1");
            HashMap<String, String> playletCenterSourceLogParams = playletVideoParam.getPlayletCenterSourceLogParams();
            Intrinsics.checkNotNullExpressionValue(playletCenterSourceLogParams, "getPlayletCenterSourceLogParams(...)");
            for (Map.Entry<String, String> entry3 : playletCenterSourceLogParams.entrySet()) {
                videoPlayEvent.LIZLLL(entry3.getKey(), entry3.getValue());
            }
            String str2 = "";
            if (currentAweme.isSeriesAweme()) {
                MobTracker mobTracker = MobTracker.INSTANCE;
                String previousPage = playletVideoParam.getPreviousPage();
                mobTracker.getClass();
                String strLJI = MobTracker.LJI(previousPage, "__temp_from_playlet_id");
                if (strLJI == null) {
                    strLJI = "";
                }
                if (StringExtKt.isNotNullOrEmpty(strLJI) && Intrinsics.areEqual(strLJI, currentAweme.getSeriesId())) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                videoPlayEvent.LIZLLL("is_same_playlet", str);
            }
            Map<String, String> mapLJIIJ = C1694610u5g.LIZIZ.LJIIJ(currentAweme, null);
            if (mapLJIIJ != null) {
                for (Map.Entry<String, String> entry4 : mapLJIIJ.entrySet()) {
                    videoPlayEvent.LIZLLL(entry4.getKey(), entry4.getValue());
                }
            }
            if (ContinuePlayTimeMobExp.LIZ()) {
                if (j > 0) {
                    videoPlayEvent.LIZLLL("start_moment", String.valueOf(j));
                }
                PlayProgressStruct playProgressStruct = currentAweme.playProgress;
                if (playProgressStruct != null && (string = Long.valueOf(playProgressStruct.playProgress).toString()) != null) {
                    str2 = string;
                }
                videoPlayEvent.LIZLLL("server_progress_moment", str2);
                if (ContinuePlayConditionOpt.LIZ()) {
                    OptAllSceneStrategy.LIZ.getClass();
                    if (OptAllSceneStrategy.LIZ(currentAweme)) {
                        videoPlayEvent.LIZLLL("relay_strategy", String.valueOf(ContinuePlayConditionOptConfigExp.LIZ().LIZJ));
                        videoPlayEvent.LIZLLL("relay_local_record", String.valueOf(ContinuePlayDiskCacheExp.LIZIZ().LIZ()));
                    }
                }
            }
            videoPlayEvent.post();
            this.y4 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0308  */
    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d A[PHI: r0
      0x006d: PHI (r0v179 long) = (r0v112 long), (r0v180 long) binds: [B:268:0x0492, B:26:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0156  */
    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.InterfaceC2137908Ja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Uj(final com.ss.android.ugc.aweme.feed.model.Aweme r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1179
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment.Uj(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment
    public final void pW(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_layout);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        super.pW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, bundle);
    }

    public static void HW(String str, String str2) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("playlet_id", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("pre_playlet_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_playlet_toast_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment", "com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment", "reportRecommendToastShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static View tW(DmtStatusView dmtStatusView, String str) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(dmtStatusView.getContext()), R.layout.__res_0x7f0d2834, dmtStatusView, false);
        DuxVacantView duxVacantView = (DuxVacantView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.to__res_0x7f0a8181);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText(dmtStatusView.getContext().getResources().getString(R.string.__res_0x7f1167bf));
        titleView.setTextSize(17.0f);
        titleView.setPadding(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = UnitExtKt.LIZIZ(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleView, marginLayoutParams);
            titleView.setGravity(49);
            TextView descView = duxVacantView.getDescView();
            descView.setText(str);
            descView.setTextSize(14.0f);
            descView.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams2 = descView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = UnitExtKt.LIZIZ(6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams2);
                descView.setGravity(49);
                ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
                ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                duxVacantView.disableAutoFitImageSize();
                duxVacantView.setStatusImage(ContextCompat.getDrawable(dmtStatusView.getContext(), R.drawable.__res_0x7f084c2e));
                duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        String seriesId;
        String seriesId2;
        String eventType;
        String previousPage;
        Object objCreateFailure;
        boolean z;
        PlayletVideoParam playletVideoParam;
        final String popupSchema;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Class clsLJIIJJI;
        QUIModule qUIModuleLIZ;
        NextLiveData<C1693980u4f> nextLiveData;
        MutableLiveData<C1680080tiF> mutableLiveData;
        NextLiveData<C1694240u55> nextLiveData2;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<C1681050tjo> mutableLiveData3;
        LifecycleCoroutineScope lifecycleScope;
        C1691240u0F c1691240u0FWW;
        MutableSharedFlow<C1693640u47> mutableSharedFlow;
        Flow flowOnEach;
        NextLiveData<C1693640u47> nextLiveData3;
        FeedPlayerContext feedPlayerContext;
        PlayletVideoParam playletVideoParam2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        EntertainmentApm.LIZ(ApmLifeState.ON_FRAGMENT_VIEW_CREATE);
        PlayletVideoParam playletVideoParam3 = this.P0;
        if (playletVideoParam3 != null) {
            seriesId = playletVideoParam3.getSeriesId();
        } else {
            seriesId = null;
        }
        C1298800jnH.LIZIZ(seriesId, "series_play_page").LJII();
        C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
        PlayletVideoParam playletVideoParam4 = this.P0;
        if (playletVideoParam4 != null) {
            seriesId2 = playletVideoParam4.getSeriesId();
        } else {
            seriesId2 = null;
        }
        PlayletVideoParam playletVideoParam5 = this.P0;
        if (playletVideoParam5 != null) {
            eventType = playletVideoParam5.getEventType();
        } else {
            eventType = null;
        }
        PlayletVideoParam playletVideoParam6 = this.P0;
        if (playletVideoParam6 != null) {
            previousPage = playletVideoParam6.getPreviousPage();
        } else {
            previousPage = null;
        }
        c1695620u7J.LIZJ(seriesId2, eventType, previousPage);
        super.onViewCreated(view, bundle);
        try {
            objCreateFailure = ImmersionBar.with(requireActivity());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.poc.ser30", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        this.g2 = (ImmersionBar) objCreateFailure;
        this.T1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
        if (((Boolean) PlayletPageStatusBarImmersiveExperiment.LIZ.getValue()).booleanValue()) {
            View view2 = this.T1;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = -C1345300l0H.LIZ();
            }
            View view3 = this.T1;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
            }
        }
        this.V1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f7x);
        KW(view);
        InterceptMoveFrameLayout interceptMoveFrameLayout = (InterceptMoveFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tra);
        this.b2 = interceptMoveFrameLayout;
        if (interceptMoveFrameLayout != null) {
            VerticalViewPager verticalViewPager = this.V;
            SeriesViewModel seriesViewModelJW = jW();
            interceptMoveFrameLayout.b = verticalViewPager;
            interceptMoveFrameLayout.a = seriesViewModelJW;
        }
        this.q.setRecomType("not_recommend_playlet");
        jW().H0.observe(requireActivity(), new C1312210k8u(new ALambdaS506S0200000_33(this, view, 82)));
        jW().ol1().observe(requireActivity(), new AObjectS170S0100000_33(this, 379));
        C1696470u8g c1696470u8g = jW().D;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c1696470u8g.observe(fragmentActivityRequireActivity, new AObjectS65S0110000_33(this, 2));
        C1696480u8h c1696480u8h = jW().F.LIZJ;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        c1696480u8h.observe(fragmentActivityRequireActivity2, new C1312210k8u(new ALambdaS913S0100000_29(this, 466)));
        String str = this.V0;
        if (str != null && (playletVideoParam2 = this.P0) != null) {
            playletVideoParam2.addHasWatchedSeriesId(str);
            SeriesViewModel seriesViewModelJW2 = jW();
            ArrayList<String> hasWatchedSeriesId = playletVideoParam2.getHasWatchedSeriesId();
            Intrinsics.checkNotNullExpressionValue(hasWatchedSeriesId, "getHasWatchedSeriesId(...)");
            seriesViewModelJW2.getClass();
            seriesViewModelJW2.x1 = hasWatchedSeriesId;
        }
        PlayletVideoParam playletVideoParam7 = this.P0;
        if (playletVideoParam7 != null && playletVideoParam7.isXTabPage()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Float f = this.u2;
            if (f != null && f.floatValue() >= 0.0f) {
                final float fFloatValue = f.floatValue();
                this.u.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mLp
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.z0;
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
                    public final void LLLJ(FeedPlayReadyParam param) {
                        String aid;
                        Intrinsics.checkNotNullParameter(param, "param");
                        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
                        SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.a;
                        Aweme aweme = seriesVideoPlayDetailPageFragment.getAweme();
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        seriesVideoPlayDetailPageFragment.v2 = aid;
                        C1690690tzM.LIZJ().getClass();
                        DPlayerFeedUtilsKt.LJI().seek(fFloatValue);
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "SeriesVideoPlayDetailPageFragment$initPlayerSeekForXTab$2$1_onRenderReady");
                        final SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment2 = this.a;
                        transmitHandler.post(new Runnable() { // from class: X.0mJs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                seriesVideoPlayDetailPageFragment2.u.feedPlayerContext().removeObserverForever(this);
                            }
                        });
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str2) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Xu(FeedPlayProgressParam param, String str2, boolean z2) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }
                });
            }
            this.u.feedPlayerContext().observerForever(this.s4);
            requireActivity().setResult(1, new Intent(getContext(), (Class<?>) PlayletVideoPlayActivity.class).putExtra("x_tab_result", this.x2));
        }
        this.u.feedPlayerContext().observerForever(this.u4);
        C0LMC c0lmc = this.u;
        if (c0lmc != null && (feedPlayerContext = c0lmc.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(this.t4);
        }
        PlayletVideoParam playletVideoParam8 = this.P0;
        if (playletVideoParam8 != null && playletVideoParam8.getIsForceResumePlay()) {
            Float f2 = this.V2;
            if (f2 != null && f2.floatValue() >= 0.0f) {
                final float fFloatValue2 = f2.floatValue();
                this.u.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mLo
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.z0;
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
                    public final void LLLJ(FeedPlayReadyParam param) {
                        String aid;
                        Intrinsics.checkNotNullParameter(param, "param");
                        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
                        Aweme currentAweme = this.a.getCurrentAweme();
                        if (currentAweme != null) {
                            aid = currentAweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(aid, this.a.y2)) {
                            C1690690tzM.LIZJ().getClass();
                            DPlayerFeedUtilsKt.LJI().seek(fFloatValue2);
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "SeriesVideoPlayDetailPageFragment$initPlayerForceResumePlay$2$1_onRenderReady");
                        final SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.a;
                        transmitHandler.post(new Runnable() { // from class: X.0mJq
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                seriesVideoPlayDetailPageFragment.u.feedPlayerContext().removeObserverForever(this);
                            }
                        });
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str2) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Xu(FeedPlayProgressParam param, String str2, boolean z2) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }
                });
            }
            PlayletVideoParam playletVideoParam9 = this.P0;
            if (playletVideoParam9 != null) {
                Integer numValueOf = Integer.valueOf(playletVideoParam9.getNeedHistory());
                if (numValueOf.intValue() == 1) {
                    numValueOf.intValue();
                    this.u.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mLm
                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                        public final long getFeedPlayerContextFlags() {
                            return FeedPlayContextObserver.z0;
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
                        public final void LLLJ(FeedPlayReadyParam param) {
                            int duration;
                            long j;
                            PlayProgressStruct playProgressStruct;
                            Video video;
                            Intrinsics.checkNotNullParameter(param, "param");
                            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
                            Aweme currentAweme = this.a.getCurrentAweme();
                            if (currentAweme != null && (video = currentAweme.getVideo()) != null) {
                                duration = video.getDuration();
                            } else {
                                duration = 0;
                            }
                            Aweme currentAweme2 = this.a.getCurrentAweme();
                            if (currentAweme2 != null && (playProgressStruct = currentAweme2.playProgress) != null) {
                                j = playProgressStruct.playProgress;
                            } else {
                                j = 0;
                            }
                            if (duration > 0 && j > 0) {
                                C1690690tzM.LIZJ().getClass();
                                DPlayerFeedUtilsKt.LJI().seek((j * 100.0f) / duration);
                            }
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "SeriesVideoPlayDetailPageFragment$initPlayerForceResumePlay$4$1_onRenderReady");
                            final SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.a;
                            transmitHandler.post(new Runnable() { // from class: X.0mJr
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    seriesVideoPlayDetailPageFragment.u.feedPlayerContext().removeObserverForever(this);
                                }
                            });
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str2) {
                            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str2);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Xu(FeedPlayProgressParam param, String str2, boolean z2) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }
                    });
                }
            }
        }
        if (((Boolean) SeekBarDragHideBottomTabAB.LIZ.getValue()).booleanValue()) {
            ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
            String eventType2 = this.q.getEventType();
            if (eventType2 == null) {
                eventType2 = "";
            }
            iCleanModeExecutorLJJIIJ.observeNonHolderClean(this, eventType2, new AObjectS166S0100000_29(this, 189));
        }
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(getActivity(), null);
        if (pinchViewModel != null) {
            pinchViewModel.Jg0(this, new AObjectS166S0100000_29(this, BuildConfig.VERSION_CODE));
        }
        if (AW()) {
            jW().L1.observe(requireActivity(), new C1312210k8u(new ALambdaS917S0100000_33(this, 578)));
            jW().y1.observe(requireActivity(), new C1312210k8u(new ALambdaS917S0100000_33(this, 579)));
            C1696480u8h c1696480u8h2 = jW().F.LJ;
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            c1696480u8h2.observe(fragmentActivityRequireActivity3, new C1312210k8u(new ALambdaS917S0100000_33(this, 580)));
        }
        ((C1696590u8s) this.l4.getValue()).a.observe(this, new C1312210k8u(new ALambdaS917S0100000_33(this, 572)));
        C1691240u0F c1691240u0FWW2 = wW();
        if (c1691240u0FWW2 != null && (nextLiveData3 = c1691240u0FWW2.b) != null) {
            nextLiveData3.observe(this, new C1312210k8u(new ALambdaS917S0100000_33(this, 573)));
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity)) != null && (c1691240u0FWW = wW()) != null && (mutableSharedFlow = c1691240u0FWW.a) != null && (flowOnEach = FlowKt.onEach(mutableSharedFlow, new SeriesVideoPlayDetailPageFragment$observePayResult$3$1(this, null))) != null) {
            FlowKt.launchIn(flowOnEach, lifecycleScope);
        }
        C1691240u0F c1691240u0FWW3 = wW();
        if (c1691240u0FWW3 != null && (mutableLiveData3 = c1691240u0FWW3.g) != null) {
            mutableLiveData3.observe(this, new C1312210k8u(new ALambdaS917S0100000_33(this, 574)));
        }
        C1691240u0F c1691240u0FWW4 = wW();
        if (c1691240u0FWW4 != null && (mutableLiveData2 = c1691240u0FWW4.h) != null) {
            mutableLiveData2.observe(this, new C1312210k8u(new ALambdaS917S0100000_33(this, 575)));
        }
        C1691240u0F c1691240u0FWW5 = wW();
        if (c1691240u0FWW5 != null && (nextLiveData2 = c1691240u0FWW5.c) != null) {
            nextLiveData2.observe(this, new C1312210k8u(new ALambdaS917S0100000_33(this, 576)));
        }
        SeriesRefreshVM seriesRefreshVM = (SeriesRefreshVM) this.o4.getValue();
        if (seriesRefreshVM != null && (mutableLiveData = seriesRefreshVM.b) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C1312210k8u(new ALambdaS917S0100000_33(this, 577)));
        }
        ((C1696590u8s) this.l4.getValue()).b.observe(this, new C1312210k8u(new ALambdaS913S0100000_29(this, 464)));
        C1691240u0F c1691240u0FWW6 = wW();
        if (c1691240u0FWW6 != null && (nextLiveData = c1691240u0FWW6.f) != null) {
            nextLiveData.observe(this, new C1312210k8u(new ALambdaS917S0100000_33(this, 571)));
        }
        if (isShareViewModel()) {
            sW();
            this.G2 = true;
        } else {
            jW().F.LJIIIIZZ.observe(this, new C1312210k8u(new ALambdaS913S0100000_29(this, 465)));
        }
        if (PlayletInnerUseAnniexCardExperment.LIZIZ("playlet") && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.trb)) != null) {
            IPaymentUIService iPaymentUIServiceLJIILL = PaymentUIService.LJIILL();
            if (iPaymentUIServiceLJIILL != null) {
                clsLJIIJJI = iPaymentUIServiceLJIILL.LJIIJJI();
            } else {
                clsLJIIJJI = null;
            }
            IPaymentUIService iPaymentUIServiceLJIILL2 = PaymentUIService.LJIILL();
            if (iPaymentUIServiceLJIILL2 != null) {
                qUIModuleLIZ = iPaymentUIServiceLJIILL2.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, KV().getDetailFeedContext());
            } else {
                qUIModuleLIZ = null;
            }
            if (clsLJIIJJI != null && qUIModuleLIZ != null) {
                QUIManager qUIManager = this.G3;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                qUIManager.init(qUIModuleLIZ, context, this);
                this.G3.bind(clsLJIIJJI, null);
            }
        }
        if (HarWithSeriesVipExperiment.LIZ().length() > 0) {
            SmartHARService.Companion.getClass();
            ISmartHARService iSmartHARService = C135L.LIZ;
            if (iSmartHARService.enable() && StringExtKt.isNotNullOrEmpty("playlet")) {
                iSmartHARService.triggerSmartHarPredict("playlet");
            }
        }
        PlayletVideoParam playletVideoParam10 = this.P0;
        if (playletVideoParam10 != null && (popupSchema = playletVideoParam10.getPopupSchema()) != null && popupSchema.length() > 0 && getContext() != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SeriesVideoPlayDetailPageFragment_onViewCreated");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0u65
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1694470u5S.LIZIZ.LIZ(this.a.getContext(), popupSchema, null, new HashMap<>(), this.a.getAweme(), null, null);
                }
            }, 500L);
        }
        if (this.p4.getValue() != null && (playletVideoParam = this.P0) != null && playletVideoParam.getIsAutoUnlockOpen()) {
            MapModeKtxKt.runOnUiThread(this, 100L, AFLambdaS326S0000000_28.get$arr$(456));
        }
        jW().p2.observe(requireActivity(), new C1312210k8u(new ALambdaS506S0200000_33(this, view, 81)));
        C1281950jM6 c1281950jM62 = EntertainmentApm.LIZ;
        EntertainmentApm.LIZIZ(ApmLifeState.ON_FRAGMENT_VIEW_CREATE);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String seriesId;
        boolean z;
        int needHistory;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1281950jM6 c1281950jM6 = EntertainmentApm.LIZ;
        ApmLifeState apmLifeState = ApmLifeState.ON_FRAGMENT_CREATE_VIEW;
        EntertainmentApm.LIZ(apmLifeState);
        PlayletVideoParam playletVideoParam = this.P0;
        if (playletVideoParam != null) {
            seriesId = playletVideoParam.getSeriesId();
        } else {
            seriesId = null;
        }
        C1298800jnH.LIZIZ(seriesId, "series_play_page").LJI();
        EventBusWrapper.register(this);
        this.H2 = System.currentTimeMillis();
        if (bundle != null && jW().Ol1().isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!isShareViewModel() || z) {
            SeriesViewModel seriesViewModelJW = jW();
            HashMap<String, Object> map = new HashMap<>();
            PlayletVideoParam playletVideoParam2 = this.P0;
            if (playletVideoParam2 != null) {
                needHistory = playletVideoParam2.getNeedHistory();
            } else {
                needHistory = 0;
            }
            map.put("need_history", Integer.valueOf(needHistory));
            map.put("inner_first_refresh", Boolean.TRUE);
            seriesViewModelJW.qU(map);
        }
        if (SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJ()) {
            this.q.setIsBasicSeekBar(true);
        }
        View viewLIZ = C1695920u7n.LIZ(getActivity(), R.layout.__res_0x7f0d285e, "R.layout.pocket_fragment_video_play_detail_page");
        if (viewLIZ == null) {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d285e, viewGroup, false);
        }
        EntertainmentApm.LIZIZ(apmLifeState);
        return viewLIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoPlayDetailPageFragment, X.InterfaceC1362450lRw
    public final void VN(View view, Aweme item, String label, Map<String, ? extends Object> map, Aweme aweme) {
        String seriesFeedGroupId;
        String seriesFromGroupId;
        String enterMethod;
        PlayletVideoParam playletVideoParam;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(label, "label");
        super.VN(view, item, label, map, aweme);
        if (!Intrinsics.areEqual(label, "AnnieXSeriesPocket")) {
            Aweme aweme2 = getAweme();
            String str = this.V0;
            String eventType = this.q.getEventType();
            String previousPage = this.q.getPreviousPage();
            PlayletVideoParam playletVideoParam2 = this.P0;
            String trackParamsExtra = null;
            if (playletVideoParam2 != null) {
                seriesFeedGroupId = playletVideoParam2.getSeriesFeedGroupId();
            } else {
                seriesFeedGroupId = null;
            }
            PlayletVideoParam playletVideoParam3 = this.P0;
            if (playletVideoParam3 != null) {
                seriesFromGroupId = playletVideoParam3.getSeriesFromGroupId();
            } else {
                seriesFromGroupId = null;
            }
            SeriesViewModel viewModel = getViewModel();
            if (viewModel != null && (playletVideoParam = viewModel.L0) != null) {
                enterMethod = playletVideoParam.getEnterMethod();
            } else {
                enterMethod = null;
            }
            PlayletVideoParam playletVideoParam4 = this.P0;
            if (playletVideoParam4 != null) {
                trackParamsExtra = playletVideoParam4.getTrackParamsExtra();
            }
            C1695090u6S.LIZ(aweme2, aweme, str, eventType, previousPage, seriesFeedGroupId, seriesFromGroupId, enterMethod, trackParamsExtra);
        }
        if (((Boolean) PlayletChooseEpisodePreRenderExp.LIZ.getValue()).booleanValue()) {
            C1697810uAq.LIZJ(item, true, false, 0, Boolean.FALSE);
        }
        if (((Boolean) PlayletChooseEpisodePreloadExp.LIZ.getValue()).booleanValue()) {
            C1697810uAq.LIZIZ(item, 819200L, Boolean.TRUE);
        }
    }

    public static void GW(SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment, String str, boolean z, boolean z2, String str2, int i) {
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        long j;
        String seriesId;
        String previousPage;
        SeriesPocketDialog seriesPocketDialog;
        String seriesId2;
        String seriesId3;
        String str3;
        String str4 = "";
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        String aid = null;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if (seriesVideoPlayDetailPageFragment.getCurrentAweme() == null) {
            if (seriesVideoPlayDetailPageFragment.getAweme() != null) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            C1697090u9g.LJIILJJIL("playlet", "playlet_refresh_series_exception", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aweme_func", str3)), seriesVideoPlayDetailPageFragment.getAweme(), null);
        }
        Aweme currentAweme = seriesVideoPlayDetailPageFragment.getCurrentAweme();
        if ((currentAweme != null || (((Boolean) PlayletInnerRequestParamsFix.LIZ.getValue()).booleanValue() && (currentAweme = seriesVideoPlayDetailPageFragment.getAweme()) != null && (!currentAweme.isAd() || (currentAweme = seriesVideoPlayDetailPageFragment.w4) != null))) && (seriesStructV2 = currentAweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            j = seriesStatsStruct.currentEpisode;
        } else {
            j = 1;
        }
        SeriesViewModel seriesViewModelJW = seriesVideoPlayDetailPageFragment.jW();
        seriesViewModelJW.dl1();
        C554320Lhr c554320Lhr = seriesViewModelJW.a;
        seriesViewModelJW.r = c554320Lhr.LIZJ;
        seriesViewModelJW.q = c554320Lhr.LIZIZ;
        if (((Boolean) PlayletInnerRequestParamsFix.LIZ.getValue()).booleanValue()) {
            if (currentAweme != null) {
                seriesId2 = currentAweme.getSeriesId();
            } else {
                seriesId2 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(seriesId2)) {
                if (currentAweme != null) {
                    seriesId3 = currentAweme.getSeriesId();
                } else {
                    seriesId3 = null;
                }
                seriesViewModelJW.V.setValue(seriesId3);
            }
        } else {
            if (currentAweme != null) {
                seriesId = currentAweme.getSeriesId();
            } else {
                seriesId = null;
            }
            seriesViewModelJW.V.setValue(seriesId);
        }
        seriesViewModelJW.Z = null;
        seriesViewModelJW.b1 = false;
        seriesViewModelJW.g1 = false;
        seriesVideoPlayDetailPageFragment.jW().p1 = j;
        seriesVideoPlayDetailPageFragment.jW().u1 = j;
        FeedParam feedParam = seriesVideoPlayDetailPageFragment.q;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        }
        feedParam.setAid(aid);
        PlayletVideoParam playletVideoParam = seriesVideoPlayDetailPageFragment.P0;
        if (playletVideoParam != null) {
            playletVideoParam.setEnterEpisode(0L);
        }
        InterfaceC1696360u8V<Aweme, SeriesFlowDataSet, SeriesViewModel> interfaceC1696360u8VHW = seriesVideoPlayDetailPageFragment.hW();
        if ((interfaceC1696360u8VHW instanceof SeriesPocketDialog) && (seriesPocketDialog = (SeriesPocketDialog) interfaceC1696360u8VHW) != null) {
            seriesPocketDialog.onRefresh();
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", "playlet");
        PlayletVideoParam playletVideoParam2 = seriesVideoPlayDetailPageFragment.P0;
        if (playletVideoParam2 != null && (previousPage = playletVideoParam2.getPreviousPage()) != null) {
            str4 = previousPage;
        }
        pairArr[1] = TuplesKt.to("previous_page", str4);
        pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, "load_multiple_series_video");
        pairArr[3] = TuplesKt.to("charge_aid", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str2 != null) {
            mapMutableMapOf.put(MiPushCommandMessage.KEY_REASON, str2);
        }
        C1695620u7J.LIZIZ.LJIILIIL(currentAweme, mapMutableMapOf);
        SeriesViewModel seriesViewModelJW2 = seriesVideoPlayDetailPageFragment.jW();
        HashMap<String, Object> map = new HashMap<>();
        if (str.length() > 0) {
            map.put("charge_aid", str);
        }
        if (str2 != null) {
            map.put(MiPushCommandMessage.KEY_REASON, str2);
        }
        map.put("is_from_payment_success", Boolean.valueOf(z));
        map.put("is_from_ad_unlock", Boolean.valueOf(z2));
        seriesViewModelJW2.qU(map);
    }
}
