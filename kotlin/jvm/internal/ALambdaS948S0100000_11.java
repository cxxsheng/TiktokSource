package kotlin.jvm.internal;

import X.AbstractC478080IiB;
import X.AbstractC484120Irv;
import X.C0BL0;
import X.C0BL1;
import X.C0BL6;
import X.C0BL7;
import X.C0IX9;
import X.C0IZ1;
import X.C0IZ9;
import X.C0IZT;
import X.C0J18;
import X.C0J6I;
import X.C0J6U;
import X.C0J9U;
import X.C0JA6;
import X.C0JA9;
import X.C0JB8;
import X.C0JBE;
import X.C0JBH;
import X.C0JDC;
import X.C0JJE;
import X.C0JOR;
import X.C0JOS;
import X.C0JWZ;
import X.C1C1R;
import X.C1IWZ;
import X.C2388691IWa;
import X.C471770IVg;
import X.C472010IWe;
import X.C472030IWg;
import X.C472070IWk;
import X.C472260IXd;
import X.C472290IXg;
import X.C472300IXh;
import X.C472670IYs;
import X.C473260IaP;
import X.C473820IbJ;
import X.C475360Idn;
import X.C475700IeL;
import X.C475710IeM;
import X.C475830IeY;
import X.C475940Iej;
import X.C475950Iek;
import X.C475990Ieo;
import X.C476430IfW;
import X.C476710Ify;
import X.C476760Ig3;
import X.C477260Igr;
import X.C477560IhL;
import X.C477680IhX;
import X.C477890Ihs;
import X.C477980Ii1;
import X.C478020Ii5;
import X.C478070IiA;
import X.C478330Iia;
import X.C478430Iik;
import X.C478440Iil;
import X.C478610Ij2;
import X.C478620Ij3;
import X.C478750IjG;
import X.C479010Ijg;
import X.C479070Ijm;
import X.C479080Ijn;
import X.C479090Ijo;
import X.C479120Ijr;
import X.C479210Ik0;
import X.C479290Ik8;
import X.C479300Ik9;
import X.C479320IkB;
import X.C480010IlI;
import X.C480250Ilg;
import X.C480260Ilh;
import X.C480550ImA;
import X.C480650ImK;
import X.C480770ImW;
import X.C480870Img;
import X.C480980Imr;
import X.C482310Ip0;
import X.C482810Ipo;
import X.C483300Iqb;
import X.C483820IrR;
import X.C483860IrV;
import X.C483960Irf;
import X.C484670Iso;
import X.C484880It9;
import X.C485620IuL;
import X.C488070IyI;
import X.C488080IyJ;
import X.C488380Iyn;
import X.C488770IzQ;
import X.C489900J2z;
import X.C490060J3p;
import X.C490470J5e;
import X.C491240J8d;
import X.C491450J8y;
import X.C491620J9p;
import X.C496360JRv;
import X.C497450JWa;
import X.C497660JWv;
import X.InterfaceC478490Iiq;
import X.InterfaceC486890IwO;
import X.InterfaceC488460Iyv;
import X.InterfaceC494520JKt;
import X.InterfaceC496340JRt;
import X.RunnableC483260IqX;
import Y.ADListenerS702S0100000_11;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.display.VirtualDisplay;
import android.media.ImageWriter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareDialogCallback;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.byted.mgl.minigame.merge.interaction.InteractionGameLaunchScheduler;
import com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlViewManager;
import com.bytedance.bdp.app.interactgame.biz.control.dialog.CertificateGuideDialog;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.AntiAddictionUseCase;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.CertificateUseCase;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.InteractIndependentStartUseCase;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractPerformanceService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.InteractJsRuntimeService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.TMPRuntime;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchAppServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.monitor.GameInfoTask;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl;
import com.bytedance.bdp.app.miniapp.anniex.runtime.TMALynxBackgroundRuntime;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.bdpservice.assets.BdpAssetsService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.app.miniapp.business.security.Status;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySDKLazyLoadAB;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySdkDao;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.launchcache.SilenceUpdateManager;
import com.bytedance.bdp.app.miniapp.launchcache.SilenceUpdateManager$getUpdateForSdkLaunchTask$1$1;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao$getExtraJson$1$1;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao$getMetaUpdateTime$1;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgReader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.MiniAppPkgSourcesImpl;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.pkg.preload.MiniAppPreloadManager;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.app.miniapp.se.account.AuthDenyError;
import com.bytedance.bdp.app.miniapp.se.account.NameOrCodeEmptyError;
import com.bytedance.bdp.app.miniapp.se.account.NetworkError;
import com.bytedance.bdp.app.miniapp.se.account.PrivacyAuthDenyError;
import com.bytedance.bdp.app.miniapp.se.account.PrivacyScopeBeyondError;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.account.GetIdentityInfoApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.innerability.IndustryUniversalCallApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.live.LiveMountApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.follow.ApiCheckFollowStateHandler;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl;
import com.bytedance.bdp.app.miniapp.se.follow.FollowServiceImpl;
import com.bytedance.bdp.app.miniapp.se.live.BdpLiveMountService;
import com.bytedance.bdp.app.miniapp.se.permission.JointAuthorizeServiceImpl;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.app.miniapp.se.video.publish.VideoPublishRequester;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.event.BdpAppEventReportRules;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.FoldEvent;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.chain.MultiChain;
import com.bytedance.bdp.appbase.chain.MultiOptional2;
import com.bytedance.bdp.appbase.chain.MultiOptional3;
import com.bytedance.bdp.appbase.chain.MultiOptional4;
import com.bytedance.bdp.appbase.chain.MultiOptional4$appendJoin$1;
import com.bytedance.bdp.appbase.chain.MultiOptional5;
import com.bytedance.bdp.appbase.chain.MultiOptional6;
import com.bytedance.bdp.appbase.chain.MultiResult;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.change.BreakingChangeService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.bdp.appbase.settings.BdpSdkSettingsOptV1AB;
import com.bytedance.bdp.appbase.strategy.StrategyEventHelper;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.cpapi.impl.handler.favorite.AddToFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.GetFavoritesListApiHandler;
import com.bytedance.bdp.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaParams;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsUserInfoRequester;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.UnityGameActivity;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.directplay.UnityGameActivityProxyHelper;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.MicroGameReportDataCreator;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCIGGameDataCollect;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCNativeGameDataCollect;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCWebGLGameDataCollect;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.ScGameReportDataCreator;
import com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformLoginListener;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.LoginPlatformResult;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAddToFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetFavoritesListApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRemoveFromFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSortFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.asyncupdate.ApplyUpdateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.RemoveFromFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.SortFavoritesApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.gameclub.GetGameClubDataApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiGetCloudStorageByRelationHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiGetUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiRemoveUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.opendata.ApiSetUserCloudStorageHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.revisit.ShowRevisitGuideApiHandler;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.AbsFansGroupRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.CleanShareModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.CleanShareParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.DefaultShareInfoParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetCollectListModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetUserCloudStorageByRelationModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetUserCloudStorageModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RequestCompleteSpringFestivalTaskParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.ShareMessageParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.StateModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UploadImageForShareParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserIdRequesterModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoParams;
import com.bytedance.minigame.mix.UnityMixService;
import com.bytedance.minigame.nativegame.UnityNativeGameAbility;
import com.bytedance.minigame.nativegame.pipeline.AbsStarkPipeline;
import com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager;
import com.bytedance.minigame.preload.UnityGamePackageRefresher;
import com.bytedance.minigame.preload.UnityGamePreloadTask;
import com.bytedance.minigame.stark.container.StarkInitializer;
import com.bytedance.minigame.webglgame.UnityWebGlGameAbility;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.config.StarkWebGLConfig;
import com.bytedance.minigame.webglgame.debug.StarkDebugUtil;
import com.bytedance.minigame.webglgame.debug.StarkWebGLLocalDebug;
import com.bytedance.minigame.webglgame.event.UnityWebGLErrorEvent;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLPreLauncher;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResComm;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.bytedance.minigame.webglgame.loader.StarkLoader;
import com.bytedance.minigame.webglgame.model.StarkWebGLFileInfo;
import com.bytedance.minigame.webglgame.model.StarkWebGLPackage;
import com.bytedance.minigame.webglgame.settings.StarkWebGLSettings;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.base.service.io.ISonicResolver;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.unicorn.V8Serializer;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.base.MiniGamePreloadAB;
import com.minigame.merge.miniapp.base.storage.transfer.MiniGameStorageTransferManager;
import com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl;
import com.minigame.merge.miniapp.business.launch.LaunchAppServiceImpl;
import com.minigame.merge.miniapp.business.opendata.OpenDataServiceImpl;
import com.minigame.merge.miniapp.business.rank.RankListRequester;
import com.minigame.merge.miniapp.business.revisit.RevisitServiceImpl;
import com.minigame.merge.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.exit.popup.NoticeTaskExitInterceptor;
import com.minigame.merge.miniapp.fansgroup.FansGroupServiceImpl;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper;
import com.minigame.merge.miniapp.feedwidget.AwemeFeedWidgetServiceImpl;
import com.minigame.merge.miniapp.game.cloudgame.MiniGameCloudAbilityV2;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.jsbridge.GameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.MiniGameJsRuntimeService;
import com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache$preloadAppJsc$2;
import com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.core.LiveCastStatus;
import com.minigame.merge.miniapp.livecast.core.caster.GameEnginePushStreamCaster;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.livecast.core.caster.WindowCaptureCaster;
import com.minigame.merge.miniapp.livecast.core.reader.GameEngineFrameReader;
import com.minigame.merge.miniapp.livecast.core.reader.WindowCaptureFrameReader;
import com.minigame.merge.miniapp.manager.UserInfoRequester;
import com.minigame.merge.miniapp.mix.IUnityMixService;
import com.minigame.merge.miniapp.mix.MixEngineService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.revisit.RevisitGuideDialog;
import com.minigame.merge.miniapp.titlemenu.DiamondPaySettingRequester;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.minigame.merge.miniapp.util.UserIdRequester;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.XGroundMediaDownloadListener;
import com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.AppPkgPreloadHandler;
import com.tt.miniapp.IJsRuntimeDebugger;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.base.storage.StorageEventHelper;
import com.tt.miniapp.component.nativeview.webview.WebViewAuthProcess;
import com.tt.miniapp.encrypt.GetUserCryptoKeyApiHandler;
import com.tt.miniapp.event.CommonEventHelper;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.jsbridge.DataBuffer;
import com.tt.miniapp.jsbridge.EnumJsType;
import com.tt.miniapp.jsbridge.JsFileFromInfo;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService$sendOnAppRoute$7$2$2$1;
import com.tt.miniapp.jsbridge.MiniAppJsRuntimeService;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.livecast.core.AbsMiniAppLiveCaster;
import com.tt.miniapp.livecast.core.MediaProjectorLiveCaster;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.livecast.core.WindowCaptureCaster;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.net.preconnect.TTRequestPreConnect;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.beforeunload.CustomContentDialog;
import com.tt.miniapp.permission.PermissionSettingActivity;
import com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1;
import com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1;
import com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper$requestUploadUser$listenerWrapper$1;
import com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2;
import com.tt.miniapp.preload.PreloadInfoRecorder;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.BindProcessInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.report.pagetimeline.JsLoadStatus;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.settings.unisus.UnisusAppSettings;
import com.tt.miniapp.settings.unisus.UnisusMiniGameSettings;
import com.tt.miniapp.share.ScreenShotShareManager;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.titlemenu.item.ExitXPluginDebugMenuItem;
import com.tt.miniapp.titlemenu.view.contact.ContactShareLayout;
import com.tt.miniapp.tmatest.TmaTestActivity;
import com.tt.miniapp.trade.MicroAppCommentOverviewModel;
import com.tt.miniapp.trade.TradeEvaluationContextService;
import com.tt.miniapp.trade.TradeEvaluationRequestKt;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapp.view.webcore.WebViewWarmUpHelper;
import com.tt.miniapp.webbridge.sync.LoadScriptAsyncHandler;
import com.tt.miniapphost.ad.banner.pangle.PangleRitIdRequester;
import com.tt.miniapphost.ad.splash.BdpSplashAdService;
import com.tt.miniapphost.ad.splash.SplashAdHelper;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ALambdaS948S0100000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(C473820IbJ c473820IbJ, int i) {
        super(2);
        this.$t = i;
        this.l0 = c473820IbJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(C476430IfW c476430IfW, int i) {
        super(2);
        this.$t = i;
        this.l0 = c476430IfW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(AbstractC478080IiB abstractC478080IiB, AbstractC478080IiB<Object> abstractC478080IiB2) {
        super(2);
        this.$t = abstractC478080IiB2;
        this.l0 = abstractC478080IiB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InterfaceC478490Iiq interfaceC478490Iiq, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC478490Iiq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(C479080Ijn c479080Ijn, int i) {
        super(2);
        this.$t = i;
        this.l0 = c479080Ijn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(C484670Iso c484670Iso, int i) {
        super(2);
        this.$t = i;
        this.l0 = c484670Iso;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InterfaceC486890IwO interfaceC486890IwO, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC486890IwO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(C491240J8d c491240J8d, int i) {
        super(2);
        this.$t = i;
        this.l0 = c491240J8d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(C491620J9p c491620J9p, int i) {
        super(2);
        this.$t = i;
        this.l0 = c491620J9p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(C0JDC c0jdc, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0jdc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InterfaceC494520JKt interfaceC494520JKt, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC494520JKt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(Application application, int i) {
        super(2);
        this.$t = i;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(Bitmap bitmap, int i) {
        super(2);
        this.$t = i;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(WebView webView, int i) {
        super(2);
        this.$t = i;
        this.l0 = webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractionGameLaunchScheduler interactionGameLaunchScheduler, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactionGameLaunchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(TMIRuntime tMIRuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = tMIRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractControlServiceImpl interactControlServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactControlServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(AntiAddictionUseCase antiAddictionUseCase, int i) {
        super(2);
        this.$t = i;
        this.l0 = antiAddictionUseCase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(CertificateUseCase certificateUseCase, int i) {
        super(2);
        this.$t = i;
        this.l0 = certificateUseCase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractIndependentStartUseCase.LoginCallback loginCallback, int i) {
        super(2);
        this.$t = i;
        this.l0 = loginCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractIndependentStartUseCase interactIndependentStartUseCase, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactIndependentStartUseCase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GameJsCoreService gameJsCoreService, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameJsCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractJsRuntimeService interactJsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactJsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractLaunchAppServiceImpl interactLaunchAppServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactLaunchAppServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactLaunchSchedulerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractGameView interactGameView, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactGameView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractViewService interactViewService, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactViewService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SonicRenderServiceImpl sonicRenderServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = sonicRenderServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InnerInteractAppView innerInteractAppView, int i) {
        super(2);
        this.$t = i;
        this.l0 = innerInteractAppView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(InteractPkgSourceImpl interactPkgSourceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactPkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(TMALynxBackgroundRuntime tMALynxBackgroundRuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = tMALynxBackgroundRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(AppLaunchScheduler appLaunchScheduler, int i) {
        super(2);
        this.$t = i;
        this.l0 = appLaunchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(AbsPkgSource absPkgSource, int i) {
        super(2);
        this.$t = i;
        this.l0 = absPkgSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PkgReader pkgReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = pkgReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PluginFileDao pluginFileDao, int i) {
        super(2);
        this.$t = i;
        this.l0 = pluginFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PreloadTask preloadTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = preloadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UserInfoManager userInfoManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = userInfoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GetIdentityInfoApiHandler getIdentityInfoApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = getIdentityInfoApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(IndustryUniversalCallApiHandler industryUniversalCallApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = industryUniversalCallApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(LiveMountApiHandler liveMountApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveMountApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ApiCheckFollowStateHandler apiCheckFollowStateHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = apiCheckFollowStateHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(FavoriteServiceImpl favoriteServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = favoriteServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(FollowServiceImpl followServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = followServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(JointAuthorizeServiceImpl jointAuthorizeServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = jointAuthorizeServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SensitiveServiceImpl sensitiveServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = sensitiveServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ShareRequester shareRequester, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(VideoPublishRequester videoPublishRequester, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoPublishRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(AbsentValue absentValue, AbsentValue<String> absentValue2) {
        super(2);
        this.$t = absentValue2;
        this.l0 = absentValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(Accumulate accumulate, Accumulate<C> accumulate2) {
        super(2);
        this.$t = accumulate2;
        this.l0 = accumulate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(Chain chain, Chain<Throwable> chain2) {
        super(2);
        this.$t = chain2;
        this.l0 = chain;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(ICnCall iCnCall, ICnCall<R, List<N>> iCnCall2) {
        super(2);
        this.$t = iCnCall2;
        this.l0 = iCnCall;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(IJoinCall iJoinCall, IJoinCall<R, N> iJoinCall2) {
        super(2);
        this.$t = iJoinCall2;
        this.l0 = iJoinCall;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(MultiOptional2 multiOptional2, MultiOptional2<T, N1, N2> multiOptional22) {
        super(2);
        this.$t = multiOptional22;
        this.l0 = multiOptional2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(MultiOptional3 multiOptional3, MultiOptional3<T, N1, N2, N3> multiOptional32) {
        super(2);
        this.$t = multiOptional32;
        this.l0 = multiOptional3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(MultiOptional4 multiOptional4, MultiOptional4<T, N1, N2, N3, N4> multiOptional42) {
        super(2);
        this.$t = multiOptional42;
        this.l0 = multiOptional4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(MultiOptional5 multiOptional5, MultiOptional5<T, N1, N2, N3, N4, N5> multiOptional52) {
        super(2);
        this.$t = multiOptional52;
        this.l0 = multiOptional5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(MultiOptional6 multiOptional6, MultiOptional6<T, N1, N2, N3, N4, N5, N6> multiOptional62) {
        super(2);
        this.$t = multiOptional62;
        this.l0 = multiOptional6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(ExtendOperateListener extendOperateListener, ExtendOperateListener<OpenSchemaError> extendOperateListener2) {
        super(2);
        this.$t = extendOperateListener2;
        this.l0 = extendOperateListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(SimpleDataFetchListener simpleDataFetchListener, SimpleDataFetchListener<C0J6U> simpleDataFetchListener2) {
        super(2);
        this.$t = simpleDataFetchListener2;
        this.l0 = simpleDataFetchListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ResultCallback resultCallback, int i) {
        super(2);
        this.$t = i;
        this.l0 = resultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(BdpResultListener bdpResultListener, BdpResultListener<Bundle> bdpResultListener2) {
        super(2);
        this.$t = bdpResultListener2;
        this.l0 = bdpResultListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(BdpStartUpParam bdpStartUpParam, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpStartUpParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(BdpAppPreloadListener bdpAppPreloadListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppPreloadListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(IpcBaseCallback ipcBaseCallback, IpcBaseCallback<String> ipcBaseCallback2) {
        super(2);
        this.$t = ipcBaseCallback2;
        this.l0 = ipcBaseCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(AddToFavoritesApiHandler addToFavoritesApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = addToFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(AddToUserFavoritesApiHandler addToUserFavoritesApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = addToUserFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GetFavoritesListApiHandler getFavoritesListApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = getFavoritesListApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ShowFavoriteGuideApiHandler showFavoriteGuideApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = showFavoriteGuideApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityGameActivity unityGameActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityGameActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ScGamePkgSourceImpl scGamePkgSourceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = scGamePkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityGameActivityProxyHelper unityGameActivityProxyHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityGameActivityProxyHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MicroGameReportDataCreator microGameReportDataCreator, int i) {
        super(2);
        this.$t = i;
        this.l0 = microGameReportDataCreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SCIGGameDataCollect sCIGGameDataCollect, int i) {
        super(2);
        this.$t = i;
        this.l0 = sCIGGameDataCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SCNativeGameDataCollect sCNativeGameDataCollect, int i) {
        super(2);
        this.$t = i;
        this.l0 = sCNativeGameDataCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SCWebGLGameDataCollect sCWebGLGameDataCollect, int i) {
        super(2);
        this.$t = i;
        this.l0 = sCWebGLGameDataCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ScGameReportDataCreator scGameReportDataCreator, int i) {
        super(2);
        this.$t = i;
        this.l0 = scGameReportDataCreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GLiveGuideQuitHelper gLiveGuideQuitHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = gLiveGuideQuitHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(RouterService routerService, int i) {
        super(2);
        this.$t = i;
        this.l0 = routerService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PlatformLoginListener platformLoginListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = platformLoginListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ApplyUpdateApiHandler applyUpdateApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = applyUpdateApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler addToFavoritesApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = addToFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler addToUserFavoritesApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = addToUserFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler getFavoritesListApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = getFavoritesListApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = removeFromFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SortFavoritesApiHandler sortFavoritesApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = sortFavoritesApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GetGameClubDataApiHandler getGameClubDataApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = getGameClubDataApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ApiGetCloudStorageByRelationHandler apiGetCloudStorageByRelationHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = apiGetCloudStorageByRelationHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ApiGetUserCloudStorageHandler apiGetUserCloudStorageHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = apiGetUserCloudStorageHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ApiRemoveUserCloudStorageHandler apiRemoveUserCloudStorageHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = apiRemoveUserCloudStorageHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ApiSetUserCloudStorageHandler apiSetUserCloudStorageHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = apiSetUserCloudStorageHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ShowRevisitGuideApiHandler showRevisitGuideApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = showRevisitGuideApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityMixService unityMixService, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityMixService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityNativeGameAbility unityNativeGameAbility, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityNativeGameAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityNativeAssertManager unityNativeAssertManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityNativeAssertManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityGamePreloadTask unityGamePreloadTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityGamePreloadTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityWebGlGameAbility unityWebGlGameAbility, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityWebGlGameAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityGameWebGLLauncher unityGameWebGLLauncher, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityGameWebGLLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityGameWebGLPreLauncher unityGameWebGLPreLauncher, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityGameWebGLPreLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher, int i) {
        super(2);
        this.$t = i;
        this.l0 = unityGameWebGLPrePackageLoadLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ISonicResolver iSonicResolver, int i) {
        super(2);
        this.$t = i;
        this.l0 = iSonicResolver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UNBridgeContext uNBridgeContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = uNBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(BaseBundleModel baseBundleModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseBundleModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl favoriteServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = favoriteServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GameGiftNewServiceImpl gameGiftNewServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameGiftNewServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(LaunchAppServiceImpl launchAppServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = launchAppServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(OpenDataServiceImpl openDataServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = openDataServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(RankListRequester rankListRequester, int i) {
        super(2);
        this.$t = i;
        this.l0 = rankListRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(RevisitServiceImpl revisitServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = revisitServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppAppRouterServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = subscribeFeedServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(NoticeTaskExitInterceptor noticeTaskExitInterceptor, int i) {
        super(2);
        this.$t = i;
        this.l0 = noticeTaskExitInterceptor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(FansGroupServiceImpl fansGroupServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = fansGroupServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(FeedBackRedDotTipsHelper feedBackRedDotTipsHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedBackRedDotTipsHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(AwemeFeedWidgetServiceImpl awemeFeedWidgetServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = awemeFeedWidgetServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.minigame.merge.miniapp.follow.FollowServiceImpl followServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = followServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniGameCloudAbilityV2 miniGameCloudAbilityV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniGameCloudAbilityV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MGDataManager mGDataManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = mGDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(JscCoreService jscCoreService, int i) {
        super(2);
        this.$t = i;
        this.l0 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniGameJsRuntimeService miniGameJsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniGameJsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(TMGRuntime tMGRuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniGameLaunchScheduler miniGameLaunchScheduler, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniGameLaunchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniGameLiveCastWrapper miniGameLiveCastWrapper, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniGameLiveCastWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(WindowCaptureCaster windowCaptureCaster, int i) {
        super(2);
        this.$t = i;
        this.l0 = windowCaptureCaster;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GameEngineFrameReader gameEngineFrameReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameEngineFrameReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(WindowCaptureFrameReader windowCaptureFrameReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = windowCaptureFrameReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.minigame.merge.miniapp.manager.UserInfoManager userInfoManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = userInfoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UserInfoRequester userInfoRequester, int i) {
        super(2);
        this.$t = i;
        this.l0 = userInfoRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester shareRequester, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PkgSources pkgSources, int i) {
        super(2);
        this.$t = i;
        this.l0 = pkgSources;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(DiamondPaySettingRequester diamondPaySettingRequester, int i) {
        super(2);
        this.$t = i;
        this.l0 = diamondPaySettingRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UserIdRequester userIdRequester, int i) {
        super(2);
        this.$t = i;
        this.l0 = userIdRequester;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ShareInfoModel shareInfoModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(XGroundMediaDownloadListener xGroundMediaDownloadListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = xGroundMediaDownloadListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(FeedPlayablePresenter feedPlayablePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedPlayablePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PluginManager.PluginEntry pluginEntry, int i) {
        super(2);
        this.$t = i;
        this.l0 = pluginEntry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniAppContext miniAppContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.tt.miniapp.business.launch.LaunchAppServiceImpl launchAppServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = launchAppServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppAppRouterServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(WebViewAuthProcess webViewAuthProcess, int i) {
        super(2);
        this.$t = i;
        this.l0 = webViewAuthProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GetUserCryptoKeyApiHandler getUserCryptoKeyApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = getUserCryptoKeyApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(DebugWebViewControl debugWebViewControl, int i) {
        super(2);
        this.$t = i;
        this.l0 = debugWebViewControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(JsFileFromInfo jsFileFromInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = jsFileFromInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(JsRuntime jsRuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = jsRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(JsRuntimeService jsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l0 = jsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.tt.miniapp.jsbridge.JscCoreService jscCoreService, int i) {
        super(2);
        this.$t = i;
        this.l0 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniAppJsRuntimeService miniAppJsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppJsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(TMARuntime tMARuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = tMARuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(JsWorker jsWorker, int i) {
        super(2);
        this.$t = i;
        this.l0 = jsWorker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PreLaunchJsStatus preLaunchJsStatus, int i) {
        super(2);
        this.$t = i;
        this.l0 = preLaunchJsStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MediaProjectorLiveCaster mediaProjectorLiveCaster, int i) {
        super(2);
        this.$t = i;
        this.l0 = mediaProjectorLiveCaster;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppLiveCastWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster, int i) {
        super(2);
        this.$t = i;
        this.l0 = windowCaptureCaster;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(CustomerProcessFrameReader customerProcessFrameReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = customerProcessFrameReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(CustomContentDialog customContentDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = customContentDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PermissionSettingActivity permissionSettingActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = permissionSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MicroApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1 microApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1, int i) {
        super(2);
        this.$t = i;
        this.l0 = microApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1 microApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1, int i) {
        super(2);
        this.$t = i;
        this.l0 = microApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(MicroApkApiHelper$requestUploadUser$listenerWrapper$1 microApkApiHelper$requestUploadUser$listenerWrapper$1, int i) {
        super(2);
        this.$t = i;
        this.l0 = microApkApiHelper$requestUploadUser$listenerWrapper$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PhoneNumberAuthViewV2 phoneNumberAuthViewV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = phoneNumberAuthViewV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ProcessMonitor processMonitor, int i) {
        super(2);
        this.$t = i;
        this.l0 = processMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(RouteIdData routeIdData, int i) {
        super(2);
        this.$t = i;
        this.l0 = routeIdData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnisusAppSettings unisusAppSettings, int i) {
        super(2);
        this.$t = i;
        this.l0 = unisusAppSettings;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(UnisusMiniGameSettings unisusMiniGameSettings, int i) {
        super(2);
        this.$t = i;
        this.l0 = unisusMiniGameSettings;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SignatureContextService signatureContextService, int i) {
        super(2);
        this.$t = i;
        this.l0 = signatureContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ExitXPluginDebugMenuItem exitXPluginDebugMenuItem, int i) {
        super(2);
        this.$t = i;
        this.l0 = exitXPluginDebugMenuItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(BlankViewUtil.DetectResult detectResult, int i) {
        super(2);
        this.$t = i;
        this.l0 = detectResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(BlankViewUtil.DetectorConfig detectorConfig, int i) {
        super(2);
        this.$t = i;
        this.l0 = detectorConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(NativeNestWebViewLoadBase nativeNestWebViewLoadBase, int i) {
        super(2);
        this.$t = i;
        this.l0 = nativeNestWebViewLoadBase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(NestWebView nestWebView, int i) {
        super(2);
        this.$t = i;
        this.l0 = nestWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(WebJsFileResult webJsFileResult, int i) {
        super(2);
        this.$t = i;
        this.l0 = webJsFileResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(LoadScriptAsyncHandler loadScriptAsyncHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = loadScriptAsyncHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(PangleRitIdRequester.PangleRitIdCallback pangleRitIdCallback, int i) {
        super(2);
        this.$t = i;
        this.l0 = pangleRitIdCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(com.tt.option.share.ShareInfoModel shareInfoModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(Object obj, N n) {
        super(2);
        this.$t = n;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(Runnable runnable, int i) {
        super(2);
        this.$t = i;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(Throwable th, int i) {
        super(2);
        this.$t = i;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(ArrayList arrayList, ArrayList<String> arrayList2) {
        super(2);
        this.$t = arrayList2;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(List list, List<? extends PkgReader> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(Map map, Map<String, Object> map2) {
        super(2);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(Function0 function0, Function0<Chain<Throwable>> function02) {
        super(2);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(Function1 function1, Function1<? super Flow, ? extends N> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(Function2 function2, Function2<? super Flow, ? super M, ? extends R> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS948S0100000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<MiniAppFileDao> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    public static void com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$stopLiveCast$1$2_735212036_android_hardware_display_VirtualDisplay_release$1(VirtualDisplay virtualDisplay) {
        if (HeliosOptimize.shouldSkip(102103, virtualDisplay)) {
            virtualDisplay.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102103, virtualDisplay, objArr)) {
            virtualDisplay.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(735212036);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102103, "android/hardware/display/VirtualDisplay", BuildConfig.BUILD_TYPE, virtualDisplay, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        virtualDisplay.release();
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
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            case 113:
                return invoke$113(this, obj, obj2);
            case 114:
                return invoke$114(this, obj, obj2);
            case 115:
                return invoke$115(this, obj, obj2);
            case 116:
                return invoke$116(this, obj, obj2);
            case 117:
                return invoke$117(this, obj, obj2);
            case 118:
                return invoke$118(this, obj, obj2);
            case 119:
                return invoke$119(this, obj, obj2);
            case 120:
                return invoke$120(this, obj, obj2);
            case com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj, obj2);
            case 122:
                return invoke$122(this, obj, obj2);
            case 123:
                return invoke$123(this, obj, obj2);
            case 124:
                return invoke$124(this, obj, obj2);
            case 125:
                return invoke$125(this, obj, obj2);
            case 126:
                return invoke$126(this, obj, obj2);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj, obj2);
            case 128:
                return invoke$128(this, obj, obj2);
            case 129:
                return invoke$129(this, obj, obj2);
            case 130:
                return invoke$130(this, obj, obj2);
            case 131:
                return invoke$131(this, obj, obj2);
            case 132:
                return invoke$132(this, obj, obj2);
            case 133:
                return invoke$133(this, obj, obj2);
            case 134:
                return invoke$134(this, obj, obj2);
            case 135:
                return invoke$135(this, obj, obj2);
            case 136:
                return invoke$136(this, obj, obj2);
            case 137:
                return invoke$137(this, obj, obj2);
            case 138:
                return invoke$138(this, obj, obj2);
            case 139:
                return invoke$139(this, obj, obj2);
            case 140:
                return invoke$140(this, obj, obj2);
            case 141:
                return invoke$141(this, obj, obj2);
            case 142:
                return invoke$142(this, obj, obj2);
            case 143:
                return invoke$143(this, obj, obj2);
            case 144:
                return invoke$144(this, obj, obj2);
            case 145:
                return invoke$145(this, obj, obj2);
            case 146:
                return invoke$146(this, obj, obj2);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj, obj2);
            case 148:
                return invoke$148(this, obj, obj2);
            case 149:
                return invoke$149(this, obj, obj2);
            case 150:
                return invoke$150(this, obj, obj2);
            case 151:
                return invoke$151(this, obj, obj2);
            case 152:
                return invoke$152(this, obj, obj2);
            case 153:
                return invoke$153(this, obj, obj2);
            case 154:
                return invoke$154(this, obj, obj2);
            case 155:
                return invoke$155(this, obj, obj2);
            case 156:
                return invoke$156(this, obj, obj2);
            case 157:
                return invoke$157(this, obj, obj2);
            case 158:
                return invoke$158(this, obj, obj2);
            case 159:
                return invoke$159(this, obj, obj2);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj, obj2);
            case 161:
                return invoke$161(this, obj, obj2);
            case 162:
                return invoke$162(this, obj, obj2);
            case 163:
                return invoke$163(this, obj, obj2);
            case 164:
                return invoke$164(this, obj, obj2);
            case 165:
                return invoke$165(this, obj, obj2);
            case 166:
                return invoke$166(this, obj, obj2);
            case 167:
                return invoke$167(this, obj, obj2);
            case 168:
                return invoke$168(this, obj, obj2);
            case 169:
                return invoke$169(this, obj, obj2);
            case 170:
                return invoke$170(this, obj, obj2);
            case 171:
                return invoke$171(this, obj, obj2);
            case 172:
                return invoke$172(this, obj, obj2);
            case 173:
                return invoke$173(this, obj, obj2);
            case 174:
                return invoke$174(this, obj, obj2);
            case 175:
                return invoke$175(this, obj, obj2);
            case 176:
                return invoke$176(this, obj, obj2);
            case 177:
                return invoke$177(this, obj, obj2);
            case 178:
                return invoke$178(this, obj, obj2);
            case 179:
                return invoke$179(this, obj, obj2);
            case 180:
                return invoke$180(this, obj, obj2);
            case 181:
                return invoke$181(this, obj, obj2);
            case 182:
                return invoke$182(this, obj, obj2);
            case 183:
                return invoke$183(this, obj, obj2);
            case 184:
                return invoke$184(this, obj, obj2);
            case 185:
                return invoke$185(this, obj, obj2);
            case 186:
                return invoke$186(this, obj, obj2);
            case 187:
                return invoke$187(this, obj, obj2);
            case 188:
                return invoke$188(this, obj, obj2);
            case 189:
                return invoke$189(this, obj, obj2);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj, obj2);
            case 191:
                return invoke$191(this, obj, obj2);
            case 192:
                return invoke$192(this, obj, obj2);
            case 193:
                return invoke$193(this, obj, obj2);
            case 194:
                return invoke$194(this, obj, obj2);
            case 195:
                return invoke$195(this, obj, obj2);
            case 196:
                return invoke$196(this, obj, obj2);
            case 197:
                return invoke$197(this, obj, obj2);
            case 198:
                return invoke$198(this, obj, obj2);
            case 199:
                return invoke$199(this, obj, obj2);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj, obj2);
            case 201:
                return invoke$201(this, obj, obj2);
            case 202:
                return invoke$202(this, obj, obj2);
            case 203:
                return invoke$203(this, obj, obj2);
            case 204:
                return invoke$204(this, obj, obj2);
            case 205:
                return invoke$205(this, obj, obj2);
            case 206:
                return invoke$206(this, obj, obj2);
            case 207:
                return invoke$207(this, obj, obj2);
            case 208:
                return invoke$208(this, obj, obj2);
            case 209:
                return invoke$209(this, obj, obj2);
            case 210:
                return invoke$210(this, obj, obj2);
            case 211:
                return invoke$211(this, obj, obj2);
            case 212:
                return invoke$212(this, obj, obj2);
            case 213:
                return invoke$213(this, obj, obj2);
            case 214:
                return invoke$214(this, obj, obj2);
            case 215:
                return invoke$215(this, obj, obj2);
            case 216:
                return invoke$216(this, obj, obj2);
            case 217:
                return invoke$217(this, obj, obj2);
            case 218:
                return invoke$218(this, obj, obj2);
            case 219:
                return invoke$219(this, obj, obj2);
            case 220:
                return invoke$220(this, obj, obj2);
            case 221:
                return invoke$221(this, obj, obj2);
            case 222:
                return invoke$222(this, obj, obj2);
            case 223:
                return invoke$223(this, obj, obj2);
            case 224:
                return invoke$224(this, obj, obj2);
            case 225:
                return invoke$225(this, obj, obj2);
            case 226:
                return invoke$226(this, obj, obj2);
            case 227:
                return invoke$227(this, obj, obj2);
            case 228:
                return invoke$228(this, obj, obj2);
            case 229:
                return invoke$229(this, obj, obj2);
            case 230:
                return invoke$230(this, obj, obj2);
            case 231:
                return invoke$231(this, obj, obj2);
            case 232:
                return invoke$232(this, obj, obj2);
            case 233:
                return invoke$233(this, obj, obj2);
            case 234:
                return invoke$234(this, obj, obj2);
            case 235:
                return invoke$235(this, obj, obj2);
            case 236:
                return invoke$236(this, obj, obj2);
            case 237:
                return invoke$237(this, obj, obj2);
            case 238:
                return invoke$238(this, obj, obj2);
            case 239:
                return invoke$239(this, obj, obj2);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj, obj2);
            case 241:
                return invoke$241(this, obj, obj2);
            case 242:
                return invoke$242(this, obj, obj2);
            case 243:
                return invoke$243(this, obj, obj2);
            case 244:
                return invoke$244(this, obj, obj2);
            case 245:
                return invoke$245(this, obj, obj2);
            case 246:
                return invoke$246(this, obj, obj2);
            case 247:
                return invoke$247(this, obj, obj2);
            case 248:
                return invoke$248(this, obj, obj2);
            case 249:
                return invoke$249(this, obj, obj2);
            case 250:
                return invoke$250(this, obj, obj2);
            case 251:
                return invoke$251(this, obj, obj2);
            case 252:
                return invoke$252(this, obj, obj2);
            case 253:
                return invoke$253(this, obj, obj2);
            case 254:
                return invoke$254(this, obj, obj2);
            case 255:
                return invoke$255(this, obj, obj2);
            case 256:
                return invoke$256(this, obj, obj2);
            case 257:
                return invoke$257(this, obj, obj2);
            case 258:
                return invoke$258(this, obj, obj2);
            case 259:
                return invoke$259(this, obj, obj2);
            case 260:
                return invoke$260(this, obj, obj2);
            case 261:
                return invoke$261(this, obj, obj2);
            case 262:
                return invoke$262(this, obj, obj2);
            case 263:
                return invoke$263(this, obj, obj2);
            case 264:
                return invoke$264(this, obj, obj2);
            case 265:
                return invoke$265(this, obj, obj2);
            case 266:
                return invoke$266(this, obj, obj2);
            case 267:
                return invoke$267(this, obj, obj2);
            case 268:
                return invoke$268(this, obj, obj2);
            case 269:
                return invoke$269(this, obj, obj2);
            case 270:
                return invoke$270(this, obj, obj2);
            case 271:
                return invoke$271(this, obj, obj2);
            case 272:
                return invoke$272(this, obj, obj2);
            case 273:
                return invoke$273(this, obj, obj2);
            case 274:
                return invoke$274(this, obj, obj2);
            case 275:
                return invoke$275(this, obj, obj2);
            case 276:
                return invoke$276(this, obj, obj2);
            case 277:
                return invoke$277(this, obj, obj2);
            case 278:
                return invoke$278(this, obj, obj2);
            case 279:
                return invoke$279(this, obj, obj2);
            case 280:
                return invoke$280(this, obj, obj2);
            case 281:
                return invoke$281(this, obj, obj2);
            case 282:
                return invoke$282(this, obj, obj2);
            case 283:
                return invoke$283(this, obj, obj2);
            case 284:
                return invoke$284(this, obj, obj2);
            case 285:
                return invoke$285(this, obj, obj2);
            case 286:
                return invoke$286(this, obj, obj2);
            case 287:
                return invoke$287(this, obj, obj2);
            case 288:
                return invoke$288(this, obj, obj2);
            case 289:
                return invoke$289(this, obj, obj2);
            case 290:
                return invoke$290(this, obj, obj2);
            case 291:
                return invoke$291(this, obj, obj2);
            case 292:
                return invoke$292(this, obj, obj2);
            case 293:
                return invoke$293(this, obj, obj2);
            case 294:
                return invoke$294(this, obj, obj2);
            case 295:
                return invoke$295(this, obj, obj2);
            case 296:
                return invoke$296(this, obj, obj2);
            case 297:
                return invoke$297(this, obj, obj2);
            case 298:
                return invoke$298(this, obj, obj2);
            case 299:
                return invoke$299(this, obj, obj2);
            case 300:
                return invoke$300(this, obj, obj2);
            case 301:
                return invoke$301(this, obj, obj2);
            case 302:
                return invoke$302(this, obj, obj2);
            case 303:
                return invoke$303(this, obj, obj2);
            case 304:
                return invoke$304(this, obj, obj2);
            case 305:
                return invoke$305(this, obj, obj2);
            case 306:
                return invoke$306(this, obj, obj2);
            case 307:
                return invoke$307(this, obj, obj2);
            case 308:
                return invoke$308(this, obj, obj2);
            case 309:
                return invoke$309(this, obj, obj2);
            case 310:
                return invoke$310(this, obj, obj2);
            case 311:
                return invoke$311(this, obj, obj2);
            case 312:
                return invoke$312(this, obj, obj2);
            case 313:
                return invoke$313(this, obj, obj2);
            case 314:
                return invoke$314(this, obj, obj2);
            case 315:
                return invoke$315(this, obj, obj2);
            case 316:
                return invoke$316(this, obj, obj2);
            case 317:
                return invoke$317(this, obj, obj2);
            case 318:
                return invoke$318(this, obj, obj2);
            case 319:
                return invoke$319(this, obj, obj2);
            case 320:
                return invoke$320(this, obj, obj2);
            case 321:
                return invoke$321(this, obj, obj2);
            case 322:
                return invoke$322(this, obj, obj2);
            case 323:
                return invoke$323(this, obj, obj2);
            case 324:
                return invoke$324(this, obj, obj2);
            case 325:
                return invoke$325(this, obj, obj2);
            case 326:
                return invoke$326(this, obj, obj2);
            case 327:
                return invoke$327(this, obj, obj2);
            case 328:
                return invoke$328(this, obj, obj2);
            case 329:
                return invoke$329(this, obj, obj2);
            case 330:
                return invoke$330(this, obj, obj2);
            case 331:
                return invoke$331(this, obj, obj2);
            case 332:
                return invoke$332(this, obj, obj2);
            case 333:
                return invoke$333(this, obj, obj2);
            case 334:
                return invoke$334(this, obj, obj2);
            case 335:
                return invoke$335(this, obj, obj2);
            case 336:
                return invoke$336(this, obj, obj2);
            case 337:
                return invoke$337(this, obj, obj2);
            case 338:
                return invoke$338(this, obj, obj2);
            case 339:
                return invoke$339(this, obj, obj2);
            case 340:
                return invoke$340(this, obj, obj2);
            case 341:
                return invoke$341(this, obj, obj2);
            case 342:
                return invoke$342(this, obj, obj2);
            case 343:
                return invoke$343(this, obj, obj2);
            case 344:
                return invoke$344(this, obj, obj2);
            case 345:
                return invoke$345(this, obj, obj2);
            case 346:
                return invoke$346(this, obj, obj2);
            case 347:
                return invoke$347(this, obj, obj2);
            case 348:
                return invoke$348(this, obj, obj2);
            case 349:
                return invoke$349(this, obj, obj2);
            case 350:
                return invoke$350(this, obj, obj2);
            case 351:
                return invoke$351(this, obj, obj2);
            case 352:
                return invoke$352(this, obj, obj2);
            case 353:
                return invoke$353(this, obj, obj2);
            case 354:
                return invoke$354(this, obj, obj2);
            case 355:
                return invoke$355(this, obj, obj2);
            case 356:
                return invoke$356(this, obj, obj2);
            case 357:
                return invoke$357(this, obj, obj2);
            case 358:
                return invoke$358(this, obj, obj2);
            case 359:
                return invoke$359(this, obj, obj2);
            case 360:
                return invoke$360(this, obj, obj2);
            case 361:
                return invoke$361(this, obj, obj2);
            case 362:
                return invoke$362(this, obj, obj2);
            case 363:
                return invoke$363(this, obj, obj2);
            case 364:
                return invoke$364(this, obj, obj2);
            case 365:
                return invoke$365(this, obj, obj2);
            case 366:
                return invoke$366(this, obj, obj2);
            case 367:
                return invoke$367(this, obj, obj2);
            case 368:
                return invoke$368(this, obj, obj2);
            case 369:
                return invoke$369(this, obj, obj2);
            case 370:
                return invoke$370(this, obj, obj2);
            case 371:
                return invoke$371(this, obj, obj2);
            case 372:
                return invoke$372(this, obj, obj2);
            case 373:
                return invoke$373(this, obj, obj2);
            case 374:
                return invoke$374(this, obj, obj2);
            case 375:
                return invoke$375(this, obj, obj2);
            case 376:
                return invoke$376(this, obj, obj2);
            case 377:
                return invoke$377(this, obj, obj2);
            case 378:
                return invoke$378(this, obj, obj2);
            case 379:
                return invoke$379(this, obj, obj2);
            case 380:
                return invoke$380(this, obj, obj2);
            case 381:
                return invoke$381(this, obj, obj2);
            case 382:
                return invoke$382(this, obj, obj2);
            case 383:
                return invoke$383(this, obj, obj2);
            case 384:
                return invoke$384(this, obj, obj2);
            case 385:
                return invoke$385(this, obj, obj2);
            case 386:
                return invoke$386(this, obj, obj2);
            case 387:
                return invoke$387(this, obj, obj2);
            case 388:
                return invoke$388(this, obj, obj2);
            case 389:
                return invoke$389(this, obj, obj2);
            case 390:
                return invoke$390(this, obj, obj2);
            case 391:
                return invoke$391(this, obj, obj2);
            case 392:
                return invoke$392(this, obj, obj2);
            case 393:
                return invoke$393(this, obj, obj2);
            case 394:
                return invoke$394(this, obj, obj2);
            case 395:
                return invoke$395(this, obj, obj2);
            case 396:
                return invoke$396(this, obj, obj2);
            case 397:
                return invoke$397(this, obj, obj2);
            case 398:
                return invoke$398(this, obj, obj2);
            case 399:
                return invoke$399(this, obj, obj2);
            case 400:
                return invoke$400(this, obj, obj2);
            case 401:
                return invoke$401(this, obj, obj2);
            case 402:
                return invoke$402(this, obj, obj2);
            case 403:
                return invoke$403(this, obj, obj2);
            case 404:
                return invoke$404(this, obj, obj2);
            case 405:
                return invoke$405(this, obj, obj2);
            case 406:
                return invoke$406(this, obj, obj2);
            case 407:
                return invoke$407(this, obj, obj2);
            case 408:
                return invoke$408(this, obj, obj2);
            case 409:
                return invoke$409(this, obj, obj2);
            case 410:
                return invoke$410(this, obj, obj2);
            case 411:
                return invoke$411(this, obj, obj2);
            case 412:
                return invoke$412(this, obj, obj2);
            case 413:
                return invoke$413(this, obj, obj2);
            case 414:
                return invoke$414(this, obj, obj2);
            case 415:
                return invoke$415(this, obj, obj2);
            case 416:
                return invoke$416(this, obj, obj2);
            case 417:
                return invoke$417(this, obj, obj2);
            case 418:
                return invoke$418(this, obj, obj2);
            case 419:
                return invoke$419(this, obj, obj2);
            case 420:
                return invoke$420(this, obj, obj2);
            case 421:
                return invoke$421(this, obj, obj2);
            case 422:
                return invoke$422(this, obj, obj2);
            case 423:
                return invoke$423(this, obj, obj2);
            case 424:
                return invoke$424(this, obj, obj2);
            case 425:
                return invoke$425(this, obj, obj2);
            case 426:
                return invoke$426(this, obj, obj2);
            case 427:
                return invoke$427(this, obj, obj2);
            case 428:
                return invoke$428(this, obj, obj2);
            case 429:
                return invoke$429(this, obj, obj2);
            case 430:
                return invoke$430(this, obj, obj2);
            case 431:
                return invoke$431(this, obj, obj2);
            case 432:
                return invoke$432(this, obj, obj2);
            case 433:
                return invoke$433(this, obj, obj2);
            case 434:
                return invoke$434(this, obj, obj2);
            case 435:
                return invoke$435(this, obj, obj2);
            case 436:
                return invoke$436(this, obj, obj2);
            case 437:
                return invoke$437(this, obj, obj2);
            case 438:
                return invoke$438(this, obj, obj2);
            case 439:
                return invoke$439(this, obj, obj2);
            case 440:
                return invoke$440(this, obj, obj2);
            case 441:
                return invoke$441(this, obj, obj2);
            case 442:
                return invoke$442(this, obj, obj2);
            case 443:
                return invoke$443(this, obj, obj2);
            case 444:
                return invoke$444(this, obj, obj2);
            case 445:
                return invoke$445(this, obj, obj2);
            case 446:
                return invoke$446(this, obj, obj2);
            case 447:
                return invoke$447(this, obj, obj2);
            case 448:
                return invoke$448(this, obj, obj2);
            case 449:
                return invoke$449(this, obj, obj2);
            case 450:
                return invoke$450(this, obj, obj2);
            case 451:
                return invoke$451(this, obj, obj2);
            case 452:
                return invoke$452(this, obj, obj2);
            case 453:
                return invoke$453(this, obj, obj2);
            case 454:
                return invoke$454(this, obj, obj2);
            case 455:
                return invoke$455(this, obj, obj2);
            case 456:
                return invoke$456(this, obj, obj2);
            case 457:
                return invoke$457(this, obj, obj2);
            case 458:
                return invoke$458(this, obj, obj2);
            case 459:
                return invoke$459(this, obj, obj2);
            case 460:
                return invoke$460(this, obj, obj2);
            case 461:
                return invoke$461(this, obj, obj2);
            case 462:
                return invoke$462(this, obj, obj2);
            case 463:
                return invoke$463(this, obj, obj2);
            case 464:
                return invoke$464(this, obj, obj2);
            case 465:
                return invoke$465(this, obj, obj2);
            case 466:
                return invoke$466(this, obj, obj2);
            case 467:
                return invoke$467(this, obj, obj2);
            case 468:
                return invoke$468(this, obj, obj2);
            case 469:
                return invoke$469(this, obj, obj2);
            case 470:
                return invoke$470(this, obj, obj2);
            case 471:
                return invoke$471(this, obj, obj2);
            case 472:
                return invoke$472(this, obj, obj2);
            case 473:
                return invoke$473(this, obj, obj2);
            case 474:
                return invoke$474(this, obj, obj2);
            case 475:
                return invoke$475(this, obj, obj2);
            case 476:
                return invoke$476(this, obj, obj2);
            case 477:
                return invoke$477(this, obj, obj2);
            case 478:
                return invoke$478(this, obj, obj2);
            case 479:
                return invoke$479(this, obj, obj2);
            case 480:
                return invoke$480(this, obj, obj2);
            case 481:
                return invoke$481(this, obj, obj2);
            case 482:
                return invoke$482(this, obj, obj2);
            case 483:
                return invoke$483(this, obj, obj2);
            case 484:
                return invoke$484(this, obj, obj2);
            case 485:
                return invoke$485(this, obj, obj2);
            case 486:
                return invoke$486(this, obj, obj2);
            case 487:
                return invoke$487(this, obj, obj2);
            case 488:
                return invoke$488(this, obj, obj2);
            case 489:
                return invoke$489(this, obj, obj2);
            case 490:
                return invoke$490(this, obj, obj2);
            case 491:
                return invoke$491(this, obj, obj2);
            case 492:
                return invoke$492(this, obj, obj2);
            case 493:
                return invoke$493(this, obj, obj2);
            case 494:
                return invoke$494(this, obj, obj2);
            case 495:
                return invoke$495(this, obj, obj2);
            case 496:
                return invoke$496(this, obj, obj2);
            case 497:
                return invoke$497(this, obj, obj2);
            case 498:
                return invoke$498(this, obj, obj2);
            case 499:
                return invoke$499(this, obj, obj2);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this, obj, obj2);
            case 501:
                return invoke$501(this, obj, obj2);
            case 502:
                return invoke$502(this, obj, obj2);
            case 503:
                return invoke$503(this, obj, obj2);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this, obj, obj2);
            case 505:
                return invoke$505(this, obj, obj2);
            case 506:
                return invoke$506(this, obj, obj2);
            case 507:
                return invoke$507(this, obj, obj2);
            case 508:
                return invoke$508(this, obj, obj2);
            case 509:
                return invoke$509(this, obj, obj2);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this, obj, obj2);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this, obj, obj2);
            case 512:
                return invoke$512(this, obj, obj2);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this, obj, obj2);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this, obj, obj2);
            case 515:
                return invoke$515(this, obj, obj2);
            case 516:
                return invoke$516(this, obj, obj2);
            case 517:
                return invoke$517(this, obj, obj2);
            case 518:
                return invoke$518(this, obj, obj2);
            case 519:
                return invoke$519(this, obj, obj2);
            case 520:
                return invoke$520(this, obj, obj2);
            case 521:
                return invoke$521(this, obj, obj2);
            case 522:
                return invoke$522(this, obj, obj2);
            case 523:
                return invoke$523(this, obj, obj2);
            case 524:
                return invoke$524(this, obj, obj2);
            case 525:
                return invoke$525(this, obj, obj2);
            case 526:
                return invoke$526(this, obj, obj2);
            case 527:
                return invoke$527(this, obj, obj2);
            case 528:
                return invoke$528(this, obj, obj2);
            case 529:
                return invoke$529(this, obj, obj2);
            case 530:
                return invoke$530(this, obj, obj2);
            case 531:
                return invoke$531(this, obj, obj2);
            case 532:
                return invoke$532(this, obj, obj2);
            case 533:
                return invoke$533(this, obj, obj2);
            case 534:
                return invoke$534(this, obj, obj2);
            case 535:
                return invoke$535(this, obj, obj2);
            case 536:
                return invoke$536(this, obj, obj2);
            case 537:
                return invoke$537(this, obj, obj2);
            case 538:
                return invoke$538(this, obj, obj2);
            case 539:
                return invoke$539(this, obj, obj2);
            case 540:
                return invoke$540(this, obj, obj2);
            case 541:
                return invoke$541(this, obj, obj2);
            case 542:
                return invoke$542(this, obj, obj2);
            case 543:
                return invoke$543(this, obj, obj2);
            case 544:
                return invoke$544(this, obj, obj2);
            case 545:
                return invoke$545(this, obj, obj2);
            case 546:
                return invoke$546(this, obj, obj2);
            case 547:
                return invoke$547(this, obj, obj2);
            case 548:
                return invoke$548(this, obj, obj2);
            case 549:
                return invoke$549(this, obj, obj2);
            case 550:
                return invoke$550(this, obj, obj2);
            case 551:
                return invoke$551(this, obj, obj2);
            case 552:
                return invoke$552(this, obj, obj2);
            case 553:
                return invoke$553(this, obj, obj2);
            case 554:
                return invoke$554(this, obj, obj2);
            case 555:
                return invoke$555(this, obj, obj2);
            case 556:
                return invoke$556(this, obj, obj2);
            case 557:
                return invoke$557(this, obj, obj2);
            case 558:
                return invoke$558(this, obj, obj2);
            case 559:
                return invoke$559(this, obj, obj2);
            case 560:
                return invoke$560(this, obj, obj2);
            case 561:
                return invoke$561(this, obj, obj2);
            case 562:
                return invoke$562(this, obj, obj2);
            case 563:
                return invoke$563(this, obj, obj2);
            case 564:
                return invoke$564(this, obj, obj2);
            case 565:
                return invoke$565(this, obj, obj2);
            case 566:
                return invoke$566(this, obj, obj2);
            case 567:
                return invoke$567(this, obj, obj2);
            case 568:
                return invoke$568(this, obj, obj2);
            case 569:
                return invoke$569(this, obj, obj2);
            case 570:
                return invoke$570(this, obj, obj2);
            case 571:
                return invoke$571(this, obj, obj2);
            case 572:
                return invoke$572(this, obj, obj2);
            case 573:
                return invoke$573(this, obj, obj2);
            case 574:
                return invoke$574(this, obj, obj2);
            case 575:
                return invoke$575(this, obj, obj2);
            case 576:
                return invoke$576(this, obj, obj2);
            case 577:
                return invoke$577(this, obj, obj2);
            case 578:
                return invoke$578(this, obj, obj2);
            case 579:
                return invoke$579(this, obj, obj2);
            case 580:
                return invoke$580(this, obj, obj2);
            case 581:
                return invoke$581(this, obj, obj2);
            case 582:
                return invoke$582(this, obj, obj2);
            case 583:
                return invoke$583(this, obj, obj2);
            case 584:
                return invoke$584(this, obj, obj2);
            case 585:
                return invoke$585(this, obj, obj2);
            case 586:
                return invoke$586(this, obj, obj2);
            case 587:
                return invoke$587(this, obj, obj2);
            case 588:
                return invoke$588(this, obj, obj2);
            case 589:
                return invoke$589(this, obj, obj2);
            case 590:
                return invoke$590(this, obj, obj2);
            case 591:
                return invoke$591(this, obj, obj2);
            case 592:
                return invoke$592(this, obj, obj2);
            case 593:
                return invoke$593(this, obj, obj2);
            case 594:
                return invoke$594(this, obj, obj2);
            case 595:
                return invoke$595(this, obj, obj2);
            case 596:
                return invoke$596(this, obj, obj2);
            case 597:
                return invoke$597(this, obj, obj2);
            case 598:
                return invoke$598(this, obj, obj2);
            case 599:
                return invoke$599(this, obj, obj2);
            case 600:
                return invoke$600(this, obj, obj2);
            case 601:
                return invoke$601(this, obj, obj2);
            case 602:
                return invoke$602(this, obj, obj2);
            case 603:
                return invoke$603(this, obj, obj2);
            case 604:
                return invoke$604(this, obj, obj2);
            case 605:
                return invoke$605(this, obj, obj2);
            case 606:
                return invoke$606(this, obj, obj2);
            case 607:
                return invoke$607(this, obj, obj2);
            case 608:
                return invoke$608(this, obj, obj2);
            case 609:
                return invoke$609(this, obj, obj2);
            case 610:
                return invoke$610(this, obj, obj2);
            case 611:
                return invoke$611(this, obj, obj2);
            case 612:
                return invoke$612(this, obj, obj2);
            case 613:
                return invoke$613(this, obj, obj2);
            case 614:
                return invoke$614(this, obj, obj2);
            case 615:
                return invoke$615(this, obj, obj2);
            case 616:
                return invoke$616(this, obj, obj2);
            case 617:
                return invoke$617(this, obj, obj2);
            case 618:
                return invoke$618(this, obj, obj2);
            case 619:
                return invoke$619(this, obj, obj2);
            case 620:
                return invoke$620(this, obj, obj2);
            case 621:
                return invoke$621(this, obj, obj2);
            case 622:
                return invoke$622(this, obj, obj2);
            case 623:
                return invoke$623(this, obj, obj2);
            case 624:
                return invoke$624(this, obj, obj2);
            case 625:
                return invoke$625(this, obj, obj2);
            case 626:
                return invoke$626(this, obj, obj2);
            case 627:
                return invoke$627(this, obj, obj2);
            case 628:
                return invoke$628(this, obj, obj2);
            case 629:
                return invoke$629(this, obj, obj2);
            case 630:
                return invoke$630(this, obj, obj2);
            case 631:
                return invoke$631(this, obj, obj2);
            case 632:
                return invoke$632(this, obj, obj2);
            case 633:
                return invoke$633(this, obj, obj2);
            case 634:
                return invoke$634(this, obj, obj2);
            case 635:
                return invoke$635(this, obj, obj2);
            case 636:
                return invoke$636(this, obj, obj2);
            case 637:
                return invoke$637(this, obj, obj2);
            case 638:
                return invoke$638(this, obj, obj2);
            case 639:
                return invoke$639(this, obj, obj2);
            case 640:
                return invoke$640(this, obj, obj2);
            case 641:
                return invoke$641(this, obj, obj2);
            case 642:
                return invoke$642(this, obj, obj2);
            case 643:
                return invoke$643(this, obj, obj2);
            case 644:
                return invoke$644(this, obj, obj2);
            case 645:
                return invoke$645(this, obj, obj2);
            case 646:
                return invoke$646(this, obj, obj2);
            case 647:
                return invoke$647(this, obj, obj2);
            case 648:
                return invoke$648(this, obj, obj2);
            case 649:
                return invoke$649(this, obj, obj2);
            case 650:
                return invoke$650(this, obj, obj2);
            case 651:
                return invoke$651(this, obj, obj2);
            case 652:
                return invoke$652(this, obj, obj2);
            case 653:
                return invoke$653(this, obj, obj2);
            case 654:
                return invoke$654(this, obj, obj2);
            case 655:
                return invoke$655(this, obj, obj2);
            case 656:
                return invoke$656(this, obj, obj2);
            case 657:
                return invoke$657(this, obj, obj2);
            case 658:
                return invoke$658(this, obj, obj2);
            case 659:
                return invoke$659(this, obj, obj2);
            case 660:
                return invoke$660(this, obj, obj2);
            case 661:
                return invoke$661(this, obj, obj2);
            case 662:
                return invoke$662(this, obj, obj2);
            case 663:
                return invoke$663(this, obj, obj2);
            case 664:
                return invoke$664(this, obj, obj2);
            case 665:
                return invoke$665(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GameEnginePushStreamCaster gameEnginePushStreamCaster, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameEnginePushStreamCaster;
    }

    public final boolean invoke$0(String str, boolean z) {
        return ((JSONObject) this.l0).optBoolean(str, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(ContactShareLayout contactShareLayout, int i) {
        super(2);
        this.$t = i;
        this.l0 = contactShareLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(C490060J3p c490060J3p, int i) {
        super(2);
        this.$t = i;
        this.l0 = c490060J3p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(TradeEvaluationContextService tradeEvaluationContextService, int i) {
        super(2);
        this.$t = i;
        this.l0 = tradeEvaluationContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(GetRoomInfoApiHandler getRoomInfoApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = getRoomInfoApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(StarkWebGLConfig starkWebGLConfig, int i) {
        super(2);
        this.$t = i;
        this.l0 = starkWebGLConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS948S0100000_11(SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = schemaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw ((Throwable) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        return (List) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw ((Throwable) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((FavoriteServiceImpl) aLambdaS948S0100000_11.l0).getFavoritesFromNet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((Function1) aLambdaS948S0100000_11.l0).invoke(map);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((ICnCall) aLambdaS948S0100000_11.l0).call(obj2, map);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        return (List) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((InteractViewService) aLambdaS948S0100000_11.l0).getSonicViewIdSafety();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw ((Throwable) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw ((Throwable) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((MicroGameReportDataCreator) aLambdaS948S0100000_11.l0).getGamePkgCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((MicroGameReportDataCreator) aLambdaS948S0100000_11.l0).getLocalUserCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).getGamePkgCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).getLocalUserFileSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).getLocalStorageCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).preloadMilestonCheck(obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return (List) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((GameJsCoreService) aLambdaS948S0100000_11.l0).waitStartAppLaunchTaskPost();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return (Chain) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return (Chain) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).waitStartAppLaunchTaskPost();
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).waitStartAppLaunchTaskPost();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).setupEngine();
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).metaReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).bindJscBindMeta();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).waitStartAppLaunchTaskPost();
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).bindJscBindMeta();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((TMGRuntime) aLambdaS948S0100000_11.l0).jscReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((TMGRuntime) aLambdaS948S0100000_11.l0).jscReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((com.minigame.merge.miniapp.manager.UserInfoManager) aLambdaS948S0100000_11.l0).getHostClientUserInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((UserInfoRequester) aLambdaS948S0100000_11.l0).requestQueryHealth();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw ((Throwable) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((PkgReader) aLambdaS948S0100000_11.l0).waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((DiamondPaySettingRequester) aLambdaS948S0100000_11.l0).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw ((Throwable) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((TMARuntime) aLambdaS948S0100000_11.l0).jscReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((TMARuntime) aLambdaS948S0100000_11.l0).jscReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((TMARuntime) aLambdaS948S0100000_11.l0).jscReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return (Chain) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        return (List) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((PkgReader) aLambdaS948S0100000_11.l0).waitDecoderFinish();
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((NestWebView) aLambdaS948S0100000_11.l0).waitPathFrameReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return (NestWebView) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        throw ((Throwable) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((InteractGameView) aLambdaS948S0100000_11.l0).getSonicViewId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return MiniAppFileManager.LIZ((Context) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        return TuplesKt.to((MiniAppFileDao) aLambdaS948S0100000_11.l0, appConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        ((MiniAppPkgSourcesImpl) aLambdaS948S0100000_11.l0).reportLoadTimeLineParseAppConfigJson(map);
        return appConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZJ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((JsRuntimeService) ((MiniAppPkgSourcesImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(JsRuntimeService.class)).loadJsRuntime();
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        PluginMetaInfo meta = (PluginMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new PluginFileDao(meta, (Context) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return (AbsentValue) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return (AbsentValue) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((UserInfoManager) aLambdaS948S0100000_11.l0).requestOpenIdAsync();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow flow = (Flow) obj;
        AuthDenyError it = (AuthDenyError) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0).callbackAuthDeny();
        flow.canceled();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow flow = (Flow) obj;
        PrivacyAuthDenyError it = (PrivacyAuthDenyError) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0).callbackPrivacyAuthDeny();
        flow.canceled();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow flow = (Flow) obj;
        PrivacyScopeBeyondError it = (PrivacyScopeBeyondError) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0).callbackPrivacyScopeBeyond();
        flow.canceled();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((LiveMountApiHandler) aLambdaS948S0100000_11.l0).LIZIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return SnapshotManager.getSnapshot(((LiveMountApiHandler) aLambdaS948S0100000_11.l0).LIZ.getCurrentActivity(), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ToastManager.Companion.getGlobalInstance().showToast(((InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0).a.getApplicationContext(), "Independent start请求失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((LiveMountApiHandler) aLambdaS948S0100000_11.l0).LIZIZ(true);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        InteractIndependentStartUseCase interactIndependentStartUseCaseLIZ = C480770ImW.LIZ(((InteractIndependentStartUseCase.LoginCallback) aLambdaS948S0100000_11.l0).LIZ);
        if (interactIndependentStartUseCaseLIZ != null) {
            interactIndependentStartUseCaseLIZ.LIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        LinkedHashSet result = (LinkedHashSet) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        return Boolean.valueOf(((FavoriteServiceImpl) aLambdaS948S0100000_11.l0).isCurrentMiniAppInFavoriteSet(result));
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((FavoriteServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getCurrentActivity();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C479090Ijo it = (C479090Ijo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((C479080Ijn) aLambdaS948S0100000_11.l0).LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        InteractIndependentStartUseCase interactIndependentStartUseCaseLIZ = C480770ImW.LIZ(((InteractIndependentStartUseCase.LoginCallback) aLambdaS948S0100000_11.l0).LIZ);
        if (interactIndependentStartUseCaseLIZ != null) {
            interactIndependentStartUseCaseLIZ.LIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        return Chain.Companion.create().map(new ALambdaS948S0100000_11((SensitiveServiceImpl) aLambdaS948S0100000_11.l0, 176));
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C479210Ik0 it = (C479210Ik0) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((ShareRequester) aLambdaS948S0100000_11.l0).LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C477980Ii1 it = (C477980Ii1) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((ShareRequester) aLambdaS948S0100000_11.l0).LJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C477980Ii1 it = (C477980Ii1) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((ShareRequester) aLambdaS948S0100000_11.l0).LJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C478070IiA it = (C478070IiA) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((AbstractC478080IiB) aLambdaS948S0100000_11.l0).LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C478020Ii5 it = (C478020Ii5) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((VideoPublishRequester) aLambdaS948S0100000_11.l0).LIZIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        Intrinsics.checkNotNullParameter(flow, "$this$null");
        Function2 function2 = (Function2) aLambdaS948S0100000_11.l0;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type M of com.bytedance.bdp.appbase.chain.CatchChain");
        return function2.invoke(flow, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Object objCall = ((ICnCall) aLambdaS948S0100000_11.l0).call(obj2, asList);
        Intrinsics.checkNotNullExpressionValue(objCall, "block.call(it, this)");
        return (List) objCall;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        CancelEvent error = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(error, "error");
        return ((Function2) aLambdaS948S0100000_11.l0).invoke(flow, error);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((ICnCall) aLambdaS948S0100000_11.l0).call(it, catchCancel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow $receiver = (Flow) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((ICnCall) aLambdaS948S0100000_11.l0).call(it, $receiver);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        FoldEvent it = (FoldEvent) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Accumulate) aLambdaS948S0100000_11.l0).fold();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        map.LIZIZ((Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(map, obj2));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Chain chainCall = ((IJoinCall) aLambdaS948S0100000_11.l0).call(obj2, join);
        Intrinsics.checkNotNullExpressionValue(chainCall, "block.call(it, this)");
        return chainCall;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        return Chain.Companion.create(new ALambdaS484S0200000_11((Function2) aLambdaS948S0100000_11.l0, (Function2<? super Flow, ? super int, ? extends N>) obj2, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (obj2 == null) {
            map.LIZIZ((Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(map, obj2));
            return null;
        }
        return obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow each = (Flow) obj;
        Intrinsics.checkNotNullParameter(each, "$this$each");
        each.LIZIZ((Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(each, obj2));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Chain chainCall = ((IJoinCall) aLambdaS948S0100000_11.l0).call(obj2, eachJoin);
        Intrinsics.checkNotNullExpressionValue(chainCall, "block.call(it, this)");
        return chainCall;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(join, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(join, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(join, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(join, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(join, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) ((Function2) aLambdaS948S0100000_11.l0).invoke(join, obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws NumberFormatException {
        Throwable th = (Throwable) obj;
        TimeMeter time = (TimeMeter) obj2;
        Intrinsics.checkNotNullParameter(th, "th");
        Intrinsics.checkNotNullParameter(time, "time");
        ((UnityGameActivity) aLambdaS948S0100000_11.l0).onJsCoreLoadFail(th, time);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        return TuplesKt.to((MiniAppFileDao) aLambdaS948S0100000_11.l0, appConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return (Chain) ((Function0) aLambdaS948S0100000_11.l0).invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C472300IXh c472300IXh = C472290IXg.LIZ;
        return C472290IXg.LIZIZ((MiniAppFileDao) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws NumberFormatException {
        Throwable th = (Throwable) obj;
        TimeMeter time = (TimeMeter) obj2;
        Intrinsics.checkNotNullParameter(th, "th");
        Intrinsics.checkNotNullParameter(time, "time");
        ((UnityGameActivityProxyHelper) aLambdaS948S0100000_11.l0).onJsCoreLoadFail(th, time);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow append = (Flow) obj;
        Intrinsics.checkNotNullParameter(append, "$this$append");
        MiniGameStorageTransferManager.LIZIZ(((SchemaInfo) aLambdaS948S0100000_11.l0).getAppId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        if (C482810Ipo.LIZJ() == 2) {
            MiniGameStartUpManager.INSTANCE.prepareMetaAndPkgOnGameLaunch((SchemaInfo) aLambdaS948S0100000_11.l0);
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow append = (Flow) obj;
        Intrinsics.checkNotNullParameter(append, "$this$append");
        MiniGameStorageTransferManager.LIZIZ(((SchemaInfo) aLambdaS948S0100000_11.l0).getAppId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppCloudSync.init((Application) aLambdaS948S0100000_11.l0, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppBaseBundleManager.INSTANCE.init((Application) aLambdaS948S0100000_11.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppCloudSync.init((Application) aLambdaS948S0100000_11.l0, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppBaseBundleManager.INSTANCE.init((Application) aLambdaS948S0100000_11.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        SilenceUpdateManager silenceUpdateManager = SilenceUpdateManager.INSTANCE;
        Application application = (Application) aLambdaS948S0100000_11.l0;
        silenceUpdateManager.getClass();
        return SilenceUpdateManager.LIZJ(application);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return StorageEventHelper.getReportDiskOccupyTask((Application) aLambdaS948S0100000_11.l0, "micro_game");
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC483260IqX((Application) aLambdaS948S0100000_11.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scNativeGameDataCollect.getGamePkgCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scWebGLGameDataCollect.getGamePkgCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataBuffer it = (DataBuffer) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS948S0100000_11.l0;
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppLaunch 4");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scIGGameDataCollect.getGamePkgCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scNativeGameDataCollect.getLocalStorageCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scWebGLGameDataCollect.getLocalStorageCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scIGGameDataCollect.getLocalStorageCacheSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scNativeGameDataCollect.getLocalUserFileSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scWebGLGameDataCollect.getLocalUserFileSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((ScGameReportDataCreator) aLambdaS948S0100000_11.l0).scIGGameDataCollect.getLocalUserFileSize();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable th = (Throwable) obj;
        TimeMeter time = (TimeMeter) obj2;
        Intrinsics.checkNotNullParameter(th, "th");
        Intrinsics.checkNotNullParameter(time, "time");
        ((Function2) aLambdaS948S0100000_11.l0).invoke(th, time);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AbsStarkPipeline it = (AbsStarkPipeline) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        it.startPipeline(((UnityNativeAssertManager) aLambdaS948S0100000_11.l0).getFileDao(), (UnityNativeAssertManager) aLambdaS948S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        StarkInitializer.INSTANCE.initWhenMetaReadyAtMainThread(((UnityNativeAssertManager) aLambdaS948S0100000_11.l0).getAppContext());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        T t2 = ((Ref.ObjectRef) aLambdaS948S0100000_11.l0).element;
        Intrinsics.checkNotNull(t2);
        return (MiniAppFileDao) t2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.prepareEnv(((GameJsCoreService) aLambdaS948S0100000_11.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        map.putAll((Map) aLambdaS948S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).preloadMilestonCheck((ErrorCodeEvent) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        UnityGameWebGLLauncher unityGameWebGLLauncher = (UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0;
        Map<String, String> map = unityGameWebGLLauncher.downloadedMetaInfo;
        if (map != null) {
            unityGameWebGLLauncher.writeCacheInfo(map);
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).preloadMilestonCheck(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).preloadMilestonCheck(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).preloadMilestonCheck(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).preloadMilestonCheck((ErrorCodeEvent) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        C472260IXd.LJ(((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).fileDao);
        return Chain.Companion.simple((ErrorCodeEvent) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Function0<Unit> onUpdateSuccess = ((UnityGameWebGLPreLauncher) aLambdaS948S0100000_11.l0).getOnUpdateSuccess();
        if (onUpdateSuccess != null) {
            onUpdateSuccess.invoke();
        }
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        Function0 function0 = (Function0) aLambdaS948S0100000_11.l0;
        if (function0 != null) {
            function0.invoke();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        return Boolean.valueOf(aLambdaS948S0100000_11.invoke$0((String) obj, ((Boolean) obj2).booleanValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS948S0100000_11.l0).getFavoritesFromNet().start();
        return C483820IrR.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((FavoriteUtils) ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(FavoriteUtils.class)).isCollected((LinkedHashSet) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getCurrentActivity();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((Function1) aLambdaS948S0100000_11.l0).invoke((SubscribeFeedSettingInfoModel) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((C0JDC) aLambdaS948S0100000_11.l0).onDialogShowResult(iIntValue, msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        ((Ref.ObjectRef) aLambdaS948S0100000_11.l0).element = param.data;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        AbsFansGroupRequester.CheckGroupInfoParams it = (AbsFansGroupRequester.CheckGroupInfoParams) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((FansGroupServiceImpl) aLambdaS948S0100000_11.l0).getFansGroupRequester().requestCheckGroupInfo(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Map<String, String> param = (Map) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C476430IfW c476430IfW = (C476430IfW) aLambdaS948S0100000_11.l0;
        c476430IfW.getClass();
        return c476430IfW.getNewestReply(param);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((GameJsCoreService) aLambdaS948S0100000_11.l0).waitStartAppLaunchTaskPost().map(AFLambdaS424S0000000_11.get$arr$(2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        DataBuffer data = (DataBuffer) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        return ((GameJsCoreService) aLambdaS948S0100000_11.l0).mJsc.sendBufferDataToJsCore(data, 3L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        JscCoreService jscCoreService = (JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 4");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((MixEngineService) ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(MixEngineService.class)).checkBaseLibVersion();
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime();
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((PkgSources) ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(PkgSources.class)).loadPageDependAllPkgReader("");
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((IUnityMixService) ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(IUnityMixService.class)).requirePlugin();
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime runtime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        final JscCoreService jscCoreService = (JscCoreService) aLambdaS948S0100000_11.l0;
        return runtime.exeInJsc("meta ready", new JsEngine.ScopeCallback() { // from class: X.0IWP
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                BdpLogger.d(jscCoreService.getTAG(), "mgl--- exe metaReady() in jsc");
                jsScopedContext.eval("metaReady();", "metaReady");
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).waitStartAppLaunchTaskPost().map(AFLambdaS424S0000000_11.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).loadStartGameServiceTask().map(AFLambdaS424S0000000_11.get$arr$(149));
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime();
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return Chain.Companion.create().waitIfAbsent(((TMGRuntime) aLambdaS948S0100000_11.l0).LJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((PkgSources) ((MiniGameJsRuntimeService) aLambdaS948S0100000_11.l0).getAppContext().getService(PkgSources.class)).getMiniGameFileDaoCache();
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        return ((PkgSources) ((MiniGameJsRuntimeService) aLambdaS948S0100000_11.l0).getAppContext().getService(PkgSources.class)).waitMiniGameFileDaoResult();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((JsRuntime) aLambdaS948S0100000_11.l0).release();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return super/*com.tt.miniapp.jsbridge.JsRuntime*/.jscReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        final JsRuntime jsRuntime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        final MiniGameLaunchScheduler miniGameLaunchScheduler = (MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0;
        return JsRuntime.exeInJsc$default(jsRuntime, null, new JsEngine.ScopeCallback() { // from class: X.0Imi
            /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run(com.he.jsbinding.JsScopedContext r13) {
                /*
                    r12 = this;
                    com.tt.miniapp.jsbridge.JsRuntime r3 = r1
                    com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler r0 = r2
                    X.0Iso r0 = r0.LIZ
                    com.bytedance.minigame.merge.appbase.core.GameAppInfo r0 = r0.e
                    java.lang.String r4 = r0.getAppId()
                    java.lang.String r2 = ""
                    if (r4 != 0) goto L11
                    r4 = r2
                L11:
                    com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler r0 = r2
                    X.0Iso r0 = r0.LIZ
                    com.bytedance.minigame.merge.appbase.core.GameAppInfo r0 = r0.e
                    java.lang.String r5 = r0.getVersion()
                    com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler r0 = r2
                    X.0Iso r0 = r0.LIZ
                    com.bytedance.minigame.merge.appbase.core.GameAppInfo r0 = r0.e
                    long r6 = r0.getVersionCode()
                    com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler r0 = r2
                    X.0Iso r0 = r0.LIZ
                    com.bytedance.minigame.merge.appbase.core.GameAppInfo r0 = r0.e
                    com.bytedance.bdp.bdpbase.schema.SchemaInfo$VersionType r0 = r0.getVersionType()
                    java.lang.String r8 = r0.toString()
                    com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler r0 = r2
                    X.0Iso r0 = r0.LIZ
                    com.bytedance.minigame.merge.appbase.core.GameAppInfo r0 = r0.e
                    java.lang.String r9 = r0.getTechType()
                    com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager r1 = com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager.LIZ
                    com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler r0 = r2
                    X.0Iso r0 = r0.LIZ
                    com.bytedance.minigame.merge.appbase.core.GameAppInfo r0 = r0.e
                    java.lang.String r0 = r0.getAppId()
                    if (r0 != 0) goto L4c
                    r0 = r2
                L4c:
                    r1.getClass()
                    boolean r0 = com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager.LIZIZ(r0)
                    if (r0 == 0) goto L77
                    com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler r0 = r2
                    X.0Iso r0 = r0.LIZ
                    com.bytedance.minigame.merge.appbase.core.GameAppInfo r0 = r0.e
                    java.lang.String r0 = r0.getAppId()
                    if (r0 == 0) goto L62
                    r2 = r0
                L62:
                    boolean r0 = com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager.LIZJ(r2)
                    if (r0 == 0) goto L77
                    r10 = 1
                L69:
                    com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler r0 = r2
                    X.0Iso r0 = r0.LIZ
                    com.bytedance.minigame.merge.appbase.core.GameAppInfo r0 = r0.e
                    boolean r11 = r0.isSCGame()
                    r3.initAppInfo(r4, r5, r6, r8, r9, r10, r11)
                    return
                L77:
                    r10 = 0
                    goto L69
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C480890Imi.run(com.he.jsbinding.JsScopedContext):void");
            }
        }, 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LIZIZ.LIZJ.LIZ((Surface) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((MiniGameLiveCastService) ((GameEngineFrameReader) aLambdaS948S0100000_11.l0).LIZ.getService(MiniGameLiveCastService.class)).unbindLiveSurface();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((com.minigame.merge.miniapp.manager.UserInfoManager) aLambdaS948S0100000_11.l0).requestOpenIdAsync();
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        UserInfoParams it = (UserInfoParams) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return (Chain) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        CleanShareParams it = (CleanShareParams) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS948S0100000_11.l0).requestCleanShare(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        RequestCompleteSpringFestivalTaskParams it = (RequestCompleteSpringFestivalTaskParams) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS948S0100000_11.l0).requestRequestCompleteSpringFestivalTask(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        DefaultShareInfoParams it = (DefaultShareInfoParams) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS948S0100000_11.l0).requestDefaultShareInfo(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ShareMessageParams it = (ShareMessageParams) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS948S0100000_11.l0).requestShareMessage(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        UploadImageForShareParams it = (UploadImageForShareParams) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS948S0100000_11.l0).requestUploadImageForShare(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        MiniAppMetaInfo newMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        ((MiniAppMetaInfo) aLambdaS948S0100000_11.l0).setAsyncUpdateMeta(newMetaInfo);
        return newMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((AbsPkgSource) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(AbsPkgSource.class)).loadMiniAppFileDao();
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig appConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        return TuplesKt.to((MiniAppFileDao) aLambdaS948S0100000_11.l0, appConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return Chain.Companion.simple((C473820IbJ) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        ((UNBridgeContext) aLambdaS948S0100000_11.l0).callBackFailed(((Number) obj).intValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.prepareEnv((BdpAppContext) aLambdaS948S0100000_11.l0).start();
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        PreloadRecordUtil.setCancelReason(((PreloadTask) aLambdaS948S0100000_11.l0).schemaInfo.getAppId(), "pdf_ipc_failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return MiniAppLocalCacheManager.getManageAppLocalCacheTask((Application) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return PreloadInfoRecorder.getFlushRecordWhenSdkInitTask((Application) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return WebViewWarmUpHelper.warmupWebView((Application) aLambdaS948S0100000_11.l0, true, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        UnisusIniter.init((Application) aLambdaS948S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppCloudSync.init((Application) aLambdaS948S0100000_11.l0, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((InteractViewService) aLambdaS948S0100000_11.l0).getFloatSonicViewIdSafety();
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppBaseBundleManager.INSTANCE.init((Application) aLambdaS948S0100000_11.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return WebViewWarmUpHelper.warmupWebView((Application) aLambdaS948S0100000_11.l0, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        UnisusIniter.init((Application) aLambdaS948S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppCloudSync.init((Application) aLambdaS948S0100000_11.l0, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        MiniAppBaseBundleManager.INSTANCE.init((Application) aLambdaS948S0100000_11.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return MiniAppIndustrySdkManager.LJIJ((Application) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        SilenceUpdateManager silenceUpdateManager = SilenceUpdateManager.INSTANCE;
        Application application = (Application) aLambdaS948S0100000_11.l0;
        silenceUpdateManager.getClass();
        return SilenceUpdateManager.LIZJ(application);
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return StorageEventHelper.getReportDiskOccupyTask((Application) aLambdaS948S0100000_11.l0, "micro_app");
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        Chain<Object> clearSnapshotDirTask = SnapshotManager.getClearSnapshotDirTask((Application) aLambdaS948S0100000_11.l0);
        Intrinsics.checkNotNullExpressionValue(clearSnapshotDirTask, "getClearSnapshotDirTask(application)");
        return clearSnapshotDirTask;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((WebViewAuthProcess) aLambdaS948S0100000_11.l0).webView.getUrl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        IJsRuntimeDebugger debugger = it.getDebugger();
        if (debugger != null) {
            debugger.sendMessageToV8((JSONObject) aLambdaS948S0100000_11.l0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((GetUserCryptoKeyApiHandler) aLambdaS948S0100000_11.l0).callbackRequestFail();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        IndustrySdkDao it = (IndustrySdkDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((TMARuntime) aLambdaS948S0100000_11.l0).loadIndustrySdk();
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        IndustrySdkDao it = (IndustrySdkDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((TMARuntime) aLambdaS948S0100000_11.l0).loadIndustrySdk();
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th != null) {
            JsRuntimeService jsRuntimeService = (JsRuntimeService) aLambdaS948S0100000_11.l0;
            jsRuntimeService.logError(jsRuntimeService.getTAG(), "#handleApiInvoke (catch error)", th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return ((TMARuntime) jsc).industrySdkReady(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataBuffer it = (DataBuffer) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 4");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.prepareEnv(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).loadStartAppServiceTask().map(AFLambdaS424S0000000_11.get$arr$(194));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        DataBuffer data = (DataBuffer) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.sendBufferDataToJsCore(data, 5L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JSONObject it = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).triggerAllCacheAppRoute();
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            return (JSONObject) aLambdaS948S0100000_11.l0;
        }
        throw event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return (JsWorker) aLambdaS948S0100000_11.l0;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        map.put("has_inject_prelaunch", Boolean.TRUE);
        return ((PreLaunchJsStatus) aLambdaS948S0100000_11.l0).getInjectError();
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        final Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((JsWorker) aLambdaS948S0100000_11.l0).removePreLaunchJs().map(new Function2<Flow, Integer, Throwable>() { // from class: com.tt.miniapp.jsworker.JsWorker$injectPreLaunchJs$3$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Integer num) {
                Flow map = flow;
                num.intValue();
                Intrinsics.checkNotNullParameter(map, "$this$map");
                return th;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        ((JsWorker) aLambdaS948S0100000_11.l0).logError("JsWorker", "#release (catch error)", tr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        return MiniAppMetaLoader.loadUsableLocalMeta(application, ((SchemaInfo) aLambdaS948S0100000_11.l0).getAppId(), TriggerType.normal);
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        return MiniAppMetaLoader.requestNewMetaAndSave(application, (SchemaInfo) aLambdaS948S0100000_11.l0, TriggerType.preload);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        VirtualDisplay virtualDisplay = ((MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0).mVirtualDisplay;
        if (virtualDisplay != null) {
            com_tt_miniapp_livecast_core_MediaProjectorLiveCaster$stopLiveCast$1$2_735212036_android_hardware_display_VirtualDisplay_release$1(virtualDisplay);
        }
        MediaProjectorLiveCaster mediaProjectorLiveCaster = (MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0;
        mediaProjectorLiveCaster.mVirtualDisplay = null;
        mediaProjectorLiveCaster.setLiveCasting(false);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((IpcBaseCallback) aLambdaS948S0100000_11.l0).onResponse(0, "start hostRender success", (Surface) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((IpcBaseCallback) aLambdaS948S0100000_11.l0).onResponse(0, "stop hostRender success", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpAppPreloadListener bdpAppPreloadListener = (BdpAppPreloadListener) aLambdaS948S0100000_11.l0;
        if (bdpAppPreloadListener != null) {
            bdpAppPreloadListener.onPreloadProgress(80);
        }
        return it.loadAppConfig("");
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((WebView) aLambdaS948S0100000_11.l0).evaluateJavascript("PerformanceObserver.supportedEntryTypes", new ValueCallback() { // from class: com.tt.miniapp.monitor.performance.PerfMonitor$observeWebView$1$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String it) {
                PuppetValue<String> puppetValue = puppetValueSuspendChain;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                puppetValue.resume(it);
            }
        });
        return (String) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (StopLossService.Companion.isDefaultOrStopLossSuccess(iIntValue)) {
            ((Runnable) aLambdaS948S0100000_11.l0).run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi3 it = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.BooleanRef) aLambdaS948S0100000_11.l0).element = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (StopLossService.Companion.isDefaultOrStopLossSuccess(iIntValue)) {
            ((Runnable) aLambdaS948S0100000_11.l0).run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (str != null && str.length() != 0) {
            ((PermissionSettingActivity) aLambdaS948S0100000_11.l0).showPhoneNumberManageButton();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        PreloadInfoRecorder.INSTANCE.clearPreloadRecord((Context) aLambdaS948S0100000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        BindProcessInfo it = (BindProcessInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((ProcessMonitor) aLambdaS948S0100000_11.l0).isConnected());
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((InteractGameView) aLambdaS948S0100000_11.l0).c.getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return Chain.Companion.simple((Bitmap) aLambdaS948S0100000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi3<BlankViewUtil.DetectResult, BlankViewUtil.DetectResult, Bitmap> it = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return BlankViewUtil.INSTANCE.combineCheckResult((BlankViewUtil.DetectResult) aLambdaS948S0100000_11.l0, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi3<BlankViewUtil.DetectResult, BlankViewUtil.DetectResult, Bitmap> it = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        return BlankViewUtil.INSTANCE.combineCheckResult((BlankViewUtil.DetectResult) aLambdaS948S0100000_11.l0, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mWebView.openPage();
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mWebView.preCreatePlugin();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mWebView.waitHtmlReady().map(AFLambdaS424S0000000_11.get$arr$(224));
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (zBooleanValue) {
            return ((NestWebView) aLambdaS948S0100000_11.l0).triggerIndustryReady();
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        super/*com.tt.miniapp.view.webcore.BaseWebView*/.destroy();
        NestWebView nestWebView = (NestWebView) aLambdaS948S0100000_11.l0;
        nestWebView.logInfo(nestWebView.TAG, "Call super.destroy after delayed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (((NestWebView) aLambdaS948S0100000_11.l0).isInPreloadStatus) {
            return MiniAppIndustrySdkManager.LJIIZILJ();
        }
        return Chain.Companion.simple(MiniAppIndustrySdkManager.getCurIndustrySdkDao());
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((InnerInteractAppView) aLambdaS948S0100000_11.l0).c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        NestWebView nestWebView = (NestWebView) aLambdaS948S0100000_11.l0;
        if (zBooleanValue) {
            return nestWebView.triggerIndustryReady();
        }
        return nestWebView.waitNativeMessagePort();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((InteractLaunchSchedulerService) ((InteractControlServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractLaunchSchedulerService.class)).tryFinishApp(202);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((JsRuntimeService) ((InteractPkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(JsRuntimeService.class)).loadJsRuntime();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        TTRequestPreConnect.INSTANCE.preConnect(((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ);
        return fileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        final String appId = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Context context = (Context) aLambdaS948S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(appId, "appId");
        return MiniAppFileManager.LJI(context, appId).map(new Function2<Flow, JSONObject, Pair<? extends String, ? extends Long>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager$getAllNDayActiveIds$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends Long> invoke(Flow flow, JSONObject jSONObject) {
                Flow map = flow;
                JSONObject jSONObject2 = jSONObject;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                String str = appId;
                long jOptLong = 0;
                if (jSONObject2 != null) {
                    jOptLong = jSONObject2.optLong("last_startup_time", 0L);
                }
                return new Pair<>(str, Long.valueOf(jOptLong));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C0BL0) obj, "<anonymous parameter 0>");
        BdpLogger.i("InteractControlAntiAddiction", "user confirm, close app");
        ((ExitReasonService) ((AntiAddictionUseCase) aLambdaS948S0100000_11.l0).LIZ.getService(ExitReasonService.class)).setExitReason(ExitReason.UNDER_AGE, "");
        ((AntiAddictionUseCase) aLambdaS948S0100000_11.l0).LIZIZ.closeApp();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws MetaInvalidEvent {
        Flow map = (Flow) obj;
        MiniAppMetaInfo metaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        ErrorCode.META metaCheckMetaValid = MiniAppMetaLoader.checkMetaValid((Context) aLambdaS948S0100000_11.l0, metaInfo);
        if (metaCheckMetaValid == null) {
            return metaInfo;
        }
        throw new MetaInvalidEvent(metaInfo, metaCheckMetaValid, "check online meta is invalid", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        String dependPluginName = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(dependPluginName, "dependPluginName");
        return PluginSources.loadFileDaoAndCached(((MiniAppFileDao) aLambdaS948S0100000_11.l0).LIZ, dependPluginName, TriggerType.normal).join(AFLambdaS424S0000000_11.get$arr$(36));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        String pluginId = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        MiniAppSources miniAppSources = MiniAppSources.INSTANCE;
        PluginContext pluginContextLJIIIZ = ((MiniAppFileDao) aLambdaS948S0100000_11.l0).metaInfo.LJIIIZ();
        C471770IVg[] c471770IVgArr = {new C471770IVg(true, "webview.js")};
        miniAppSources.getClass();
        return MiniAppSources.LJ(pluginId, pluginContextLJIIIZ, c471770IVgArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppPkgInfo pkgInfo = (MiniAppPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        T t2 = ((Ref.ObjectRef) aLambdaS948S0100000_11.l0).element;
        Intrinsics.checkNotNull(t2);
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) t2;
        miniAppFileDao.getClass();
        return new MiniAppPkgReader(miniAppFileDao, pkgInfo, true).LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.loadAppConfig().map(new ALambdaS587S0200000_11((AbsPkgSource) aLambdaS948S0100000_11.l0, fileDao, 42));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppPkgInfo pkgInfo = (MiniAppPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        T t2 = ((Ref.ObjectRef) aLambdaS948S0100000_11.l0).element;
        Intrinsics.checkNotNull(t2);
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) t2;
        if (miniAppFileDao.getPkgFile(pkgInfo).exists()) {
            return Chain.Companion.simple(null);
        }
        return miniAppFileDao.createPkgReader(pkgInfo).waitDecoderFinish().map(new ALambdaS948S0100000_11(miniAppFileDao, 107));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Object obj3 = map.get("__PkgLoadProcessCallback");
        if (obj3 != null) {
            PkgReader pkgReader = (PkgReader) aLambdaS948S0100000_11.l0;
            synchronized (pkgReader.LJIJJLI) {
                if (!pkgReader.LJJI) {
                    pkgReader.LJIJJLI.add(obj3);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        PkgReader pkgReader = (PkgReader) aLambdaS948S0100000_11.l0;
        pkgReader.getClass();
        ArrayList arrayList = new ArrayList();
        pkgReader.LJJII.getValue();
        pkgReader.LJJIII.getValue();
        pkgReader.LJJIIJ.getValue();
        PkgReader pkgReader2 = (PkgReader) aLambdaS948S0100000_11.l0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            pkgReader2.getFileData((String) it.next());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Chain<N> map = ((PluginFileDao) aLambdaS948S0100000_11.l0).getPkgReaderAndCached().loadFileData("app-config.json").map(new ALambdaS948S0100000_11((PluginFileDao) aLambdaS948S0100000_11.l0, 119));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(54);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoH
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        List<String> listString = SettingsDAO.getListString((Context) aLambdaS948S0100000_11.l0, Settings.BDP_PLUGIN_META_CONFIG, Settings.BdpPluginMetaConfig.URLS);
        Intrinsics.checkNotNullExpressionValue(listString, "getListString(context, S…BdpPluginMetaConfig.URLS)");
        return listString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginMetaInfo meta = (PluginMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(meta, "meta");
        return PluginMetaLoader.LIZIZ(meta, (Context) aLambdaS948S0100000_11.l0).map(AFLambdaS424S0000000_11.get$arr$(56));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao pluginDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(pluginDao, "pluginDao");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pluginDao.LIZLLL());
        sb.append("page-frame.js");
        String strRelease = StringBuilderCache.release(sb);
        return pluginDao.getPkgReaderAndCached().loadFileData(strRelease).map(new ALambdaS230S1100000_11((PluginFileDao) aLambdaS948S0100000_11.l0, strRelease, 41));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        String dependPluginName = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(dependPluginName, "dependPluginName");
        return PluginSources.loadFileDaoAndCached(((PluginFileDao) aLambdaS948S0100000_11.l0).LIZ, dependPluginName, TriggerType.normal).join(new ALambdaS948S0100000_11((PluginFileDao) aLambdaS948S0100000_11.l0, 126));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C478330Iia c478330Iia = (C478330Iia) param.data;
        if (c478330Iia != null) {
            ((UserInfoManager) aLambdaS948S0100000_11.l0).sOpenId = c478330Iia.LIZIZ;
            return new NetResult(c478330Iia.LIZ.LIZ, param.headers, param.errInfo);
        }
        return new NetResult(null, param.headers, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        return ((UserInfoManager) aLambdaS948S0100000_11.l0).getUserInfoRequester().requestOpenId().map(new ALambdaS948S0100000_11((UserInfoManager) aLambdaS948S0100000_11.l0, 134));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        NameOrCodeEmptyError it = (NameOrCodeEmptyError) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        GetIdentityInfoApiHandler getIdentityInfoApiHandler = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
        getIdentityInfoApiHandler.callbackData(ApiCallbackData.Builder.createFail(getIdentityInfoApiHandler.getApiName(), "name or code is empty", 0, 1, "F").build());
        return (C497660JWv) flow.canceled();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C0BL0) obj, "<anonymous parameter 0>");
        BdpLogger.i("InteractControl-Certificate", "user is under age and within can not play time, close app");
        ((ExitReasonService) ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZ.getService(ExitReasonService.class)).setExitReason(ExitReason.UNDER_AGE, "");
        ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZIZ.closeApp();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        SandboxJsonObject it = (SandboxJsonObject) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ToastUtils.INSTANCE.showToast(((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0).LIZ.getApplicationContext(), "授权成功", 0);
        ((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0).callbackOk(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String errCode = (String) obj2;
        Intrinsics.checkNotNullExpressionValue(errCode, "errCode");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(errCode);
        if (intOrNull != null && intOrNull.intValue() == 10301) {
            ((IndustryUniversalCallApiHandler) aLambdaS948S0100000_11.l0).callbackFeatureNotSupport();
        } else {
            IndustryUniversalCallApiHandler industryUniversalCallApiHandler = (IndustryUniversalCallApiHandler) aLambdaS948S0100000_11.l0;
            industryUniversalCallApiHandler.callbackData(ApiCallbackData.Builder.createFail(industryUniversalCallApiHandler.getApiName(), "open pay score fail", 21100, 1, "U").build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        Chain<N> map = Chain.Companion.create().map(new ALambdaS948S0100000_11((LiveMountApiHandler) aLambdaS948S0100000_11.l0, 148));
        map.runOnIO();
        return map.map(new ALambdaS948S0100000_11((LiveMountApiHandler) aLambdaS948S0100000_11.l0, 149));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        C488380Iyn liveMountInfo = (C488380Iyn) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(liveMountInfo, "liveMountInfo");
        LiveMountApiHandler liveMountApiHandler = (LiveMountApiHandler) aLambdaS948S0100000_11.l0;
        BdpAppContext context = liveMountApiHandler.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String originPath = liveMountInfo.LIZJ;
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        liveMountApiHandler.LIZIZ.getClass();
        return C488380Iyn.LIZ(liveMountInfo, null, originPath, null, null, 27);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        C488380Iyn it = (C488380Iyn) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLiveMountService bdpLiveMountService = (BdpLiveMountService) BdpManager.getInst().getService(BdpLiveMountService.class);
        BdpAppContext context = ((LiveMountApiHandler) aLambdaS948S0100000_11.l0).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final LiveMountApiHandler liveMountApiHandler = (LiveMountApiHandler) aLambdaS948S0100000_11.l0;
        bdpLiveMountService.liveMount(context, it, new InterfaceC488460Iyv() { // from class: X.0Iyr
            @Override // X.InterfaceC488460Iyv
            public final void onSuccess() {
                liveMountApiHandler.callbackOk();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Exception it = (Exception) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        final BdpAppContext context = ((LiveMountApiHandler) aLambdaS948S0100000_11.l0).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BdpPool.runOnMain(new Runnable() { // from class: X.0Hje
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BasicUiService basicUiService = (BasicUiService) context.getService(BasicUiService.class);
                String string = ResUtils.getString(R.string.__res_0x7f115abc);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_share_fail)");
                basicUiService.showToast(string, 1000L);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        C479120Ijr c479120Ijr = (C479120Ijr) netResult.data;
        if (c479120Ijr == null) {
            LiveMountApiHandler liveMountApiHandler = (LiveMountApiHandler) aLambdaS948S0100000_11.l0;
            liveMountApiHandler.callbackData(liveMountApiHandler.buildCommonError(NetResultHelper.convertBaseServerError(netResult.errInfo)));
            return (C479120Ijr) map.canceled();
        }
        return c479120Ijr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C475830IeY c475830IeY = (C475830IeY) param.data;
        if (c475830IeY != null) {
            return DataFetchResult.Companion.createOK(new FavoriteService.GetFavoritesResult(c475830IeY.LIZIZ));
        }
        return ((FavoriteServiceImpl) aLambdaS948S0100000_11.l0).transToFailResult(param.errInfo, new ALambdaS842S0100000_11(param, (NetResult<C475990Ieo>) 220));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        T t2 = param.data;
        if (t2 != 0) {
            return DataFetchResult.Companion.createOK(t2);
        }
        return ((FavoriteServiceImpl) aLambdaS948S0100000_11.l0).transToFailResult(param.errInfo, new ALambdaS842S0100000_11(param, (NetResult<C475990Ieo>) 221));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.join(new ALambdaS948S0100000_11((FavoriteServiceImpl) aLambdaS948S0100000_11.l0, 161)).start();
        LinkedHashSet<String> favoriteSet = InnerHostProcessBridge.getFavoriteSet();
        Intrinsics.checkNotNullExpressionValue(favoriteSet, "getFavoriteSet()");
        return favoriteSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        T t2 = param.data;
        if (t2 != 0) {
            return DataFetchResult.Companion.createOK(t2);
        }
        return ((FavoriteServiceImpl) aLambdaS948S0100000_11.l0).transToFailResult(param.errInfo, new ALambdaS842S0100000_11(param, (NetResult<C475990Ieo>) 222));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        C0JBE c0jbe;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        C0JBH c0jbh = (C0JBH) it.data;
        if (c0jbh == null || (c0jbe = c0jbh.LIZ) == null) {
            return null;
        }
        View view = LayoutInflater.from(((JointAuthorizeServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext()).inflate(R.layout.__res_0x7f0d24e2, (ViewGroup) null);
        JointAuthorizeServiceImpl jointAuthorizeServiceImpl = (JointAuthorizeServiceImpl) aLambdaS948S0100000_11.l0;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        jointAuthorizeServiceImpl.initJointAuthView(view, c0jbe);
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        return ((SensitiveServiceImpl) aLambdaS948S0100000_11.l0).LJIIL().map(new ALambdaS948S0100000_11((SensitiveServiceImpl) aLambdaS948S0100000_11.l0, 170));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        String[] strArr = (String[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (strArr != null && strArr.length != 0) {
            C0JOR c0jorLJI = ((SensitiveServiceImpl) aLambdaS948S0100000_11.l0).LJI();
            String str = ((SensitiveServiceImpl) aLambdaS948S0100000_11.l0).LJI().LIZLLL;
            c0jorLJI.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c0jorLJI.LIZJ = str;
            return strArr;
        }
        throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.RESOURCE_UNREADY, "empty file", null), "empty file", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C479320IkB it = (C479320IkB) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((ShareRequester) aLambdaS948S0100000_11.l0).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start request share message v1, current: ");
        sb.append(System.currentTimeMillis());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        return ((ShareRequester) aLambdaS948S0100000_11.l0).LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(((ShareRequester) aLambdaS948S0100000_11.l0).LIZIZ, "wait signature generate timeout");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C477890Ihs it = (C477890Ihs) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((ShareRequester) aLambdaS948S0100000_11.l0).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start request share message v2, current: ");
        sb.append(System.currentTimeMillis());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        return ((ShareRequester) aLambdaS948S0100000_11.l0).LJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(((ShareRequester) aLambdaS948S0100000_11.l0).LIZIZ, "wait signature generate timeout");
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        String str = (String) param.data;
        if (str != null) {
            com.tt.option.share.ShareInfoModel shareInfoModel = (com.tt.option.share.ShareInfoModel) aLambdaS948S0100000_11.l0;
            shareInfoModel.imageUrl = str;
            return new NetResult(shareInfoModel, param.headers, param.errInfo);
        }
        return new NetResult(null, param.headers, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo metaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        C483820IrR.LJII(metaInfo.appId, ((InteractionGameLaunchScheduler) aLambdaS948S0100000_11.l0).getMApp().getUniqueId(), false, metaInfo.isGame, metaInfo.isSpecial);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i("InteractControl-IndependentStart", "user is not logged in");
        InteractControlViewManager interactControlViewManager = ((InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0).c;
        C0BL6<C0BL1> c0bl6 = new C0BL6<C0BL1>() { // from class: X.0BL5
            {
                InteractControlViewManager.DialogType dialogType = InteractControlViewManager.DialogType.LOGIN_GUIDE;
            }
        };
        InteractIndependentStartUseCase interactIndependentStartUseCase = (InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0;
        c0bl6.LIZIZ = new ALambdaS948S0100000_11(interactIndependentStartUseCase, 18);
        c0bl6.LIZJ = new ALambdaS948S0100000_11(interactIndependentStartUseCase, 19);
        interactControlViewManager.LIZIZ(c0bl6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(list, "list");
        return Chain.Companion.create().asList(new ALambdaS948S0100000_11(list, (List<? extends PkgReader>) 206)).each(new ALambdaS948S0100000_11((Function2) aLambdaS948S0100000_11.l0, 207));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((HostService) ((InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0).a.getService(HostService.class)).loginHostApp(new InteractIndependentStartUseCase.LoginCallback((InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return Chain.Companion.simple(obj2).LJIILIIL(new MultiChain(new Chain[]{((MultiOptional2) aLambdaS948S0100000_11.l0).LIZ(obj2), ((MultiOptional2) aLambdaS948S0100000_11.l0).LIZIZ(obj2)}, ((MultiOptional2) aLambdaS948S0100000_11.l0).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                ((ResultCallback) aLambdaS948S0100000_11.l0).onFailed(iIntValue, errMsg);
            } else {
                ((ResultCallback) aLambdaS948S0100000_11.l0).onFailed(1, errMsg);
            }
        } else {
            ((ResultCallback) aLambdaS948S0100000_11.l0).onSucceed();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (iIntValue == 0) {
            ((ResultCallback) aLambdaS948S0100000_11.l0).onSucceed();
        } else {
            ((ResultCallback) aLambdaS948S0100000_11.l0).onFailed(iIntValue, errMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            ((AddToUserFavoritesApiHandler) aLambdaS948S0100000_11.l0).callbackOk();
        } else {
            AddToUserFavoritesApiHandler addToUserFavoritesApiHandler = (AddToUserFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            addToUserFavoritesApiHandler.callbackData(addToUserFavoritesApiHandler.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        return ((JsRuntime) aLambdaS948S0100000_11.l0).exeInJsc("startWebGLGamePreloaded", new JsEngine.ScopeCallback() { // from class: com.bytedance.minigame.BdpUnityGameSdkServiceImpl$startWebGLGamePreloaded$2$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                BdpLogger.i(BdpUnityGameSdkServiceImpl.TAG, "WebGL startGame exe start");
                jsScopedContext.eval("startGame()", (String) null);
            }
        }).certain(new ALambdaS50S0000100_11(SystemClock.elapsedRealtime(), 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((UnityGameActivity) aLambdaS948S0100000_11.l0).mBdpAppContext.e.setMetaInfo(it.metaInfo);
        UnityGameActivity unityGameActivity = (UnityGameActivity) aLambdaS948S0100000_11.l0;
        unityGameActivity.requestAppInfoSuccess(unityGameActivity.mBdpAppContext.e);
        ((UnityGameActivity) aLambdaS948S0100000_11.l0).gameEngineInfo = C472290IXg.LIZIZ(it);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.loadAppConfig().map(new ALambdaS587S0200000_11((ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0, fileDao, 106));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unity game meta request finish, ");
        sb.append(((MiniAppFileDao) aLambdaS948S0100000_11.l0).metaInfo.source);
        BdpLogger.i("LaunchScheduler", StringBuilderCache.release(sb));
        return (MiniAppFileDao) aLambdaS948S0100000_11.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Chain.Companion companion = Chain.Companion;
        JSONObject query = ((SchemaInfo) aLambdaS948S0100000_11.l0).getQuery();
        if (query == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(query)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        return companion.simple(TuplesKt.to("", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((UnityGameActivityProxyHelper) aLambdaS948S0100000_11.l0).mBdpAppContext.e.setMetaInfo(it.metaInfo);
        UnityGameActivityProxyHelper unityGameActivityProxyHelper = (UnityGameActivityProxyHelper) aLambdaS948S0100000_11.l0;
        unityGameActivityProxyHelper.requestAppInfoSuccess(unityGameActivityProxyHelper.mBdpAppContext.e);
        ((UnityGameActivityProxyHelper) aLambdaS948S0100000_11.l0).gameEngineInfo = C472290IXg.LIZIZ(it);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        C2388691IWa it = (C2388691IWa) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        String routeId = ((BdpStartUpParam) aLambdaS948S0100000_11.l0).getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        bdpPageTimelineService.launchSuccess(routeId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        C1IWZ it = (C1IWZ) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        String routeId = ((BdpStartUpParam) aLambdaS948S0100000_11.l0).getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        bdpPageTimelineService.launchSuccess(routeId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS948S0100000_11.l0;
            gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppLaunch 2");
            return null;
        }
        GameJsCoreService gameJsCoreService2 = (GameJsCoreService) aLambdaS948S0100000_11.l0;
        gameJsCoreService2.mJsc.logError(gameJsCoreService2.getTAG(), "#startLoadAppLaunch 2 (error)", th);
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS948S0100000_11.l0;
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppLaunch 1");
        return ((GameJsCoreService) aLambdaS948S0100000_11.l0).waitStartAppServiceTaskPost().map(new ALambdaS948S0100000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, 25));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS948S0100000_11.l0;
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppLaunch 5");
        return (DataBuffer) it.getP2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String tag = ((RouterService) aLambdaS948S0100000_11.l0).getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open openMiniApp result=");
        sb.append((Boolean) obj);
        sb.append(", msg=");
        sb.append((String) obj2);
        BdpLogger.i(tag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Boolean result = (Boolean) obj;
        Intrinsics.checkNotNullExpressionValue(result, "result");
        if (result.booleanValue()) {
            ExtendOperateListener extendOperateListener = (ExtendOperateListener) aLambdaS948S0100000_11.l0;
            if (extendOperateListener != null) {
                extendOperateListener.onCompleted(ExtendOperateResult.Companion.createOK());
            }
        } else {
            ExtendOperateListener extendOperateListener2 = (ExtendOperateListener) aLambdaS948S0100000_11.l0;
            if (extendOperateListener2 != null) {
                extendOperateListener2.onCompleted(ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            ((com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler) aLambdaS948S0100000_11.l0).callbackOk();
        } else {
            com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler addToUserFavoritesApiHandler = (com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToUserFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            addToUserFavoritesApiHandler.callbackData(addToUserFavoritesApiHandler.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        DataBuffer data = (DataBuffer) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS948S0100000_11.l0;
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppLaunch 6");
        return ((GameJsCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime().join(new ALambdaS587S0200000_11(data, (GameJsCoreService) aLambdaS948S0100000_11.l0, 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult res = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.isSuccess()) {
            ((ApiGetCloudStorageByRelationHandler) aLambdaS948S0100000_11.l0).callbackOk(new SandboxJsonObject((JSONObject) res.getData()));
        } else {
            ApiGetCloudStorageByRelationHandler apiGetCloudStorageByRelationHandler = (ApiGetCloudStorageByRelationHandler) aLambdaS948S0100000_11.l0;
            apiGetCloudStorageByRelationHandler.callbackData(CallbackDataHelper.buildErrorResult(apiGetCloudStorageByRelationHandler.getApiName(), res, "getUserCloudStorageByRelation"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult res = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.isSuccess()) {
            ((ApiGetUserCloudStorageHandler) aLambdaS948S0100000_11.l0).callbackOk(new SandboxJsonObject((JSONObject) res.getData()));
        } else {
            ApiGetUserCloudStorageHandler apiGetUserCloudStorageHandler = (ApiGetUserCloudStorageHandler) aLambdaS948S0100000_11.l0;
            apiGetUserCloudStorageHandler.callbackData(CallbackDataHelper.buildErrorResult(apiGetUserCloudStorageHandler.getApiName(), res, "getUserCloudStorage"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        BaseOperateResult res = (BaseOperateResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.isSuccess()) {
            ((ApiRemoveUserCloudStorageHandler) aLambdaS948S0100000_11.l0).callbackOk();
        } else {
            ApiRemoveUserCloudStorageHandler apiRemoveUserCloudStorageHandler = (ApiRemoveUserCloudStorageHandler) aLambdaS948S0100000_11.l0;
            apiRemoveUserCloudStorageHandler.callbackData(CallbackDataHelper.buildErrorResult(apiRemoveUserCloudStorageHandler.getApiName(), res, "removeUserCloudStorage"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        BaseOperateResult res = (BaseOperateResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.isSuccess()) {
            ((ApiSetUserCloudStorageHandler) aLambdaS948S0100000_11.l0).callbackOk();
        } else {
            ApiSetUserCloudStorageHandler apiSetUserCloudStorageHandler = (ApiSetUserCloudStorageHandler) aLambdaS948S0100000_11.l0;
            apiSetUserCloudStorageHandler.callbackData(CallbackDataHelper.buildErrorResult(apiSetUserCloudStorageHandler.getApiName(), res, "setUserCloudStorage"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String result = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(result, "success")) {
            ((ShowRevisitGuideApiHandler) aLambdaS948S0100000_11.l0).callbackOk();
        } else if (Intrinsics.areEqual(result, "err_no_impl")) {
            ((ShowRevisitGuideApiHandler) aLambdaS948S0100000_11.l0).callbackNoSuchImpl();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        TimeMeter time = (TimeMeter) obj;
        JsRuntime jsRuntime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        ((UnityNativeGameAbility) aLambdaS948S0100000_11.l0).jsConfigResult.setValueIfAbsent(new Pair<>(Boolean.TRUE, jsRuntime));
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "js env load succeed!");
        ((UnityNativeGameAbility) aLambdaS948S0100000_11.l0).jsLoadSucceedCallback.invoke(time);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Throwable) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter((TimeMeter) obj2, "<anonymous parameter 1>");
        ((UnityNativeGameAbility) aLambdaS948S0100000_11.l0).jsConfigResult.setValueIfAbsent(new Pair<>(Boolean.FALSE, null));
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "js env load failed!");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ((C484670Iso) aLambdaS948S0100000_11.l0).e.setMetaInfo(fileDao.metaInfo);
        BdpLogger.i("InteractionMetaController", "#requestGameMeta (2. load fileDao success)");
        return fileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        UnityNativeGameAbility unityNativeGameAbility;
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!((UnityNativeAssertManager) aLambdaS948S0100000_11.l0).pkgLoadSucceed && (unityNativeGameAbility = ((UnityNativeAssertManager) aLambdaS948S0100000_11.l0).unityNativeGameAbility) != null) {
            unityNativeGameAbility.openWindow$unity_basic_release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        final Flow join = (Flow) obj;
        AbsStarkPipeline it = (AbsStarkPipeline) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((UnityNativeAssertManager) aLambdaS948S0100000_11.l0).getAppContext().getService(MpTimeLineReporterService.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final UnityNativeAssertManager unityNativeAssertManager = (UnityNativeAssertManager) aLambdaS948S0100000_11.l0;
        mpTimeLineReporterService.addPoint("request_ttpkg_begin", jCurrentTimeMillis, jElapsedRealtime, new Callable() { // from class: com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager$start$2$1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                String strCreateFailure;
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("name", "__APP__");
                extraBuilder.kv("request_type", 0);
                try {
                    strCreateFailure = unityNativeAssertManager.getFileDao().metaInfo.getPkgList().get(0).getPaths().get(0);
                    Result.m1866constructorimpl(strCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.nat.pip1.UnityNativeAssertManager$start$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    strCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(strCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(strCreateFailure) != null) {
                    strCreateFailure = "";
                }
                extraBuilder.kv("url", strCreateFailure);
                extraBuilder.kv("pkg_compress_type", 1);
                return extraBuilder.build();
            }
        });
        return Chain.Companion.simple(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        TimeMeter time = (TimeMeter) obj;
        JsRuntime jsRuntime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        ((UnityWebGlGameAbility) aLambdaS948S0100000_11.l0).jsCoreLoadSuccess.invoke(time);
        ((UnityWebGlGameAbility) aLambdaS948S0100000_11.l0).fpsMonitor((TMGRuntime) jsRuntime);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (((UnityGameWebGLPrePackageLoadLauncher) aLambdaS948S0100000_11.l0).jsRuntime.LJIILLIIL.containsKey("__APP_UNITY_WEBGL_BUNDLE__")) {
            BdpLogger.i("UnityGameWebGLPrePackageLoadLauncher", "preload unity early quit, bundle already loaded");
            join.canceled();
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        final UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher = (UnityGameWebGLPrePackageLoadLauncher) aLambdaS948S0100000_11.l0;
        return unityGameWebGLPrePackageLoadLauncher.jsRuntime.exeInJsc("preload bundle register sc config", new JsEngine.ScopeCallback() { // from class: com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher$launchWebGL$2$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                JsObject jsObjectCreateObject = jsScopedContext.createObject();
                jsObjectCreateObject.set("appId", unityGameWebGLPrePackageLoadLauncher.miniAppFileDao.metaInfo.appId);
                jsScopedContext.global().set("nativeSCConfig", jsObjectCreateObject);
            }
        }).certain(AFLambdaS473S0000000_11.get$arr$(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        T t2 = param.data;
        if (t2 != 0) {
            ((SimpleDataFetchListener) aLambdaS948S0100000_11.l0).onCompleted(DataFetchResult.Companion.createOK(t2));
        } else {
            ((SimpleDataFetchListener) aLambdaS948S0100000_11.l0).onCompleted(NetResultHelper.convertDataServerError(param.errInfo));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        boolean zIsSideMenuInMainPageSync = false;
        if (!((MiniGameLiveCastService) ((BdpAppContext) aLambdaS948S0100000_11.l0).getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            try {
                zIsSideMenuInMainPageSync = C485620IuL.LIZLLL().isSideMenuInMainPageSync();
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "issidmen1inmaipagsy", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            }
        }
        return Chain.Companion.simple(Boolean.valueOf(zIsSideMenuInMainPageSync));
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return Chain.Companion.create().map(new ALambdaS163S0110000_11(zBooleanValue, (BdpAppContext) aLambdaS948S0100000_11.l0, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$335(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        GetCollectListModel getCollectListModel = (GetCollectListModel) param.data;
        if (getCollectListModel != null) {
            return DataFetchResult.Companion.createOK(new FavoriteService.GetFavoritesResult(getCollectListModel._rawJson_));
        }
        return ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS948S0100000_11.l0).transToFailResult(param.errInfo, new ALambdaS842S0100000_11(param, (NetResult<C475990Ieo>) 369));
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        T t2 = param.data;
        if (t2 != 0) {
            return DataFetchResult.Companion.createOK(t2);
        }
        return ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS948S0100000_11.l0).transToFailResult(param.errInfo, new ALambdaS842S0100000_11(param, (NetResult<C475990Ieo>) 370));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        T t2 = param.data;
        if (t2 != 0) {
            return DataFetchResult.Companion.createOK(t2);
        }
        return ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS948S0100000_11.l0).transToFailResult(param.errInfo, new ALambdaS842S0100000_11(param, (NetResult<C475990Ieo>) 371));
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            BdpAppContext appContext = ((LaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext();
            String str = miniAppMetaInfo.version;
            String version = ((LaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getVersion();
            int i = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new C0IZ1(appContext, str, version), ThreadPools.backGround(), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            BdpAppContext appContext = ((LaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext();
            String str = miniAppMetaInfo.version;
            String version = ((LaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getVersion();
            int i = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new C0IZ1(appContext, str, version), ThreadPools.backGround(), true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$344(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        GetUserCloudStorageModel getUserCloudStorageModel = (GetUserCloudStorageModel) netResult.data;
        if (getUserCloudStorageModel != null) {
            return DataFetchResult.Companion.createOK(new JSONObject(getUserCloudStorageModel.data));
        }
        ErrorInfo errorInfo = netResult.errInfo;
        if (errorInfo.tr instanceof ReqParamError) {
            C477560IhL.LIZ(errorInfo.msg, ((OpenDataServiceImpl) aLambdaS948S0100000_11.l0).getAppContext());
        }
        return com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.NetResultHelper.convertDataServerError(errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        if (netResult.data != 0) {
            return BaseOperateResult.Companion.createOK();
        }
        ErrorInfo errorInfo = netResult.errInfo;
        if (errorInfo.tr instanceof ReqParamError) {
            C477560IhL.LIZ(errorInfo.msg, ((OpenDataServiceImpl) aLambdaS948S0100000_11.l0).getAppContext());
        }
        return com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.NetResultHelper.convertBaseServerError(netResult.errInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$346(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        GetUserCloudStorageByRelationModel getUserCloudStorageByRelationModel = (GetUserCloudStorageByRelationModel) netResult.data;
        if (getUserCloudStorageByRelationModel != null) {
            return DataFetchResult.Companion.createOK(new JSONObject(getUserCloudStorageByRelationModel.data));
        }
        ErrorInfo errorInfo = netResult.errInfo;
        if (errorInfo.tr instanceof ReqParamError) {
            C477560IhL.LIZ(errorInfo.msg, ((OpenDataServiceImpl) aLambdaS948S0100000_11.l0).getAppContext());
        }
        return com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.NetResultHelper.convertDataServerError(errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        if (netResult.data != 0) {
            return BaseOperateResult.Companion.createOK();
        }
        ErrorInfo errorInfo = netResult.errInfo;
        if (errorInfo.tr instanceof ReqParamError) {
            C477560IhL.LIZ(errorInfo.msg, ((OpenDataServiceImpl) aLambdaS948S0100000_11.l0).getAppContext());
        }
        return com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.NetResultHelper.convertBaseServerError(errorInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        return new NetResult(null, null, new HashMap(), ((RankListRequester) aLambdaS948S0100000_11.l0).createErrorInfo(null, null, null, tr));
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        return new NetResult(null, null, new HashMap(), ((RankListRequester) aLambdaS948S0100000_11.l0).createErrorInfo(null, null, null, tr));
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws MetaInvalidEvent {
        Flow map = (Flow) obj;
        MiniAppMetaInfo meta = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(meta, "meta");
        ErrorCode.META metaCheckMetaValid = MiniAppMetaLoader.checkMetaValid(((MiniAppAppRouterServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext(), meta);
        if (metaCheckMetaValid == null) {
            return meta;
        }
        throw new MetaInvalidEvent(meta, metaCheckMetaValid, "check meta is invalid", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        MetaInvalidEvent it = (MetaInvalidEvent) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ExtendOperateListener extendOperateListener = (ExtendOperateListener) aLambdaS948S0100000_11.l0;
        ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request navigateApp appInfo invalid, ");
        sb.append(it.errorCode);
        extendOperateListener.onCompleted(companion.createInternalError(StringBuilderCache.release(sb)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Boolean result = (Boolean) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullExpressionValue(result, "result");
        if (result.booleanValue()) {
            ExtendOperateListener extendOperateListener = (ExtendOperateListener) aLambdaS948S0100000_11.l0;
            if (extendOperateListener != null) {
                extendOperateListener.onCompleted(ExtendOperateResult.Companion.createOK());
            }
        } else {
            ExtendOperateListener extendOperateListener2 = (ExtendOperateListener) aLambdaS948S0100000_11.l0;
            if (extendOperateListener2 != null) {
                ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
                if (str == null) {
                    str = "unknown error";
                }
                extendOperateListener2.onCompleted(companion.createInternalError(str));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            return ((GameJsCoreService) aLambdaS948S0100000_11.l0).mJsc.sendStringDataToJsCore("onAppEnterBackground", "{}", (Integer) null, (Long) 3L);
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((String) obj2, "<anonymous parameter 1>");
        if (iIntValue == DefLocalErrorCode.success.code) {
            str = "订阅成功";
        } else {
            str = "订阅失败";
        }
        ((IpcBaseCallback) aLambdaS948S0100000_11.l0).onResponse(iIntValue, str, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((String) obj2, "<anonymous parameter 1>");
        if (iIntValue == DefLocalErrorCode.success.code) {
            str = "取消订阅成功";
        } else {
            str = "取消订阅失败";
        }
        ((IpcBaseCallback) aLambdaS948S0100000_11.l0).onResponse(iIntValue, str, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.sendStringDataToJsCore("audioInterruptionBegin", "{}", (Integer) null, (Long) 3L);
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.sendStringDataToJsCore("audioInterruptionEnd", "{}", (Integer) null, (Long) 3L);
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().setMetaInfo(fileDao.metaInfo);
        return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime().map(new ALambdaS587S0200000_11(fileDao, (JscCoreService) aLambdaS948S0100000_11.l0, 165));
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        return ((PkgSources) ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(PkgSources.class)).loadMiniGameFileDao().join(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 378)).certain(AFLambdaS473S0000000_11.get$arr$(13));
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            JscCoreService jscCoreService = (JscCoreService) aLambdaS948S0100000_11.l0;
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 2");
            return null;
        }
        JscCoreService jscCoreService2 = (JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService2.mJsc.logError(jscCoreService2.getTAG(), "#startLoadAppLaunch 2 (error)", th);
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        JscCoreService jscCoreService = (JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 1");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).waitStartGameServiceTaskPost().map(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 380));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        JscCoreService jscCoreService = (JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 5");
        return (String) it.getP2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String data = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        JscCoreService jscCoreService = (JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 6");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.sendStringDataToJsCore("onAppLaunch", data, (Long) 1L, (Function0<Unit>) new ALambdaS842S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 414));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((GameJsCoreService) aLambdaS948S0100000_11.l0).loadStartAppLaunchTask().start();
        return Chain.Companion.create().waitIfAbsent(((GameJsCoreService) aLambdaS948S0100000_11.l0).mStartAppLaunchPostResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        BdpLogger.d(((JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "unity---- meta ready start");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).metaReady();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        BdpLogger.d(((JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "unity---- setup engine start");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).setupEngine();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("jscReady lock");
        return chainCreate.joinIfAbsent(((TMIRuntime) aLambdaS948S0100000_11.l0).getMJscLoadValue(), new ALambdaS94S0100100_11((TMIRuntime) aLambdaS948S0100000_11.l0, jLongValue, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((GameJsCoreService) aLambdaS948S0100000_11.l0).loadStartAppServiceTask().start();
        return Chain.Companion.create().waitIfAbsent(((GameJsCoreService) aLambdaS948S0100000_11.l0).mStartAppServicePostResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.sendStringDataToJsCore("onAppEnterBackground", "{}", (Integer) null, (Long) 3L);
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String data = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        return ((JscCoreService) aLambdaS948S0100000_11.l0).mJsc.sendStringDataToJsCore("onAppEnterForeground", data, (Long) 3L, (Function0<Unit>) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String data = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        return JsRuntimeService.sendStringDataToJsCore$default(((JscCoreService) aLambdaS948S0100000_11.l0).mJsc, "onAppLaunch", data, (Long) 5L, (Function0) null, 8, (Object) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!((InteractJsRuntimeService) aLambdaS948S0100000_11.l0).getHasInit()) {
            throw new Event("must call initJsRuntime first");
        }
        throw new Event("appContext is destroyed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow combine = (Flow) obj;
        MultiResult.Multi3 result = (MultiResult.Multi3) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(result, "result");
        Throwable th = (Throwable) result.getP1();
        if (th == null) {
            Throwable th2 = (Throwable) result.getP2();
            if (th2 == null) {
                Throwable th3 = (Throwable) result.getP3();
                if (th3 == null) {
                    return (TMGRuntime) aLambdaS948S0100000_11.l0;
                }
                throw th3;
            }
            throw th2;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((JscCoreService) aLambdaS948S0100000_11.l0).loadStartAppLaunchTask().start();
        return Chain.Companion.create().waitIfAbsent(((JscCoreService) aLambdaS948S0100000_11.l0).mStartAppLaunchPostResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            if (!NormalGameRuntimeCache.LJFF) {
                return null;
            }
            ((TMGRuntime) aLambdaS948S0100000_11.l0).LJIILLIIL.clear();
            TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS948S0100000_11.l0;
            tMGRuntime.LJIIZILJ = 0L;
            return tMGRuntime;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        TMGRuntime tMGRuntime = (TMGRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (tMGRuntime != null) {
            tMGRuntime.bindMiniFileDao((MiniAppFileDao) aLambdaS948S0100000_11.l0);
            LinkedHashMap<String, TMGRuntime> linkedHashMap = NormalGameRuntimeCache.LJIIIIZZ;
            MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS948S0100000_11.l0;
            synchronized (linkedHashMap) {
                linkedHashMap.put(miniAppFileDao.cachePkgId, tMGRuntime);
            }
            return tMGRuntime;
        }
        throw new CancelEvent("not support predefine");
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        PkgReader it = (PkgReader) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.waitDecoderFinish().map(new ALambdaS587S0200000_11((SchemaInfo) aLambdaS948S0100000_11.l0, it, 180));
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        final MiniAppMetaInfo miniAppMetaInfo;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS948S0100000_11.l0;
        MiniAppFileDao miniAppFileDao = tMGRuntime.LJIL;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null) {
            String srcString = EnumJsType.PluginGroup.INSTANCE.toSrcString();
            final TMGRuntime tMGRuntime2 = (TMGRuntime) aLambdaS948S0100000_11.l0;
            return tMGRuntime.exeJsTaskIfNot(srcString, new JsEngine.ScopeCallback() { // from class: X.0IXA
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    BdpLogger.i("TMGRuntime", "setPluginGroup");
                    for (XPluginPkgInfo xPluginPkgInfo : miniAppMetaInfo.LJI()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setPluginGroup, id: ");
                        sb.append(xPluginPkgInfo.LIZ().id);
                        sb.append(", checksum: ");
                        sb.append(xPluginPkgInfo.LIZ().checksum);
                        BdpLogger.i("TMGRuntime", StringBuilderCache.release(sb));
                    }
                    UniApp uniApp = tMGRuntime2.getUniApp();
                    if (uniApp != null) {
                        uniApp.setPluginGroup(miniAppMetaInfo.LJIIIZ().pluginGroup, false);
                    }
                }
            });
        }
        Chain chainSimple = Chain.Companion.simple(null);
        BdpLogger.e("TMGRuntime", "metaInfo is null, will not register plugin");
        return chainSimple;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        BdpLogger.i("TMGRuntime", "mgl--- setupEngine waitBindSurface ready");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS948S0100000_11.l0;
        return tMGRuntime.exeInJsc("setupEngine", new JsEngine.ScopeCallback() { // from class: X.0IWV
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                BdpLogger.i("TMGRuntime", "mgl--- setupEngine exe start");
                int i = C0IWW.LIZ[tMGRuntime.LJFF.getEngineType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            jsScopedContext.eval("setupEngine();", (String) null);
                        }
                    } else {
                        jsScopedContext.eval("setupEngine('sonic');", (String) null);
                    }
                } else {
                    jsScopedContext.eval("setupEngine('krypton');", (String) null);
                }
                jsScopedContext.pop();
                BdpLogger.i("TMGRuntime", "mgl--- setupEngine exe end");
            }
        }).certain(new ALambdaS101S0100100_11((TMGRuntime) aLambdaS948S0100000_11.l0, jElapsedRealtime, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            if (MiniGamePreloadAB.LIZ()) {
                final TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS948S0100000_11.l0;
                BdpPool.runOnMainQuickly(new Runnable() { // from class: X.0IWX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        tMGRuntime.LJI(true);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap<String, TMGRuntime> linkedHashMap = UnityGameRuntimeCache.LJII;
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS948S0100000_11.l0;
        synchronized (linkedHashMap) {
            for (Map.Entry<String, TMGRuntime> entry : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), miniAppFileDao.cachePkgId)) {
                    return entry.getValue();
                }
            }
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            CommonEventHelper.mpAsyncApply(((InteractLaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext(), miniAppMetaInfo.version, ((InteractLaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getVersion());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((TMGRuntime) aLambdaS948S0100000_11.l0).exeInJsc("", new JsEngine.ScopeCallback() { // from class: X.0IWT
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                jsScopedContext.eval("if(typeof __tt_reset_preloaded_unity_webgl_bundle_data__ == 'function'){__tt_reset_preloaded_unity_webgl_bundle_data__();}", (String) null);
                UnityGameRuntimeCache.LJ = jsScopedContext.popBoolean();
            }
        }).map(new ALambdaS948S0100000_11((TMGRuntime) aLambdaS948S0100000_11.l0, 430));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        TMGRuntime tMGRuntime = (TMGRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (tMGRuntime != null) {
            tMGRuntime.bindMiniFileDao((MiniAppFileDao) aLambdaS948S0100000_11.l0);
            LinkedHashMap<String, TMGRuntime> linkedHashMap = UnityGameRuntimeCache.LJII;
            MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS948S0100000_11.l0;
            synchronized (linkedHashMap) {
                linkedHashMap.put(miniAppFileDao.cachePkgId, tMGRuntime);
            }
            return tMGRuntime;
        }
        throw new CancelEvent("not support unity predefine");
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ().updateInstallSuccess();
        ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().i("GameLaunchScheduler", "#requestMiniGameMetaPkg (6. startLoadPkgAndConfig success)");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().e("GameLaunchScheduler", "#requestMiniGameMetaPkg (catch error)", it);
        if (it instanceof MetaInvalidEvent) {
            MiniAppSettingsHelper.updateSettings("miniapp_meta_invalid", false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        it.getSecond();
        BdpLogger.d("GameLaunchScheduler", "mini_game_meta_log sendAppLaunch 1");
        ((LaunchInfoService) ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getService(LaunchInfoService.class)).initColdLaunchOption(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.d("GameLaunchScheduler", "mini_game_meta_log sendAppLaunch 2");
        return ((JscCoreService) ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getService(JscCoreService.class)).loadStartAppLaunchTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        ErrorCodeEvent errorCodeEvent;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.d("GameLaunchScheduler", "mini_game_meta_log sendAppLaunch 5");
        if (it instanceof ErrorCodeEvent) {
            errorCodeEvent = (ErrorCodeEvent) it;
        } else {
            errorCodeEvent = new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "miniapp startup error", it, null);
        }
        ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ().startUpError(errorCodeEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        GameEnginePushStreamCaster gameEnginePushStreamCaster = (GameEnginePushStreamCaster) aLambdaS948S0100000_11.l0;
        synchronized (gameEnginePushStreamCaster.LIZLLL) {
            if (!gameEnginePushStreamCaster.LJ) {
                return Chain.Companion.simple(null);
            }
            return ((GameEnginePushStreamCaster) aLambdaS948S0100000_11.l0).LIZJ();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        MiniGameLiveCastService miniGameLiveCastService;
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0;
        synchronized (miniGameLiveCastWrapper.LJIIIZ) {
            miniGameLiveCastWrapper.LJIIIIZZ = LiveCastStatus.PAUSED;
        }
        BdpAppContext bdpAppContext = ((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LJIIL;
        if (bdpAppContext != null && (miniGameLiveCastService = (MiniGameLiveCastService) bdpAppContext.getService(MiniGameLiveCastService.class)) != null) {
            miniGameLiveCastService.hideCastFloatDialog();
        }
        ((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LIZ(AFLambdaS364S0000000_11.get$arr$(67));
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        MiniGameLiveCastService miniGameLiveCastService;
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0;
        synchronized (miniGameLiveCastWrapper.LJIIIZ) {
            miniGameLiveCastWrapper.LJIIIIZZ = LiveCastStatus.CASTING;
        }
        BdpAppContext bdpAppContext = ((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LJIIL;
        if (bdpAppContext != null && (miniGameLiveCastService = (MiniGameLiveCastService) bdpAppContext.getService(MiniGameLiveCastService.class)) != null) {
            miniGameLiveCastService.resumeCastFloatDialog();
        }
        ((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LIZ(AFLambdaS364S0000000_11.get$arr$(68));
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        WindowCaptureCaster windowCaptureCaster = (WindowCaptureCaster) aLambdaS948S0100000_11.l0;
        synchronized (windowCaptureCaster.LIZLLL) {
            if (!windowCaptureCaster.LJ) {
                return Chain.Companion.simple(null);
            }
            return ((WindowCaptureCaster) aLambdaS948S0100000_11.l0).LIZJ();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        int i = ((WindowCaptureFrameReader) aLambdaS948S0100000_11.l0).LJIIJJI;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(0);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$466(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        String str = (String) param.data;
        if (str != null) {
            ShareInfoModel shareInfoModel = (ShareInfoModel) aLambdaS948S0100000_11.l0;
            shareInfoModel.imageUrl = str;
            return new NetResult(shareInfoModel, param.headers, param.errInfo);
        }
        return new NetResult(null, param.headers, param.errInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$470(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppPkgInfo pkgInfo = (MiniAppPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        T t2 = ((Ref.ObjectRef) aLambdaS948S0100000_11.l0).element;
        Intrinsics.checkNotNull(t2);
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) t2;
        if (miniAppFileDao.getPkgFile(pkgInfo).exists()) {
            return Chain.Companion.simple(null);
        }
        return miniAppFileDao.createPkgReader(pkgInfo).waitDecoderFinish().map(new ALambdaS948S0100000_11(miniAppFileDao, 469));
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws BlankScreenUtil.StopEvent {
        Flow map = (Flow) obj;
        Bitmap scaledBitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(scaledBitmap, "scaledBitmap");
        C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS948S0100000_11.l0;
        if (!c473820IbJ.LIZJ && !c473820IbJ.LIZLLL) {
            BdpLogger.i("BlankScreenUtil", "无白屏或半白屏问题，取消后续任务");
            throw new BlankScreenUtil.StopEvent((C473820IbJ) aLambdaS948S0100000_11.l0);
        }
        return scaledBitmap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        int iIntValue;
        Flow map = (Flow) obj;
        DataFetchResult res = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.isSuccess()) {
            ((UNBridgeContext) aLambdaS948S0100000_11.l0).callBackResult((JSONObject) res.getData());
        } else {
            UNBridgeContext uNBridgeContext = (UNBridgeContext) aLambdaS948S0100000_11.l0;
            Integer netErrorCode = res.getNetErrorCode();
            if (netErrorCode != null) {
                iIntValue = netErrorCode.intValue();
            } else {
                iIntValue = -1;
            }
            uNBridgeContext.callBackFailed(iIntValue, res.getErrMsg());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            ((InterfaceC494520JKt) aLambdaS948S0100000_11.l0).onSuccess();
        } else {
            InterfaceC494520JKt interfaceC494520JKt = (InterfaceC494520JKt) aLambdaS948S0100000_11.l0;
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "unknown error";
            }
            interfaceC494520JKt.onFail(errMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            ((InterfaceC494520JKt) aLambdaS948S0100000_11.l0).onSuccess();
        } else {
            InterfaceC494520JKt interfaceC494520JKt = (InterfaceC494520JKt) aLambdaS948S0100000_11.l0;
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "unknown error";
            }
            interfaceC494520JKt.onFail(errMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String status = (String) obj2;
        Intrinsics.checkNotNullParameter(status, "status");
        Bundle bundle = new Bundle();
        bundle.putBoolean("anchorResult", zBooleanValue);
        bundle.putString("status", status);
        ((IpcBaseCallback) aLambdaS948S0100000_11.l0).onResponse(100, null, bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        UnisusIniter.LIZJ((Application) aLambdaS948S0100000_11.l0);
        MiniAppCloudSync.init((Application) aLambdaS948S0100000_11.l0, true, false);
        MiniAppBaseBundleManager.INSTANCE.init((Application) aLambdaS948S0100000_11.l0, true);
        MiniAppSettingsHelper.updateSettings("init_cloud", false, false, BdpSdkSettingsOptV1AB.LIZ("upt_app_from_cloud_init_on_main"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig xPluginAppConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(xPluginAppConfig, "xPluginAppConfig");
        if (xPluginAppConfig.isPagePathValid(((PluginManager.PluginEntry) aLambdaS948S0100000_11.l0).getXPluginPath())) {
            return null;
        }
        return new C483960Irf(1007, "not found xPlugin path!");
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            InnerEventHelper.mpAsyncApply(((com.tt.miniapp.business.launch.LaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext(), miniAppMetaInfo.version, ((com.tt.miniapp.business.launch.LaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getVersion());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            InnerEventHelper.mpAsyncApply(((com.tt.miniapp.business.launch.LaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext(), miniAppMetaInfo.version, ((com.tt.miniapp.business.launch.LaunchAppServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getVersion());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws MetaInvalidEvent {
        Flow map = (Flow) obj;
        MiniAppMetaInfo meta = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(meta, "meta");
        ErrorCode.META metaCheckMetaValid = MiniAppMetaLoader.checkMetaValid(((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext(), meta);
        if (metaCheckMetaValid == null) {
            return meta;
        }
        throw new MetaInvalidEvent(meta, metaCheckMetaValid, "check meta is invalid", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        MetaInvalidEvent it = (MetaInvalidEvent) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ExtendOperateListener extendOperateListener = (ExtendOperateListener) aLambdaS948S0100000_11.l0;
        ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request navigateApp appInfo invalid, ");
        sb.append(it.errorCode);
        extendOperateListener.onCompleted(companion.createInternalError(StringBuilderCache.release(sb)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (zBooleanValue) {
            CharSequence text = ((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext().getText(R.string.__res_0x7f1159f0);
            Intrinsics.checkNotNullExpressionValue(text, "appContext.applicationCo…pp_m_live_cast_pause_tip)");
            DuxToast.showText(((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext(), text, 17, 0, 0, 0, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        BdpHandler mJsThreadHandler;
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null && (mJsThreadHandler = ((JsRuntime) aLambdaS948S0100000_11.l0).getMJsThreadHandler()) != null) {
            final JsRuntime jsRuntime = (JsRuntime) aLambdaS948S0100000_11.l0;
            mJsThreadHandler.getLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.tt.miniapp.jsbridge.JsRuntime$flushCodeCache$1$2$1
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    JsEngine mJsEngine = jsRuntime.getMJsEngine();
                    Intrinsics.checkNotNull(mJsEngine);
                    mJsEngine.flushCodeCache(true);
                    return false;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((JsRuntime) aLambdaS948S0100000_11.l0).setupThread();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("jscReady wait result");
        return chainCreate.waitIfAbsent(((JsRuntime) aLambdaS948S0100000_11.l0).getMJscLoadValue()).map(new ALambdaS948S0100000_11((JsRuntime) aLambdaS948S0100000_11.l0, 525));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        JsRuntime jsRuntime = (JsRuntime) aLambdaS948S0100000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#release (catch error) jsc=");
        sb.append((JsRuntime) aLambdaS948S0100000_11.l0);
        jsRuntime.logError("JsRuntime", StringBuilderCache.release(sb), tr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((AbsPkgSource) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(AbsPkgSource.class)).loadMiniAppFileDao().map(new ALambdaS948S0100000_11((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0, 52));
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((PageTimeline) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(PageTimeline.class)).coldStartupLineUpEnd();
        ((LineUpService) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(LineUpService.class)).isLaunchLiningUp = false;
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).dispatchAppConfigReady((AppConfig) it.getSecond());
        return (MiniAppFileDao) it.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 2");
            return null;
        }
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService2 = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService2.mJsc.logError(jscCoreService2.getTAG(), "#startLoadAppLaunch 2 (error)", th);
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 1");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).waitStartAppServiceTaskPost().map(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 540));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 5");
        return (DataBuffer) it.getP2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        DataBuffer data = (DataBuffer) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 6");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime().join(new ALambdaS587S0200000_11(data, (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 217));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((AbsPkgSource) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(AbsPkgSource.class)).loadMiniAppFileDaoAndConfig("").map(new ALambdaS948S0100000_11((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0, 54));
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            BdpLogger.i(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "sendAppEnterBackground");
            return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.sendStringDataToJsCore("onAppEnterBackground", "{}", (Integer) null, (Long) 3L);
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        DataBuffer data = (DataBuffer) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        BdpLogger.i(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "sendAppEnterForeground");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.sendBufferDataToJsCore(data, 3L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        String dependJs = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(dependJs, "dependJs");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.postJsFileIfNot(dependJs, 2L).map(AFLambdaS424S0000000_11.get$arr$(198));
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JSONObject data = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).checkAndJoinIndustrySdkReady().map(new ALambdaS948S0100000_11(data, 556));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        String appServicePath = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(appServicePath, "appServicePath");
        return JsRuntimeService.exeJsFileIfNot$default(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc, appServicePath, 2L, false, null, 12, null).map((JscCoreService$sendOnAppRoute$7$2$2$1) new Function2<Flow, Throwable, Throwable>() { // from class: com.tt.miniapp.jsbridge.JscCoreService$sendOnAppRoute$7$2$2$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Throwable th) throws Throwable {
                Flow map = flow;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                if (th2 == null) {
                    return null;
                }
                throw th2;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((InteractViewService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractViewService.class)).initNativeViewLayout();
        ((InteractViewService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractViewService.class)).initVConsoleView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        List appServicePaths = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(appServicePaths, "appServicePaths");
        return JsRuntimeService.exeJsFileIfNot$default(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc, (String) appServicePaths.get(0), null, false, null, 14, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "start wait appLaunch route finish.");
        return Chain.Companion.create().waitIfAbsent(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mFirstRouteResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).loadStartAppLaunchTask().start();
        return Chain.Companion.create().waitIfAbsent(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mStartAppLaunchPostResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).loadStartAppServiceTask().start();
        return Chain.Companion.create().waitIfAbsent(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mStartAppServicePostResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            ((ISonicResolver) aLambdaS948S0100000_11.l0).resolve(bArr, 0, bArr.length);
        } else {
            File file = asyncData.file;
            if (file != null) {
                ((ISonicResolver) aLambdaS948S0100000_11.l0).resolve(file);
            } else {
                ISonicResolver iSonicResolver = (ISonicResolver) aLambdaS948S0100000_11.l0;
                IOException iOException = asyncData.err;
                if (iOException == null) {
                    iOException = new IOException("Impossibility, need to check code.");
                }
                iSonicResolver.reject(iOException);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            ((ISonicResolver) aLambdaS948S0100000_11.l0).resolve(bArr, 0, bArr.length);
        } else {
            File file = asyncData.file;
            if (file != null) {
                ((ISonicResolver) aLambdaS948S0100000_11.l0).resolve(file);
            } else {
                ISonicResolver iSonicResolver = (ISonicResolver) aLambdaS948S0100000_11.l0;
                IOException iOException = asyncData.err;
                if (iOException == null) {
                    iOException = new IOException("Impossibility, need to check code.");
                }
                iSonicResolver.reject(iOException);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        MiniAppJsRuntimeService miniAppJsRuntimeService = (MiniAppJsRuntimeService) aLambdaS948S0100000_11.l0;
        miniAppJsRuntimeService.logInfo(miniAppJsRuntimeService.getTAG(), "#JsRuntime got jsc object.");
        if (!((MiniAppJsRuntimeService) aLambdaS948S0100000_11.l0).getAppContext().isDestroyed()) {
            return jsc;
        }
        jsc.release();
        throw new Event("appContext is destroyed3");
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (IndustrySDKLazyLoadAB.LIZIZ(fileDao.metaInfo, ((TMARuntime) aLambdaS948S0100000_11.l0).baseBundle.getBaseBundleModel().getVersionInfo())) {
            return ((TMARuntime) aLambdaS948S0100000_11.l0).loadIndustrySdk();
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        final MiniAppMetaInfo miniAppMetaInfo;
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniAppFileDao bindFileDao = ((TMARuntime) aLambdaS948S0100000_11.l0).getBindFileDao();
        if (bindFileDao != null && (miniAppMetaInfo = bindFileDao.metaInfo) != null) {
            TMARuntime tMARuntime = (TMARuntime) aLambdaS948S0100000_11.l0;
            String srcString = EnumJsType.PluginGroup.INSTANCE.toSrcString();
            final TMARuntime tMARuntime2 = (TMARuntime) aLambdaS948S0100000_11.l0;
            return tMARuntime.exeJsTaskIfNot(srcString, new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.TMARuntime$prepareEnv$1$1
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    UniApp uniApp = tMARuntime2.getUniApp();
                    if (uniApp != null) {
                        uniApp.setPluginGroup(miniAppMetaInfo.LJIIIZ().pluginGroup, miniAppMetaInfo.LJIIJ());
                    }
                }
            });
        }
        return Chain.Companion.simple(th);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((JsWorker) aLambdaS948S0100000_11.l0).setupThread();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("workerReady wait result");
        return chainCreate.waitIfAbsent(((JsWorker) aLambdaS948S0100000_11.l0).mJscLoadValue).map(new ALambdaS948S0100000_11((JsWorker) aLambdaS948S0100000_11.l0, 576));
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Object mLock = ((MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0).getMLock();
        MediaProjectorLiveCaster mediaProjectorLiveCaster = (MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0;
        synchronized (mLock) {
            if (!mediaProjectorLiveCaster.isLiveCasting()) {
                return Chain.Companion.simple(null);
            }
            return ((MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0).stopLiveCast();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0;
        synchronized (miniAppLiveCastWrapper.mLock) {
            miniAppLiveCastWrapper.mStatus = com.tt.miniapp.livecast.core.LiveCastStatus.PAUSED;
        }
        ((MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0).dispatchToAll(AFLambdaS364S0000000_11.get$arr$(83));
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0;
        synchronized (miniAppLiveCastWrapper.mLock) {
            miniAppLiveCastWrapper.mStatus = com.tt.miniapp.livecast.core.LiveCastStatus.CASTING;
        }
        ((MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0).dispatchToAll(AFLambdaS364S0000000_11.get$arr$(85));
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Object mLock = ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0).getMLock();
        com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster = (com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0;
        synchronized (mLock) {
            if (!windowCaptureCaster.isLiveCasting()) {
                return Chain.Companion.simple(null);
            }
            return ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0).stopLiveCast();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        int i = ((CustomerProcessFrameReader) aLambdaS948S0100000_11.l0).pushCacheFrameCount;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(0);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        Function2<DialogInterface, Integer, Unit> onConfirmClickListener = ((CustomContentDialog) aLambdaS948S0100000_11.l0).getOnConfirmClickListener();
        if (onConfirmClickListener != null) {
            onConfirmClickListener.invoke(dialogInterface, Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        Function2<DialogInterface, Integer, Unit> onCancelClickListener = ((CustomContentDialog) aLambdaS948S0100000_11.l0).getOnCancelClickListener();
        if (onCancelClickListener != null) {
            onCancelClickListener.invoke(dialogInterface, Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        AccountHelper accountHelper = AccountHelper.INSTANCE;
        BdpAppContext bdpAppContext = ((PermissionSettingActivity) aLambdaS948S0100000_11.l0).appContext;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            bdpAppContext = null;
        }
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        return accountHelper.getUserInfo(appId).phoneNum;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        TMIRuntime tMIRuntime = (TMIRuntime) aLambdaS948S0100000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#release (catch error) jsc=");
        sb.append((TMIRuntime) aLambdaS948S0100000_11.l0);
        tMIRuntime.logError("TMIRuntime", StringBuilderCache.release(sb), tr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th != null) {
            BdpLogger.e("InteractGameView", "register sonicView error:", th);
        }
        ((InteractGameView) aLambdaS948S0100000_11.l0).f.setValueIfAbsent(th);
        BdpLogger.i("InteractGameView", "resume wait createSonicView flow");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$600(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        int i = result.errInfo.errCode;
        if (i == 0) {
            ((MicroApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1) aLambdaS948S0100000_11.l0).success((C0J6I) result.data);
        } else {
            ((MicroApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1) aLambdaS948S0100000_11.l0).fail(Integer.valueOf(i), result.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        ((MicroApkApiHelper$requestGetProactiveMsgConfig$listenerWrapper$1) aLambdaS948S0100000_11.l0).fail(-1, tr.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        int i = result.errInfo.errCode;
        if (i == 0) {
            ((MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1) aLambdaS948S0100000_11.l0).success(null);
        } else {
            ((MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1) aLambdaS948S0100000_11.l0).fail(Integer.valueOf(i), result.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        ((MicroApkApiHelper$requestSetProactiveMsgConfig$listenerWrapper$1) aLambdaS948S0100000_11.l0).fail(-1, tr.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        int i = result.errInfo.errCode;
        if (i == 0) {
            ((MicroApkApiHelper$requestUploadUser$listenerWrapper$1) aLambdaS948S0100000_11.l0).success(null);
        } else {
            ((MicroApkApiHelper$requestUploadUser$listenerWrapper$1) aLambdaS948S0100000_11.l0).fail(Integer.valueOf(i), result.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        ((MicroApkApiHelper$requestUploadUser$listenerWrapper$1) aLambdaS948S0100000_11.l0).fail(-2, tr.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        InteractGameView interactGameView = (InteractGameView) aLambdaS948S0100000_11.l0;
        interactGameView.getClass();
        BdpLogger.i("InteractGameView", "start waitSonicViewCreated suspend");
        return Chain.Companion.create().waitIfAbsent(interactGameView.f).map(AFLambdaS424S0000000_11.get$arr$(7));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List<C0IX9> info = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(info, "info");
        if (!info.isEmpty()) {
            String preloadId = info.get(0).LIZ;
            String routeId = ((RouteIdData) aLambdaS948S0100000_11.l0).routeId;
            BdpPreloadTimelineUtil bdpPreloadTimelineUtil = BdpPreloadTimelineUtil.INSTANCE;
            Intrinsics.checkNotNullParameter(preloadId, "preloadId");
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            BdpPreloadTimelineUtil.LIZ.xPluginPkgUsed(preloadId, routeId, info);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        BdpLogger.i(((UnisusAppSettings) aLambdaS948S0100000_11.l0).TAG, "settings updated");
        if (ProcessUtil.isMainProcess(((UnisusAppSettings) aLambdaS948S0100000_11.l0).context)) {
            OfflineZipManager.INSTANCE.checkUpdateOfflineZip(((UnisusAppSettings) aLambdaS948S0100000_11.l0).context, null, new String[0]);
        }
        BdpAppEventReportRules.setEventLogReportConfig(((UnisusAppSettings) aLambdaS948S0100000_11.l0).getSettings("bdp_event_log_report_config"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        BdpLogger.i(((UnisusMiniGameSettings) aLambdaS948S0100000_11.l0).TAG, "settings updated");
        if (ProcessUtil.isMainProcess(((UnisusMiniGameSettings) aLambdaS948S0100000_11.l0).context)) {
            OfflineZipManager.INSTANCE.checkUpdateOfflineZip(((UnisusMiniGameSettings) aLambdaS948S0100000_11.l0).context, null, new String[0]);
        }
        BdpAppEventReportRules.setEventLogReportConfig(((UnisusMiniGameSettings) aLambdaS948S0100000_11.l0).getSettings("bdp_event_log_report_config"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bitmap == null) {
            BdpLogger.e("ScreenShotShareManager", "generateScreenShotBitmap failed");
        } else {
            ScreenShotShareManager.INSTANCE.triggerScreenShotShare((BdpAppContext) aLambdaS948S0100000_11.l0, "qrcode");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel generate schema sign request, event: ");
        sb.append(it);
        BdpLogger.w("SignatureContextService", StringBuilderCache.release(sb));
        AbsentValue<String> absentValue = ((SignatureContextService) aLambdaS948S0100000_11.l0).signAbsentValue;
        if (absentValue != null) {
            return absentValue.setValueIfAbsent("");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request generate schema sign error: ");
        sb.append(it);
        BdpLogger.e("SignatureContextService", StringBuilderCache.release(sb));
        AbsentValue<String> absentValue = ((SignatureContextService) aLambdaS948S0100000_11.l0).signAbsentValue;
        if (absentValue != null) {
            return absentValue.setValueIfAbsent("");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        MiniAppMetaInfo miniAppMetaInfo;
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MetaInfo metaInfo = ((ExitXPluginDebugMenuItem) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo instanceof MiniAppMetaInfo) {
            miniAppMetaInfo = (MiniAppMetaInfo) metaInfo;
        } else {
            miniAppMetaInfo = null;
        }
        if (miniAppMetaInfo != null) {
            miniAppMetaInfo.LJJIII = false;
        }
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context applicationContext = ((ExitXPluginDebugMenuItem) aLambdaS948S0100000_11.l0).applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        toastUtils.showToast(applicationContext, "重启生效", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (zBooleanValue) {
            TmaTestActivity.Companion.showToast((Context) aLambdaS948S0100000_11.l0, "更新行业SDK成功，重启生效");
        } else {
            TmaTestActivity.Companion.showToast((Context) aLambdaS948S0100000_11.l0, "更新行业SDK失败!");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        TmaTestActivity.Companion companion = TmaTestActivity.Companion;
        Context context = (Context) aLambdaS948S0100000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("鉴权错误:");
        sb.append(it.getMessage());
        companion.showToast(context, StringBuilderCache.release(sb));
        return (Boolean) flow.canceled();
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws CancelEvent {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!zBooleanValue) {
            TmaTestActivity.Companion.showToast((Context) aLambdaS948S0100000_11.l0, "无权限！请先将设备添加到插件联调设备名单中!");
            map.canceled();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel trade data request, event: ");
        sb.append(it);
        BdpLogger.w("TradeEvaluationContextService", StringBuilderCache.release(sb));
        ((TradeEvaluationContextService) aLambdaS948S0100000_11.l0).tradeDataFlow = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request trade data error: ");
        sb.append(it);
        BdpLogger.e("TradeEvaluationContextService", StringBuilderCache.release(sb));
        TradeEvaluationContextService tradeEvaluationContextService = (TradeEvaluationContextService) aLambdaS948S0100000_11.l0;
        tradeEvaluationContextService.tradeDataFlow = null;
        tradeEvaluationContextService.dispatchError(tradeEvaluationContextService.tradeDataListeners, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((SonicRenderServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(JsRuntimeService.class);
        final SonicRenderServiceImpl sonicRenderServiceImpl = (SonicRenderServiceImpl) aLambdaS948S0100000_11.l0;
        return jsRuntimeService.exeInJsc("open sonic perf monitor", new JsEngine.ScopeCallback() { // from class: X.0Ic0
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                sonicRenderServiceImpl.mCanvasService.openMonitor();
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).getDebugger().LIZJ() && !((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).isWebViewEnableTrace()) {
            z = false;
        } else {
            z = true;
        }
        WebView.setWebContentsDebuggingEnabled(z);
        BdpPool.executeQuickly(new ALambdaS842S0100000_11((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0, 682));
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (errorCodeEvent == null) {
            PuppetValue<ErrorCodeEvent> puppetValueSuspendChain = map.suspendChain("wait inspect ready");
            NativeNestWebViewLoadBase nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0;
            nativeNestWebViewLoadBase.mInspectSuspend = puppetValueSuspendChain;
            nativeNestWebViewLoadBase.startInspectIfNeed();
            return puppetValueSuspendChain.suspend(10L, TimeUnit.SECONDS);
        }
        throw errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).logInfo("#onViewPause (line up page)");
        ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mWebView.evaluateJavascript("ttJSBridge.subscribeHandler('onAppEnterBackground',{})", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        JsRuntimeService jsRuntimeService = (JsRuntimeService) ((SonicRenderServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(JsRuntimeService.class);
        final SonicRenderServiceImpl sonicRenderServiceImpl = (SonicRenderServiceImpl) aLambdaS948S0100000_11.l0;
        return jsRuntimeService.exeInJsc("get sonic perf data", new JsEngine.ScopeCallback() { // from class: X.0Ibz
            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                objectRef.element = sonicRenderServiceImpl.mCanvasService.getMonitorData();
            }
        }).map(new Function2<Flow, Throwable, String>() { // from class: com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderServiceImpl$getSonicPerfData$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Flow flow, Throwable th) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                return objectRef.element;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((AbsPkgSource) ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).miniAppContext.getService(AbsPkgSource.class)).loadAppConfig(((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).getMPageUrl());
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        PuppetValue<Object> puppetValueSuspendChain = map.suspendChain();
        NestWebView nestWebView = (NestWebView) aLambdaS948S0100000_11.l0;
        nestWebView.destroySuspend = puppetValueSuspendChain;
        nestWebView.logInfo(nestWebView.TAG, "Call super.destroy delayed");
        return puppetValueSuspendChain.suspend(500L, TimeUnit.MILLISECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((NestWebView) aLambdaS948S0100000_11.l0).tlPointCache.addPoint(new TLPoint("load_pageFrameHtml_end"));
        if (errorCodeEvent != null) {
            NestWebView nestWebView = (NestWebView) aLambdaS948S0100000_11.l0;
            nestWebView.logError(nestWebView.TAG, "waitHtmlReady error:", errorCodeEvent);
        } else {
            NestWebView nestWebView2 = (NestWebView) aLambdaS948S0100000_11.l0;
            nestWebView2.logInfo(nestWebView2.TAG, "waitHtmlReady suc");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (BdpTrace.ENABLE) {
            BdpPool.execute(AFLambdaS307S0000000_11.get$arr$(637));
        }
        if (errorCodeEvent != null) {
            NestWebView nestWebView = (NestWebView) aLambdaS948S0100000_11.l0;
            nestWebView.logError(nestWebView.TAG, "waitPathFrameReady error:", errorCodeEvent);
        } else {
            NestWebView nestWebView2 = (NestWebView) aLambdaS948S0100000_11.l0;
            nestWebView2.logInfo(nestWebView2.TAG, "waitPathFrameReady suc");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((WebJsFileResult) aLambdaS948S0100000_11.l0).fileEvalTimeMillis = System.currentTimeMillis();
        if (!zBooleanValue) {
            return new ErrorCodeEvent(ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR, "triggerIndustryReady web is destroyed", null, null);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        final List list = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(list, "list");
        return Chain.Companion.create().waitIfAbsent((AbsentValue) aLambdaS948S0100000_11.l0).map(new Function2<Flow, Boolean, List<? extends PkgFileData>>() { // from class: com.tt.miniapp.view.webcore.NestWebView$triggerPageFrameReady$3$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends PkgFileData> invoke(Flow flow, Boolean bool) {
                Flow map = flow;
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(map, "$this$map");
                return list;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        final List list = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(list, "list");
        return Chain.Companion.create().waitIfAbsent((AbsentValue) aLambdaS948S0100000_11.l0).map(new Function2<Flow, Boolean, List<? extends PkgFileData>>() { // from class: com.tt.miniapp.view.webcore.NestWebView$triggerPageFrameReady$3$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends PkgFileData> invoke(Flow flow, Boolean bool) {
                Flow map = flow;
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(map, "$this$map");
                return list;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((WebJsFileResult) aLambdaS948S0100000_11.l0).finishResult.setValueIfAbsent(new ErrorCodeEvent(ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR, "waitHtmlReady error", it, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((WebJsFileResult) aLambdaS948S0100000_11.l0).finishResult.setValueIfAbsent(new ErrorCodeEvent(ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR, "waitPathFrameReady error", it, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("LoadScriptAsyncHandler", Log.getStackTraceString(it));
        ((LoadScriptAsyncHandler) aLambdaS948S0100000_11.l0).callbackFail(JsLoaderBase.LoadScriptErrorCode.INTERNAL_ERROR.getCode(), ApiCallResultHelper.generateThrowableExtraInfo(it), "F");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppPkgInfo pkgInfo = (MiniAppPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        T t2 = ((Ref.ObjectRef) aLambdaS948S0100000_11.l0).element;
        Intrinsics.checkNotNull(t2);
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) t2;
        if (miniAppFileDao.getPkgFile(pkgInfo).exists()) {
            return Chain.Companion.simple(null);
        }
        return miniAppFileDao.createPkgReader(pkgInfo).waitDecoderFinish().map(new ALambdaS948S0100000_11(miniAppFileDao, 66));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        final MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        BdpPool.execute(new ALambdaS536S0200000_11(fileDao, (InteractPkgSourceImpl) aLambdaS948S0100000_11.l0, 9));
        fileDao.attachedContextId = ((InteractPkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().getUniqueId();
        ((InteractPkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().addLifeObserver(new ILifecycleObserver() { // from class: com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl$loadMiniAppFileDao$3$1$2
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    MiniAppFileDao miniAppFileDao = fileDao;
                    miniAppFileDao.attachedContextId = null;
                    BdpPool.execute(new ALambdaS842S0100000_11(miniAppFileDao, 21));
                }
            }
        });
        return fileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((C490060J3p) aLambdaS948S0100000_11.l0).setAfterWaitAppServiceTs(System.currentTimeMillis());
        C490060J3p c490060J3p = (C490060J3p) aLambdaS948S0100000_11.l0;
        if (!c490060J3p.f1612m) {
            BdpLogger.i("AnniePageRenderView", "will load Lynx View");
            c490060J3p.setLoadStartTimeStamp(System.currentTimeMillis());
            c490060J3p.LIZIZ();
            c490060J3p.setLoadEndTimeStamp(System.currentTimeMillis());
            c490060J3p.f1612m = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitForAllLynxViewDestroy error: ");
            sb.append(th.getMessage());
            BdpLogger.e("TMALynxBackgroundRuntime", StringBuilderCache.release(sb));
            ((TMALynxBackgroundRuntime) aLambdaS948S0100000_11.l0).sendJscRunError("waitForAllLynxViewDestroy timeout", "QUIT_LYNX_RUNTIME_ERROR", 0, 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i("TMALynxBackgroundRuntime", "will destroy lynxRuntime");
        ((TMALynxBackgroundRuntime) aLambdaS948S0100000_11.l0).LJ.destroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((com.tt.miniapp.jsbridge.JscCoreService) ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getService(com.tt.miniapp.jsbridge.JscCoreService.class)).loadStartAppLaunchTask().map(AFLambdaS424S0000000_11.get$arr$(18));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZLLL().fileDao = (PluginFileDao) it.getFirst();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        AppConfig it = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPool.postMain(new ALambdaS842S0100000_11((AppLaunchScheduler) aLambdaS948S0100000_11.l0, 35));
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        AntiAddictionUseCase antiAddictionUseCase = (AntiAddictionUseCase) aLambdaS948S0100000_11.l0;
        InteractControlViewManager interactControlViewManager = antiAddictionUseCase.LIZJ;
        C0BL7 c0bl7 = new C0BL7();
        c0bl7.LIZJ = new ALambdaS948S0100000_11(antiAddictionUseCase, 10);
        interactControlViewManager.LIZIZ(c0bl7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().i("AbsLaunchScheduler", "#requestAnnieMiniAppMeta (2. load fileDao success)");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getAppInfo().setMetaInfo(fileDao.metaInfo);
        return fileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().e("AbsLaunchScheduler", "#requestAnnieMiniAppMeta (catch error)", it);
        if (it instanceof MetaInvalidEvent) {
            MiniAppSettingsHelper.updateSettings("miniapp_meta_invalid", false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZIZ().updateInstallSuccess();
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().i("AbsLaunchScheduler", "#requestMiniAppMetaPkg (6. startLoadPkgAndConfig success)");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().e("AbsLaunchScheduler", "#requestMiniAppMetaPkg (catch error)", it);
        if (it instanceof MetaInvalidEvent) {
            MiniAppSettingsHelper.updateSettings("miniapp_meta_invalid", false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair pair = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (pair != null) {
            BdpPreloadTimelineUtil.pkgUsed((String) pair.getFirst(), ((Number) pair.getSecond()).longValue(), ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LJFF);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow combine = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        String routeId = ((BdpStartUpParam) aLambdaS948S0100000_11.l0).getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        bdpPageTimelineService.launchSuccess(routeId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        PluginFileDao pluginFileDao;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        IndustrySdkDao industrySdkDaoLIZ = MiniAppIndustrySdkManager.LIZ((Context) aLambdaS948S0100000_11.l0, MiniAppIndustrySdkManager.LJII((Context) aLambdaS948S0100000_11.l0));
        if (industrySdkDaoLIZ != null && (pluginFileDao = (PluginFileDao) industrySdkDaoLIZ.LJIIIIZZ.getValue()) != null) {
            pluginFileDao.getPkgReaderAndCached();
        }
        return industrySdkDaoLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Context context = (Context) aLambdaS948S0100000_11.l0;
        MiniAppIndustrySdkManager miniAppIndustrySdkManager = MiniAppIndustrySdkManager.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Object obj3 = MiniAppIndustrySdkManager.LJI;
        chainCreate.lock(obj3);
        Chain<N> map = chainCreate.map(new ALambdaS948S0100000_11(context, 90));
        map.unlock(obj3);
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Context context = (Context) aLambdaS948S0100000_11.l0;
        Intrinsics.checkNotNullParameter(context, "context");
        PluginSources pluginSources = PluginSources.LIZ;
        TriggerType triggerType = TriggerType.preload;
        pluginSources.getClass();
        return PluginSources.LJ(context, "microapp-trade-plugin", null, triggerType, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS948S0100000_11.l0;
        return MiniAppFileManager.LJI(miniAppFileDao.LIZ, miniAppFileDao.metaInfo.appId).map((MiniAppFileDao$getExtraJson$1$1) new Function2<Flow, JSONObject, JSONObject>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao$getExtraJson$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ JSONObject invoke(Flow flow, JSONObject jSONObject) {
                Flow map = flow;
                JSONObject jSONObject2 = jSONObject;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                if (jSONObject2 == null) {
                    return new JSONObject();
                }
                return jSONObject2;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i("InteractionGameLaunchScheduler", "async update interaction game meta failed");
        try {
            ((JsRuntimeService) ((InteractionGameLaunchScheduler) aLambdaS948S0100000_11.l0).getMApp().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) ((InteractionGameLaunchScheduler) aLambdaS948S0100000_11.l0).getMApp().getService(CpApiService.class)).getApiRuntime(), "onUpdateFailed", BdpCpApiInvokeParam.EMPTY).build());
        } catch (Exception e) {
            BdpLogger.e("onUpdateVersionFailed", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        GameAppInfo gameAppInfo = ((InteractionGameLaunchScheduler) aLambdaS948S0100000_11.l0).getMApp().e;
        Intrinsics.checkNotNullExpressionValue(gameAppInfo, "mApp.appInfo");
        MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
        boolean zAreEqual = Intrinsics.areEqual(miniAppMetaInfo.source, MetaSource.Local.INSTANCE);
        ((InteractionGameLaunchScheduler) aLambdaS948S0100000_11.l0).getLoadStateManager().isLocalMeta = zAreEqual;
        gameAppInfo.setMetaInfo(miniAppMetaInfo);
        ((InteractionGameLaunchScheduler) aLambdaS948S0100000_11.l0).getLaunchScheduler().requestAppInfoSuccess(gameAppInfo);
        fileDao.markLaunchVersionCode();
        ((InteractionGameLaunchScheduler) aLambdaS948S0100000_11.l0).updateSettingsWithMeta();
        BdpAppContextLogger log = ((InteractionGameLaunchScheduler) aLambdaS948S0100000_11.l0).getMApp().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#updateRequestMetaSuccess metaType=");
        sb.append(miniAppMetaInfo.type);
        sb.append(" isLocalMeta=");
        sb.append(zAreEqual);
        log.i("InteractionGameLaunchScheduler", StringBuilderCache.release(sb));
        return miniAppMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Exception exc = (Exception) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (exc == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncUpdateMiniAppMetaAndPkg appId:");
        sb.append(((MiniAppFileDao) aLambdaS948S0100000_11.l0).metaInfo.appId);
        sb.append(" error:");
        sb.append(Log.getStackTraceString(exc));
        String strRelease = StringBuilderCache.release(sb);
        BdpLogger.e("important_key_log", strRelease);
        throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, strRelease, exc, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((PageTimeline) ((MiniAppPkgSourcesImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(PageTimeline.class)).metaLoadBegin();
        SchemaInfo schemeInfo = ((MiniAppPkgSourcesImpl) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        Chain<N> chainCertain = MiniAppSources.loadFileDaoAndCached(((MiniAppPkgSourcesImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext(), schemeInfo, TriggerType.start_page, true).certain(new ALambdaS998S0100000_11((MiniAppPkgSourcesImpl) aLambdaS948S0100000_11.l0, 8));
        chainCertain.trace("report metaEnv");
        return chainCertain.certain(new ALambdaS998S0100000_11((MiniAppPkgSourcesImpl) aLambdaS948S0100000_11.l0, 9));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        PluginFileDao fileDao = (PluginFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        PkgReader pkgReaderAndCached = fileDao.getPkgReaderAndCached();
        String strLIZLLL = fileDao.LIZLLL();
        ((MiniAppPkgSourcesImpl) aLambdaS948S0100000_11.l0).savePackageNameToFlow(join, strLIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZLLL);
        sb.append("app-service.js");
        String strRelease = StringBuilderCache.release(sb);
        if (pkgReaderAndCached.LJII != null) {
            return Chain.Companion.simple(strRelease);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        if (Intrinsics.areEqual(pkgReaderAndCached.getSourceType(), PkgSourceType.Local.INSTANCE)) {
            chainCreate.postOnCPU();
        } else {
            chainCreate.postOnIO();
        }
        return chainCreate.map(new ALambdaS230S1100000_11(pkgReaderAndCached, strRelease, 28));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object it) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        PkgReader pkgReader = (PkgReader) aLambdaS948S0100000_11.l0;
        Event event = pkgReader.LJFF;
        if (event == null) {
            C472070IWk c472070IWk = pkgReader.LJIJ;
            if (c472070IWk != null && Intrinsics.areEqual(c472070IWk.LIZJ, Boolean.FALSE)) {
                return null;
            }
            C472010IWe c472010IWeLIZJ = ((PkgReader) aLambdaS948S0100000_11.l0).LIZJ();
            final C472070IWk c472070IWk2 = new C472070IWk(c472010IWeLIZJ, ((PkgReader) aLambdaS948S0100000_11.l0).LJJIIJZLJL);
            PkgReader pkgReader2 = (PkgReader) aLambdaS948S0100000_11.l0;
            pkgReader2.LJIJ = c472070IWk2;
            if (c472010IWeLIZJ instanceof C472030IWg) {
                pkgReader2.LJIIIZ(new Runnable() { // from class: X.0IWb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        c472070IWk2.LIZLLL();
                    }
                });
            } else {
                c472070IWk2.LIZLLL();
            }
            return ((PkgReader) aLambdaS948S0100000_11.l0).LJFF;
        }
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        byte[] bArr = (byte[]) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (bArr != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = new String(bArr, Charsets.UTF_8);
            String pluginName = ((PluginFileDao) aLambdaS948S0100000_11.l0).metaInfo.LIZIZ();
            Intrinsics.checkNotNullParameter(pluginName, "pluginName");
            AppConfig appConfig = new AppConfig(new JSONObject(str), null, pluginName, null);
            appConfig.LIZJ = jCurrentTimeMillis;
            appConfig.LIZLLL = System.currentTimeMillis();
            BdpPool.execute(new ALambdaS842S0100000_11(appConfig, 192));
            return appConfig;
        }
        ErrorCode.MAIN main = ErrorCode.MAIN.CAN_NOT_FOUND_PLUGIN_APP_CONFIG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can not found app-config.json in pkg reader:");
        sb.append(((PluginFileDao) aLambdaS948S0100000_11.l0).metaInfo.LIZIZ());
        throw new ErrorCodeEvent(main, StringBuilderCache.release(sb), null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        CertificateGuideDialog dialog = (CertificateGuideDialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BdpLogger.i("InteractControl-Certificate", "user cancel certificate");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj2).booleanValue()) {
            C480650ImK.LIZ(((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZ.getAppInfo(), ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZ.getAppInfo().isLandScape(), "cancel", "with_gift");
        } else {
            ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZJ(dialog, true);
            Dialog dialog2 = dialog.LIZJ;
            if (dialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
                dialog2 = null;
            }
            dialog2.dismiss();
            ((ExitReasonService) ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZ.getService(ExitReasonService.class)).setExitReason(ExitReason.REFUSE_AUTH, "");
            ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZIZ.closeApp();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((PluginFileDao) aLambdaS948S0100000_11.l0).LIZLLL());
        sb.append("page-frame.js");
        String strRelease = StringBuilderCache.release(sb);
        if (BdpTrace.ENABLE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("plugin get page-frame js name:");
            sb2.append(strRelease);
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
        }
        return ((PluginFileDao) aLambdaS948S0100000_11.l0).getPkgReaderAndCached().loadFileData(strRelease).map(new ALambdaS230S1100000_11((PluginFileDao) aLambdaS948S0100000_11.l0, strRelease, 40));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        String str;
        CertificateGuideDialog dialog = (CertificateGuideDialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BdpLogger.i("InteractControl-Certificate", "user confirm certificate");
        ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZJ(dialog, false);
        BdpAppContext bdpAppContext = ((CertificateUseCase) aLambdaS948S0100000_11.l0).LIZ;
        JSONObject jSONObject = new JSONObject();
        CertificateUseCase certificateUseCase = (CertificateUseCase) aLambdaS948S0100000_11.l0;
        MetaInfo metaInfo = certificateUseCase.LIZ.getAppInfo().getMetaInfo();
        if (metaInfo == null || (str = metaInfo.appId) == null) {
            str = "";
        }
        jSONObject.put("from_app_id", str);
        jSONObject.put("is_landscape", C472670IYs.LIZIZ(certificateUseCase.LIZ.getAppInfo().getMetaInfo()));
        C480870Img.LIZ(bdpAppContext, 3, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C478430Iik c478430Iik = (C478430Iik) param.data;
        if (c478430Iik != null) {
            C484880It9 c484880It9 = c478430Iik.LIZ;
            ((SimpleDataFetchListener) aLambdaS948S0100000_11.l0).onCompleted(DataFetchResult.Companion.createOK(new C0J6U(c484880It9.LIZIZ, null, null, null, null, null, c484880It9.LIZ.LIZ, 252)));
        } else {
            ((SimpleDataFetchListener) aLambdaS948S0100000_11.l0).onCompleted(NetResultHelper.convertDataServerError(param.errInfo));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C478440Iil c478440Iil = (C478440Iil) param.data;
        if (c478440Iil != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", c478440Iil.LIZ.LIZIZ);
            jSONObject.put("anonymousCode", c478440Iil.LIZ.LIZJ);
            jSONObject.put("isLogin", c478440Iil.LIZ.LIZ);
            InterfaceC478490Iiq interfaceC478490Iiq = (InterfaceC478490Iiq) aLambdaS948S0100000_11.l0;
            String str = c478440Iil.LIZ.LIZLLL;
            if (str == null) {
                str = "";
            }
            interfaceC478490Iiq.LIZ(str);
        } else {
            ((InterfaceC478490Iiq) aLambdaS948S0100000_11.l0).onLoginFail();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        UserInfoManager userInfoManager = (UserInfoManager) aLambdaS948S0100000_11.l0;
        String str = userInfoManager.sOpenId;
        if (str != null) {
            HashMap map2 = new HashMap();
            com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
            return new NetResult(str, map2, new ErrorInfo(errorCode.code, errorCode.msg));
        }
        if (!TextUtils.isEmpty(userInfoManager.getHostClientUserInfo().sessionId)) {
            return null;
        }
        HashMap map3 = new HashMap();
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode2 = DefLocalErrorCode.reqParamError;
        int i = errorCode2.code;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(errorCode2.msg);
        sb.append("sessionId");
        return new NetResult(null, map3, new ErrorInfo(i, StringBuilderCache.release(sb)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        NetworkError it = (NetworkError) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.getErrorInfo().errCode;
        if (i == C478620Ij3.LIZIZ.code) {
            GetIdentityInfoApiHandler getIdentityInfoApiHandler = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
            getIdentityInfoApiHandler.callbackData(ApiCallbackData.Builder.createFail(getIdentityInfoApiHandler.getApiName(), "user is business account", 0, 2, "U").build());
        } else if (i == C478620Ij3.LIZJ.code) {
            ((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0).callbackPlatformAuthDeny();
        } else if (i == C478620Ij3.LIZLLL.code) {
            GetIdentityInfoApiHandler getIdentityInfoApiHandler2 = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
            getIdentityInfoApiHandler2.callbackData(ApiCallbackData.Builder.createFail(getIdentityInfoApiHandler2.getApiName(), "user is not certified", 0, 3, "U").build());
        } else {
            GetIdentityInfoApiHandler getIdentityInfoApiHandler3 = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
            getIdentityInfoApiHandler3.callbackData(getIdentityInfoApiHandler3.buildCommonError(NetResultHelper.convertBaseServerError(it.getErrorInfo())));
        }
        return (C497660JWv) flow.canceled();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        GetIdentityInfoApiHandler getIdentityInfoApiHandler = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
        getIdentityInfoApiHandler.getClass();
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        String code2 = code.code;
        String str = code.i;
        String str2 = code.v;
        AbsUserInfoRequester absUserInfoRequester = (AbsUserInfoRequester) getIdentityInfoApiHandler.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(code2, "code");
        Chain<N> map = absUserInfoRequester.LIZLLL(new C476710Ify(new C476760Ig3(code2))).map(new ALambdaS51S2000000_11(str, str2, 1));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_112 = new ALambdaS948S0100000_11((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0, 136);
        Chain chainCatchJava = map.catchJava(NameOrCodeEmptyError.class, new ICnCall() { // from class: X.0HoN
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_112;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
        final ALambdaS948S0100000_11 aLambdaS948S0100000_113 = new ALambdaS948S0100000_11((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0, 137);
        return chainCatchJava.catchJava(NetworkError.class, new ICnCall() { // from class: X.0HoO
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_113;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow flow = (Flow) obj;
        NetworkError it = (NetworkError) obj2;
        Intrinsics.checkNotNullParameter(flow, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.getErrorInfo().errCode;
        if (i == C478610Ij2.LIZIZ.code) {
            GetIdentityInfoApiHandler getIdentityInfoApiHandler = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
            getIdentityInfoApiHandler.callbackData(ApiCallbackData.Builder.createFail(getIdentityInfoApiHandler.getApiName(), "user is business account", 0, 2, "U").build());
        } else if (i == C478610Ij2.LIZJ.code) {
            ((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0).callbackPlatformAuthDeny();
        } else if (i == C478610Ij2.LIZLLL.code) {
            GetIdentityInfoApiHandler getIdentityInfoApiHandler2 = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
            getIdentityInfoApiHandler2.callbackData(ApiCallbackData.Builder.createFail(getIdentityInfoApiHandler2.getApiName(), "user is not certified", 0, 3, "U").build());
        } else {
            GetIdentityInfoApiHandler getIdentityInfoApiHandler3 = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
            getIdentityInfoApiHandler3.callbackData(getIdentityInfoApiHandler3.buildCommonError(NetResultHelper.convertBaseServerError(it.getErrorInfo())));
        }
        return (SandboxJsonObject) flow.canceled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0IiS] */
    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        Chain<N> map = ((AbsUserInfoRequester) ((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0).LIZIZ.getValue()).LIZJ(new Object() { // from class: X.0IiS
        }).map(AFLambdaS424S0000000_11.get$arr$(67));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_112 = new ALambdaS948S0100000_11((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0, 143);
        return map.catchJava(NetworkError.class, new ICnCall() { // from class: X.0HoS
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_112;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File fileSaveSnapshotFile;
        String absolutePath;
        Flow map = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Activity currentActivity = ((LiveMountApiHandler) aLambdaS948S0100000_11.l0).LIZ.getCurrentActivity();
        if (currentActivity == null || bitmap == null || (fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile(currentActivity, SnapshotManager.compressSnapshot(SnapshotManager.getCropBitmap(bitmap, Math.min(bitmap.getWidth(), bitmap.getHeight()), Math.min(bitmap.getWidth(), bitmap.getHeight()))))) == null || (absolutePath = fileSaveSnapshotFile.getAbsolutePath()) == null) {
            return "";
        }
        return absolutePath;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        C488380Iyn liveMountInfo = (C488380Iyn) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(liveMountInfo, "liveMountInfo");
        LiveMountApiHandler liveMountApiHandler = (LiveMountApiHandler) aLambdaS948S0100000_11.l0;
        liveMountApiHandler.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("requestLiveMessage");
        return chainCreate.join(new ALambdaS587S0200000_11(liveMountApiHandler, liveMountInfo, 68)).map(new ALambdaS948S0100000_11(liveMountApiHandler, 157)).map(new ALambdaS587S0200000_11(liveMountApiHandler, liveMountInfo, 69));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        C488380Iyn it = (C488380Iyn) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(it, "it");
        LiveMountApiHandler liveMountApiHandler = (LiveMountApiHandler) aLambdaS948S0100000_11.l0;
        liveMountApiHandler.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("getSnapshot");
        chainCreate.runOnMain();
        return chainCreate.map(new ALambdaS948S0100000_11(liveMountApiHandler, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)).join(new ALambdaS948S0100000_11(liveMountApiHandler, 150)).map(new ALambdaS948S0100000_11(liveMountApiHandler, 151));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        Boolean bool = (Boolean) param.data;
        if (bool != null) {
            ApiCheckFollowStateHandler apiCheckFollowStateHandler = (ApiCheckFollowStateHandler) aLambdaS948S0100000_11.l0;
            boolean zBooleanValue = bool.booleanValue();
            C0JJE c0jje = new C0JJE();
            c0jje.LIZ.put("result", Boolean.valueOf(zBooleanValue));
            apiCheckFollowStateHandler.callbackOk(c0jje.LIZ);
        } else {
            Throwable exc = param.errInfo.tr;
            if (exc == null) {
                exc = new Exception(param.errInfo.msg);
            }
            ((ApiCheckFollowStateHandler) aLambdaS948S0100000_11.l0).callbackNativeException(exc);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        int i;
        Flow map = (Flow) obj;
        C0JOS c0jos = (C0JOS) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        int[] iArr = {-1, 0, 1, 2, 3, 4};
        if (c0jos != null) {
            i = c0jos.LIZ;
        } else {
            i = 9999;
        }
        if (ArraysKt___ArraysKt.contains(iArr, i)) {
            return ((SensitiveServiceImpl) aLambdaS948S0100000_11.l0).LJII();
        }
        throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.RESOURCE_UNREADY, "meta 请求获取词表信息失败", null), "meta 请求获取词表信息失败", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(it, "it");
        SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS948S0100000_11.l0;
        sensitiveServiceImpl.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saltReady");
        sb.append(": start");
        chainCreate.trace(StringBuilderCache.release(sb));
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS230S1100000_11(sensitiveServiceImpl, "saltReady", 55)).nullJoin(new ALambdaS948S0100000_11(sensitiveServiceImpl, 177)).map(new ALambdaS948S0100000_11(sensitiveServiceImpl, 178));
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(it, "it");
        SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS948S0100000_11.l0;
        sensitiveServiceImpl.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("corpusReadyNew");
        sb.append(": start");
        chainCreate.trace(StringBuilderCache.release(sb));
        return chainCreate.map(new ALambdaS230S1100000_11(sensitiveServiceImpl, "corpusReadyNew", 51)).nullJoin(new ALambdaS948S0100000_11(sensitiveServiceImpl, 171)).map(new ALambdaS948S0100000_11(sensitiveServiceImpl, 172));
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        C475360Idn c475360Idn;
        ErrorCodeEvent event = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(event, "event");
        ErrorCode errorCode = event.errorCode;
        if ((errorCode instanceof C475360Idn) && (c475360Idn = (C475360Idn) errorCode) != null) {
            SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS948S0100000_11.l0;
            sensitiveServiceImpl.getClass();
            if (c475360Idn.a != SensitiveErrorCode.CORPUS_TOO_OLD) {
                sensitiveServiceImpl.LJIILIIL(Status.DESTROYED);
            }
            sensitiveServiceImpl.p = c475360Idn;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current status: ");
            sb.append(sensitiveServiceImpl.h);
            BdpLogger.e("SensitiveManager", c475360Idn, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws InterruptedException {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            ((SensitiveServiceImpl) aLambdaS948S0100000_11.l0).s.await(5L, TimeUnit.SECONDS);
            return ((SensitiveServiceImpl) aLambdaS948S0100000_11.l0).LJI().LIZIZ();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sec.sen6.SensitiveServiceImpl$saltReady$2$1", "inv1", "java/lang/InterruptedException", ProfileManager.VERSION);
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saltReady latch fail: ");
                sb.append(e.getMessage());
                BdpLogger.e("SensitiveManager", StringBuilderCache.release(sb));
                return null;
            }
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        boolean z;
        Flow map = (Flow) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS948S0100000_11.l0;
            String strDecrypt = sensitiveServiceImpl.decrypt(str, sensitiveServiceImpl.LJI().LIZ);
            if (strDecrypt != null && !StringsKt__StringsKt.isBlank(strDecrypt)) {
                return strDecrypt;
            }
            throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.SALT_UNREADY, "fail to decrypt", null), "fail to decrypt", null, null);
        }
        throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.SALT_UNREADY, "empty salt", null), "empty salt", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C0BL1) obj, "<anonymous parameter 0>");
        BdpLogger.i("InteractControl-IndependentStart", "user cancel login, close app");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_interact_game_login_inform", ((InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0).a.getAppInfo());
        builder.kv("button_clicked", "cancel");
        builder.build().flush();
        ((ExitReasonService) ((InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0).a.getService(ExitReasonService.class)).setExitReason(ExitReason.NOT_LOGIN, "");
        ((InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0).b.closeApp();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String str;
        C479300Ik9 c479300Ik9;
        C479300Ik9 c479300Ik92;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C479290Ik8 c479290Ik8 = (C479290Ik8) param.data;
        String str2 = null;
        if (c479290Ik8 != null && (c479300Ik92 = c479290Ik8.LIZ) != null) {
            str = c479300Ik92.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "success")) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(((ShareRequester) aLambdaS948S0100000_11.l0).LIZIZ, "cleanUselessShare success");
            }
        } else if (DebugUtil.DEBUGLOG) {
            String str3 = ((ShareRequester) aLambdaS948S0100000_11.l0).LIZIZ;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanUselessShare fail err code:");
            sb.append(param.errInfo.errCode);
            sb.append(" status:");
            C479290Ik8 c479290Ik82 = (C479290Ik8) param.data;
            if (c479290Ik82 != null && (c479300Ik9 = c479290Ik82.LIZ) != null) {
                str2 = c479300Ik9.LIZ;
            }
            sb.append(str2);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.d(str3, objArr);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        C477260Igr c477260Igr = (C477260Igr) result.data;
        if (c477260Igr != null) {
            com.tt.option.share.ShareInfoModel shareInfoModel = (com.tt.option.share.ShareInfoModel) aLambdaS948S0100000_11.l0;
            shareInfoModel.imMsgType = 110;
            shareInfoModel.imMsgContent = c477260Igr.LIZIZ.LIZ;
            Map<String, String> map2 = result.headers;
            int i = (int) c477260Igr.LIZ;
            String str = c477260Igr.LIZJ;
            if (str == null) {
                str = "";
            }
            return new NetResult(shareInfoModel, map2, new ErrorInfo(i, str));
        }
        return new NetResult(null, result.headers, result.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C0BL1) obj, "<anonymous parameter 0>");
        BdpLogger.i("InteractControl-IndependentStart", "user confirm login");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_interact_game_login_inform", ((InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0).a.getAppInfo());
        builder.kv("button_clicked", "login");
        builder.build().flush();
        InteractIndependentStartUseCase interactIndependentStartUseCase = (InteractIndependentStartUseCase) aLambdaS948S0100000_11.l0;
        interactIndependentStartUseCase.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnCPU();
        chainCreate.map(new ALambdaS948S0100000_11(interactIndependentStartUseCase, 21)).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return Chain.Companion.simple(obj2).LJIILIIL(new MultiChain(new Chain[]{((MultiOptional3) aLambdaS948S0100000_11.l0).LIZ(obj2), ((MultiOptional3) aLambdaS948S0100000_11.l0).LIZIZ(obj2), ((MultiOptional3) aLambdaS948S0100000_11.l0).LIZJ(obj2)}, ((MultiOptional3) aLambdaS948S0100000_11.l0).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return Chain.Companion.simple(obj2).LJIILIIL(new MultiChain(new Chain[]{((MultiOptional4) aLambdaS948S0100000_11.l0).LIZ(obj2), ((MultiOptional4) aLambdaS948S0100000_11.l0).LIZIZ(obj2), ((MultiOptional4) aLambdaS948S0100000_11.l0).LIZJ(obj2), ((MultiOptional4) aLambdaS948S0100000_11.l0).LIZLLL(obj2)}, ((MultiOptional4) aLambdaS948S0100000_11.l0).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return Chain.Companion.simple(obj2).LJIILIIL(new MultiChain(new Chain[]{((MultiOptional5) aLambdaS948S0100000_11.l0).LIZIZ(obj2), ((MultiOptional5) aLambdaS948S0100000_11.l0).LIZJ(obj2), ((MultiOptional5) aLambdaS948S0100000_11.l0).LIZLLL(obj2), ((MultiOptional5) aLambdaS948S0100000_11.l0).LJ(obj2), ((MultiOptional5) aLambdaS948S0100000_11.l0).LJFF(obj2)}, ((MultiOptional5) aLambdaS948S0100000_11.l0).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String data = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get sonic performance timing:");
        sb.append(data);
        BdpLogger.i("BdpInteractGameInstance", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(data)) {
            BdpResultListener bdpResultListener = (BdpResultListener) aLambdaS948S0100000_11.l0;
            if (bdpResultListener == null) {
                return null;
            }
            bdpResultListener.onResult(-2, "fail", new Bundle());
            return Unit.INSTANCE;
        }
        BdpResultListener bdpResultListener2 = (BdpResultListener) aLambdaS948S0100000_11.l0;
        if (bdpResultListener2 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("performance_data", data);
        bundle.putLong("timestamp", System.currentTimeMillis());
        bdpResultListener2.onResult(0, "success", bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return Chain.Companion.simple(obj2).LJIILIIL(new MultiChain(new Chain[]{((MultiOptional6) aLambdaS948S0100000_11.l0).LIZIZ(obj2), ((MultiOptional6) aLambdaS948S0100000_11.l0).LIZJ(obj2), ((MultiOptional6) aLambdaS948S0100000_11.l0).LIZLLL(obj2), ((MultiOptional6) aLambdaS948S0100000_11.l0).LJ(obj2), ((MultiOptional6) aLambdaS948S0100000_11.l0).LJFF(obj2), ((MultiOptional6) aLambdaS948S0100000_11.l0).LJI(obj2)}, ((MultiOptional6) aLambdaS948S0100000_11.l0).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Application applicationContext = ((ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext();
        SchemaInfo schemeInfo = ((ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        return MiniAppSources.loadFileDaoAndCached(applicationContext, schemeInfo, TriggerType.start_page, true).map(new ALambdaS948S0100000_11((ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0, 231)).certain(new ALambdaS998S0100000_11((ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0, 14));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        ((MpTimeLineReporterService) ((BdpAppContext) aLambdaS948S0100000_11.l0).getService(MpTimeLineReporterService.class)).addPoint("request_meta_end");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("metaInfo : appId = ");
        sb.append(it.metaInfo.appId);
        sb.append(", version = ");
        sb.append(it.metaInfo.version);
        sb.append(", type = ");
        sb.append(it.metaInfo.type);
        sb.append(",appExtJson = ");
        sb.append(it.metaInfo.appExtraJson);
        BdpLogger.i("LaunchScheduler", StringBuilderCache.release(sb));
        return Chain.Companion.simple(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        File ctxFilesDir = MglStorageUtils.getCtxFilesDir(HostAppInfoUtil.getHostApplication().getApplicationContext(), "bdp/sandbox/user");
        if (ctxFilesDir.exists() && ctxFilesDir.isDirectory() && (fileArrListFiles = ctxFilesDir.listFiles()) != null) {
            MicroGameReportDataCreator microGameReportDataCreator = (MicroGameReportDataCreator) aLambdaS948S0100000_11.l0;
            for (File file : fileArrListFiles) {
                String appId = file.getName();
                if (file.isDirectory()) {
                    Intrinsics.checkNotNullExpressionValue(appId, "appId");
                    if (microGameReportDataCreator.getTechTypeFromCache(appId) == 2) {
                        linkedHashMap.put(appId, new Pair(Long.valueOf(IOUtils.getFileSize(file)), Long.valueOf(IOUtils.getFileNums(file))));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List<MiniAppMetaInfo> metaList = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(metaList, "metaList");
        final GLiveGuideQuitHelper gLiveGuideQuitHelper = (GLiveGuideQuitHelper) aLambdaS948S0100000_11.l0;
        synchronized (gLiveGuideQuitHelper) {
            gLiveGuideQuitHelper.mGameList.clear();
            for (MiniAppMetaInfo miniAppMetaInfo : metaList) {
                ArrayList<GameAppInfo> arrayList = gLiveGuideQuitHelper.mGameList;
                GameAppInfo gameAppInfo = new GameAppInfo();
                gameAppInfo.setMetaInfo(miniAppMetaInfo);
                arrayList.add(gameAppInfo);
            }
            CollectionsKt__MutableCollectionsJVMKt.sortWith(gLiveGuideQuitHelper.mGameList, new Comparator() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.suffix.GLiveGuideQuitHelper$requestGameList$1$2$1$2
                @Override // java.util.Comparator
                public final int compare(GameAppInfo gameAppInfo2, GameAppInfo gameAppInfo3) {
                    String str;
                    ConcurrentHashMap<String, Integer> concurrentHashMap = gLiveGuideQuitHelper.mWeightMap;
                    MetaInfo metaInfo = gameAppInfo2.getMetaInfo();
                    String str2 = null;
                    if (metaInfo != null) {
                        str = metaInfo.appId;
                    } else {
                        str = null;
                    }
                    Integer numValueOf = concurrentHashMap.get(str);
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(gameAppInfo2.hashCode());
                    }
                    ConcurrentHashMap<String, Integer> concurrentHashMap2 = gLiveGuideQuitHelper.mWeightMap;
                    MetaInfo metaInfo2 = gameAppInfo3.getMetaInfo();
                    if (metaInfo2 != null) {
                        str2 = metaInfo2.appId;
                    }
                    Integer numValueOf2 = concurrentHashMap2.get(str2);
                    if (numValueOf2 == null) {
                        numValueOf2 = Integer.valueOf(gameAppInfo3.hashCode());
                    }
                    return numValueOf.intValue() - numValueOf2.intValue();
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("batchMeta: succeed,");
            sb.append(gLiveGuideQuitHelper.mGameList.size());
            BdpLogger.i("GLive.client.m.suffix.guide", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null && miniAppMetaInfo.versionCode != ((ApplyUpdateApiHandler) aLambdaS948S0100000_11.l0).getContext().getAppInfo().getVersionCode()) {
            LaunchAppService.restartApp$default((LaunchAppService) ((ApplyUpdateApiHandler) aLambdaS948S0100000_11.l0).getContext().getService(LaunchAppService.class), true, null, 2, null);
            ((ApplyUpdateApiHandler) aLambdaS948S0100000_11.l0).callbackOk();
        } else {
            ((ApplyUpdateApiHandler) aLambdaS948S0100000_11.l0).callbackFail("has no update", 1, "D");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadTaskId:");
        sb.append(((UnityGamePreloadTask) aLambdaS948S0100000_11.l0).taskId);
        sb.append(" start refresh pkg");
        BdpLogger.i("UnityGamePreloadTask", StringBuilderCache.release(sb));
        BdpPreloadTimelineUtil.delayFinish(((UnityGamePreloadTask) aLambdaS948S0100000_11.l0).preloadId, 70000L, false);
        UnityGamePackageRefresher unityGamePackageRefresher = UnityGamePackageRefresher.INSTANCE;
        UnityGamePreloadTask unityGamePreloadTask = (UnityGamePreloadTask) aLambdaS948S0100000_11.l0;
        return unityGamePackageRefresher.refresh(unityGamePreloadTask.context, unityGamePreloadTask.schemaInfo, unityGamePreloadTask.isPreloadAllSubPkg(), ((UnityGamePreloadTask) aLambdaS948S0100000_11.l0).triggerType, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String entry = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(entry, "entry");
        BdpLogger.i(UnityWebGLResLoader.TAG, "startPreloadUnityGame step4, load js core");
        return StarkLoader.INSTANCE.registerSCPreloadSwitch((TMGRuntime) aLambdaS948S0100000_11.l0, true).join(new ALambdaS230S1100000_11(entry, (TMGRuntime) aLambdaS948S0100000_11.l0, 64)).certain(new ALambdaS998S0100000_11((TMGRuntime) aLambdaS948S0100000_11.l0, 20));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        LoginMiniAppModel loginMiniAppModel = (LoginMiniAppModel) param.data;
        if (loginMiniAppModel != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", loginMiniAppModel.data.code);
            jSONObject.put("anonymousCode", loginMiniAppModel.data.anonymousCode);
            jSONObject.put("isLogin", loginMiniAppModel.data.isLogin);
            PlatformLoginListener platformLoginListener = (PlatformLoginListener) aLambdaS948S0100000_11.l0;
            String str = loginMiniAppModel.data.session;
            if (str == null) {
                str = "";
            }
            platformLoginListener.onLoginSuccess(str, jSONObject);
        } else {
            ((PlatformLoginListener) aLambdaS948S0100000_11.l0).onLoginFail(param.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        LoginMiniAppModel loginMiniAppModel = (LoginMiniAppModel) param.data;
        if (loginMiniAppModel != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", loginMiniAppModel.data.code);
            jSONObject.put("anonymousCode", loginMiniAppModel.data.anonymousCode);
            jSONObject.put("isLogin", loginMiniAppModel.data.isLogin);
            PlatformLoginListener platformLoginListener = (PlatformLoginListener) aLambdaS948S0100000_11.l0;
            String str = loginMiniAppModel.data.session;
            if (str == null) {
                str = "";
            }
            platformLoginListener.onLoginSuccess(str, jSONObject);
        } else {
            ((PlatformLoginListener) aLambdaS948S0100000_11.l0).onLoginFail(param.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        LoginMiniAppModel loginMiniAppModel = (LoginMiniAppModel) param.data;
        if (loginMiniAppModel != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", loginMiniAppModel.data.code);
            jSONObject.put("anonymousCode", loginMiniAppModel.data.anonymousCode);
            jSONObject.put("isLogin", loginMiniAppModel.data.isLogin);
            jSONObject.put("cloudCode", loginMiniAppModel.data.cloudCode);
            jSONObject.put("cloudAnonymousCode", loginMiniAppModel.data.cloudAnonymousCode);
            PlatformLoginListener platformLoginListener = (PlatformLoginListener) aLambdaS948S0100000_11.l0;
            String str = loginMiniAppModel.data.session;
            if (str == null) {
                str = "";
            }
            platformLoginListener.onLoginSuccess(str, jSONObject);
        } else {
            ((PlatformLoginListener) aLambdaS948S0100000_11.l0).onLoginFail(param.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        LoginMiniAppModel loginMiniAppModel = (LoginMiniAppModel) param.data;
        if (loginMiniAppModel != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", loginMiniAppModel.data.code);
            jSONObject.put("anonymousCode", loginMiniAppModel.data.anonymousCode);
            jSONObject.put("isLogin", loginMiniAppModel.data.isLogin);
            jSONObject.put("cloudCode", loginMiniAppModel.data.cloudCode);
            jSONObject.put("cloudAnonymousCode", loginMiniAppModel.data.cloudAnonymousCode);
            PlatformLoginListener platformLoginListener = (PlatformLoginListener) aLambdaS948S0100000_11.l0;
            String str = loginMiniAppModel.data.session;
            if (str == null) {
                str = "";
            }
            platformLoginListener.onLoginSuccess(str, jSONObject);
        } else {
            ((PlatformLoginListener) aLambdaS948S0100000_11.l0).onLoginFail(param.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$334(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        LoginMiniAppModel loginMiniAppModel = (LoginMiniAppModel) param.data;
        if (loginMiniAppModel != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", loginMiniAppModel.data.code);
            jSONObject.put("anonymousCode", loginMiniAppModel.data.anonymousCode);
            jSONObject.put("isLogin", loginMiniAppModel.data.isLogin);
            jSONObject.put("cloudCode", loginMiniAppModel.data.cloudCode);
            jSONObject.put("cloudAnonymousCode", loginMiniAppModel.data.cloudAnonymousCode);
            String str = loginMiniAppModel.data.session;
            if (str == null) {
                str = "";
            }
            ((SimpleDataFetchListener) aLambdaS948S0100000_11.l0).onCompleted(DataFetchResult.Companion.createOK(new LoginPlatformResult(str, jSONObject)));
        } else {
            ((SimpleDataFetchListener) aLambdaS948S0100000_11.l0).onCompleted(com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.NetResultHelper.convertDataServerError(param.errInfo));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        AbsentValue<Throwable>.Value<Throwable> value = ((GameJsCoreService) aLambdaS948S0100000_11.l0).mStartAppServiceResult.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        SystemClock.elapsedRealtime();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        chainCreate.trace("loadStartAppServiceTask start");
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS948S0100000_11.l0;
        return chainCreate.joinIfAbsent(gameJsCoreService.mStartAppServiceResult, new ALambdaS948S0100000_11(gameJsCoreService, 33));
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String str;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C490470J5e c490470J5e = new C490470J5e();
        c490470J5e.LIZLLL = 0;
        if (((GameGiftNewServiceImpl) aLambdaS948S0100000_11.l0).context.getCurrentActivity() != null) {
            GameGiftNewServiceImpl gameGiftNewServiceImpl = (GameGiftNewServiceImpl) aLambdaS948S0100000_11.l0;
            C484670Iso c484670Iso = gameGiftNewServiceImpl.context;
            FragmentActivity currentActivity = c484670Iso.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            C1C1R c1c1r = gameGiftNewServiceImpl.floatActivityInfo;
            if (c1c1r == null || (str = c1c1r.LJIIJ) == null) {
                str = "";
            }
            C491450J8y.LJIIIZ(c484670Iso, currentActivity, str, c490470J5e);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C480010IlI it = (C480010IlI) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        RankListRequester rankListRequester = (RankListRequester) aLambdaS948S0100000_11.l0;
        rankListRequester.getClass();
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("setRankListData");
        rankListRequester.stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = rankListRequester.buildTask("setRankListData");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(rankListRequester.LIZ);
        chainCreate.runOnTask(builderBuildTask);
        return chainCreate.map(new ALambdaS331S0300000_11(rankListRequester, reqInfoCollect, it, 144));
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((RevisitServiceImpl) aLambdaS948S0100000_11.l0).getSPreloadImage() == null) {
            return "err_no_impl";
        }
        if (!((RevisitServiceImpl) aLambdaS948S0100000_11.l0).isShow()) {
            Activity currentActivity = ((RevisitServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getCurrentActivity();
            if (currentActivity == null) {
                return "err_no_impl";
            }
            RevisitGuideDialog revisitGuideDialog = new RevisitGuideDialog(((RevisitServiceImpl) aLambdaS948S0100000_11.l0).getAppContext(), 5, ((RevisitServiceImpl) aLambdaS948S0100000_11.l0).getSPreloadImage());
            RevisitServiceImpl revisitServiceImpl = (RevisitServiceImpl) aLambdaS948S0100000_11.l0;
            revisitGuideDialog.setCustomDismissListener(new ADListenerS702S0100000_11(revisitServiceImpl, 1));
            revisitGuideDialog.show((FragmentActivity) currentActivity);
            revisitServiceImpl.setShow(true);
        }
        return "success";
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        int i;
        Resources resources;
        Configuration configuration;
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        final C491620J9p c491620J9p = (C491620J9p) aLambdaS948S0100000_11.l0;
        final BdpAppContext bdpAppContext = c491620J9p.LIZ;
        c491620J9p.LIZJ = (String) obj2;
        Bundle bundleLIZ = C491620J9p.LIZ(bdpAppContext, path);
        final Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity != null && (resources = currentActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            i = 1;
        } else {
            i = 0;
        }
        bundleLIZ.putInt("is_landScape", i);
        if (currentActivity != null) {
            final ShareInfoModel shareInfoModel = new ShareInfoModel(bdpAppContext, new JSONObject());
            shareInfoModel.screenshotShareInfo = bundleLIZ;
            shareInfoModel.position = "screenshot";
            ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).openShareDialog(currentActivity, shareInfoModel, new BdpShareDialogCallback() { // from class: X.0J9o
                @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
                public final void onCancel() {
                    BdpLogger.i("ScreenshotShareHelper", "screenshot share cancel");
                    c491620J9p.onCancel("");
                }

                @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
                public final void onSuccess(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("screenshot share success, successInfo=");
                    sb.append(str);
                    BdpLogger.i("ScreenshotShareHelper", StringBuilderCache.release(sb));
                    c491620J9p.onSuccess(str, null);
                }

                @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
                public final void onItemClick(String str, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onShareschot share item click, shareType=");
                    sb.append(str);
                    sb.append(", canCallback=");
                    sb.append(z);
                    BdpLogger.i("ScreenshotShareHelper", StringBuilderCache.release(sb));
                    c491620J9p.LIZIZ = str;
                    ShareInfoModel shareInfoModel2 = shareInfoModel;
                    shareInfoModel2.shareType = str;
                    shareInfoModel2.imMsgContent = bdpAppContext.getAppInfo().getAppName();
                    ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).share(currentActivity, shareInfoModel, c491620J9p);
                }
            }, false);
        } else {
            BdpLogger.e("ScreenshotShareHelper", "current activity is null");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$358(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.errInfo.errCode == DefLocalErrorCode.success.code) {
            ((SubscribeFeedServiceImpl) aLambdaS948S0100000_11.l0).exitSubscribeFeedTemplate = (SubscribeFeedTemplateModel) it.data;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadExitSubscribeDialog: get template failed, errMsg=");
            sb.append(it.errInfo.msg);
            BdpLogger.d("SubscribeFeedCardService", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$363(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        JSONObject jSONObject = (JSONObject) param.data;
        if (jSONObject != null) {
            FeedBackRedDotTipsHelper feedBackRedDotTipsHelper = (FeedBackRedDotTipsHelper) aLambdaS948S0100000_11.l0;
            boolean zOptBoolean = jSONObject.optBoolean("has_reply", false);
            SharedPreferences.Editor editorEdit = feedBackRedDotTipsHelper.getUnReadMsgStatusSp().edit();
            editorEdit.putBoolean("unread_msg_status_key", zOptBoolean);
            if (!zOptBoolean) {
                editorEdit.putLong("newest_reply_status_false_key", System.currentTimeMillis());
            }
            editorEdit.apply();
            return Boolean.valueOf(zOptBoolean);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        View view;
        int i;
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        WeakReference<View> weakReference = ((FeedBackRedDotTipsHelper) aLambdaS948S0100000_11.l0).moreUnReadMsgDotViewWeak;
        int i2 = 0;
        if (weakReference != null && (view = weakReference.get()) != null) {
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        WeakReference<View> weakReference2 = ((FeedBackRedDotTipsHelper) aLambdaS948S0100000_11.l0).feedbackUnreadDotViewWeak;
        if (weakReference2 != null) {
            View view2 = weakReference2.get();
            if (view2 != null) {
                if (!zBooleanValue) {
                    i2 = 8;
                }
                view2.setVisibility(i2);
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$365(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        JSONObject jSONObject = (JSONObject) param.data;
        if (jSONObject != null) {
            ((AwemeFeedWidgetServiceImpl) aLambdaS948S0100000_11.l0).setMNeedGuidance(jSONObject.optBoolean("if_need_guidance", false));
        }
        BdpAppContext appContext = ((AwemeFeedWidgetServiceImpl) aLambdaS948S0100000_11.l0).getAppContext();
        boolean mNeedGuidance = ((AwemeFeedWidgetServiceImpl) aLambdaS948S0100000_11.l0).getMNeedGuidance();
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_sidebar_deformation_qualification_launch_request_result", appContext, null, null);
        c473260IaPLIZ.LIZ.kv("is_qualified", Integer.valueOf(mNeedGuidance ? 1 : 0));
        c473260IaPLIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao mFileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(mFileDao, "mFileDao");
        ((MiniGameCloudAbilityV2) aLambdaS948S0100000_11.l0).LIZJ = mFileDao;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMiniGameFileDao success fileDao = ");
        MiniAppFileDao miniAppFileDao = ((MiniGameCloudAbilityV2) aLambdaS948S0100000_11.l0).LIZJ;
        if (miniAppFileDao == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileDao");
            miniAppFileDao = null;
        }
        sb.append(miniAppFileDao);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MiniGameCloudAbilityV2", objArr);
        MiniGameCloudAbilityV2 miniGameCloudAbilityV2 = (MiniGameCloudAbilityV2) aLambdaS948S0100000_11.l0;
        miniGameCloudAbilityV2.getClass();
        BdpLogger.i("MiniGameCloudAbilityV2", "checkXplayPluginAndInitCloudGame start");
        BdpPool.runOnMain(new ALambdaS842S0100000_11(miniGameCloudAbilityV2, 393));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao mFileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(mFileDao, "mFileDao");
        ((MiniGameCloudAbilityV2) aLambdaS948S0100000_11.l0).LIZJ = mFileDao;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMiniGameFileDao success fileDao = ");
        MiniAppFileDao miniAppFileDao = ((MiniGameCloudAbilityV2) aLambdaS948S0100000_11.l0).LIZJ;
        if (miniAppFileDao == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileDao");
            miniAppFileDao = null;
        }
        sb.append(miniAppFileDao);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MiniGameCloudAbilityV2", objArr);
        ((MiniGameCloudAbilityV2) aLambdaS948S0100000_11.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 397)).appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 398)).combine(AFLambdaS424S0000000_11.get$arr$(146)).join(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 399)).certain(new ALambdaS998S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 26));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime rt = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(rt, "rt");
        BdpLogger.i(((JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "mgl--- setupEngine bindJscBindMeta ready");
        TMGRuntime tMGRuntime = (TMGRuntime) rt;
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS587S0200000_11((JscCoreService) aLambdaS948S0100000_11.l0, tMGRuntime, 172)).appendJoin(new ALambdaS587S0200000_11(tMGRuntime, (JscCoreService) aLambdaS948S0100000_11.l0, 173)).appendJoin(new ALambdaS948S0100000_11(tMGRuntime, 409)).combine(new ALambdaS948S0100000_11(tMGRuntime, 410)).join(new ALambdaS587S0200000_11((JscCoreService) aLambdaS948S0100000_11.l0, tMGRuntime, 174));
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 407)).appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 408)).combine(AFLambdaS424S0000000_11.get$arr$(152)).join(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 411)).certain(new ALambdaS998S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 35));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Intrinsics.checkNotNullParameter(it, "it");
        SchemaInfo schemeInfo = ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && InteractionSdkKt.openGameUseInteractionSdk(schemeInfo)) {
            ((JscCoreService) aLambdaS948S0100000_11.l0).mStartGameServicePostResult.setValueIfAbsent(null);
        } else if (((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().isSCGame()) {
            BdpLogger.i(((JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "sc wait mStartGameServicePostResult");
        } else {
            ((JscCoreService) aLambdaS948S0100000_11.l0).loadStartGameServiceTask().start();
        }
        return Chain.Companion.create().waitIfAbsent(((JscCoreService) aLambdaS948S0100000_11.l0).mStartGameServicePostResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap<String, TMGRuntime> linkedHashMap = NormalGameRuntimeCache.LJIIIIZZ;
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS948S0100000_11.l0;
        synchronized (linkedHashMap) {
            for (Map.Entry<String, TMGRuntime> entry : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), miniAppFileDao.cachePkgId)) {
                    return entry.getValue();
                }
            }
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String startPage;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        if (((SchemaInfo) aLambdaS948S0100000_11.l0).getStartPage() == null) {
            startPage = "";
        } else {
            startPage = ((SchemaInfo) aLambdaS948S0100000_11.l0).getStartPage();
            Intrinsics.checkNotNull(startPage);
        }
        String pagePath = AppConfigParser.getPagePath(startPage);
        join.put("_page_path_", pagePath);
        return MiniAppSources.loadFileDaoAndCached(hostApplication, (SchemaInfo) aLambdaS948S0100000_11.l0, TriggerType.preload, false).join(new ALambdaS230S1100000_11((SchemaInfo) aLambdaS948S0100000_11.l0, pagePath, 70)).join(new ALambdaS142S1000000_11(pagePath, 33));
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unity preload bundle supported ");
            sb.append(UnityGameRuntimeCache.LJ);
            BdpLogger.i("UnityGameRuntimeCache", StringBuilderCache.release(sb));
            if (!UnityGameRuntimeCache.LJ) {
                return null;
            }
            ((TMGRuntime) aLambdaS948S0100000_11.l0).LJIILLIIL.clear();
            TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS948S0100000_11.l0;
            tMGRuntime.LJIIZILJ = 0L;
            return tMGRuntime;
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
        BaseBundleModel baseBundleModel = (BaseBundleModel) aLambdaS948S0100000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadIdleJsc jsc start hasTakeRuntime:");
        AtomicBoolean atomicBoolean = UnityGameRuntimeCache.LIZLLL;
        sb.append(atomicBoolean.get());
        BdpLogger.i("UnityGameRuntimeCache", StringBuilderCache.release(sb));
        if (!atomicBoolean.get()) {
            synchronized (UnityGameRuntimeCache.LIZJ) {
                TMGRuntime tMGRuntime = UnityGameRuntimeCache.LIZIZ;
                if (tMGRuntime != null) {
                    if (baseBundleModel == null || unityGameRuntimeCache.LIZ(tMGRuntime, baseBundleModel)) {
                    }
                } else {
                    tMGRuntime = null;
                }
                UnityGameRuntimeCache.LIZIZ = unityGameRuntimeCache.LIZJ(baseBundleModel);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#preloadIdleJsc (suc) jsc=");
                sb2.append(UnityGameRuntimeCache.LIZIZ);
                BdpLogger.i("UnityGameRuntimeCache", StringBuilderCache.release(sb2));
                if (tMGRuntime != null) {
                    tMGRuntime.release();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String startPage;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        if (((SchemaInfo) aLambdaS948S0100000_11.l0).getStartPage() == null) {
            startPage = "";
        } else {
            startPage = ((SchemaInfo) aLambdaS948S0100000_11.l0).getStartPage();
            Intrinsics.checkNotNull(startPage);
        }
        join.put("_page_path_", AppConfigParser.getPagePath(startPage));
        return MiniAppSources.loadFileDaoAndCached(hostApplication, (SchemaInfo) aLambdaS948S0100000_11.l0, TriggerType.preload, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        List<XPluginPkgInfo> listLJI = ((MiniAppFileDao) aLambdaS948S0100000_11.l0).metaInfo.LJI();
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS948S0100000_11.l0;
        for (XPluginPkgInfo xPluginPkgInfo : listLJI) {
            try {
                miniAppFileDao.metaInfo.LJIIIZ().pluginGroup.open(xPluginPkgInfo.LIZ().id);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.launchschedule.subschedule.MiniGameLaunchScheduler$requestMiniGameMetaPkg$4$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open plugin ");
                sb.append(xPluginPkgInfo.LIZ().id);
                sb.append(" error: ");
                sb.append(e.getMessage());
                BdpLogger.e("GameLaunchScheduler", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        final InnerInteractAppView innerInteractAppView = ((InteractViewService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractViewService.class)).getInnerInteractAppView();
        map.put("__PkgLoadProcessCallback", new PkgLoadProcessCallback() { // from class: X.0IY5
            @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback
            public final void progress(long j, long j2, PkgInfo pkgInfo) {
                Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
                int iMax = Math.max(0, (int) Math.min(100.0f, (j2 / j) * 100));
                BdpLogger.i("LaunchSchedulerServiceI", "launch progress:", Integer.valueOf(iMax));
                innerInteractAppView.LJFF(iMax);
            }
        });
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = fileDao.getPkgInfoDependByPageUrl("");
        ArrayList arrayList = new ArrayList();
        for (MiniAppPkgInfo miniAppPkgInfo : pkgInfoDependByPageUrl) {
            arrayList.add(fileDao.getPkgReaderAndCached(miniAppPkgInfo));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            BdpLogger.d("GameLaunchScheduler", "mini_game_meta_log sendAppLaunch 3 err = null");
            String appId = ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.e.getAppId();
            if (appId == null) {
                appId = "";
            }
            LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(appId);
            if (launchInfoLJIIIIZZ != null) {
                launchInfoLJIIIIZZ.envReady(((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.e.getVersionCode());
            }
        }
        ((FileService) ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getService(FileService.class)).cleanTempDirAsync();
        BdpLogger.d("GameLaunchScheduler", "mini_game_meta_log sendAppLaunch 4");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameEnginePushStreamCaster stopLiveCast isLiveCasting");
        sb.append(((GameEnginePushStreamCaster) aLambdaS948S0100000_11.l0).LJ);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        GameEnginePushStreamCaster gameEnginePushStreamCaster = (GameEnginePushStreamCaster) aLambdaS948S0100000_11.l0;
        synchronized (gameEnginePushStreamCaster.LIZLLL) {
            if (!gameEnginePushStreamCaster.LJ) {
                return Chain.Companion.simple(null);
            }
            GameEnginePushStreamCaster gameEnginePushStreamCaster2 = (GameEnginePushStreamCaster) aLambdaS948S0100000_11.l0;
            synchronized (gameEnginePushStreamCaster2.LIZLLL) {
                gameEnginePushStreamCaster2.LJ = false;
            }
            return ((GameEnginePushStreamCaster) aLambdaS948S0100000_11.l0).LIZJ.stop();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        String stackTraceString = Log.getStackTraceString(e);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(e)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load meta or pkg error:");
        sb.append(stackTraceString);
        String strRelease = StringBuilderCache.release(sb);
        InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl = (InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("load meta or pkg error:");
        sb2.append(stackTraceString);
        interactLaunchSchedulerServiceImpl.reportLaunchError(-1, StringBuilderCache.release(sb2));
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).handleLaunchError(e, -1, strRelease);
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).setMLastErrorMsg(stackTraceString);
        BdpLogger.e("LaunchSchedulerServiceI", "load meta or pkg error", e.getMessage(), stackTraceString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0;
        synchronized (miniGameLiveCastWrapper.LJIIIZ) {
            miniGameLiveCastWrapper.LJIIIIZZ = LiveCastStatus.CASTING;
        }
        ((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LIZ(AFLambdaS364S0000000_11.get$arr$(69));
        C483860IrV c483860IrV = ((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LIZJ;
        c483860IrV.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouyinHostIpcProviderImpl notifyLiveResultToLiveBiz appId ");
        sb.append(c483860IrV.LIZ);
        sb.append(" errMsg:");
        sb.append((String) null);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        MiniGameEventBridge miniGameEventBridge = MiniGameEventBridge.INSTANCE;
        String str = c483860IrV.LIZ;
        Bundle bundle = new Bundle();
        bundle.putBoolean("result", true);
        miniGameEventBridge.dispatchEventAsync(str, "on_live_biz_cast_result", bundle);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowCaptureCaster stopLiveCast isLiveCasting");
        sb.append(((WindowCaptureCaster) aLambdaS948S0100000_11.l0).LJ);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        WindowCaptureCaster windowCaptureCaster = (WindowCaptureCaster) aLambdaS948S0100000_11.l0;
        synchronized (windowCaptureCaster.LIZLLL) {
            if (!windowCaptureCaster.LJ) {
                return Chain.Companion.simple(null);
            }
            WindowCaptureCaster windowCaptureCaster2 = (WindowCaptureCaster) aLambdaS948S0100000_11.l0;
            synchronized (windowCaptureCaster2.LIZLLL) {
                windowCaptureCaster2.LJ = false;
                C0JA9 c0ja9 = windowCaptureCaster2.LJIIIZ;
                if (c0ja9 != null) {
                    QmiHandler.removeCallbacksAndMessages2(c0ja9, null);
                }
                ImageWriter imageWriter = windowCaptureCaster2.LJIIJ;
                if (imageWriter != null) {
                    imageWriter.close();
                }
                windowCaptureCaster2.LJIIJ = null;
                windowCaptureCaster2.LJ();
            }
            return ((WindowCaptureCaster) aLambdaS948S0100000_11.l0).LIZJ.stop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$458(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        LoginMiniAppModel loginMiniAppModel = (LoginMiniAppModel) param.data;
        if (loginMiniAppModel != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", loginMiniAppModel.data.code);
            jSONObject.put("anonymousCode", loginMiniAppModel.data.anonymousCode);
            jSONObject.put("isLogin", loginMiniAppModel.data.isLogin);
            jSONObject.put("cloudCode", loginMiniAppModel.data.cloudCode);
            jSONObject.put("cloudAnonymousCode", loginMiniAppModel.data.cloudAnonymousCode);
            InterfaceC486890IwO interfaceC486890IwO = (InterfaceC486890IwO) aLambdaS948S0100000_11.l0;
            String str = loginMiniAppModel.data.session;
            if (str == null) {
                str = "";
            }
            interfaceC486890IwO.onLoginSuccess(str, jSONObject);
        } else {
            ((InterfaceC486890IwO) aLambdaS948S0100000_11.l0).onLoginFail(param.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((InteractPerformanceService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractPerformanceService.class)).isReportPerformance()) {
            final GameInfoTask gameInfoTask = new GameInfoTask(((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext());
            ((InteractPerformanceService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractPerformanceService.class)).setGameInfoTask(gameInfoTask);
            final Handler jsHandler = ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getMTMPRuntime().getJsHandler();
            if (jsHandler != null) {
                final InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl = (InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0;
                jsHandler.post(new Runnable() { // from class: X.0IYr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final SonicRenderService sonicRenderService = (SonicRenderService) interactLaunchSchedulerServiceImpl.getAppContext().getService(SonicRenderService.class);
                        sonicRenderService.openPerformanceMonitor();
                        final Handler handler = jsHandler;
                        final GameInfoTask gameInfoTask2 = gameInfoTask;
                        final InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl2 = interactLaunchSchedulerServiceImpl;
                        handler.postDelayed(new Runnable() { // from class: X.0IYt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String performanceMonitorData = sonicRenderService.getPerformanceMonitorData();
                                GameInfoTask gameInfoTask3 = gameInfoTask2;
                                gameInfoTask3.getClass();
                                if (TextUtils.isEmpty(performanceMonitorData)) {
                                    BdpLogger.e("GameInfoTask", "setJsonStr null ", new RuntimeException().getStackTrace());
                                }
                                gameInfoTask3.d = performanceMonitorData;
                                handler.postDelayed(this, ((InteractPerformanceService) interactLaunchSchedulerServiceImpl2.getAppContext().getService(InteractPerformanceService.class)).getMGetEngineMonitorDataInterval());
                            }
                        }, 1000L);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$462(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String str;
        CleanShareModel.DataModel dataModel;
        CleanShareModel.DataModel dataModel2;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        CleanShareModel cleanShareModel = (CleanShareModel) param.data;
        String str2 = null;
        if (cleanShareModel != null && (dataModel2 = cleanShareModel.data) != null) {
            str = dataModel2.status;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "success")) {
            BdpLogger.d(((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS948S0100000_11.l0).LIZ, "cleanUselessShare success");
        } else {
            String str3 = ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS948S0100000_11.l0).LIZ;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanUselessShare fail err code:");
            sb.append(param.errInfo.errCode);
            sb.append(" status:");
            CleanShareModel cleanShareModel2 = (CleanShareModel) param.data;
            if (cleanShareModel2 != null && (dataModel = cleanShareModel2.data) != null) {
                str2 = dataModel.status;
            }
            sb.append(str2);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.d(str3, objArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Exception exc = (Exception) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (exc == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncUpdateMiniAppMetaAndPkg appId:");
        sb.append(((MiniAppFileDao) aLambdaS948S0100000_11.l0).metaInfo.appId);
        sb.append(" error:");
        sb.append(Log.getStackTraceString(exc));
        String strRelease = StringBuilderCache.release(sb);
        BdpLogger.e("important_key_log", strRelease);
        throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, strRelease, exc, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        BdpLogger.i(((PkgSources) aLambdaS948S0100000_11.l0).TAG, "mgl--- loadMiniGameFileDao start");
        ((GameTimeline) ((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().getService(GameTimeline.class)).metaLoadBegin();
        Application applicationContext = ((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext();
        SchemaInfo schemeInfo = ((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        return MiniAppSources.loadFileDaoAndCached(applicationContext, schemeInfo, TriggerType.start_page, true).map(new ALambdaS948S0100000_11((PkgSources) aLambdaS948S0100000_11.l0, 472)).certain(new ALambdaS998S0100000_11((PkgSources) aLambdaS948S0100000_11.l0, 47));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$481(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        UserIdRequesterModel.DataModel dataModel;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        UserIdRequesterModel userIdRequesterModel = (UserIdRequesterModel) result.data;
        if (userIdRequesterModel != null) {
            dataModel = userIdRequesterModel.data;
        } else {
            dataModel = null;
        }
        TTCode code = TTCodeHolder.getCode(((UserIdRequester) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext());
        if (dataModel != null) {
            return new NetResult(SafetyUtil.AESDecrypt(code.i, code.v, dataModel.uid), result.headers, result.errInfo);
        }
        return new NetResult(null, result.headers, result.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        final String sonicId = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(sonicId, "sonicId");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        Runnable runnable = new Runnable() { // from class: X.0IYo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                puppetValueSuspendChain.resume(sonicId);
            }
        };
        InteractViewService interactViewService = (InteractViewService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractViewService.class);
        ViewGroup containerView = interactViewService.getContainerView();
        if (!interactViewService.useFixSizeRootView()) {
            if (containerView != null) {
                TimonTransmit.android_view_View_post(containerView, runnable);
            } else {
                BdpPool.postMain(runnable);
            }
            return (String) puppetValueSuspendChain.suspend();
        }
        return sonicId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String errMsg = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("down load image fail,errMsg: ");
        sb.append(errMsg);
        sb.append(", errCode: ");
        sb.append(iIntValue);
        BdpLogger.e("XGroundMediaDownloadListener", StringBuilderCache.release(sb));
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context applicationContext = ((XGroundMediaDownloadListener) aLambdaS948S0100000_11.l0).LIZ.getApplicationContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        toastUtils.showToast(applicationContext, "保存失败", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String errMsg = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("down load fail,errMsg: ");
        sb.append(errMsg);
        sb.append(", errCode: ");
        sb.append(iIntValue);
        BdpLogger.e("XGroundMediaDownloadListener", StringBuilderCache.release(sb));
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        Context applicationContext = ((XGroundMediaDownloadListener) aLambdaS948S0100000_11.l0).LIZ.getApplicationContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        toastUtils.showToast(applicationContext, "保存失败", 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$492(kotlin.jvm.internal.ALambdaS948S0100000_11 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            java.lang.Number r7 = (java.lang.Number) r7
            float r2 = r7.floatValue()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter r0 = (com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter) r0
            org.json.JSONObject r1 = r0.n
            r5 = 0
            if (r1 == 0) goto L66
            java.lang.String r0 = "enable"
            boolean r0 = r1.optBoolean(r0, r5)     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L66
            java.lang.String r0 = "x"
            int r7 = r1.optInt(r0)     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = "y"
            int r6 = r1.optInt(r0)     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = "width"
            int r4 = r1.optInt(r0)     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = "height"
            int r3 = r1.optInt(r0)     // Catch: java.lang.Exception -> L4d
            if (r4 == 0) goto L66
            if (r3 == 0) goto L66
            double r0 = (double) r2     // Catch: java.lang.Exception -> L4d
            int r2 = com.ss.android.ugc.aweme.base.utils.UnitUtils.px2dp(r0)     // Catch: java.lang.Exception -> L4d
            double r0 = (double) r8     // Catch: java.lang.Exception -> L4d
            int r1 = com.ss.android.ugc.aweme.base.utils.UnitUtils.px2dp(r0)     // Catch: java.lang.Exception -> L4d
            if (r7 > r2) goto L5a
            int r7 = r7 + r4
            if (r2 > r7) goto L5a
            r0 = 1
            goto L5b
        L4d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pla5.f.ut.fee290"
            java.lang.String r2 = "isfepla3gesareena2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L66
        L5a:
            r0 = 0
        L5b:
            if (r0 == 0) goto L66
            if (r6 > r1) goto L6b
            int r6 = r6 + r3
            if (r1 > r6) goto L6b
            r0 = 1
        L63:
            if (r0 == 0) goto L66
            r5 = 1
        L66:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        L6b:
            r0 = 0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$492(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        final String subViewSonicId = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(subViewSonicId, "subViewSonicId");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        Runnable runnable = new Runnable() { // from class: X.0IYp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                puppetValueSuspendChain.resume(subViewSonicId);
            }
        };
        InteractViewService interactViewService = (InteractViewService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractViewService.class);
        ViewGroup floatContainerView = interactViewService.getFloatContainerView();
        if (!interactViewService.useFixSizeFloatView()) {
            if (floatContainerView != null) {
                TimonTransmit.android_view_View_post(floatContainerView, runnable);
            } else {
                BdpPool.postMain(runnable);
            }
            return (String) puppetValueSuspendChain.suspend();
        }
        return subViewSonicId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        AbsPkgSource absPkgSource = (AbsPkgSource) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(AbsPkgSource.class);
        Application applicationContext = ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext();
        SchemaInfo schemeInfo = ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().a.getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        AbsPkgSource.asyncUpdateMiniAppMetaAndPkg$default(absPkgSource, applicationContext, schemeInfo, fileDao.metaInfo, null, 8, null);
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().a.setMetaInfo(fileDao.metaInfo);
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).dispatchMetaReady(fileDao.metaInfo);
        BdpLogger.i("LaunchSchedulerServiceI", "interact game dispatch meta ready");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws CancelEvent, Event {
        JsWorker bindWorker;
        Flow map = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i("DebugWebViewControl", "RegulusVConsole in publish 1");
        if (it instanceof TMARuntime) {
            BdpLogger.i("DebugWebViewControl", "RegulusVConsole in publish 2");
            TMARuntime tMARuntime = (TMARuntime) it;
            if (tMARuntime != null && (bindWorker = tMARuntime.getBindWorker()) != null) {
                return ((DebugWebViewControl) aLambdaS948S0100000_11.l0).mJsWorker.setValueIfAbsent(bindWorker);
            }
            throw new Event("not support worker");
        }
        throw new CancelEvent("not TMARuntime");
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        File fileLIZIZ = MiniAppIndustrySdkManager.getCurIndustrySdkDao().LIZIZ(((JsFileFromInfo) aLambdaS948S0100000_11.l0).fileName);
        String srcString = null;
        if (fileLIZIZ.exists()) {
            byte[] bytes = IOUtils.readBytes(fileLIZIZ.getAbsolutePath());
            if (bytes != null) {
                String str = ((JsFileFromInfo) aLambdaS948S0100000_11.l0).fileName;
                EnumJsType.IndustrySdkService industrySdkService = EnumJsType.IndustrySdkService.INSTANCE;
                if (Intrinsics.areEqual(str, industrySdkService.name)) {
                    srcString = industrySdkService.toSrcString();
                }
                return new JsLoaderBase.JsData(bytes, "success", srcString, null);
            }
            return new JsLoaderBase.JsData(null, "read file failed", null, JsLoaderBase.LoadScriptErrorCode.OTHER);
        }
        return new JsLoaderBase.JsData(null, "success", null, JsLoaderBase.LoadScriptErrorCode.FILE_NOT_FOUNT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#createWorker (failed) worker=");
            sb.append(((JsWorker) aLambdaS948S0100000_11.l0).workerPortIdStr);
            BdpLogger.e("JsRuntimeCache", StringBuilderCache.release(sb), event);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#createWorker (success) worker=");
            sb2.append(((JsWorker) aLambdaS948S0100000_11.l0).workerPortIdStr);
            BdpLogger.i("JsRuntimeCache", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.isJsFilePostSuc(EnumJsType.IndustrySdkService.INSTANCE.toSrcString())) {
            return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime().join(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 537));
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String src = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(src, "src");
        ((PageTimeline) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(PageTimeline.class)).setStartUpAppServiceStatus(JsLoadStatus.BeginEval.INSTANCE);
        if (src.length() == 0) {
            return Chain.Companion.simple(null);
        }
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.exeJsFileIfNot(src, 0L, com.tt.miniapp.jsbridge.JscCoreService.Companion.getFailToReject(), new ALambdaS140S1200000_11(join, (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, src, 22));
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        BdpLogger.i("LaunchSchedulerServiceI", "runtime start load game.js");
        Chain<N> map = ((GameJsCoreService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(GameJsCoreService.class)).loadStartAppLaunchTask().map(new ALambdaS94S0100100_11(SystemClock.elapsedRealtime(), (InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0, 1));
        map.postOnMain();
        return map.map(new ALambdaS948S0100000_11((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0, 56));
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        HashSet hashSet;
        Looper looper;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((JsWorker) aLambdaS948S0100000_11.l0).isReleased.compareAndSet(false, true)) {
            ((JsWorker) aLambdaS948S0100000_11.l0).logInfo("JsWorker", "#release jsc=");
            ((JsWorker) aLambdaS948S0100000_11.l0).getWorkerBridge().release();
            BdpHandler bdpHandler = ((JsWorker) aLambdaS948S0100000_11.l0).mJsThreadHandler;
            if (bdpHandler != null && (looper = bdpHandler.getLooper()) != null) {
                ThreadMethodProxy.quit(looper);
            }
            JsWorker jsWorker = (JsWorker) aLambdaS948S0100000_11.l0;
            synchronized (jsWorker.mExeJsSuspendTask) {
                hashSet = new HashSet(jsWorker.mExeJsSuspendTask);
                jsWorker.mExeJsSuspendTask.clear();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((PuppetValue) it.next()).resume(new CancelEvent("jsc call release"));
            }
            C477680IhX c477680IhX = RegulusManager.LIZ;
            RegulusManager.LIZIZ.set(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        final PreLaunchJsStatus item = (PreLaunchJsStatus) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(item, "item");
        if (!Intrinsics.areEqual(item.getStatus(), PreLaunchJsStatus.Status.InjectPreLaunchJs.INSTANCE)) {
            return Chain.Companion.simple(Boolean.FALSE);
        }
        final JsWorker jsWorker = (JsWorker) aLambdaS948S0100000_11.l0;
        return jsWorker.exeInJsc("removePrelaunchJs", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker$removePreLaunchJs$2$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) throws ErrorCodeEvent {
                try {
                    JsWorker jsWorker2 = jsWorker;
                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                    ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(item, 118);
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        V8Serializer v8Serializer = new V8Serializer(byteBufferAlloc, 1);
                        v8Serializer.value((Function1<? super ObjectSerializer, Unit>) aLambdaS895S0100000_11);
                        ByteBuffer byteBufferCrop = v8Serializer.crop();
                        if (jsWorker2.enableNativBridge) {
                            UniApp uniApp = jsWorker2.uniApp;
                            Intrinsics.checkNotNull(uniApp);
                            uniApp.sendToJSC("removePrelaunchJs", byteBufferCrop);
                        } else {
                            ctx.push("removePrelaunchJs");
                            ctx.pushSerialized(byteBufferCrop);
                            ctx.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
                        }
                    } finally {
                        BufferPool.release(byteBufferAlloc);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.jsw.JsWorker$removePreLaunchJs$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    throw new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CONFIG_EXECUTE_ERROR, "removePrelaunchJs error:", e, null);
                }
            }
        }).map(new ALambdaS587S0200000_11((JsWorker) aLambdaS948S0100000_11.l0, item, 241));
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String updateVersionStr = ((JsWorker) aLambdaS948S0100000_11.l0).getBaseBundle().getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
        Intrinsics.checkNotNullExpressionValue(updateVersionStr, "baseBundle.getVersionInfo().updateVersionStr");
        if (event == null) {
            String preloadId = ((JsWorker) aLambdaS948S0100000_11.l0).getPreloadId();
            JsWorker jsWorker = (JsWorker) aLambdaS948S0100000_11.l0;
            int i = jsWorker.workerPortId;
            long jsCoreLoadDuration = jsWorker.getJsCoreLoadDuration();
            BdpPreloadTimelineUtil bdpPreloadTimelineUtil = BdpPreloadTimelineUtil.INSTANCE;
            Intrinsics.checkNotNullParameter(preloadId, "preloadId");
            BdpPreloadTimelineUtil.LIZ.workerCreatedSuc(preloadId, i, jsCoreLoadDuration, updateVersionStr);
            return event;
        }
        String preloadId2 = ((JsWorker) aLambdaS948S0100000_11.l0).getPreloadId();
        int i2 = ((JsWorker) aLambdaS948S0100000_11.l0).workerPortId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create worker failed:");
        sb.append(Log.getStackTraceString(event));
        String msg = StringBuilderCache.release(sb);
        BdpPreloadTimelineUtil bdpPreloadTimelineUtil2 = BdpPreloadTimelineUtil.INSTANCE;
        Intrinsics.checkNotNullParameter(preloadId2, "preloadId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPreloadTimelineUtil.LIZ.workerCreatedFailed(preloadId2, i2, updateVersionStr, msg);
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Throwable e = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(e, "e");
        String stackTraceString = Log.getStackTraceString(e);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(e)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load meta or pkg or game.js error:");
        sb.append(stackTraceString);
        String strRelease = StringBuilderCache.release(sb);
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).reportLaunchError(-1, strRelease);
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).handleLaunchError(e, -1, strRelease);
        BdpLogger.e("LaunchSchedulerServiceI", "load meta or pkg error", e.getMessage(), stackTraceString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaProjectorLiveCaster stopLiveCast isLiveCasting");
        sb.append(((MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0).isLiveCasting());
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        Object mLock = ((MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0).getMLock();
        MediaProjectorLiveCaster mediaProjectorLiveCaster = (MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0;
        synchronized (mLock) {
            if (!mediaProjectorLiveCaster.isLiveCasting()) {
                return Chain.Companion.simple(null);
            }
            return ((MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0).getFrameReader().stop().map(new ALambdaS948S0100000_11((MediaProjectorLiveCaster) aLambdaS948S0100000_11.l0, 581));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowCaptureCaster stopLiveCast isLiveCasting");
        sb.append(((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0).isLiveCasting());
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        Object mLock = ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0).getMLock();
        com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster = (com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0;
        synchronized (mLock) {
            if (!windowCaptureCaster.isLiveCasting()) {
                return Chain.Companion.simple(null);
            }
            Object mLock2 = ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0).getMLock();
            com.tt.miniapp.livecast.core.WindowCaptureCaster windowCaptureCaster2 = (com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0;
            synchronized (mLock2) {
                windowCaptureCaster2.setLiveCasting(false);
                WindowCaptureCaster.CaptureHandler captureHandler = windowCaptureCaster2.mHandler;
                if (captureHandler != null) {
                    QmiHandler.removeCallbacksAndMessages2(captureHandler, null);
                }
                ImageWriter imageWriter = windowCaptureCaster2.mImageWriter;
                if (imageWriter != null) {
                    imageWriter.close();
                }
                windowCaptureCaster2.mImageWriter = null;
                windowCaptureCaster2.releaseCacheBitmap();
            }
            return ((com.tt.miniapp.livecast.core.WindowCaptureCaster) aLambdaS948S0100000_11.l0).getFrameReader().stop();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$606(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        C478750IjG c478750IjG = (C478750IjG) result.data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPhoneNumberList errCode: ");
        sb.append(result.errInfo.errCode);
        BdpLogger.d("PhoneNumberAuthViewV2", StringBuilderCache.release(sb));
        if (c478750IjG != null) {
            ((PhoneNumberAuthViewV2) aLambdaS948S0100000_11.l0).renderPhoneNumberListView(new JSONArray(c478750IjG.LIZ.LIZ));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestPhoneNumberList failed: ");
            sb2.append(result.errInfo.errCode);
            sb2.append(", ");
            sb2.append(result.errInfo.msg);
            BdpLogger.e("PhoneNumberAuthViewV2", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        ArrayList arrayList = new ArrayList();
        Map<String, ?> all = PreloadInfoRecorder.INSTANCE.getSp((Context) aLambdaS948S0100000_11.l0).getAll();
        Intrinsics.checkNotNullExpressionValue(all, "all");
        Context context = (Context) aLambdaS948S0100000_11.l0;
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && (entry.getValue() instanceof String)) {
                PreloadInfoRecorder preloadInfoRecorder = PreloadInfoRecorder.INSTANCE;
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "it.key");
                PreloadInfoRecorder.PreloadRecord preloadRecord = preloadInfoRecorder.getPreloadRecord(context, key);
                if (preloadRecord != null) {
                    arrayList.add(preloadRecord);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (!PreloadInfoRecorder.INSTANCE.enableRecord((Context) aLambdaS948S0100000_11.l0)) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        return Chain.Companion.create().asList(new ALambdaS948S0100000_11((Context) aLambdaS948S0100000_11.l0, 607)).each(AFLambdaS424S0000000_11.get$arr$(217)).map(new ALambdaS948S0100000_11((Context) aLambdaS948S0100000_11.l0, 608));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$615(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String str;
        C480260Ilh c480260Ilh;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request generate schema sign success: ");
        sb.append(it);
        BdpLogger.i("SignatureContextService", StringBuilderCache.release(sb));
        AbsentValue<String> absentValue = ((SignatureContextService) aLambdaS948S0100000_11.l0).signAbsentValue;
        if (absentValue != null) {
            C480250Ilg c480250Ilg = (C480250Ilg) it.data;
            if (c480250Ilg == null || (c480260Ilh = c480250Ilg.LIZ) == null || (str = c480260Ilh.LIZ) == null) {
                str = "";
            }
            return absentValue.setValueIfAbsent(str);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MicroAppCommentOverviewModel microAppCommentOverviewModel = (MicroAppCommentOverviewModel) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MicroAppCommentOverviewModel microAppCommentOverviewModel2 = null;
        ((TradeEvaluationContextService) aLambdaS948S0100000_11.l0).tradeDataFlow = null;
        if (microAppCommentOverviewModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request trade data success: ");
            sb.append(microAppCommentOverviewModel);
            BdpLogger.i("TradeEvaluationContextService", StringBuilderCache.release(sb));
            TradeEvaluationContextService tradeEvaluationContextService = (TradeEvaluationContextService) aLambdaS948S0100000_11.l0;
            if (TradeEvaluationRequestKt.canShow(microAppCommentOverviewModel)) {
                microAppCommentOverviewModel2 = microAppCommentOverviewModel;
            }
            tradeEvaluationContextService.tradeDataCache = microAppCommentOverviewModel2;
            ((TradeEvaluationContextService) aLambdaS948S0100000_11.l0).dispatchTradeData(microAppCommentOverviewModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (((BlankViewUtil.DetectorConfig) aLambdaS948S0100000_11.l0).getInteractiveBlankDetectionEnabled()) {
            return BlankViewUtil.INSTANCE.checkBlank(bitmap);
        }
        return Chain.Companion.simple(new BlankViewUtil.DetectResult(true, false, false, false, "", null, null, null, null, null, "", 0L, -1L, -1L, -1L, -1L, false, -1, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (((BlankViewUtil.DetectorConfig) aLambdaS948S0100000_11.l0).getInteractivePartialBlankDetectionEnabled()) {
            return BlankViewUtil.INSTANCE.checkPartialBlank(bitmap, null, (BlankViewUtil.DetectorConfig) aLambdaS948S0100000_11.l0, null);
        }
        return Chain.Companion.simple(new BlankViewUtil.DetectResult(false, true, false, false, "", null, null, null, null, null, "", 0L, -1L, -1L, -1L, -1L, false, -1, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$633(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Exception {
        Flow map = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (errorCodeEvent == 0) {
            if (!((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).isLineUpPage()) {
                ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mWebView.openSkeleton();
            }
            ((LaunchScheduler) ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mApp.getService(LaunchScheduler.class)).onTemplateLoaded();
            if (((SkeletonService) ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mApp.getService(SkeletonService.class)).getSkeletonStrategy() == 1) {
                ((LaunchScheduler) ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mApp.getService(LaunchScheduler.class)).removeLoadingWithAnimator();
            }
            return (Void) errorCodeEvent;
        }
        throw errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Chain<ErrorCodeEvent> chainWaitNativeMessagePort = ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mWebView.waitNativeMessagePort();
        if (((MpTimeLineReporterService) ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).miniAppContext.getService(MpTimeLineReporterService.class)).getTraceMode() == 0 && !((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).getDebugger().LIZJ() && !((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).isWebViewEnableTrace()) {
            return chainWaitNativeMessagePort;
        }
        chainWaitNativeMessagePort.runOnMain();
        return chainWaitNativeMessagePort.map(new ALambdaS948S0100000_11((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0, 634));
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        SchemaInfo schemeInfo = ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).miniAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((com.tt.miniapp.jsbridge.JscCoreService) ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).miniAppContext.getService(com.tt.miniapp.jsbridge.JscCoreService.class)).makeAppEnterForegroundData(schemeInfo));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "miniAppContext.getServic…ta(schemaInfo).toString()");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttJSBridge.subscribeHandler('onAppEnterForeground',");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            NativeNestWebViewLoadBase nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#onViewResume (line up page) enterForegroundData=");
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            nativeNestWebViewLoadBase.logInfo(StringBuilderCache.release(sb2));
            ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mWebView.evaluateJavascript(strRelease, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig config = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(config, "config");
        String strMakeWebViewParam = ((LineUpService) ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).miniAppContext.getService(LineUpService.class)).makeWebViewParam(PageUtil.isTabPage(((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).getMPageUrl(), config));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttJSBridge.subscribeHandler('onPageLineUp',");
        sb.append(strMakeWebViewParam);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        NativeNestWebViewLoadBase nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#sendLineUpDataToWeb param=");
        sb2.append(strMakeWebViewParam);
        nativeNestWebViewLoadBase.logInfo(StringBuilderCache.release(sb2));
        ((NativeNestWebViewLoadBase) aLambdaS948S0100000_11.l0).mWebView.evaluateJavascript(strRelease, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            NestWebView nestWebView = (NestWebView) aLambdaS948S0100000_11.l0;
            nestWebView.logInfo(nestWebView.TAG, " loadScriptAsync pageFrame not found page frame");
        }
        ArrayList arrayList = new ArrayList();
        NestWebView nestWebView2 = (NestWebView) aLambdaS948S0100000_11.l0;
        for (Object obj3 : list) {
            if (!nestWebView2.hasLoadJsFile(((PkgFileData) obj3).LIZIZ)) {
                arrayList.add(obj3);
            }
        }
        if (arrayList.isEmpty()) {
            NestWebView nestWebView3 = (NestWebView) aLambdaS948S0100000_11.l0;
            nestWebView3.logInfo(nestWebView3.TAG, " loadScriptAsync pageFrame eval list is empty");
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsLoaderBase.JsData jsData = (JsLoaderBase.JsData) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsData, "jsData");
        byte[] bArr = jsData.data;
        if (bArr != null) {
            NestWebView nestWebView = (NestWebView) aLambdaS948S0100000_11.l0;
            Intrinsics.checkNotNull(bArr);
            return nestWebView.evalJavascript("", new String(bArr, Charsets.UTF_8), null).map(AFLambdaS424S0000000_11.get$arr$(228));
        }
        JsLoaderBase.LoadScriptErrorCode loadScriptErrorCode = jsData.errorCode;
        if (loadScriptErrorCode == null) {
            loadScriptErrorCode = JsLoaderBase.LoadScriptErrorCode.INTERNAL_ERROR;
        }
        return Chain.Companion.simple(TuplesKt.to(Integer.valueOf(loadScriptErrorCode.getCode()), jsData.msg));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Exception exc = (Exception) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (exc == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncUpdateMiniAppMetaAndPkg appId:");
        sb.append(((MiniAppFileDao) aLambdaS948S0100000_11.l0).metaInfo.appId);
        sb.append(" error:");
        sb.append(Log.getStackTraceString(exc));
        String strRelease = StringBuilderCache.release(sb);
        BdpLogger.e("important_key_log", strRelease);
        throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, strRelease, exc, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Pair pair = (Pair) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (pair == null) {
            ((LoadScriptAsyncHandler) aLambdaS948S0100000_11.l0).callbackOk();
            BdpLogger.i("LoadScriptAsyncHandler", "LoadScriptAsync：success");
        } else {
            ((LoadScriptAsyncHandler) aLambdaS948S0100000_11.l0).callbackFail(((Number) pair.getFirst()).intValue(), (String) pair.getSecond(), "F");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoadScriptAsync fail: ");
            sb.append((String) pair.getSecond());
            BdpLogger.i("LoadScriptAsyncHandler", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Application applicationContext = ((InteractPkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().getApplicationContext();
        SchemaInfo schemeInfo = ((InteractPkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        return MiniAppSources.loadFileDaoAndCached(applicationContext, schemeInfo, TriggerType.start_page, true).map(new ALambdaS948S0100000_11((InteractPkgSourceImpl) aLambdaS948S0100000_11.l0, 69)).certain(AFLambdaS473S0000000_11.get$arr$(1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        ((PageTimeline) ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getService(PageTimeline.class)).setCreateLaunchRouteParamTime(Long.valueOf(System.currentTimeMillis()));
        final PageRouteParams pageRouteParams = (PageRouteParams) it.getFirst();
        final AppConfig appConfig = (AppConfig) it.getSecond();
        if (((Boolean) BdpAnnieConfig.LJFF.getValue()).booleanValue()) {
            final AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS948S0100000_11.l0;
            BdpPool.urgentRunOnMain(new Runnable() { // from class: X.0IXF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((AppbrandViewWindowRoot) appLaunchScheduler.LJ.getValue()).setupLaunch(appConfig, pageRouteParams);
                }
            }, "urgent setupLaunch");
        } else {
            ((AppbrandViewWindowRoot) ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LJ.getValue()).setupLaunch(appConfig, pageRouteParams);
        }
        return ((AbsPkgSource) ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getService(AbsPkgSource.class)).loadMiniAppFileDao();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().i("AbsLaunchScheduler", "#requestAnnieMiniAppMeta (3. onRemoteDebugFinish)");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LJIIJJI();
        final AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS948S0100000_11.l0;
        appLaunchScheduler.LIZJ().delayTask("asyncUpdateMiniAppMetaAndPkg", new ALambdaS536S0200000_11(appLaunchScheduler, new AsyncUpdateMetaCallback() { // from class: X.0IX3
            @Override // com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback
            public final void onSuccess(boolean z) {
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.base.AsyncUpdateMetaCallback
            public final void onFailure(ErrorCode.META errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                ErrorCodeEvent errorCodeEvent = new ErrorCodeEvent(errorCode, "", null, null);
                if (errorCode == ErrorCode.META.OFFLINE && !appLaunchScheduler.LIZ.isDestroyed()) {
                    appLaunchScheduler.LIZIZ().offline(errorCodeEvent, appLaunchScheduler.LIZ.getAppInfo().getMetaInfo());
                }
                if (errorCode == ErrorCode.META.FORCE_FALLBACK_TO_NOT_ONLINE && !appLaunchScheduler.LIZ.isDestroyed()) {
                    appLaunchScheduler.LIZIZ().forceFallbackToNotOnline(errorCodeEvent);
                }
            }
        }, 15));
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().i("AbsLaunchScheduler", "#requestAnnieMiniAppMeta (4. updateRequestMetaSuccess)");
        ((AppLaunchScheduler) aLambdaS948S0100000_11.l0).LJIILIIL(fileDao);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws JSONException {
        Throwable error = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(error, "error");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", "0").put("error_msg", String.valueOf(error.getMessage()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「图片检测」error = ");
        sb.append(error.getMessage());
        BdpLogger.e("PICS_CHECK", StringBuilderCache.release(sb));
        StrategyEventHelper strategyEventHelper = StrategyEventHelper.INSTANCE;
        AppInfo appInfo = ((MiniAppContext) aLambdaS948S0100000_11.l0).getAppInfo();
        Intrinsics.checkNotNullExpressionValue(appInfo, "appContext.appInfo");
        strategyEventHelper.reportInferenceResult(appInfo, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0ImD] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String appId = ((AntiAddictionUseCase) aLambdaS948S0100000_11.l0).LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        final C480550ImA c480550ImA = new C480550ImA(appId);
        final ?? r4 = new Object() { // from class: X.0ImD
        };
        final AntiAddictionUseCase.AntiAddictionRequestCallback antiAddictionRequestCallback = new AntiAddictionUseCase.AntiAddictionRequestCallback((AntiAddictionUseCase) aLambdaS948S0100000_11.l0);
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("antiAddictionQuery");
        c480550ImA.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0Im8
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C480540Im9> netResult;
                HashMap map2;
                String str;
                JSONObject jSONObject;
                try {
                    getClass();
                    getHostUrl("antiAddictionQuery");
                    getClass();
                    stageStartUp(reqInfoCollect, "https://webcast-open.amemv.com", "/webcast/game_openapi/anti_addiction/query/");
                    getClass();
                    map2 = new HashMap();
                    str = ((C480550ImA) c480550ImA).LIZ;
                } finally {
                    try {
                        stageFinish(reqInfoCollect, netResult, "");
                        antiAddictionRequestCallback.onResult(netResult);
                    } catch (Throwable th) {
                    }
                }
                if (str.length() == 0) {
                    throw new ReqParamError("app_id is empty!");
                }
                map2.put(Constants.APP_ID, str);
                Uri.Builder builderPath = Uri.parse("https://webcast-open.amemv.com").buildUpon().path("/webcast/game_openapi/anti_addiction/query/");
                for (Map.Entry entry : map2.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("GET");
                bdpRequest.setNeedAddCommonParam(true);
                getClass();
                bdpRequest.setConnectTimeOut(6000L);
                bdpRequest.setWriteTimeOut(6000L);
                bdpRequest.setReadTimeOut(6000L);
                AbstractC480560ImB abstractC480560ImB = c480550ImA;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                abstractC480560ImB.getClass();
                stageRequest(reqInfoCollect, map2, bdpRequest);
                BdpResponse bdpResponseDoRequest = doRequest("antiAddictionQuery", bdpRequest);
                stageResponse(reqInfoCollect, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                    C480540Im9 c480540Im9 = new C480540Im9(jSONObject2);
                    if (jSONObject2.has("data")) {
                        jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
                    } else {
                        jSONObject = null;
                    }
                    c480540Im9.LIZ = jSONObject;
                    AbstractC480560ImB abstractC480560ImB2 = c480550ImA;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    abstractC480560ImB2.getClass();
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c480540Im9, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    AbstractC480560ImB abstractC480560ImB3 = c480550ImA;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), abstractC480560ImB3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                stageFinish(reqInfoCollect, netResult, "");
                antiAddictionRequestCallback.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = c480550ImA.buildTask("antiAddictionQuery");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean z;
        boolean z2;
        String interactionSchema;
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null) {
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS948S0100000_11.l0;
            if (InteractionSdkKt.openGameUseInteractionSdk(schemaInfo) && ((interactionSchema = miniAppMetaInfo.getInteractionSchema()) == null || interactionSchema.length() == 0)) {
                z = true;
            } else {
                z = false;
            }
            if (miniAppMetaInfo.isGame && miniAppMetaInfo.type != schemaInfo.getTechType() && ((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).isInGameEngineChangeConfig(miniAppMetaInfo.appId)) {
                z2 = true;
            } else {
                z2 = false;
            }
            long j = miniAppMetaInfo.versionCode;
            MiniAppMetaLoader.LIZ.getClass();
            if (j >= MiniAppMetaLoader.LIZJ(schemaInfo) && !z && !z2) {
                return miniAppMetaInfo;
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (miniAppMetaInfo != null && MiniAppMetaLoader.checkMetaValid((Context) aLambdaS948S0100000_11.l0, miniAppMetaInfo) == null) {
            if (MiniAppMetaLoader.LIZLLL(miniAppMetaInfo)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("meta resp time is invalid, metaInfo:");
                sb.append(miniAppMetaInfo);
                BdpLogger.d("MiniAppMetaLoader", StringBuilderCache.release(sb));
                return Chain.Companion.simple(null);
            }
            long jLIZIZ = MiniAppMetaLoader.LIZIZ((Context) aLambdaS948S0100000_11.l0);
            if (jLIZIZ < 0) {
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace("miniapp loadUsableLocalMeta no expireTime,direct use local meta.", null);
                }
                return Chain.Companion.simple(miniAppMetaInfo);
            }
            return new MiniAppFileDao((Context) aLambdaS948S0100000_11.l0, miniAppMetaInfo).LIZJ().map((MiniAppFileDao$getMetaUpdateTime$1) new Function2<Flow, JSONObject, Long>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao$getMetaUpdateTime$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Long invoke(Flow flow, JSONObject jSONObject) {
                    Flow map = flow;
                    JSONObject it = jSONObject;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Long.valueOf(it.optLong("meta_update_time", 0L));
                }
            }).map(new ALambdaS94S0100100_11(jLIZIZ, miniAppMetaInfo, 2));
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Throwable {
        InputStream inputStreamVisitAssetsFile;
        FileOutputStream fileOutputStream;
        Flow map = (Flow) obj;
        PluginMetaInfo pluginMetaInfo = (PluginMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (pluginMetaInfo != null) {
            final PluginFileDao pluginFileDao = new PluginFileDao(pluginMetaInfo, (Context) aLambdaS948S0100000_11.l0);
            final File fileLIZ = pluginFileDao.LIZ();
            try {
                File parentFile = fileLIZ.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                fileOutputStream = new FileOutputStream(fileLIZ.getAbsolutePath());
                try {
                    BdpAssetsService bdpAssetsService = (BdpAssetsService) BdpManager.getInst().getService(BdpAssetsService.class);
                    Object value = pluginFileDao.metaInfo.LJIIIIZZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-paths>(...)");
                    inputStreamVisitAssetsFile = bdpAssetsService.visitAssetsFile((String) ((List) value).get(0));
                } catch (Throwable th) {
                    th = th;
                    inputStreamVisitAssetsFile = null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamVisitAssetsFile = null;
                fileOutputStream = null;
            }
            try {
                IOUtils.copyFile(inputStreamVisitAssetsFile, fileOutputStream);
                pluginFileDao.LJFF(new Runnable() { // from class: X.0IVp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        fileLIZ.renameTo(pluginFileDao.LIZJ());
                    }
                });
                IOUtils.close(fileOutputStream);
                IOUtils.close(inputStreamVisitAssetsFile);
            } catch (Throwable th3) {
                th = th3;
                IOUtils.close(fileOutputStream);
                IOUtils.close(inputStreamVisitAssetsFile);
                if (!fileLIZ.exists()) {
                    throw th;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(pluginFileDao.LIZIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(pluginFileDao.LIZJ());
                return null;
            }
            if (!fileLIZ.exists()) {
                if (pluginFileDao.LIZJ().exists()) {
                    return pluginFileDao;
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(pluginFileDao.LIZIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(pluginFileDao.LIZJ());
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        C497660JWv it = (C497660JWv) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        GetIdentityInfoApiHandler getIdentityInfoApiHandler = (GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0;
        getIdentityInfoApiHandler.getClass();
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("identity_name", it.LIZ);
        sandboxJsonObject.put("identity_code", it.LIZIZ);
        builder.setExtraData(sandboxJsonObject);
        if (Intrinsics.areEqual(BreakingChangeService.getNativeBreakingChangeType$default((BreakingChangeService) getIdentityInfoApiHandler.LIZ.getService(BreakingChangeService.class), getIdentityInfoApiHandler.getApiName(), null, 2, null), "logic_change")) {
            builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(18));
        } else {
            builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(1));
        }
        AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.IDENTITY_INFO), builder.build());
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        Chain map = chainCreate.map(new ALambdaS587S0200000_11(getIdentityInfoApiHandler, appPermissionRequest, 66)).map(AFLambdaS424S0000000_11.get$arr$(68));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_112 = new ALambdaS948S0100000_11((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0, 139);
        Chain chainCatchJava = map.catchJava(AuthDenyError.class, new ICnCall() { // from class: X.0HoP
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_112;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
        final ALambdaS948S0100000_11 aLambdaS948S0100000_113 = new ALambdaS948S0100000_11((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0, 140);
        Chain chainCatchJava2 = chainCatchJava.catchJava(PrivacyAuthDenyError.class, new ICnCall() { // from class: X.0HoQ
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_113;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
        final ALambdaS948S0100000_11 aLambdaS948S0100000_114 = new ALambdaS948S0100000_11((GetIdentityInfoApiHandler) aLambdaS948S0100000_11.l0, 141);
        return chainCatchJava2.catchJava(PrivacyScopeBeyondError.class, new ICnCall() { // from class: X.0HoR
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_114;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Boolean boolValueOf;
        C475700IeL c475700IeL;
        boolean z;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C475710IeM c475710IeM = (C475710IeM) param.data;
        if (c475710IeM != null && (c475700IeL = c475710IeM.LIZ) != null) {
            if (c475700IeL.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
            if (boolValueOf == null) {
            }
            return new NetResult(boolValueOf, param.origin, param.headers, param.errInfo);
        }
        boolValueOf = null;
        ErrorInfo errorInfo = param.errInfo;
        if (errorInfo.tr == null) {
            int i = errorInfo.errCode;
            if (i == DefLocalErrorCode.netNotAvailableError.code) {
                errorInfo.tr = new Throwable(C488070IyI.LIZ(((FollowServiceImpl) aLambdaS948S0100000_11.l0).ERROR_CODE_NONETWORK, "no network"));
            } else if (i == DefLocalErrorCode.netError.code) {
                errorInfo.tr = new Exception(C488070IyI.LIZ(((FollowServiceImpl) aLambdaS948S0100000_11.l0).ERROR_CODE_NETWORK_ERROR, "response null"));
            } else if (i == DefLocalErrorCode.reqParamError.code) {
                errorInfo.tr = new Exception("request build error");
            } else if (i == DefLocalErrorCode.resultParseError.code) {
                errorInfo.tr = new Exception(C488070IyI.LIZ(((FollowServiceImpl) aLambdaS948S0100000_11.l0).ERROR_CODE_NETWORK_ERROR, "response json parse error"));
            } else if (errorInfo.isServerErrCode) {
                ErrorInfo errorInfo2 = param.errInfo;
                int i2 = errorInfo2.errCode;
                int i3 = (((FollowServiceImpl) aLambdaS948S0100000_11.l0).ERROR_CODE_NETWORK_ERROR * 10) + i2;
                String str = errorInfo2.msg;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code:");
                sb.append(i3);
                sb.append(",raw code:");
                sb.append(i2);
                sb.append(",description:");
                sb.append(str);
                errorInfo.tr = new Exception(StringBuilderCache.release(sb));
            }
        }
        return new NetResult(boolValueOf, param.origin, param.headers, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Object objCertain;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        ArrayList arrayList = (ArrayList) aLambdaS948S0100000_11.l0;
        if (arrayList.isEmpty()) {
            objCertain = Chain.simple(new ArrayList());
        } else {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            BatchMetaParams batchMetaParams = new BatchMetaParams(SchemaInfo.VersionType.current.name(), jSONArray.toString());
            android.util.Pair<String, String> dyeRequestTagHeader = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getDyeRequestTagHeader(false);
            if (dyeRequestTagHeader != null) {
                HashMap map = new HashMap();
                batchMetaParams.headers = map;
                map.put(dyeRequestTagHeader.first, dyeRequestTagHeader.second);
            }
            objCertain = new MiniAppMetaRequester(hostApplication, TriggerType.jump_batch).requestMiniAppBatchMeta(batchMetaParams).certain((ICertainCall<List<MiniAppMetaInfo>, N>) new ICertainCall<List<MiniAppMetaInfo>, List<MetaInfo>>() { // from class: X.0IYb
                @Override // com.bytedance.bdp.appbase.chain.ICertainCall
                public final List<MetaInfo> call(List<MiniAppMetaInfo> list, Throwable th, Flow flow) {
                    return new ArrayList(list);
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(objCertain, "requestBatchMeta(idList)");
        return objCertain;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, final Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        SignatureContextService signatureContextService = (SignatureContextService) ((ShareRequester) aLambdaS948S0100000_11.l0).LIZ.getService(SignatureContextService.class);
        AbsentValue<String> signatureAbsentValue = signatureContextService.getSignatureAbsentValue();
        if (signatureAbsentValue != null && signatureContextService.isEnabled() && signatureContextService.getWaitTime() > 0) {
            String str = ((ShareRequester) aLambdaS948S0100000_11.l0).LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to wait signature generate, max wait time: ");
            sb.append(signatureContextService.getWaitTime());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", current: ");
            sb2.append(System.currentTimeMillis());
            BdpLogger.i(str, StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
            Chain<N> chainWaitIfAbsent = Chain.Companion.create().waitIfAbsent(signatureAbsentValue, signatureContextService.getWaitTime());
            final ALambdaS948S0100000_11 aLambdaS948S0100000_112 = new ALambdaS948S0100000_11((ShareRequester) aLambdaS948S0100000_11.l0, 183);
            return chainWaitIfAbsent.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hof
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object param, Flow flow) {
                    Function2 function2 = aLambdaS948S0100000_112;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return function2.invoke(flow, param);
                }
            }).map(new Function2<Flow, String, Object>() { // from class: com.bytedance.bdp.app.miniapp.se.share.ShareRequester$requestShareMessage$chain$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Flow flow, String str2) {
                    Flow map = flow;
                    String it = str2;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return obj2;
                }
            });
        }
        return Chain.Companion.simple(obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, final Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        SignatureContextService signatureContextService = (SignatureContextService) ((ShareRequester) aLambdaS948S0100000_11.l0).LIZ.getService(SignatureContextService.class);
        AbsentValue<String> signatureAbsentValue = signatureContextService.getSignatureAbsentValue();
        if (signatureAbsentValue != null && signatureContextService.isEnabled() && signatureContextService.getWaitTime() > 0) {
            String str = ((ShareRequester) aLambdaS948S0100000_11.l0).LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to wait signature generate, max wait time: ");
            sb.append(signatureContextService.getWaitTime());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", current: ");
            sb2.append(System.currentTimeMillis());
            BdpLogger.i(str, StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
            Chain<N> chainWaitIfAbsent = Chain.Companion.create().waitIfAbsent(signatureAbsentValue, signatureContextService.getWaitTime());
            final ALambdaS948S0100000_11 aLambdaS948S0100000_112 = new ALambdaS948S0100000_11((ShareRequester) aLambdaS948S0100000_11.l0, 186);
            return chainWaitIfAbsent.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hog
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object param, Flow flow) {
                    Function2 function2 = aLambdaS948S0100000_112;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return function2.invoke(flow, param);
                }
            }).map(new Function2<Flow, String, Object>() { // from class: com.bytedance.bdp.app.miniapp.se.share.ShareRequester$requestShareMessageV2$chain$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Flow flow, String str2) {
                    Flow map = flow;
                    String it = str2;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    Intrinsics.checkNotNullParameter(it, "it");
                    return obj2;
                }
            });
        }
        return Chain.Companion.simple(obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        JSONObject jSONObject;
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        FavoriteService.AddFavoriteResult addFavoriteResult = (FavoriteService.AddFavoriteResult) result.getData();
        if (addFavoriteResult != null) {
            jSONObject = addFavoriteResult.getServerResponse();
        } else {
            jSONObject = null;
        }
        if (result.isSuccess()) {
            AddToFavoritesApiHandler addToFavoritesApiHandler = (AddToFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            C0JB8 c0jb8 = new C0JB8();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            c0jb8.LIZ.put("response", jSONObject);
            addToFavoritesApiHandler.callbackOk(c0jb8.LIZ);
        } else if (result.isCustomerBizError() && jSONObject != null) {
            AddToFavoritesApiHandler addToFavoritesApiHandler2 = (AddToFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = addToFavoritesApiHandler2.getApiName();
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, CallbackDataHelper.internalErrorExtraInfo(errMsg), 10401, 91, "F");
            C0JB8 c0jb82 = new C0JB8();
            c0jb82.LIZ.put("response", jSONObject);
            builderCreateFail.responseData(c0jb82.LIZ);
            addToFavoritesApiHandler2.callbackData(builderCreateFail.build());
        } else {
            AddToFavoritesApiHandler addToFavoritesApiHandler3 = (AddToFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            addToFavoritesApiHandler3.callbackData(addToFavoritesApiHandler3.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        JSONObject jSONObject;
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        FavoriteService.GetFavoritesResult getFavoritesResult = (FavoriteService.GetFavoritesResult) result.getData();
        if (getFavoritesResult != null) {
            jSONObject = getFavoritesResult.getServerResponse();
        } else {
            jSONObject = null;
        }
        if (result.isSuccess()) {
            GetFavoritesListApiHandler getFavoritesListApiHandler = (GetFavoritesListApiHandler) aLambdaS948S0100000_11.l0;
            C488770IzQ c488770IzQ = new C488770IzQ();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            c488770IzQ.LIZ.put("response", jSONObject);
            getFavoritesListApiHandler.callbackOk(c488770IzQ.LIZ);
        } else if (result.isCustomerBizError() && jSONObject != null) {
            GetFavoritesListApiHandler getFavoritesListApiHandler2 = (GetFavoritesListApiHandler) aLambdaS948S0100000_11.l0;
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = getFavoritesListApiHandler2.getApiName();
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, CallbackDataHelper.internalErrorExtraInfo(errMsg), 10401, 91, "F");
            C488770IzQ c488770IzQ2 = new C488770IzQ();
            c488770IzQ2.LIZ.put("response", jSONObject);
            builderCreateFail.responseData(c488770IzQ2.LIZ);
            getFavoritesListApiHandler2.callbackData(builderCreateFail.build());
        } else {
            GetFavoritesListApiHandler getFavoritesListApiHandler3 = (GetFavoritesListApiHandler) aLambdaS948S0100000_11.l0;
            getFavoritesListApiHandler3.callbackData(getFavoritesListApiHandler3.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        long jLongValue;
        boolean z;
        Flow map = (Flow) obj;
        final MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Long orNull = MiniAppFileManager.getLatestUsedTime(fileDao.LIZ, fileDao.metaInfo.appId).getOrNull();
        if (orNull != null) {
            jLongValue = orNull.longValue();
        } else {
            jLongValue = -1;
        }
        if (jLongValue <= 0) {
            z = true;
        } else {
            z = false;
        }
        C489900J2z.LIZ().LIZLLL(z);
        String str = ((ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0).TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMiniAppFileDao checkIsOpenCloud latestUsedTime = ");
        sb.append(jLongValue);
        sb.append("  iSNewUser = ");
        sb.append(z);
        sb.append(' ');
        BdpLogger.i(str, StringBuilderCache.release(sb));
        BdpPool.execute(new ALambdaS536S0200000_11(fileDao, (ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0, 49));
        fileDao.attachedContextId = ((ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().getUniqueId();
        ((ScGamePkgSourceImpl) aLambdaS948S0100000_11.l0).getAppContext().addLifeObserver(new ILifecycleObserver() { // from class: com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl$loadMiniAppFileDao$3$1$2
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    MiniAppFileDao miniAppFileDao = fileDao;
                    miniAppFileDao.attachedContextId = null;
                    BdpPool.execute(new ALambdaS842S0100000_11(miniAppFileDao, 296));
                }
            }
        });
        return fileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        File ctxFilesDir = MglStorageUtils.getCtxFilesDir(HostAppInfoUtil.getHostApplication().getApplicationContext(), "bdp/launchcache/");
        if (ctxFilesDir.exists() && ctxFilesDir.isDirectory() && (fileArrListFiles = ctxFilesDir.listFiles()) != null) {
            MicroGameReportDataCreator microGameReportDataCreator = (MicroGameReportDataCreator) aLambdaS948S0100000_11.l0;
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                    if (StringsKt__StringsJVMKt.startsWith$default(name, "appid_", false, 2, null)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "appDir.name");
                        String strSubstring = name2.substring(6);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (microGameReportDataCreator.checkIsMicroGameByMeta(strSubstring) && (fileArrListFiles2 = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles2) {
                                if (file2.isDirectory()) {
                                    String name3 = file2.getName();
                                    Intrinsics.checkNotNullExpressionValue(name3, "verDir.name");
                                    if (StringsKt__StringsJVMKt.startsWith$default(name3, "ver_", false, 2, null)) {
                                        linkedHashMap.put(strSubstring, Long.valueOf(IOUtils.getFileSize(file)));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        long jLongValue;
        long jLongValue2;
        Flow combine = (Flow) obj;
        MultiResult.Multi2 multi = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(multi, "multi");
        ArrayList arrayList = new ArrayList();
        Set<String> setKeySet = ((Map) multi.getP1()).keySet();
        MicroGameReportDataCreator microGameReportDataCreator = (MicroGameReportDataCreator) aLambdaS948S0100000_11.l0;
        for (String str : setKeySet) {
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("mp_id", str);
                jsonObject.addProperty("tech_type", (Number) 2);
                Long l = (Long) ((Map) multi.getP1()).get(str);
                long jLongValue3 = 0;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                jsonObject.addProperty("pkg_size", Long.valueOf(jLongValue));
                Pair pair = (Pair) ((Map) multi.getP2()).get(str);
                if (pair != null) {
                    jLongValue2 = ((Number) pair.getFirst()).longValue();
                } else {
                    jLongValue2 = 0;
                }
                jsonObject.addProperty("user_file_size", Long.valueOf(jLongValue2));
                Pair pair2 = (Pair) ((Map) multi.getP2()).get(str);
                if (pair2 != null) {
                    jLongValue3 = ((Number) pair2.getSecond()).longValue();
                }
                jsonObject.addProperty("user_file_nums", Long.valueOf(jLongValue3));
                jsonObject.addProperty("local_storage_size", Long.valueOf(microGameReportDataCreator.getLocalStorageCacheSize(str)));
                Result.m1866constructorimpl(Boolean.valueOf(arrayList.add(jsonObject)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.bas1.uti.ca.MicroGameReportDataCreator$getReportModel$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((SCIGGameDataCollect) aLambdaS948S0100000_11.l0).getPkgPathList().isEmpty()) {
            File file = new File((String) CollectionsKt___CollectionsKt.first((List) ((SCIGGameDataCollect) aLambdaS948S0100000_11.l0).getPkgPathList()));
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "tt", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file2.getAbsolutePath());
                            sb.append("/current");
                            File file3 = new File(StringBuilderCache.release(sb));
                            if (file3.exists()) {
                                String name2 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "appDir.name");
                                linkedHashMap.put(name2, Long.valueOf(IOUtils.getFileSize(file3)));
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((SCIGGameDataCollect) aLambdaS948S0100000_11.l0).getStoragePathList().isEmpty()) {
            File file = new File((String) CollectionsKt___CollectionsKt.first((List) ((SCIGGameDataCollect) aLambdaS948S0100000_11.l0).getStoragePathList()));
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "tt", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file2.getAbsolutePath());
                            sb.append("/current");
                            File file3 = new File(StringBuilderCache.release(sb));
                            if (file3.exists()) {
                                String name2 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "appDir.name");
                                linkedHashMap.put(name2, Long.valueOf(IOUtils.getFileSize(file3)));
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((SCIGGameDataCollect) aLambdaS948S0100000_11.l0).getUserFilePathList().isEmpty()) {
            File file = new File(((SCIGGameDataCollect) aLambdaS948S0100000_11.l0).getGameMainPath());
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                SCIGGameDataCollect sCIGGameDataCollect = (SCIGGameDataCollect) aLambdaS948S0100000_11.l0;
                for (File file2 : fileArrListFiles) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) CollectionsKt___CollectionsKt.last((List) sCIGGameDataCollect.getUserFilePathList()));
                    sb.append("/_uc_");
                    sb.append(file2.getName());
                    sb.append(file2.getName());
                    sb.append(".v2.playerprefs.xml");
                    File file3 = new File(StringBuilderCache.release(sb));
                    if (file3.exists()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                        linkedHashMap.put(name, Long.valueOf(file3.length()));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((SCNativeGameDataCollect) aLambdaS948S0100000_11.l0).getStoragePathList().isEmpty()) {
            File file = new File(((SCNativeGameDataCollect) aLambdaS948S0100000_11.l0).getGameMainPath());
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                SCNativeGameDataCollect sCNativeGameDataCollect = (SCNativeGameDataCollect) aLambdaS948S0100000_11.l0;
                for (File file2 : fileArrListFiles) {
                    long fileSize = 0;
                    if (file2.isDirectory()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "tt", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((String) CollectionsKt___CollectionsKt.first((List) sCNativeGameDataCollect.getStoragePathList()));
                            sb.append('/');
                            sb.append(file2.getName());
                            sb.append("/current");
                            File file3 = new File(StringBuilderCache.release(sb));
                            if (file3.exists()) {
                                fileSize = 0 + IOUtils.getFileSize(file3);
                            }
                        }
                    }
                    if (sCNativeGameDataCollect.getStoragePathList().size() > 1 && !TextUtils.isEmpty((CharSequence) CollectionsKt___CollectionsKt.last((List) sCNativeGameDataCollect.getStoragePathList()))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((String) CollectionsKt___CollectionsKt.last((List) sCNativeGameDataCollect.getStoragePathList()));
                        sb2.append(file2.getName());
                        sb2.append("/current");
                        File file4 = new File(StringBuilderCache.release(sb2));
                        if (file4.exists()) {
                            fileSize += IOUtils.getFileSize(file4);
                        }
                    }
                    String name2 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "appDir.name");
                    linkedHashMap.put(name2, Long.valueOf(fileSize));
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((SCWebGLGameDataCollect) aLambdaS948S0100000_11.l0).getPkgPathList().isEmpty()) {
            File file = new File((String) CollectionsKt___CollectionsKt.first((List) ((SCWebGLGameDataCollect) aLambdaS948S0100000_11.l0).getPkgPathList()));
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "tt", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('/');
                            sb.append(file2.getAbsolutePath());
                            sb.append("/current/package");
                            File file3 = new File(StringBuilderCache.release(sb));
                            if (file3.exists() && file3.isDirectory()) {
                                long fileSize = IOUtils.getFileSize(file3);
                                String name2 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "appDir.name");
                                linkedHashMap.put(name2, Long.valueOf(fileSize));
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        long fileSize;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((SCWebGLGameDataCollect) aLambdaS948S0100000_11.l0).getUserFilePathList().isEmpty()) {
            File file = new File((String) CollectionsKt___CollectionsKt.first((List) ((SCWebGLGameDataCollect) aLambdaS948S0100000_11.l0).getUserFilePathList()));
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "tt", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file2.getAbsolutePath());
                            sb.append("/current/user/data");
                            File file3 = new File(StringBuilderCache.release(sb));
                            if (file3.exists()) {
                                fileSize = IOUtils.getFileSize(file3);
                            } else {
                                fileSize = 0;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(file2.getAbsolutePath());
                            sb2.append("/current/user/idbfs");
                            File file4 = new File(StringBuilderCache.release(sb2));
                            if (file4.exists()) {
                                fileSize += IOUtils.getFileSize(file4);
                            }
                            String name2 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "appDir.name");
                            linkedHashMap.put(name2, Long.valueOf(fileSize));
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        JSONObject jSONObject;
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        FavoriteService.AddFavoriteResult addFavoriteResult = (FavoriteService.AddFavoriteResult) result.getData();
        if (addFavoriteResult != null) {
            jSONObject = addFavoriteResult.getServerResponse();
        } else {
            jSONObject = null;
        }
        if (result.isSuccess()) {
            com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler addToFavoritesApiHandler = (com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            AbsAddToFavoritesApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsAddToFavoritesApiHandler.CallbackParamBuilder.create();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            callbackParamBuilderCreate.response(jSONObject);
            addToFavoritesApiHandler.callbackOk(callbackParamBuilderCreate.build());
        } else if (result.isCustomerBizError() && jSONObject != null) {
            com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler addToFavoritesApiHandler2 = (com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = addToFavoritesApiHandler2.getApiName();
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, CallbackDataHelper.internalErrorExtraInfo(errMsg), 10401);
            AbsAddToFavoritesApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsAddToFavoritesApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate2.response(jSONObject);
            builderCreateFail.responseData(callbackParamBuilderCreate2.build());
            addToFavoritesApiHandler2.callbackData(builderCreateFail.build());
        } else {
            com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler addToFavoritesApiHandler3 = (com.bytedance.minigame.merge.cpapi.impl.handler.favorite.AddToFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            addToFavoritesApiHandler3.callbackData(addToFavoritesApiHandler3.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        JSONObject jSONObject;
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        FavoriteService.GetFavoritesResult getFavoritesResult = (FavoriteService.GetFavoritesResult) result.getData();
        if (getFavoritesResult != null) {
            jSONObject = getFavoritesResult.getServerResponse();
        } else {
            jSONObject = null;
        }
        if (result.isSuccess()) {
            com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler getFavoritesListApiHandler = (com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler) aLambdaS948S0100000_11.l0;
            AbsGetFavoritesListApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetFavoritesListApiHandler.CallbackParamBuilder.create();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            callbackParamBuilderCreate.response(jSONObject);
            getFavoritesListApiHandler.callbackOk(callbackParamBuilderCreate.build());
        } else if (result.isCustomerBizError() && jSONObject != null) {
            com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler getFavoritesListApiHandler2 = (com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler) aLambdaS948S0100000_11.l0;
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = getFavoritesListApiHandler2.getApiName();
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, CallbackDataHelper.internalErrorExtraInfo(errMsg), 10401);
            AbsGetFavoritesListApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsGetFavoritesListApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate2.response(jSONObject);
            builderCreateFail.responseData(callbackParamBuilderCreate2.build());
            getFavoritesListApiHandler2.callbackData(builderCreateFail.build());
        } else {
            com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler getFavoritesListApiHandler3 = (com.bytedance.minigame.merge.cpapi.impl.handler.favorite.GetFavoritesListApiHandler) aLambdaS948S0100000_11.l0;
            getFavoritesListApiHandler3.callbackData(getFavoritesListApiHandler3.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler = (RemoveFromFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            AbsRemoveFromFavoritesApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsRemoveFromFavoritesApiHandler.CallbackParamBuilder.create();
            JSONObject jSONObject = (JSONObject) result.getData();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            callbackParamBuilderCreate.response(jSONObject);
            removeFromFavoritesApiHandler.callbackOk(callbackParamBuilderCreate.build());
        } else if (result.isCustomerBizError() && result.getData() != null) {
            RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler2 = (RemoveFromFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = removeFromFavoritesApiHandler2.getApiName();
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, CallbackDataHelper.internalErrorExtraInfo(errMsg), 10401);
            AbsRemoveFromFavoritesApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsRemoveFromFavoritesApiHandler.CallbackParamBuilder.create();
            Object data = result.getData();
            Intrinsics.checkNotNull(data);
            callbackParamBuilderCreate2.response((JSONObject) data);
            builderCreateFail.responseData(callbackParamBuilderCreate2.build());
            removeFromFavoritesApiHandler2.callbackData(builderCreateFail.build());
        } else {
            RemoveFromFavoritesApiHandler removeFromFavoritesApiHandler3 = (RemoveFromFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            removeFromFavoritesApiHandler3.callbackData(removeFromFavoritesApiHandler3.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        DataFetchResult result = (DataFetchResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            SortFavoritesApiHandler sortFavoritesApiHandler = (SortFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            AbsSortFavoritesApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsSortFavoritesApiHandler.CallbackParamBuilder.create();
            JSONObject jSONObject = (JSONObject) result.getData();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            callbackParamBuilderCreate.response(jSONObject);
            sortFavoritesApiHandler.callbackOk(callbackParamBuilderCreate.build());
        } else if (result.isCustomerBizError() && result.getData() != null) {
            SortFavoritesApiHandler sortFavoritesApiHandler2 = (SortFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
            String apiName = sortFavoritesApiHandler2.getApiName();
            String errMsg = result.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            ApiCallbackData.Builder builderCreateFail = companion.createFail(apiName, CallbackDataHelper.internalErrorExtraInfo(errMsg), 10401);
            AbsSortFavoritesApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsSortFavoritesApiHandler.CallbackParamBuilder.create();
            Object data = result.getData();
            Intrinsics.checkNotNull(data);
            callbackParamBuilderCreate2.response((JSONObject) data);
            builderCreateFail.responseData(callbackParamBuilderCreate2.build());
            sortFavoritesApiHandler2.callbackData(builderCreateFail.build());
        } else {
            SortFavoritesApiHandler sortFavoritesApiHandler3 = (SortFavoritesApiHandler) aLambdaS948S0100000_11.l0;
            sortFavoritesApiHandler3.callbackData(sortFavoritesApiHandler3.buildCommonError(result));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ErrorInfo errorInfo = it.errInfo;
        int i = errorInfo.errCode;
        if (i == DefLocalErrorCode.success.code) {
            z = true;
        } else {
            z = false;
        }
        C479010Ijg c479010Ijg = (C479010Ijg) it.data;
        if (z && c479010Ijg != null) {
            int i2 = c479010Ijg.LIZJ;
            if (i2 != 1) {
                if (i2 != 3) {
                    ((GetGameClubDataApiHandler) aLambdaS948S0100000_11.l0).callbackAuthDeny();
                } else {
                    ((GetGameClubDataApiHandler) aLambdaS948S0100000_11.l0).callbackNotAuthorizeError();
                }
            } else {
                String str = c479010Ijg.LIZ;
                if (str == null) {
                    str = "{}";
                }
                JSONObject jSONObject = new JSONObject(str);
                GetGameClubDataApiHandler getGameClubDataApiHandler = (GetGameClubDataApiHandler) aLambdaS948S0100000_11.l0;
                C479070Ijm c479070Ijm = new C479070Ijm();
                c479070Ijm.LIZ.put("data", jSONObject);
                getGameClubDataApiHandler.callbackOk(c479070Ijm.LIZ);
            }
        } else if (i == DefLocalErrorCode.netNotAvailableError.code) {
            ((GetGameClubDataApiHandler) aLambdaS948S0100000_11.l0).callbackNetUnAvailableError();
        } else if (i == DefLocalErrorCode.netError.code) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errInfo=");
            sb.append(GsonProtectorUtils.toJson(new Gson(), it.errInfo));
            BdpLogger.i("GetGameClubDataApiHandler", StringBuilderCache.release(sb));
            ((GetGameClubDataApiHandler) aLambdaS948S0100000_11.l0).callbackServiceError();
        } else {
            ((GetGameClubDataApiHandler) aLambdaS948S0100000_11.l0).callbackInternalError(errorInfo.msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$290(kotlin.jvm.internal.ALambdaS948S0100000_11 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r8 = (com.bytedance.bdp.appbase.chain.Flow) r8
            com.bytedance.bdp.appbase.netapi.base.NetResult r9 = (com.bytedance.bdp.appbase.netapi.base.NetResult) r9
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            T r2 = r9.data
            r3 = 211002(0x3383a, float:2.95677E-40)
            r0 = 0
            r4 = 32
            if (r2 != 0) goto L83
            org.json.JSONObject r0 = r9.origin
            r6 = 0
            r2 = 1
            java.lang.String r5 = "GetRoomInfoApiHandler"
            if (r0 == 0) goto L2f
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            r1[r6] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L60
        L2f:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r0 = r0.msg
            r1.append(r0)
            java.lang.String r0 = " errCode:"
            r1.append(r0)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            int r0 = r0.errCode
            r1.append(r0)
            java.lang.String r0 = " netCode: "
            r1.append(r0)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.Integer r0 = r0.netCode
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r6] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r2)
        L60:
            java.lang.Object r2 = r7.l0
            com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler r2 = (com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            int r0 = r0.errCode
            r1.append(r0)
            r1.append(r4)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r0 = r0.msg
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.callbackFail(r0, r3)
        L80:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L83:
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r1 = ""
            if (r2 == 0) goto L8f
            java.lang.String r0 = "room_id"
            java.lang.String r0 = r2.optString(r0, r1)
        L8f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb6
            java.lang.Object r2 = r7.l0
            com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler r2 = (com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            int r0 = r0.errCode
            r1.append(r0)
            r1.append(r4)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r0 = r0.msg
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.callbackFail(r0, r3)
            goto L80
        Lb6:
            java.lang.Object r2 = r7.l0
            com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler r2 = (com.bytedance.minigame.merge.cpapi.impl.handler.live.GetRoomInfoApiHandler) r2
            com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRoomInfoApiHandler$CallbackParamBuilder r1 = com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRoomInfoApiHandler.CallbackParamBuilder.create()
            T r0 = r9.data
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r1.info(r0)
            java.lang.String r0 = "0"
            r1.errorCode(r0)
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = r1.build()
            r2.callbackOk(r0)
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$290(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        MiniAppMetaInfo miniAppMetaInfo;
        List<XPluginPkgInfo> listLJI;
        Flow join = (Flow) obj;
        JsRuntime runtime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        MetaInfo metaInfo = ((UnityMixService) aLambdaS948S0100000_11.l0).getAppContext().e.getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null && (listLJI = miniAppMetaInfo.LJI()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listLJI) {
                if (Intrinsics.areEqual(((XPluginPkgInfo) obj3).LIZ().id, "tt674511f8f84ea91612")) {
                    arrayList.add(obj3);
                }
            }
            UnityMixService unityMixService = (UnityMixService) aLambdaS948S0100000_11.l0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((JsRuntimeService) unityMixService.getAppContext().getService(JsRuntimeService.class)).postOnJsc("preloadPlugin", new ALambdaS484S0200000_11(runtime, (XPluginPkgInfo) it.next(), 11));
            }
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        SchemaInfo schemeInfo = ((GameJsCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS948S0100000_11.l0;
            gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "# (cold)");
            return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, 26)).appendJoin(new ALambdaS587S0200000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, schemeInfo, 7)).combine(new ALambdaS948S0100000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, 28)).join(new ALambdaS948S0100000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, 29)).certain(new ALambdaS998S0100000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, 1));
        }
        throw new Event("loadStartAppLaunchTask must set schemaInfo to appContext");
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        IBatManManger iBatManMangerLIZ;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        UnityWebGlGameAbility unityWebGlGameAbility = (UnityWebGlGameAbility) aLambdaS948S0100000_11.l0;
        synchronized (unityWebGlGameAbility) {
            AbstractC484120Irv.Companion.getClass();
            String str = AbstractC484120Irv.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("firstPaintCallback: call: ");
            sb.append(unityWebGlGameAbility.getHasFirstPaintCallback());
            sb.append(" domready: ");
            sb.append(bool);
            sb.append(" loadingCompleted: ");
            sb.append(bool2);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                if (!unityWebGlGameAbility.getDomHasReady()) {
                    unityWebGlGameAbility.setDomHasReady(zBooleanValue);
                }
            }
            if (bool2 != null) {
                boolean zBooleanValue2 = bool2.booleanValue();
                if (!unityWebGlGameAbility.getCpLoadingCompleted()) {
                    unityWebGlGameAbility.setCpLoadingCompleted(zBooleanValue2);
                }
            }
            if (!unityWebGlGameAbility.getHasFirstPaintCallback() && unityWebGlGameAbility.getCpLoadingCompleted()) {
                unityWebGlGameAbility.addSnapShotView();
                unityWebGlGameAbility.setNpthTags("webgl");
                unityWebGlGameAbility.setHasFirstPaintCallback(true);
            }
            IBatManManger iBatManMangerLIZ2 = C489900J2z.LIZ();
            if (iBatManMangerLIZ2 != null) {
                iBatManMangerLIZ2.LJI();
            }
            IBatManManger iBatManMangerLIZ3 = C489900J2z.LIZ();
            if (iBatManMangerLIZ3 != null && iBatManMangerLIZ3.LJFF() && (iBatManMangerLIZ = C489900J2z.LIZ()) != null) {
                iBatManMangerLIZ.muteAudio(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        String url;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i(UnityWebGLResLoader.TAG, "startPreloadUnityGame step1, load settings");
        StarkWebGLConfig starkWebGLConfig = (StarkWebGLConfig) aLambdaS948S0100000_11.l0;
        String md5 = null;
        if (starkWebGLConfig != null && starkWebGLConfig.getNewJsCore() != null) {
            StarkWebGLFileInfo newJsCore = ((StarkWebGLConfig) aLambdaS948S0100000_11.l0).getNewJsCore();
            if (newJsCore != null) {
                url = newJsCore.getUrl();
            } else {
                url = null;
            }
            if (!TextUtils.isEmpty(url)) {
                StarkWebGLFileInfo newJsCore2 = ((StarkWebGLConfig) aLambdaS948S0100000_11.l0).getNewJsCore();
                if (newJsCore2 != null) {
                    md5 = newJsCore2.getMd5();
                }
                if (!TextUtils.isEmpty(md5) && !TextUtils.isEmpty(((StarkWebGLConfig) aLambdaS948S0100000_11.l0).getEntry())) {
                    StarkWebGLFileInfo newJsCore3 = ((StarkWebGLConfig) aLambdaS948S0100000_11.l0).getNewJsCore();
                    if (newJsCore3 != null) {
                        UnityWebGLResLoader.canUseTMGCoreVersion = newJsCore3.getPreloadMinTmgVersion();
                    }
                    StarkWebGLFileInfo newJsCore4 = ((StarkWebGLConfig) aLambdaS948S0100000_11.l0).getNewJsCore();
                    Intrinsics.checkNotNull(newJsCore4);
                    String url2 = newJsCore4.getUrl();
                    StarkWebGLFileInfo newJsCore5 = ((StarkWebGLConfig) aLambdaS948S0100000_11.l0).getNewJsCore();
                    Intrinsics.checkNotNull(newJsCore5);
                    String md52 = newJsCore5.getMd5();
                    String entry = ((StarkWebGLConfig) aLambdaS948S0100000_11.l0).getEntry();
                    Intrinsics.checkNotNull(entry);
                    return new Triple(url2, md52, entry);
                }
            }
        }
        throw new Event("get settings data error");
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Triple it = (Triple) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(UnityWebGLResLoader.TAG, "startPreloadUnityGame step2,local cache check");
        String str = (String) it.getFirst();
        String str2 = (String) it.getSecond();
        Object third = it.getThird();
        long updateVersionInt = ((TMGRuntime) aLambdaS948S0100000_11.l0).baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionInt();
        if (((TMGRuntime) aLambdaS948S0100000_11.l0).LJFF.getEngineType() == GameEngineType.LYNX_KRYPTON && updateVersionInt < UnityWebGLResLoader.canUseTMGCoreVersion) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current tmg-version '");
            sb.append(updateVersionInt);
            sb.append("' does not meet the preload requirements '");
            sb.append(UnityWebGLResLoader.canUseTMGCoreVersion);
            sb.append('\'');
            throw new Event(StringBuilderCache.release(sb));
        }
        UnityWebGLResComm unityWebGLResComm = UnityWebGLResComm.INSTANCE;
        Map<String, String> downloadCacheInfo = unityWebGLResComm.readDownloadCacheInfo(unityWebGLResComm.newJsCoreCacheHashPath());
        ArrayList arrayList = new ArrayList();
        if (unityWebGLResComm.checkIfNeedDownload(downloadCacheInfo, "jscore.zip", str, str2, true)) {
            arrayList.add(new UnityWebGLResComm.DownloadFileTask(new StarkWebGLFileInfo(str, str2, "jscore.zip", 0, 0), UnityWebGLResComm.FileType.JSCore, null));
        }
        return TuplesKt.to(arrayList, third);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS948S0100000_11.l0;
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppServiceJs");
        if (((GameJsCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo() != null) {
            return ((GameJsCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime().join(new ALambdaS948S0100000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, 31)).join(new ALambdaS948S0100000_11(((GameJsCoreService) aLambdaS948S0100000_11.l0).mJsc.exeJsFileIfNot("game.js", 0L, true, new ALambdaS842S0100000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, 11)), (Chain<Throwable>) 32)).certain(new ALambdaS998S0100000_11((GameJsCoreService) aLambdaS948S0100000_11.l0, 2));
        }
        throw new Event("loadStartAppServiceTask must set schemaInfo to appContext");
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean zOptBoolean;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        HashMap map2 = new HashMap();
        String platformSession = ((SandboxAppService) ((NoticeTaskExitInterceptor) aLambdaS948S0100000_11.l0).LIZ.getService(SandboxAppService.class)).getPlatformSession();
        if (platformSession == null) {
            platformSession = "";
        }
        map2.put("open-session", platformSession);
        BdpNetworkManager bdpNetworkManagerWith = BdpNetworkManager.Companion.with(((NoticeTaskExitInterceptor) aLambdaS948S0100000_11.l0).LIZ.getApplicationContext());
        NoticeTaskExitInterceptor noticeTaskExitInterceptor = (NoticeTaskExitInterceptor) aLambdaS948S0100000_11.l0;
        BdpAppContext bdpAppContext = noticeTaskExitInterceptor.LIZ;
        String string = Uri.parse("https://minigame.zijieapi.com/api/microgame/v1/social/need_notice_task_exit").buildUpon().appendQueryParameter("mp_id", noticeTaskExitInterceptor.LIZ.getAppInfo().getAppId()).appendQueryParameter("aid", HostAppInfoUtil.getInstance().getAppId()).appendQueryParameter("chat_group_id", noticeTaskExitInterceptor.LIZIZ()).appendQueryParameter("task_id", noticeTaskExitInterceptor.LIZLLL()).appendQueryParameter("task_type", noticeTaskExitInterceptor.LJ()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(NOTICE_TASK_EXIT_U…      .build().toString()");
        BdpNetResponse bdpNetResponse = bdpNetworkManagerWith.get(bdpAppContext, string, BdpFromSource.merge, map2, 500L);
        boolean z = false;
        if (bdpNetResponse.isSuccessful()) {
            JSONObject jSONObject = new JSONObject(bdpNetResponse.stringBody());
            int iOptInt = jSONObject.optInt("err_no");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (iOptInt == 0) {
                if (jSONObjectOptJSONObject != null) {
                    zOptBoolean = jSONObjectOptJSONObject.optBoolean("need_notice");
                    if (!zOptBoolean) {
                    }
                    z = zOptBoolean;
                } else {
                    zOptBoolean = false;
                }
                NoticeTaskExitInterceptor noticeTaskExitInterceptor2 = (NoticeTaskExitInterceptor) aLambdaS948S0100000_11.l0;
                noticeTaskExitInterceptor2.getClass();
                SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(noticeTaskExitInterceptor2.LIZ.getApplicationContext(), "mg_hlg_task_complete");
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getInstance()\n          …, \"mg_hlg_task_complete\")");
                String strLIZJ = ((NoticeTaskExitInterceptor) aLambdaS948S0100000_11.l0).LIZJ();
                sharedPreferences.edit().putInt(strLIZJ, sharedPreferences.getInt(strLIZJ, 0) + 1).apply();
                z = zOptBoolean;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$366(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Boolean boolValueOf;
        StateModel.DataModel dataModel;
        boolean z;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        StateModel stateModel = (StateModel) param.data;
        if (stateModel != null && (dataModel = stateModel.data) != null) {
            if (dataModel.followed == 1) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
            if (boolValueOf == null) {
            }
            return new NetResult(boolValueOf, param.origin, param.headers, param.errInfo);
        }
        boolValueOf = null;
        ErrorInfo errorInfo = param.errInfo;
        if (errorInfo.tr == null) {
            int i = errorInfo.errCode;
            if (i == DefLocalErrorCode.netNotAvailableError.code) {
                errorInfo.tr = new Throwable(C488080IyJ.LIZ(((com.minigame.merge.miniapp.follow.FollowServiceImpl) aLambdaS948S0100000_11.l0).ERROR_CODE_NONETWORK, "no network"));
            } else if (i == DefLocalErrorCode.netError.code) {
                errorInfo.tr = new Exception(C488080IyJ.LIZ(((com.minigame.merge.miniapp.follow.FollowServiceImpl) aLambdaS948S0100000_11.l0).ERROR_CODE_NETWORK_ERROR, "response null"));
            } else if (i == DefLocalErrorCode.reqParamError.code) {
                errorInfo.tr = new Exception("request build error");
            } else if (i == DefLocalErrorCode.resultParseError.code) {
                errorInfo.tr = new Exception(C488080IyJ.LIZ(((com.minigame.merge.miniapp.follow.FollowServiceImpl) aLambdaS948S0100000_11.l0).ERROR_CODE_NETWORK_ERROR, "response json parse error"));
            } else if (errorInfo.isServerErrCode) {
                ErrorInfo errorInfo2 = param.errInfo;
                int i2 = errorInfo2.errCode;
                int i3 = (((com.minigame.merge.miniapp.follow.FollowServiceImpl) aLambdaS948S0100000_11.l0).ERROR_CODE_NETWORK_ERROR * 10) + i2;
                String str = errorInfo2.msg;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code:");
                sb.append(i3);
                sb.append(",raw code:");
                sb.append(i2);
                sb.append(",description:");
                sb.append(str);
                errorInfo.tr = new Exception(StringBuilderCache.release(sb));
            }
        }
        return new NetResult(boolValueOf, param.origin, param.headers, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        JSONObject jSONObject;
        Flow combine = (Flow) obj;
        MultiResult.Multi2 param = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(combine, "$this$combine");
        Intrinsics.checkNotNullParameter(param, "param");
        ((MGDataManager) aLambdaS948S0100000_11.l0).configAppIdListRequestFinish = true;
        Map map = (Map) param.getP1();
        Map map2 = (Map) param.getP2();
        if (map != null && map2 != null) {
            ((MGDataManager) aLambdaS948S0100000_11.l0).mConfigAppIdModels.clear();
            Iterator<String> it = ((MGDataManager) aLambdaS948S0100000_11.l0).mConfigAppIdList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                MetaInfo metaInfo = (MetaInfo) map.get(next);
                if (metaInfo != null && metaInfo.isAppValid && metaInfo.isGame && (jSONObject = (JSONObject) map2.get(next)) != null) {
                    C0J18 c0j18 = new C0J18();
                    c0j18.LJFF = next;
                    c0j18.LIZIZ = C496360JRv.LJIIJJI(R.string.__res_0x7f1158d7);
                    c0j18.LIZJ = 0;
                    c0j18.LIZLLL = false;
                    c0j18.LJ = "";
                    MGDataManager mGDataManager = (MGDataManager) aLambdaS948S0100000_11.l0;
                    c0j18.LIZ = metaInfo;
                    c0j18.LIZIZ = jSONObject.optString("recommend_text");
                    c0j18.LIZJ = jSONObject.optInt("played_cnt", c0j18.LIZJ);
                    c0j18.LIZLLL = jSONObject.optBoolean("is_played", c0j18.LIZLLL);
                    c0j18.LJ = jSONObject.optString("biz_extra", c0j18.LJ);
                    mGDataManager.mConfigAppIdModels.add(c0j18);
                }
            }
            return ((MGDataManager) aLambdaS948S0100000_11.l0).mConfigAppIdModels;
        }
        ((MGDataManager) aLambdaS948S0100000_11.l0).mConfigAppIdModels.clear();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        SchemaInfo schemeInfo = ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            JscCoreService jscCoreService = (JscCoreService) aLambdaS948S0100000_11.l0;
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch (cold)");
            return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 381)).appendJoin(new ALambdaS587S0200000_11((JscCoreService) aLambdaS948S0100000_11.l0, schemeInfo, 166)).combine(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 383)).join(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 384)).certain(new ALambdaS998S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 23));
        }
        throw new Event("loadStartAppLaunchTask must set schemaInfo to appContext");
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime runtime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        BdpLogger.d(((JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "mgl--- game.js start");
        if (!((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().isCloudNormalGame()) {
            BdpLogger.d(((JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "mgl--- not cloud meta");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((LoadStateManager) ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(LoadStateManager.class)).setLoadState("cp_js_loading");
            return runtime.exeJsFileIfNot("game.js", 0L, false, new ALambdaS842S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 415)).certain(new ALambdaS101S0100100_11((JscCoreService) aLambdaS948S0100000_11.l0, jElapsedRealtime, 1));
        }
        BdpLogger.d(((JscCoreService) aLambdaS948S0100000_11.l0).getTAG(), "mgl--- cloud meta");
        ((GameTimeline) ((JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getService(GameTimeline.class)).gameJsReady(SystemClock.elapsedRealtime() - SystemClock.elapsedRealtime());
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        JscCoreService jscCoreService = (JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "mgl--- #loadStartGameServiceTask start");
        MultiOptional4 multiOptional4AppendJoin = Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 387)).appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 388)).appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 389)).appendJoin(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 390));
        ALambdaS948S0100000_11 aLambdaS948S0100000_112 = new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 391);
        multiOptional4AppendJoin.getClass();
        return new MultiOptional4$appendJoin$1(multiOptional4AppendJoin, aLambdaS948S0100000_112, multiOptional4AppendJoin.LIZ, multiOptional4AppendJoin.LIZIZ).LIZ(AFLambdaS424S0000000_11.get$arr$(145)).join(new ALambdaS948S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 392)).certain(new ALambdaS998S0100000_11((JscCoreService) aLambdaS948S0100000_11.l0, 24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mini_game_meta_log loadMiniGameFileDao return fileDao = ");
        sb.append(fileDao);
        BdpLogger.i("GameLaunchScheduler", StringBuilderCache.release(sb));
        ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.e.setMetaInfo(fileDao.metaInfo);
        ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ().miniAppDownloadInstallProgress(5);
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getGameActivity isCloud: 1 ");
        sb2.append(iBatManMangerLIZ);
        BdpLogger.d("TAG", StringBuilderCache.release(sb2));
        iBatManMangerLIZ.LJIJJLI(iBatManMangerLIZ.LJ(((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ, fileDao));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("is openCloud = ");
        sb3.append(iBatManMangerLIZ.LJIILL());
        sb3.append(" batmanMgr = ");
        sb3.append(iBatManMangerLIZ);
        BdpLogger.d("GameLaunchScheduler", StringBuilderCache.release(sb3));
        if (iBatManMangerLIZ.LJIILL()) {
            ((LoadStateManager) ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getService(LoadStateManager.class)).setRenderType("cloud");
        }
        ((MiniGameLaunchScheduler) aLambdaS948S0100000_11.l0).LIZ.getLog().i("GameLaunchScheduler", "#requestMiniGameMetaPkg (2. load fileDao success)");
        return fileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        BdpAppContext bdpAppContext;
        boolean z;
        Activity currentActivity;
        BdpAppContext bdpAppContext2;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0;
        synchronized (miniGameLiveCastWrapper.LJIIIZ) {
            LiveCastStatus liveCastStatus = miniGameLiveCastWrapper.LJIIIIZZ;
            LiveCastStatus liveCastStatus2 = LiveCastStatus.PAUSED;
            if (liveCastStatus == liveCastStatus2 && (bdpAppContext = miniGameLiveCastWrapper.LJIIL) != null && (!MiniGameLiveCastWrapper.LIZLLL(bdpAppContext))) {
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resumeScreencast appId:");
                sb.append(((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LIZ);
                sb.append(" shouldResumeLiveCast: ");
                MiniGameLiveCastWrapper miniGameLiveCastWrapper2 = (MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0;
                if (miniGameLiveCastWrapper2.LJIIIIZZ == liveCastStatus2 && (bdpAppContext2 = miniGameLiveCastWrapper2.LJIIL) != null) {
                    z = !MiniGameLiveCastWrapper.LIZLLL(bdpAppContext2);
                } else {
                    z = false;
                }
                sb.append(z);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("live_cast_importance_key", objArr);
                BdpAppContext bdpAppContext3 = ((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0).LJIIL;
                if (bdpAppContext3 != null) {
                    currentActivity = bdpAppContext3.getCurrentActivity();
                } else {
                    currentActivity = null;
                }
                MiniGameLiveCastWrapper miniGameLiveCastWrapper3 = (MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0;
                C0JA6 c0ja6 = miniGameLiveCastWrapper3.LIZIZ;
                Rect rect = miniGameLiveCastWrapper3.LJIIJ;
                Intrinsics.checkNotNull(rect);
                MiniGameLiveCastWrapper miniGameLiveCastWrapper4 = (MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0;
                return c0ja6.LIZIZ(currentActivity, rect, miniGameLiveCastWrapper4.LJFF, miniGameLiveCastWrapper4.LJI).map(new ALambdaS948S0100000_11((MiniGameLiveCastWrapper) aLambdaS948S0100000_11.l0, 448));
            }
            return Chain.Companion.simple(new IllegalStateException("current should not resume live cast"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$477(kotlin.jvm.internal.ALambdaS948S0100000_11 r8, java.lang.Object r9, java.lang.Object r10) {
        /*
            java.lang.Number r9 = (java.lang.Number) r9
            int r7 = r9.intValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r1 = r10.booleanValue()
            r6 = 0
            r3 = 1
            if (r1 == 0) goto Lab
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            java.util.Set<java.lang.Integer> r0 = r0.LIZJ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lab
            r5 = 1
        L1d:
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r4 = r0.LIZIZ
            com.minigame.merge.miniapp.titlemenu.MenuItemEventType r0 = com.minigame.merge.miniapp.titlemenu.MenuItemEventType.QUICK_SHARE
            java.lang.String r2 = r0.getTypeName()
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r0.LIZIZ
            java.lang.Class<com.minigame.merge.miniapp.titlemenu.MenuDialogService> r0 = com.minigame.merge.miniapp.titlemenu.MenuDialogService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.titlemenu.MenuDialogService r0 = (com.minigame.merge.miniapp.titlemenu.MenuDialogService) r0
            com.minigame.merge.miniapp.titlemenu.more.AbsDialog r0 = r0.getMenuDialog()
            boolean r1 = r0.getShowAllBtn()
            java.lang.String r0 = "mp_more_selected_btn_click"
            X.C482310Ip0.LJJIIZ(r4, r0, r2, r1)
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            java.util.Set<java.lang.Integer> r1 = r0.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.add(r0)
        L51:
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            java.util.Set<java.lang.Integer> r0 = r0.LIZJ
            int r0 = r0.size()
            r2 = 0
            java.lang.String r1 = "sendButton"
            if (r0 != r3) goto L87
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            android.widget.TextView r0 = r0.LJIIJ
            if (r0 != 0) goto L85
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L6b:
            r0 = 2131844337(0x7f115cf1, float:1.9322064E38)
            java.lang.String r0 = com.bytedance.bdp.appbase.util.ResUtils.getString(r0)
            r2.setText(r0)
        L75:
            if (r5 != 0) goto L79
            if (r6 == 0) goto L82
        L79:
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog r0 = r0.LIZ
            r0.switchFriendListShareStatus()
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L85:
            r2 = r0
            goto L6b
        L87:
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            java.util.Set<java.lang.Integer> r0 = r0.LIZJ
            int r0 = r0.size()
            if (r0 <= r3) goto L75
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            android.widget.TextView r0 = r0.LJIIJ
            if (r0 != 0) goto La9
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L9e:
            r0 = 2131844338(0x7f115cf2, float:1.9322066E38)
            java.lang.String r0 = com.bytedance.bdp.appbase.util.ResUtils.getString(r0)
            r2.setText(r0)
            goto L75
        La9:
            r2 = r0
            goto L9e
        Lab:
            r5 = 0
            if (r1 != 0) goto L1d
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            java.util.Set<java.lang.Integer> r0 = r0.LIZJ
            int r0 = r0.size()
            if (r0 != r3) goto Lbb
            r6 = 1
        Lbb:
            java.lang.Object r0 = r8.l0
            X.0J8d r0 = (X.C491240J8d) r0
            java.util.Set<java.lang.Integer> r1 = r0.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.remove(r0)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$477(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (BlankScreenUtil.LIZJ().LJ == 1) {
            C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS948S0100000_11.l0;
            BdpLogger.i("BlankScreenUtil", "纯色屏检测 start");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (bitmap.getWidth() > 0) {
                try {
                    if (bitmap.getHeight() > 0) {
                        try {
                            int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, 0, 0);
                            int width = bitmap.getWidth();
                            int[] iArr = new int[width];
                            int height = bitmap.getHeight();
                            int i = 0;
                            loop0: while (true) {
                                if (i < height) {
                                    int[] iArr2 = iArr;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr, 0, bitmap.getWidth(), 0, i, bitmap.getWidth(), 1);
                                    for (int i2 = 0; i2 < width; i2++) {
                                        if (iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel != iArr2[i2]) {
                                            z = false;
                                            break loop0;
                                        }
                                    }
                                    i++;
                                    iArr = iArr2;
                                } else {
                                    z = true;
                                    break;
                                }
                            }
                            if (z) {
                                c473820IbJ.LIZJ = true;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("detect pure screen color:");
                                sb.append(Integer.toHexString(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel));
                                BdpLogger.d("BlankScreenUtil", StringBuilderCache.release(sb));
                            }
                            c473820IbJ.LIZ = true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.bla8", "chbla1", "java/lang/Exception", ProfileManager.VERSION);
                            e.getCause();
                            c473820IbJ.getClass();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkBlank: ");
                            sb2.append(e.getMessage());
                            sb2.append('.');
                            c473820IbJ.LIZ(StringBuilderCache.release(sb2));
                            c473820IbJ.LIZ = false;
                            BdpLogger.e("BlankScreenUtil", "checkBlank exception", e);
                        }
                    }
                } finally {
                    c473820IbJ.LJI = SystemClock.elapsedRealtime() - jElapsedRealtime;
                }
            }
            if (!((C473820IbJ) aLambdaS948S0100000_11.l0).LIZ) {
                BdpLogger.e("BlankScreenUtil", "纯色屏检测存在失败");
            }
        }
        return bitmap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().a.setMetaInfo(fileDao.metaInfo);
        if (Intrinsics.areEqual(((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getLaunchType(), "independent")) {
            ((InteractViewService) ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getAppContext().getService(InteractViewService.class)).getInnerInteractAppView().LJI(fileDao.metaInfo);
        }
        ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).listenPkgProgress();
        TMPRuntime mTMPRuntime = ((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getMTMPRuntime();
        InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl = (InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0;
        synchronized (mTMPRuntime) {
            if (!Intrinsics.areEqual(mTMPRuntime.LJ, fileDao)) {
                if (mTMPRuntime.LJ == null) {
                    mTMPRuntime.LJ = fileDao;
                    mTMPRuntime.getJscLoader().bindFileDao(fileDao);
                } else {
                    throw new Exception("can not rebound fileDao!");
                }
            }
        }
        mTMPRuntime.LIZJ();
        ((JsRuntimeService) interactLaunchSchedulerServiceImpl.getAppContext().getService(JsRuntimeService.class)).initJsRuntime(mTMPRuntime);
        BdpLogger.i("LaunchSchedulerServiceI", "bindRuntime ok");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsRuntime bind fileDao runtimeId:");
        sb.append(((InteractLaunchSchedulerServiceImpl) aLambdaS948S0100000_11.l0).getMTMPRuntime().hashCode());
        sb.append(" fileDaoKey:");
        sb.append(fileDao.cachePkgId);
        BdpLogger.i("LaunchSchedulerServiceI", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$484(kotlin.jvm.internal.ALambdaS948S0100000_11 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r8 = (com.bytedance.bdp.appbase.chain.Flow) r8
            com.bytedance.bdp.appbase.netapi.base.NetResult r9 = (com.bytedance.bdp.appbase.netapi.base.NetResult) r9
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            T r2 = r9.data
            r3 = 211002(0x3383a, float:2.95677E-40)
            r4 = 32
            if (r2 != 0) goto L82
            org.json.JSONObject r0 = r9.origin
            r6 = 0
            r2 = 1
            java.lang.String r5 = "GetRoomInfoApiHandler"
            if (r0 == 0) goto L2e
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            r1[r6] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L5f
        L2e:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r0 = r0.msg
            r1.append(r0)
            java.lang.String r0 = " errCode:"
            r1.append(r0)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            int r0 = r0.errCode
            r1.append(r0)
            java.lang.String r0 = " netCode: "
            r1.append(r0)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.Integer r0 = r0.netCode
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r6] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r2)
        L5f:
            java.lang.Object r2 = r7.l0
            com.bytedance.unbridge.UNBridgeContext r2 = (com.bytedance.unbridge.UNBridgeContext) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            int r0 = r0.errCode
            r1.append(r0)
            r1.append(r4)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r0 = r0.msg
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.callBackFailed(r3, r0)
        L7f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L82:
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            if (r2 == 0) goto Lb8
            java.lang.Object r5 = r7.l0
            com.bytedance.unbridge.UNBridgeContext r5 = (com.bytedance.unbridge.UNBridgeContext) r5
            java.lang.String r0 = "room_id"
            java.lang.String r1 = ""
            java.lang.String r0 = r2.optString(r0, r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ld9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            int r0 = r0.errCode
            r1.append(r0)
            r1.append(r4)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r0 = r0.msg
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.callBackFailed(r3, r0)
        Lb4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L7f
        Lb8:
            java.lang.Object r2 = r7.l0
            com.bytedance.unbridge.UNBridgeContext r2 = (com.bytedance.unbridge.UNBridgeContext) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            int r0 = r0.errCode
            r1.append(r0)
            r1.append(r4)
            com.bytedance.bdp.appbase.netapi.base.ErrorInfo r0 = r9.errInfo
            java.lang.String r0 = r0.msg
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.callBackFailed(r3, r0)
            goto L7f
        Ld9:
            com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRoomInfoApiHandler$CallbackParamBuilder r1 = com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRoomInfoApiHandler.CallbackParamBuilder.create()
            r1.info(r2)
            java.lang.String r0 = "0"
            r1.errorCode(r0)
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = r1.build()
            org.json.JSONObject r2 = r0.toJson()
            java.lang.String r1 = "errMsg"
            java.lang.String r0 = "getRoomInfo:ok"
            org.json.JSONObject r0 = r2.put(r1, r0)
            r5.callBackResult(r0)
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$484(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        boolean zCheckProcessExist = ProcessUtil.checkProcessExist(((PreloadTask) aLambdaS948S0100000_11.l0).context, MiniAppLaunchInfoPool.getAppXProcessMonitor().processName);
        String str = AppPkgPreloadHandler.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadTaskId:");
        sb.append(((PreloadTask) aLambdaS948S0100000_11.l0).taskId);
        sb.append(" processExist:");
        sb.append(zCheckProcessExist);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        PreloadTask preloadTask = (PreloadTask) aLambdaS948S0100000_11.l0;
        AppPkgPreloadHandler.preloadPackagePriority = preloadTask.groupPriority;
        Bundle bundle = preloadTask.extraParams.toBundle();
        MiniAppLaunchInfoPool.getAppXProcessMonitor().startMonitor(new ALambdaS484S0200000_11((PreloadTask) aLambdaS948S0100000_11.l0, bundle, 21));
        MiniAppInnerIpcProvider miniAppInnerIpcProvider = (MiniAppInnerIpcProvider) MiniAppLaunchInfoPool.getAppXProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class);
        PreloadTask preloadTask2 = (PreloadTask) aLambdaS948S0100000_11.l0;
        if (miniAppInnerIpcProvider.preloadPackage(preloadTask2.schemaInfo, preloadTask2.taskId, preloadTask2.preloadId, bundle)) {
            PreloadRecordUtil.triggerSourcesPreload(((PreloadTask) aLambdaS948S0100000_11.l0).schemaInfo.getAppId(), PreloadRecordUtil.PreloadSources.Predefine);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        HashSet hashSet;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((TMIRuntime) aLambdaS948S0100000_11.l0).isReleased().compareAndSet(false, true)) {
            TMIRuntime tMIRuntime = (TMIRuntime) aLambdaS948S0100000_11.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#release jsc=");
            sb.append((TMIRuntime) aLambdaS948S0100000_11.l0);
            tMIRuntime.logInfo("TMIRuntime", StringBuilderCache.release(sb));
            ((TMIRuntime) aLambdaS948S0100000_11.l0).jsBridge.release();
            ((TMIRuntime) aLambdaS948S0100000_11.l0).tmiJscCallback.cleanup();
            HashSet<PuppetValue<Event>> mExeJsSuspendTask = ((TMIRuntime) aLambdaS948S0100000_11.l0).getMExeJsSuspendTask();
            TMIRuntime tMIRuntime2 = (TMIRuntime) aLambdaS948S0100000_11.l0;
            synchronized (mExeJsSuspendTask) {
                hashSet = new HashSet(tMIRuntime2.getMExeJsSuspendTask());
                tMIRuntime2.getMExeJsSuspendTask().clear();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                PuppetValue puppetValue = (PuppetValue) it.next();
                C0IZT EXT_AFTER_RELEASE = C0IZT.h;
                Intrinsics.checkNotNullExpressionValue(EXT_AFTER_RELEASE, "EXT_AFTER_RELEASE");
                puppetValue.resume(new ErrorCodeEvent(EXT_AFTER_RELEASE, "jsc call release", null, null));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean z;
        JSONObject jSONObject;
        File parentFile;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        File file = new File(PluginManager.getXPluginPkgDir(), "_.extra");
        if (!file.exists() && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        try {
            PluginManager.ExtraCacheData extraCacheData = PluginManager.extraCacheData;
            if (extraCacheData != null && extraCacheData.getLastModifyMs() == file.lastModified() && extraCacheData.getLength() == file.length()) {
                jSONObject = extraCacheData.getData();
            } else {
                String string = IOUtils.readString(file.getAbsolutePath(), "utf-8");
                if (string == null || string.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(string);
                    PluginManager.extraCacheData = new PluginManager.ExtraCacheData(file.lastModified(), file.length(), jSONObject);
                }
            }
            if (((Boolean) ((Function1) aLambdaS948S0100000_11.l0).invoke(jSONObject)).booleanValue()) {
                IOUtils.writeStringToFile(file.getAbsolutePath(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "utf-8");
                PluginManager.extraCacheData = new PluginManager.ExtraCacheData(file.lastModified(), file.length(), jSONObject);
            }
            return Boolean.TRUE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.PluginManager$updateExtra$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppFileManager", "#setPreloadRecord xPlugin (write failed)", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            PluginManager.extraCacheData = null;
            return Boolean.FALSE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            String preloadId = ((JsRuntime) aLambdaS948S0100000_11.l0).getCreateInfo().getPreloadId();
            JsRuntime jsRuntime = (JsRuntime) aLambdaS948S0100000_11.l0;
            int i = jsRuntime.jscPortId;
            long jsCoreLoadDuration = jsRuntime.getJsCoreLoadDuration();
            String updateVersionStr = ((JsRuntime) aLambdaS948S0100000_11.l0).baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
            Intrinsics.checkNotNullExpressionValue(updateVersionStr, "baseBundle.getVersionInfo().updateVersionStr");
            BdpPreloadTimelineUtil bdpPreloadTimelineUtil = BdpPreloadTimelineUtil.INSTANCE;
            Intrinsics.checkNotNullParameter(preloadId, "preloadId");
            BdpPreloadTimelineUtil.LIZ.jscCreatedSuc(preloadId, i, jsCoreLoadDuration, updateVersionStr);
            return event;
        }
        String preloadId2 = ((JsRuntime) aLambdaS948S0100000_11.l0).getCreateInfo().getPreloadId();
        JsRuntime jsRuntime2 = (JsRuntime) aLambdaS948S0100000_11.l0;
        int i2 = jsRuntime2.jscPortId;
        String updateVersionStr2 = jsRuntime2.baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
        Intrinsics.checkNotNullExpressionValue(updateVersionStr2, "baseBundle.getVersionInfo().updateVersionStr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create jsc failed:");
        sb.append(Log.getStackTraceString(event));
        String msg = StringBuilderCache.release(sb);
        BdpPreloadTimelineUtil bdpPreloadTimelineUtil2 = BdpPreloadTimelineUtil.INSTANCE;
        Intrinsics.checkNotNullParameter(preloadId2, "preloadId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpPreloadTimelineUtil.LIZ.jscCreatedFailed(preloadId2, i2, updateVersionStr2, msg);
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        HashSet hashSet;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((JsRuntime) aLambdaS948S0100000_11.l0).isReleased().compareAndSet(false, true)) {
            JsRuntime jsRuntime = (JsRuntime) aLambdaS948S0100000_11.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#release jsc=");
            sb.append((JsRuntime) aLambdaS948S0100000_11.l0);
            jsRuntime.logInfo("JsRuntime", StringBuilderCache.release(sb));
            ((JsRuntime) aLambdaS948S0100000_11.l0).jsBridge.release();
            ((JsRuntime) aLambdaS948S0100000_11.l0).stopThread();
            HashSet<PuppetValue<Event>> mExeJsSuspendTask = ((JsRuntime) aLambdaS948S0100000_11.l0).getMExeJsSuspendTask();
            JsRuntime jsRuntime2 = (JsRuntime) aLambdaS948S0100000_11.l0;
            synchronized (mExeJsSuspendTask) {
                hashSet = new HashSet(jsRuntime2.getMExeJsSuspendTask());
                jsRuntime2.getMExeJsSuspendTask().clear();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                PuppetValue puppetValue = (PuppetValue) it.next();
                C0IZT EXT_AFTER_RELEASE = C0IZT.h;
                Intrinsics.checkNotNullExpressionValue(EXT_AFTER_RELEASE, "EXT_AFTER_RELEASE");
                puppetValue.resume(new ErrorCodeEvent(EXT_AFTER_RELEASE, "jsc call release", null, null));
            }
            ((JsRuntime) aLambdaS948S0100000_11.l0).dumpJsStackIfTimeout(5000L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        List xPluginIds = (List) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(xPluginIds, "xPluginIds");
        List<XPluginPkgInfo> listLJI = ((MiniAppFileDao) aLambdaS948S0100000_11.l0).metaInfo.LJI();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : listLJI) {
            XPluginPkgInfo xPluginPkgInfo = (XPluginPkgInfo) obj3;
            JSONArray jSONArray = (JSONArray) xPluginPkgInfo.LJ.getValue();
            if ((jSONArray != null && jSONArray.length() > 0 && xPluginPkgInfo.LIZJ <= ((Number) xPluginPkgInfo.LJFF.getValue()).longValue() && PluginManager.getPreDownloadIfNeeded() && !PluginManager.getPreDownloadIfNeededExclude().contains(xPluginPkgInfo.LIZ().id) && Intrinsics.areEqual(jSONArray.optString(0), "*")) || xPluginIds.contains(xPluginPkgInfo.LIZ().id)) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((XPluginPkgInfo) it.next()).LIZ().id);
        }
        asList.put("__exeXPluginList__", arrayList2);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        SchemaInfo schemeInfo = ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
            jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch (cold)");
            return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 541)).appendJoin(new ALambdaS587S0200000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, schemeInfo, 216)).combine(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 543)).join(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 544)).certain(new ALambdaS998S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 56));
        }
        throw new Event("loadStartAppLaunchTask must set schemaInfo to appContext");
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        Chain<Throwable> chainExeJsFileIfNot;
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppServiceJs");
        SchemaInfo schemeInfo = ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            if (schemeInfo.getTechType() != 2 && schemeInfo.getTechType() != 16) {
                String startPage = schemeInfo.getStartPage();
                if (startPage == null) {
                    startPage = "";
                }
                chainExeJsFileIfNot = ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).getLineUpTask(startPage).join(new ALambdaS230S1100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, startPage, 103)).join(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 548));
            } else {
                chainExeJsFileIfNot = ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.exeJsFileIfNot("game.js", 0L, com.tt.miniapp.jsbridge.JscCoreService.Companion.getFailToReject(), new ALambdaS536S0200000_11(joinIfAbsent, (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 122));
            }
            return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0).mJsc.loadJsRuntime().join(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 546)).join(new ALambdaS948S0100000_11(chainExeJsFileIfNot, (Chain<Throwable>) 547)).certain(new ALambdaS998S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS948S0100000_11.l0, 57));
        }
        throw new Event("loadStartAppServiceTask must set schemaInfo to appContext");
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Activity currentActivity;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0;
        synchronized (miniAppLiveCastWrapper.mLock) {
            if (!miniAppLiveCastWrapper.shouldResumeLiveCast()) {
                return Chain.Companion.simple(new IllegalStateException("current should not resume live cast"));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resumeScreencast appId:");
            sb.append(((MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0).appId);
            sb.append(" shouldResumeLiveCast: ");
            sb.append(((MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0).shouldResumeLiveCast());
            BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
            BdpAppContext mAppContext = ((MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0).getMAppContext();
            if (mAppContext != null) {
                currentActivity = mAppContext.getCurrentActivity();
            } else {
                currentActivity = null;
            }
            MiniAppLiveCastWrapper miniAppLiveCastWrapper2 = (MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0;
            AbsMiniAppLiveCaster absMiniAppLiveCaster = miniAppLiveCastWrapper2.liveCaster;
            Rect rect = miniAppLiveCastWrapper2.mRect;
            Intrinsics.checkNotNull(rect);
            return absMiniAppLiveCaster.startLiveCast(currentActivity, rect, ((MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0).getScreenWidth(), ((MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0).getScreenHeight()).map(new ALambdaS587S0200000_11((MiniAppLiveCastWrapper) aLambdaS948S0100000_11.l0, currentActivity, 246));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$618(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws Event {
        boolean z;
        JSONObject jSONObject;
        C475950Iek c475950Iek;
        Map<String, String> map;
        String str;
        C475950Iek c475950Iek2;
        Flow map2 = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map2, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        C475940Iej c475940Iej = (C475940Iej) netResult.data;
        if (c475940Iej != null && (c475950Iek2 = c475940Iej.LIZ) != null && c475950Iek2.LIZ) {
            return (Bitmap) aLambdaS948S0100000_11.l0;
        }
        Map<String, String> map3 = netResult.headers;
        if (map3 != null && map3.containsKey("x-tt-logid")) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z && (map = netResult.headers) != null && (str = map.get("x-tt-logid")) != null) {
            str2 = str;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x-tt-logid: ");
        sb.append(str2);
        sb.append(":get quota result:");
        C475940Iej c475940Iej2 = (C475940Iej) netResult.data;
        if (c475940Iej2 != null && (c475950Iek = c475940Iej2.LIZ) != null) {
            jSONObject = c475950Iek.LIZIZ;
        } else {
            jSONObject = null;
        }
        sb.append(jSONObject);
        sb.append(' ');
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.w("IndicatorsManager", objArr);
        throw new Event("failed to obtain quota ");
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean z2 = false;
        if (zBooleanValue && ((ContactShareLayout) aLambdaS948S0100000_11.l0).selectedContactIndexSet.isEmpty()) {
            z = true;
        } else {
            z = false;
            if (!zBooleanValue && ((ContactShareLayout) aLambdaS948S0100000_11.l0).selectedContactIndexSet.size() == 1) {
                z2 = true;
            }
        }
        TextView textView = null;
        if (zBooleanValue) {
            Event.Builder builder = com.tt.miniapp.event.Event.builder("mp_more_selected_btn_click", ((ContactShareLayout) aLambdaS948S0100000_11.l0).appContext, null, null);
            builder.kv("btn_type", "quick_share");
            builder.flush();
            ((ContactShareLayout) aLambdaS948S0100000_11.l0).selectedContactIndexSet.add(Integer.valueOf(iIntValue));
        } else {
            ((ContactShareLayout) aLambdaS948S0100000_11.l0).selectedContactIndexSet.remove(Integer.valueOf(iIntValue));
        }
        if (((ContactShareLayout) aLambdaS948S0100000_11.l0).selectedContactIndexSet.size() == 1) {
            TextView textView2 = ((ContactShareLayout) aLambdaS948S0100000_11.l0).sendButton;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            } else {
                textView = textView2;
            }
            textView.setText(ResUtils.getString(R.string.__res_0x7f115b67));
        } else if (((ContactShareLayout) aLambdaS948S0100000_11.l0).selectedContactIndexSet.size() > 1) {
            TextView textView3 = ((ContactShareLayout) aLambdaS948S0100000_11.l0).sendButton;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            } else {
                textView = textView3;
            }
            textView.setText(ResUtils.getString(R.string.__res_0x7f115b68));
        }
        if (z || z2) {
            ((ContactShareLayout) aLambdaS948S0100000_11.l0).menu.switchFriendListShareStatus();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x007f, code lost:
    
        r7 = r7 + 1;
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0082, code lost:
    
        if (r7 < r9) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0084, code lost:
    
        r4.setFullBlank(true);
        r5 = com.bytedance.memoryx.StringBuilderCache.get();
        r5.append("detect white screen color: ");
        r5.append(java.lang.Integer.toHexString(r8));
        com.bytedance.bdp.appbase.base.log.BdpLogger.d("BlankUtil", com.bytedance.memoryx.StringBuilderCache.release(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a6, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a9, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.tt.m.uti.BlankViewUtil$checkBlank$1", "inv1", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r4.setTr(r6.getCause());
        r5 = com.bytedance.memoryx.StringBuilderCache.get();
        r5.append("checkBlank: ");
        r5.append(r6.getMessage());
        r5.append('.');
        r4.setErrMsg(com.bytedance.memoryx.StringBuilderCache.release(r5));
        r4.setFullBlankSuccess(false);
        com.bytedance.bdp.appbase.base.log.BdpLogger.e("BlankUtil", "checkBlank exception", r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$627(kotlin.jvm.internal.ALambdaS948S0100000_11 r32, java.lang.Object r33, java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$627(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        long jHtmlFinish;
        NestWebView nestWebView;
        MiniAppFileDao miniAppFileDao;
        MiniAppMetaInfo miniAppMetaInfo;
        Flow join = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        String updateVersionStr = ((NestWebView) aLambdaS948S0100000_11.l0).baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
        Intrinsics.checkNotNullExpressionValue(updateVersionStr, "baseBundle.getVersionInfo().updateVersionStr");
        String ttWebVer = "";
        if (errorCodeEvent == null) {
            if (((NestWebView) aLambdaS948S0100000_11.l0).mLoadJsTimes.htmlFinish() > 0) {
                jHtmlFinish = ((NestWebView) aLambdaS948S0100000_11.l0).mLoadJsTimes.htmlFinish() - ((NestWebView) aLambdaS948S0100000_11.l0).mLoadJsTimes.htmlStart();
            } else {
                jHtmlFinish = 0;
            }
            NestWebView nestWebView2 = (NestWebView) aLambdaS948S0100000_11.l0;
            String preloadId = nestWebView2.preloadId;
            int i = nestWebView2.webviewId;
            if (nestWebView2.isTTWebView()) {
                ttWebVer = C483300Iqb.b.getLoadSoVersionCode();
            }
            BdpPreloadTimelineUtil bdpPreloadTimelineUtil = BdpPreloadTimelineUtil.INSTANCE;
            Intrinsics.checkNotNullParameter(preloadId, "preloadId");
            Intrinsics.checkNotNullParameter(ttWebVer, "baseBundleVersion");
            BdpPreloadTimelineUtil.LIZ.webCreatedSuc(preloadId, i, jHtmlFinish, updateVersionStr, ttWebVer);
            if (((Boolean) IndustrySDKLazyLoadAB.LIZIZ.getValue()).booleanValue() || ((miniAppFileDao = (nestWebView = (NestWebView) aLambdaS948S0100000_11.l0).mBindFileDao) != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null && !miniAppMetaInfo.dependIndustrySdk)) {
                return Chain.Companion.simple(null);
            }
            return nestWebView.triggerIndustryReady();
        }
        NestWebView nestWebView3 = (NestWebView) aLambdaS948S0100000_11.l0;
        String preloadId2 = nestWebView3.preloadId;
        int i2 = nestWebView3.webviewId;
        if (nestWebView3.isTTWebView()) {
            ttWebVer = C483300Iqb.b.getLoadSoVersionCode();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create web failed:");
        sb.append(Log.getStackTraceString(errorCodeEvent));
        String baseBundleVersion = StringBuilderCache.release(sb);
        BdpPreloadTimelineUtil bdpPreloadTimelineUtil2 = BdpPreloadTimelineUtil.INSTANCE;
        Intrinsics.checkNotNullParameter(preloadId2, "preloadId");
        Intrinsics.checkNotNullParameter(ttWebVer, "ttWebVer");
        Intrinsics.checkNotNullParameter(baseBundleVersion, "baseBundleVersion");
        BdpPreloadTimelineUtil.LIZ.webCreatedFailed(preloadId2, i2, ttWebVer, baseBundleVersion, updateVersionStr);
        throw errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws MalformedURLException, ErrorCodeEvent {
        Flow map = (Flow) obj;
        IndustrySdkDao dao = (IndustrySdkDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(dao, "dao");
        File fileLIZIZ = dao.LIZIZ("webview.js");
        if (fileLIZIZ.exists() && fileLIZIZ.length() > 0) {
            StringWriter stringWriter = new StringWriter(((int) fileLIZIZ.length()) + 100);
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(((NestWebView) aLambdaS948S0100000_11.l0).getContext());
            Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "context.filesDir");
            URL url = FilesKt__UtilsKt.relativeToOrSelf(fileLIZIZ, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir).toURL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(url);
            sb.append("?from=industry");
            String strRelease = StringBuilderCache.release(sb);
            String strProduceJsVal = ((NestWebView) aLambdaS948S0100000_11.l0).produceJsVal("_INDUSTRY_SDK");
            stringWriter.write(((NestWebView) aLambdaS948S0100000_11.l0).concatJsFileName(strRelease));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("const ");
            sb2.append(strProduceJsVal);
            sb2.append(" = Date.now();\n");
            stringWriter.write(StringBuilderCache.release(sb2));
            IOUtils.readStringWriter(fileLIZIZ.getAbsolutePath(), "utf-8", stringWriter, true);
            if (stringWriter.getBuffer().length() > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(";\nif (typeof ttJSCore === 'object' && typeof ttJSCore.onDocumentReady === 'function') {ttJSCore.onDocumentReady(\"industry_ready|\" + ");
                sb3.append(strProduceJsVal);
                sb3.append(");}");
                stringWriter.write(StringBuilderCache.release(sb3));
                String string = stringWriter.toString();
                Intrinsics.checkNotNullExpressionValue(string, "jsWriter.toString()");
                return string;
            }
            throw new ErrorCodeEvent(ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR, "loadIndustryJsOpt data is empty", null, null);
        }
        throw new ErrorCodeEvent(ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR, "loadIndustryJsOpt file is empty", null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$664(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        String str;
        Long l;
        C0JWZ c0jwz;
        C0JWZ c0jwz2;
        C0JWZ c0jwz3;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        T t2 = it.data;
        C497450JWa c497450JWa = (C497450JWa) t2;
        Long l2 = null;
        if (c497450JWa != null && (c0jwz3 = c497450JWa.LIZ) != null) {
            str = c0jwz3.LIZ;
        } else {
            str = null;
        }
        C497450JWa c497450JWa2 = (C497450JWa) t2;
        if (c497450JWa2 != null && (c0jwz2 = c497450JWa2.LIZ) != null) {
            l = c0jwz2.LIZIZ;
        } else {
            l = null;
        }
        C497450JWa c497450JWa3 = (C497450JWa) t2;
        if (c497450JWa3 != null && (c0jwz = c497450JWa3.LIZ) != null) {
            l2 = c0jwz.LIZJ;
        }
        if (str != null && l != null && l2 != null) {
            if (l.longValue() != 0 && l2.longValue() != 0) {
                ((PangleRitIdRequester.PangleRitIdCallback) aLambdaS948S0100000_11.l0).onSuccess(new PangleRitIdRequester.PangleRitIdCallback.PangleAdData(str, (int) l.longValue(), (int) l2.longValue()));
            } else {
                ((PangleRitIdRequester.PangleRitIdCallback) aLambdaS948S0100000_11.l0).onFailed(it.errInfo.errCode, "invalid template size");
            }
        } else {
            PangleRitIdRequester.PangleRitIdCallback pangleRitIdCallback = (PangleRitIdRequester.PangleRitIdCallback) aLambdaS948S0100000_11.l0;
            int i = it.errInfo.errCode;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request error: ");
            sb.append(it.errInfo.msg);
            pangleRitIdCallback.onFailed(i, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        HashMap<String, Object> map;
        Flow map2 = (Flow) obj;
        Intrinsics.checkNotNullParameter(map2, "$this$map");
        final PuppetValue puppetValueSuspendChain = map2.suspendChain();
        try {
            map = new HashMap<>();
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS948S0100000_11.l0;
            map.putAll(((AdContextService) bdpAppContext.getService(AdContextService.class)).getMpParamsDataMap(""));
            map.put("mp_type", 1);
            map2.put(Constants.APP_ID, bdpAppContext.getAppInfo().getAppId());
            map.put("ttid", bdpAppContext.getAppInfo().getTtId());
            map.put("gid", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getGroupId());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.spl.SplashAdHelper$initSplashSdk$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SplashAdHelper", e);
            map = null;
        }
        ((BdpSplashAdService) BdpManager.getInst().getService(BdpSplashAdService.class)).initSplashAd((BdpAppContext) aLambdaS948S0100000_11.l0, map, new BdpSplashAdService.SplashAdInitCallback() { // from class: com.tt.miniapphost.ad.splash.SplashAdHelper$initSplashSdk$2$1
            @Override // com.tt.miniapphost.ad.splash.BdpSplashAdService.SplashAdInitCallback
            public void onSuccess(InterfaceC496340JRt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                BdpLogger.i("SplashAdHelper", "init splash sdk success!");
                SplashAdHelper splashAdHelper = SplashAdHelper.INSTANCE;
                SplashAdHelper.cacheManager = manager;
                puppetValueSuspendChain.resume(new SplashAdHelper.InitResult(true, manager, null));
            }

            @Override // com.tt.miniapphost.ad.splash.BdpSplashAdService.SplashAdInitCallback
            public void onFailed(int i, String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init splash sdk failed: ");
                sb.append(i);
                sb.append(", ");
                sb.append(reason);
                BdpLogger.e("SplashAdHelper", StringBuilderCache.release(sb));
                puppetValueSuspendChain.resume(new SplashAdHelper.InitResult(false, null, reason));
            }
        });
        return (SplashAdHelper.InitResult) puppetValueSuspendChain.suspend();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$88(kotlin.jvm.internal.ALambdaS948S0100000_11 r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r14 = (com.bytedance.bdp.appbase.chain.Flow) r14
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            long r8 = java.lang.System.currentTimeMillis()
            java.lang.Object r2 = r13.l0
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            r7 = 0
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()     // Catch: java.lang.Throwable -> L26
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService> r0 = com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)     // Catch: java.lang.Throwable -> L26
            com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService r0 = (com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService) r0     // Catch: java.lang.Throwable -> L26
            java.lang.String r11 = r0.decode(r2)     // Catch: java.lang.Throwable -> L26
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L29
            goto L3c
        L26:
            r4 = move-exception
            r11 = r7
            goto L2a
        L29:
            r4 = move-exception
        L2a:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bd.ap.m.bu.sec.ta.QRDecodeTask$run$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L3c:
            java.lang.Throwable r6 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            java.lang.String r3 = "SecurityImageTask"
            r5 = 0
            r4 = 1
            if (r6 == 0) goto Laf
            X.0Idn r12 = new X.0Idn
            com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode r1 = com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode.IMG_MODEL_ERROR
            java.lang.String r0 = r6.getMessage()
            r12.<init>(r1, r0, r7)
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "qr decode error: "
            r1.append(r0)
            java.lang.String r0 = r6.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r2)
        L6c:
            if (r11 == 0) goto Lad
            boolean r0 = kotlin.text.StringsKt.isBlank(r11)
            if (r0 != 0) goto Lad
            r0 = 0
        L75:
            r10 = r0 ^ 1
            long r14 = java.lang.System.currentTimeMillis()
            long r14 = r14 - r8
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "qr decode result: "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", isHit: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", cost: "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r2)
            X.0Idm r7 = new X.0Idm
            java.lang.String r8 = "qrcode"
            r9 = 1
            r13 = r10
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return r7
        Lad:
            r0 = 1
            goto L75
        Laf:
            r12 = r7
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$88(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        long lastSilenceUpdateTime = MiniAppFileManager.getLastSilenceUpdateTime((Context) aLambdaS948S0100000_11.l0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SilenceUpdateManager silenceUpdateManager = SilenceUpdateManager.INSTANCE;
        Context context = (Context) aLambdaS948S0100000_11.l0;
        silenceUpdateManager.getClass();
        long jLIZ = SilenceUpdateManager.LIZ(context);
        if (jLIZ < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateInterval ");
            sb.append(jLIZ);
            sb.append(" < 0, close silence update");
            BdpLogger.i("SilenceUpdateManager", StringBuilderCache.release(sb));
            return Chain.Companion.simple(Boolean.FALSE);
        }
        if (jCurrentTimeMillis > lastSilenceUpdateTime && jCurrentTimeMillis - lastSilenceUpdateTime < jLIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("duration lastSilenceUpdateTime < ");
            sb2.append(jLIZ);
            BdpLogger.i("SilenceUpdateManager", StringBuilderCache.release(sb2));
            return Chain.Companion.simple(Boolean.FALSE);
        }
        MiniAppFileManager.setSilenceUpdateTime((Context) aLambdaS948S0100000_11.l0, System.currentTimeMillis());
        Context context2 = (Context) aLambdaS948S0100000_11.l0;
        return MiniAppFileManager.getAllNDayActiveIds(context2, SilenceUpdateManager.LIZIZ(context2)).map((SilenceUpdateManager$getUpdateForSdkLaunchTask$1$1) new Function2<Flow, List<? extends String>, Boolean>() { // from class: com.bytedance.bdp.app.miniapp.launchcache.SilenceUpdateManager$getUpdateForSdkLaunchTask$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Flow flow, List<? extends String> list) {
                Flow map = flow;
                List<? extends String> ids = list;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(ids, "ids");
                if (ids.isEmpty()) {
                    BdpLogger.i("SilenceUpdateManager", "no app need to silence update");
                    return Boolean.FALSE;
                }
                ArrayList arrayList = new ArrayList();
                for (String str : ids) {
                    SchemaInfo.Builder builder = new SchemaInfo.Builder();
                    builder.appId(str);
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild != null && (schemaInfoBuild.getTechType() == 7 || schemaInfoBuild.getTechType() == 2)) {
                        SchemaInfo.Builder builder2 = new SchemaInfo.Builder();
                        builder2.appId(str);
                        builder2.host(SchemaInfo.Host.MICROGAME);
                        schemaInfoBuild = builder2.build();
                    }
                    arrayList.add(new BdpAppPreloadEntity(schemaInfoBuild, 0));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((BdpAppPreloadEntity) next).getSchemaInfo().getTechType() == 7) {
                        arrayList2.add(next);
                    }
                }
                arrayList.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList2));
                IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
                ExtraParams.Companion companion = ExtraParams.Companion;
                iBdpScGameService.preload(arrayList2, companion.create(MapsKt__MapsKt.mapOf(TuplesKt.to("launch_from", "silence_update"), TuplesKt.to("__inner_preload_type", "silence"))), null);
                MiniAppPreloadManager.startPreloadMiniApp(arrayList, companion.create(MapsKt__MapsKt.mapOf(TuplesKt.to("launch_from", "silence_update"), TuplesKt.to("__inner_preload_type", "silence"))), null);
                return Boolean.TRUE;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow secondJoin = (Flow) obj;
        List<String> ids = (List) obj2;
        Intrinsics.checkNotNullParameter(secondJoin, "$this$secondJoin");
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (ids.isEmpty()) {
            BdpLogger.i("SilenceUpdateManager", "no app need to silence update");
            return Chain.Companion.simple(Boolean.FALSE);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) aLambdaS948S0100000_11.l0;
        for (String str : ids) {
            SilenceUpdateManager.INSTANCE.getClass();
            int iLJIIL = MiniAppFileManager.LJIIL(context, str);
            if (iLJIIL == 0) {
                iLJIIL = ((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).getGameTechType(SchemaChecker.getTechTypeFromAppId(str), str);
            }
            if (iLJIIL != 2 && iLJIIL != 7) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        return Chain.Companion.create().join(new ALambdaS331S0300000_11((List) arrayList, (List<String>) arrayList3, (ArrayList<MiniAppMetaInfo>) aLambdaS948S0100000_11.l0, (Context) 10)).join(new ALambdaS331S0300000_11((List) arrayList2, (List<String>) arrayList3, (ArrayList<MiniAppMetaInfo>) aLambdaS948S0100000_11.l0, (Context) 11)).map(new ALambdaS172S0400000_11(arrayList3, (ArrayList<MiniAppMetaInfo>) arrayList, (List<String>) arrayList2, (List<String>) aLambdaS948S0100000_11.l0, (Context) 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        long lastSilenceUpdateTime = MiniAppFileManager.getLastSilenceUpdateTime((Context) aLambdaS948S0100000_11.l0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SilenceUpdateManager silenceUpdateManager = SilenceUpdateManager.INSTANCE;
        Context context = (Context) aLambdaS948S0100000_11.l0;
        silenceUpdateManager.getClass();
        long jLIZ = SilenceUpdateManager.LIZ(context);
        if (jLIZ < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateInterval ");
            sb.append(jLIZ);
            sb.append(" < 0, close silence update");
            BdpLogger.i("SilenceUpdateManager", StringBuilderCache.release(sb));
            return Chain.Companion.simple(Boolean.FALSE);
        }
        if (jCurrentTimeMillis > lastSilenceUpdateTime && jCurrentTimeMillis - lastSilenceUpdateTime < jLIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("duration lastSilenceUpdateTime < ");
            sb2.append(jLIZ);
            BdpLogger.i("SilenceUpdateManager", StringBuilderCache.release(sb2));
            return Chain.Companion.simple(Boolean.FALSE);
        }
        MiniAppFileManager.setSilenceUpdateTime((Context) aLambdaS948S0100000_11.l0, System.currentTimeMillis());
        Context context2 = (Context) aLambdaS948S0100000_11.l0;
        return MiniAppFileManager.getAllNDayActiveIds(context2, SilenceUpdateManager.LIZIZ(context2)).join(new ALambdaS948S0100000_11((Context) aLambdaS948S0100000_11.l0, 94));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$226(kotlin.jvm.internal.ALambdaS948S0100000_11 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$226(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$262(kotlin.jvm.internal.ALambdaS948S0100000_11 r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r13 = (com.bytedance.bdp.appbase.chain.Flow) r13
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.lang.Object r0 = r12.l0
            com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCNativeGameDataCollect r0 = (com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCNativeGameDataCollect) r0
            java.util.List r0 = r0.getPkgPathList()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L109
            java.io.File r1 = new java.io.File
            java.lang.Object r0 = r12.l0
            com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCNativeGameDataCollect r0 = (com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCNativeGameDataCollect) r0
            java.lang.String r0 = r0.getGameMainPath()
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L109
            boolean r0 = r1.isDirectory()
            if (r0 == 0) goto L109
            java.io.File[] r5 = r1.listFiles()
            if (r5 == 0) goto L109
            java.lang.Object r7 = r12.l0
            com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCNativeGameDataCollect r7 = (com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCNativeGameDataCollect) r7
            int r4 = r5.length
            r3 = 0
            r2 = 0
        L40:
            if (r2 >= r4) goto L109
            r14 = r5[r2]
            boolean r0 = r14.isDirectory()
            java.lang.String r8 = "appDir.name"
            java.lang.String r12 = "/current"
            r13 = 47
            if (r0 == 0) goto L106
            java.lang.String r10 = r14.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r8)
            r9 = 2
            r1 = 0
            java.lang.String r0 = "tt"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r10, r0, r3, r9, r1)
            if (r0 == 0) goto L106
            java.io.File r9 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.util.List r0 = r7.getPkgPathList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = r14.getName()
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9.<init>(r0)
            boolean r0 = r9.exists()
            if (r0 == 0) goto L102
            java.io.File[] r1 = r9.listFiles()
            if (r1 == 0) goto L102
            int r0 = r1.length
            if (r0 == 0) goto L102
            java.lang.Object r0 = kotlin.collections.ArraysKt.firstOrNull(r1)
            java.io.File r0 = (java.io.File) r0
            if (r0 == 0) goto L102
            java.io.File r9 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r0.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = "/main.zip"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9.<init>(r0)
            boolean r0 = r9.exists()
            if (r0 == 0) goto L102
            long r10 = com.bytedance.bdp.bdpbase.util.IOUtils.getFileSize(r9)
        Lc2:
            java.io.File r9 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.util.List r0 = r7.getPkgPathList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = r14.getName()
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9.<init>(r0)
            boolean r0 = r9.exists()
            if (r0 == 0) goto Lf4
            long r0 = com.bytedance.bdp.bdpbase.util.IOUtils.getFileSize(r9)
            long r10 = r10 + r0
        Lf4:
            java.lang.String r1 = r14.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            r6.put(r1, r0)
        L102:
            int r2 = r2 + 1
            goto L40
        L106:
            r10 = 0
            goto Lc2
        L109:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$262(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((SCNativeGameDataCollect) aLambdaS948S0100000_11.l0).getUserFilePathList().isEmpty()) {
            File file = new File(((SCNativeGameDataCollect) aLambdaS948S0100000_11.l0).getGameMainPath());
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                SCNativeGameDataCollect sCNativeGameDataCollect = (SCNativeGameDataCollect) aLambdaS948S0100000_11.l0;
                for (File file2 : fileArrListFiles) {
                    long length = 0;
                    if (file2.isDirectory()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "tt", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((String) CollectionsKt___CollectionsKt.first((List) sCNativeGameDataCollect.getUserFilePathList()));
                            sb.append('/');
                            sb.append(file2.getName());
                            sb.append("/current");
                            File file3 = new File(StringBuilderCache.release(sb));
                            if (file3.exists()) {
                                length = 0 + IOUtils.getFileSize(file3);
                            }
                        }
                    }
                    if (sCNativeGameDataCollect.getUserFilePathList().size() > 1 && !TextUtils.isEmpty((CharSequence) CollectionsKt___CollectionsKt.last((List) sCNativeGameDataCollect.getUserFilePathList()))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((String) CollectionsKt___CollectionsKt.last((List) sCNativeGameDataCollect.getUserFilePathList()));
                        sb2.append("/_uc_");
                        sb2.append(file2.getName());
                        sb2.append(HostAppInfoUtil.getHostApplication().getPackageName());
                        sb2.append(".v2.playerprefs.xml");
                        File file4 = new File(StringBuilderCache.release(sb2));
                        if (file4.exists()) {
                            length += file4.length();
                        }
                    }
                    String name2 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "appDir.name");
                    linkedHashMap.put(name2, Long.valueOf(length));
                }
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        boolean z;
        File[] fileArrListFiles2;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((SCWebGLGameDataCollect) aLambdaS948S0100000_11.l0).getStoragePathList().isEmpty()) {
            File file = new File((String) CollectionsKt___CollectionsKt.first((List) ((SCWebGLGameDataCollect) aLambdaS948S0100000_11.l0).getStoragePathList()));
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                SCWebGLGameDataCollect sCWebGLGameDataCollect = (SCWebGLGameDataCollect) aLambdaS948S0100000_11.l0;
                int length = fileArrListFiles.length;
                boolean z2 = false;
                int i = 0;
                while (i < length) {
                    File file2 = fileArrListFiles[i];
                    if (file2.isDirectory()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "appDir.name");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "tt", z2, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file2.getAbsolutePath());
                            sb.append("/current/user");
                            File file3 = new File(StringBuilderCache.release(sb));
                            long fileSize = 0;
                            if (file3.exists() && (fileArrListFiles2 = file3.listFiles()) != null) {
                                for (File file4 : fileArrListFiles2) {
                                    if (file4.isDirectory() && !Intrinsics.areEqual(file4.getName(), "data") && !Intrinsics.areEqual(file4.getName(), "idbfs")) {
                                        fileSize += IOUtils.getFileSize(file4);
                                    }
                                }
                            }
                            if (sCWebGLGameDataCollect.getUserFilePathList().size() > 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z == (true ^ TextUtils.isEmpty((CharSequence) CollectionsKt___CollectionsKt.last((List) sCWebGLGameDataCollect.getUserFilePathList())))) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append((String) CollectionsKt___CollectionsKt.last((List) sCWebGLGameDataCollect.getUserFilePathList()));
                                sb2.append('/');
                                sb2.append(file2.getName());
                                sb2.append("/current");
                                File file5 = new File(StringBuilderCache.release(sb2));
                                if (file5.exists()) {
                                    fileSize += IOUtils.getFileSize(file5);
                                }
                            }
                            String name2 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "appDir.name");
                            linkedHashMap.put(name2, Long.valueOf(fileSize));
                        }
                    }
                    i++;
                    z2 = false;
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$417(kotlin.jvm.internal.ALambdaS948S0100000_11 r17, java.lang.Object r18, java.lang.Object r19) throws com.bytedance.bdp.appbase.chain.Event {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$417(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        IBdpScGameService iBdpScGameService;
        Flow map = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        String pagePath = (String) map.get("_page_path_");
        if (!((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).isNativeGame(it.metaInfo)) {
            if (it.metaInfo.mixType == 2) {
                NormalGameRuntimeCache.LIZ.LJI((SchemaInfo) aLambdaS948S0100000_11.l0);
            } else {
                UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
                Intrinsics.checkNotNull(pagePath);
                Intrinsics.checkNotNullParameter(pagePath, "pagePath");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mgl--- #preloadUnityWebglJsc (entry) appId=");
                sb.append(it.metaInfo.appId);
                BdpLogger.i("UnityGameRuntimeCache", StringBuilderCache.release(sb));
                IBdpScGameService iBdpScGameService2 = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
                if (iBdpScGameService2 != null && iBdpScGameService2.isPreloadUnityJsWrapper() && (iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)) != null && iBdpScGameService.isPreloadUnityWebglBundle()) {
                    SchemaInfo schemaInfo = it.schema;
                    if (schemaInfo != null && InteractionSdkKt.openGameUseInteractionSdk(schemaInfo)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("#preloadUnityWebglJsc (return: isInteractionGame) pagePath=");
                        sb2.append(pagePath);
                        BdpLogger.e("UnityGameRuntimeCache", StringBuilderCache.release(sb2));
                    } else {
                        MiniAppMetaInfo miniAppMetaInfo = it.metaInfo;
                        if (!miniAppMetaInfo.isScGame) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("#preloadUnityWebglJsc (return: isScGame) pagePath=");
                            sb3.append(pagePath);
                            BdpLogger.e("UnityGameRuntimeCache", StringBuilderCache.release(sb3));
                        } else if (Intrinsics.areEqual(UnityGameRuntimeCache.LJFF(miniAppMetaInfo), "GodotWebGL")) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("#preloadUnityWebGLJsc (return: isGodotGame) pagePath=");
                            sb4.append(pagePath);
                            BdpLogger.e("UnityGameRuntimeCache", StringBuilderCache.release(sb4));
                        } else if (UnityGameRuntimeCache.LIZLLL.get()) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("#preloadUnityWebglJsc (return: hasTakeRuntime) pagePath=");
                            sb5.append(pagePath);
                            BdpLogger.e("UnityGameRuntimeCache", StringBuilderCache.release(sb5));
                        } else if (GameRuntimeCache.LIZ() <= 0) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("#preloadUnityWebglJsc (return: setting) disallowPreloadAppJsCount pagePath=");
                            sb6.append(pagePath);
                            BdpLogger.e("UnityGameRuntimeCache", StringBuilderCache.release(sb6));
                        } else if (!UnityGameRuntimeCache.LJ) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("#preloadUnityWebglJsc (return: not support predefine) appId=");
                            sb7.append(it.metaInfo.appId);
                            BdpLogger.e("UnityGameRuntimeCache", StringBuilderCache.release(sb7));
                        } else {
                            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                            Chain<Object> chainCreate = Chain.Companion.create();
                            Object obj3 = UnityGameRuntimeCache.LJFF;
                            chainCreate.lock(obj3);
                            Chain map2 = chainCreate.map(new ALambdaS948S0100000_11(it, 429)).nullJoin((UnityGameRuntimeCache$preloadAppJsc$2) new Function2<Flow, TMGRuntime, Chain<TMGRuntime>>() { // from class: com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache$preloadAppJsc$2
                                /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
                                @Override // kotlin.jvm.functions.Function2
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ com.bytedance.bdp.appbase.chain.Chain<com.minigame.merge.miniapp.jsbridge.TMGRuntime> invoke(com.bytedance.bdp.appbase.chain.Flow r6, com.minigame.merge.miniapp.jsbridge.TMGRuntime r7) {
                                    /*
                                        r5 = this;
                                        com.bytedance.bdp.appbase.chain.Flow r6 = (com.bytedance.bdp.appbase.chain.Flow) r6
                                        com.minigame.merge.miniapp.jsbridge.TMGRuntime r7 = (com.minigame.merge.miniapp.jsbridge.TMGRuntime) r7
                                        java.lang.String r0 = "$this$nullJoin"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                        int r1 = com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZJ()
                                        java.util.LinkedHashMap<java.lang.String, com.minigame.merge.miniapp.jsbridge.TMGRuntime> r4 = com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache.LJII
                                        monitor-enter(r4)
                                        int r0 = com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZ()     // Catch: java.lang.Throwable -> L66
                                        r2 = 0
                                        if (r1 < r0) goto L36
                                        java.util.Set r0 = r4.entrySet()     // Catch: java.lang.Throwable -> L66
                                        java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L66
                                        boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L66
                                        if (r0 == 0) goto L36
                                        java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L66
                                        java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L66
                                        java.lang.Object r0 = r0.getKey()     // Catch: java.lang.Throwable -> L66
                                        java.lang.Object r3 = r4.remove(r0)     // Catch: java.lang.Throwable -> L66
                                        com.minigame.merge.miniapp.jsbridge.TMGRuntime r3 = (com.minigame.merge.miniapp.jsbridge.TMGRuntime) r3     // Catch: java.lang.Throwable -> L66
                                        goto L37
                                    L36:
                                        r3 = r2
                                    L37:
                                        monitor-exit(r4)
                                        if (r3 != 0) goto L4e
                                        int r1 = com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZJ()
                                        int r0 = com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZ()
                                        if (r1 < r0) goto L48
                                        r0 = 0
                                        com.minigame.merge.miniapp.jsbridge.GameRuntimeCache.LIZLLL(r0)
                                    L48:
                                        com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache r0 = com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache.LIZ
                                        com.minigame.merge.miniapp.jsbridge.TMGRuntime r3 = r0.LIZJ(r2)
                                    L4e:
                                        com.bytedance.bdp.appbase.chain.Chain$Companion r0 = com.bytedance.bdp.appbase.chain.Chain.Companion
                                        com.bytedance.bdp.appbase.chain.Chain r1 = r0.create()
                                        com.bytedance.bdp.appbase.chain.AbsentValue<java.lang.Throwable> r0 = r3.LJJIIJ
                                        com.bytedance.bdp.appbase.chain.Chain r2 = r1.waitIfAbsent(r0)
                                        kotlin.jvm.internal.ALambdaS948S0100000_11 r1 = new kotlin.jvm.internal.ALambdaS948S0100000_11
                                        r0 = 431(0x1af, float:6.04E-43)
                                        r1.<init>(r3, r0)
                                        com.bytedance.bdp.appbase.chain.Chain r0 = r2.join(r1)
                                        return r0
                                    L66:
                                        r0 = move-exception
                                        monitor-exit(r4)
                                        throw r0
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache$preloadAppJsc$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                                }
                            }).map(new ALambdaS948S0100000_11(it, 432));
                            map2.unlock(obj3);
                            map2.join(new ALambdaS587S0200000_11(hostApplication, it, 185)).start();
                        }
                    }
                } else {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("#preloadUnityWebglJsc (return: preload bunlde switch is off) pagePath=");
                    sb8.append(pagePath);
                    BdpLogger.e("UnityGameRuntimeCache", StringBuilderCache.release(sb8));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) {
        boolean z;
        long jLongValue;
        boolean z2;
        Flow map = (Flow) obj;
        final MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        int i = fileDao.metaInfo.mixType;
        if (i <= 0 || i == 3 || i == 4) {
            BdpBaseGameService bdpBaseGameService = (BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class);
            MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
            fileDao.metaInfo.type = bdpBaseGameService.getGameTechType(miniAppMetaInfo.type, miniAppMetaInfo.appId);
        }
        if (i <= 0 ? fileDao.metaInfo.type == 7 : !(i != 3 && i != 4)) {
            z = true;
        } else {
            z = false;
        }
        fileDao.metaInfo.isScGame = z;
        ((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().setMetaInfo(fileDao.metaInfo);
        String str = ((PkgSources) aLambdaS948S0100000_11.l0).TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMiniGameFileDao: isScGame:");
        sb.append(z);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        if (z) {
            ((PkgSources) aLambdaS948S0100000_11.l0).getSCPkgService().setFileDao(fileDao);
            Long orNull = MiniAppFileManager.getLatestUsedTime(fileDao.LIZ, fileDao.metaInfo.appId).getOrNull();
            if (orNull != null) {
                jLongValue = orNull.longValue();
                if (jLongValue > 0) {
                    z2 = false;
                }
                ((IUnityMixService) ((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().getService(IUnityMixService.class)).setIsNewUser(z2);
                String str2 = ((PkgSources) aLambdaS948S0100000_11.l0).TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadMiniAppFileDao checkIsOpenCloud latestUsedTime = ");
                sb2.append(jLongValue);
                sb2.append("  iSNewUser = ");
                sb2.append(z2);
                sb2.append(' ');
                BdpLogger.i(str2, StringBuilderCache.release(sb2));
            } else {
                jLongValue = -1;
            }
            z2 = true;
            ((IUnityMixService) ((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().getService(IUnityMixService.class)).setIsNewUser(z2);
            String str22 = ((PkgSources) aLambdaS948S0100000_11.l0).TAG;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("loadMiniAppFileDao checkIsOpenCloud latestUsedTime = ");
            sb22.append(jLongValue);
            sb22.append("  iSNewUser = ");
            sb22.append(z2);
            sb22.append(' ');
            BdpLogger.i(str22, StringBuilderCache.release(sb22));
        }
        BdpLogger.i(((PkgSources) aLambdaS948S0100000_11.l0).TAG, "mgl--- loadMiniGameFileDao success");
        BdpPool.execute(new ALambdaS78S0210000_11(fileDao, z, (PkgSources) aLambdaS948S0100000_11.l0, 2));
        if (!((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().getAppInfo().isCloudNormalGame()) {
            fileDao.attachedContextId = ((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().getUniqueId();
            ((PkgSources) aLambdaS948S0100000_11.l0).getAppContext().addLifeObserver(new ILifecycleObserver() { // from class: com.minigame.merge.miniapp.pkg.PkgSources$loadMiniGameFileDao$3$1$2
                @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
                public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        MiniAppFileDao miniAppFileDao = fileDao;
                        miniAppFileDao.attachedContextId = null;
                        BdpPool.execute(new ALambdaS842S0100000_11(miniAppFileDao, 437));
                    }
                }
            });
        }
        return fileDao;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$512(kotlin.jvm.internal.ALambdaS948S0100000_11 r15, java.lang.Object r16, java.lang.Object r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$512(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS948S0100000_11 aLambdaS948S0100000_11, Object obj, Object obj2) throws UnityWebGLErrorEvent {
        StarkWebGLFileInfo newJsCore;
        String url;
        boolean z;
        StarkWebGLFileInfo jsCore;
        String strLIZIZ;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        StarkWebGLConfig webGLConfig = StarkWebGLSettings.INSTANCE.getWebGLConfig();
        UnityGameWebGLLauncher unityGameWebGLLauncher = (UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0;
        unityGameWebGLLauncher.webglPackage = unityGameWebGLLauncher.getWebGLPackage();
        ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).onPkgLoadBegin();
        if (webGLConfig == null) {
            BdpLogger.i(UnityGameWebGLLauncher.TAG, "get config failed, try to use legacy version...");
            if (((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).checkValidLegacy(false)) {
                UnityGameWebGLLauncher unityGameWebGLLauncher2 = (UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0;
                if (unityGameWebGLLauncher2.gameEngineInfo.LIZIZ != GameEngine.GodotWebGL) {
                    StarkWebGLPackage starkWebGLPackage = unityGameWebGLLauncher2.webglPackage;
                    Intrinsics.checkNotNull(starkWebGLPackage);
                    starkWebGLPackage.setUsingPackageUrl(Boolean.TRUE);
                    ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).getWebGLModel().setWebGLPackage(((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).webglPackage);
                    UnityGameWebGLLauncher unityGameWebGLLauncher3 = (UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0;
                    StarkWebGLConfig starkWebGLConfig = new StarkWebGLConfig();
                    StarkWebGLPackage starkWebGLPackage2 = ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).webglPackage;
                    Intrinsics.checkNotNull(starkWebGLPackage2);
                    starkWebGLConfig.setEntry(starkWebGLPackage2.getIndex());
                    unityGameWebGLLauncher3.webglConfig = starkWebGLConfig;
                    z = false;
                } else {
                    throw new UnityWebGLErrorEvent("Godot WebGL JsCore info invalid", LaunchSchedulerListener.UCResult.WebGLPackageInvalid);
                }
            } else {
                throw new UnityWebGLErrorEvent("WebGL：checkValidLegacy failed", LaunchSchedulerListener.UCResult.CheckLegacyFailed);
            }
        } else {
            UnityGameWebGLLauncher unityGameWebGLLauncher4 = (UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0;
            if (unityGameWebGLLauncher4.gameEngineInfo.LIZIZ == GameEngine.GodotWebGL) {
                if (webGLConfig.getGodotJsCore() != null) {
                    UnityGameWebGLLauncher unityGameWebGLLauncher5 = (UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0;
                    StarkWebGLConfig starkWebGLConfig2 = new StarkWebGLConfig();
                    starkWebGLConfig2.setJsCore(webGLConfig.getGodotJsCore());
                    unityGameWebGLLauncher5.webglConfig = starkWebGLConfig2;
                } else {
                    throw new UnityWebGLErrorEvent("Godot WebGL JsCore is null", LaunchSchedulerListener.UCResult.WebGLPackageInvalid);
                }
            } else {
                StarkWebGLConfig starkWebGLConfig3 = new StarkWebGLConfig();
                if (webGLConfig.getNewJsCore() == null) {
                    newJsCore = webGLConfig.getJsCore();
                } else {
                    BdpLogger.i(UnityGameWebGLLauncher.TAG, "jsmerge set jscore config");
                    newJsCore = webGLConfig.getNewJsCore();
                }
                starkWebGLConfig3.setJsCore(newJsCore);
                unityGameWebGLLauncher4.webglConfig = starkWebGLConfig3;
            }
            StarkWebGLConfig starkWebGLConfig4 = ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).webglConfig;
            if (starkWebGLConfig4 != null) {
                starkWebGLConfig4.setEntry(webGLConfig.getEntry());
                starkWebGLConfig4.setEngine(webGLConfig.getEngine());
                starkWebGLConfig4.setEnableArm32(webGLConfig.getEnableArm32());
            }
            String str = UnityGameWebGLLauncher.TAG;
            BdpLogger.i(str, "get config success " + ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).gameEngineInfo.LIZIZ);
            Object[] objArr = new Object[1];
            StringBuilder sb = new StringBuilder("jscore url ->");
            StarkWebGLConfig starkWebGLConfig5 = ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).webglConfig;
            if (starkWebGLConfig5 != null && (jsCore = starkWebGLConfig5.getJsCore()) != null) {
                url = jsCore.getUrl();
            } else {
                url = null;
            }
            sb.append(url);
            objArr[0] = sb.toString();
            BdpLogger.d(str, objArr);
            if (((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).checkValidLegacy(true)) {
                ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).getWebGLModel().setWebGLPackage(((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).webglPackage);
                if (StarkDebugUtil.INSTANCE.isDebugMode(((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).getWebGLModel())) {
                    StarkWebGLLocalDebug starkWebGLLocalDebug = StarkWebGLLocalDebug.INSTANCE;
                    UnityGameWebGLLauncher unityGameWebGLLauncher6 = (UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0;
                    starkWebGLLocalDebug.checkLocalDebugFile$unity_basic_release(unityGameWebGLLauncher6.context, unityGameWebGLLauncher6.fileDao.metaInfo.appId);
                }
                z = true;
            } else {
                throw new UnityWebGLErrorEvent("WebGL：checkValidLegacy failed", LaunchSchedulerListener.UCResult.CheckLegacyFailed);
            }
        }
        StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
        Context applicationContext = ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        MiniAppMetaInfo miniAppMetaInfo = ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).fileDao.metaInfo;
        String str2 = miniAppMetaInfo.appId;
        String strName = miniAppMetaInfo.getVersionType().name();
        UnityGameWebGLLauncher unityGameWebGLLauncher7 = (UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0;
        starkWebGLPaths.init(applicationContext, str2, strName, unityGameWebGLLauncher7.fileDao.metaInfo.version, unityGameWebGLLauncher7.getWebGLModel(), ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).isPreload);
        if (((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).gameEngineInfo.LIZIZ == GameEngine.GodotWebGL) {
            String godotJsCoreDir = starkWebGLPaths.getGodotJsCoreDir();
            StarkWebGLConfig starkWebGLConfig6 = ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).webglConfig;
            Intrinsics.checkNotNull(starkWebGLConfig6);
            String entry = starkWebGLConfig6.getEntry();
            Intrinsics.checkNotNull(entry);
            strLIZIZ = C480980Imr.LIZIZ(godotJsCoreDir, entry);
        } else {
            String jsCoreDir = starkWebGLPaths.getJsCoreDir();
            StarkWebGLConfig starkWebGLConfig7 = ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).webglConfig;
            Intrinsics.checkNotNull(starkWebGLConfig7);
            String entry2 = starkWebGLConfig7.getEntry();
            Intrinsics.checkNotNull(entry2);
            strLIZIZ = C480980Imr.LIZIZ(jsCoreDir, entry2);
        }
        ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).setupWebGLEntryPath(strLIZIZ);
        MiniGameLaunchViewService miniGameLaunchViewService = ((UnityGameWebGLLauncher) aLambdaS948S0100000_11.l0).loadingView;
        if (miniGameLaunchViewService != null) {
            miniGameLaunchViewService.updateGameLoadProgress(WebGlGameLoadingState.PKG_DOWNLOAD_START.getProgress());
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0276 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0278 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0287  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$511(kotlin.jvm.internal.ALambdaS948S0100000_11 r27, java.lang.Object r28, java.lang.Object r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS948S0100000_11.invoke$511(kotlin.jvm.internal.ALambdaS948S0100000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
