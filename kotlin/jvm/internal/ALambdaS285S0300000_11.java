package kotlin.jvm.internal;

import X.AbstractC484120Irv;
import X.AbstractC495700JPh;
import X.C0IXY;
import X.C0IZ9;
import X.C0J2A;
import X.C0J50;
import X.C0J9U;
import X.C0JBE;
import X.C0JBX;
import X.C0JI2;
import X.C0JQ2;
import X.C0JRS;
import X.C1783250wOe;
import X.C2226471ByM;
import X.C2226751Byo;
import X.C472360IXn;
import X.C472600IYl;
import X.C473260IaP;
import X.C474950Id8;
import X.C475150IdS;
import X.C475990Ieo;
import X.C482270Iow;
import X.C482310Ip0;
import X.C483820IrR;
import X.C484140Irx;
import X.C484380IsL;
import X.C485550IuE;
import X.C487250Iwy;
import X.C490060J3p;
import X.C491500J9d;
import X.C491620J9p;
import X.C492590JDi;
import X.C492770JEa;
import X.C495710JPi;
import X.C496620JSv;
import X.C496820JTp;
import X.InterfaceC485590IuI;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckRequestAdapter;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.service.IBdpUnityGamePkgManagerService;
import com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl;
import com.bytedance.bdp.app.miniapp.se.permission.JointAuthorizeServiceImpl;
import com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpBottomMenuConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.cloudgame.UnityCloudGameAbility;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.ipc.binder.GLiveIPCBridge;
import com.bytedance.minigame.merge.app.minigame.live.ipc.binder.GLiveIPCBridge$startLiving$ipcCallbackFilter$1;
import com.bytedance.minigame.merge.app.minigame.live.ipc.binder.MainGameIpcProvider;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveSwitchUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.suffix.ui.GLiveRedeemDialog;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowMoreGamesModalApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsInsertHTMLWebViewApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsRemoveHTMLWebViewApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsUpdateHTMLWebViewApiHandler;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AddCollectModel;
import com.bytedance.minigame.mix.UnityMixService;
import com.bytedance.minigame.nativegame.download.FileInfo;
import com.bytedance.minigame.nativegame.download.MultiPackageFileDownloadManager;
import com.bytedance.minigame.nativegame.downloader.config.SBundleInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.business.route.MiniAppRouterServiceImpl;
import com.minigame.merge.miniapp.business.ui.ActivityEnterViewServiceImpl;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import com.minigame.merge.miniapp.component.nativeview.api.InsertWebViewApiHandler;
import com.minigame.merge.miniapp.component.nativeview.api.RemoveWebViewApiHandler;
import com.minigame.merge.miniapp.component.nativeview.api.UpdateWebViewApiHandler;
import com.minigame.merge.miniapp.exit.popup.NoticeTaskExitDialog;
import com.minigame.merge.miniapp.exit.popup.NoticeTaskExitInterceptor;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.api.handler.ShowMoreGamesModalApiHandler;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.mix.UnityPluginLoadingService;
import com.minigame.merge.miniapp.mix.loading.entity.CustomLoadingConfig;
import com.minigame.merge.miniapp.page.MiniAnchorView;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.prefetch.PreTTRequestManager;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.share.ShareScreenshotDialogHelper;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorSharePlugin;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.business.media.ImageServiceImpl;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.api.ComponentApiCallbackDataHelper;
import com.tt.miniapp.component.nativeview.livepreview.apihandler.ShowLivePreviewApiHandler;
import com.tt.miniapp.component.nativeview.textarea.ConfirmBarLayout;
import com.tt.miniapp.component.webcomponent.WebComponentService;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.container.MiniAppBaseContainerActivity;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.favorite.FavoriteGuideWidgetService;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.pageextract.GetPageTextAndImageApiHandler;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;
import com.tt.miniapp.util.DiagnoseUtils;
import com.tt.miniapp.webbridge.sync.lynxView.UpdateLynxViewHandler;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.ALambdaS1S1400100_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS285S0300000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(C474950Id8 c474950Id8, MiniAppContext miniAppContext, SecurityCheckServiceImpl securityCheckServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l1 = c474950Id8;
        this.l0 = miniAppContext;
        this.l2 = securityCheckServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(InterfaceC485590IuI interfaceC485590IuI, C0J2A c0j2a, UnityMixService unityMixService, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC485590IuI;
        this.l1 = c0j2a;
        this.l2 = unityMixService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(C0J50 c0j50, C492770JEa c492770JEa, MiniAppRouterServiceImpl miniAppRouterServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0j50;
        this.l1 = c492770JEa;
        this.l2 = miniAppRouterServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(C0JI2 c0ji2, ResultCallback resultCallback, ActivityEnterViewServiceImpl activityEnterViewServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0ji2;
        this.l0 = resultCallback;
        this.l2 = activityEnterViewServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(C496820JTp c496820JTp, ShowLivePreviewApiHandler showLivePreviewApiHandler, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = c496820JTp;
        this.l2 = showLivePreviewApiHandler;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(Application application, IAppInfo iAppInfo, LaunchScheduler launchScheduler, int i) {
        super(0);
        this.$t = i;
        this.l1 = application;
        this.l0 = iAppInfo;
        this.l2 = launchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl, SchemaInfo schemaInfo, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = interactLaunchSchedulerServiceImpl;
        this.l1 = schemaInfo;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(AppLaunchScheduler appLaunchScheduler, C0IXY c0ixy, LaunchData launchData, int i) {
        super(0);
        this.$t = i;
        this.l2 = appLaunchScheduler;
        this.l1 = c0ixy;
        this.l0 = launchData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(PhoneNumberServiceImpl.AnonymousClass1 anonymousClass1, PhoneNumberServiceImpl.AnonymousClass1 anonymousClass12, PhoneNumberServiceImpl phoneNumberServiceImpl, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = anonymousClass1;
        this.l2 = anonymousClass12;
        this.l0 = phoneNumberServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(JointAuthorizeServiceImpl jointAuthorizeServiceImpl, View view, C0JBE c0jbe, int i) {
        super(0);
        this.$t = i;
        this.l2 = jointAuthorizeServiceImpl;
        this.l1 = view;
        this.l0 = c0jbe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(NetResult netResult, NetResult<C475990Ieo> netResult2, FavoriteService.AddFavoriteConfig addFavoriteConfig, FavoriteServiceImpl favoriteServiceImpl) {
        super(0);
        this.$t = favoriteServiceImpl;
        this.l1 = netResult;
        this.l0 = netResult2;
        this.l2 = addFavoriteConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(NetResult netResult, NetResult<AddCollectModel> netResult2, FavoriteService.AddFavoriteConfig addFavoriteConfig, com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl favoriteServiceImpl) {
        super(0);
        this.$t = favoriteServiceImpl;
        this.l1 = netResult;
        this.l0 = netResult2;
        this.l2 = addFavoriteConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(GameLiveServiceImpl gameLiveServiceImpl, GameLiveServiceImpl gameLiveServiceImpl2, Ref.ObjectRef<SuffixMetaEntity> objectRef, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = gameLiveServiceImpl;
        this.l0 = gameLiveServiceImpl2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(MainGameIpcProvider mainGameIpcProvider, MainGameIpcProvider mainGameIpcProvider2, Bundle bundle, IpcBaseCallback<Bundle> ipcBaseCallback) {
        super(0);
        this.$t = ipcBaseCallback;
        this.l2 = mainGameIpcProvider;
        this.l1 = mainGameIpcProvider2;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(MainGameIpcProvider mainGameIpcProvider, Bundle bundle, GLiveIPCBridge$startLiving$ipcCallbackFilter$1 gLiveIPCBridge$startLiving$ipcCallbackFilter$1, int i) {
        super(0);
        this.$t = i;
        this.l2 = mainGameIpcProvider;
        this.l1 = bundle;
        this.l0 = gLiveIPCBridge$startLiving$ipcCallbackFilter$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(GLiveRedeemDialog gLiveRedeemDialog, GLiveRedeemDialog gLiveRedeemDialog2, ArrayList<GameAppInfo> arrayList, Object obj) {
        super(0);
        this.$t = obj;
        this.l2 = gLiveRedeemDialog;
        this.l0 = gLiveRedeemDialog2;
        this.l1 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(MultiPackageFileDownloadManager multiPackageFileDownloadManager, FileInfo fileInfo, SBundleInfo sBundleInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = multiPackageFileDownloadManager;
        this.l1 = fileInfo;
        this.l0 = sBundleInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(SBundleInfo sBundleInfo, MultiPackageFileDownloadManager multiPackageFileDownloadManager, FileInfo fileInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = sBundleInfo;
        this.l2 = multiPackageFileDownloadManager;
        this.l0 = fileInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(AwemeMainIpcProvider awemeMainIpcProvider, IBatManManger iBatManManger, UnityCloudGameAbility unityCloudGameAbility, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeMainIpcProvider;
        this.l0 = iBatManManger;
        this.l2 = unityCloudGameAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(MiniAppRouterServiceImpl miniAppRouterServiceImpl, MiniAppRouterServiceImpl miniAppRouterServiceImpl2, RouterService.OpenSchemaEntity openSchemaEntity, ExtendOperateListener<OpenSchemaError> extendOperateListener) {
        super(0);
        this.$t = extendOperateListener;
        this.l2 = miniAppRouterServiceImpl;
        this.l0 = miniAppRouterServiceImpl2;
        this.l1 = openSchemaEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(InsertWebViewApiHandler insertWebViewApiHandler, AbsInsertHTMLWebViewApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = insertWebViewApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(RemoveWebViewApiHandler removeWebViewApiHandler, AbsRemoveHTMLWebViewApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = removeWebViewApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(UpdateWebViewApiHandler updateWebViewApiHandler, AbsUpdateHTMLWebViewApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = updateWebViewApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(NoticeTaskExitInterceptor noticeTaskExitInterceptor, C0JBX c0jbx, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l2 = noticeTaskExitInterceptor;
        this.l1 = c0jbx;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(AwemeFeedWidgetServiceImpl awemeFeedWidgetServiceImpl, Bitmap bitmap, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l2 = awemeFeedWidgetServiceImpl;
        this.l1 = bitmap;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(FeedDirectPlayCardService feedDirectPlayCardService, SchemaInfo schemaInfo, LaunchData launchData, int i) {
        super(0);
        this.$t = i;
        this.l2 = feedDirectPlayCardService;
        this.l1 = schemaInfo;
        this.l0 = launchData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(ShowMoreGamesModalApiHandler showMoreGamesModalApiHandler, AbsShowMoreGamesModalApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = showMoreGamesModalApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(UnityPluginLoadingService unityPluginLoadingService, FragmentActivity fragmentActivity, CustomLoadingConfig customLoadingConfig, int i) {
        super(0);
        this.$t = i;
        this.l2 = unityPluginLoadingService;
        this.l0 = fragmentActivity;
        this.l1 = customLoadingConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(MiniAnchorView miniAnchorView, BdpAnchorConfig bdpAnchorConfig, ShareInfoModel shareInfoModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = miniAnchorView;
        this.l0 = bdpAnchorConfig;
        this.l1 = shareInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(PkgSources pkgSources, MiniAppMetaInfo miniAppMetaInfo, MiniAppMetaInfo miniAppMetaInfo2, int i) {
        super(0);
        this.$t = i;
        this.l2 = pkgSources;
        this.l1 = miniAppMetaInfo;
        this.l0 = miniAppMetaInfo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(MoreMenuHelperService moreMenuHelperService, MoreMenuHelperService moreMenuHelperService2, FollowAwemeModel followAwemeModel, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = moreMenuHelperService;
        this.l0 = moreMenuHelperService2;
        this.l1 = followAwemeModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(LiveAnchorPlugin liveAnchorPlugin, LiveAnchorPlugin liveAnchorPlugin2, Activity activity, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = liveAnchorPlugin;
        this.l0 = liveAnchorPlugin2;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(ImageServiceImpl imageServiceImpl, Activity activity, BdpBottomMenuConfig bdpBottomMenuConfig, int i) {
        super(0);
        this.$t = i;
        this.l2 = imageServiceImpl;
        this.l1 = activity;
        this.l0 = bdpBottomMenuConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(BaseAppComponent baseAppComponent, JSONObject jSONObject, UpdateLynxViewHandler updateLynxViewHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseAppComponent;
        this.l1 = jSONObject;
        this.l2 = updateLynxViewHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(com.tt.miniapp.component.nativeview.api.RemoveWebViewApiHandler removeWebViewApiHandler, C0JRS c0jrs, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = removeWebViewApiHandler;
        this.l1 = c0jrs;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(com.tt.miniapp.component.nativeview.api.UpdateWebViewApiHandler updateWebViewApiHandler, C0JQ2 c0jq2, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = updateWebViewApiHandler;
        this.l1 = c0jq2;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(GetPageTextAndImageApiHandler getPageTextAndImageApiHandler, JSONObject jSONObject, C496620JSv c496620JSv, int i) {
        super(0);
        this.$t = i;
        this.l2 = getPageTextAndImageApiHandler;
        this.l0 = jSONObject;
        this.l1 = c496620JSv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, Context context, ArrayList<C472360IXn> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = atomicInteger;
        this.l0 = atomicInteger2;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, RouterService.OpenMiniAppEntity openMiniAppEntity, com.tt.miniapp.business.route.MiniAppRouterServiceImpl miniAppRouterServiceImpl) {
        super(0);
        this.$t = miniAppRouterServiceImpl;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l2 = openMiniAppEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, RouterService.OpenMiniAppEntity openMiniAppEntity, MiniAppRouterServiceImpl miniAppRouterServiceImpl) {
        super(0);
        this.$t = miniAppRouterServiceImpl;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l2 = openMiniAppEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(JSONObject jSONObject, Bundle bundle, LiveAnchorSharePlugin liveAnchorSharePlugin, int i) {
        super(0);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = bundle;
        this.l2 = liveAnchorSharePlugin;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) aLambdaS285S0300000_11.l1;
        final IBatManManger iBatManManger = (IBatManManger) aLambdaS285S0300000_11.l0;
        final UnityCloudGameAbility unityCloudGameAbility = (UnityCloudGameAbility) aLambdaS285S0300000_11.l2;
        awemeMainIpcProvider.installPlugin("com.ss.android.ugc.aweme.plugin.xground.player", new IpcBaseCallback<Bundle>() { // from class: com.bytedance.minigame.cloudgame.UnityCloudGameAbility$checkXplayPluginAndInitCloudGame$1$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Bundle bundle) {
                C484140Irx c484140Irx = AbstractC484120Irv.Companion;
                c484140Irx.getClass();
                String str2 = AbstractC484120Irv.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("imczy onResponse() called with: statusCode = ");
                sb.append(i);
                sb.append(", message = ");
                sb.append(str);
                sb.append(", result = ");
                sb.append(bundle);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                c484140Irx.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("imczy onResponse() called checkXplayPluginIsReady = ");
                sb2.append(iBatManManger.LIZIZ(unityCloudGameAbility.LIZ.getApplicationContext()));
                BdpLogger.i(str2, StringBuilderCache.release(sb2));
                BdpPool.runOnMain(new ALambdaS156S0101000_11(i, unityCloudGameAbility, 4));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((MainGameIpcProvider) aLambdaS285S0300000_11.l2).startLiving((Bundle) aLambdaS285S0300000_11.l1, (GLiveIPCBridge$startLiving$ipcCallbackFilter$1) aLambdaS285S0300000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((MainGameIpcProvider) aLambdaS285S0300000_11.l2).startLiving((Bundle) aLambdaS285S0300000_11.l1, (IpcBaseCallback) aLambdaS285S0300000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((MainGameIpcProvider) aLambdaS285S0300000_11.l2).startLiving((Bundle) aLambdaS285S0300000_11.l1, (IpcBaseCallback) aLambdaS285S0300000_11.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        GLiveSwitchUtil.INSTANCE.callResult((GameLiveServiceImpl) aLambdaS285S0300000_11.l2, (SuffixMetaEntity) ((Ref.ObjectRef) aLambdaS285S0300000_11.l0).element, (Function1) aLambdaS285S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        GLiveSwitchUtil.INSTANCE.callResult((GameLiveServiceImpl) aLambdaS285S0300000_11.l2, (SuffixMetaEntity) aLambdaS285S0300000_11.l0, (Function1) aLambdaS285S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        new MultiPackageFileDownloadManager.MultiFileUnzipper((MultiPackageFileDownloadManager) aLambdaS285S0300000_11.l2, (FileInfo) aLambdaS285S0300000_11.l1, (SBundleInfo) aLambdaS285S0300000_11.l0).unZipFileInfoAndUpdateDownloadState();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((SBundleInfo) aLambdaS285S0300000_11.l1).compatDeleteSaveFile();
        ((MultiPackageFileDownloadManager) aLambdaS285S0300000_11.l2).bdpDownLoadTask((FileInfo) aLambdaS285S0300000_11.l0, (SBundleInfo) aLambdaS285S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        C491620J9p c491620J9p = (C491620J9p) aLambdaS285S0300000_11.l2;
        ShareScreenshotDialogHelper.LIZ(c491620J9p.LIZ, (Activity) aLambdaS285S0300000_11.l0, (Bitmap) aLambdaS285S0300000_11.l1, new ALambdaS948S0100000_11(c491620J9p, 355));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((MoreMenuHelperService) aLambdaS285S0300000_11.l2).openAwemeUserProfileOnResume((FollowAwemeModel) aLambdaS285S0300000_11.l0, (Function1) aLambdaS285S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        MiniAppBaseContainerActivity miniAppBaseContainerActivity = (MiniAppBaseContainerActivity) aLambdaS285S0300000_11.l0;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS285S0300000_11.l2;
        SafeBundle launchBundle = (SafeBundle) aLambdaS285S0300000_11.l1;
        Intrinsics.checkNotNullExpressionValue(launchBundle, "launchBundle");
        miniAppBaseContainerActivity.restartMiniApp(schemaInfo, launchBundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        BdpHostImageXUploadListener bdpHostImageXUploadListener = (BdpHostImageXUploadListener) aLambdaS285S0300000_11.l2;
        C475150IdS c475150IdS = (C475150IdS) aLambdaS285S0300000_11.l0;
        bdpHostImageXUploadListener.onResult(c475150IdS.LIZIZ, c475150IdS.LIZ, c475150IdS.LIZJ, (Map) aLambdaS285S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((BaseAppComponent) aLambdaS285S0300000_11.l0).updateView(ParamsProvider.Companion.from((JSONObject) aLambdaS285S0300000_11.l1), (UpdateLynxViewHandler) aLambdaS285S0300000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        GLiveIPCBridge gLiveIPCBridge = GLiveIPCBridge.INSTANCE;
        GameLiveServiceImpl service = ((GLiveRedeemDialog) aLambdaS285S0300000_11.l2).getService();
        ArrayList arrayList = (ArrayList) aLambdaS285S0300000_11.l0;
        Object pos = aLambdaS285S0300000_11.l1;
        Intrinsics.checkNotNullExpressionValue(pos, "pos");
        Object obj = arrayList.get(((Number) pos).intValue());
        Intrinsics.checkNotNullExpressionValue(obj, "gameList[pos]");
        gLiveIPCBridge.jumpToGame(service, (IAppInfo) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((C485550IuE) ((InterfaceC485590IuI) aLambdaS285S0300000_11.l0)).LIZ.mGameAbility = (C0J2A) aLambdaS285S0300000_11.l1;
        BdpPool.postMain(100L, new ALambdaS842S0100000_11((UnityMixService) aLambdaS285S0300000_11.l2, 344));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        C483820IrR.LJFF((String) ((Ref.ObjectRef) aLambdaS285S0300000_11.l1).element, ((RouterService.OpenMiniAppEntity) aLambdaS285S0300000_11.l0).isOpenMiniGame(), ((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext());
        ((MiniAppStatusService) ((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((C0J50) aLambdaS285S0300000_11.l0, (C492770JEa) aLambdaS285S0300000_11.l1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getCurrentActivity(), 0);
        ((MiniGameMenuToastService) ((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(MiniGameMenuToastService.class)).finishSchemaPage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((C0J50) aLambdaS285S0300000_11.l0, (C492770JEa) aLambdaS285S0300000_11.l1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getCurrentActivity(), 0);
        ((MiniGameMenuToastService) ((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(MiniGameMenuToastService.class)).finishSchemaPage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        C0JI2 c0ji2 = (C0JI2) aLambdaS285S0300000_11.l1;
        if (c0ji2 == null) {
            ResultCallback resultCallback = (ResultCallback) aLambdaS285S0300000_11.l0;
            if (resultCallback != null) {
                resultCallback.onFailed(-2, "response error");
            }
        } else {
            ((ActivityEnterViewServiceImpl) aLambdaS285S0300000_11.l2).showView(c0ji2, (ResultCallback) aLambdaS285S0300000_11.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        NativeComponentService nativeComponentService = (NativeComponentService) ((RemoveWebViewApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(NativeComponentService.class);
        Integer num = ((AbsRemoveHTMLWebViewApiHandler.ParamParser) aLambdaS285S0300000_11.l1).htmlId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.htmlId");
        ((RemoveWebViewApiHandler) aLambdaS285S0300000_11.l2).callbackData(C495710JPi.LIZ((ApiInvokeInfo) aLambdaS285S0300000_11.l0, nativeComponentService.destroyComponent(num.intValue(), null)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        String str;
        AppbrandViewWindowRoot viewWindowRoot = ((MiniAppViewService) ((AppLaunchScheduler) aLambdaS285S0300000_11.l2).LIZ.getService(MiniAppViewService.class)).getViewWindowRoot();
        C0IXY c0ixy = (C0IXY) aLambdaS285S0300000_11.l1;
        if (c0ixy == null || (str = c0ixy.LIZIZ) == null) {
            str = "";
        }
        viewWindowRoot.reLaunchByUrl(str, ((LaunchData) aLambdaS285S0300000_11.l0).routeId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        NoticeTaskExitDialog noticeTaskExitDialog = new NoticeTaskExitDialog(((NoticeTaskExitInterceptor) aLambdaS285S0300000_11.l2).LIZ, ((C0JBX) aLambdaS285S0300000_11.l1).LIZ());
        Activity activity = (Activity) aLambdaS285S0300000_11.l0;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        noticeTaskExitDialog.showDialog((FragmentActivity) activity);
        C482310Ip0.LJIJ(((NoticeTaskExitInterceptor) aLambdaS285S0300000_11.l2).LIZ, "activity");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((MiniAnchorView) aLambdaS285S0300000_11.l2).setVisibility(8);
        BdpPool.execute(new ALambdaS285S0300000_11((MiniAnchorView) aLambdaS285S0300000_11.l2, (BdpAnchorConfig) aLambdaS285S0300000_11.l0, (ShareInfoModel) aLambdaS285S0300000_11.l1, 36));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mountPage, onLiveAnchorShareMiniApp, mount_params = ");
        sb.append((JSONObject) aLambdaS285S0300000_11.l1);
        BdpLogger.i("LiveSharePlugin", StringBuilderCache.release(sb));
        ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onLiveAnchorShareMiniApp((Bundle) aLambdaS285S0300000_11.l0);
        final LiveAnchorSharePlugin liveAnchorSharePlugin = (LiveAnchorSharePlugin) aLambdaS285S0300000_11.l2;
        BdpPool.postMain(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorSharePlugin$mountPage$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((LaunchScheduler) liveAnchorSharePlugin.LIZ.getService(LaunchScheduler.class)).tryFinishApp(100);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        Application application = (Application) aLambdaS285S0300000_11.l1;
        String appId = ((IAppInfo) aLambdaS285S0300000_11.l0).getAppId();
        Intrinsics.checkNotNull(appId);
        SchemaInfo schemeInfo = ((IAppInfo) aLambdaS285S0300000_11.l0).getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        InnerHostProcessBridge.restartApp(application, appId, schemeInfo.toSchema(), ((LaunchScheduler) aLambdaS285S0300000_11.l2).getStartMode());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(((ImageServiceImpl) aLambdaS285S0300000_11.l2).TAG, "showMenu");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getBottomMenuDialog((Activity) aLambdaS285S0300000_11.l1, (BdpBottomMenuConfig) aLambdaS285S0300000_11.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        if (!((PhoneNumberServiceImpl.AnonymousClass1) aLambdaS285S0300000_11.l1).LIZ) {
            PhoneNumberServiceImpl.Companion.getClass();
            C487250Iwy.LIZ().unregisterEventSubscriber(((PhoneNumberServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getAppInfo().getAppId(), "ma_publish_to_client_event");
            ((Function0) aLambdaS285S0300000_11.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        C472600IYl.LJ((JSONObject) aLambdaS285S0300000_11.l0, ((InteractLaunchSchedulerServiceImpl) aLambdaS285S0300000_11.l2).getAppContext(), (SchemaInfo) aLambdaS285S0300000_11.l1);
        InteractGameContext appContext = ((InteractLaunchSchedulerServiceImpl) aLambdaS285S0300000_11.l2).getAppContext();
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS285S0300000_11.l1;
        JSONObject jSONObject = (JSONObject) aLambdaS285S0300000_11.l0;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_load_start", appContext, schemaInfo, null, C482270Iow.LIZ);
        builder.kv("launch_type", appContext.getAppInfo().getLaunchType());
        builder.addKVJsonObject(C472600IYl.LJIIIIZZ(jSONObject));
        builder.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        String appId;
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_interact_preload_start", (BdpAppContext) aLambdaS285S0300000_11.l0, (SchemaInfo) aLambdaS285S0300000_11.l2, null, C482270Iow.LIZ);
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS285S0300000_11.l2;
        if (schemaInfo != null) {
            appId = schemaInfo.getAppId();
        } else {
            appId = null;
        }
        builder.kv("mp_id", appId);
        Map map = (Map) aLambdaS285S0300000_11.l1;
        if (map != null) {
            builder.kv(Scene.SCENE_SERVICE, map.get(Scene.SCENE_SERVICE));
            builder.kv("launch_from", ((Map) aLambdaS285S0300000_11.l1).get("launch_from"));
            builder.kv("location", ((Map) aLambdaS285S0300000_11.l1).get("location"));
            builder.addKVJsonObject(C472600IYl.LJII((Map) aLambdaS285S0300000_11.l1));
        }
        builder.flush();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS285S0300000_11 r5) {
        /*
            java.lang.Object r0 = r5.l0
            X.1Byo r0 = (X.C2226751Byo) r0
            android.view.ViewParent r0 = r0.getParent()
            r4 = 0
            r3 = 1
            if (r0 != 0) goto L40
            java.lang.Object r0 = r5.l2
            com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard r0 = (com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard) r0
            java.lang.String r2 = r0.LIZ
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "try add card view"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)
            java.lang.Object r0 = r5.l1
            X.1ByM r0 = (X.C2226471ByM) r0
            android.view.ViewGroup r1 = r0.LJIIIZ
            if (r1 == 0) goto L2e
            java.lang.Object r0 = r5.l0
            X.1Byo r0 = (X.C2226751Byo) r0
            r1.addView(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L3d
        L2e:
            java.lang.Object r0 = r5.l2
            com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard r0 = (com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard) r0
            java.lang.String r2 = r0.LIZ
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "add card view failed: parent view is null"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r2, r1)
        L3d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            java.lang.Object r0 = r5.l2
            com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard r0 = (com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard) r0
            java.lang.String r2 = r0.LIZ
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "has added card view, update location"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS285S0300000_11.invoke$10(kotlin.jvm.internal.ALambdaS285S0300000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        C484380IsL c484380IsL = (C484380IsL) aLambdaS285S0300000_11.l2;
        Integer numValueOf = null;
        c484380IsL.LIZJ = c484380IsL.LJ((BdpAppContext) aLambdaS285S0300000_11.l0, (PageRouteParams) aLambdaS285S0300000_11.l1, null, true);
        String str = ((C484380IsL) aLambdaS285S0300000_11.l2).LIZ;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create mCacheRenderView: ");
        C490060J3p c490060J3p = ((C484380IsL) aLambdaS285S0300000_11.l2).LIZJ;
        if (c490060J3p != null) {
            numValueOf = Integer.valueOf(c490060J3p.getRenderViewId());
        }
        sb.append(numValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i(str, objArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        NativeComponentService nativeComponentService = (NativeComponentService) ((UpdateWebViewApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(NativeComponentService.class);
        Integer num = ((AbsUpdateHTMLWebViewApiHandler.ParamParser) aLambdaS285S0300000_11.l1).htmlId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.htmlId");
        ((UpdateWebViewApiHandler) aLambdaS285S0300000_11.l2).callbackData(C495710JPi.LIZ((ApiInvokeInfo) aLambdaS285S0300000_11.l0, nativeComponentService.updateComponent(num.intValue(), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS285S0300000_11.l0).getJsonParams().toJson()), null)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        FragmentActivity gameActivity = ((MoreGameManager) ((ShowMoreGamesModalApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(MoreGameManager.class)).getGameActivity();
        if (gameActivity == null) {
            ((ShowMoreGamesModalApiHandler) aLambdaS285S0300000_11.l2).callbackJumpFailed("no render founded");
        } else {
            final String strOnV1EntranceTrigger = ((MoreGameManager) ((ShowMoreGamesModalApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(MoreGameManager.class)).onV1EntranceTrigger(gameActivity, ((AbsShowMoreGamesModalApiHandler.ParamParser) aLambdaS285S0300000_11.l1).appLaunchOptions, false, new C492590JDi(((ApiInvokeInfo) aLambdaS285S0300000_11.l0).getApiRuntime(), ((ShowMoreGamesModalApiHandler) aLambdaS285S0300000_11.l2).getCurrentApiRuntime()));
            final ShowMoreGamesModalApiHandler showMoreGamesModalApiHandler = (ShowMoreGamesModalApiHandler) aLambdaS285S0300000_11.l2;
            BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0IzD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final boolean resFromMsg = MGUtil.getResFromMsg(strOnV1EntranceTrigger);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MG res: ");
                    sb.append(strOnV1EntranceTrigger);
                    AppBrandLogger.d("_MG_ShowMoreGamesModal", StringBuilderCache.release(sb));
                    if (resFromMsg) {
                        showMoreGamesModalApiHandler.callbackOk();
                    } else {
                        showMoreGamesModalApiHandler.callbackJumpFailed(strOnV1EntranceTrigger);
                    }
                    final BdpAppContext context = showMoreGamesModalApiHandler.getContext();
                    final String str = strOnV1EntranceTrigger;
                    int i = C482310Ip0.LIZIZ;
                    C0J9U.LJFF(new Runnable() { // from class: X.0Ip6
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ boolean b = false;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2;
                            String str3;
                            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_component_click", context, null, null);
                            c473260IaPLIZ.LIZ.kv("component_name", "in_mp_jump");
                            if (this.b) {
                                str2 = "native";
                            } else {
                                str2 = "api";
                            }
                            c473260IaPLIZ.LIZ.kv("component_style", str2);
                            if (resFromMsg) {
                                str3 = "success";
                            } else {
                                str3 = "fail";
                            }
                            c473260IaPLIZ.LIZ.kv("result_type", str3);
                            c473260IaPLIZ.LIZ.kv("msg", str);
                            c473260IaPLIZ.LIZ();
                        }
                    }, ThreadPools.backGround(), true);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        Object objCreateFailure;
        UnityPluginLoadingService unityPluginLoadingService = (UnityPluginLoadingService) aLambdaS285S0300000_11.l2;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS285S0300000_11.l0;
        CustomLoadingConfig customLoadingConfig = (CustomLoadingConfig) aLambdaS285S0300000_11.l1;
        try {
            C1783250wOe c1783250wOe = new C1783250wOe(fragmentActivity);
            c1783250wOe.LIZ(unityPluginLoadingService.getAppContext(), customLoadingConfig);
            ((MiniGameViewService) unityPluginLoadingService.getAppContext().getService(MiniGameViewService.class)).getMiniGameView().LIZJ(c1783250wOe);
            unityPluginLoadingService.loadingView = c1783250wOe;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.mix1.UnityPluginLoadingService$showLoading$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyconfig error :");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            BdpLogger.e("UnityPluginLoadingService", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((PkgSources) aLambdaS285S0300000_11.l2).onUpdateReady();
        final BdpAppContext appContext = ((PkgSources) aLambdaS285S0300000_11.l2).getAppContext();
        final String str = ((MiniAppMetaInfo) aLambdaS285S0300000_11.l1).version;
        final String str2 = ((MiniAppMetaInfo) aLambdaS285S0300000_11.l0).version;
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0IZ0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_notify", appContext, null, null);
                c473260IaPLIZ.LIZ.kv("mp_latest_version", str);
                c473260IaPLIZ.LIZ.kv("mp_current_version", str2);
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
        PreTTRequestManager preTTRequestManager = PreTTRequestManager.LIZ;
        BdpAppContext appContext2 = ((PkgSources) aLambdaS285S0300000_11.l2).getAppContext();
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS285S0300000_11.l1;
        preTTRequestManager.getClass();
        PreTTRequestManager.LJFF(appContext2, miniAppMetaInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        AppbrandSinglePage currentPage;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("触发延时请求 rules 任务，id = ");
        sb.append(((C474950Id8) aLambdaS285S0300000_11.l1).LIZ);
        boolean z = false;
        BdpLogger.i("SecurityCheckService", StringBuilderCache.release(sb));
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) ((MiniAppContext) aLambdaS285S0300000_11.l0).getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            currentPage = topNormalViewWindow.getCurrentPage();
        } else {
            currentPage = null;
        }
        DiagnoseUtils.Companion companion = DiagnoseUtils.Companion;
        MiniAppContext miniAppContext = (MiniAppContext) aLambdaS285S0300000_11.l0;
        if (currentPage != null) {
            if (companion.isFirstPage(miniAppContext, currentPage.getPagePath()) == 1) {
                z = true;
            }
            ((SecurityCheckServiceImpl) aLambdaS285S0300000_11.l2).requestSecurityRules((MiniAppContext) aLambdaS285S0300000_11.l0, currentPage, z, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        LiveAnchorPlugin liveAnchorPlugin = (LiveAnchorPlugin) aLambdaS285S0300000_11.l2;
        liveAnchorPlugin.getClass();
        BdpPool.runOnMain(new ALambdaS124S0110000_11(liveAnchorPlugin, false, 8));
        Bitmap snapshot = SnapshotManager.getSnapshot((Activity) aLambdaS285S0300000_11.l0, false);
        if (snapshot == null) {
            LiveAnchorPlugin liveAnchorPlugin2 = (LiveAnchorPlugin) aLambdaS285S0300000_11.l2;
            liveAnchorPlugin2.getClass();
            BdpPool.runOnMain(new ALambdaS124S0110000_11(liveAnchorPlugin2, true, 8));
        } else {
            BdpPool.execute(new ALambdaS131S0400000_11((Activity) aLambdaS285S0300000_11.l0, (Activity) snapshot, (Bitmap) aLambdaS285S0300000_11.l1, (Function1<? super String, Unit>) aLambdaS285S0300000_11.l2, (LiveAnchorPlugin) 10));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        InnerHostProcessBridge.jumpToAppFromSchema((String) ((Ref.ObjectRef) aLambdaS285S0300000_11.l1).element, ((RouterService.OpenMiniAppEntity) aLambdaS285S0300000_11.l0).isOpenMiniGame(), ((com.tt.miniapp.business.route.MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext());
        LiveCastController liveCastController = LiveCastController.INSTANCE;
        String appId = ((com.tt.miniapp.business.route.MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        liveCastController.pauseLiveCastManual(appId);
        ((ForeBackgroundService) ((com.tt.miniapp.business.route.MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultDestroyComponent;
        com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((com.tt.miniapp.component.nativeview.api.RemoveWebViewApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.WEB)) {
            String str = ((C0JRS) aLambdaS285S0300000_11.l1).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.htmlId");
            extendOperateResultDestroyComponent = nativeComponentService.destroyComponentV1(str);
        } else {
            String str2 = ((C0JRS) aLambdaS285S0300000_11.l1).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.htmlId");
            extendOperateResultDestroyComponent = nativeComponentService.destroyComponent(Integer.parseInt(str2), null);
        }
        ((com.tt.miniapp.component.nativeview.api.RemoveWebViewApiHandler) aLambdaS285S0300000_11.l2).callbackData(ComponentApiCallbackDataHelper.INSTANCE.buildComponentApiOkOrFail((ApiInvokeInfo) aLambdaS285S0300000_11.l0, extendOperateResultDestroyComponent));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandSinglePage currentPage;
        if (((View) ((Ref.ObjectRef) aLambdaS285S0300000_11.l0).element).getParent() == null && (topNormalViewWindow = ((MiniAppViewService) ((WebComponentService) aLambdaS285S0300000_11.l2).getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow()) != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            currentPage.addView((View) ((Ref.ObjectRef) aLambdaS285S0300000_11.l0).element, (FrameLayout.LayoutParams) aLambdaS285S0300000_11.l1);
        }
        ((View) ((Ref.ObjectRef) aLambdaS285S0300000_11.l0).element).requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) ((GetPageTextAndImageApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            final long jUptimeMillis = SystemClock.uptimeMillis();
            final FeatureCenterService featureCenterService = (FeatureCenterService) BdpManager.getInst().getService(FeatureCenterService.class);
            BdpAppContext context = ((GetPageTextAndImageApiHandler) aLambdaS285S0300000_11.l2).getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.tt.miniapp.base.MiniAppContext");
            final GetPageTextAndImageApiHandler getPageTextAndImageApiHandler = (GetPageTextAndImageApiHandler) aLambdaS285S0300000_11.l2;
            final JSONObject jSONObject = (JSONObject) aLambdaS285S0300000_11.l0;
            final C496620JSv c496620JSv = (C496620JSv) aLambdaS285S0300000_11.l1;
            featureCenterService.getScriptFeature((MiniAppContext) context, currentPage, "document.getElementsByTagName(\"*\")[0].getElementsByTagName(\"body\")[0].innerHTML", new ValueCallback() { // from class: com.tt.miniapp.pageextract.GetPageTextAndImageApiHandler$handleApi$1$1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str) {
                    int length;
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    Object[] objArr = new Object[1];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get html duration: ");
                    sb.append(jUptimeMillis2);
                    sb.append(", html length: ");
                    if (str != null) {
                        length = str.length();
                    } else {
                        length = -1;
                    }
                    sb.append(length);
                    objArr[0] = StringBuilderCache.release(sb);
                    BdpLogger.i("GetPageTextAndImageApiHandler", objArr);
                    BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS1S1400100_11(featureCenterService, str, SystemClock.uptimeMillis(), getPageTextAndImageApiHandler, jSONObject, c496620JSv, 1));
                }
            }, false);
        } else {
            ((GetPageTextAndImageApiHandler) aLambdaS285S0300000_11.l2).callbackInternalError("current page is null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        if (((AtomicInteger) aLambdaS285S0300000_11.l1).decrementAndGet() <= 0) {
            ((IBdpUnityGamePkgManagerService) BdpManager.getInst().getService(IBdpUnityGamePkgManagerService.class)).startSilenceUpdateUcGame((Context) aLambdaS285S0300000_11.l0, (ArrayList) aLambdaS285S0300000_11.l2, ExtraParams.Companion.create(MapsKt__MapsKt.mapOf(TuplesKt.to("launch_from", "silence_update"), TuplesKt.to("__inner_preload_type", "silence"))), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((JointAuthorizeServiceImpl) aLambdaS285S0300000_11.l2).initAppName((View) aLambdaS285S0300000_11.l1, (C0JBE) aLambdaS285S0300000_11.l0);
        ((JointAuthorizeServiceImpl) aLambdaS285S0300000_11.l2).initPermission((View) aLambdaS285S0300000_11.l1, (C0JBE) aLambdaS285S0300000_11.l0);
        ((JointAuthorizeServiceImpl) aLambdaS285S0300000_11.l2).initSubject((View) aLambdaS285S0300000_11.l1, (C0JBE) aLambdaS285S0300000_11.l0);
        ((JointAuthorizeServiceImpl) aLambdaS285S0300000_11.l2).initSubjectType((View) aLambdaS285S0300000_11.l1, (C0JBE) aLambdaS285S0300000_11.l0);
        ((JointAuthorizeServiceImpl) aLambdaS285S0300000_11.l2).initCreditCode((View) aLambdaS285S0300000_11.l1, (C0JBE) aLambdaS285S0300000_11.l0);
        ((JointAuthorizeServiceImpl) aLambdaS285S0300000_11.l2).initAppType((View) aLambdaS285S0300000_11.l1, (C0JBE) aLambdaS285S0300000_11.l0);
        ((JointAuthorizeServiceImpl) aLambdaS285S0300000_11.l2).initLicense((View) aLambdaS285S0300000_11.l1, (C0JBE) aLambdaS285S0300000_11.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        AddCollectModel addCollectModel = (AddCollectModel) ((NetResult) aLambdaS285S0300000_11.l1).data;
        String string = null;
        if (addCollectModel != null) {
            if (!((FavoriteService.AddFavoriteConfig) aLambdaS285S0300000_11.l0).getDefaultNotifyHint()) {
                string = ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getApplicationContext().getString(R.string.__res_0x7f1159a6);
            }
            ((FavoriteUtils) ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(FavoriteUtils.class)).onCollectSucceed(addCollectModel.data.isFirst, string);
            if (((FavoriteService.AddFavoriteConfig) aLambdaS285S0300000_11.l0).getWithUIChange()) {
                ((FavoriteGuideWidget) ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(FavoriteGuideWidget.class)).dismissAllFavoriteGuide();
            }
        } else {
            if (!((FavoriteService.AddFavoriteConfig) aLambdaS285S0300000_11.l0).getDefaultNotifyHint()) {
                string = ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getApplicationContext().getString(R.string.__res_0x7f11599f);
            }
            ((FavoriteUtils) ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(FavoriteUtils.class)).onCollectFailed(string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).doOpenSchema((RouterService.OpenSchemaEntity) aLambdaS285S0300000_11.l0, (ExtendOperateListener) aLambdaS285S0300000_11.l1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getCurrentActivity(), 1);
        final C0J50 miniAppContainerView = ((MiniAppStatusService) ((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(MiniAppStatusService.class)).getMiniAppContainerView();
        Intrinsics.checkNotNull(miniAppContainerView);
        Context context = miniAppContainerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "containerView!!.context");
        final C492770JEa c492770JEa = new C492770JEa(context, ((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getAppInfo().getAppName(), ((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getAppInfo().getIcon());
        c492770JEa.setOnClickListener(new ALambdaS285S0300000_11(miniAppContainerView, c492770JEa, (MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2, 23));
        miniAppContainerView.addView(c492770JEa);
        if (((MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getCurrentActivity() != null) {
            final MiniAppRouterServiceImpl miniAppRouterServiceImpl = (MiniAppRouterServiceImpl) aLambdaS285S0300000_11.l2;
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("onLynxViewPopupClose", true, new BdpAwemeService.JsEventCallback() { // from class: com.minigame.merge.miniapp.business.route.MiniAppRouterServiceImpl$openSchemaDirectly$1$2$1
                @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
                public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                    BdpPool.runOnMain(new ALambdaS285S0300000_11(miniAppContainerView, c492770JEa, miniAppRouterServiceImpl, 24));
                    ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("onLynxViewPopupClose", false, null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ApiCallbackData apiCallbackDataBuildCommonErrorResult;
        com.minigame.merge.miniapp.component.nativeview.NativeComponentService nativeComponentService = (com.minigame.merge.miniapp.component.nativeview.NativeComponentService) ((InsertWebViewApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(com.minigame.merge.miniapp.component.nativeview.NativeComponentService.class);
        Integer num = ((AbsInsertHTMLWebViewApiHandler.ParamParser) aLambdaS285S0300000_11.l1).webViewId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.webViewId");
        int iIntValue = num.intValue();
        Integer num2 = ((AbsInsertHTMLWebViewApiHandler.ParamParser) aLambdaS285S0300000_11.l1).htmlId;
        Intrinsics.checkNotNullExpressionValue(num2, "paramParser.htmlId");
        ExtendDataFetchResult<AbstractC495700JPh, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent = nativeComponentService.createComponent(iIntValue, "webHtml", num2.intValue(), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS285S0300000_11.l0).getJsonParams().toJson()), null);
        if (!extendDataFetchResultCreateComponent.isSuccess()) {
            InsertWebViewApiHandler insertWebViewApiHandler = (InsertWebViewApiHandler) aLambdaS285S0300000_11.l2;
            ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS285S0300000_11.l0;
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            if (extendDataFetchResultCreateComponent.isCustomerBizError()) {
                String str = "";
                if (extendDataFetchResultCreateComponent.getFailType() == NativeComponentService.ComponentServiceError.COMPONENT_NOT_FOUND) {
                    ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                    String apiName = apiInvokeInfo.getApiName();
                    String errMsg = extendDataFetchResultCreateComponent.getErrMsg();
                    if (errMsg != null) {
                        str = errMsg;
                    }
                    apiCallbackDataBuildCommonErrorResult = companion.createFail(apiName, str, 21101).build();
                } else {
                    String apiName2 = apiInvokeInfo.getApiName();
                    String errMsg2 = extendDataFetchResultCreateComponent.getErrMsg();
                    if (errMsg2 != null) {
                        str = errMsg2;
                    }
                    apiCallbackDataBuildCommonErrorResult = CallbackDataHelper.buildInternalError(apiName2, str);
                }
            } else {
                apiCallbackDataBuildCommonErrorResult = CallbackDataHelper.buildCommonErrorResult(apiInvokeInfo.getApiName(), extendDataFetchResultCreateComponent);
            }
            insertWebViewApiHandler.callbackData(apiCallbackDataBuildCommonErrorResult);
        } else {
            InsertWebViewApiHandler insertWebViewApiHandler2 = (InsertWebViewApiHandler) aLambdaS285S0300000_11.l2;
            AbsInsertHTMLWebViewApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsInsertHTMLWebViewApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.webViewId(((AbsInsertHTMLWebViewApiHandler.ParamParser) aLambdaS285S0300000_11.l1).htmlId);
            insertWebViewApiHandler2.callbackOk(callbackParamBuilderCreate.build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        boolean z;
        String mFeedShrinkImagePath = ((AwemeFeedWidgetServiceImpl) aLambdaS285S0300000_11.l2).getMFeedShrinkImagePath();
        if (mFeedShrinkImagePath != null) {
            AwemeFeedWidgetServiceImpl awemeFeedWidgetServiceImpl = (AwemeFeedWidgetServiceImpl) aLambdaS285S0300000_11.l2;
            Bitmap bitmapLJ = (Bitmap) aLambdaS285S0300000_11.l1;
            Activity activity = (Activity) aLambdaS285S0300000_11.l0;
            File file = new File(mFeedShrinkImagePath);
            JSONObject mShrinkSettings = awemeFeedWidgetServiceImpl.getMShrinkSettings();
            if (mShrinkSettings != null && mShrinkSettings.optBoolean("use_new_thumbnail")) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (file.exists()) {
                    String path = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "file.path");
                    awemeFeedWidgetServiceImpl.showShrinkAnimation(path);
                } else {
                    BdpLogger.i(awemeFeedWidgetServiceImpl.mTAG, "showAirWidget because icon is null");
                    awemeFeedWidgetServiceImpl.tryToShowAirWidget();
                }
            } else if ((bitmapLJ != null || (bitmapLJ = C491500J9d.LJ(activity)) != null) && bitmapLJ.getWidth() > 0) {
                awemeFeedWidgetServiceImpl.prepareShrinkAnimationImage(bitmapLJ, file);
                if (file.exists()) {
                    String path2 = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path2, "file.path");
                    awemeFeedWidgetServiceImpl.showShrinkAnimation(path2);
                } else {
                    awemeFeedWidgetServiceImpl.tryToShowAirWidget();
                }
            } else if (file.exists()) {
                String path3 = file.getPath();
                Intrinsics.checkNotNullExpressionValue(path3, "file.path");
                awemeFeedWidgetServiceImpl.showShrinkAnimation(path3);
            } else {
                awemeFeedWidgetServiceImpl.tryToShowAirWidget();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        String absolutePath;
        BdpAppContext bdpAppContext = ((MiniAnchorView) aLambdaS285S0300000_11.l2).a;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            bdpAppContext = null;
        }
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity != null) {
            File fileLJIIIZ = C491500J9d.LJIIIZ(currentActivity, C491500J9d.LIZIZ(C491500J9d.LJ(currentActivity)));
            BdpAnchorConfig bdpAnchorConfig = (BdpAnchorConfig) aLambdaS285S0300000_11.l0;
            if (fileLJIIIZ != null) {
                absolutePath = fileLJIIIZ.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            bdpAnchorConfig.setSnapshotUrl(absolutePath);
        }
        BdpPool.runOnMain(new ALambdaS124S0110000_11(((MiniAnchorView) aLambdaS285S0300000_11.l2).LIZLLL((ShareInfoModel) aLambdaS285S0300000_11.l1, (BdpAnchorConfig) aLambdaS285S0300000_11.l0), (MiniAnchorView) aLambdaS285S0300000_11.l2, 6));
        BdpAppContext bdpAppContext2 = ((MiniAnchorView) aLambdaS285S0300000_11.l2).a;
        if (bdpAppContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            bdpAppContext2 = null;
        }
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("micro_game_bind_result", bdpAppContext2, null, null);
        c473260IaPLIZ.LIZ.kv("mp_id", bdpAppContext2.getAppInfo().getAppId());
        c473260IaPLIZ.LIZ.kv("mp_name", bdpAppContext2.getAppInfo().getAppName());
        c473260IaPLIZ.LIZ.kv("video_source", bdpAppContext2.getAppInfo().getSchemeInfo().getVideoSource());
        c473260IaPLIZ.LIZ.kv("choose_type", bdpAppContext2.getAppInfo().getSchemeInfo().getChooseType());
        c473260IaPLIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultUpdateComponent;
        AppbrandSinglePage currentPage;
        com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((com.tt.miniapp.component.nativeview.api.UpdateWebViewApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.WEB)) {
            String str = ((C0JQ2) aLambdaS285S0300000_11.l1).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.htmlId");
            extendOperateResultUpdateComponent = nativeComponentService.updateComponentV1(str, ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS285S0300000_11.l0).getJsonParams().toJson()));
        } else {
            String str2 = ((C0JQ2) aLambdaS285S0300000_11.l1).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.htmlId");
            extendOperateResultUpdateComponent = nativeComponentService.updateComponent(Integer.parseInt(str2), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS285S0300000_11.l0).getJsonParams().toJson()), null);
        }
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) ((com.tt.miniapp.component.nativeview.api.UpdateWebViewApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            ((SecurityCheckRequestAdapter) ((com.tt.miniapp.component.nativeview.api.UpdateWebViewApiHandler) aLambdaS285S0300000_11.l2).getContext().getService(SecurityCheckRequestAdapter.class)).requestCheckPolicy(currentPage);
        }
        ((com.tt.miniapp.component.nativeview.api.UpdateWebViewApiHandler) aLambdaS285S0300000_11.l2).callbackData(ComponentApiCallbackDataHelper.INSTANCE.buildComponentApiOkOrFail((ApiInvokeInfo) aLambdaS285S0300000_11.l0, extendOperateResultUpdateComponent));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        C475990Ieo c475990Ieo = (C475990Ieo) ((NetResult) aLambdaS285S0300000_11.l1).data;
        String string = null;
        if (c475990Ieo != null) {
            if (!((FavoriteService.AddFavoriteConfig) aLambdaS285S0300000_11.l0).getDefaultNotifyHint()) {
                string = ((FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getApplicationContext().getString(R.string.__res_0x7f110c98);
            }
            MenuDialog menuDialog = ((MenuService) ((FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(MenuService.class)).getMenuDialog();
            if (menuDialog != null) {
                menuDialog.setOpenSource(FavoriteService.Type.NoBubble);
            }
            ((com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils) ((FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils.class)).onCollectSucceed(c475990Ieo.LIZ.LIZ, string);
            if (((FavoriteService.AddFavoriteConfig) aLambdaS285S0300000_11.l0).getWithUIChange()) {
                ((FavoriteGuideWidgetService) ((FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(FavoriteGuideWidgetService.class)).dismissFavoriteGuide(0);
            }
        } else {
            if (!((FavoriteService.AddFavoriteConfig) aLambdaS285S0300000_11.l0).getDefaultNotifyHint()) {
                string = ((FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getApplicationContext().getString(R.string.__res_0x7f110c95);
            }
            ((com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils) ((FavoriteServiceImpl) aLambdaS285S0300000_11.l2).getAppContext().getService(com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils.class)).onCollectFailed(string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS285S0300000_11 aLambdaS285S0300000_11) {
        ((FeedDirectPlayCardService) aLambdaS285S0300000_11.l2).launchDuration = System.currentTimeMillis();
        JatoController.bindBigCore();
        if (MiniGameLaunchInfoPool.LJIIIIZZ(((SchemaInfo) aLambdaS285S0300000_11.l1).getAppId()) == null) {
            BdpLogger.e("FeedDirectPlayCardService", "#startLaunch launchInfo == null");
            MiniGameEventBridge miniGameEventBridge = MiniGameEventBridge.INSTANCE;
            String appId = ((SchemaInfo) aLambdaS285S0300000_11.l1).getAppId();
            Bundle bundle = new Bundle();
            ErrorCode.MAIN main = ErrorCode.MAIN.GET_LAUNCH_INFO_ERROR;
            String code = main.getCode();
            Intrinsics.checkNotNullExpressionValue(code, "GET_LAUNCH_INFO_ERROR.code");
            bundle.putInt("err_code", Integer.parseInt(code));
            bundle.putString("err_msg", main.getDesc());
            miniGameEventBridge.dispatchEvent(appId, "on_game_load_process", bundle);
        } else {
            ((GameTimeline) ((FeedDirectPlayCardService) aLambdaS285S0300000_11.l2).getAppContext().getService(GameTimeline.class)).containerCreateBegin(((LaunchData) aLambdaS285S0300000_11.l0).routeId);
            BdpLogger.e("FeedDirectPlayCardService", "startLaunch");
            MiniGameEventBridge miniGameEventBridge2 = MiniGameEventBridge.INSTANCE;
            miniGameEventBridge2.dispatchEvent(((SchemaInfo) aLambdaS285S0300000_11.l1).getAppId(), "on_game_real_start_load", null);
            ((FeedDirectPlayCardService) aLambdaS285S0300000_11.l2).getFeedGameEngineService().startLaunch();
            ((MiniGameViewService) ((FeedDirectPlayCardService) aLambdaS285S0300000_11.l2).getAppContext().getService(MiniGameViewService.class)).startLaunch((SchemaInfo) aLambdaS285S0300000_11.l1, (LaunchData) aLambdaS285S0300000_11.l0, "binder");
            FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) aLambdaS285S0300000_11.l2;
            if (feedDirectPlayCardService.isFirstFrame) {
                String appId2 = feedDirectPlayCardService.getAppContext().e.getAppId();
                Bundle bundle2 = new Bundle();
                bundle2.putString("mp_version", ((FeedDirectPlayCardService) aLambdaS285S0300000_11.l2).getAppContext().e.getVersion());
                miniGameEventBridge2.dispatchEvent(appId2, "on_first_paint", bundle2);
                FeedDirectPlayCardService feedDirectPlayCardService2 = (FeedDirectPlayCardService) aLambdaS285S0300000_11.l2;
                if (feedDirectPlayCardService2.isSceneLoaded) {
                    miniGameEventBridge2.dispatchEvent(feedDirectPlayCardService2.getAppContext().e.getAppId(), "on_game_scene_finish", null);
                }
            } else {
                ((MiniAppStatusService) feedDirectPlayCardService.getAppContext().getService(MiniAppStatusService.class)).onShow();
                ((FeedDirectPlayCardService) aLambdaS285S0300000_11.l2).startCacheSpecialCrossProcessData();
            }
            ((GameTimeline) ((FeedDirectPlayCardService) aLambdaS285S0300000_11.l2).getAppContext().getService(GameTimeline.class)).containerCreateEnd(((LaunchData) aLambdaS285S0300000_11.l0).routeId);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b6 A[Catch: Exception -> 0x01dd, TryCatch #1 {Exception -> 0x01dd, blocks: (B:3:0x001b, B:5:0x0031, B:6:0x0063, B:8:0x006b, B:10:0x0079, B:15:0x00b6, B:16:0x00e8, B:18:0x00ee, B:19:0x0126, B:11:0x0092, B:13:0x00a0), top: B:33:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ee A[Catch: Exception -> 0x01dd, TryCatch #1 {Exception -> 0x01dd, blocks: (B:3:0x001b, B:5:0x0031, B:6:0x0063, B:8:0x006b, B:10:0x0079, B:15:0x00b6, B:16:0x00e8, B:18:0x00ee, B:19:0x0126, B:11:0x0092, B:13:0x00a0), top: B:33:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0126 A[Catch: Exception -> 0x01dd, TRY_LEAVE, TryCatch #1 {Exception -> 0x01dd, blocks: (B:3:0x001b, B:5:0x0031, B:6:0x0063, B:8:0x006b, B:10:0x0079, B:15:0x00b6, B:16:0x00e8, B:18:0x00ee, B:19:0x0126, B:11:0x0092, B:13:0x00a0), top: B:33:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x016a A[Catch: Exception -> 0x01e0, TryCatch #0 {Exception -> 0x01e0, blocks: (B:21:0x0164, B:23:0x016a, B:24:0x018d, B:20:0x0160), top: B:32:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018d A[Catch: Exception -> 0x01e0, TRY_LEAVE, TryCatch #0 {Exception -> 0x01e0, blocks: (B:21:0x0164, B:23:0x016a, B:24:0x018d, B:20:0x0160), top: B:32:0x0160 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$48(kotlin.jvm.internal.ALambdaS285S0300000_11 r19) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS285S0300000_11.invoke$48(kotlin.jvm.internal.ALambdaS285S0300000_11):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(C2226751Byo c2226751Byo, MiniGameBulletCard miniGameBulletCard, C2226471ByM c2226471ByM, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2226751Byo;
        this.l2 = miniGameBulletCard;
        this.l1 = c2226471ByM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(MiniAppBaseContainerActivity miniAppBaseContainerActivity, SchemaInfo schemaInfo, SafeBundle safeBundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppBaseContainerActivity;
        this.l2 = schemaInfo;
        this.l1 = safeBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, SchemaInfo schemaInfo, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l0 = bdpAppContext;
        this.l2 = bdpAppContext2;
        this.l1 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<ConfirmBarLayout> objectRef2, WebComponentService webComponentService, FrameLayout.LayoutParams layoutParams) {
        super(0);
        this.$t = layoutParams;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l1 = webComponentService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(BdpHostImageXUploadListener bdpHostImageXUploadListener, BdpHostImageXUploadListener bdpHostImageXUploadListener2, C475150IdS c475150IdS, Map<String, ? extends Object> map) {
        super(0);
        this.$t = map;
        this.l2 = bdpHostImageXUploadListener;
        this.l0 = bdpHostImageXUploadListener2;
        this.l1 = c475150IdS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(C491620J9p c491620J9p, Activity activity, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l2 = c491620J9p;
        this.l0 = activity;
        this.l1 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS285S0300000_11(C484380IsL c484380IsL, BdpAppContext bdpAppContext, PageRouteParams pageRouteParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = c484380IsL;
        this.l0 = bdpAppContext;
        this.l1 = pageRouteParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS285S0300000_11(GameLiveServiceImpl gameLiveServiceImpl, GameLiveServiceImpl gameLiveServiceImpl2, SuffixMetaEntity suffixMetaEntity, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = gameLiveServiceImpl;
        this.l0 = gameLiveServiceImpl2;
        this.l1 = suffixMetaEntity;
    }
}
