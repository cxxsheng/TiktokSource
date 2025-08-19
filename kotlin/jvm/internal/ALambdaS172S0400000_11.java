package kotlin.jvm.internal;

import X.C0IX5;
import X.C0IX6;
import X.C0JOS;
import X.C0JOV;
import X.C0JOY;
import X.C0JOZ;
import X.C18YM;
import X.C472360IXn;
import X.C472600IYl;
import X.C475360Idn;
import X.C479740Ikr;
import X.C479750Iks;
import X.C479780Ikv;
import X.C479790Ikw;
import X.C481550Inm;
import X.C482270Iow;
import X.C482310Ip0;
import X.C495420JOf;
import X.InterfaceC496350JRu;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractPreloadManager;
import com.bytedance.bdp.app.interactgame.core.InteractGameContextCreator;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.preload.MiniAppPreloadManager;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadFrequencyController;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.StrategyPictureUtil;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider;
import com.bytedance.bdp.appbase.strategy.ipc.TaskResultIpcWrapper;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.netapi.apt.meta.service.BatchGameMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.BatchGameMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.GameMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.LiveMetaModel;
import com.bytedance.bdp.netapi.apt.meta.service.MetaModel;
import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CheckGroupInfoCallBack;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsLiveRoomInfoRequester;
import com.bytedance.minigame.nativegame.pipeline.AbsStarkPipeline;
import com.bytedance.minigame.nativegame.pipeline.StarkLocations;
import com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.fansgroup.FansGroupServiceImpl;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.livecast.core.LiveCastStatus;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.ttm.player.MediaPlayer;
import com.tt.SafeBundle;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.component.livereservation.LiveReservationCardController;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.page.AppbrandHomePageViewWindow;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.process.manager.base.LaunchActivityInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.BlankViewUtil$checkPartialBlank$1$callback$1;
import com.tt.miniapp.util.PictureService;
import com.tt.miniapp.util.PictureServiceUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.ad.splash.PageTimeLineReporter;
import com.tt.miniapphost.ad.splash.SplashAdHelper;
import com.tt.miniapphost.ad.splash.SplashAdManager;
import com.tt.miniapphost.ad.util.TimeLineHelper;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.util.AppbrandUtil;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS172S0400000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(Application application, SchemaInfo schemaInfo, LaunchInfo launchInfo, MiniAppLaunchConfig miniAppLaunchConfig, int i) {
        super(2);
        this.$t = i;
        this.l0 = application;
        this.l3 = schemaInfo;
        this.l2 = launchInfo;
        this.l1 = miniAppLaunchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(Dialog dialog, Dialog dialog2, MoreMenuHelperService moreMenuHelperService, WeakReference<Dialog> weakReference, JSONObject jSONObject) {
        super(2);
        this.$t = jSONObject;
        this.l0 = dialog;
        this.l3 = dialog2;
        this.l2 = moreMenuHelperService;
        this.l1 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(Context context, MiniAppMetaInfo miniAppMetaInfo, AsyncUpdateMetaCallback asyncUpdateMetaCallback, PkgSources pkgSources, int i) {
        super(2);
        this.$t = i;
        this.l1 = context;
        this.l2 = miniAppMetaInfo;
        this.l0 = asyncUpdateMetaCallback;
        this.l3 = pkgSources;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(InteractPkgSourceImpl interactPkgSourceImpl, JsRuntimeService jsRuntimeService, MiniAppMetaInfo miniAppMetaInfo, MiniAppMetaInfo miniAppMetaInfo2, int i) {
        super(2);
        this.$t = i;
        this.l3 = interactPkgSourceImpl;
        this.l1 = jsRuntimeService;
        this.l2 = miniAppMetaInfo;
        this.l0 = miniAppMetaInfo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(AppLaunchScheduler appLaunchScheduler, SchemaInfo schemaInfo, PageRouteParams pageRouteParams, AppConfig appConfig, int i) {
        super(2);
        this.$t = i;
        this.l3 = appLaunchScheduler;
        this.l2 = schemaInfo;
        this.l1 = pageRouteParams;
        this.l0 = appConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(MiniAppFileDao miniAppFileDao, MiniAppFileDao miniAppFileDao2, AbsentValue<Unit> absentValue, Function0<Unit> function0, Function0<Unit> function02) {
        super(2);
        this.$t = function02;
        this.l0 = miniAppFileDao;
        this.l3 = miniAppFileDao2;
        this.l1 = absentValue;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, JsRuntimeService jsRuntimeService, MiniAppMetaInfo miniAppMetaInfo, MiniAppMetaInfo miniAppMetaInfo2, int i) {
        super(2);
        this.$t = i;
        this.l3 = miniAppPkgSourcesImpl;
        this.l1 = jsRuntimeService;
        this.l2 = miniAppMetaInfo;
        this.l0 = miniAppMetaInfo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(MiniAppMetaRequester miniAppMetaRequester, SchemaInfo schemaInfo, Ref.LongRef longRef, Ref.LongRef longRef2, int i) {
        super(2);
        this.$t = i;
        this.l3 = miniAppMetaRequester;
        this.l0 = schemaInfo;
        this.l1 = longRef;
        this.l2 = longRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, BlankViewUtil.DetectorConfig detectorConfig, BlankViewUtil.DetectResult detectResult, Ref.ObjectRef<int[]> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l0 = bdpAppContext;
        this.l2 = bdpAppContext2;
        this.l1 = detectorConfig;
        this.l3 = detectResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(ExtendOperateListener extendOperateListener, ExtendOperateListener<NavigateToMiniAppError> extendOperateListener2, MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, MiniAppMetaInfo miniAppMetaInfo, NavigateToMiniAppEntity navigateToMiniAppEntity) {
        super(2);
        this.$t = navigateToMiniAppEntity;
        this.l1 = extendOperateListener;
        this.l3 = extendOperateListener2;
        this.l0 = miniAppAppRouterServiceImpl;
        this.l2 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(BdpStartUpParam bdpStartUpParam, Context context, SchemaInfo schemaInfo, BdpAppStatusListener bdpAppStatusListener, int i) {
        super(2);
        this.$t = i;
        this.l3 = bdpStartUpParam;
        this.l1 = context;
        this.l2 = schemaInfo;
        this.l0 = bdpAppStatusListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(BdpAppPreloadListener bdpAppPreloadListener, BdpAppPreloadListener bdpAppPreloadListener2, BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, Ref.ObjectRef<Long> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l2 = bdpAppPreloadListener;
        this.l0 = bdpAppPreloadListener2;
        this.l1 = bdpAppPreloadEntity;
        this.l3 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(CheckGroupInfoCallBack checkGroupInfoCallBack, CheckGroupInfoCallBack checkGroupInfoCallBack2, Ref.ObjectRef<String> objectRef, Bundle bundle, FansGroupServiceImpl fansGroupServiceImpl) {
        super(2);
        this.$t = fansGroupServiceImpl;
        this.l1 = checkGroupInfoCallBack;
        this.l2 = checkGroupInfoCallBack2;
        this.l0 = objectRef;
        this.l3 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(AbsLiveRoomInfoRequester absLiveRoomInfoRequester, AbsLiveRoomInfoRequester absLiveRoomInfoRequester2, AbsLiveRoomInfoRequester.ApiMethod apiMethod, ReqInfoCollect reqInfoCollect, Map<String, String> map) {
        super(2);
        this.$t = map;
        this.l3 = absLiveRoomInfoRequester;
        this.l0 = absLiveRoomInfoRequester2;
        this.l1 = apiMethod;
        this.l2 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(JscCoreService jscCoreService, JscCoreService jscCoreService2, Function0<Chain<Throwable>> function0, Function0<Chain<Throwable>> function02, Function0<Chain<Throwable>> function03) {
        super(2);
        this.$t = function03;
        this.l3 = jscCoreService;
        this.l2 = jscCoreService2;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(MiniGameLiveCastWrapper miniGameLiveCastWrapper, Rect rect, BdpAppContext bdpAppContext, Rect rect2, int i) {
        super(2);
        this.$t = i;
        this.l3 = miniGameLiveCastWrapper;
        this.l2 = rect;
        this.l0 = bdpAppContext;
        this.l1 = rect2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(MiniGameLiveCastWrapper miniGameLiveCastWrapper, BdpAppContext bdpAppContext, Activity activity, Rect rect, int i) {
        super(2);
        this.$t = i;
        this.l3 = miniGameLiveCastWrapper;
        this.l1 = bdpAppContext;
        this.l0 = activity;
        this.l2 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, Rect rect, BdpAppContext bdpAppContext, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l3 = miniAppLiveCastWrapper;
        this.l2 = rect;
        this.l1 = bdpAppContext;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, BdpAppContext bdpAppContext, Activity activity, Rect rect, int i) {
        super(2);
        this.$t = i;
        this.l3 = miniAppLiveCastWrapper;
        this.l1 = bdpAppContext;
        this.l0 = activity;
        this.l2 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(BlankViewUtil.DetectorConfig detectorConfig, BlankViewUtil.DetectorConfig detectorConfig2, BdpAppContext bdpAppContext, Ref.ObjectRef<int[]> objectRef, BlankViewUtil.DetectResult detectResult) {
        super(2);
        this.$t = detectResult;
        this.l2 = detectorConfig;
        this.l0 = detectorConfig2;
        this.l3 = bdpAppContext;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(SplashAdManager splashAdManager, SplashAdManager.LoadSplashAdCallback loadSplashAdCallback, TimeLineHelper timeLineHelper, PageTimeLineReporter pageTimeLineReporter, int i) {
        super(2);
        this.$t = i;
        this.l3 = splashAdManager;
        this.l0 = loadSplashAdCallback;
        this.l2 = timeLineHelper;
        this.l1 = pageTimeLineReporter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(ArrayList arrayList, ArrayList<MiniAppMetaInfo> arrayList2, List<String> list, List<String> list2, Context context) {
        super(2);
        this.$t = context;
        this.l3 = arrayList;
        this.l0 = arrayList2;
        this.l2 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(Ref.LongRef longRef, Ref.LongRef longRef2, MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage, Ref.ObjectRef<Bitmap> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l3 = longRef;
        this.l0 = longRef2;
        this.l1 = miniAppContext;
        this.l2 = appbrandSinglePage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, SecurityCheckServiceImpl securityCheckServiceImpl, MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage) {
        super(2);
        this.$t = appbrandSinglePage;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.l0 = securityCheckServiceImpl;
        this.l1 = miniAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<Long> objectRef2, PreloadTask preloadTask, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2) {
        super(2);
        this.$t = booleanRef2;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.l0 = preloadTask;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<NetResult<C495420JOf>> objectRef2, SensitiveServiceImpl sensitiveServiceImpl, Ref.LongRef longRef, C0JOV c0jov) {
        super(2);
        this.$t = c0jov;
        this.l1 = objectRef;
        this.l3 = objectRef2;
        this.l2 = sensitiveServiceImpl;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<Long> objectRef2, BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, Context context) {
        super(2);
        this.$t = context;
        this.l3 = objectRef;
        this.l0 = objectRef2;
        this.l2 = bdpAppPreloadEntity;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<MiniAppFileDao> objectRef2, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger2) {
        super(2);
        this.$t = atomicInteger2;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = atomicInteger;
        this.l3 = atomicBoolean;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        map.LIZIZ((Chain) ((Function3) aLambdaS172S0400000_11.l1).invoke((Flow) aLambdaS172S0400000_11.l2, aLambdaS172S0400000_11.l3, (Accumulate) aLambdaS172S0400000_11.l0));
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Ibr] */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((Ref.LongRef) aLambdaS172S0400000_11.l1).element = SystemClock.elapsedRealtime();
        ((Ref.LongRef) aLambdaS172S0400000_11.l2).element = System.currentTimeMillis();
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).requestBatchGameMeta((BatchGameMetaParams) aLambdaS172S0400000_11.l0, new RequestCallback<BatchGameMetaModel>() { // from class: X.0Ibr
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<BatchGameMetaModel> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                puppetValueSuspendChain.resume(result);
            }
        });
        return (NetResult) puppetValueSuspendChain.suspend();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Ibs] */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((Ref.LongRef) aLambdaS172S0400000_11.l1).element = SystemClock.elapsedRealtime();
        ((Ref.LongRef) aLambdaS172S0400000_11.l2).element = System.currentTimeMillis();
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).requestBatchMeta((BatchMetaParams) aLambdaS172S0400000_11.l0, new RequestCallback<BatchMetaModel>() { // from class: X.0Ibs
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<BatchMetaModel> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                puppetValueSuspendChain.resume(result);
            }
        });
        return (NetResult) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS172S0400000_11.l1;
        if (miniAppMetaInfo == null) {
            return MiniAppMetaLoader.requestNewMetaAndSave((Context) aLambdaS172S0400000_11.l0, (SchemaInfo) aLambdaS172S0400000_11.l2, (TriggerType) aLambdaS172S0400000_11.l3);
        }
        return Chain.Companion.simple(miniAppMetaInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AbsStarkPipeline it = (AbsStarkPipeline) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS172S0400000_11.l0;
        final AbsentValue absentValue = (AbsentValue) aLambdaS172S0400000_11.l3;
        final Function0 function0 = (Function0) aLambdaS172S0400000_11.l1;
        final Function0 function02 = (Function0) aLambdaS172S0400000_11.l2;
        it.startPipeline(miniAppFileDao, new StarkPipelineResult() { // from class: com.bytedance.minigame.preload.UnityNativePackageRefresher$refresh$3$1
            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchBackGroundButtonHide() {
                BdpLogger.i("UnityNativePackageRefresher", "dispatchBackGroundButtonHide");
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchBackGroundButtonShow() {
                BdpLogger.i("UnityNativePackageRefresher", "dispatchBackGroundButtonShow");
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchPackageDownloadStart() {
                BdpLogger.i("UnityNativePackageRefresher", "dispatchPackageDownloadStart");
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchPreparingStartUpAssets() {
                BdpLogger.i("UnityNativePackageRefresher", "dispatchPreparingStartUpAssets");
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchPrepareStartUpAssetsReady(StarkLocations locations) {
                Intrinsics.checkNotNullParameter(locations, "locations");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchPrepareStartUpAssetsReady location: ");
                sb.append(locations);
                BdpLogger.i("UnityNativePackageRefresher", StringBuilderCache.release(sb));
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                }
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchPackageDownloadError(String url, String errMsg) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchPackageDownloadError url: ");
                sb.append(url);
                sb.append(" errMsg: ");
                sb.append(errMsg);
                BdpLogger.i("UnityNativePackageRefresher", StringBuilderCache.release(sb));
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchPackageDownloadSuccess(String url, String filePath) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchPackageDownloadSuccess url: ");
                sb.append(url);
                sb.append(" filePath: ");
                sb.append(filePath);
                BdpLogger.i("UnityNativePackageRefresher", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchPrepareStartUpAssetsError(String errMsg, LaunchSchedulerListener.UCResult errCode) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                Intrinsics.checkNotNullParameter(errCode, "errCode");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchPrepareStartUpAssetsError code: ");
                sb.append(errCode);
                sb.append(" msg: ");
                sb.append(errCode);
                BdpLogger.i("UnityNativePackageRefresher", StringBuilderCache.release(sb));
                absentValue.setValueIfAbsent(null);
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchPreparingMessage(LaunchSchedulerListener.PrepareMessageType message, StarkLocations starkLocations) {
                Intrinsics.checkNotNullParameter(message, "message");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchPreparingMessage ");
                sb.append(message);
                BdpLogger.i("UnityNativePackageRefresher", StringBuilderCache.release(sb));
                if (message == LaunchSchedulerListener.PrepareMessageType.UNZIPPING_END && starkLocations != null) {
                    AbsentValue<Unit> absentValue2 = absentValue;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, Object> downloadInfos = starkLocations.getDownloadInfos();
                    Intrinsics.checkNotNullExpressionValue(downloadInfos, "it.getDownloadInfos()");
                    linkedHashMap.putAll(downloadInfos);
                    absentValue2.setValueIfAbsent(null);
                }
            }

            @Override // com.bytedance.minigame.nativegame.pipeline.StarkPipelineResult
            public void dispatchPackageDownloadProgress(String url, int i, long j, long j2) {
                Intrinsics.checkNotNullParameter(url, "url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchPackageDownloadProgress url: ");
                sb.append(url);
                sb.append(" progress: ");
                sb.append(i);
                BdpLogger.i("UnityNativePackageRefresher", StringBuilderCache.release(sb));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return BlankViewUtil.detectBlankView((BdpAppContext) aLambdaS172S0400000_11.l0, bitmap, (BlankViewUtil.DetectorConfig) aLambdaS172S0400000_11.l2, (BlankViewUtil.DetectResult) aLambdaS172S0400000_11.l1, (int[]) ((Ref.ObjectRef) aLambdaS172S0400000_11.l3).element);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS172S0400000_11.l3;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS172S0400000_11.l2;
        PageRouteParams pageRouteParams = (PageRouteParams) aLambdaS172S0400000_11.l1;
        AppConfig appConfig = (AppConfig) aLambdaS172S0400000_11.l0;
        appLaunchScheduler.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("check start page and ttwebview");
        Chain<N> chainJoin = chainCreate.join(new ALambdaS331S0300000_11(appLaunchScheduler, schemaInfo, appConfig, 3));
        chainJoin.trace("start setupLaunch to page V2");
        return chainJoin.map(new ALambdaS331S0300000_11(appLaunchScheduler, pageRouteParams, schemaInfo, 4));
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element = (String) obj2;
        return ((SecurityCheckServiceImpl) aLambdaS172S0400000_11.l3).i.getPageHash((MiniAppContext) aLambdaS172S0400000_11.l0, (AppbrandSinglePage) aLambdaS172S0400000_11.l1, false, FeatureCenterService.Timing.AFTER_LCP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS172S0400000_11.l1;
        if (miniAppMetaInfo == null) {
            return MiniAppMetaLoader.requestNewMetaAndSave((Context) aLambdaS172S0400000_11.l0, (SchemaInfo) aLambdaS172S0400000_11.l2, (TriggerType) aLambdaS172S0400000_11.l3);
        }
        return Chain.Companion.simple(miniAppMetaInfo);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Long] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        ((Ref.ObjectRef) aLambdaS172S0400000_11.l3).element = Long.valueOf(SystemClock.elapsedRealtime());
        C472600IYl.LIZLLL(((BdpAppPreloadEntity) aLambdaS172S0400000_11.l0).getSchemaInfo(), (Map) aLambdaS172S0400000_11.l2);
        InteractPreloadManager.LIZ.decrementAndGet();
        Context context = (Context) aLambdaS172S0400000_11.l1;
        SchemaInfo schemaInfo = ((BdpAppPreloadEntity) aLambdaS172S0400000_11.l0).getSchemaInfo();
        Intrinsics.checkNotNullExpressionValue(schemaInfo, "appPreloadEntity.schemaInfo");
        return MiniAppSources.LJFF(context, schemaInfo, false, TriggerType.preload, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        long jLongValue;
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        BdpAppPreloadListener bdpAppPreloadListener = (BdpAppPreloadListener) aLambdaS172S0400000_11.l2;
        if (bdpAppPreloadListener != null) {
            bdpAppPreloadListener.onPreloadProgress(90);
        }
        AppContextManager.preloadContext(InteractGameContextCreator.LIZ.getValue(), "", "", null);
        BdpAppPreloadListener bdpAppPreloadListener2 = (BdpAppPreloadListener) aLambdaS172S0400000_11.l2;
        if (bdpAppPreloadListener2 != null) {
            bdpAppPreloadListener2.onPreloadProgress(100);
        }
        BdpAppPreloadListener bdpAppPreloadListener3 = (BdpAppPreloadListener) aLambdaS172S0400000_11.l2;
        if (bdpAppPreloadListener3 != null) {
            bdpAppPreloadListener3.onPreloadFinish(0, "", appConfig.appConfigJson);
        }
        SchemaInfo schemaInfo = ((BdpAppPreloadEntity) aLambdaS172S0400000_11.l0).getSchemaInfo();
        Map map2 = (Map) aLambdaS172S0400000_11.l1;
        if (((Ref.ObjectRef) aLambdaS172S0400000_11.l3).element == 0) {
            jLongValue = 0;
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            T t2 = ((Ref.ObjectRef) aLambdaS172S0400000_11.l3).element;
            Intrinsics.checkNotNull(t2);
            jLongValue = jElapsedRealtime - ((Number) t2).longValue();
        }
        C472600IYl.LIZJ(schemaInfo, "success", "", jLongValue, map2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppPkgInfo pkgInfo = (MiniAppPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        T t2 = ((Ref.ObjectRef) aLambdaS172S0400000_11.l0).element;
        Intrinsics.checkNotNull(t2);
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) t2;
        if (miniAppFileDao.getPkgFile(pkgInfo).exists()) {
            ((AtomicInteger) aLambdaS172S0400000_11.l2).incrementAndGet();
            return Chain.Companion.simple(null);
        }
        PkgReader pkgReaderCreatePkgReader = miniAppFileDao.createPkgReader(pkgInfo);
        return pkgReaderCreatePkgReader.waitDecoderFinish().map(new ALambdaS35S0600000_11(pkgReaderCreatePkgReader, (AtomicInteger) aLambdaS172S0400000_11.l2, pkgInfo, (AtomicBoolean) aLambdaS172S0400000_11.l1, (AtomicInteger) aLambdaS172S0400000_11.l3, miniAppFileDao, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((LaunchInfo) aLambdaS172S0400000_11.l2).getProcessMonitor().startMonitor(AFLambdaS364S0000000_11.get$arr$(29));
        SafeBundle safeBundleBuildIPCBundle = ((MiniAppLaunchConfig) aLambdaS172S0400000_11.l1).buildIPCBundle();
        Intrinsics.checkNotNullExpressionValue(safeBundleBuildIPCBundle, "launchConfig.buildIPCBundle()");
        safeBundleBuildIPCBundle.LIZLLL(MiniGameStartUpManager.INSTANCE.getProcessExtra());
        safeBundleBuildIPCBundle.putString("real_schema_info", ((SchemaInfo) aLambdaS172S0400000_11.l3).toSchema());
        BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) aLambdaS172S0400000_11.l0;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchFinish(0, "", safeBundleBuildIPCBundle.getBundle());
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3;
        synchronized (miniGameLiveCastWrapper.LJIIIZ) {
            miniGameLiveCastWrapper.LJIIIIZZ = LiveCastStatus.PREPARING;
        }
        MiniGameLiveCastWrapper miniGameLiveCastWrapper2 = (MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3;
        miniGameLiveCastWrapper2.LJIIJ = (Rect) aLambdaS172S0400000_11.l2;
        miniGameLiveCastWrapper2.LJ((BdpAppContext) aLambdaS172S0400000_11.l0);
        MiniGameLiveCastWrapper miniGameLiveCastWrapper3 = (MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3;
        Rect rect = (Rect) aLambdaS172S0400000_11.l2;
        Rect rect2 = (Rect) aLambdaS172S0400000_11.l1;
        miniGameLiveCastWrapper3.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.map(new ALambdaS331S0300000_11(miniGameLiveCastWrapper3, rect, rect2, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)).map(new ALambdaS948S0100000_11((MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3, 450));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS172S0400000_11 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r5 = (com.bytedance.bdp.appbase.chain.Flow) r5
            com.bytedance.bdp.appbase.netapi.base.NetResult r6 = (com.bytedance.bdp.appbase.netapi.base.NetResult) r6
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r4.l0
            android.app.Dialog r0 = (android.app.Dialog) r0
            r0.dismiss()
            java.lang.Object r1 = r4.l3
            com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService r1 = (com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService) r1
            T r0 = r6.data
            com.minigame.merge.option.share.ShareInfoModel r0 = (com.minigame.merge.option.share.ShareInfoModel) r0
            r1.mShareInfoModel = r0
            java.lang.Object r0 = r4.l3
            com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService r0 = (com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService) r0
            com.minigame.merge.option.share.ShareInfoModel r3 = r0.mShareInfoModel
            if (r3 == 0) goto L3a
            java.lang.Object r2 = r4.l3
            com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService r2 = (com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService) r2
            java.lang.Object r1 = r4.l1
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.lang.Object r0 = r4.l2
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            r2.createShareInfoJson(r3, r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L45
        L3a:
            java.lang.Object r1 = r4.l3
            com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService r1 = (com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService) r1
            java.lang.Object r0 = r4.l2
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            r1.showToast(r0)
        L45:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS172S0400000_11.invoke$30(kotlin.jvm.internal.ALambdaS172S0400000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpLogger.e("LiveReservationCardController", tr.getMessage());
        if (!((AtomicBoolean) aLambdaS172S0400000_11.l1).get()) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S0400000_11.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server error, code = -1, msg = ");
            sb.append(tr.getMessage());
            objectRef.element = StringBuilderCache.release(sb);
            ((LiveReservationCardController) aLambdaS172S0400000_11.l3).callBackOnAwemeLiveBookError((String) ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, 1, "F");
            ((Function4) aLambdaS172S0400000_11.l0).invoke(Boolean.FALSE, 1, ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, "F");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpLogger.e("LiveReservationCardController", tr.getMessage());
        if (!((AtomicBoolean) aLambdaS172S0400000_11.l1).get()) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S0400000_11.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server error, code = -1, msg = ");
            sb.append(tr.getMessage());
            objectRef.element = StringBuilderCache.release(sb);
            ((LiveReservationCardController) aLambdaS172S0400000_11.l3).callBackOnAwemeLiveBookError((String) ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, 1, "F");
            ((Function4) aLambdaS172S0400000_11.l0).invoke(Boolean.FALSE, 1, ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, "F");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3;
        synchronized (miniAppLiveCastWrapper.mLock) {
            miniAppLiveCastWrapper.mStatus = com.tt.miniapp.livecast.core.LiveCastStatus.PREPARING;
        }
        MiniAppLiveCastWrapper miniAppLiveCastWrapper2 = (MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3;
        miniAppLiveCastWrapper2.mRect = (Rect) aLambdaS172S0400000_11.l2;
        miniAppLiveCastWrapper2.observerAppContextLifeCycle((BdpAppContext) aLambdaS172S0400000_11.l1);
        return ((MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3).prepareLiveBiz((Rect) aLambdaS172S0400000_11.l2).join(new ALambdaS587S0200000_11((MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3, (Activity) aLambdaS172S0400000_11.l0, 247));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((JsRuntimeService) aLambdaS172S0400000_11.l1).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) ((InteractPkgSourceImpl) aLambdaS172S0400000_11.l3).getAppContext().getService(CpApiService.class)).getApiRuntime(), "onUpdateReady", BdpCpApiInvokeParam.EMPTY).build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pk.InteractPkgSourceImpl$asyncUpdateMiniAppMetaAndPkg$3$5", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onCheckForUpdate", e);
        }
        BdpAppContext appContext = ((InteractPkgSourceImpl) aLambdaS172S0400000_11.l3).getAppContext();
        final String str = ((MiniAppMetaInfo) aLambdaS172S0400000_11.l2).version;
        final String str2 = ((MiniAppMetaInfo) aLambdaS172S0400000_11.l0).version;
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_notify", appContext, null, null, C482270Iow.LIZ);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IWJ
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                kv("mp_latest_version", str);
                kv("mp_current_version", str2);
            }
        });
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i("AbsLaunchScheduler", "onPkgAsyncSuccess");
        try {
            ApiInvokeInfo apiInvokeInfoBuild = ApiInvokeInfo.Builder.Companion.create(((CpApiService) ((MiniAppPkgSourcesImpl) aLambdaS172S0400000_11.l3).getAppContext().getService(CpApiService.class)).getApiRuntime(), "onUpdateReady", BdpCpApiInvokeParam.EMPTY).build();
            ((JsRuntimeService) aLambdaS172S0400000_11.l1).handleApiInvoke(apiInvokeInfoBuild);
            ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendMsgToLynxTmaCore(((MiniAppPkgSourcesImpl) aLambdaS172S0400000_11.l3).getAppContext(), apiInvokeInfoBuild.getApiName(), apiInvokeInfoBuild.getJsonParams().toJson());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ba.MiniAppPkgSourcesImpl$asyncUpdateMiniAppMetaAndPkg$3$5", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onCheckForUpdate", e);
        }
        InnerEventHelper.mpAsyncNotify(((MiniAppPkgSourcesImpl) aLambdaS172S0400000_11.l3).getAppContext(), ((MiniAppMetaInfo) aLambdaS172S0400000_11.l2).version, ((MiniAppMetaInfo) aLambdaS172S0400000_11.l0).version);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Long] */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element = Long.valueOf(miniAppMetaInfo.versionCode);
            MiniAppFileDao miniAppFileDao = new MiniAppFileDao(((PreloadTask) aLambdaS172S0400000_11.l3).context, miniAppMetaInfo);
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS172S0400000_11.l0;
            PreloadFrequencyController preloadFrequencyController = PreloadFrequencyController.INSTANCE;
            String startPage = ((PreloadTask) aLambdaS172S0400000_11.l3).schemaInfo.getStartPage();
            if (startPage == null) {
                startPage = "";
            }
            preloadFrequencyController.getClass();
            List<MiniAppPkgInfo> pkgInfoDependByPageUrl = MiniAppSources.getPkgInfoDependByPageUrl(startPage, miniAppFileDao);
            if (!pkgInfoDependByPageUrl.isEmpty()) {
                Iterator<MiniAppPkgInfo> it = pkgInfoDependByPageUrl.iterator();
                while (it.hasNext()) {
                    if (!miniAppFileDao.getPkgFile(it.next()).exists()) {
                        z = false;
                        break;
                    }
                }
                z = true;
            } else {
                z = false;
                break;
            }
            booleanRef.element = z;
            if (((Ref.BooleanRef) aLambdaS172S0400000_11.l0).element) {
                PreloadFrequencyController preloadFrequencyController2 = PreloadFrequencyController.INSTANCE;
                PreloadTask preloadTask = (PreloadTask) aLambdaS172S0400000_11.l3;
                if (preloadFrequencyController2.isFrequencyControlled(preloadTask.context, preloadTask.schemaInfo, preloadTask.triggerType, miniAppMetaInfo)) {
                    if (BdpTrace.ENABLE) {
                        map.appendTrace("local meta usable skip refresh pkg");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadTaskId:");
                    sb.append(((PreloadTask) aLambdaS172S0400000_11.l3).taskId);
                    sb.append(" skip refresh pkg by frequency control");
                    BdpLogger.i("PreloadTask", StringBuilderCache.release(sb));
                    ((Ref.BooleanRef) aLambdaS172S0400000_11.l1).element = true;
                    return miniAppFileDao;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        JSONObject jSONObject;
        String str;
        String str2;
        String str3;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        GameMetaModel gameMetaModel = (GameMetaModel) it.data;
        if (gameMetaModel != null && (jSONObject = gameMetaModel.data) != null) {
            Map<String, String> map2 = it.headers;
            if (map2 != null) {
                str = map2.get("__request_url__");
            } else {
                str = null;
            }
            if (BdpTrace.ENABLE) {
                BdpTrace.appendTrace("requestGameMeta success", null);
            }
            if (TextUtils.equals((String) map.get("metaType"), "backup_meta")) {
                str2 = "MHGMYBgOC4Vc97iU";
                str3 = "yL9GpyhBzAtKXVgH";
            } else {
                TTCode code = TTCodeHolder.getCode(((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).context);
                str2 = code.i;
                Intrinsics.checkNotNullExpressionValue(str2, "ttCode.i");
                str3 = code.v;
                Intrinsics.checkNotNullExpressionValue(str3, "ttCode.v");
            }
            MiniAppMetaInfo miniAppMetaInfoLIZ = C0IX6.LIZ(jSONObject, str2, str3, ((SchemaInfo) aLambdaS172S0400000_11.l0).getVersionType(), ((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).triggerType, MetaSource.Net.INSTANCE);
            Ref.LongRef longRef = (Ref.LongRef) aLambdaS172S0400000_11.l1;
            Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS172S0400000_11.l2;
            miniAppMetaInfoLIZ.LJJIIZI = SystemClock.elapsedRealtime();
            miniAppMetaInfoLIZ.LJJIIZ = System.currentTimeMillis();
            miniAppMetaInfoLIZ.LJJIIJZLJL = longRef.element;
            miniAppMetaInfoLIZ.LJJIIJ = longRef2.element;
            miniAppMetaInfoLIZ.LJJIJ = str;
            return miniAppMetaInfoLIZ;
        }
        ErrorCode.META meta = ErrorCode.META.NULL;
        ErrorInfo errorInfo = it.errInfo;
        throw new ErrorCodeEvent(meta, errorInfo.msg, errorInfo.tr, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        JSONObject jSONObject;
        String str;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        LiveMetaModel liveMetaModel = (LiveMetaModel) it.data;
        if (liveMetaModel != null && (jSONObject = liveMetaModel.data) != null) {
            Map<String, String> map2 = it.headers;
            if (map2 != null) {
                str = map2.get("__request_url__");
            } else {
                str = null;
            }
            if (BdpTrace.ENABLE) {
                BdpTrace.appendTrace("requestInteractMeta success", null);
            }
            TTCode code = TTCodeHolder.getCode(((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).context);
            String encryKey = code.i;
            String encryIV = code.v;
            Intrinsics.checkNotNullExpressionValue(encryKey, "encryKey");
            Intrinsics.checkNotNullExpressionValue(encryIV, "encryIV");
            MiniAppMetaInfo miniAppMetaInfoLIZ = C0IX6.LIZ(jSONObject, encryKey, encryIV, ((SchemaInfo) aLambdaS172S0400000_11.l0).getVersionType(), ((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).triggerType, MetaSource.Net.INSTANCE);
            Ref.LongRef longRef = (Ref.LongRef) aLambdaS172S0400000_11.l1;
            Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS172S0400000_11.l2;
            miniAppMetaInfoLIZ.LJJIIZI = SystemClock.elapsedRealtime();
            miniAppMetaInfoLIZ.LJJIIZ = System.currentTimeMillis();
            miniAppMetaInfoLIZ.LJJIIJZLJL = longRef.element;
            miniAppMetaInfoLIZ.LJJIIJ = longRef2.element;
            miniAppMetaInfoLIZ.LJJIJ = str;
            return miniAppMetaInfoLIZ;
        }
        ErrorCode.META meta = ErrorCode.META.NULL;
        ErrorInfo errorInfo = it.errInfo;
        throw new ErrorCodeEvent(meta, errorInfo.msg, errorInfo.tr, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws JSONException, ErrorCodeEvent {
        String str;
        String str2;
        String str3;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).getClass();
        MetaModel metaModel = (MetaModel) it.data;
        if (metaModel != null && (str = metaModel.LIZ) != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Map<String, String> map2 = it.headers;
                if (map2 != null) {
                    str2 = map2.get("x-tt-logid");
                    if (str2 == null) {
                        str2 = "";
                    }
                } else {
                    str2 = null;
                }
                jSONObject.put("x-tt-logid", str2);
                Map<String, String> map3 = it.headers;
                if (map3 != null) {
                    str3 = map3.get("__request_url__");
                } else {
                    str3 = null;
                }
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace("requestMiniAppMeta success", null);
                }
                TTCode code = TTCodeHolder.getCode(((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).context);
                String encryKey = code.i;
                String encryIV = code.v;
                if (((SchemaInfo) aLambdaS172S0400000_11.l0).isLiveInteractTool()) {
                    jSONObject.put("tech_type", 1);
                    jSONObject.put("type", 1);
                }
                Intrinsics.checkNotNullExpressionValue(encryKey, "encryKey");
                Intrinsics.checkNotNullExpressionValue(encryIV, "encryIV");
                MiniAppMetaInfo miniAppMetaInfoLIZ = C0IX6.LIZ(jSONObject, encryKey, encryIV, ((SchemaInfo) aLambdaS172S0400000_11.l0).getVersionType(), ((MiniAppMetaRequester) aLambdaS172S0400000_11.l3).triggerType, MetaSource.Net.INSTANCE);
                Ref.LongRef longRef = (Ref.LongRef) aLambdaS172S0400000_11.l1;
                Ref.LongRef longRef2 = (Ref.LongRef) aLambdaS172S0400000_11.l2;
                miniAppMetaInfoLIZ.LJJIIZI = SystemClock.elapsedRealtime();
                miniAppMetaInfoLIZ.LJJIIZ = System.currentTimeMillis();
                miniAppMetaInfoLIZ.LJJIIJZLJL = longRef.element;
                miniAppMetaInfoLIZ.LJJIIJ = longRef2.element;
                miniAppMetaInfoLIZ.LJJIJ = str3;
                Lazy<JSONObject> lazy = MiniAppMetaRequester.LIZLLL;
                C0IX5.LIZ(miniAppMetaInfoLIZ);
                return miniAppMetaInfoLIZ;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.req5.min148", "gmet1d", "org/json/JSONException", ProfileManager.VERSION);
                MiniAppMetaRequester.LJFF(it);
                ErrorCode.META meta = ErrorCode.META.META_DATA_IS_EMPTY;
                ErrorInfo errorInfo = it.errInfo;
                throw new ErrorCodeEvent(meta, errorInfo.msg, errorInfo.tr, null);
            }
        }
        MiniAppMetaRequester.LJFF(it);
        ErrorCode.META meta2 = ErrorCode.META.META_DATA_IS_EMPTY;
        ErrorInfo errorInfo2 = it.errInfo;
        throw new ErrorCodeEvent(meta2, errorInfo2.msg, errorInfo2.tr, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        long jLongValue;
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        BdpLogger.e("InteractPreloadManager", "load meta or pkg error", e.getMessage(), Log.getStackTraceString(e));
        BdpAppPreloadListener bdpAppPreloadListener = (BdpAppPreloadListener) aLambdaS172S0400000_11.l2;
        if (bdpAppPreloadListener != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load meta or pkg error:");
            sb.append(e);
            bdpAppPreloadListener.onPreloadFinish(-100, StringBuilderCache.release(sb), null);
        }
        SchemaInfo schemaInfo = ((BdpAppPreloadEntity) aLambdaS172S0400000_11.l0).getSchemaInfo();
        Map map = (Map) aLambdaS172S0400000_11.l1;
        String message = e.getMessage();
        if (message == null) {
            message = "preload meta or pkg error";
        }
        if (((Ref.ObjectRef) aLambdaS172S0400000_11.l3).element == 0) {
            jLongValue = 0;
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            T t2 = ((Ref.ObjectRef) aLambdaS172S0400000_11.l3).element;
            Intrinsics.checkNotNull(t2);
            jLongValue = jElapsedRealtime - ((Number) t2).longValue();
        }
        C472600IYl.LIZJ(schemaInfo, "fail", message, jLongValue, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Object obj3;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        String routeId = ((BdpStartUpParam) aLambdaS172S0400000_11.l3).getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#checkLaunchInfoStatusAndStartNew (catch error) routeId=");
        sb.append(routeId);
        BdpLogger.e("MiniGameStartUpManager", StringBuilderCache.release(sb), it);
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        BdpLoadFailedType.OpenActivityError openActivityError = BdpLoadFailedType.OpenActivityError.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("throwable:");
        sb2.append(Log.getStackTraceString(it));
        String strRelease = StringBuilderCache.release(sb2);
        try {
            JSONObject jSONObject = new JSONObject();
            String code = ErrorCode.MAIN.START_MINI_APP_ERROR.getCode();
            Intrinsics.checkNotNullExpressionValue(code, "START_MINI_APP_ERROR.code");
            jSONObject.put("error_code", Integer.parseInt(code));
            Result.m1866constructorimpl(jSONObject);
            obj3 = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.co.MiniGameStartUpManager$checkLaunchInfoStatusAndStartNew$7", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj3 = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj3);
        Object obj4 = obj3;
        if (zM1872isFailureimpl) {
            obj4 = null;
        }
        bdpPageTimelineService.loadFailed(routeId, openActivityError, strRelease, (JSONObject) obj4);
        C481550Inm.LIZ((Context) aLambdaS172S0400000_11.l1, ErrorCode.MAIN.START_MINI_APP_ERROR.getCode());
        MiniGameStartUpManager.INSTANCE.uploadOpenMiniAppError(it, (SchemaInfo) aLambdaS172S0400000_11.l2);
        BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) aLambdaS172S0400000_11.l0;
        if (bdpAppStatusListener != null) {
            String message = it.getMessage();
            if (message == null) {
                message = "launch throwable";
            }
            bdpAppStatusListener.onLaunchFinish(-1, message, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        T t2 = param.data;
        if (t2 != 0) {
            CheckGroupInfoCallBack checkGroupInfoCallBack = (CheckGroupInfoCallBack) aLambdaS172S0400000_11.l1;
            Intrinsics.checkNotNull(t2);
            checkGroupInfoCallBack.onSuccess((JSONObject) t2);
        } else if (param.errInfo.errCode == 40022 && Intrinsics.areEqual(((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, ((Bundle) aLambdaS172S0400000_11.l0).getString("openid", ""))) {
            if (TextUtils.isEmpty(((Bundle) aLambdaS172S0400000_11.l0).getString("code", ""))) {
                final FansGroupServiceImpl fansGroupServiceImpl = (FansGroupServiceImpl) aLambdaS172S0400000_11.l3;
                final Bundle bundle = (Bundle) aLambdaS172S0400000_11.l0;
                final CheckGroupInfoCallBack checkGroupInfoCallBack2 = (CheckGroupInfoCallBack) aLambdaS172S0400000_11.l1;
                fansGroupServiceImpl.showAuth(new BdpAwemeService.AuthResultCallBack() { // from class: X.0IpU
                    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.AuthResultCallBack
                    public final void onUserAuthorized(String str) {
                        bundle.putString("code", str);
                        fansGroupServiceImpl.checkGroupInfo(bundle, checkGroupInfoCallBack2);
                        C482310Ip0.LJIILIIL(1, fansGroupServiceImpl.getAppContext());
                    }

                    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.AuthResultCallBack
                    public final void onUserDenied(boolean z) {
                        checkGroupInfoCallBack2.onFailure(21000, "");
                        if (!z) {
                            C482310Ip0.LJIILIIL(0, fansGroupServiceImpl.getAppContext());
                        }
                    }
                });
            } else {
                CheckGroupInfoCallBack checkGroupInfoCallBack3 = (CheckGroupInfoCallBack) aLambdaS172S0400000_11.l1;
                ErrorInfo errorInfo = param.errInfo;
                checkGroupInfoCallBack3.onFailure(errorInfo.errCode, errorInfo.msg);
            }
        } else {
            CheckGroupInfoCallBack checkGroupInfoCallBack4 = (CheckGroupInfoCallBack) aLambdaS172S0400000_11.l1;
            ErrorInfo errorInfo2 = param.errInfo;
            checkGroupInfoCallBack4.onFailure(errorInfo2.errCode, errorInfo2.msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        BdpLogger.i(((JscCoreService) aLambdaS172S0400000_11.l3).getTAG(), "unity----- load game start");
        Chain<N> chainJoin = Chain.Companion.create().join(new ALambdaS948S0100000_11((JscCoreService) aLambdaS172S0400000_11.l3, 394));
        JscCoreService jscCoreService = (JscCoreService) aLambdaS172S0400000_11.l3;
        Chain chainWaitIfAbsent = chainJoin.joinIfAbsent(jscCoreService.mRebindEngineResult, new ALambdaS587S0200000_11(jscCoreService, (JscCoreService) aLambdaS172S0400000_11.l2, (Function0<Chain<Throwable>>) 167)).waitIfAbsent(((JscCoreService) aLambdaS172S0400000_11.l3).mRebindEngineResult);
        JscCoreService jscCoreService2 = (JscCoreService) aLambdaS172S0400000_11.l3;
        return chainWaitIfAbsent.joinIfAbsent(jscCoreService2.mLoadJsWrapperResult, new ALambdaS587S0200000_11(jscCoreService2, (JscCoreService) aLambdaS172S0400000_11.l1, (Function0<Chain<Throwable>>) 168)).waitIfAbsent(((JscCoreService) aLambdaS172S0400000_11.l3).mLoadJsWrapperResult).nullJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS172S0400000_11.l3, 395)).nullJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS172S0400000_11.l3, 396)).waitIfAbsent(((JscCoreService) aLambdaS172S0400000_11.l3).mSetupEngineValue).join(new ALambdaS587S0200000_11((JscCoreService) aLambdaS172S0400000_11.l3, (JscCoreService) aLambdaS172S0400000_11.l0, (Function0<Chain<Throwable>>) 169)).certain(new ALambdaS998S0100000_11((JscCoreService) aLambdaS172S0400000_11.l3, 25));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS172S0400000_11.l1;
        miniGameLiveCastWrapper.getClass();
        boolean zLIZLLL = MiniGameLiveCastWrapper.LIZLLL(bdpAppContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareLiveCastBiz finish current status:");
        sb.append(((MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3).LJIIIIZZ.getValue());
        sb.append(" isAppBackground:");
        sb.append(zLIZLLL);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        MiniGameLiveCastWrapper miniGameLiveCastWrapper2 = (MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3;
        synchronized (miniGameLiveCastWrapper2.LJIIIZ) {
            if (miniGameLiveCastWrapper2.LJIIIIZZ != LiveCastStatus.PREPARING) {
                return Chain.Companion.simple(null);
            }
            if (zLIZLLL) {
                MiniGameLiveCastWrapper miniGameLiveCastWrapper3 = (MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3;
                synchronized (miniGameLiveCastWrapper3.LJIIIZ) {
                    miniGameLiveCastWrapper3.LJIIIIZZ = LiveCastStatus.PAUSED;
                }
                return Chain.Companion.simple(null);
            }
            MiniGameLiveCastWrapper miniGameLiveCastWrapper4 = (MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3;
            return miniGameLiveCastWrapper4.LIZIZ.LIZIZ((Activity) aLambdaS172S0400000_11.l0, (Rect) aLambdaS172S0400000_11.l2, miniGameLiveCastWrapper4.LJFF, miniGameLiveCastWrapper4.LJI).map(new ALambdaS948S0100000_11((MiniGameLiveCastWrapper) aLambdaS172S0400000_11.l3, 451));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        boolean z;
        Flow join = (Flow) obj;
        MiniAppMetaInfo newMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        ErrorCode.META metaCheckMetaValid = MiniAppMetaLoader.checkMetaValid((Context) aLambdaS172S0400000_11.l1, newMetaInfo);
        if (metaCheckMetaValid != null) {
            AsyncUpdateMetaCallback asyncUpdateMetaCallback = (AsyncUpdateMetaCallback) aLambdaS172S0400000_11.l0;
            if (asyncUpdateMetaCallback != null) {
                asyncUpdateMetaCallback.onFailure(metaCheckMetaValid);
            }
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        if (((MiniAppMetaInfo) aLambdaS172S0400000_11.l2).versionCode != newMetaInfo.versionCode) {
            z = true;
        } else {
            z = false;
        }
        AsyncUpdateMetaCallback asyncUpdateMetaCallback2 = (AsyncUpdateMetaCallback) aLambdaS172S0400000_11.l0;
        if (asyncUpdateMetaCallback2 != null) {
            asyncUpdateMetaCallback2.onSuccess(z);
        }
        BdpAppContext appContext = ((PkgSources) aLambdaS172S0400000_11.l3).getAppContext();
        boolean zAreEqual = Intrinsics.areEqual(((MiniAppMetaInfo) aLambdaS172S0400000_11.l2).version, newMetaInfo.version);
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS172S0400000_11.l2;
        C482310Ip0.LJJJJLI(appContext, zAreEqual, miniAppMetaInfo.version, miniAppMetaInfo.versionCode);
        ((PkgSources) aLambdaS172S0400000_11.l3).onCheckForUpdate(z);
        if (!z) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        ((PkgSources) aLambdaS172S0400000_11.l3).asyncUpdatePkg((Context) aLambdaS172S0400000_11.l1, newMetaInfo, new ALambdaS285S0300000_11((PkgSources) aLambdaS172S0400000_11.l3, newMetaInfo, (MiniAppMetaInfo) aLambdaS172S0400000_11.l2, 38), new ALambdaS842S0100000_11((PkgSources) aLambdaS172S0400000_11.l3, 436));
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Application context = (Application) aLambdaS172S0400000_11.l0;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        SchemaInfo schemaEntity = (SchemaInfo) aLambdaS172S0400000_11.l3;
        LaunchInfo launchInfo = (LaunchInfo) aLambdaS172S0400000_11.l2;
        MiniAppLaunchConfig launchConfig = (MiniAppLaunchConfig) aLambdaS172S0400000_11.l1;
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        boolean booleanCustomField = schemaEntity.getBooleanCustomField("pluginLoading");
        Intent intent = new Intent();
        LaunchActivityInfo launchActivity = launchInfo.getLaunchActivity();
        intent.setClass(context, launchActivity.activityClz);
        intent.putExtra("schema_entity", schemaEntity.toUri());
        SafeBundle safeBundleBuildIPCBundle = launchConfig.buildIPCBundle();
        Intrinsics.checkNotNullExpressionValue(safeBundleBuildIPCBundle, "launchConfig.buildIPCBundle()");
        intent.putExtra("mp_launch_extra", safeBundleBuildIPCBundle.getBundle());
        intent.addFlags(268435456);
        if (!launchActivity.isHostStack && launchInfo.curStatus().compareTo(LaunchStatus.Env.INSTANCE) < 0) {
            intent.addFlags(32768);
        }
        if (launchInfo.getProcessType() == ProcessType.Host) {
            intent.addFlags(131072);
        }
        if (booleanCustomField) {
            intent.addFlags(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        AppbrandUtil.startMiniAppActivity(context, intent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        boolean z;
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ((ExtendOperateListener) aLambdaS172S0400000_11.l1).onCompleted(ExtendOperateResult.Companion.createCustomizeFail(NavigateToMiniAppError.CANCEL));
        Event.Builder builder = Event.builder("mp_jump_popup_click", ((MiniAppAppRouterServiceImpl) aLambdaS172S0400000_11.l3).getAppContext(), null, null);
        builder.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((MiniAppViewService) ((MiniAppAppRouterServiceImpl) aLambdaS172S0400000_11.l3).getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath());
        builder.kv("click_type", "cancel");
        builder.kv("to_mp_id", ((MiniAppMetaInfo) aLambdaS172S0400000_11.l0).appId);
        builder.kv("to_mp_name", ((MiniAppMetaInfo) aLambdaS172S0400000_11.l0).appName);
        builder.kv("to_mp_path", ((NavigateToMiniAppEntity) aLambdaS172S0400000_11.l2).getStartPage());
        builder.kv("popup_version", 1);
        String navigateReason = ((NavigateToMiniAppEntity) aLambdaS172S0400000_11.l2).getNavigateReason();
        if (navigateReason != null && !StringsKt__StringsKt.isBlank(navigateReason)) {
            z = false;
        } else {
            z = true;
        }
        builder.kv("has_reason", Boolean.valueOf(true ^ z));
        String navigateReason2 = ((NavigateToMiniAppEntity) aLambdaS172S0400000_11.l2).getNavigateReason();
        if (navigateReason2 == null) {
            navigateReason2 = "";
        }
        builder.kv("navigate_reason", navigateReason2);
        builder.flush();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        C479740Ikr c479740Ikr;
        boolean z;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        boolean z2 = true;
        ((AtomicBoolean) aLambdaS172S0400000_11.l1).set(true);
        C479750Iks c479750Iks = (C479750Iks) result.data;
        String strOptString = null;
        if (c479750Iks != null && (c479740Ikr = c479750Iks.LIZ) != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S0400000_11.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestMakeBooking success, success: ");
            Long l = c479740Ikr.LIZ;
            if (l != null && l.longValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            objectRef.element = StringBuilderCache.release(sb);
            BdpLogger.i("LiveReservationCardController", ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element);
            Function4 function4 = (Function4) aLambdaS172S0400000_11.l0;
            Long l2 = c479740Ikr.LIZ;
            if (l2 == null || l2.longValue() != 0) {
                z2 = false;
            }
            function4.invoke(Boolean.valueOf(z2), null, null, null);
        } else {
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS172S0400000_11.l2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("server error, code = ");
            sb2.append(result.errInfo.errCode);
            sb2.append(", msg = ");
            JSONObject jSONObject = result.origin;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("err_tips");
            }
            sb2.append(strOptString);
            objectRef2.element = StringBuilderCache.release(sb2);
            ((LiveReservationCardController) aLambdaS172S0400000_11.l3).callBackOnAwemeLiveBookError((String) ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, 1, "F");
            ((Function4) aLambdaS172S0400000_11.l0).invoke(Boolean.FALSE, 1, ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, "F");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        C479780Ikv c479780Ikv;
        boolean z;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        boolean z2 = true;
        ((AtomicBoolean) aLambdaS172S0400000_11.l1).set(true);
        C479790Ikw c479790Ikw = (C479790Ikw) result.data;
        String strOptString = null;
        if (c479790Ikw != null && (c479780Ikv = c479790Ikw.LIZ) != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S0400000_11.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestCancelBooking success, success: ");
            Long l = c479780Ikv.LIZ;
            if (l != null && l.longValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            objectRef.element = StringBuilderCache.release(sb);
            BdpLogger.i("LiveReservationCardController", ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element);
            Function4 function4 = (Function4) aLambdaS172S0400000_11.l0;
            Long l2 = c479780Ikv.LIZ;
            if (l2 == null || l2.longValue() != 0) {
                z2 = false;
            }
            function4.invoke(Boolean.valueOf(z2), null, null, null);
        } else {
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS172S0400000_11.l2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("server error, code = ");
            sb2.append(result.errInfo.errCode);
            sb2.append(", msg = ");
            JSONObject jSONObject = result.origin;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("err_tips");
            }
            sb2.append(strOptString);
            objectRef2.element = StringBuilderCache.release(sb2);
            ((LiveReservationCardController) aLambdaS172S0400000_11.l3).callBackOnAwemeLiveBookError((String) ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, 1, "F");
            ((Function4) aLambdaS172S0400000_11.l0).invoke(Boolean.FALSE, 1, ((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element, "F");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            boolean zIsAppBackground = ((MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3).isAppBackground((BdpAppContext) aLambdaS172S0400000_11.l1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareLiveCastBiz finish current status:");
            sb.append(((MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3).mStatus.getValue());
            sb.append(" isAppBackground:");
            sb.append(zIsAppBackground);
            BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
            MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3;
            synchronized (miniAppLiveCastWrapper.mLock) {
                if (miniAppLiveCastWrapper.mStatus != com.tt.miniapp.livecast.core.LiveCastStatus.PREPARING) {
                    return Chain.Companion.simple(null);
                }
                if (zIsAppBackground) {
                    MiniAppLiveCastWrapper miniAppLiveCastWrapper2 = (MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3;
                    synchronized (miniAppLiveCastWrapper2.mLock) {
                        miniAppLiveCastWrapper2.mStatus = com.tt.miniapp.livecast.core.LiveCastStatus.PAUSED;
                    }
                    return Chain.Companion.simple(null);
                }
                MiniAppLiveCastWrapper miniAppLiveCastWrapper3 = (MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3;
                return miniAppLiveCastWrapper3.liveCaster.startLiveCast((Activity) aLambdaS172S0400000_11.l0, (Rect) aLambdaS172S0400000_11.l2, miniAppLiveCastWrapper3.getScreenWidth(), ((MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3).getScreenHeight()).map(new ALambdaS948S0100000_11((MiniAppLiveCastWrapper) aLambdaS172S0400000_11.l3, 585));
            }
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        AppbrandHomePageViewWindow appbrandHomePageViewWindow;
        Flow join = (Flow) obj;
        Bitmap source = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(source, "source");
        if (((BlankViewUtil.DetectorConfig) aLambdaS172S0400000_11.l2).getSnapshotOpt()) {
            BdpTitleBar topTitleBar = ((BdpTitleBarService) ((BdpAppContext) aLambdaS172S0400000_11.l0).getService(BdpTitleBarService.class)).getTopTitleBar();
            BdpTitleBar.Style style = null;
            if (topTitleBar != null) {
                style = topTitleBar.getStyle();
            }
            if (style == BdpTitleBar.Style.CUSTOM) {
                join.put("is_custom_title_bar", Boolean.TRUE);
            }
            AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) ((BdpAppContext) aLambdaS172S0400000_11.l0).getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
            if ((topNormalViewWindow instanceof AppbrandHomePageViewWindow) && (appbrandHomePageViewWindow = (AppbrandHomePageViewWindow) topNormalViewWindow) != null) {
                join.put("is_custom_bottom_bar", Boolean.valueOf(!appbrandHomePageViewWindow.isTabBarVisible()));
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnCPU();
            return chainCreate.map(new ALambdaS331S0300000_11((Ref.ObjectRef) aLambdaS172S0400000_11.l3, (Ref.ObjectRef<int[]>) source, (Bitmap) aLambdaS172S0400000_11.l1, (BlankViewUtil.DetectResult) 163));
        }
        return Chain.Companion.simple(source);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (BlankViewUtil.INSTANCE.detectEnable(((BlankViewUtil.DetectorConfig) aLambdaS172S0400000_11.l2).getModeFullBlank(), ((BdpAppContext) aLambdaS172S0400000_11.l0).getAppInfo().getAppId())) {
            int[] iArr = (int[]) aLambdaS172S0400000_11.l3;
            if (iArr != null) {
                BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS172S0400000_11.l0;
                BlankViewUtil.DetectResult detectResult = (BlankViewUtil.DetectResult) aLambdaS172S0400000_11.l1;
                try {
                    PictureServiceUtil pictureServiceUtil = PictureServiceUtil.INSTANCE;
                    bitmap = pictureServiceUtil.cropTopBottomBar(bdpAppContext.getCurrentActivity(), bitmap, iArr, pictureServiceUtil.getScale(360.0f, bdpAppContext.getCurrentActivity()));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.uti.BlankViewUtil$detectBlankView$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    detectResult.setTr(th.getCause());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkBlank: ");
                    sb.append(th.getMessage());
                    sb.append('.');
                    detectResult.setErrMsg(StringBuilderCache.release(sb));
                    BdpLogger.e("BlankUtil", "checkBlank error = ", th);
                }
            }
            return BlankViewUtil.INSTANCE.checkBlank(bitmap);
        }
        return Chain.Companion.simple(new BlankViewUtil.DetectResult(true, false, false, false, "", null, null, null, null, null, "", 0L, -1L, -1L, -1L, -1L, false, -1, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        SplashAdHelper.InitResult initResultInitSplashSdk = SplashAdHelper.INSTANCE.initSplashSdk(((SplashAdManager) aLambdaS172S0400000_11.l3).getAppContext());
        if (initResultInitSplashSdk.getSuccess()) {
            ((SplashAdManager) aLambdaS172S0400000_11.l3).miniSplashAdManager = initResultInitSplashSdk.getManager();
            ((TimeLineHelper) aLambdaS172S0400000_11.l2).initSdkSuccess();
            final PuppetValue puppetValueSuspendChain = map.suspendChain();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((SplashAdManager) aLambdaS172S0400000_11.l3).getMSplashAdView().loadTimestamp = jCurrentTimeMillis;
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = jCurrentTimeMillis;
            ((TimeLineHelper) aLambdaS172S0400000_11.l2).requestSuccess(false);
            ((PageTimeLineReporter) aLambdaS172S0400000_11.l1).request();
            SplashAdManager splashAdManager = (SplashAdManager) aLambdaS172S0400000_11.l3;
            BdpAppContext appContext = splashAdManager.getAppContext();
            final PageTimeLineReporter pageTimeLineReporter = (PageTimeLineReporter) aLambdaS172S0400000_11.l1;
            final TimeLineHelper timeLineHelper = (TimeLineHelper) aLambdaS172S0400000_11.l2;
            final SplashAdManager splashAdManager2 = (SplashAdManager) aLambdaS172S0400000_11.l3;
            final SplashAdManager.LoadSplashAdCallback loadSplashAdCallback = (SplashAdManager.LoadSplashAdCallback) aLambdaS172S0400000_11.l0;
            splashAdManager.loadSplashAd(appContext, new SplashAdManager.LoadSplashAdCallback() { // from class: com.tt.miniapphost.ad.splash.SplashAdManager$addSplashAdViewAsync$1$1
                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback, X.C18Z3
                public void onRenderStart() {
                    loadSplashAdCallback.onRenderStart();
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback, X.C18Z3
                public void onSplashTimeout() {
                    loadSplashAdCallback.onSplashTimeout();
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback, X.C18Z3
                public void onClick(C18YM urlInfo) {
                    Intrinsics.checkNotNullParameter(urlInfo, "urlInfo");
                    loadSplashAdCallback.onClick(urlInfo);
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback
                public void onResponse(int i) {
                    if (i == 200) {
                        AdEventServiceImpl.splashAdRequestSuccess(splashAdManager2.getAppContext(), System.currentTimeMillis() - jCurrentTimeMillis);
                        timeLineHelper.requestAdSuccess();
                    } else {
                        BdpAppContext appContext2 = splashAdManager2.getAppContext();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("statusCode: ");
                        sb.append(i);
                        AdEventServiceImpl.splashAdRequestFail(appContext2, jCurrentTimeMillis2, 6, StringBuilderCache.release(sb));
                    }
                    loadSplashAdCallback.onResponse(i);
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback
                public void onFailure(int i, String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request ad failed:");
                    sb.append(message);
                    sb.append(", serverCode=");
                    sb.append(i);
                    BdpLogger.e("SplashAdManager", StringBuilderCache.release(sb));
                    loadSplashAdCallback.onFailure(i, message);
                    AdEventServiceImpl.splashAdShowFail(splashAdManager2.getAppContext(), System.currentTimeMillis() - jCurrentTimeMillis, i, message);
                    pageTimeLineReporter.reportOrError(message);
                    puppetValueSuspendChain.resume(null);
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback, X.C18Z3
                public void onRenderFinish(long j, boolean z) {
                    if (z) {
                        ((MiniAppViewService) splashAdManager2.getAppContext().getService(MiniAppViewService.class)).getMiniAppView().setSplashViewRenderSuccess(j);
                        AdEventServiceImpl.splashAdRenderSuccess(splashAdManager2.getAppContext(), System.currentTimeMillis() - longRef.element);
                        pageTimeLineReporter.reportOrError(null);
                        timeLineHelper.renderAdSuccess();
                    } else {
                        AdEventServiceImpl.splashAdRenderFail(splashAdManager2.getAppContext(), System.currentTimeMillis() - longRef.element, 6, "render fail");
                        pageTimeLineReporter.reportOrError("render fail");
                    }
                    loadSplashAdCallback.onRenderFinish(j, z);
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback
                public void onSuccess(View view, InterfaceC496350JRu task) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(task, "task");
                    pageTimeLineReporter.show();
                    timeLineHelper.showSuccess();
                    longRef.element = System.currentTimeMillis();
                    splashAdManager2.getMSplashAdView().renderTimestamp = longRef.element;
                    if (((MiniAppViewService) splashAdManager2.getAppContext().getService(MiniAppViewService.class)).getMiniAppView().isShowFailMessage()) {
                        loadSplashAdCallback.onFailure(4, "miniapp launch process already failed or canceled");
                        pageTimeLineReporter.reportOrError("miniapp launch process already failed or canceled");
                        puppetValueSuspendChain.resume(null);
                    } else {
                        splashAdManager2.setTask(task);
                        loadSplashAdCallback.onSuccess(view, task);
                        puppetValueSuspendChain.resume(view);
                    }
                }
            });
            return puppetValueSuspendChain.suspend();
        }
        BdpLogger.e("SplashAdManager", "init SplashSDK failed, stop creating view!");
        SplashAdManager.LoadSplashAdCallback loadSplashAdCallback2 = (SplashAdManager.LoadSplashAdCallback) aLambdaS172S0400000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init SplashSDK failed, ");
        sb.append(initResultInitSplashSdk.getFailReason());
        loadSplashAdCallback2.onFailure(4, StringBuilderCache.release(sb));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws InterruptedException {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((Ref.LongRef) aLambdaS172S0400000_11.l3).element = System.currentTimeMillis();
        boolean z = true;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            PictureService pictureService = (PictureService) ((MiniAppContext) aLambdaS172S0400000_11.l0).getService(PictureService.class);
            AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS172S0400000_11.l1;
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S0400000_11.l2;
            pictureService.getPageSnapshot(appbrandSinglePage, 360.0f, new ValueCallback() { // from class: X.0Icu
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj3) {
                    objectRef.element = obj3;
                    countDownLatch.countDown();
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.sec.SecurityPornCheck$check$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            countDownLatch.countDown();
            BdpLogger.e("PICS_CHECK", "截图失败", th.getMessage());
        }
        countDownLatch.await();
        ((Ref.LongRef) aLambdaS172S0400000_11.l3).element = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS172S0400000_11.l3).element;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder("snapshot: ");
        if (((Ref.ObjectRef) aLambdaS172S0400000_11.l2).element == 0) {
            z = false;
        }
        sb.append(z);
        sb.append(", duration: ");
        sb.append(((Ref.LongRef) aLambdaS172S0400000_11.l3).element);
        objArr[0] = sb.toString();
        BdpLogger.i("PICS_CHECK", objArr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, com.bytedance.bdp.appbase.netapi.base.NetResult, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        final String str;
        C0JOZ c0joz;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        String strOptString3;
        C0JOZ c0joz2;
        final JSONObject jSONObject2;
        C0JOZ c0joz3;
        Flow join = (Flow) obj;
        final ?? netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        ((Ref.ObjectRef) aLambdaS172S0400000_11.l1).element = netResult;
        C495420JOf c495420JOf = (C495420JOf) netResult.data;
        final String str2 = null;
        if (c495420JOf != null && (c0joz = c495420JOf.LIZ) != null) {
            str = c0joz.LIZIZ;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                C495420JOf c495420JOf2 = (C495420JOf) netResult.data;
                if (c495420JOf2 != null && (c0joz3 = c495420JOf2.LIZ) != null) {
                    jSONObject = c0joz3.LJ;
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("server_version");
                } else {
                    strOptString = null;
                }
                if (((SensitiveServiceImpl) aLambdaS172S0400000_11.l3).LJIIJJI(strOptString)) {
                    if (jSONObject != null) {
                        strOptString2 = jSONObject.optString("client_version");
                    } else {
                        strOptString2 = null;
                    }
                    if (Intrinsics.areEqual(strOptString, strOptString2)) {
                        return Chain.Companion.simple(new C0JOS(null, -1, 0, 0, 0L, 30));
                    }
                    ((Ref.LongRef) aLambdaS172S0400000_11.l2).element = System.currentTimeMillis();
                    final SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS172S0400000_11.l3;
                    final C0JOV c0jov = (C0JOV) aLambdaS172S0400000_11.l0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bdp_word_file_prefix_v1_");
                    if (jSONObject != null) {
                        strOptString3 = jSONObject.optString("server_version");
                    } else {
                        strOptString3 = null;
                    }
                    sb.append(strOptString3);
                    sb.append(".csv");
                    final String strRelease = StringBuilderCache.release(sb);
                    sensitiveServiceImpl.getClass();
                    C495420JOf c495420JOf3 = (C495420JOf) netResult.data;
                    if (c495420JOf3 != null && (c0joz2 = c495420JOf3.LIZ) != null && (jSONObject2 = c0joz2.LJ) != null) {
                        if (!jSONObject2.optBoolean("prefer_patch", false)) {
                            BdpLogger.i("SensitiveManager", "词表信息返回结果不使用补丁文件，直接走全量词表下载。");
                            c0jov.LIZ = true;
                            return Chain.Companion.simple(new C0JOS(null, 1111, 0, 0, 0L, 30));
                        }
                        final String strOptString4 = jSONObject2.optString("server_version");
                        if (strOptString4 != null && !StringsKt__StringsKt.isBlank(strOptString4)) {
                            String diffFileUrl = jSONObject2.optString("diff_file_url");
                            ArrayList arrayList = new ArrayList();
                            if (diffFileUrl != null && !StringsKt__StringsKt.isBlank(diffFileUrl)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("bdp_word_file_prefix_v1_");
                                sb2.append(strOptString4);
                                sb2.append("_diff.patch");
                                String strRelease2 = StringBuilderCache.release(sb2);
                                Intrinsics.checkNotNullExpressionValue(diffFileUrl, "diffFileUrl");
                                arrayList.add(new C0JOY(diffFileUrl, strRelease2));
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(sensitiveServiceImpl.LJFF().getAbsolutePath());
                            sb3.append(File.separator);
                            sb3.append(strRelease);
                            final String strRelease3 = StringBuilderCache.release(sb3);
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            String[] strArrLJII = sensitiveServiceImpl.LJII();
                            if (strArrLJII != null) {
                                str2 = (String) ArraysKt___ArraysKt.first(strArrLJII);
                            }
                            return sensitiveServiceImpl.LJIILJJIL(str, arrayList).map(new Function2<Flow, ArrayList<String>, C0JOS>() { // from class: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$tryPatchCorpusFile$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
                                /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
                                /* JADX WARN: Removed duplicated region for block: B:64:0x0157 A[PHI: r10
                                  0x0157: PHI (r10v4 org.json.JSONObject) = (r10v3 org.json.JSONObject), (r10v7 org.json.JSONObject) binds: [B:62:0x0154, B:52:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
                                @Override // kotlin.jvm.functions.Function2
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ X.C0JOS invoke(com.bytedance.bdp.appbase.chain.Flow r21, java.util.ArrayList<java.lang.String> r22) {
                                    /*
                                        Method dump skipped, instructions count: 395
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$tryPatchCorpusFile$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                                }
                            });
                        }
                        return Chain.Companion.simple(new C0JOS("【tryPatchCorpusFile】serverVersion.isNullOrBlank", 1001, 0, 0, 0L, 14));
                    }
                    return Chain.Companion.simple(new C0JOS("【tryPatchCorpusFile】缺少 difffiles 字段，词表增量更新信息。", 1001, 0, 0, 0L, 14));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("服务端词表版本不可用 ");
                sb4.append(strOptString);
                String strRelease4 = StringBuilderCache.release(sb4);
                BdpLogger.e("SensitiveManager", strRelease4);
                throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.RESOURCE_UNREADY, strRelease4, null), strRelease4, null, null);
            }
        } else {
            str = null;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("empty user: [");
        sb5.append(str);
        sb5.append(']');
        String strRelease5 = StringBuilderCache.release(sb5);
        throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.RESOURCE_UNREADY, strRelease5, null), strRelease5, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) throws ReqParamError {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String gameHostUrl = ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).getGameHostUrl(((AbsLiveRoomInfoRequester.ApiMethod) aLambdaS172S0400000_11.l0).getApiName());
        ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).stageStartUp((ReqInfoCollect) aLambdaS172S0400000_11.l1, gameHostUrl, "/mgplatform/api/apps/live/get_room_info");
        Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/live/get_room_info");
        for (Map.Entry entry : ((Map) aLambdaS172S0400000_11.l2).entrySet()) {
            builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setUrl(builderPath.build().toString());
        bdpRequest.setMethod("GET");
        bdpRequest.setNeedAddCommonParam(true);
        String hostSessionParam = ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).getHostSessionParam();
        if (TextUtils.isEmpty(hostSessionParam)) {
            return new NetResult(null, null, null, ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).createNetErrorInfo(-1, "session is empty", new ReqParamError("session is empty!")));
        }
        bdpRequest.addHeader("x-tma-host-sessionid", hostSessionParam);
        ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).stageRequest((ReqInfoCollect) aLambdaS172S0400000_11.l1, (Map) aLambdaS172S0400000_11.l2, bdpRequest);
        BdpResponse bdpResponseDoRequest = ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).doRequest(((AbsLiveRoomInfoRequester.ApiMethod) aLambdaS172S0400000_11.l0).getApiName(), bdpRequest);
        ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).stageResponse((ReqInfoCollect) aLambdaS172S0400000_11.l1, bdpResponseDoRequest);
        if (bdpResponseDoRequest.isSuccessful()) {
            JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "err_no");
            if (i == 0) {
                Object data = ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).parseData(jSONObject.optJSONObject("data"));
                com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                return new NetResult(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
            }
            return new NetResult(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_msg"), null, null));
        }
        AbsLiveRoomInfoRequester absLiveRoomInfoRequester = (AbsLiveRoomInfoRequester) aLambdaS172S0400000_11.l3;
        int code = bdpResponseDoRequest.getCode();
        String message = bdpResponseDoRequest.getMessage();
        if (message == null) {
            message = "";
        }
        return new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absLiveRoomInfoRequester.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        String str;
        int[] iArr;
        Activity currentActivity;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i("BlankUtil", "半白屏检测 start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        BlankViewUtil blankViewUtil = BlankViewUtil.INSTANCE;
        if (blankViewUtil.getUseOldModel()) {
            str = "bdp_half_blank_screen_detection";
        } else {
            str = "bdp_half_blank_classify_detection";
        }
        Activity currentActivity2 = null;
        String absolutePath = null;
        BlankViewUtil.DetectResult detectResult = new BlankViewUtil.DetectResult(false, false, false, false, str, null, null, null, null, null, "", -1L, -1L, -1L, -1L, -1L, false, -1, null);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TaskConfig taskConfig = new TaskConfig(detectResult.getModel());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「半白屏检测」用旧模型 ");
        sb.append(blankViewUtil.getUseOldModel());
        sb.append(", ");
        sb.append(taskConfig.getKey());
        BdpLogger.i("BlankUtil", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        PuppetValue puppetValueSuspendChain = map.suspendChain();
        final BlankViewUtil$checkPartialBlank$1$callback$1 blankViewUtil$checkPartialBlank$1$callback$1 = new BlankViewUtil$checkPartialBlank$1$callback$1(jCurrentTimeMillis, taskConfig, (BdpAppContext) aLambdaS172S0400000_11.l0, map, detectResult, jElapsedRealtime, puppetValueSuspendChain);
        Bitmap bitmapCropTopBottomBar = (Bitmap) aLambdaS172S0400000_11.l2;
        if (((BlankViewUtil.DetectorConfig) aLambdaS172S0400000_11.l1).getSnapshotOpt() && (iArr = (int[]) aLambdaS172S0400000_11.l3) != null) {
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iArr[i] > 0) {
                    int[] iArr2 = (int[]) aLambdaS172S0400000_11.l3;
                    int[] iArrCopyOf = Arrays.copyOf(iArr2, iArr2.length);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                    Object obj3 = map.get("is_custom_title_bar");
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(obj3, bool)) {
                        iArrCopyOf[0] = 0;
                    }
                    if (Intrinsics.areEqual(map.get("is_custom_bottom_bar"), bool)) {
                        iArrCopyOf[1] = 0;
                    }
                    int length2 = iArrCopyOf.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            break;
                        }
                        if (iArrCopyOf[i2] <= 0) {
                            i2++;
                        } else {
                            try {
                                PictureServiceUtil pictureServiceUtil = PictureServiceUtil.INSTANCE;
                                BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS172S0400000_11.l0;
                                if (bdpAppContext != null) {
                                    currentActivity = bdpAppContext.getCurrentActivity();
                                } else {
                                    currentActivity = null;
                                }
                                Bitmap bitmap = (Bitmap) aLambdaS172S0400000_11.l2;
                                BdpAppContext bdpAppContext2 = (BdpAppContext) aLambdaS172S0400000_11.l0;
                                if (bdpAppContext2 != null) {
                                    currentActivity2 = bdpAppContext2.getCurrentActivity();
                                }
                                bitmapCropTopBottomBar = pictureServiceUtil.cropTopBottomBar(currentActivity, bitmap, iArrCopyOf, pictureServiceUtil.getScale(360.0f, currentActivity2));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.tt.m.uti.BlankViewUtil$checkPartialBlank$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                BdpLogger.e("BlankUtil", "「半白屏检测」 exception", th);
                            }
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        if (ProcessUtil.isMainProcess(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())) {
            BdpLogger.i("BlankUtil", "「半白屏检测」在主进程触发");
            ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).partialBlankCheck(bitmapCropTopBottomBar, taskConfig, jSONObject, blankViewUtil$checkPartialBlank$1$callback$1, false);
        } else {
            BdpLogger.i("BlankUtil", "「半白屏检测」在子进程触发");
            Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            StrategyPictureUtil strategyPictureUtil = StrategyPictureUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            File pic$default = StrategyPictureUtil.formatPic$default(strategyPictureUtil, context, bitmapCropTopBottomBar, true, null, 0L, 24, null);
            map.put("snapshot_file", pic$default);
            MainStrategyProvider mainStrategyProvider = (MainStrategyProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainStrategyProvider.class);
            if (pic$default != null) {
                absolutePath = pic$default.getAbsolutePath();
            }
            mainStrategyProvider.partialBlankCheck(absolutePath, taskConfig, jSONObject, false, new IpcBaseCallback<TaskResultIpcWrapper>() { // from class: com.tt.miniapp.util.BlankViewUtil$checkPartialBlank$1$3
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i3, String str2, TaskResultIpcWrapper taskResultIpcWrapper) {
                    if (i3 == 100 && taskResultIpcWrapper != null) {
                        blankViewUtil$checkPartialBlank$1$callback$1.onResult(taskResultIpcWrapper.getSuccess(), taskResultIpcWrapper.getError(), taskResultIpcWrapper.getOutputData(), taskResultIpcWrapper.getExtraParams(), taskResultIpcWrapper.getPackageInfo());
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("partialBlankCheck ipc fail, message: ");
                    sb2.append(str2);
                    BdpLogger.e("BlankUtil", StringBuilderCache.release(sb2));
                }
            });
        }
        return (BlankViewUtil.DetectResult) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS172S0400000_11 aLambdaS172S0400000_11, Object obj, Object obj2) {
        int i;
        SchemaInfo.Host host;
        Flow map = (Flow) obj;
        ArrayList it = (ArrayList) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((ArrayList) aLambdaS172S0400000_11.l3).iterator();
        while (it2.hasNext()) {
            MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) it2.next();
            SchemaInfo.Builder builder = new SchemaInfo.Builder();
            builder.appId(miniAppMetaInfo.appId);
            if (miniAppMetaInfo.isGame) {
                host = SchemaInfo.Host.MICROGAME;
            } else {
                host = SchemaInfo.Host.MICROAPP;
            }
            builder.host(host);
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null) {
                if (miniAppMetaInfo.isScGame) {
                    arrayList.add(new C472360IXn(schemaInfoBuild, miniAppMetaInfo));
                } else {
                    arrayList2.add(new C472360IXn(schemaInfoBuild, miniAppMetaInfo));
                }
            }
        }
        int i2 = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appSize=");
        sb.append(((List) aLambdaS172S0400000_11.l0).size());
        sb.append(", gameSize=");
        sb.append(((List) aLambdaS172S0400000_11.l2).size());
        sb.append(", entitySize=");
        sb.append(arrayList.size() + arrayList2.size());
        BdpLogger.i("SilenceUpdateManager", StringBuilderCache.release(sb));
        final ALambdaS285S0300000_11 aLambdaS285S0300000_11 = new ALambdaS285S0300000_11(new AtomicInteger(arrayList2.size()), (AtomicInteger) aLambdaS172S0400000_11.l1, (Context) arrayList, (ArrayList<C472360IXn>) 6);
        if (arrayList2.size() == 0) {
            aLambdaS285S0300000_11.invoke();
            return Boolean.TRUE;
        }
        Context context = (Context) aLambdaS172S0400000_11.l1;
        ExtraParams.Companion companion = ExtraParams.Companion;
        int i3 = 2;
        ExtraParams extraParamsCreate = companion.create(MapsKt__MapsKt.mapOf(TuplesKt.to("launch_from", "silence_update"), TuplesKt.to("__inner_preload_type", "silence")));
        PreloadTask.PreloadStateListener preloadStateListener = new PreloadTask.PreloadStateListener() { // from class: X.0IXm
            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadPause(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadProgress(PreloadTask preloadTask, int i4) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadResume(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadStart(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadCancel(PreloadTask preloadTask, String reason) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(reason, "reason");
                aLambdaS285S0300000_11.invoke();
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadFail(PreloadTask preloadTask, String errMsg) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                aLambdaS285S0300000_11.invoke();
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadFinish(PreloadTask preloadTask, MiniAppFileDao fileDao) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(fileDao, "fileDao");
                aLambdaS285S0300000_11.invoke();
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        if (extraParamsCreate == null) {
            extraParamsCreate = companion.create((Map<String, String>) null);
        }
        String preloadId = extraParamsCreate.getPreloadId();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C472360IXn entity = (C472360IXn) it3.next();
            Intrinsics.checkNotNullParameter(entity, "entity");
            int downloadPriority = entity.getDownloadPriority();
            if (downloadPriority != i2) {
                if (downloadPriority != i3) {
                    i = -1;
                } else {
                    i = -3;
                }
            } else {
                i = -2;
            }
            SchemaInfo schemaInfo = entity.getSchemaInfo();
            if (schemaInfo != null) {
                PreloadTask preloadTask = new PreloadTask(context, MiniAppPreloadManager.LIZIZ(schemaInfo, extraParamsCreate.extraMap), extraParamsCreate, 0, i, TriggerType.silence, false, preloadId, preloadStateListener, entity.LIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("silenceUpdateTask:");
                sb2.append(preloadTask.taskId);
                sb2.append(" put preload task to queue appId:");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb2), entity.getAppId(), "priority:", Integer.valueOf(i));
                MiniAppPreloadManager.LIZ(preloadTask);
            }
            i2 = 1;
            i3 = 2;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(Ref.LongRef longRef, Ref.LongRef longRef2, MiniAppMetaRequester miniAppMetaRequester, BatchMetaParams batchMetaParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = longRef;
        this.l2 = longRef2;
        this.l3 = miniAppMetaRequester;
        this.l0 = batchMetaParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, Ref.ObjectRef<String> objectRef, LiveReservationCardController liveReservationCardController, Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit> function4) {
        super(2);
        this.$t = function4;
        this.l1 = atomicBoolean;
        this.l2 = atomicBoolean2;
        this.l3 = objectRef;
        this.l0 = liveReservationCardController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S0400000_11(Function3 function3, Function3<? super Flow, ? super R, ? super Accumulate<C>, Chain<N>> function32, Flow flow, R r, Accumulate<C> accumulate) {
        super(2);
        this.$t = accumulate;
        this.l1 = function3;
        this.l2 = function32;
        this.l3 = flow;
        this.l0 = r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(Ref.LongRef longRef, Ref.LongRef longRef2, MiniAppMetaRequester miniAppMetaRequester, BatchGameMetaParams batchGameMetaParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = longRef;
        this.l2 = longRef2;
        this.l3 = miniAppMetaRequester;
        this.l0 = batchGameMetaParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(MiniAppMetaInfo miniAppMetaInfo, Context context, SchemaInfo schemaInfo, TriggerType triggerType, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppMetaInfo;
        this.l0 = context;
        this.l2 = schemaInfo;
        this.l3 = triggerType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(LaunchInfo launchInfo, MiniAppLaunchConfig miniAppLaunchConfig, SchemaInfo schemaInfo, BdpAppStatusListener bdpAppStatusListener, int i) {
        super(2);
        this.$t = i;
        this.l2 = launchInfo;
        this.l1 = miniAppLaunchConfig;
        this.l3 = schemaInfo;
        this.l0 = bdpAppStatusListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(Bitmap bitmap, BlankViewUtil.DetectorConfig detectorConfig, int[] iArr, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l2 = bitmap;
        this.l1 = detectorConfig;
        this.l3 = iArr;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S0400000_11(BlankViewUtil.DetectorConfig detectorConfig, BdpAppContext bdpAppContext, int[] iArr, BlankViewUtil.DetectResult detectResult, int i) {
        super(2);
        this.$t = i;
        this.l2 = detectorConfig;
        this.l0 = bdpAppContext;
        this.l3 = iArr;
        this.l1 = detectResult;
    }
}
