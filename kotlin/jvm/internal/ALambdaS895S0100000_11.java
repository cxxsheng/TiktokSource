package kotlin.jvm.internal;

import X.C0IUY;
import X.C0IZ9;
import X.C0J50;
import X.C0J5S;
import X.C0J62;
import X.C0JA4;
import X.C0JDC;
import X.C0JGA;
import X.C0JLA;
import X.C12HT;
import X.C19769412Gj;
import X.C473940IbV;
import X.C474980IdB;
import X.C482270Iow;
import X.C482310Ip0;
import X.C483860IrV;
import X.C484090Irs;
import X.C491500J9d;
import X.InterfaceC472570IYi;
import X.InterfaceC485590IuI;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Choreographer;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.imageupload.BdpHostImageXUploadListener;
import com.bytedance.bdp.app.interactgame.biz.auth.InteractAuthSettingDialog;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.biz.ui.container.loading.InteractLoadingView;
import com.bytedance.bdp.app.interactgame.biz.ui.container.menu.InteractMenuService;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.InnerCheckFollowAwemeStateApiHandler;
import com.bytedance.bdp.app.miniapp.se.permission.PrivacyAgreementActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.cpapi.impl.handler.favorite.AddToFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.GetFavoritesListApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.media.video.CanIUseVideoFormatApiHandler;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomColorConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.UnityGameActivity;
import com.bytedance.minigame.directplay.UnityGameActivityProxyHelper;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.app.minigame.basic.titlebar.MiniGameTitleBarKt;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveMenuItem;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.ui.GLiveGuideDialog;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLivePrepareHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback;
import com.bytedance.minigame.merge.app.minigame.live.module.tip.GLiveTipUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.SetDeviceOrientationApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.RemoveFromFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.SortFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CheckDownloadAppEnabledApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.revisit.ShowRevisitGuideApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.live.OperateGameLiveApiHandler;
import com.bytedance.minigame.mix.UnityMixService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.Serializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncData;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.cloudminigame.view.CloudNetworkLatencyView;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.debugv2.MglJsRuntimeDebugger;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.minigame.merge.miniapp.view.SubPageTitleBarKt$getTitleBarConfig$4;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.XGroundMediaDownloadListener;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.XGroundMediaUploadListener;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.tt.SafeBundle;
import com.tt.miniapp.JsRuntimeDebugger;
import com.tt.miniapp.JsRuntimeProfiler;
import com.tt.miniapp.about.JointAuthAppPageView;
import com.tt.miniapp.ad.TimeOutType;
import com.tt.miniapp.backuppage.BackupPageActivity;
import com.tt.miniapp.backuppage.BackupPageActivity$initTitleBar$1$2;
import com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity;
import com.tt.miniapp.base.ui.viewwindow.PkgLoadingView;
import com.tt.miniapp.base.ui.viewwindow.PkgLoadingView$initTitleBar$1$4;
import com.tt.miniapp.business.ui.BdpTitleBarState;
import com.tt.miniapp.cast.CastGuidingPage;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.EnumJsType;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.NativeBridgeAB;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.livecast.core.ILiveCastStateListener;
import com.tt.miniapp.page.AppbrandHomePageViewWindow;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandSinglePage$initTitleBar$1$10;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppLoadingView;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.page.beforeunload.CustomContentDialog;
import com.tt.miniapp.permission.PermissionSettingActivity;
import com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapp.stoploss.StopLossEventReport;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.stoploss.view.StopLossViewPage;
import com.tt.miniapp.titlemenu.BdpMenuDialogV2;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;
import com.tt.miniapp.titlemenu.item.FeedbackAndHelperMenuItem;
import com.tt.miniapp.trust.TrustEventHelper;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.webbridge.async.InsertFollowAwemeUserHandler;
import com.tt.miniapp.webbridge.async.UpdateFollowAwemeUserHandler;
import com.tt.miniapphost.ad.splash.SplashAdManager;
import com.tt.miniapphost.ad.splash.SplashAdViewExpand;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ALambdaS895S0100000_11 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(InterfaceC485590IuI interfaceC485590IuI, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC485590IuI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(C0J62 c0j62, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0j62;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(C0JDC c0jdc, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0jdc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(C0JLA c0jla, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0jla;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(Application application, int i) {
        super(1);
        this.$t = i;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(InteractAuthSettingDialog interactAuthSettingDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = interactAuthSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = interactLaunchSchedulerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(InteractLoadingView interactLoadingView, int i) {
        super(1);
        this.$t = i;
        this.l0 = interactLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(1);
        this.$t = i;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AppConfig appConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = appConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(InnerCheckFollowAwemeStateApiHandler innerCheckFollowAwemeStateApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = innerCheckFollowAwemeStateApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(PrivacyAgreementActivity privacyAgreementActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = privacyAgreementActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(BdpAppContext bdpAppContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS895S0100000_11(BdpResultListener bdpResultListener, BdpResultListener<Bundle> bdpResultListener2) {
        super(1);
        this.$t = bdpResultListener2;
        this.l0 = bdpResultListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(PreloadEntryType preloadEntryType, int i) {
        super(1);
        this.$t = i;
        this.l0 = preloadEntryType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS895S0100000_11(IpcBaseCallback ipcBaseCallback, IpcBaseCallback<String> ipcBaseCallback2) {
        super(1);
        this.$t = ipcBaseCallback2;
        this.l0 = ipcBaseCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AddToFavoritesApiHandler addToFavoritesApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = addToFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AddToUserFavoritesApiHandler addToUserFavoritesApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = addToUserFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(GetFavoritesListApiHandler getFavoritesListApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = getFavoritesListApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(ShowFavoriteGuideApiHandler showFavoriteGuideApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = showFavoriteGuideApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(CanIUseVideoFormatApiHandler canIUseVideoFormatApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = canIUseVideoFormatApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(Keva keva, int i) {
        super(1);
        this.$t = i;
        this.l0 = keva;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(UnityGameActivity unityGameActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = unityGameActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(UnityGameActivityProxyHelper unityGameActivityProxyHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = unityGameActivityProxyHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(GLiveMenuItem gLiveMenuItem, int i) {
        super(1);
        this.$t = i;
        this.l0 = gLiveMenuItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AbsBdpTitleBar.TitleBarConfig titleBarConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = titleBarConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AbsBdpTitleBar absBdpTitleBar, int i) {
        super(1);
        this.$t = i;
        this.l0 = absBdpTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler addToFavoritesApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = addToFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler addToUserFavoritesApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = addToUserFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler getFavoritesListApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = getFavoritesListApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = removeFromFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(com.bytedance.minigame.merge.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler showFavoriteGuideApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = showFavoriteGuideApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(SortFavoritesApiHandler sortFavoritesApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = sortFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(CheckDownloadAppEnabledApiHandler checkDownloadAppEnabledApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = checkDownloadAppEnabledApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(ShowRevisitGuideApiHandler showRevisitGuideApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = showRevisitGuideApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(OperateGameLiveApiHandler operateGameLiveApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = operateGameLiveApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(UnityMixService unityMixService, int i) {
        super(1);
        this.$t = i;
        this.l0 = unityMixService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(UNBridgeContext uNBridgeContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = uNBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(BaseBundleModel baseBundleModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseBundleModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(UnisusCloudSyncService unisusCloudSyncService, int i) {
        super(1);
        this.$t = i;
        this.l0 = unisusCloudSyncService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(CloudNetworkLatencyView cloudNetworkLatencyView, int i) {
        super(1);
        this.$t = i;
        this.l0 = cloudNetworkLatencyView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(FeedDirectPlayCardService feedDirectPlayCardService, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedDirectPlayCardService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(MiniGameLiveCastService miniGameLiveCastService, int i) {
        super(1);
        this.$t = i;
        this.l0 = miniGameLiveCastService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(GameTimeline gameTimeline, int i) {
        super(1);
        this.$t = i;
        this.l0 = gameTimeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(MoreMenuV2Dialog moreMenuV2Dialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = moreMenuV2Dialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(SearchResultShowEvent searchResultShowEvent, int i) {
        super(1);
        this.$t = i;
        this.l0 = searchResultShowEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(XGroundMediaDownloadListener xGroundMediaDownloadListener, int i) {
        super(1);
        this.$t = i;
        this.l0 = xGroundMediaDownloadListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(XGroundMediaUploadListener xGroundMediaUploadListener, int i) {
        super(1);
        this.$t = i;
        this.l0 = xGroundMediaUploadListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(SafeBundle safeBundle, int i) {
        super(1);
        this.$t = i;
        this.l0 = safeBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(JsRuntimeDebugger jsRuntimeDebugger, int i) {
        super(1);
        this.$t = i;
        this.l0 = jsRuntimeDebugger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(JointAuthAppPageView jointAuthAppPageView, int i) {
        super(1);
        this.$t = i;
        this.l0 = jointAuthAppPageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(BackupPageActivity backupPageActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = backupPageActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(PkgLoadingView pkgLoadingView, int i) {
        super(1);
        this.$t = i;
        this.l0 = pkgLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(EnumJsType enumJsType, int i) {
        super(1);
        this.$t = i;
        this.l0 = enumJsType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(TMARuntime tMARuntime, int i) {
        super(1);
        this.$t = i;
        this.l0 = tMARuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(PreLaunchJsStatus preLaunchJsStatus, int i) {
        super(1);
        this.$t = i;
        this.l0 = preLaunchJsStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(MiniAppLaunchConfig miniAppLaunchConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = miniAppLaunchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AppbrandHomePageViewWindow appbrandHomePageViewWindow, int i) {
        super(1);
        this.$t = i;
        this.l0 = appbrandHomePageViewWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AppbrandSinglePage appbrandSinglePage, int i) {
        super(1);
        this.$t = i;
        this.l0 = appbrandSinglePage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AppbrandViewWindowBase.PkgLoadCallback pkgLoadCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = pkgLoadCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(MiniAppLoadingView miniAppLoadingView, int i) {
        super(1);
        this.$t = i;
        this.l0 = miniAppLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(CustomContentDialog customContentDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = customContentDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(PermissionSettingActivity permissionSettingActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = permissionSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(BaseSubPermissionSettingActivity baseSubPermissionSettingActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseSubPermissionSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(StopLossViewPage stopLossViewPage, int i) {
        super(1);
        this.$t = i;
        this.l0 = stopLossViewPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(BdpMenuDialogV2 bdpMenuDialogV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = bdpMenuDialogV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(NestWebView nestWebView, int i) {
        super(1);
        this.$t = i;
        this.l0 = nestWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(InsertFollowAwemeUserHandler insertFollowAwemeUserHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = insertFollowAwemeUserHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(UpdateFollowAwemeUserHandler updateFollowAwemeUserHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = updateFollowAwemeUserHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(SplashAdViewExpand splashAdViewExpand, int i) {
        super(1);
        this.$t = i;
        this.l0 = splashAdViewExpand;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(Throwable th, int i) {
        super(1);
        this.$t = i;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(Function0 function0, int i) {
        super(1);
        this.$t = i;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS895S0100000_11(Function1 function1, Function1<? super View, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(CastGuidingPage castGuidingPage, int i) {
        super(1);
        this.$t = i;
        this.l0 = castGuidingPage;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((JscCoreService) aLambdaS895S0100000_11.l0).mSendOnWindowResizeFlow = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ((C0J62) aLambdaS895S0100000_11.l0).f.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) throws Throwable {
        Flow create = (Flow) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        throw ((Throwable) aLambdaS895S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ((UnisusCloudSyncService) aLambdaS895S0100000_11.l0).onReceiveSyncDataNative(((UnisusCloudSyncData) obj).getData());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ((FeedDirectPlayCardService) aLambdaS895S0100000_11.l0).notifyUpdateGradientColor((Bitmap) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ((Function1) aLambdaS895S0100000_11.l0).invoke((FollowAwemeModel) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        AbsBdpTitleBar create = (AbsBdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return (AbsBdpTitleBar.TitleBarConfig) aLambdaS895S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ((Function0) aLambdaS895S0100000_11.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ((Function0) aLambdaS895S0100000_11.l0).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(JscCoreService jscCoreService, int i) {
        super(1);
        this.$t = i;
        this.l0 = jscCoreService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InteractAuthSettingDialog) aLambdaS895S0100000_11.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((JointAuthAppPageView) aLambdaS895S0100000_11.l0).onBackPressed(100);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BackupPageActivity) aLambdaS895S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("OpenDocumentActivity", it);
        }
        ((AppbrandOpenDocumentActivity) aLambdaS895S0100000_11.l0).setNotSupportPageVisibility(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CastGuidingPage) aLambdaS895S0100000_11.l0).onBackPressed(100);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        JsScopedContext ctx = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.push(((EnumJsType) aLambdaS895S0100000_11.l0).name);
        ctx.global().callMethod("loadScript", 1);
        ctx.pop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((JscCoreService) aLambdaS895S0100000_11.l0).setMAppEnterBackgroundFlow(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((JscCoreService) aLambdaS895S0100000_11.l0).setMAppEnterForegroundFlow(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ObjectSerializer sendToJSC = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(sendToJSC, "$this$sendToJSC");
        sendToJSC.key("appId").value(((PreLaunchJsStatus) aLambdaS895S0100000_11.l0).fileDao.metaInfo.appId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ILiveCastStateListener l = (ILiveCastStateListener) obj;
        Intrinsics.checkNotNullParameter(l, "l");
        String message = ((Throwable) aLambdaS895S0100000_11.l0).getMessage();
        if (message == null) {
            message = "";
        }
        l.onLiveCastException(message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        AppbrandSinglePage it = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setState(((AppbrandHomePageViewWindow) aLambdaS895S0100000_11.l0).getMCurrentState());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        AppbrandSinglePage it = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setState(((AppbrandHomePageViewWindow) aLambdaS895S0100000_11.l0).getMCurrentState());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        AppbrandSinglePage it = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setMarginTabHeight(((AppbrandHomePageViewWindow) aLambdaS895S0100000_11.l0).getMTabHeightPx());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        AppbrandSinglePage it = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setupLiftConfig((MiniAppLaunchConfig) aLambdaS895S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        AppbrandSinglePage page = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(page, "page");
        page.setMarginTabHeight(((AppbrandHomePageViewWindow) aLambdaS895S0100000_11.l0).getMTabHeightPx());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ((LaunchScheduler) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(LaunchScheduler.class)).setLightStatusBar(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getMContentView().doSomethingForCustom();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put(AppbrandViewWindowBase.PAGE_TASK_STATUS, 1);
        it.put(AppbrandViewWindowBase.PAGE_LOAD_CALLBACK, (AppbrandViewWindowBase.PkgLoadCallback) aLambdaS895S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MiniAppLoadingView) aLambdaS895S0100000_11.l0).performClose();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        CustomDialogContentData it = (CustomDialogContentData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function2<DialogInterface, CustomDialogContentData, Unit> onItemClickListener = ((CustomContentDialog) aLambdaS895S0100000_11.l0).getOnItemClickListener();
        if (onItemClickListener != null) {
            onItemClickListener.invoke(((CustomContentDialog) aLambdaS895S0100000_11.l0).dialog, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        CustomDialogContentData it = (CustomDialogContentData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function2<DialogInterface, CustomDialogContentData, Unit> onItemClickListener = ((CustomContentDialog) aLambdaS895S0100000_11.l0).getOnItemClickListener();
        if (onItemClickListener != null) {
            onItemClickListener.invoke(((CustomContentDialog) aLambdaS895S0100000_11.l0).dialog, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PermissionSettingActivity) aLambdaS895S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PermissionSettingActivity) aLambdaS895S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseSubPermissionSettingActivity) aLambdaS895S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseSubPermissionSettingActivity) aLambdaS895S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.d("StopLossService", "BdpTitleBar#onClickMore");
        ((StopLossViewPage) aLambdaS895S0100000_11.l0).onClickMore();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((StopLossViewPage) aLambdaS895S0100000_11.l0).liftLayout.doSomethingForCustom();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NestWebView nestWebView = (NestWebView) aLambdaS895S0100000_11.l0;
        synchronized (nestWebView.mPreloadFlow) {
            nestWebView.mPreloadFlow.add(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NestWebView nestWebView = (NestWebView) aLambdaS895S0100000_11.l0;
        synchronized (nestWebView.mPreloadFlow) {
            nestWebView.mPreloadFlow.add(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NestWebView nestWebView = (NestWebView) aLambdaS895S0100000_11.l0;
        synchronized (nestWebView.mPreloadFlow) {
            nestWebView.mPreloadFlow.add(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ApiCallbackData callback = (ApiCallbackData) obj;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((InsertFollowAwemeUserHandler) aLambdaS895S0100000_11.l0).invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(callback.getCallbackDataJson()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PrivacyAgreementActivity) aLambdaS895S0100000_11.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ApiCallbackData callback = (ApiCallbackData) obj;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((UpdateFollowAwemeUserHandler) aLambdaS895S0100000_11.l0).invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(callback.getCallbackDataJson()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        MatchResult matchResult = (MatchResult) obj;
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        ((Ref.IntRef) aLambdaS895S0100000_11.l0).element++;
        return StringsKt__StringsJVMKt.repeat("*", matchResult.getValue().length());
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ErrorInfo errInfo = (ErrorInfo) obj;
        Intrinsics.checkNotNullParameter(errInfo, "errInfo");
        CanIUseVideoFormatApiHandler canIUseVideoFormatApiHandler = (CanIUseVideoFormatApiHandler) aLambdaS895S0100000_11.l0;
        canIUseVideoFormatApiHandler.callbackData(canIUseVideoFormatApiHandler.buildCommonError(NetResultHelper.convertBaseServerError(errInfo)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpPool.runOnMain(new ALambdaS156S0101000_11((UnityGameActivity) aLambdaS895S0100000_11.l0, ((Number) obj).intValue(), 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TimeMeter timer = (TimeMeter) obj;
        Intrinsics.checkNotNullParameter(timer, "timer");
        ((UnityGameActivity) aLambdaS895S0100000_11.l0).onJsCoreLoadSuccess(timer);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpPool.runOnMain(new ALambdaS156S0101000_11((UnityGameActivity) aLambdaS895S0100000_11.l0, ((Number) obj).intValue(), 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpPool.runOnMain(new ALambdaS156S0101000_11((UnityGameActivity) aLambdaS895S0100000_11.l0, ((Number) obj).intValue(), 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TextWatcher it = (TextWatcher) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((UnityGameActivity) aLambdaS895S0100000_11.l0).addKeyBoardTextChangeListener(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TimeMeter it = (TimeMeter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((UnityGameActivity) aLambdaS895S0100000_11.l0).onJsCoreLoadSuccess(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpPool.runOnMain(new ALambdaS156S0101000_11((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0, ((Number) obj).intValue(), 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TimeMeter timer = (TimeMeter) obj;
        Intrinsics.checkNotNullParameter(timer, "timer");
        ((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0).onJsCoreLoadSuccess(timer);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpPool.runOnMain(new ALambdaS156S0101000_11((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0, ((Number) obj).intValue(), 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpPool.runOnMain(new ALambdaS156S0101000_11((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0, ((Number) obj).intValue(), 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TextWatcher it = (TextWatcher) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MiniGameViewService) ((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0).mBdpAppContext.getService(MiniGameViewService.class)).getMiniGameView().LIZIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TimeMeter it = (TimeMeter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0).onJsCoreLoadSuccess(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        InterfaceC472570IYi it = (InterfaceC472570IYi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onAppConfigReady((AppConfig) aLambdaS895S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtras(((SafeBundle) aLambdaS895S0100000_11.l0).getBundle());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpResultListener bdpResultListener = (BdpResultListener) aLambdaS895S0100000_11.l0;
        if (bdpResultListener != null) {
            Bundle bundle = new Bundle();
            bundle.putString("snapshot_base64", it);
            bdpResultListener.onResult(0, "", bundle);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((GLiveMenuItem) aLambdaS895S0100000_11.l0).service.stopLive("leave_live");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SetDeviceOrientationApiHandler) aLambdaS895S0100000_11.l0).callbackOk();
        } else {
            ((SetDeviceOrientationApiHandler) aLambdaS895S0100000_11.l0).callbackSetDeviceOrientationFail();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        InterfaceC472570IYi it = (InterfaceC472570IYi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onMetaReady((MiniAppMetaInfo) aLambdaS895S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpPool.runOnMain(new ALambdaS156S0101000_11((InterfaceC485590IuI) aLambdaS895S0100000_11.l0, ((Number) obj).intValue(), 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpPool.runOnMain(new ALambdaS156S0101000_11((Function1) aLambdaS895S0100000_11.l0, (Function1<? super Integer, Unit>) ((Number) obj).intValue(), 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TimeMeter it = (TimeMeter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS895S0100000_11.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        return Boolean.valueOf(((Boolean) ((Function0) aLambdaS895S0100000_11.l0).invoke()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        return Boolean.valueOf(((Boolean) ((Function0) aLambdaS895S0100000_11.l0).invoke()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ((C0JDC) aLambdaS895S0100000_11.l0).onDialogShowResult(((Number) obj).intValue(), "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CloudNetworkLatencyView cloudNetworkLatencyView = (CloudNetworkLatencyView) aLambdaS895S0100000_11.l0;
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        cloudNetworkLatencyView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((MglJsRuntimeDebugger) aLambdaS895S0100000_11.l0).LJII.dispatch(msg);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        C0JA4 l = (C0JA4) obj;
        Intrinsics.checkNotNullParameter(l, "l");
        String message = ((Throwable) aLambdaS895S0100000_11.l0).getMessage();
        if (message == null) {
            message = "";
        }
        l.onLiveCastException(message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MoreMenuV2Dialog moreMenuV2Dialog = (MoreMenuV2Dialog) aLambdaS895S0100000_11.l0;
        moreMenuV2Dialog.fillFollowView(moreMenuV2Dialog.followViewButton, zBooleanValue, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MoreMenuV2Dialog moreMenuV2Dialog = (MoreMenuV2Dialog) aLambdaS895S0100000_11.l0;
        moreMenuV2Dialog.fillFollowView(moreMenuV2Dialog.followViewButton, zBooleanValue, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MoreMenuV2Dialog moreMenuV2Dialog = (MoreMenuV2Dialog) aLambdaS895S0100000_11.l0;
        moreMenuV2Dialog.fillFollowView(moreMenuV2Dialog.followViewButton, zBooleanValue, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        JSONObject data = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        ((UNBridgeContext) aLambdaS895S0100000_11.l0).callBackResult(data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        C0IUY it = (C0IUY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ((SearchResultShowEvent) aLambdaS895S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Keva) aLambdaS895S0100000_11.l0).getString(key, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((JsRuntimeDebugger) aLambdaS895S0100000_11.l0).mInspector.dispatch(msg);
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(GLiveGuideDialog gLiveGuideDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = gLiveGuideDialog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((JsRuntimeDebugger) aLambdaS895S0100000_11.l0).isConnected) {
            JsRuntimeDebugger jsRuntimeDebugger = (JsRuntimeDebugger) aLambdaS895S0100000_11.l0;
            jsRuntimeDebugger.isConnected = jsRuntimeDebugger.mInspector.connect();
            ((JsRuntimeDebugger) aLambdaS895S0100000_11.l0).mMessageQueue.enable();
            RemoteDebugManager remoteDebugManager = ((JsRuntimeDebugger) aLambdaS895S0100000_11.l0).mRemoteDebugManager;
            if (remoteDebugManager != null) {
                remoteDebugManager.onV8InspectReady();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AlertBeforeUnloadConfigService) ((PkgLoadingView) aLambdaS895S0100000_11.l0).getMAppContext().getService(AlertBeforeUnloadConfigService.class)).tryAlertWhenClickBack(new ALambdaS842S0100000_11((PkgLoadingView) aLambdaS895S0100000_11.l0, 512));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Event.builder("mp_close_btn_click", ((PkgLoadingView) aLambdaS895S0100000_11.l0).getMAppContext(), null, null).flush();
        ((LaunchScheduler) ((PkgLoadingView) aLambdaS895S0100000_11.l0).getMAppContext().getService(LaunchScheduler.class)).tryFinishApp(2, ExitReason.CAPSULE_BTN, "pkg_loading_view");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object[] objArr = new Object[2];
        boolean z = false;
        objArr[0] = "onClickFeedbackButton";
        if (((PkgLoadingView) aLambdaS895S0100000_11.l0).getCallback() != null) {
            z = true;
        }
        objArr[1] = Boolean.valueOf(z);
        BdpLogger.i("PkgLoadingView", objArr);
        PkgLoadingView.Callback callback = ((PkgLoadingView) aLambdaS895S0100000_11.l0).getCallback();
        if (callback != null) {
            callback.onClickFeedbackButton();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).logInfo("BdpTitleBar#onClickBack");
        ((AlertBeforeUnloadConfigService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(AlertBeforeUnloadConfigService.class)).tryAlertWhenClickBack(new ALambdaS842S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 591));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).logInfo("BdpTitleBar#onClickFeedback");
        new FeedbackAndHelperMenuItem(((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext()).onItemClick();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).logInfo("BdpTitleBar#onClickCompany");
        ((AlertBeforeUnloadConfigService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(AlertBeforeUnloadConfigService.class)).tryAlertWhenClickBack(new ALambdaS842S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 592));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar.TransparentMode it = (BdpTitleBar.TransparentMode) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).mRefreshLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((AppbrandSinglePage) aLambdaS895S0100000_11.l0).mRefreshLayout, layoutParams2);
        ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getMContentView().doSomethingFortransparentMode();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.d("StopLossService", "BdpTitleBar#onClickClose");
        Event.builder("mp_close_btn_click", ((StopLossViewPage) aLambdaS895S0100000_11.l0).getAppContext(), null, null).flush();
        ((StopLossViewPage) aLambdaS895S0100000_11.l0).closeInternal$miniapp_basic_release();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.d("StopLossService", "BdpTitleBar#onClickFeedback");
        new FeedbackAndHelperMenuItem(((StopLossViewPage) aLambdaS895S0100000_11.l0).getAppContext()).onItemClick();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.d("StopLossService", "BdpTitleBar#onClickCompany");
        ((AlertBeforeUnloadConfigService) ((StopLossViewPage) aLambdaS895S0100000_11.l0).getAppContext().getService(AlertBeforeUnloadConfigService.class)).tryAlertWhenClickBack(new ALambdaS842S0100000_11((StopLossViewPage) aLambdaS895S0100000_11.l0, 662));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BaseOperateResult operateResult = (BaseOperateResult) obj;
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        InnerCheckFollowAwemeStateApiHandler innerCheckFollowAwemeStateApiHandler = (InnerCheckFollowAwemeStateApiHandler) aLambdaS895S0100000_11.l0;
        innerCheckFollowAwemeStateApiHandler.callbackData(ApiCallbackData.Builder.createFail(innerCheckFollowAwemeStateApiHandler.getApiName(), String.format("%s", operateResult.getErrMsg()), 21102, 2, "F").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String errMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        BdpPool.postMain(new ALambdaS842S0100000_11((BdpMenuDialogV2) aLambdaS895S0100000_11.l0, 665));
        InnerEventHelper.mpMenuDialogShow(((BdpMenuDialogV2) aLambdaS895S0100000_11.l0).getAppContext(), Boolean.FALSE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRecentContact fail, errMsg:");
        sb.append(errMsg);
        BdpLogger.e("BdpMenuDialogV2", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String errMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFollowAwemeModel failed: ");
        sb.append(errMsg);
        BdpLogger.e("InsertFollowAwemeUserHandler", StringBuilderCache.release(sb));
        ((InsertFollowAwemeUserHandler) aLambdaS895S0100000_11.l0).callbackFail(errMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TimeOutType it = (TimeOutType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AdEventServiceImpl.splashAdShowFail(((SplashAdViewExpand) aLambdaS895S0100000_11.l0).getAppContext(), System.currentTimeMillis() - ((SplashAdViewExpand) aLambdaS895S0100000_11.l0).loadTimestamp, it.type, it.msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Event.builder("mp_close_btn_click", ((SplashAdViewExpand) aLambdaS895S0100000_11.l0).getMAppContext(), null, null).flush();
        SplashAdManager splashAdManager = ((SplashAdViewExpand) aLambdaS895S0100000_11.l0).mSplashAdViewManager;
        if (splashAdManager != null) {
            splashAdManager.onMiniAppClose();
        }
        ((LaunchScheduler) ((SplashAdViewExpand) aLambdaS895S0100000_11.l0).getMAppContext().getService(LaunchScheduler.class)).tryFinishApp(2, ExitReason.CAPSULE_BTN, "splash_ad");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((AddToFavoritesApiHandler) aLambdaS895S0100000_11.l0).getApiName());
            sb.append('&');
            sb.append(((AddToFavoritesApiHandler) aLambdaS895S0100000_11.l0).LIZ.getAppInfo().getAppId());
            it.appendTrace(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((AddToUserFavoritesApiHandler) aLambdaS895S0100000_11.l0).getApiName());
            sb.append('&');
            sb.append(((AddToUserFavoritesApiHandler) aLambdaS895S0100000_11.l0).LIZ.getAppInfo().getAppId());
            it.appendTrace(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((GetFavoritesListApiHandler) aLambdaS895S0100000_11.l0).getApiName());
            sb.append('&');
            sb.append(((GetFavoritesListApiHandler) aLambdaS895S0100000_11.l0).LIZ.getAppInfo().getAppId());
            it.appendTrace(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((ShowFavoriteGuideApiHandler) aLambdaS895S0100000_11.l0).getApiName());
            sb.append('&');
            sb.append(((ShowFavoriteGuideApiHandler) aLambdaS895S0100000_11.l0).LIZ.getAppInfo().getAppId());
            it.appendTrace(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C0JLA) aLambdaS895S0100000_11.l0).callBackResult(new JSONObject());
        } else {
            ((C0JLA) aLambdaS895S0100000_11.l0).callBackFailed(10401, "setDeviceOrientation fail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0J50 miniAppContainerView = ((MiniAppStatusService) ((BdpAppContext) aLambdaS895S0100000_11.l0).getService(MiniAppStatusService.class)).getMiniAppContainerView();
        if (miniAppContainerView != null) {
            miniAppContainerView.LJIIIIZZ(((MiniAppStatusService) ((BdpAppContext) aLambdaS895S0100000_11.l0).getService(MiniAppStatusService.class)).isFloatState());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler) aLambdaS895S0100000_11.l0).getApiName());
        sb.append('&');
        sb.append(((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler) aLambdaS895S0100000_11.l0).getContext().getAppInfo().getAppId());
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler) aLambdaS895S0100000_11.l0).getApiName());
        sb.append('&');
        sb.append(((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler) aLambdaS895S0100000_11.l0).getContext().getAppInfo().getAppId());
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler) aLambdaS895S0100000_11.l0).getApiName());
        sb.append('&');
        sb.append(((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler) aLambdaS895S0100000_11.l0).getContext().getAppInfo().getAppId());
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((RemoveFromFavoritesApiHandler) aLambdaS895S0100000_11.l0).getApiName());
        sb.append('&');
        sb.append(((RemoveFromFavoritesApiHandler) aLambdaS895S0100000_11.l0).getContext().getAppInfo().getAppId());
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler) aLambdaS895S0100000_11.l0).getApiName());
        sb.append('&');
        sb.append(((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler) aLambdaS895S0100000_11.l0).getContext().getAppInfo().getAppId());
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SortFavoritesApiHandler) aLambdaS895S0100000_11.l0).getApiName());
        sb.append('&');
        sb.append(((SortFavoritesApiHandler) aLambdaS895S0100000_11.l0).getContext().getAppInfo().getAppId());
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BaseOperateResult result = (BaseOperateResult) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            ((CheckDownloadAppEnabledApiHandler) aLambdaS895S0100000_11.l0).callbackOk();
        } else if (result.isCustomerBizError()) {
            ((CheckDownloadAppEnabledApiHandler) aLambdaS895S0100000_11.l0).callbackNoPackageExist();
        } else {
            CheckDownloadAppEnabledApiHandler checkDownloadAppEnabledApiHandler = (CheckDownloadAppEnabledApiHandler) aLambdaS895S0100000_11.l0;
            checkDownloadAppEnabledApiHandler.callbackData(CallbackDataHelper.buildErrorResult(checkDownloadAppEnabledApiHandler.getApiName(), result, "checkDownloadAppEnable"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ShowRevisitGuideApiHandler) aLambdaS895S0100000_11.l0).getApiName());
        sb.append('&');
        sb.append(((ShowRevisitGuideApiHandler) aLambdaS895S0100000_11.l0).getContext().getAppInfo().getAppId());
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        TextWatcher it = (TextWatcher) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MiniGameViewService) ((UnityMixService) aLambdaS895S0100000_11.l0).getAppContext().getService(MiniGameViewService.class)).getMiniGameView().LIZIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        C0J5S it = (C0J5S) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsBdpTitleBar) aLambdaS895S0100000_11.l0).updateStatusBarVisible(it.LIZ);
        ((AbsBdpTitleBar) aLambdaS895S0100000_11.l0).setRightViewVisibility(it.LIZIZ);
        ((AbsBdpTitleBar) aLambdaS895S0100000_11.l0).setForceWhiteResStatusBar(it.LIZJ);
        if (it.LIZLLL) {
            ((AbsBdpTitleBar) aLambdaS895S0100000_11.l0).showTitleBarRadius();
        } else {
            ((AbsBdpTitleBar) aLambdaS895S0100000_11.l0).showTitleBarNormal();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(StartProcessKey.EntryType.key, ((PreloadEntryType) aLambdaS895S0100000_11.l0).name);
        intent.putExtra(StartProcessKey.StartTime.key, System.currentTimeMillis());
        return intent.putExtra(StartProcessKey.TriggerProcessId.key, Process.myPid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo = (BdpAwemeService.AwemeOfficialAccountInfo) obj;
        if (awemeOfficialAccountInfo != null) {
            TextView textView = (TextView) aLambdaS895S0100000_11.l0;
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                if (textView.getVisibility() != 0) {
                    textView.setVisibility(0);
                    String str = awemeOfficialAccountInfo.mName;
                    if (str == null) {
                        str = "";
                    }
                    textView.setText(str);
                }
            } else {
                BdpPool.postMain(new ALambdaS536S0200000_11(textView, awemeOfficialAccountInfo, 96));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo = (BdpAwemeService.AwemeOfficialAccountInfo) obj;
        if (awemeOfficialAccountInfo != null) {
            MoreMenuV2Dialog moreMenuV2Dialog = (MoreMenuV2Dialog) aLambdaS895S0100000_11.l0;
            if (!moreMenuV2Dialog.hasFillFollowInfo) {
                moreMenuV2Dialog.hasFillFollowInfo = true;
                if (!TextUtils.isEmpty(awemeOfficialAccountInfo.mName) && !TextUtils.isEmpty(awemeOfficialAccountInfo.mAvatar)) {
                    BdpPool.runOnMain(new ALambdaS536S0200000_11(moreMenuV2Dialog, awemeOfficialAccountInfo, 98));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String errMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        BdpPool.postMain(new ALambdaS842S0100000_11((MoreMenuV2Dialog) aLambdaS895S0100000_11.l0, 469));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRecentContact fail, errMsg:");
        sb.append(errMsg);
        BdpLogger.e("MoreMenuV2Dialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) throws JSONException {
        Map.Entry singleCache = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(singleCache, "singleCache");
        JSONObject jSONObject = (JSONObject) aLambdaS895S0100000_11.l0;
        String str = (String) singleCache.getKey();
        C474980IdB c474980IdB = (C474980IdB) singleCache.getValue();
        c474980IdB.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("checked_timestamp", c474980IdB.LIZ);
        jSONObject2.put("checked_times", c474980IdB.LIZIZ);
        jSONObject.put(str, jSONObject2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) throws JSONException {
        if (((Boolean) obj).booleanValue()) {
            ((UNBridgeContext) aLambdaS895S0100000_11.l0).callBackResult(MapsKt__MapsKt.emptyMap());
        } else {
            ((UNBridgeContext) aLambdaS895S0100000_11.l0).callBackFailed(10401, "set device orientation fail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGuide&");
        sb.append(((BdpAppContext) aLambdaS895S0100000_11.l0).getAppInfo().getAppId());
        it.appendTrace(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String strJoinToString$default;
        List list = (List) obj;
        IpcBaseCallback ipcBaseCallback = (IpcBaseCallback) aLambdaS895S0100000_11.l0;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        ipcBaseCallback.onResponse(100, null, strJoinToString$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = appbrandOpenDocumentActivity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig(new ALambdaS895S0100000_11((InteractAuthSettingDialog) aLambdaS895S0100000_11.l0, 0), AFLambdaS364S0000000_11.get$arr$(18), AFLambdaS364S0000000_11.get$arr$(19), AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), AFLambdaS364S0000000_11.get$arr$(16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        InteractLaunchSchedulerService interactLaunchSchedulerService;
        ExitReasonService exitReasonService;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e(((InteractLoadingView) aLambdaS895S0100000_11.l0).a, "mCloseBtn");
        if (UIUtils.isViewVisible((InteractLoadingView) aLambdaS895S0100000_11.l0) && DebugUtil.DEBUGLOG) {
            BdpLogger.d(((InteractLoadingView) aLambdaS895S0100000_11.l0).a, "onBackPressed cancel");
        }
        BdpAppContext bdpAppContext = ((InteractLoadingView) aLambdaS895S0100000_11.l0).n;
        if (bdpAppContext != null && (exitReasonService = (ExitReasonService) bdpAppContext.getService(ExitReasonService.class)) != null) {
            exitReasonService.setExitReason(ExitReason.CAPSULE_BTN, "app_loading_view");
        }
        BdpAppContext bdpAppContext2 = ((InteractLoadingView) aLambdaS895S0100000_11.l0).n;
        if (bdpAppContext2 != null && (interactLaunchSchedulerService = (InteractLaunchSchedulerService) bdpAppContext2.getService(InteractLaunchSchedulerService.class)) != null) {
            interactLaunchSchedulerService.tryFinishApp(202);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig(AFLambdaS364S0000000_11.get$arr$(17), AFLambdaS364S0000000_11.get$arr$(18), new ALambdaS895S0100000_11((BackupPageActivity) aLambdaS895S0100000_11.l0, 102), AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), new BackupPageActivity$initTitleBar$1$2((BackupPageActivity) aLambdaS895S0100000_11.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpDocumentService.IReaderViewWrapper it = (BdpDocumentService.IReaderViewWrapper) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AppbrandOpenDocumentActivity appbrandOpenDocumentActivity = (AppbrandOpenDocumentActivity) aLambdaS895S0100000_11.l0;
        appbrandOpenDocumentActivity.mReaderViewWrapper = it;
        it.setHeaderView(appbrandOpenDocumentActivity._$_findCachedViewById(R.id.q5z));
        ((ViewGroup) ((AppbrandOpenDocumentActivity) aLambdaS895S0100000_11.l0)._$_findCachedViewById(R.id.noq)).addView(it.getReaderView(), new FrameLayout.LayoutParams(-1, -1));
        BdpLogger.i("OpenDocumentActivity", "add reader view");
        final AppbrandOpenDocumentActivity appbrandOpenDocumentActivity2 = (AppbrandOpenDocumentActivity) aLambdaS895S0100000_11.l0;
        it.setListener(new BdpDocumentService.ReaderListener() { // from class: com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity$initPage$5$1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService.ReaderListener
            public void onError(int i, Bundle bundle) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError: what = ");
                    sb.append(i);
                    sb.append(", data = ");
                    sb.append(bundle);
                    BdpLogger.d("OpenDocumentActivity", StringBuilderCache.release(sb));
                }
                TimonTransmit.android_view_View_removeCallbacks(appbrandOpenDocumentActivity2._$_findCachedViewById(R.id.nop), appbrandOpenDocumentActivity2.timeoutRunnable);
                appbrandOpenDocumentActivity2.setNotSupportPageVisibility(true);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService.ReaderListener
            public void onInfo(int i, Bundle bundle) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInfo: what = ");
                    sb.append(i);
                    sb.append(", data = ");
                    sb.append(bundle);
                    BdpLogger.d("OpenDocumentActivity", StringBuilderCache.release(sb));
                }
                if (i == 1000) {
                    BdpLogger.i("OpenDocumentActivity", "info_book_loaded");
                    appbrandOpenDocumentActivity2.setReaderPageVisibility(true);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.file.BdpDocumentService.ReaderListener
            public void onReport(String str, JSONObject jSONObject) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReport: event = ");
                    sb.append(str);
                    sb.append(", params = ");
                    sb.append(jSONObject);
                    BdpLogger.d("OpenDocumentActivity", StringBuilderCache.release(sb));
                }
            }
        });
        TimonTransmit.android_view_View_postDelayed(((AppbrandOpenDocumentActivity) aLambdaS895S0100000_11.l0)._$_findCachedViewById(R.id.nop), ((AppbrandOpenDocumentActivity) aLambdaS895S0100000_11.l0).timeoutRunnable, 5000L);
        it.openBook(((AppbrandOpenDocumentActivity) aLambdaS895S0100000_11.l0).filePath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(create.getContext(), create.getRootView(), create.getStatusBarContainer());
        return new BdpTitleBar.TitleBarConfig(new ALambdaS895S0100000_11((PkgLoadingView) aLambdaS895S0100000_11.l0, 106), AFLambdaS364S0000000_11.get$arr$(18), new ALambdaS895S0100000_11((PkgLoadingView) aLambdaS895S0100000_11.l0, 107), new ALambdaS895S0100000_11((PkgLoadingView) aLambdaS895S0100000_11.l0, 108), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), new PkgLoadingView$initTitleBar$1$4((PkgLoadingView) aLambdaS895S0100000_11.l0, create));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        int i;
        BdpTitleBar.DrawableStyle it = (BdpTitleBar.DrawableStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS895S0100000_11.l0;
        BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
        Intrinsics.checkNotNullExpressionValue(customUiConfig, "getCustomUiConfig()");
        Drawable drawable = null;
        BdpCustomDrawableConfig bdpCustomDrawableConfig = customUiConfig.getBdpCustomDrawableConfig();
        if (bdpCustomDrawableConfig != null) {
            it.setMoreIconDrawable(bdpCustomDrawableConfig.getAppLoadingMoreMenuDrawable());
            it.setCloseIconDrawable(bdpCustomDrawableConfig.getAppLoadingCloseIconDrawable());
            Drawable appLoadingCapsuleDrawable = bdpCustomDrawableConfig.getAppLoadingCapsuleDrawable();
            if (appLoadingCapsuleDrawable != null) {
                bdpTitleBar.setDividerVisibility(false);
                drawable = appLoadingCapsuleDrawable;
            } else if (customUiConfig.isExcludeCapsuleBackground()) {
                bdpTitleBar.setDividerVisibility(false);
            } else {
                if (bdpTitleBar.isLightBackground()) {
                    i = R.color.__res_0x7f061301;
                } else {
                    i = R.color.__res_0x7f061379;
                }
                it.setDividerColor(Integer.valueOf(ResUtils.getColor(i)));
                bdpTitleBar.setDividerVisibility(true);
                drawable = ResUtils.getDrawable(R.drawable.__res_0x7f0846f9);
            }
            it.setRightViewBackground(drawable);
            it.setFeedbackBackground(ResUtils.getDrawable(R.drawable.__res_0x7f084707));
            it.setIconColorFilter(bdpTitleBar.LIZ(true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBarState it = (BdpTitleBarState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BdpTitleBar) aLambdaS895S0100000_11.l0).LJII(it.isShowStatusBar());
        if (it.getCanAutoRestore()) {
            ((BdpTitleBar) aLambdaS895S0100000_11.l0).setFeedbackIconVisibility(it.isShowRightView());
            ((BdpTitleBar) aLambdaS895S0100000_11.l0).setCapsuleContainerVisibility(it.isShowRightView());
        } else {
            ((BdpTitleBar) aLambdaS895S0100000_11.l0).setRightViewFeedbackVisibility(it.isShowRightView());
            ((BdpTitleBar) aLambdaS895S0100000_11.l0).setRightViewCapsuleContainerVisibility(it.isShowRightView());
        }
        ((BdpTitleBar) aLambdaS895S0100000_11.l0).setForceWhiteResStatusBar(it.isForceWhiteResourceStatusBar());
        if (it.isRadius()) {
            ((BdpTitleBar) aLambdaS895S0100000_11.l0).LJI();
        } else {
            ((BdpTitleBar) aLambdaS895S0100000_11.l0).LJFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) throws JSONException {
        MpTimeLineReporterService mpTimeLineReporterService;
        JSONObject profile = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(profile, "profile");
        profile.put("endUTCTime", new Date().getTime());
        profile.put("endElapsedTime", SystemClock.elapsedRealtime());
        profile.put("endUptime", SystemClock.uptimeMillis());
        JSONObject[] jSONObjectArrSliceProfileDataForIDE = JsRuntimeProfiler.Companion.sliceProfileDataForIDE(profile);
        BdpAppContext bdpAppContext = ((TMARuntime) aLambdaS895S0100000_11.l0).mAppContext;
        if (bdpAppContext != null && (mpTimeLineReporterService = (MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)) != null) {
            mpTimeLineReporterService.collectJSCProfileData(jSONObjectArrSliceProfileDataForIDE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).logInfo("BdpTitleBar#onClickClose");
        Event.builder("mp_close_btn_click", ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext(), null, null).flush();
        final AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS895S0100000_11.l0;
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.page.AppbrandSinglePage$initTitleBar$1$3$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppbrandSinglePage appbrandSinglePage2 = appbrandSinglePage;
                appbrandSinglePage2.exitInternal(appbrandSinglePage2.getAppContext(), ExitReason.CAPSULE_BTN, "");
            }
        };
        if (!((MiniAppViewService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(MiniAppViewService.class)).getMiniAppView().getAnchorView().beforeCloseCheck(runnable) && !((RevisitGuideService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(RevisitGuideService.class)).beforeCloseCheck(runnable)) {
            runnable.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig((Function1) aLambdaS895S0100000_11.l0, AFLambdaS364S0000000_11.get$arr$(18), AFLambdaS364S0000000_11.get$arr$(19), AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), AFLambdaS364S0000000_11.get$arr$(16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String lifeOrderId;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).logInfo("BdpTitleBar#onClickContact");
        AwemeService awemeService = (AwemeService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(AwemeService.class);
        SchemaInfo schemeInfo = ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            lifeOrderId = schemeInfo.getLifeOrderId();
        } else {
            lifeOrderId = null;
        }
        final AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS895S0100000_11.l0;
        awemeService.openAwemeContact(lifeOrderId, new AwemeService.GetPlatformIMSchemaListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage$initTitleBar$1$6$1
            @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService.GetPlatformIMSchemaListener
            public void onSuccess(String str) {
                TrustEventHelper.INSTANCE.mpLifeCustomerServiceBtnClickSuccess(appbrandSinglePage.getAppContext());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService.GetPlatformIMSchemaListener
            public void onFail(int i, String str) {
                TrustEventHelper.INSTANCE.mpLifeCustomerServiceBtnClickFail(appbrandSinglePage.getAppContext(), i, str);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig(new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 125), new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 126), new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, NitaOptAB.OPEN_ALL), new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 128), new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 129), new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 130), new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 131), new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 132), new ALambdaS895S0100000_11((AppbrandSinglePage) aLambdaS895S0100000_11.l0, 133), new AppbrandSinglePage$initTitleBar$1$10((AppbrandSinglePage) aLambdaS895S0100000_11.l0, create));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig(new ALambdaS895S0100000_11((StopLossViewPage) aLambdaS895S0100000_11.l0, 143), new ALambdaS895S0100000_11((StopLossViewPage) aLambdaS895S0100000_11.l0, 144), new ALambdaS895S0100000_11((StopLossViewPage) aLambdaS895S0100000_11.l0, 145), new ALambdaS895S0100000_11((StopLossViewPage) aLambdaS895S0100000_11.l0, 146), new ALambdaS895S0100000_11((StopLossViewPage) aLambdaS895S0100000_11.l0, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), new ALambdaS895S0100000_11((StopLossViewPage) aLambdaS895S0100000_11.l0, 148), AFLambdaS364S0000000_11.get$arr$(25), new ALambdaS895S0100000_11(create, 149));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        List contactList = (List) obj;
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        BdpPool.postMain(new ALambdaS536S0200000_11((BdpMenuDialogV2) aLambdaS895S0100000_11.l0, (BdpMenuDialogV2) contactList, (List<? extends Object>) 148));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRecentContact success, size:");
        sb.append(contactList.size());
        BdpLogger.i("BdpMenuDialogV2", StringBuilderCache.release(sb));
        if (contactList.isEmpty()) {
            InnerEventHelper.mpMenuDialogShow(((BdpMenuDialogV2) aLambdaS895S0100000_11.l0).getAppContext(), Boolean.FALSE);
        } else {
            InnerEventHelper.mpMenuDialogShow(((BdpMenuDialogV2) aLambdaS895S0100000_11.l0).getAppContext(), Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        int i;
        Drawable drawable;
        BdpTitleBar.DrawableStyle it = (BdpTitleBar.DrawableStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS895S0100000_11.l0;
        BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
        Intrinsics.checkNotNullExpressionValue(customUiConfig, "getCustomUiConfig()");
        BdpCustomDrawableConfig bdpCustomDrawableConfig = customUiConfig.getBdpCustomDrawableConfig();
        if (bdpCustomDrawableConfig != null) {
            it.setMoreIconDrawable(bdpCustomDrawableConfig.getAppLoadingMoreMenuDrawable());
            it.setCloseIconDrawable(bdpCustomDrawableConfig.getAppLoadingCloseIconDrawable());
            if (bdpCustomDrawableConfig.getAppLoadingCapsuleDrawable() != null || customUiConfig.isExcludeCapsuleBackground()) {
                bdpTitleBar.setDividerVisibility(false);
            } else {
                if (!bdpTitleBar.d) {
                    i = R.color.__res_0x7f061301;
                } else {
                    i = R.color.__res_0x7f06132d;
                }
                it.setDividerColor(Integer.valueOf(ResUtils.getColor(i)));
                bdpTitleBar.setDividerVisibility(true);
                if (!bdpTitleBar.d) {
                    drawable = ResUtils.getDrawable(R.drawable.__res_0x7f0846f9);
                } else {
                    drawable = ResUtils.getDrawable(R.drawable.__res_0x7f0846fb);
                }
                it.setRightViewBackground(drawable);
            }
            it.setIconColorFilter(bdpTitleBar.LIZ(true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig((Function1) aLambdaS895S0100000_11.l0, AFLambdaS364S0000000_11.get$arr$(18), AFLambdaS364S0000000_11.get$arr$(19), AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), AFLambdaS364S0000000_11.get$arr$(16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(create.getContext(), create.getRootView(), create.getStatusBarContainer());
        return new BdpTitleBar.TitleBarConfig(AFLambdaS364S0000000_11.get$arr$(17), AFLambdaS364S0000000_11.get$arr$(18), new ALambdaS895S0100000_11((SplashAdViewExpand) aLambdaS895S0100000_11.l0, 162), AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), AFLambdaS364S0000000_11.get$arr$(92));
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        SplashAdViewExpand splashAdViewExpand = (SplashAdViewExpand) aLambdaS895S0100000_11.l0;
        TextView textView = splashAdViewExpand.skipBtnContentText;
        if (textView != null) {
            textView.setText(splashAdViewExpand.getContext().getString(R.string.__res_0x7f115ac7, Integer.valueOf((int) (jLongValue / 1000))));
        }
        BdpLogger.d("SplashAdViewExpand", "onRenderStart countDown tick: " + jLongValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return new BdpTitleBar.TitleBarConfig(new ALambdaS895S0100000_11((PrivacyAgreementActivity) aLambdaS895S0100000_11.l0, 16), AFLambdaS364S0000000_11.get$arr$(18), AFLambdaS364S0000000_11.get$arr$(19), AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), AFLambdaS364S0000000_11.get$arr$(16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) throws JSONException {
        int i;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            String eventName = ((JSONObject) aLambdaS895S0100000_11.l0).optString("eventName");
            JSONObject jSONObjectOptJSONObject = ((JSONObject) aLambdaS895S0100000_11.l0).optJSONObject("params");
            HashMap map = new HashMap();
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkExpressionValueIsNotNull(itKeys, "jsonParams.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject.get(next).toString());
                }
            }
            Intrinsics.checkExpressionValueIsNotNull(eventName, "eventName");
            C19769412Gj.LIZ(eventName, map);
            i = 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.out.web.met.AppLogMethod$invoke$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C12HT.LIZ(th);
            i = 0;
        }
        jSONObject.put("code", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        objectSerializer.key("nativeSDKVersion").value(MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
        String updateVersionStr = ((BaseBundleModel) aLambdaS895S0100000_11.l0).getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
        Intrinsics.checkNotNullExpressionValue(updateVersionStr, "baseBundle.getVersionInfo().updateVersionStr");
        objectSerializer.key("sdkVersion").value(updateVersionStr);
        objectSerializer.key("useNativeBridge").value(NativeBridgeAB.available(((BaseBundleModel) aLambdaS895S0100000_11.l0).getBaseBundleModel()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        JsScopedContext cxt = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        PerformanceService performanceService = (PerformanceService) ((UnityGameActivity) aLambdaS895S0100000_11.l0).mBdpAppContext.getService(PerformanceService.class);
        performanceService.setFpsMonitorTask(new C0JGA(((UnityGameActivity) aLambdaS895S0100000_11.l0).getAppContext(), Choreographer.getInstance()));
        if (performanceService.isReportPerformance()) {
            ((PerformanceService) ((UnityGameActivity) aLambdaS895S0100000_11.l0).mBdpAppContext.getService(PerformanceService.class)).setGameInfoTask(new GameInfoTask(((UnityGameActivity) aLambdaS895S0100000_11.l0).mBdpAppContext));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        JsScopedContext cxt = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        PerformanceService performanceService = (PerformanceService) ((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0).mBdpAppContext.getService(PerformanceService.class);
        performanceService.setFpsMonitorTask(new C0JGA(((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0).getAppContext(), Choreographer.getInstance()));
        if (performanceService.isReportPerformance()) {
            ((PerformanceService) ((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0).mBdpAppContext.getService(PerformanceService.class)).setGameInfoTask(new GameInfoTask(((UnityGameActivityProxyHelper) aLambdaS895S0100000_11.l0).mBdpAppContext));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        boolean z;
        if (((Boolean) obj).booleanValue()) {
            int toolbarStyle = MiniAppSchemaParseHelper.INSTANCE.getToolbarStyle(((BdpAppContext) aLambdaS895S0100000_11.l0).getAppInfo().getSchemeInfo());
            BdpTitleBarService.Companion companion = BdpTitleBarService.Companion;
            boolean zIsGame = ((BdpAppContext) aLambdaS895S0100000_11.l0).getAppInfo().isGame();
            companion.getClass();
            if (toolbarStyle == 1 && zIsGame) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            return TuplesKt.to(Boolean.valueOf(z2), Boolean.valueOf(z2));
        }
        Boolean bool = Boolean.FALSE;
        return TuplesKt.to(bool, bool);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            String string = ((GLiveGuideDialog) aLambdaS895S0100000_11.l0).getService().getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158cb);
            Intrinsics.checkNotNullExpressionValue(string, "service.appContext.appli…pen_failed_not_certified)");
            GLiveTipUtil.INSTANCE.showTipToast(((GLiveGuideDialog) aLambdaS895S0100000_11.l0).getService().getAppContext().getApplicationContext(), string);
        } else {
            GLivePrepareHelper mPrepareHelper$minigame_ext_live_stream_release = ((GLiveGuideDialog) aLambdaS895S0100000_11.l0).getService().getMPrepareHelper$minigame_ext_live_stream_release();
            final GameLiveServiceImpl service = ((GLiveGuideDialog) aLambdaS895S0100000_11.l0).getService();
            final GLiveGuideDialog gLiveGuideDialog = (GLiveGuideDialog) aLambdaS895S0100000_11.l0;
            mPrepareHelper$minigame_ext_live_stream_release.checkLiveWithRequestMicPermission(new StartLiveCallback(service) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.ui.GLiveGuideDialog$clickStartLiveButton$1$onResult$2$1
                @Override // com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback
                public void onSuccess() {
                    BdpPool.runOnMain(new ALambdaS842S0100000_11(gLiveGuideDialog, 321));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        switch (((Number) obj).intValue()) {
            case 0:
                ((OperateGameLiveApiHandler) aLambdaS895S0100000_11.l0).callbackOk();
                break;
            case 1:
                ((OperateGameLiveApiHandler) aLambdaS895S0100000_11.l0).callbackIsShowing();
                break;
            case 2:
                ((OperateGameLiveApiHandler) aLambdaS895S0100000_11.l0).callbackFeatureBanned();
                break;
            case 3:
                ((OperateGameLiveApiHandler) aLambdaS895S0100000_11.l0).callbackInvalidScene();
                break;
            case 4:
                ((OperateGameLiveApiHandler) aLambdaS895S0100000_11.l0).callbackUnsuitableUserConditions();
                break;
            case 5:
                ((OperateGameLiveApiHandler) aLambdaS895S0100000_11.l0).callbackInternalError("show dialog failed");
                break;
            case 6:
                ((OperateGameLiveApiHandler) aLambdaS895S0100000_11.l0).callbackServerError();
                break;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        JsScopedContext ctx = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            ((InteractLaunchSchedulerServiceImpl) aLambdaS895S0100000_11.l0).getAppContext().getLog().i("LaunchSchedulerServiceI", "#dispatchMetaReady (start)");
            ctx.eval("metaReady();", "metaReady");
            ((InteractLaunchSchedulerServiceImpl) aLambdaS895S0100000_11.l0).getAppContext().getLog().i("LaunchSchedulerServiceI", "#dispatchMetaReady (finish)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.lau.InteractLaunchSchedulerServiceImpl$dispatchMetaReady$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((InteractLaunchSchedulerServiceImpl) aLambdaS895S0100000_11.l0).getAppContext().getLog().e("LaunchSchedulerServiceI", "#dispatchMetaReady (catch error)", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Ino] */
    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) throws IOException {
        final String appId;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && (appId = ((FeedDirectPlayCardService) aLambdaS895S0100000_11.l0).getAppContext().e.getAppId()) != null) {
            FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) aLambdaS895S0100000_11.l0;
            File ctxCacheDir = MglStorageUtils.getCtxCacheDir(feedDirectPlayCardService.getAppContext().a, "mgl-snapshot");
            if (!ctxCacheDir.exists()) {
                ctxCacheDir.mkdirs();
            }
            byte[] bArrLIZIZ = C491500J9d.LIZIZ(bitmap);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(".jpeg");
            File file = new File(ctxCacheDir, StringBuilderCache.release(sb));
            IOUtils.writeBytesToFile(file.getAbsolutePath(), bArrLIZIZ);
            Application application = feedDirectPlayCardService.getAppContext().a;
            Intrinsics.checkNotNullExpressionValue(application, "appContext.applicationContext");
            C473940IbV.LIZIZ(application, file, new BdpHostImageXUploadListener() { // from class: X.0Ino
                @Override // com.byted.mgl.merge.service.api.imageupload.BdpHostImageXUploadListener
                public final void onResult(boolean z, String str, String str2, Map<String, ? extends Object> map) {
                    if (z && !TextUtils.isEmpty(str)) {
                        MiniGameEventBridge miniGameEventBridge = MiniGameEventBridge.INSTANCE;
                        String str3 = appId;
                        Bundle bundle = new Bundle();
                        bundle.putString("key_tos_uri", str);
                        miniGameEventBridge.dispatchEvent(str3, "on_upload_feed_game_screenshot", bundle);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        int i;
        BdpTitleBar.DrawableStyle it = (BdpTitleBar.DrawableStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS895S0100000_11.l0;
        BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
        Intrinsics.checkNotNullExpressionValue(customUiConfig, "getCustomUiConfig()");
        Drawable drawable = null;
        BdpCustomDrawableConfig bdpCustomDrawableConfig = customUiConfig.getBdpCustomDrawableConfig();
        if (bdpCustomDrawableConfig != null) {
            it.setMoreIconDrawable(bdpCustomDrawableConfig.getAppLoadingMoreMenuDrawable());
            it.setCloseIconDrawable(bdpCustomDrawableConfig.getAppLoadingCloseIconDrawable());
            Drawable appLoadingCapsuleDrawable = bdpCustomDrawableConfig.getAppLoadingCapsuleDrawable();
            if (appLoadingCapsuleDrawable != null) {
                bdpTitleBar.setDividerVisibility(false);
                drawable = appLoadingCapsuleDrawable;
            } else if (customUiConfig.isExcludeCapsuleBackground()) {
                bdpTitleBar.setDividerVisibility(false);
            } else {
                if (bdpTitleBar.isLightBackground()) {
                    i = R.color.__res_0x7f061301;
                } else {
                    i = R.color.__res_0x7f061379;
                }
                it.setDividerColor(Integer.valueOf(ResUtils.getColor(i)));
                bdpTitleBar.setDividerVisibility(true);
                drawable = ResUtils.getDrawable(R.drawable.__res_0x7f0846f9);
            }
            it.setRightViewBackground(drawable);
            it.setFeedbackBackground(ResUtils.getDrawable(R.drawable.__res_0x7f084707));
            it.setIconColorFilter(bdpTitleBar.LIZ(true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        C483860IrV c483860IrV;
        Surface surface = (Surface) obj;
        Intrinsics.checkNotNullParameter(surface, "surface");
        MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
        BdpAppContext appContext = ((MiniGameLiveCastService) aLambdaS895S0100000_11.l0).getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String appId = appContext.getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startCameraPreview invalidate appId:");
            sb.append(appId);
            BdpLogger.e("live_cast_importance_key", StringBuilderCache.release(sb));
        } else {
            MiniGameLiveCastWrapper miniGameLiveCastWrapper = MiniGameLiveCastController.LIZIZ.get(appId);
            if (miniGameLiveCastWrapper != null && (c483860IrV = miniGameLiveCastWrapper.LIZJ) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DouyinHostIpcProviderImpl requestLiveBizCameraPreview appId ");
                sb2.append(c483860IrV.LIZ);
                BdpLogger.i("minigame_live_cast", StringBuilderCache.release(sb2));
                MiniGameEventBridge miniGameEventBridge = MiniGameEventBridge.INSTANCE;
                String str = c483860IrV.LIZ;
                Bundle bundle = new Bundle();
                bundle.putParcelable("camera_preview_surface", surface);
                miniGameEventBridge.dispatchEvent(str, "on_live_biz_start_camera_preview", bundle);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        JsScopedContext ctx = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            ((GameTimeline) aLambdaS895S0100000_11.l0).getAppContext().getLog().i("GameTimeline", "#reportFeFirstPaintInfo (start)");
            ctx.eval("if (globalThis && globalThis.getGameFPMonitor){\n    const monitor = getGameFPMonitor();\n    if (monitor && monitor.tryReportFeFpInfo) {\n        monitor.tryReportFeFpInfo();\n    }\n};", (String) null);
            ((GameTimeline) aLambdaS895S0100000_11.l0).getAppContext().getLog().i("GameTimeline", "#reportFeFirstPaintInfo (finish)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.GameTimeline$getFeFirstPaintData$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((GameTimeline) aLambdaS895S0100000_11.l0).getAppContext().getLog().e("GameTimeline", "#reportFeFirstPaintInfo (catch error)", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        InteractLaunchSchedulerService interactLaunchSchedulerService;
        ExitReasonService exitReasonService;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EcoCoreEvent.Companion.builder("mp_close_btn_click", ((InnerInteractAppView) aLambdaS895S0100000_11.l0).getMAppContext(), null, null, C482270Iow.LIZ).flush();
        if (!((InnerInteractAppView) aLambdaS895S0100000_11.l0).onBackPress()) {
            BdpAppContext mAppContext = ((InnerInteractAppView) aLambdaS895S0100000_11.l0).getMAppContext();
            if (mAppContext != null && (exitReasonService = (ExitReasonService) mAppContext.getService(ExitReasonService.class)) != null) {
                exitReasonService.setExitReason(ExitReason.CAPSULE_BTN, "");
            }
            BdpAppContext mAppContext2 = ((InnerInteractAppView) aLambdaS895S0100000_11.l0).getMAppContext();
            if (mAppContext2 != null && (interactLaunchSchedulerService = (InteractLaunchSchedulerService) mAppContext2.getService(InteractLaunchSchedulerService.class)) != null) {
                interactLaunchSchedulerService.putAppInBackground(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        List contactList = (List) obj;
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        BdpPool.postMain(new ALambdaS536S0200000_11((MoreMenuV2Dialog) aLambdaS895S0100000_11.l0, (MoreMenuV2Dialog) contactList, (List<? extends BdpMenuItem<?>>) 100));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRecentContact success, size:");
        sb.append(contactList.size());
        BdpLogger.i("MoreMenuV2Dialog", StringBuilderCache.release(sb));
        if (!contactList.isEmpty()) {
            C482310Ip0.LJJIIZ(((MoreMenuV2Dialog) aLambdaS895S0100000_11.l0).getMAppContext(), "mp_more_selected_btn_show", MenuItemEventType.QUICK_SHARE.getTypeName(), ((MoreMenuV2Dialog) aLambdaS895S0100000_11.l0).getMShowAllBtn());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        AbsBdpTitleBar create = (AbsBdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS895S0100000_11.l0;
        return new AbsBdpTitleBar.TitleBarConfig(AFLambdaS364S0000000_11.get$arr$(37), AFLambdaS364S0000000_11.get$arr$(38), new ALambdaS895S0100000_11(bdpAppContext, 83), new ALambdaS895S0100000_11(bdpAppContext, 84), AFLambdaS364S0000000_11.get$arr$(41), AFLambdaS364S0000000_11.get$arr$(42), AFLambdaS364S0000000_11.get$arr$(43), new ALambdaS484S0200000_11(bdpAppContext, create, 18), (SubPageTitleBarKt$getTitleBarConfig$4) new Function1<Boolean, Pair<? extends Boolean, ? extends Boolean>>() { // from class: com.minigame.merge.miniapp.view.SubPageTitleBarKt$getTitleBarConfig$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends Boolean> invoke(Boolean bool) {
                return TuplesKt.to(Boolean.valueOf(bool.booleanValue()), Boolean.FALSE);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        InteractMenuService interactMenuService;
        MenuDialog interactDialog;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EcoCoreEvent.Companion.builder("mp_more_btn_click", ((InnerInteractAppView) aLambdaS895S0100000_11.l0).getMAppContext(), null, null, C482270Iow.LIZ).flush();
        InnerInteractAppView innerInteractAppView = (InnerInteractAppView) aLambdaS895S0100000_11.l0;
        if (!innerInteractAppView.e) {
            BdpLogger.i("InnerInteractAppView", "click more when launching");
        } else {
            BdpAppContext mAppContext = innerInteractAppView.getMAppContext();
            if (mAppContext != null && (interactMenuService = (InteractMenuService) mAppContext.getService(InteractMenuService.class)) != null && (interactDialog = interactMenuService.getInteractDialog()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(interactDialog);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ArrayList path = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.isEmpty()) {
            BdpLogger.e("XGroundMediaDownloadListener", "path is error, return");
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Context applicationContext = ((XGroundMediaDownloadListener) aLambdaS895S0100000_11.l0).LIZ.getApplicationContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            toastUtils.showToast(applicationContext, "保存失败，路径错误", 0);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("down load success, path:");
            sb.append((String) path.get(0));
            BdpLogger.i("XGroundMediaDownloadListener", StringBuilderCache.release(sb));
            ImageService imageService = (ImageService) ((XGroundMediaDownloadListener) aLambdaS895S0100000_11.l0).LIZ.getService(ImageService.class);
            Object obj2 = path.get(0);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            final XGroundMediaDownloadListener xGroundMediaDownloadListener = (XGroundMediaDownloadListener) aLambdaS895S0100000_11.l0;
            imageService.saveImageToAlbum((String) obj2, true, new ImageService.ResultLessCallback() { // from class: X.0JTa
                @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultLessCallback
                public final void onSucceed() {
                    BdpLogger.i("XGroundMediaDownloadListener", "save image success");
                    ToastUtils toastUtils2 = ToastUtils.INSTANCE;
                    Context applicationContext2 = xGroundMediaDownloadListener.LIZ.getApplicationContext().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    toastUtils2.showToast(applicationContext2, "保存成功", 0);
                }

                @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultLessCallback
                public final void onFailed(int i, String extraMsg) {
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("save image fail for : ");
                    sb2.append(i);
                    sb2.append(", ");
                    sb2.append(extraMsg);
                    BdpLogger.e("XGroundMediaDownloadListener", StringBuilderCache.release(sb2));
                    ToastUtils toastUtils2 = ToastUtils.INSTANCE;
                    Context applicationContext2 = xGroundMediaDownloadListener.LIZ.getApplicationContext().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    toastUtils2.showToast(applicationContext2, "保存失败", 0);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        ArrayList path = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.isEmpty()) {
            BdpLogger.e("XGroundMediaDownloadListener", "path is error, return");
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Context applicationContext = ((XGroundMediaDownloadListener) aLambdaS895S0100000_11.l0).LIZ.getApplicationContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            toastUtils.showToast(applicationContext, "保存失败，路径错误", 0);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("down load success, path:");
            sb.append((String) path.get(0));
            BdpLogger.i("XGroundMediaDownloadListener", StringBuilderCache.release(sb));
            VideoService videoService = (VideoService) ((XGroundMediaDownloadListener) aLambdaS895S0100000_11.l0).LIZ.getService(VideoService.class);
            Object obj2 = path.get(0);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            final XGroundMediaDownloadListener xGroundMediaDownloadListener = (XGroundMediaDownloadListener) aLambdaS895S0100000_11.l0;
            videoService.saveVideoToAlbum((String) obj2, true, new VideoService.ResultLessCallback() { // from class: X.0JTb
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService.ResultLessCallback
                public final void onSucceed() {
                    BdpLogger.i("XGroundMediaDownloadListener", "save video success");
                    ToastUtils toastUtils2 = ToastUtils.INSTANCE;
                    Context applicationContext2 = xGroundMediaDownloadListener.LIZ.getApplicationContext().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    toastUtils2.showToast(applicationContext2, "保存成功", 0);
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService.ResultLessCallback
                public final void onFailed(int i, String extraMsg) {
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("save video fail for : ");
                    sb2.append(i);
                    sb2.append(", ");
                    sb2.append(extraMsg);
                    BdpLogger.e("XGroundMediaDownloadListener", StringBuilderCache.release(sb2));
                    ToastUtils toastUtils2 = ToastUtils.INSTANCE;
                    Context applicationContext2 = xGroundMediaDownloadListener.LIZ.getApplicationContext().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    toastUtils2.showToast(applicationContext2, "保存失败", 0);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String errMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload fail, ");
        sb.append(errMsg);
        BdpLogger.e("XGroundMediaUploadListener", StringBuilderCache.release(sb));
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context applicationContext = ((XGroundMediaUploadListener) aLambdaS895S0100000_11.l0).LIZ.getApplicationContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        toastUtils.showToast(applicationContext, "上传失败", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String errMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload fail, ");
        sb.append(errMsg);
        BdpLogger.e("XGroundMediaUploadListener", StringBuilderCache.release(sb));
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context applicationContext = ((XGroundMediaUploadListener) aLambdaS895S0100000_11.l0).LIZ.getApplicationContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        toastUtils.showToast(applicationContext, "上传失败", 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(BdpTitleBar bdpTitleBar, int i) {
        super(1);
        this.$t = i;
        this.l0 = bdpTitleBar;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String language;
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        float pixelRadio = DevicesUtil.getPixelRadio((Application) aLambdaS895S0100000_11.l0);
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        objectSerializer.key(Constants.PHONE_BRAND).value(BRAND);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        objectSerializer.key("model").value(MODEL);
        String str = "";
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId("");
        if (deviceId != null) {
            str = deviceId;
        }
        objectSerializer.key("did").value(str);
        objectSerializer.key("pixelRatio").value(pixelRadio);
        objectSerializer.key("platform").value("android");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        objectSerializer.key("system").value(RELEASE);
        Serializer serializerKey = objectSerializer.key("lang");
        Locale currentLocale = LocaleManager.getInst().getCurrentLocale((Application) aLambdaS895S0100000_11.l0);
        if (currentLocale != null) {
            language = currentLocale.getLanguage();
        } else {
            language = null;
        }
        serializerKey.value((Object) language);
        objectSerializer.key("statusBarHeight").value(UIUtils.px2dip((Application) aLambdaS895S0100000_11.l0, DevicesUtil.getStatusBarHeight((Application) aLambdaS895S0100000_11.l0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.d("StopLossService", "BdpTitleBar#onClickBack");
        if (((StopLossViewPage) aLambdaS895S0100000_11.l0).getPageConfig().getTriggerType() != StopLossService.TriggerType.ROUTE_NAVIGATE_TO) {
            ((StopLossService) ((StopLossViewPage) aLambdaS895S0100000_11.l0).getAppContext().getService(StopLossService.class)).doReportLineUpStay(((StopLossViewPage) aLambdaS895S0100000_11.l0).getPageConfig().getPage(), StopLossEventReport.ExitType.USER_OUT);
            ((LaunchScheduler) ((StopLossViewPage) aLambdaS895S0100000_11.l0).getAppContext().getService(LaunchScheduler.class)).tryFinishApp(202);
        } else {
            ((StopLossService) ((StopLossViewPage) aLambdaS895S0100000_11.l0).getAppContext().getService(StopLossService.class)).notifyCancelOfLineUp(((StopLossViewPage) aLambdaS895S0100000_11.l0).getPageConfig().getPage());
            ((StopLossViewPage) aLambdaS895S0100000_11.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        String language;
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        float pixelRadio = DevicesUtil.getPixelRadio((Application) aLambdaS895S0100000_11.l0);
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        objectSerializer.key(Constants.PHONE_BRAND).value(BRAND);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        objectSerializer.key("model").value(MODEL);
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId("");
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId(\"\")");
        objectSerializer.key("did").value(deviceId);
        objectSerializer.key("pixelRatio").value(pixelRadio);
        objectSerializer.key("platform").value("android");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        objectSerializer.key("system").value(RELEASE);
        Serializer serializerKey = objectSerializer.key("lang");
        Locale currentLocale = LocaleManager.getInst().getCurrentLocale((Application) aLambdaS895S0100000_11.l0);
        if (currentLocale != null) {
            language = currentLocale.getLanguage();
        } else {
            language = null;
        }
        serializerKey.value((Object) language);
        objectSerializer.key("statusBarHeight").value(UIUtils.px2dip((Application) aLambdaS895S0100000_11.l0, DevicesUtil.getStatusBarHeight((Application) aLambdaS895S0100000_11.l0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MiniAppStatusService) ((BdpAppContext) aLambdaS895S0100000_11.l0).getService(MiniAppStatusService.class)).setStopReason("click_close_btn");
        C484090Irs.LIZ = "btn";
        C484090Irs.LIZIZ = false;
        if (!MiniGameTitleBarKt.getTitleBarConfig$dispatchBackPress((BdpAppContext) aLambdaS895S0100000_11.l0, 2)) {
            ((com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler) ((BdpAppContext) aLambdaS895S0100000_11.l0).getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.class)).tryFinishApp(100, ExitReason.CAPSULE_BTN, "");
        }
        C0IZ9.LIZ("mp_close_btn_click", (BdpAppContext) aLambdaS895S0100000_11.l0, null, null).LIZ();
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS895S0100000_11.l0;
        C482310Ip0.LJJJJJL(bdpAppContext, Boolean.TRUE, bdpAppContext.getAppInfo().getAppId(), ((BdpAppContext) aLambdaS895S0100000_11.l0).getAppInfo().getTtId(), ((BdpAppContext) aLambdaS895S0100000_11.l0).getAppInfo().getAppName(), "close", "", "", "");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(InnerInteractAppView innerInteractAppView, int i) {
        super(1);
        this.$t = i;
        this.l0 = innerInteractAppView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Activity activity;
        Window window;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).logInfo("BdpTitleBar#onClickMore");
        if (((MediaService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(MediaService.class)).isGlobalFullScreen()) {
            NativeComponentService nativeComponentService = (NativeComponentService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(NativeComponentService.class);
            List<BaseAppComponent> componentsByName = nativeComponentService.getComponentsByName(((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getWebId(), UGCMonitor.TYPE_VIDEO);
            if (!componentsByName.isEmpty()) {
                for (BaseAppComponent baseAppComponent : componentsByName) {
                    if (baseAppComponent instanceof VideoComponent) {
                        ((VideoComponent) baseAppComponent).onClickMore();
                    }
                }
            }
            if (((MediaService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(MediaService.class)).isGlobalFullScreen()) {
                ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).logInfo("BdpTitleBar#onClickMore MediaService exitFullScreen");
                View usableLayout = nativeComponentService.getUsableLayout(((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getWebId(), UGCMonitor.TYPE_VIDEO);
                if (usableLayout != null || ((activity = ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getActivity()) != null && (window = activity.getWindow()) != null && (usableLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null)) {
                    ((MediaService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(MediaService.class)).exitFullScreen(usableLayout);
                }
            }
            final AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS895S0100000_11.l0;
            BdpPool.postMain(300L, new Runnable() { // from class: com.tt.miniapp.page.AppbrandSinglePage$initTitleBar$1$2$3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MenuDialog menuDialog = ((MenuService) appbrandSinglePage.getAppContext().getService(MenuService.class)).getMenuDialog();
                    if (menuDialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(menuDialog);
                    }
                }
            });
        } else {
            MenuDialog menuDialog = ((MenuService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(MenuService.class)).getMenuDialog();
            if (menuDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(menuDialog);
            }
        }
        Event.builder("mp_more_btn_click", ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext(), null, null).flush();
        ((FavoriteService) ((AppbrandSinglePage) aLambdaS895S0100000_11.l0).getAppContext().getService(FavoriteService.class)).reportMoreClickWhenFavoriteGuideShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS895S0100000_11 aLambdaS895S0100000_11, Object obj) {
        Drawable appMoreMenuDrawable;
        Drawable appCloseIconDrawable;
        Drawable appFeedbackDrawable;
        int i;
        Drawable appCapsuleDrawable;
        int i2;
        int capsuleIconColor;
        int i3;
        int i4;
        BdpTitleBar.DrawableStyle it = (BdpTitleBar.DrawableStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpTitleBar bdpTitleBar = (BdpTitleBar) aLambdaS895S0100000_11.l0;
        BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
        Intrinsics.checkNotNullExpressionValue(customUiConfig, "getCustomUiConfig()");
        BdpCustomColorConfig bdpCustomColorConfig = customUiConfig.getBdpCustomColorConfig();
        BdpCustomDrawableConfig bdpCustomDrawableConfig = customUiConfig.getBdpCustomDrawableConfig();
        if (bdpCustomDrawableConfig != null) {
            if (bdpTitleBar.isLightBackground()) {
                appMoreMenuDrawable = bdpCustomDrawableConfig.getAppMoreMenuBlackDrawable();
            } else {
                appMoreMenuDrawable = bdpCustomDrawableConfig.getAppMoreMenuDrawable();
            }
            it.setMoreIconDrawable(appMoreMenuDrawable);
            if (bdpTitleBar.isLightBackground()) {
                appCloseIconDrawable = bdpCustomDrawableConfig.getAppCloseIconBlackDrawable();
            } else {
                appCloseIconDrawable = bdpCustomDrawableConfig.getAppCloseIconDrawable();
            }
            it.setCloseIconDrawable(appCloseIconDrawable);
            if (it.LJIILLIIL == null && bdpTitleBar.getStyle() == BdpTitleBar.Style.DEFAULT) {
                it.LIZIZ(ResUtils.getDrawable(R.drawable.__res_0x7f084704));
            }
            if (bdpTitleBar.isLightBackground()) {
                appFeedbackDrawable = bdpCustomDrawableConfig.getAppFeedbackBlackDrawable();
            } else {
                appFeedbackDrawable = bdpCustomDrawableConfig.getAppFeedbackDrawable();
            }
            if (appFeedbackDrawable == null && !BdpCustomUiConfig.getCustomUiConfig().isExcludeCapsuleBackground()) {
                if (bdpTitleBar.isLightBackground()) {
                    if (!bdpTitleBar.d) {
                        i4 = R.drawable.__res_0x7f084707;
                    } else {
                        i4 = R.drawable.__res_0x7f084708;
                    }
                } else if (!bdpTitleBar.d) {
                    i4 = R.drawable.__res_0x7f084705;
                } else {
                    i4 = R.drawable.__res_0x7f084706;
                }
                appFeedbackDrawable = ResUtils.getDrawable(i4);
            }
            it.setFeedbackBackground(appFeedbackDrawable);
            if (bdpTitleBar.isLightBackground()) {
                if (!bdpTitleBar.d) {
                    i = R.drawable.__res_0x7f0846ef;
                } else {
                    i = R.drawable.__res_0x7f0846f0;
                }
            } else if (!bdpTitleBar.d) {
                i = R.drawable.__res_0x7f0846ec;
            } else {
                i = R.drawable.__res_0x7f0846ee;
            }
            Drawable drawable = ResUtils.getDrawable(i);
            if (!Intrinsics.areEqual(it.LJI, drawable)) {
                it.LJI = drawable;
                it.LJFF = true;
            }
            if (bdpTitleBar.isLightBackground()) {
                appCapsuleDrawable = bdpCustomDrawableConfig.getAppCapsuleBlackDrawable();
            } else {
                appCapsuleDrawable = bdpCustomDrawableConfig.getAppCapsuleDrawable();
            }
            if (appCapsuleDrawable == null && !BdpCustomUiConfig.getCustomUiConfig().isExcludeCapsuleBackground()) {
                if (bdpTitleBar.isLightBackground()) {
                    if (!bdpTitleBar.d) {
                        i3 = R.drawable.__res_0x7f0846f9;
                    } else {
                        i3 = R.drawable.__res_0x7f0846fb;
                    }
                } else if (!bdpTitleBar.d) {
                    i3 = R.drawable.__res_0x7f0846f3;
                } else {
                    i3 = R.drawable.__res_0x7f0846f5;
                }
                appCapsuleDrawable = ResUtils.getDrawable(i3);
                bdpTitleBar.setDividerVisibility(true);
            } else {
                bdpTitleBar.setDividerVisibility(false);
            }
            it.setRightViewBackground(appCapsuleDrawable);
            if (bdpTitleBar.isLightBackground()) {
                if (!bdpTitleBar.d) {
                    i2 = R.color.__res_0x7f061301;
                } else {
                    i2 = R.color.__res_0x7f06132d;
                }
            } else if (!bdpTitleBar.d) {
                i2 = R.color.__res_0x7f061379;
            } else {
                i2 = R.color.__res_0x7f061369;
            }
            it.setDividerColor(Integer.valueOf(ResUtils.getColor(i2)));
            if (bdpTitleBar.isLightBackground()) {
                capsuleIconColor = bdpCustomColorConfig.getCapsuleIconBlackColor();
            } else {
                capsuleIconColor = bdpCustomColorConfig.getCapsuleIconColor();
            }
            it.setIconColorFilter(capsuleIconColor);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$83(kotlin.jvm.internal.ALambdaS895S0100000_11 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS895S0100000_11.invoke$83(kotlin.jvm.internal.ALambdaS895S0100000_11, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$84(kotlin.jvm.internal.ALambdaS895S0100000_11 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS895S0100000_11.invoke$84(kotlin.jvm.internal.ALambdaS895S0100000_11, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(SetDeviceOrientationApiHandler setDeviceOrientationApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = setDeviceOrientationApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS895S0100000_11(MglJsRuntimeDebugger mglJsRuntimeDebugger, int i) {
        super(1);
        this.$t = i;
        this.l0 = mglJsRuntimeDebugger;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void invoke$nativize$0(com.tt.miniapp.base.ui.viewwindow.PkgLoadingView r6, com.bytedance.bdp.appbase.titlebar.BdpTitleBar r7, com.bytedance.bdp.appbase.titlebar.BdpTitleBar.DrawableStyle r8) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS895S0100000_11.invoke$nativize$0(com.tt.miniapp.base.ui.viewwindow.PkgLoadingView, com.bytedance.bdp.appbase.titlebar.BdpTitleBar, com.bytedance.bdp.appbase.titlebar.BdpTitleBar$DrawableStyle):void");
    }

    public static final void invoke$nativize$1(AppbrandSinglePage appbrandSinglePage, BdpTitleBar bdpTitleBar, BdpTitleBar.DrawableStyle drawableStyle) {
        int capsuleIconColor;
        Drawable appCapsuleDrawable;
        boolean z;
        Drawable appFeedbackDrawable;
        int i;
        int i2;
        Drawable appMoreMenuDrawable;
        Drawable appCloseIconDrawable;
        int i3;
        int i4;
        int i5;
        if (!Intrinsics.areEqual(appbrandSinglePage.isLightBackgroundPre, Boolean.valueOf(bdpTitleBar.isLightBackground()))) {
            appbrandSinglePage.isLightBackgroundPre = Boolean.valueOf(bdpTitleBar.isLightBackground());
            BdpCustomColorConfig bdpCustomColorConfig = BdpCustomUiConfig.getCustomUiConfig().getBdpCustomColorConfig();
            BdpCustomDrawableConfig bdpCustomDrawableConfig = BdpCustomUiConfig.getCustomUiConfig().getBdpCustomDrawableConfig();
            if (bdpCustomColorConfig != null && bdpCustomDrawableConfig != null) {
                boolean zIsLightBackground = bdpTitleBar.isLightBackground();
                if (zIsLightBackground) {
                    capsuleIconColor = bdpCustomColorConfig.getCapsuleIconBlackColor();
                } else {
                    capsuleIconColor = bdpCustomColorConfig.getCapsuleIconColor();
                }
                drawableStyle.setIconColorFilter(capsuleIconColor);
                if (zIsLightBackground) {
                    appCapsuleDrawable = bdpCustomDrawableConfig.getAppCapsuleBlackDrawable();
                } else {
                    appCapsuleDrawable = bdpCustomDrawableConfig.getAppCapsuleDrawable();
                }
                if (appCapsuleDrawable == null && !BdpCustomUiConfig.getCustomUiConfig().isExcludeCapsuleBackground()) {
                    Context context = bdpTitleBar.getContext();
                    if (zIsLightBackground) {
                        if (!bdpTitleBar.d) {
                            i5 = R.drawable.__res_0x7f0846f9;
                        } else {
                            i5 = R.drawable.__res_0x7f0846fb;
                        }
                    } else if (!bdpTitleBar.d) {
                        i5 = R.drawable.__res_0x7f0846f3;
                    } else {
                        i5 = R.drawable.__res_0x7f0846f5;
                    }
                    appCapsuleDrawable = context.getDrawable(i5);
                    z = true;
                } else {
                    z = false;
                }
                bdpTitleBar.setDividerVisibility(z);
                drawableStyle.setRightViewBackground(appCapsuleDrawable);
                if (zIsLightBackground) {
                    appFeedbackDrawable = bdpCustomDrawableConfig.getAppFeedbackBlackDrawable();
                } else {
                    appFeedbackDrawable = bdpCustomDrawableConfig.getAppFeedbackDrawable();
                }
                if (appFeedbackDrawable == null && !BdpCustomUiConfig.getCustomUiConfig().isExcludeCapsuleBackground()) {
                    Context context2 = bdpTitleBar.getContext();
                    if (zIsLightBackground) {
                        if (!bdpTitleBar.d) {
                            i4 = R.drawable.__res_0x7f084707;
                        } else {
                            i4 = R.drawable.__res_0x7f084708;
                        }
                    } else if (!bdpTitleBar.d) {
                        i4 = R.drawable.__res_0x7f084705;
                    } else {
                        i4 = R.drawable.__res_0x7f084706;
                    }
                    appFeedbackDrawable = context2.getDrawable(i4);
                }
                drawableStyle.setFeedbackBackground(appFeedbackDrawable);
                Context context3 = bdpTitleBar.getContext();
                if (zIsLightBackground) {
                    if (!bdpTitleBar.d) {
                        i = R.drawable.__res_0x7f0846ef;
                    } else {
                        i = R.drawable.__res_0x7f0846f0;
                    }
                } else if (!bdpTitleBar.d) {
                    i = R.drawable.__res_0x7f0846ec;
                } else {
                    i = R.drawable.__res_0x7f0846ee;
                }
                Drawable drawable = context3.getDrawable(i);
                if (!Intrinsics.areEqual(drawableStyle.LJI, drawable)) {
                    drawableStyle.LJI = drawable;
                    drawableStyle.LJFF = true;
                }
                Context context4 = bdpTitleBar.getContext();
                if (zIsLightBackground) {
                    i2 = R.drawable.__res_0x7f08470c;
                } else {
                    i2 = R.drawable.__res_0x7f08470d;
                }
                Drawable drawable2 = context4.getDrawable(i2);
                if (!Intrinsics.areEqual(drawableStyle.LJIIIIZZ, drawable2)) {
                    drawableStyle.LJIIIIZZ = drawable2;
                    drawableStyle.LJII = true;
                }
                if (zIsLightBackground) {
                    appMoreMenuDrawable = bdpCustomDrawableConfig.getAppMoreMenuBlackDrawable();
                } else {
                    appMoreMenuDrawable = bdpCustomDrawableConfig.getAppMoreMenuDrawable();
                }
                if (appMoreMenuDrawable == null) {
                    if (!bdpTitleBar.d) {
                        appMoreMenuDrawable = ResUtils.getDrawable(R.drawable.__res_0x7f084672);
                    } else {
                        appMoreMenuDrawable = ResUtils.getDrawable(R.drawable.__res_0x7f084673);
                    }
                }
                drawableStyle.setMoreIconDrawable(appMoreMenuDrawable);
                if (zIsLightBackground) {
                    appCloseIconDrawable = bdpCustomDrawableConfig.getAppCloseIconBlackDrawable();
                } else {
                    appCloseIconDrawable = bdpCustomDrawableConfig.getAppCloseIconDrawable();
                }
                if (appCloseIconDrawable == null) {
                    if (!bdpTitleBar.d) {
                        appCloseIconDrawable = ResUtils.getDrawable(R.drawable.__res_0x7f0846fd);
                    } else {
                        int newType = bdpTitleBar.getNewType();
                        if (newType != 1) {
                            if (newType != 2) {
                                if (newType != 3) {
                                    appCloseIconDrawable = ResUtils.getDrawable(R.drawable.__res_0x7f0846fd);
                                } else {
                                    appCloseIconDrawable = ResUtils.getDrawable(R.drawable.__res_0x7f084700);
                                }
                            } else {
                                appCloseIconDrawable = ResUtils.getDrawable(R.drawable.__res_0x7f0846ff);
                            }
                        } else {
                            appCloseIconDrawable = ResUtils.getDrawable(R.drawable.__res_0x7f0846fe);
                        }
                    }
                }
                drawableStyle.setCloseIconDrawable(appCloseIconDrawable);
                if (drawableStyle.LJIILLIIL == null && bdpTitleBar.getStyle() == BdpTitleBar.Style.DEFAULT) {
                    drawableStyle.LIZIZ(ResUtils.getDrawable(R.drawable.__res_0x7f084704));
                }
                if (zIsLightBackground) {
                    if (!bdpTitleBar.d) {
                        i3 = R.color.__res_0x7f061301;
                    } else {
                        i3 = R.color.__res_0x7f06132d;
                    }
                } else if (!bdpTitleBar.d) {
                    i3 = R.color.__res_0x7f061379;
                } else {
                    i3 = R.color.__res_0x7f061369;
                }
                drawableStyle.setDividerColor(Integer.valueOf(ResUtils.getColor(i3)));
            }
        }
    }
}
