package kotlin.jvm.internal;

import X.AbstractC1809260x4b;
import X.AbstractC2211121BZb;
import X.AbstractC2221171Bpo;
import X.C0BAJ;
import X.C0IZ9;
import X.C0XNL;
import X.C1BZZ;
import X.C1C10;
import X.C1C17;
import X.C1C4Z;
import X.C1C5E;
import X.C1C5L;
import X.C1CTT;
import X.C2211111BZa;
import X.C2211131BZc;
import X.C2217191BjO;
import X.C2217201BjP;
import X.C2217211BjQ;
import X.C2217221BjR;
import X.C2218291BlA;
import X.C2221191Bpq;
import X.C2221211Bps;
import X.C2222271Bra;
import X.C2222501Brx;
import X.C2226451ByK;
import X.C2226651Bye;
import X.C2228291C3c;
import X.C2228531C4a;
import X.C2228541C4b;
import X.C2228551C4c;
import X.C2229571C8a;
import X.C2229621C8f;
import X.C2230191CAk;
import X.C473260IaP;
import X.C622230OLy;
import X.InterfaceC2222301Brd;
import X.InterfaceC2229701C8n;
import X.InterfaceC487460IxJ;
import android.app.Activity;
import android.content.Context;
import android.graphics.Outline;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.monitor.LivePromotionListRepositoryMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieJar;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieStore;
import com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletCard;
import com.bytedance.bdp.app.miniapp.lynx.view.PopupDialog;
import com.bytedance.bdp.app.miniapp.reader.Reader;
import com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderSettingsHelper;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CreateInnerGatewayRequestApiHandler;
import com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard;
import com.bytedance.bdp.app.onecard.meta.basic.flow.MetaFlow;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.mime.ByteArrayRequestBody;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.appbase.service.protocol.media.VideoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.cpapi.impl.handler.innerability.SentryReportApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.media.video.OperatePreloadVideoTaskApiHandler;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpViewConfigStore;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.basic.floatview.AbsFloatViewDelegate;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.BdpFloatBallConfig;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideService;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalViewStatus;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FloatBallCloseLayout;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.LuckyBagFloatLayout;
import com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.innerability.SendGlobalEventToLynxApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCallContainerApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCreateInnerGatewayRequestApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CallContainerApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.dragon.reader.lib.task.v2.BlockingTaskQueue;
import com.dragon.reader.lib.task.v2.LayoutTaskV2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.RPAppbarBehavior;
import com.minigame.merge.miniapp.base.file.FileServiceImpl;
import com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService;
import com.minigame.merge.miniapp.business.route.SidebarRevisitServiceImpl;
import com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl;
import com.minigame.merge.miniapp.game.follow.FollowConfirmationDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.dynamic.tools.checker.DynamicCardSnapshot;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapp.component.awemeuser.AwemeUserModel;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent;
import com.tt.miniapp.component.nativeview.livepreview.LivePreviewComponent;
import com.tt.miniapp.component.nativeview.livepreview.delegate.LivePlayerComponentDelegate;
import com.tt.miniapp.component.nativeview.livepreview.event.LivePreviewEvents;
import com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView;
import com.tt.miniapp.component.nativeview.video.NativeVideoView;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.debug.autotest.RemoteDebugAutoTest;
import com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService;
import com.tt.miniapp.modal.ModelAndActionSheetStack;
import com.tt.miniapp.modal.ShowModalV2Experiment;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADMannorShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADPlayResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEFlowADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEFlowADShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEPayCenter;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEPayResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TESplashADBase;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateStat;
import com.tt.miniapp.video.sr.VideoSrHandler;
import com.tt.miniapp.window.controller.BdpWindowSizeController;
import com.tt.miniapphost.process.HostProcessBridge;
import com.xiaomi.clientreport.data.Config;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS572S0200000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(AbstractC2211121BZb abstractC2211121BZb, LivePromotionListRepositoryMonitor livePromotionListRepositoryMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC2211121BZb;
        this.l1 = livePromotionListRepositoryMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(C2221211Bps c2221211Bps, AbstractC2221171Bpo abstractC2221171Bpo, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2221211Bps;
        this.l0 = abstractC2221171Bpo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(Activity activity, PopupDialog popupDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = popupDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(Context context, MiniAppCookieJar miniAppCookieJar, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = miniAppCookieJar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(Context context, WheelView wheelView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = wheelView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(View view, BdpWindowSizeController bdpWindowSizeController, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = bdpWindowSizeController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(ViewTreeObserver viewTreeObserver, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l1 = viewTreeObserver;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(FragmentActivity fragmentActivity, SearchNovelHelper searchNovelHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = searchNovelHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS572S0200000_47(MiniAppCookieStore miniAppCookieStore, MiniAppCookieStore miniAppCookieStore2, ArrayList<C2228541C4b> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = miniAppCookieStore;
        this.l0 = miniAppCookieStore2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS572S0200000_47(MiniAppCookieStore miniAppCookieStore, MiniAppCookieStore miniAppCookieStore2, List<C2228541C4b> list) {
        super(0);
        this.$t = list;
        this.l1 = miniAppCookieStore;
        this.l0 = miniAppCookieStore2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(ReaderClient readerClient, C2222501Brx c2222501Brx, int i) {
        super(0);
        this.$t = i;
        this.l1 = readerClient;
        this.l0 = c2222501Brx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(PageFactory pageFactory, PageElement pageElement, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageFactory;
        this.l0 = pageElement;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(MiniGameBulletCard miniGameBulletCard, C2226451ByK c2226451ByK, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniGameBulletCard;
        this.l0 = c2226451ByK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(MetaFlow metaFlow, C2229571C8a c2229571C8a, int i) {
        super(0);
        this.$t = i;
        this.l1 = metaFlow;
        this.l0 = c2229571C8a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(BdpAppContext bdpAppContext, FileServiceImpl fileServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = fileServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(BdpAppContext bdpAppContext, RewardVideoAdSidebarRevisitService rewardVideoAdSidebarRevisitService, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = rewardVideoAdSidebarRevisitService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(BdpNetRequest bdpNetRequest, BdpNetResponse bdpNetResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpNetRequest;
        this.l1 = bdpNetResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(OperatePreloadVideoTaskApiHandler operatePreloadVideoTaskApiHandler, C2228291C3c c2228291C3c, int i) {
        super(0);
        this.$t = i;
        this.l1 = operatePreloadVideoTaskApiHandler;
        this.l0 = c2228291C3c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(FestivalGuideService festivalGuideService, FrameLayout frameLayout, int i) {
        super(0);
        this.$t = i;
        this.l1 = festivalGuideService;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(LuckyBagFloatLayout luckyBagFloatLayout, FestivalGuideHelper festivalGuideHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyBagFloatLayout;
        this.l1 = festivalGuideHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(SendGlobalEventToLynxApiHandler sendGlobalEventToLynxApiHandler, C1C10 c1c10, int i) {
        super(0);
        this.$t = i;
        this.l1 = sendGlobalEventToLynxApiHandler;
        this.l0 = c1c10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(BlockingTaskQueue blockingTaskQueue, LayoutTaskV2 layoutTaskV2, int i) {
        super(0);
        this.$t = i;
        this.l1 = blockingTaskQueue;
        this.l0 = layoutTaskV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(AwemeFollowServiceImpl awemeFollowServiceImpl, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeFollowServiceImpl;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS572S0200000_47(com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore miniAppCookieStore, com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore miniAppCookieStore2, ArrayList<C2228551C4c> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = miniAppCookieStore;
        this.l0 = miniAppCookieStore2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS572S0200000_47(com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore miniAppCookieStore, com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore miniAppCookieStore2, List<C2228551C4c> list) {
        super(0);
        this.$t = list;
        this.l1 = miniAppCookieStore;
        this.l0 = miniAppCookieStore2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(VideoPreTranscodeHelperOpt.JsExecutionTask jsExecutionTask, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = jsExecutionTask;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(DynamicCardSnapshot dynamicCardSnapshot, DynamicCardSnapshot.Companion.STATE state, int i) {
        super(0);
        this.$t = i;
        this.l1 = dynamicCardSnapshot;
        this.l0 = state;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(AwemeUserCardView awemeUserCardView, AwemeUserModel awemeUserModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeUserCardView;
        this.l0 = awemeUserModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(AudioStatus.AudioStatusState audioStatusState, LivePlayerComponent livePlayerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioStatusState;
        this.l1 = livePlayerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(AudioStatus.AudioStatusState audioStatusState, LivePreviewComponent livePreviewComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioStatusState;
        this.l1 = livePreviewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(AudioStatus.AudioStatusState audioStatusState, VideoComponent videoComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = audioStatusState;
        this.l1 = videoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS572S0200000_47(RemoteDebugAutoTest remoteDebugAutoTest, RemoteDebugAutoTest remoteDebugAutoTest2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = remoteDebugAutoTest;
        this.l0 = remoteDebugAutoTest2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(PageElement pageElement, PageFactory pageFactory, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageElement;
        this.l1 = pageFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEDrawADMannorShowResult tEDrawADMannorShowResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEDrawADMannorShowResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEDrawADPlayResult tEDrawADPlayResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEDrawADPlayResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEDrawADRequestResult tEDrawADRequestResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEDrawADRequestResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEDrawADShowResult tEDrawADShowResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEDrawADShowResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEFlowADRequestResult tEFlowADRequestResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEFlowADRequestResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEFlowADShowResult tEFlowADShowResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEFlowADShowResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEInterstitialADRequestResult tEInterstitialADRequestResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEInterstitialADRequestResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEInterstitialADShowResult tEInterstitialADShowResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEInterstitialADShowResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEPayCenter tEPayCenter, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEPayCenter;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TEPayResult tEPayResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tEPayResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TERewardVideoADRequestResult tERewardVideoADRequestResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tERewardVideoADRequestResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TERewardVideoADShowResult tERewardVideoADShowResult, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tERewardVideoADShowResult;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(TESplashADBase tESplashADBase, CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = tESplashADBase;
        this.l1 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(VideoSrHandler videoSrHandler, VideoModelWrap videoModelWrap, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoSrHandler;
        this.l0 = videoModelWrap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(Integer num, Reader reader, int i) {
        super(0);
        this.$t = i;
        this.l0 = num;
        this.l1 = reader;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((MiniGameBulletCard) aLambdaS572S0200000_47.l1).LIZJ((C2226451ByK) aLambdaS572S0200000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        return new C1CTT((Context) aLambdaS572S0200000_47.l0, (WheelView) aLambdaS572S0200000_47.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        return new C2221191Bpq((C2221211Bps) aLambdaS572S0200000_47.l1, (AbstractC2221171Bpo) aLambdaS572S0200000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        final LuckyBagFloatLayout luckyBagFloatLayout = (LuckyBagFloatLayout) aLambdaS572S0200000_47.l0;
        final FestivalGuideHelper festivalGuideHelper = (FestivalGuideHelper) aLambdaS572S0200000_47.l1;
        return new AbstractC1809260x4b() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper$mActivityLifeListener$2$1
            @Override // X.AbstractC1809260x4b, X.InterfaceC1809310x4g
            public void onActivityResumed(Activity activity) {
                if (luckyBagFloatLayout.getParent() != null) {
                    luckyBagFloatLayout.setVisibility(0);
                    FestivalGuideEventHelper.mpFloatShowEvent(Boolean.valueOf(festivalGuideHelper.getContext().getAppInfo().isGame()), festivalGuideHelper.getContext().getAppInfo(), festivalGuideHelper.getCenterType(), festivalGuideHelper.getCenterLink(), festivalGuideHelper.getIconType(), festivalGuideHelper.getIconUrl());
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((RPAppbarBehavior) aLambdaS572S0200000_47.l1).stopAppbarLayoutFling((AppBarLayout) aLambdaS572S0200000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        return new MiniAppCookieStore((Context) aLambdaS572S0200000_47.l0, ((MiniAppCookieJar) aLambdaS572S0200000_47.l1).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((SidebarRevisitServiceImpl) aLambdaS572S0200000_47.l1).reportSidebarEducationPageShow((AbsSidebarRevisitService.AdType) aLambdaS572S0200000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore) aLambdaS572S0200000_47.l1).LIZ.LIZ((ArrayList) aLambdaS572S0200000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((MiniAppCookieStore) aLambdaS572S0200000_47.l1).LIZ.LIZ((ArrayList) aLambdaS572S0200000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((AwemeUserCardView) aLambdaS572S0200000_47.l1).updatePosition((AwemeUserModel) aLambdaS572S0200000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((MiniAppBulletCard) aLambdaS572S0200000_47.l1).LIZ((C2226651Bye) aLambdaS572S0200000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((VideoSrHandler) aLambdaS572S0200000_47.l1).reportSrResult((VideoModelWrap) aLambdaS572S0200000_47.l0, true, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(final ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ViewTreeObserver.OnWindowAttachListener onWindowAttachListener = new ViewTreeObserver.OnWindowAttachListener() { // from class: X.1BnJ
            @Override // android.view.ViewTreeObserver.OnWindowAttachListener
            public final void onWindowAttached() {
            }

            @Override // android.view.ViewTreeObserver.OnWindowAttachListener
            public final void onWindowDetached() {
                if (((ViewTreeObserver) this.a.l1).isAlive()) {
                    ((ViewTreeObserver) this.a.l1).removeOnWindowAttachListener(this);
                }
                ((Function0) this.a.l0).invoke();
            }
        };
        if (((ViewTreeObserver) aLambdaS572S0200000_47.l1).isAlive()) {
            ((ViewTreeObserver) aLambdaS572S0200000_47.l1).addOnWindowAttachListener(onWindowAttachListener);
        }
        return onWindowAttachListener;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ((PageFactory) aLambdaS572S0200000_47.l1).LJIILIIL.remove(((PageElement) aLambdaS572S0200000_47.l0).getElementId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        try {
            ((MetaFlow) aLambdaS572S0200000_47.l1).LJIIIIZZ((C2229571C8a) aLambdaS572S0200000_47.l0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.flo.MetaFlow$preload$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        HostProcessBridge.updateDomainCookie(((BdpNetRequest) aLambdaS572S0200000_47.l0).getUrl(), ((BdpNetResponse) aLambdaS572S0200000_47.l1).getHeaders().getSetCookies());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        C0BAJ c0bajFindExistSidebarRevisitView = ((SidebarRevisitServiceImpl) aLambdaS572S0200000_47.l1).findExistSidebarRevisitView((AbsSidebarRevisitService.AdType) aLambdaS572S0200000_47.l0);
        if (c0bajFindExistSidebarRevisitView != null) {
            c0bajFindExistSidebarRevisitView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        Activity currentActivity = ((SidebarRevisitServiceImpl) aLambdaS572S0200000_47.l1).getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            ((SidebarRevisitServiceImpl) aLambdaS572S0200000_47.l1).getOrCreateView((AbsSidebarRevisitService.AdType) aLambdaS572S0200000_47.l0, currentActivity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        Activity currentActivity = ((BdpAppContext) aLambdaS572S0200000_47.l0).getCurrentActivity();
        if (currentActivity != null) {
            ((RewardVideoAdSidebarRevisitService) aLambdaS572S0200000_47.l1).bindOrCreateView(currentActivity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        if (!Intrinsics.areEqual(((TEDrawADRequestResult) aLambdaS572S0200000_47.l0).getErrorMsg(), "no valid unitId,prohibit preload")) {
            CTCollectorDelegateStat cTCollectorDelegateStat = (CTCollectorDelegateStat) aLambdaS572S0200000_47.l1;
            cTCollectorDelegateStat.setCount(cTCollectorDelegateStat.getCount() + 1);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        C2222271Bra c2222271Bra = ((ReaderClient) aLambdaS572S0200000_47.l1).LIZ;
        if (c2222271Bra != null) {
            String contentId = ((C2222501Brx) aLambdaS572S0200000_47.l0).LIZ.LIZ;
            Intrinsics.checkNotNullParameter(contentId, "contentId");
            InterfaceC2222301Brd interfaceC2222301Brd = c2222271Bra.d;
            if (interfaceC2222301Brd != null) {
                interfaceC2222301Brd.LJ(contentId);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        BdpAppContext context = ((CreateInnerGatewayRequestApiHandler) aLambdaS572S0200000_47.l1).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        AwemeCloudRequester awemeCloudRequester = new AwemeCloudRequester(context);
        AwemeCloudConstant$RefreshFromSource awemeCloudConstant$RefreshFromSource = AwemeCloudConstant$RefreshFromSource.InnerGatewayRequest;
        final CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler = (CreateInnerGatewayRequestApiHandler) aLambdaS572S0200000_47.l1;
        final C1C5E c1c5e = (C1C5E) aLambdaS572S0200000_47.l0;
        awemeCloudRequester.LJI(awemeCloudConstant$RefreshFromSource, new C1C5L() { // from class: X.1C5C
            @Override // X.C1C5L
            public final void LIZ(AwemeCloudConstant$ResultType resultType, String str, Integer num, JSONObject extra) {
                byte[] bytes;
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C1898930zPE.LIZ(resultType, extra);
                switch (C1899760zQZ.LIZ[resultType.ordinal()]) {
                    case 1:
                    case 2:
                        final CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler2 = createInnerGatewayRequestApiHandler;
                        C1C5E c1c5e2 = c1c5e;
                        String strOptString = extra.optString("sid");
                        createInnerGatewayRequestApiHandler2.getClass();
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
                        JSONObject jSONObject = c1c5e2.LIZLLL;
                        if (jSONObject != null) {
                            builder.setHeaders(jSONObject);
                        }
                        if (builder.getHeader("Content-Type").isEmpty()) {
                            builder.addHeader("Content-Type", "application/json");
                        }
                        String appId = createInnerGatewayRequestApiHandler2.LIZ.getAppInfo().getAppId();
                        if (appId == null) {
                            appId = "";
                        }
                        String str2 = c1c5e2.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.envID");
                        builder.replaceHeader("X-TT-ENVID", str2);
                        builder.replaceHeader("X-TT-APPID", appId);
                        builder.removeHeader("X-TT-SID");
                        if (strOptString != null) {
                            builder.addHeader("X-TT-SID", strOptString);
                        }
                        BdpNetHeaders bdpNetHeadersBuild = builder.build();
                        String headerString = bdpNetHeadersBuild.getHeaderString("Content-Type");
                        JSONArray jSONArray = c1c5e2.LJII;
                        if (jSONArray == null || (bytes = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray)) == null) {
                            String str3 = c1c5e2.LJFF;
                            if (str3 != null) {
                                bytes = str3.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            } else {
                                bytes = new byte[0];
                            }
                        }
                        ByteArrayRequestBody byteArrayRequestBody = new ByteArrayRequestBody(headerString, bytes, null);
                        BdpAppContext bdpAppContext = createInnerGatewayRequestApiHandler2.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("https://dycloud.volces.com");
                        sb.append(c1c5e2.LIZIZ);
                        String string = Uri.parse(StringBuilderCache.release(sb)).toString();
                        Intrinsics.checkNotNullExpressionValue(string, "parse(GATEWAY_API_HOST +…amParser.path).toString()");
                        BdpNetRequest.Builder builder2 = new BdpNetRequest.Builder(bdpAppContext, string, BdpFromSource.inner_gateway_request);
                        builder2.requestLibType(BdpRequestType.HOST);
                        builder2.setHeaders(bdpNetHeadersBuild);
                        String str4 = c1c5e2.LJ;
                        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.method");
                        builder2.method(str4, byteArrayRequestBody);
                        builder2.addHostMd5Stub(true);
                        builder2.addHostCommonParams(true);
                        Long l = c1c5e2.LJI;
                        Intrinsics.checkNotNullExpressionValue(l, "paramParser.timeout");
                        builder2.writeTimeOut(l.longValue());
                        Long l2 = c1c5e2.LJI;
                        Intrinsics.checkNotNullExpressionValue(l2, "paramParser.timeout");
                        builder2.readTimeOut(l2.longValue());
                        Long l3 = c1c5e2.LJI;
                        Intrinsics.checkNotNullExpressionValue(l3, "paramParser.timeout");
                        builder2.connectTimeOut(l3.longValue());
                        BdpNetworkManager.Companion.with(createInnerGatewayRequestApiHandler2.LIZ.getApplicationContext()).queueRequest(builder2.build(), new BdpRequestCallback() { // from class: X.1C5D
                            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                            public final void onStart(int i) {
                                if (DebugUtil.DEBUGLOG) {
                                    String str5 = createInnerGatewayRequestApiHandler2.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onStart request id:");
                                    sb2.append(i);
                                    BdpLogger.d(str5, StringBuilderCache.release(sb2));
                                }
                            }

                            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                            public final void onCancel(int i, BdpNetRequest request) {
                                Intrinsics.checkNotNullParameter(request, "request");
                                if (DebugUtil.DEBUGLOG) {
                                    String str5 = createInnerGatewayRequestApiHandler2.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onCancel request id:");
                                    sb2.append(i);
                                    BdpLogger.d(str5, StringBuilderCache.release(sb2), request);
                                }
                                createInnerGatewayRequestApiHandler2.callbackInternalError("request cancel");
                            }

                            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
                            public final void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                Intrinsics.checkNotNullParameter(request, "request");
                                Intrinsics.checkNotNullParameter(response, "response");
                                String str5 = createInnerGatewayRequestApiHandler2.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onFinish duration = ");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                sb2.append("\nrequest:");
                                sb2.append(request);
                                sb2.append(", \nresponse:");
                                sb2.append(response);
                                BdpLogger.i(str5, StringBuilderCache.release(sb2));
                                String headerString2 = response.getHeaders().getHeaderString("X-Status-Code");
                                if ((!StringsKt__StringsKt.isBlank(headerString2)) && !Intrinsics.areEqual(headerString2, "0")) {
                                    createInnerGatewayRequestApiHandler2.callbackRequestFail(headerString2, response.getHeaders().getHeaderString("X-Status-Message"));
                                }
                                if (response.isSuccessful()) {
                                    JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(response.stringBody());
                                    CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler3 = createInnerGatewayRequestApiHandler2;
                                    C1C5G c1c5g = new C1C5G();
                                    c1c5g.LIZ.put("statusCode", Integer.valueOf(jSONObjectSafeToJsonObj.optInt("status_code")));
                                    c1c5g.LIZ.put("statusMessage", jSONObjectSafeToJsonObj.optString("status_message"));
                                    c1c5g.LIZ.put("header", response.getHeaders().toJson(true));
                                    JSONObject jSONObjectOptJSONObject = jSONObjectSafeToJsonObj.optJSONObject("data");
                                    if (jSONObjectOptJSONObject != null) {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                                    } else {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                    }
                                    c1c5g.LIZ.put("data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    createInnerGatewayRequestApiHandler3.callbackOk(c1c5g.LIZ);
                                    return;
                                }
                                switch (response.getCode()) {
                                    case -108:
                                    case -107:
                                    case -106:
                                    case -103:
                                    case -102:
                                    case -101:
                                        createInnerGatewayRequestApiHandler2.callbackNetworkError(BdpRequestHelper.INSTANCE.buildNativeErrorMsg(response.getCode()), String.valueOf(response.getCode()));
                                        break;
                                    case -105:
                                    default:
                                        createInnerGatewayRequestApiHandler2.callbackRequestFail(response.getMessage(), String.valueOf(response.getCode()));
                                        break;
                                    case -104:
                                        CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler4 = createInnerGatewayRequestApiHandler2;
                                        createInnerGatewayRequestApiHandler4.callbackData(ApiCallbackData.Builder.createFail(createInnerGatewayRequestApiHandler4.getApiName(), "request time out", 21101, 2, "D").build());
                                        break;
                                }
                            }
                        });
                        break;
                    case 3:
                        CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler3 = createInnerGatewayRequestApiHandler;
                        createInnerGatewayRequestApiHandler3.callbackData(ApiCallbackData.Builder.createFail(createInnerGatewayRequestApiHandler3.getApiName(), "request time out", 21101, 2, "D").build());
                        break;
                    case 4:
                        createInnerGatewayRequestApiHandler.callbackNetworkError(str, String.valueOf(num));
                        break;
                    case 5:
                        createInnerGatewayRequestApiHandler.callbackRequestFail(str, GeckoXAdapter.INVALID_BUCKET_ID);
                        break;
                    case 6:
                        createInnerGatewayRequestApiHandler.callbackRequestFail(str, "-2");
                        break;
                    default:
                        if (str != null) {
                            createInnerGatewayRequestApiHandler.callbackInternalError(str);
                            if (Unit.INSTANCE != null) {
                            }
                        }
                        CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler4 = createInnerGatewayRequestApiHandler;
                        createInnerGatewayRequestApiHandler4.callbackUnknownError(createInnerGatewayRequestApiHandler4.getApiName());
                        break;
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        try {
            ((MetaFlow) aLambdaS572S0200000_47.l1).LJI((C2229571C8a) aLambdaS572S0200000_47.l0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.flo.MetaFlow$open$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC2229701C8n interfaceC2229701C8n = ((C2229571C8a) aLambdaS572S0200000_47.l0).LJIIJJI;
            if (interfaceC2229701C8n != null) {
                interfaceC2229701C8n.LIZ(new C2229621C8f());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        VideoService videoService = (VideoService) ((OperatePreloadVideoTaskApiHandler) aLambdaS572S0200000_47.l1).LIZ.getService(VideoService.class);
        Integer num = ((C2228291C3c) aLambdaS572S0200000_47.l0).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.preloadId");
        BaseOperateResult baseOperateResultCancelPreloadVideoTask = videoService.cancelPreloadVideoTask(num.intValue());
        if (baseOperateResultCancelPreloadVideoTask.isSuccess()) {
            ((OperatePreloadVideoTaskApiHandler) aLambdaS572S0200000_47.l1).callbackOk();
        } else {
            OperatePreloadVideoTaskApiHandler operatePreloadVideoTaskApiHandler = (OperatePreloadVideoTaskApiHandler) aLambdaS572S0200000_47.l1;
            operatePreloadVideoTaskApiHandler.callbackData(operatePreloadVideoTaskApiHandler.buildCommonError(baseOperateResultCancelPreloadVideoTask));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        BdpAppContext context = ((CallContainerApiHandler) aLambdaS572S0200000_47.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester = new com.minigame.merge.interactgame.cloud.AwemeCloudRequester(context);
        com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshFromSource awemeCloudConstant$RefreshFromSource = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshFromSource.CallContainer;
        final CallContainerApiHandler callContainerApiHandler = (CallContainerApiHandler) aLambdaS572S0200000_47.l1;
        final AbsCallContainerApiHandler.ParamParser paramParser = (AbsCallContainerApiHandler.ParamParser) aLambdaS572S0200000_47.l0;
        awemeCloudRequester.LIZLLL(awemeCloudConstant$RefreshFromSource, new InterfaceC487460IxJ() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CallContainerApiHandler$handleApi$1$1

            /* loaded from: classes32.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.values().length];
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.int4.ha.clo3.CallContainerApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.NotLogin.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.int4.ha.clo3.CallContainerApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.RequestTimeout.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.int4.ha.clo3.CallContainerApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.NetworkError.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.int4.ha.clo3.CallContainerApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.LoginFail.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.int4.ha.clo3.CallContainerApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.RefreshSidFail.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.int4.ha.clo3.CallContainerApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // X.InterfaceC487460IxJ
            public void onComplete(com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType resultType, String str, Integer num, JSONObject extra) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                switch (WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()]) {
                    case 1:
                    case 2:
                        callContainerApiHandler.realCall(paramParser, extra.optString("sid"));
                        break;
                    case 3:
                        callContainerApiHandler.callbackRequestTimeout();
                        break;
                    case 4:
                        callContainerApiHandler.callbackNetworkError(str, String.valueOf(num));
                        break;
                    case 5:
                        callContainerApiHandler.callbackRequestFail(str, GeckoXAdapter.INVALID_BUCKET_ID);
                        break;
                    case 6:
                        callContainerApiHandler.callbackRequestFail(str, "-2");
                        break;
                    default:
                        if (str != null) {
                            callContainerApiHandler.callbackInternalError(str);
                            if (Unit.INSTANCE != null) {
                            }
                        }
                        CallContainerApiHandler callContainerApiHandler2 = callContainerApiHandler;
                        callContainerApiHandler2.callbackUnknownError(callContainerApiHandler2.getApiName());
                        break;
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        BdpAppContext context = ((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateInnerGatewayRequestApiHandler) aLambdaS572S0200000_47.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester = new com.minigame.merge.interactgame.cloud.AwemeCloudRequester(context);
        com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshFromSource awemeCloudConstant$RefreshFromSource = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshFromSource.InnerGatewayRequest;
        final com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler = (com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateInnerGatewayRequestApiHandler) aLambdaS572S0200000_47.l1;
        final AbsCreateInnerGatewayRequestApiHandler.ParamParser paramParser = (AbsCreateInnerGatewayRequestApiHandler.ParamParser) aLambdaS572S0200000_47.l0;
        awemeCloudRequester.LIZLLL(awemeCloudConstant$RefreshFromSource, new InterfaceC487460IxJ() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateInnerGatewayRequestApiHandler$handleApi$1$1

            /* loaded from: classes32.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.values().length];
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.int4.ha.clo3.CreateInnerGatewayRequestApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.NotLogin.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.int4.ha.clo3.CreateInnerGatewayRequestApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.RequestTimeout.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.int4.ha.clo3.CreateInnerGatewayRequestApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.NetworkError.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.int4.ha.clo3.CreateInnerGatewayRequestApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.LoginFail.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.int4.ha.clo3.CreateInnerGatewayRequestApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.RefreshSidFail.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.int4.ha.clo3.CreateInnerGatewayRequestApiHandler$handleApi$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // X.InterfaceC487460IxJ
            public void onComplete(com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType resultType, String str, Integer num, JSONObject extra) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                switch (WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()]) {
                    case 1:
                    case 2:
                        createInnerGatewayRequestApiHandler.realCall(paramParser, extra.optString("sid"));
                        break;
                    case 3:
                        createInnerGatewayRequestApiHandler.callbackRequestTimeout();
                        break;
                    case 4:
                        createInnerGatewayRequestApiHandler.callbackNetworkError(str, String.valueOf(num));
                        break;
                    case 5:
                        createInnerGatewayRequestApiHandler.callbackRequestFail(str, GeckoXAdapter.INVALID_BUCKET_ID);
                        break;
                    case 6:
                        createInnerGatewayRequestApiHandler.callbackRequestFail(str, "-2");
                        break;
                    default:
                        if (str != null) {
                            createInnerGatewayRequestApiHandler.callbackInternalError(str);
                            if (Unit.INSTANCE != null) {
                            }
                        }
                        CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler2 = createInnerGatewayRequestApiHandler;
                        createInnerGatewayRequestApiHandler2.callbackUnknownError(createInnerGatewayRequestApiHandler2.getApiName());
                        break;
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        if (Intrinsics.areEqual((LayoutTaskV2) aLambdaS572S0200000_47.l0, ((BlockingTaskQueue) aLambdaS572S0200000_47.l1).LIZ)) {
            ((BlockingTaskQueue) aLambdaS572S0200000_47.l1).LIZ = null;
        }
        ((BlockingTaskQueue) aLambdaS572S0200000_47.l1).LIZLLL.signal();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        ViewGroup viewGroup;
        C0BAJ c0bajFindExistSidebarRevisitView = ((SidebarRevisitServiceImpl) aLambdaS572S0200000_47.l1).findExistSidebarRevisitView((AbsSidebarRevisitService.AdType) aLambdaS572S0200000_47.l0);
        if (c0bajFindExistSidebarRevisitView != null) {
            c0bajFindExistSidebarRevisitView.setVisibility(8);
            ViewParent parent = c0bajFindExistSidebarRevisitView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0bajFindExistSidebarRevisitView);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        FollowConfirmationDialog followConfirmationDialog;
        FollowConfirmationDialog followConfirmationDialog2 = ((AwemeFollowServiceImpl) aLambdaS572S0200000_47.l1).accountDialog;
        if (followConfirmationDialog2 != null && followConfirmationDialog2.isShowing() && (followConfirmationDialog = ((AwemeFollowServiceImpl) aLambdaS572S0200000_47.l1).accountDialog) != null) {
            followConfirmationDialog.tryChangeFollowStatus((Boolean) aLambdaS572S0200000_47.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        C2228531C4a c2228531C4a = ((com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore) aLambdaS572S0200000_47.l1).LIZ;
        List cookies = (List) aLambdaS572S0200000_47.l0;
        c2228531C4a.getClass();
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        BdpLogger.i("MiniAppCookieDao", Integer.valueOf(cookies.size()));
        c2228531C4a.transaction(new ALambdaS931S0100000_47(cookies, (List<C2228541C4b>) 57));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        DynamicCardSnapshot dynamicCardSnapshot = (DynamicCardSnapshot) aLambdaS572S0200000_47.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state error! targetState=");
        sb.append((DynamicCardSnapshot.Companion.STATE) aLambdaS572S0200000_47.l0);
        dynamicCardSnapshot.LJIIL("state error", dynamicCardSnapshot.LJIIJ(StringBuilderCache.release(sb)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        LivePreviewView livePreviewView;
        AudioStatus.AudioStatusState audioStatusState = (AudioStatus.AudioStatusState) aLambdaS572S0200000_47.l0;
        if (audioStatusState == AudioStatus.AudioStatusState.PLAYING) {
            LivePreviewComponent livePreviewComponent = (LivePreviewComponent) aLambdaS572S0200000_47.l1;
            livePreviewComponent.mPagePause = true;
            LivePlayerComponentDelegate livePlayerComponentDelegate = livePreviewComponent.livePlayerComponentDelegate;
            if (livePlayerComponentDelegate != null) {
                livePlayerComponentDelegate.onPagePause(livePreviewComponent.getMiniAppContext());
            }
        } else if (audioStatusState == AudioStatus.AudioStatusState.PAUSE && ((LivePreviewComponent) aLambdaS572S0200000_47.l1).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && (livePreviewView = ((LivePreviewComponent) aLambdaS572S0200000_47.l1).livePreviewView) != null) {
            livePreviewView.onPageResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        C1C4Z c1c4z = ((MiniAppCookieStore) aLambdaS572S0200000_47.l1).LIZ;
        List cookies = (List) aLambdaS572S0200000_47.l0;
        c1c4z.getClass();
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        BdpLogger.i("MiniAppCookieDao", Integer.valueOf(cookies.size()));
        c1c4z.transaction(new ALambdaS931S0100000_47(cookies, (List<C2228541C4b>) 36));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("service_type", ((TEPayCenter) aLambdaS572S0200000_47.l0).getServiceType()).put("timestamp", ((TEPayCenter) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        MutableLiveData<BdpWindowSizeUpdate> mutableLiveData = new MutableLiveData<>();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get((View) aLambdaS572S0200000_47.l0);
        if (lifecycleOwner != null) {
            mutableLiveData.observe(lifecycleOwner, (BdpWindowSizeController) aLambdaS572S0200000_47.l1);
        } else {
            mutableLiveData.observeForever((BdpWindowSizeController) aLambdaS572S0200000_47.l1);
        }
        BdpViewConfigStore.INSTANCE.saveViewWindowSizeLiveData((View) aLambdaS572S0200000_47.l0, mutableLiveData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBackgroundColor: ");
        sb.append((Integer) aLambdaS572S0200000_47.l0);
        BdpLogger.d("BdpReader", StringBuilderCache.release(sb));
        C2222271Bra c2222271Bra = ((Reader) aLambdaS572S0200000_47.l1).getReaderClient().LIZ;
        if (c2222271Bra != null) {
            c2222271Bra.setBackgroundColor(((Integer) aLambdaS572S0200000_47.l0).intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadWhenEnter, elementId=");
        sb.append(((PageElement) aLambdaS572S0200000_47.l0).getElementId());
        sb.append(", already pass ");
        sb.append(((Number) ReaderSettingsHelper.LJIILL.getValue()).longValue());
        BdpLogger.i("PageFactory", StringBuilderCache.release(sb));
        PageFactory pageFactory = (PageFactory) aLambdaS572S0200000_47.l1;
        pageFactory.LJIIJ(pageFactory.LIZ.getApplicationContext(), (PageElement) aLambdaS572S0200000_47.l0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        String str;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_send_global_event_to_lynx", ((SendGlobalEventToLynxApiHandler) aLambdaS572S0200000_47.l1).getContext(), null, null);
        c473260IaPLIZ.LIZ.kv("event_name", ((C1C10) aLambdaS572S0200000_47.l0).LIZIZ);
        c473260IaPLIZ.LIZ.kv("data", ((C1C10) aLambdaS572S0200000_47.l0).LIZJ.toString());
        Boolean bool = ((C1C10) aLambdaS572S0200000_47.l0).LIZLLL;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.inMainProcess");
        if (bool.booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c473260IaPLIZ.LIZ.kv("in_main_process", str);
        c473260IaPLIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS572S0200000_47.l0;
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null) {
            ((SearchNovelHelper) aLambdaS572S0200000_47.l1).LIZJ(searchSynthesisBulletActivity, new C2217191BjO("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS572S0200000_47.l0;
        if ((fragmentActivity instanceof SearchSynthesisBulletActivity) && (searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity) != null) {
            ((SearchNovelHelper) aLambdaS572S0200000_47.l1).LIZJ(searchSynthesisBulletActivity, new C2217191BjO("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        AudioStatus.AudioStatusState audioStatusState = (AudioStatus.AudioStatusState) aLambdaS572S0200000_47.l0;
        CommonLivePlayer commonLivePlayer = null;
        if (audioStatusState == AudioStatus.AudioStatusState.PLAYING) {
            CommonLivePlayer commonLivePlayer2 = ((LivePlayerComponent) aLambdaS572S0200000_47.l1).mLivePlayer;
            if (commonLivePlayer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            } else {
                commonLivePlayer = commonLivePlayer2;
            }
            commonLivePlayer.onViewPause();
        } else if (audioStatusState == AudioStatus.AudioStatusState.PAUSE && ((LivePlayerComponent) aLambdaS572S0200000_47.l1).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            CommonLivePlayer commonLivePlayer3 = ((LivePlayerComponent) aLambdaS572S0200000_47.l1).mLivePlayer;
            if (commonLivePlayer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLivePlayer");
            } else {
                commonLivePlayer = commonLivePlayer3;
            }
            commonLivePlayer.onViewResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        AudioStatus.AudioStatusState audioStatusState = (AudioStatus.AudioStatusState) aLambdaS572S0200000_47.l0;
        if (audioStatusState == AudioStatus.AudioStatusState.PLAYING) {
            NativeVideoView nativeVideoView = ((VideoComponent) aLambdaS572S0200000_47.l1).nativeVideoView;
            Intrinsics.checkNotNull(nativeVideoView);
            nativeVideoView.onViewPause();
            NativeVideoView nativeVideoView2 = ((VideoComponent) aLambdaS572S0200000_47.l1).nativeVideoView;
            Intrinsics.checkNotNull(nativeVideoView2);
            nativeVideoView2.onViewStop();
        } else if (audioStatusState == AudioStatus.AudioStatusState.PAUSE && ((VideoComponent) aLambdaS572S0200000_47.l1).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            NativeVideoView nativeVideoView3 = ((VideoComponent) aLambdaS572S0200000_47.l1).nativeVideoView;
            Intrinsics.checkNotNull(nativeVideoView3);
            nativeVideoView3.onViewResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        boolean zClickModalDialogConfirmButton;
        if (ShowModalV2Experiment.INSTANCE.getEnable()) {
            ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(((RemoteDebugAutoTest) aLambdaS572S0200000_47.l1).getAppContext().getAppInfo().getAppId());
            if (modelAndActionSheetStackObtain != null) {
                zClickModalDialogConfirmButton = modelAndActionSheetStackObtain.clickModalDialogConfirmButton();
            }
            ((Ref.ObjectRef) aLambdaS572S0200000_47.l0).element = "confirmModal fail， errMessage = ModalDialog is null";
            BdpLogger.e("RemoteDebugAutoTest", "confirmModal fail， errMessage = ModalDialog is null");
            return Unit.INSTANCE;
        }
        zClickModalDialogConfirmButton = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).clickModalDialogConfirmButton();
        if (!zClickModalDialogConfirmButton) {
            ((Ref.ObjectRef) aLambdaS572S0200000_47.l0).element = "confirmModal fail， errMessage = ModalDialog is null";
            BdpLogger.e("RemoteDebugAutoTest", "confirmModal fail， errMessage = ModalDialog is null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        boolean zClickModalDialogCancelButton;
        if (ShowModalV2Experiment.INSTANCE.getEnable()) {
            ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(((RemoteDebugAutoTest) aLambdaS572S0200000_47.l1).getAppContext().getAppInfo().getAppId());
            if (modelAndActionSheetStackObtain != null) {
                zClickModalDialogCancelButton = modelAndActionSheetStackObtain.clickModalDialogCancelButton();
            }
            ((Ref.ObjectRef) aLambdaS572S0200000_47.l0).element = "cancelModal fail， errMessage = ModalDialog is null";
            BdpLogger.e("RemoteDebugAutoTest", "cancelModal fail， errMessage = ModalDialog is null");
            return Unit.INSTANCE;
        }
        zClickModalDialogCancelButton = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).clickModalDialogCancelButton();
        if (!zClickModalDialogCancelButton) {
            ((Ref.ObjectRef) aLambdaS572S0200000_47.l0).element = "cancelModal fail， errMessage = ModalDialog is null";
            BdpLogger.e("RemoteDebugAutoTest", "cancelModal fail， errMessage = ModalDialog is null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TEDrawADMannorShowResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TEDrawADMannorShowResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TEDrawADMannorShowResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("type", ((TEDrawADMannorShowResult) aLambdaS572S0200000_47.l0).getShowType()).put("timestamp", ((TEDrawADMannorShowResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TEDrawADPlayResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TEDrawADPlayResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TEDrawADPlayResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("duration", ((TEDrawADPlayResult) aLambdaS572S0200000_47.l0).getDuration()).put("type", ((TEDrawADPlayResult) aLambdaS572S0200000_47.l0).getPlayType()).put("timestamp", ((TEDrawADPlayResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TEDrawADRequestResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TEDrawADRequestResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TEDrawADRequestResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("duration", ((TEDrawADRequestResult) aLambdaS572S0200000_47.l0).getDuration()).put("timestamp", ((TEDrawADRequestResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TEDrawADShowResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TEDrawADShowResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TEDrawADShowResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("type", ((TEDrawADShowResult) aLambdaS572S0200000_47.l0).getShowType()).put("has_request_cache", ((TEDrawADShowResult) aLambdaS572S0200000_47.l0).getHasRequestCache()).put("has_preload_cache", ((TEDrawADShowResult) aLambdaS572S0200000_47.l0).getHasPreloadCache()).put("timestamp", ((TEDrawADShowResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TEFlowADRequestResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TEFlowADRequestResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TEFlowADRequestResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("duration", ((TEFlowADRequestResult) aLambdaS572S0200000_47.l0).getDuration()).put("timestamp", ((TEFlowADRequestResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TEFlowADShowResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TEFlowADShowResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TEFlowADShowResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("flow_ad_id", ((TEFlowADShowResult) aLambdaS572S0200000_47.l0).getFlowAdId()).put("timestamp", ((TEFlowADShowResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TEInterstitialADRequestResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TEInterstitialADRequestResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TEInterstitialADRequestResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("duration", ((TEInterstitialADRequestResult) aLambdaS572S0200000_47.l0).getDuration()).put("timestamp", ((TEInterstitialADRequestResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        if (!Intrinsics.areEqual(((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorType(), "D") && !Intrinsics.areEqual(((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorType(), "U") && !Intrinsics.areEqual(((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorMsg(), "no ad data") && !Intrinsics.areEqual(((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorMsg(), "The interstitial advertisement for current adUnitId hasn't completed loading") && !Intrinsics.areEqual(((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorMsg(), "ad not found") && !Intrinsics.areEqual(((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorMsg(), "request ad failed")) {
            CTCollectorDelegateStat cTCollectorDelegateStat = (CTCollectorDelegateStat) aLambdaS572S0200000_47.l1;
            cTCollectorDelegateStat.setCount(cTCollectorDelegateStat.getCount() + 1);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_type", ((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorType()).put("err_msg", ((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("timestamp", ((TEInterstitialADShowResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("err_code", ((TEPayResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TEPayResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("service_type", ((TEPayResult) aLambdaS572S0200000_47.l0).getServiceType()).put("timestamp", ((TEPayResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TERewardVideoADRequestResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TERewardVideoADRequestResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TERewardVideoADRequestResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("duration", ((TERewardVideoADRequestResult) aLambdaS572S0200000_47.l0).getDuration()).put("timestamp", ((TERewardVideoADRequestResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("ad_unit_id", ((TERewardVideoADShowResult) aLambdaS572S0200000_47.l0).getAdUnitId()).put("err_code", ((TERewardVideoADShowResult) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TERewardVideoADShowResult) aLambdaS572S0200000_47.l0).getErrorMsg()).put("timestamp", ((TERewardVideoADShowResult) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        return TuplesKt.to(((CTCollectorDelegateStat) aLambdaS572S0200000_47.l1).getName(), new JSONObject().put("err_code", ((TESplashADBase) aLambdaS572S0200000_47.l0).getErrorCode()).put("err_msg", ((TESplashADBase) aLambdaS572S0200000_47.l0).getErrorMsg()).put("duration", ((TESplashADBase) aLambdaS572S0200000_47.l0).getDuration()).put("timestamp", ((TESplashADBase) aLambdaS572S0200000_47.l0).getTimestamp()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Activity activity = (Activity) aLambdaS572S0200000_47.l0;
        Uri uri = Uri.parse(((PopupDialog) aLambdaS572S0200000_47.l1).LIZIZ.LJFF);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(bdpBulletContext.schema)");
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        final PopupDialog popupDialog = (PopupDialog) aLambdaS572S0200000_47.l1;
        Bundle bundle = new Bundle();
        bundle.putString("__x_session_id", popupDialog.LIZIZ.LIZ);
        routerOpenConfig.setBundle(bundle);
        routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.1ByY
            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onLoadSuccess(IBulletUIComponent component) {
                Intrinsics.checkNotNullParameter(component, "component");
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onClose(IBulletUIComponent component) {
                Intrinsics.checkNotNullParameter(component, "component");
                PopupDialog popupDialog2 = popupDialog;
                popupDialog2.LIZJ = false;
                Function0<Unit> function0 = popupDialog2.LJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onOpen(IBulletUIComponent component) {
                Intrinsics.checkNotNullParameter(component, "component");
                PopupDialog popupDialog2 = popupDialog;
                popupDialog2.LIZJ = true;
                Function0<Unit> function0 = popupDialog2.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Function1<? super Throwable, Unit> function1 = popupDialog.LJI;
                if (function1 != null) {
                    function1.invoke(throwable);
                }
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(popupDialog.LIZIZ.LJIIIZ);
        routerOpenConfig.setGlobalProps(linkedHashMap);
        if (bulletSdk.open(activity, uri, routerOpenConfig, "miniapp")) {
            PopupDialog popupDialog2 = (PopupDialog) aLambdaS572S0200000_47.l1;
            Function1<? super String, Unit> function1 = popupDialog2.LJFF;
            if (function1 != null) {
                function1.invoke(popupDialog2.LIZIZ.LIZ);
            }
        } else {
            Function1<? super Throwable, Unit> function12 = ((PopupDialog) aLambdaS572S0200000_47.l1).LJI;
            if (function12 != null) {
                function12.invoke(new Throwable("load fail"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbstractC2211121BZb) aLambdaS572S0200000_47.l0).LIZIZ);
        sb.append('_');
        sb.append(((AbstractC2211121BZb) aLambdaS572S0200000_47.l0).LIZJ);
        final String strRelease = StringBuilderCache.release(sb);
        AbstractC2211121BZb abstractC2211121BZb = (AbstractC2211121BZb) aLambdaS572S0200000_47.l0;
        if (abstractC2211121BZb instanceof C2211111BZa) {
            final Stack<AbstractC2211121BZb> stack = ((LivePromotionListRepositoryMonitor) aLambdaS572S0200000_47.l1).LIZIZ.get(strRelease);
            if (stack != null) {
                final LivePromotionListRepositoryMonitor livePromotionListRepositoryMonitor = (LivePromotionListRepositoryMonitor) aLambdaS572S0200000_47.l1;
                livePromotionListRepositoryMonitor.getClass();
                if (!stack.empty() && stack.size() > 1) {
                    LivePromotionListRepositoryMonitor.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.monitor.LivePromotionListRepositoryMonitor$processMonitorStack$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            String str;
                            AbstractC2211121BZb abstractC2211121BZbPop = stack.pop();
                            if (abstractC2211121BZbPop instanceof C2211131BZc) {
                                str = ((C2211131BZc) abstractC2211121BZbPop).LJ;
                            } else {
                                str = "show";
                            }
                            String str2 = abstractC2211121BZbPop.LIZIZ;
                            long j = abstractC2211121BZbPop.LIZ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            C622230OLy c622230OLy = new C622230OLy("livesdk_live_list_stream_duration", BaseParamsKt.orEmpty((AbsBaseParams) livePromotionListRepositoryMonitor.LIZ.getValue()));
                            Map<String, String> map = abstractC2211121BZbPop.LIZLLL;
                            if (map != null && (!map.isEmpty())) {
                                c622230OLy.LIZLLL(map);
                            }
                            long j2 = j;
                            while (!stack.isEmpty()) {
                                AbstractC2211121BZb abstractC2211121BZbPop2 = stack.pop();
                                Map<String, String> map2 = abstractC2211121BZbPop2.LIZLLL;
                                if (map2 != null && (!map2.isEmpty())) {
                                    c622230OLy.LIZLLL(map2);
                                }
                                if (abstractC2211121BZbPop2 instanceof C2211111BZa) {
                                    linkedHashMap.put(str, Long.valueOf(j2 - abstractC2211121BZbPop2.LIZ));
                                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("stage_");
                                        sb2.append((String) entry.getKey());
                                        arrayList.add(TuplesKt.to(StringBuilderCache.release(sb2), String.valueOf(((Number) entry.getValue()).longValue())));
                                    }
                                    c622230OLy.LIZLLL(MapsKt__MapsKt.toMap(arrayList));
                                    c622230OLy.LIZIZ(j - abstractC2211121BZbPop2.LIZ, "duration");
                                    c622230OLy.LIZJ(Scene.SCENE_SERVICE, str2);
                                    c622230OLy.LJII(null);
                                    livePromotionListRepositoryMonitor.LIZIZ.remove(strRelease);
                                } else if (abstractC2211121BZbPop2 instanceof C2211131BZc) {
                                    C2211131BZc c2211131BZc = (C2211131BZc) abstractC2211121BZbPop2;
                                    linkedHashMap.put(str, Long.valueOf(j2 - c2211131BZc.LIZ));
                                    str = c2211131BZc.LJ;
                                    j2 = c2211131BZc.LIZ;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            LruCache<String, Stack<AbstractC2211121BZb>> lruCache = ((LivePromotionListRepositoryMonitor) aLambdaS572S0200000_47.l1).LIZIZ;
            Stack<AbstractC2211121BZb> stack2 = new Stack<>();
            stack2.push((AbstractC2211121BZb) aLambdaS572S0200000_47.l0);
            lruCache.put(strRelease, stack2);
        } else if (abstractC2211121BZb instanceof C2211131BZc) {
            Stack<AbstractC2211121BZb> stack3 = ((LivePromotionListRepositoryMonitor) aLambdaS572S0200000_47.l1).LIZIZ.get(strRelease);
            if (stack3 != null) {
                stack3.push((AbstractC2211121BZb) aLambdaS572S0200000_47.l0);
            }
        } else if (abstractC2211121BZb instanceof C1BZZ) {
            final Stack<AbstractC2211121BZb> stack4 = ((LivePromotionListRepositoryMonitor) aLambdaS572S0200000_47.l1).LIZIZ.get(strRelease);
            if (stack4 != null) {
                AbstractC2211121BZb abstractC2211121BZb2 = (AbstractC2211121BZb) aLambdaS572S0200000_47.l0;
                final LivePromotionListRepositoryMonitor livePromotionListRepositoryMonitor2 = (LivePromotionListRepositoryMonitor) aLambdaS572S0200000_47.l1;
                stack4.push(abstractC2211121BZb2);
                livePromotionListRepositoryMonitor2.getClass();
                if (!stack4.empty() && stack4.size() > 1) {
                    LivePromotionListRepositoryMonitor.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.monitor.LivePromotionListRepositoryMonitor$processMonitorStack$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            String str;
                            AbstractC2211121BZb abstractC2211121BZbPop = stack4.pop();
                            if (abstractC2211121BZbPop instanceof C2211131BZc) {
                                str = ((C2211131BZc) abstractC2211121BZbPop).LJ;
                            } else {
                                str = "show";
                            }
                            String str2 = abstractC2211121BZbPop.LIZIZ;
                            long j = abstractC2211121BZbPop.LIZ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            C622230OLy c622230OLy = new C622230OLy("livesdk_live_list_stream_duration", BaseParamsKt.orEmpty((AbsBaseParams) livePromotionListRepositoryMonitor2.LIZ.getValue()));
                            Map<String, String> map = abstractC2211121BZbPop.LIZLLL;
                            if (map != null && (!map.isEmpty())) {
                                c622230OLy.LIZLLL(map);
                            }
                            long j2 = j;
                            while (!stack4.isEmpty()) {
                                AbstractC2211121BZb abstractC2211121BZbPop2 = stack4.pop();
                                Map<String, String> map2 = abstractC2211121BZbPop2.LIZLLL;
                                if (map2 != null && (!map2.isEmpty())) {
                                    c622230OLy.LIZLLL(map2);
                                }
                                if (abstractC2211121BZbPop2 instanceof C2211111BZa) {
                                    linkedHashMap.put(str, Long.valueOf(j2 - abstractC2211121BZbPop2.LIZ));
                                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("stage_");
                                        sb2.append((String) entry.getKey());
                                        arrayList.add(TuplesKt.to(StringBuilderCache.release(sb2), String.valueOf(((Number) entry.getValue()).longValue())));
                                    }
                                    c622230OLy.LIZLLL(MapsKt__MapsKt.toMap(arrayList));
                                    c622230OLy.LIZIZ(j - abstractC2211121BZbPop2.LIZ, "duration");
                                    c622230OLy.LIZJ(Scene.SCENE_SERVICE, str2);
                                    c622230OLy.LJII(null);
                                    livePromotionListRepositoryMonitor2.LIZIZ.remove(strRelease);
                                } else if (abstractC2211121BZbPop2 instanceof C2211131BZc) {
                                    C2211131BZc c2211131BZc = (C2211131BZc) abstractC2211121BZbPop2;
                                    linkedHashMap.put(str, Long.valueOf(j2 - c2211131BZc.LIZ));
                                    str = c2211131BZc.LJ;
                                    j2 = c2211131BZc.LIZ;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            ((LivePromotionListRepositoryMonitor) aLambdaS572S0200000_47.l1).LIZIZ.remove(strRelease);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS572S0200000_47 r7) throws org.json.JSONException {
        /*
            java.lang.Object r4 = r7.l1
            com.bytedance.bdp.cpapi.impl.handler.innerability.SentryReportApiHandler r4 = (com.bytedance.bdp.cpapi.impl.handler.innerability.SentryReportApiHandler) r4
            java.lang.Object r7 = r7.l0
            X.1C17 r7 = (X.C1C17) r7
            r4.getClass()
            com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders$Builder r2 = new com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders$Builder
            r2.<init>()
            com.bytedance.bdp.bdpbase.util.JsonUtils$Companion r1 = com.bytedance.bdp.bdpbase.util.JsonUtils.Companion
            java.lang.String r0 = r7.LJ
            org.json.JSONObject r0 = r1.safeToJsonObj(r0)
            r2.setHeaders(r0)
            com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders r6 = r2.build()
            com.bytedance.bdp.appbase.network.mime.StringRequestBody r5 = new com.bytedance.bdp.appbase.network.mime.StringRequestBody
            org.json.JSONObject r2 = r7.LIZLLL
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4.LIZ
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService> r0 = com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService r0 = (com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService) r0
            java.lang.String r1 = r0.getOpenId()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L9e
            if (r2 != 0) goto L3e
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        L3e:
            java.lang.String r0 = r4.LIZJ
            r2.put(r0, r1)
        L43:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4.LIZ
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService> r0 = com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService r0 = (com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService) r0
            java.lang.String r1 = r0.getCurRouteId()
            java.lang.String r0 = "route_id"
            r2.put(r0, r1)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            if (r0 != 0) goto L5e
        L5c:
            java.lang.String r0 = ""
        L5e:
            r5.<init>(r0)
            com.bytedance.bdp.appbase.network.BdpNetRequest$Builder r3 = new com.bytedance.bdp.appbase.network.BdpNetRequest$Builder
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = r4.LIZ
            java.lang.String r1 = r7.LIZIZ
            java.lang.String r0 = "paramParser.url"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.bdp.appbase.network.BdpFromSource r0 = com.bytedance.bdp.appbase.network.BdpFromSource.sentry
            r3.<init>(r2, r1, r0)
            com.bytedance.bdp.appbase.network.BdpRequestType r0 = com.bytedance.bdp.appbase.network.BdpRequestType.HOST
            r3.requestLibType(r0)
            r3.setHeaders(r6)
            java.lang.String r1 = r7.LIZJ
            java.lang.String r0 = "paramParser.method"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.method(r1, r5)
            com.bytedance.bdp.appbase.network.BdpNetRequest r2 = r3.build()
            com.bytedance.bdp.appbase.network.BdpNetworkManager$Companion r1 = com.bytedance.bdp.appbase.network.BdpNetworkManager.Companion
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.LIZ
            android.app.Application r0 = r0.getApplicationContext()
            com.bytedance.bdp.appbase.network.BdpNetworkManager r1 = r1.with(r0)
            X.1C19 r0 = new X.1C19
            r0.<init>()
            r1.queueRequest(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9e:
            if (r2 == 0) goto L5c
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS572S0200000_47.invoke$16(kotlin.jvm.internal.ALambdaS572S0200000_47):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws Throwable {
        FestivalGuideService festivalGuideService = (FestivalGuideService) aLambdaS572S0200000_47.l1;
        BdpAppContext context = ((FestivalGuideService) aLambdaS572S0200000_47.l1).getContext();
        Context context2 = ((FrameLayout) aLambdaS572S0200000_47.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "rootLayout.context");
        festivalGuideService.setMCloseArea(new FloatBallCloseLayout(context, context2));
        ((FrameLayout) aLambdaS572S0200000_47.l0).addView(((FestivalGuideService) aLambdaS572S0200000_47.l1).getMCloseArea());
        BdpFloatBallConfig bdpFloatBallConfig = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((FestivalGuideService) aLambdaS572S0200000_47.l1).getContext().getApplicationContext()), R.layout.__res_0x7f0d2595, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.minigame.merge.app.minigame.business.social.center.festival.LuckyBagFloatLayout");
        LuckyBagFloatLayout luckyBagFloatLayout = (LuckyBagFloatLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        FestivalGuideService festivalGuideService2 = (FestivalGuideService) aLambdaS572S0200000_47.l1;
        FestivalViewStatus festivalViewStatus = FestivalViewStatus.RIGHT;
        BdpAppContext context3 = festivalGuideService2.getContext();
        AbsFloatViewDelegate.Property property = new AbsFloatViewDelegate.Property(1, CameraPositionSearchWaitTime.DEFAULT, 0, 0);
        AbsFloatViewDelegate.Property propertyCopy = property.copy(property.allowAttach, 250, property.fallRMargin, property.fallLMargin);
        String str = ((FestivalGuideService) aLambdaS572S0200000_47.l1).centerLink;
        Intrinsics.checkNotNull(str);
        String str2 = ((FestivalGuideService) aLambdaS572S0200000_47.l1).centerType;
        Intrinsics.checkNotNull(str2);
        String str3 = ((FestivalGuideService) aLambdaS572S0200000_47.l1).iconUrl;
        Intrinsics.checkNotNull(str3);
        BdpFloatBallConfig bdpFloatBallConfig2 = ((FestivalGuideService) aLambdaS572S0200000_47.l1).mConfig;
        if (bdpFloatBallConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        } else {
            bdpFloatBallConfig = bdpFloatBallConfig2;
        }
        festivalGuideService2.setMHelper(new FestivalGuideHelper((FrameLayout) aLambdaS572S0200000_47.l0, luckyBagFloatLayout, festivalViewStatus, 0.33333334f, context3, propertyCopy, str2, str, str3, bdpFloatBallConfig.getIconType()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS572S0200000_47 r10) throws java.lang.InterruptedException {
        /*
            java.lang.Object r4 = r10.l1
            com.dragon.reader.lib.task.v2.BlockingTaskQueue r4 = (com.dragon.reader.lib.task.v2.BlockingTaskQueue) r4
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r3 = r4.LIZ
            if (r3 != 0) goto L12
            java.lang.Object r0 = r10.l0
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = (com.dragon.reader.lib.task.v2.LayoutTaskV2) r0
            r4.LIZ(r0)
        Lf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L12:
            java.lang.Object r2 = r10.l0
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r2 = (com.dragon.reader.lib.task.v2.LayoutTaskV2) r2
            com.dragon.reader.lib.model.LayoutType r0 = r2.LJIIIZ
            com.dragon.reader.lib.model.LayoutType r1 = com.dragon.reader.lib.model.LayoutType.RE_LOAD
            if (r0 != r1) goto Lba
            com.dragon.reader.lib.model.LayoutType r0 = r3.LJIIIZ
            if (r0 == r1) goto Lba
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = r4.LIZIZ
            if (r0 == 0) goto L27
            r0.LIZ()
        L27:
            r4.LIZIZ = r2
            long r8 = android.os.SystemClock.elapsedRealtime()
        L2d:
            java.lang.Object r1 = r10.l1
            com.dragon.reader.lib.task.v2.BlockingTaskQueue r1 = (com.dragon.reader.lib.task.v2.BlockingTaskQueue) r1
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = r1.LIZ
            r7 = 0
            r6 = 1
            if (r0 == 0) goto L81
            java.util.concurrent.locks.Condition r3 = r1.LIZLLL     // Catch: java.lang.InterruptedException -> L70
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L70
            r0 = 2
            r3.await(r0, r2)     // Catch: java.lang.InterruptedException -> L70
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.InterruptedException -> L70
            long r4 = r4 - r8
            r0 = 10000(0x2710, float:1.4013E-41)
            long r1 = (long) r0     // Catch: java.lang.InterruptedException -> L70
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.InterruptedException -> L70
            java.lang.Object r0 = r10.l0     // Catch: java.lang.InterruptedException -> L70
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = (com.dragon.reader.lib.task.v2.LayoutTaskV2) r0     // Catch: java.lang.InterruptedException -> L70
            r1.append(r0)     // Catch: java.lang.InterruptedException -> L70
            java.lang.String r0 = " blocked for %d seconds"
            r1.append(r0)     // Catch: java.lang.InterruptedException -> L70
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.InterruptedException -> L70
            java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch: java.lang.InterruptedException -> L70
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0     // Catch: java.lang.InterruptedException -> L70
            long r4 = r4 / r0
            java.lang.Long r0 = java.lang.Long.valueOf(r4)     // Catch: java.lang.InterruptedException -> L70
            r2[r7] = r0     // Catch: java.lang.InterruptedException -> L70
            com.dragon.reader.lib.util.ReaderLog.e(r3, r2)     // Catch: java.lang.InterruptedException -> L70
            goto L2d
        L70:
            java.lang.Object r0 = r10.l1
            com.dragon.reader.lib.task.v2.BlockingTaskQueue r0 = (com.dragon.reader.lib.task.v2.BlockingTaskQueue) r0
            java.util.concurrent.locks.Condition r0 = r0.LIZLLL
            r0.signal()
            java.lang.Object r0 = r10.l0
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = (com.dragon.reader.lib.task.v2.LayoutTaskV2) r0
            r0.LIZ()
            goto Lf
        L81:
            java.lang.Object r0 = r10.l0
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = (com.dragon.reader.lib.task.v2.LayoutTaskV2) r0
            java.util.concurrent.atomic.AtomicReference<com.dragon.reader.lib.task.v2.LayoutTaskV2$State> r0 = r0.LIZLLL
            java.lang.Object r1 = r0.get()
            com.dragon.reader.lib.task.v2.LayoutTaskV2$State r0 = com.dragon.reader.lib.task.v2.LayoutTaskV2.State.Terminated
            if (r1 == r0) goto Laf
            java.lang.Object r2 = r10.l1
            com.dragon.reader.lib.task.v2.BlockingTaskQueue r2 = (com.dragon.reader.lib.task.v2.BlockingTaskQueue) r2
            java.lang.Object r1 = r10.l0
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r1 = (com.dragon.reader.lib.task.v2.LayoutTaskV2) r1
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = r2.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Laf
            r0 = 0
            r2.LIZIZ = r0
            java.lang.Object r1 = r10.l1
            com.dragon.reader.lib.task.v2.BlockingTaskQueue r1 = (com.dragon.reader.lib.task.v2.BlockingTaskQueue) r1
            java.lang.Object r0 = r10.l0
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = (com.dragon.reader.lib.task.v2.LayoutTaskV2) r0
            r1.LIZ(r0)
            goto Lf
        Laf:
            java.lang.Object r0 = r10.l1
            com.dragon.reader.lib.task.v2.BlockingTaskQueue r0 = (com.dragon.reader.lib.task.v2.BlockingTaskQueue) r0
            java.util.concurrent.locks.Condition r0 = r0.LIZLLL
            r0.signal()
            goto Lf
        Lba:
            r3.LIZ()
            java.lang.Object r1 = r10.l1
            com.dragon.reader.lib.task.v2.BlockingTaskQueue r1 = (com.dragon.reader.lib.task.v2.BlockingTaskQueue) r1
            java.lang.Object r0 = r10.l0
            com.dragon.reader.lib.task.v2.LayoutTaskV2 r0 = (com.dragon.reader.lib.task.v2.LayoutTaskV2) r0
            r1.LIZ(r0)
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS572S0200000_47.invoke$25(kotlin.jvm.internal.ALambdaS572S0200000_47):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS572S0200000_47 aLambdaS572S0200000_47) {
        int iOptInt;
        String appId = ((BdpAppContext) aLambdaS572S0200000_47.l0).getAppInfo().getAppId();
        long j = 52428800;
        if (appId == null) {
            return 52428800L;
        }
        JSONObject gameUserDirLimitConfig = ((FileServiceImpl) aLambdaS572S0200000_47.l1).getGameUserDirLimitConfig();
        if (gameUserDirLimitConfig != null) {
            iOptInt = gameUserDirLimitConfig.optInt(appId, -1);
        } else {
            iOptInt = -1;
        }
        if (iOptInt != -1) {
            return Long.valueOf(iOptInt * Config.DEFAULT_MAX_FILE_LENGTH);
        }
        if (((FileServiceImpl) aLambdaS572S0200000_47.l1).getGlobalGameUserDirLimit() != -1) {
            return Long.valueOf(((FileServiceImpl) aLambdaS572S0200000_47.l1).getGlobalGameUserDirLimit() * Config.DEFAULT_MAX_FILE_LENGTH);
        }
        if (((FileServiceImpl) aLambdaS572S0200000_47.l1).getNewSizeSwitch() || ((FileServiceImpl) aLambdaS572S0200000_47.l1).getGameWhiteList().contains(appId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("advance user size switch (");
            sb.append(((FileServiceImpl) aLambdaS572S0200000_47.l1).getNewSizeSwitch());
            sb.append(')');
            BdpLogger.d("FileService", StringBuilderCache.release(sb));
            j = 209715200;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(appId);
        sb2.append(" use size: ");
        sb2.append(j);
        BdpLogger.d("FileService", StringBuilderCache.release(sb2));
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws JSONException {
        if (Intrinsics.areEqual(((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).d.LJII, "detail") && ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).d.LIZIZ.length() > 0) {
            ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).d.LJI = 7;
        }
        ((JSONObject) aLambdaS572S0200000_47.l0).put("result", ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).d.LJFF ? 1 : 0);
        ((JSONObject) aLambdaS572S0200000_47.l0).put("error_code", ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).d.LJI);
        ((JSONObject) aLambdaS572S0200000_47.l0).put("timing", ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).d.LJIIIZ);
        ((JSONObject) aLambdaS572S0200000_47.l0).put("type", ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).d.LJII);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_result", (JSONObject) aLambdaS572S0200000_47.l0, "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt", "com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt$JsExecutionTask$run$4", "invoke", "()V", "0");
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        String str = ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).a;
        c2218291BlA.getClass();
        C2218291BlA.LJJ(1, str, "transcode_process_total", false);
        VideoPreTranscodeHelperOpt.JsExecutionTask jsExecutionTask = (VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1;
        C2218291BlA.LJIJI(jsExecutionTask.d.LJI, 1, jsExecutionTask.a);
        VideoPreTranscodeHelperOpt.LIZ(((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS572S0200000_47.l1).d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS572S0200000_47 aLambdaS572S0200000_47) throws Throwable {
        LivePreviewView livePreviewView = (LivePreviewView) aLambdaS572S0200000_47.l1;
        final View view = livePreviewView.livePlayerView;
        if (!(view instanceof RelativeLayout)) {
            BdpLogger.w("api_LivePreviewView", "livePlayerView is not RelativeLayout");
        } else if (((C2230191CAk) aLambdaS572S0200000_47.l0).LIZIZ != null) {
            LivePlayerComponentDelegate livePlayerComponentDelegate = livePreviewView.getLivePlayerComponentDelegate();
            String str = ((C2230191CAk) aLambdaS572S0200000_47.l0).LIZIZ;
            Intrinsics.checkNotNull(str);
            livePlayerComponentDelegate.play(str);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((LivePreviewView) aLambdaS572S0200000_47.l1).getViewParent().getContext()), R.layout.__res_0x7f0d24f2, (ViewGroup) view, false);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            viewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$showLivePreviewPanel$1$1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), DensityUtil.dip2px(view2.getContext(), 8.0f));
                }
            });
            viewGroup.setClipToOutline(true);
            viewGroup.setElevation(DensityUtil.dip2px(viewGroup.getContext(), 0.7f));
            viewGroup.setVisibility(0);
            viewGroup.setAlpha(0.0f);
            view.animate().alpha(1.0f).setDuration(300L).start();
            String str2 = ((LivePreviewView) aLambdaS572S0200000_47.l1).getWrap().title;
            if (str2 != null && str2.length() != 0) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q4n)).setText(((LivePreviewView) aLambdaS572S0200000_47.l1).getWrap().title);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q4j);
            final LivePreviewView livePreviewView2 = (LivePreviewView) aLambdaS572S0200000_47.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$showLivePreviewPanel$1$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                }

                public final void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$2__onClick$___twin___(View view2) {
                    ViewPropertyAnimator duration = view.animate().alpha(0.0f).setDuration(300L);
                    final View view3 = view;
                    final LivePreviewView livePreviewView3 = livePreviewView2;
                    duration.withEndAction(new Runnable() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$showLivePreviewPanel$1$2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            view3.setVisibility(8);
                            livePreviewView3.getLivePreviewComponent().destroy();
                        }
                    }).start();
                    livePreviewView2.reporter.reportLivePreviewClick("close");
                }

                public static void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LivePreviewView$showLivePreviewPanel$1$2 livePreviewView$showLivePreviewPanel$1$2, View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePreviewView$showLivePreviewPanel$1$2, view2);
                    } else {
                        OperateMonitor.onClick(view2, livePreviewView$showLivePreviewPanel$1$2.getClass().getName());
                        com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePreviewView$showLivePreviewPanel$1$2, view2);
                    }
                }

                public static void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LivePreviewView$showLivePreviewPanel$1$2 livePreviewView$showLivePreviewPanel$1$2, View view2) {
                    String simpleName;
                    livePreviewView$showLivePreviewPanel$1$2.com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$2__onClick$___twin___(view2);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(livePreviewView$showLivePreviewPanel$1$2.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.livepreview.v.LivePreviewView$showLivePreviewPanel$1$2", "com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ((LivePreviewView) aLambdaS572S0200000_47.l1).soundView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q4m);
            ImageView imageView = ((LivePreviewView) aLambdaS572S0200000_47.l1).soundView;
            if (imageView != null) {
                imageView.setTag(R.id.q4m, Boolean.TRUE);
            }
            final LivePreviewView livePreviewView3 = (LivePreviewView) aLambdaS572S0200000_47.l1;
            ImageView imageView2 = livePreviewView3.soundView;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$showLivePreviewPanel$1$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                    }

                    public final void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$3__onClick$___twin___(View view2) {
                        Object tag;
                        ImageView imageView3 = livePreviewView3.soundView;
                        if (imageView3 != null) {
                            tag = imageView3.getTag(R.id.q4m);
                        } else {
                            tag = null;
                        }
                        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
                        livePreviewView3.onSoundViewClick(!((Boolean) tag).booleanValue());
                    }

                    public static void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LivePreviewView$showLivePreviewPanel$1$3 livePreviewView$showLivePreviewPanel$1$3, View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePreviewView$showLivePreviewPanel$1$3, view2);
                        } else {
                            OperateMonitor.onClick(view2, livePreviewView$showLivePreviewPanel$1$3.getClass().getName());
                            com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePreviewView$showLivePreviewPanel$1$3, view2);
                        }
                    }

                    public static void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LivePreviewView$showLivePreviewPanel$1$3 livePreviewView$showLivePreviewPanel$1$3, View view2) {
                        String simpleName;
                        livePreviewView$showLivePreviewPanel$1$3.com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$3__onClick$___twin___(view2);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(livePreviewView$showLivePreviewPanel$1$3.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.livepreview.v.LivePreviewView$showLivePreviewPanel$1$3", "com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q4k);
            final C2230191CAk c2230191CAk = (C2230191CAk) aLambdaS572S0200000_47.l0;
            final LivePreviewView livePreviewView4 = (LivePreviewView) aLambdaS572S0200000_47.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$showLivePreviewPanel$1$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                }

                public final void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$4__onClick$___twin___(View view2) {
                    String str3 = c2230191CAk.LIZ;
                    if (str3 != null) {
                        livePreviewView4.controller.openSchema(str3);
                    }
                    livePreviewView4.reporter.reportLivePreviewClick("live_cell_card");
                    livePreviewView4.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewJumpIntoLiveRoomEvent());
                }

                public static void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LivePreviewView$showLivePreviewPanel$1$4 livePreviewView$showLivePreviewPanel$1$4, View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePreviewView$showLivePreviewPanel$1$4, view2);
                    } else {
                        OperateMonitor.onClick(view2, livePreviewView$showLivePreviewPanel$1$4.getClass().getName());
                        com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePreviewView$showLivePreviewPanel$1$4, view2);
                    }
                }

                public static void com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LivePreviewView$showLivePreviewPanel$1$4 livePreviewView$showLivePreviewPanel$1$4, View view2) {
                    String simpleName;
                    livePreviewView$showLivePreviewPanel$1$4.com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$4__onClick$___twin___(view2);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(livePreviewView$showLivePreviewPanel$1$4.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.livepreview.v.LivePreviewView$showLivePreviewPanel$1$4", "com_tt_miniapp_component_nativeview_livepreview_view_LivePreviewView$showLivePreviewPanel$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ((LivePreviewView) aLambdaS572S0200000_47.l1).getLivePlayerComponentDelegate().setMuteState(true);
            ((LivePreviewView) aLambdaS572S0200000_47.l1).reporter.reportLivePreviewShow();
            ((LivePreviewView) aLambdaS572S0200000_47.l1).getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewShowLiveRoomEvent());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(SentryReportApiHandler sentryReportApiHandler, C1C17 c1c17, int i) {
        super(0);
        this.$t = i;
        this.l1 = sentryReportApiHandler;
        this.l0 = c1c17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler, AbsCreateInnerGatewayRequestApiHandler.ParamParser paramParser, int i) {
        super(0);
        this.$t = i;
        this.l1 = createInnerGatewayRequestApiHandler;
        this.l0 = paramParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(SidebarRevisitServiceImpl sidebarRevisitServiceImpl, AbsSidebarRevisitService.AdType adType, int i) {
        super(0);
        this.$t = i;
        this.l1 = sidebarRevisitServiceImpl;
        this.l0 = adType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler, C1C5E c1c5e, int i) {
        super(0);
        this.$t = i;
        this.l1 = createInnerGatewayRequestApiHandler;
        this.l0 = c1c5e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(LivePreviewView livePreviewView, C2230191CAk c2230191CAk, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePreviewView;
        this.l0 = c2230191CAk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(RPAppbarBehavior rPAppbarBehavior, AppBarLayout appBarLayout, int i) {
        super(0);
        this.$t = i;
        this.l1 = rPAppbarBehavior;
        this.l0 = appBarLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(MiniAppBulletCard miniAppBulletCard, C2226651Bye c2226651Bye, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppBulletCard;
        this.l0 = c2226651Bye;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS572S0200000_47(CallContainerApiHandler callContainerApiHandler, AbsCallContainerApiHandler.ParamParser paramParser, int i) {
        super(0);
        this.$t = i;
        this.l1 = callContainerApiHandler;
        this.l0 = paramParser;
    }
}
