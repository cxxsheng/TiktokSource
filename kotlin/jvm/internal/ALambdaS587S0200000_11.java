package kotlin.jvm.internal;

import O.O;
import X.AbstractC475370Ido;
import X.AbstractC478080IiB;
import X.AbstractC484120Irv;
import X.C0IU8;
import X.C0IX7;
import X.C0IXI;
import X.C0IXY;
import X.C0J67;
import X.C0J68;
import X.C0J6F;
import X.C0J6I;
import X.C0J6U;
import X.C0JBG;
import X.C0JBH;
import X.C0JDC;
import X.C0JJ3;
import X.C1807840x2J;
import X.C1C84;
import X.C2229511C7u;
import X.C459600HtT;
import X.C471770IVg;
import X.C472290IXg;
import X.C472300IXh;
import X.C472330IXk;
import X.C472490IYa;
import X.C472650IYq;
import X.C472670IYs;
import X.C472780IZd;
import X.C473350IaY;
import X.C473820IbJ;
import X.C473930IbU;
import X.C474180Ibt;
import X.C475240Idb;
import X.C475640IeF;
import X.C475650IeG;
import X.C475660IeH;
import X.C475680IeJ;
import X.C475690IeK;
import X.C475700IeL;
import X.C475710IeM;
import X.C475810IeW;
import X.C475830IeY;
import X.C475990Ieo;
import X.C476060Iev;
import X.C476360IfP;
import X.C476400IfT;
import X.C476420IfV;
import X.C476460IfZ;
import X.C476470Ifa;
import X.C476650Ifs;
import X.C476680Ifv;
import X.C476810Ig8;
import X.C476820Ig9;
import X.C477240Igp;
import X.C477680IhX;
import X.C477710Iha;
import X.C477860Ihp;
import X.C478070IiA;
import X.C478110IiE;
import X.C478330Iia;
import X.C478340Iib;
import X.C478380Iif;
import X.C478390Iig;
import X.C478440Iil;
import X.C478450Iim;
import X.C478470Iio;
import X.C478890IjU;
import X.C478900IjV;
import X.C478910IjW;
import X.C479080Ijn;
import X.C479120Ijr;
import X.C479130Ijs;
import X.C479490IkS;
import X.C479500IkT;
import X.C479510IkU;
import X.C479520IkV;
import X.C479550IkY;
import X.C479570Ika;
import X.C479580Ikb;
import X.C480010IlI;
import X.C480020IlJ;
import X.C480030IlK;
import X.C480040IlL;
import X.C480700ImP;
import X.C480910Imk;
import X.C480980Imr;
import X.C481260InJ;
import X.C481270InK;
import X.C481280InL;
import X.C481290InM;
import X.C481300InN;
import X.C481310InO;
import X.C481320InP;
import X.C481330InQ;
import X.C481660Inx;
import X.C482310Ip0;
import X.C482950Iq2;
import X.C483960Irf;
import X.C484580Isf;
import X.C484670Iso;
import X.C487340Ix7;
import X.C488380Iyn;
import X.C488400Iyp;
import X.C488650IzE;
import X.C488690IzI;
import X.C488700IzJ;
import X.C489900J2z;
import X.C496360JRv;
import X.InterfaceC471810IVk;
import X.InterfaceC472470IXy;
import X.InterfaceC475130IdQ;
import X.InterfaceC478500Iir;
import X.InterfaceC480660ImL;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.minigame.merge.interaction.InteractionGameLaunchScheduler;
import com.byted.mgl.minigame.merge.interaction.meta.InteractionMetaController;
import com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.InteractIndependentStartUseCase;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.TMPRuntime;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderService;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl;
import com.bytedance.bdp.app.interactgame.util.InteractBlankDetector;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusErrorCode;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.business.security.DetectionCallback;
import com.bytedance.bdp.app.miniapp.business.security.Policy;
import com.bytedance.bdp.app.miniapp.business.security.SecurityImageTaskManager;
import com.bytedance.bdp.app.miniapp.business.security.task.QRDecodeTask;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySDKLazyLoadAB;
import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.TeaEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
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
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgFile;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig$loadNaviAppsMetaTask$5$1;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.app.miniapp.se.account.AuthDenyError;
import com.bytedance.bdp.app.miniapp.se.account.MiniAppPlatformServiceImpl;
import com.bytedance.bdp.app.miniapp.se.account.PrivacyAuthDenyError;
import com.bytedance.bdp.app.miniapp.se.account.PrivacyScopeBeyondError;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.LoginError;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.LoginPlatformResult;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.account.GetIdentityInfoApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.live.LiveMountApiHandler;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl;
import com.bytedance.bdp.app.miniapp.se.game.MGDataManager;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.FoldEvent;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.MultiOptional;
import com.bytedance.bdp.appbase.chain.MultiOptional1;
import com.bytedance.bdp.appbase.chain.NotThrowException;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.chain.SuspendEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.appbase.meta.impl.meta.BaseMetaRequester;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider;
import com.bytedance.bdp.appbase.strategy.ipc.TaskResultIpcWrapper;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsJointAuthAppInfoRequester;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaParams;
import com.bytedance.bdp.netapi.apt.miniGameBasic.service.AbsDiamondPaySettingVisibleRequester;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsMicroApkConfig;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsPermissionRequest;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsTradeEvaluationRequest;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsCustomerServiceRequester;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsFavoriteRequester;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsFollowRequester;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsGetAnalysisInfoRequester;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsHistoryRequester;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsReportPayRequester;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsUserInfoRequester;
import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.feedback.IBdpScreenshotFeedbackService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.minigame.bdp.unitycontainer.launch.UnityGameLaunchServiceImpl;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.bytedance.minigame.merge.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateLoadSubPackageTaskSyncApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateGameLiveApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnAppLaunchApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnCheckForUpdateApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowFavoriteGuideApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.favorite.ShowFavoriteGuideApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.live.OperateGameLiveApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.subpkg.CreateLoadSubPkgTaskHandlerSync;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.AbsAwemeCloudRequester;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.RefreshSidModel;
import com.bytedance.minigame.merge.netapi.apt.miniGame.service.AbsFansGroupRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsShareRequest;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSubscribeRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSuffixMetaRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AddCollectModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.DefaultShareInfoModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.DefaultShareInfoObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.DefaultShareInfoParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GenerateUrlModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GetCollectListModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.MediaFollowModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.MediaGetModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.OpenIdModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.QueryHealthModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.ShareMessageModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.StateModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedStatusModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeQueryModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SuffixMetaModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoParams;
import com.bytedance.minigame.merge.netapi.apt.miniprogram.service.QueryHistoryModel;
import com.bytedance.minigame.nativegame.UnityNativeGameAbility;
import com.bytedance.minigame.nativegame.pipeline.StarkLocations;
import com.bytedance.minigame.nativegame.pipeline.StarkPipelineManager;
import com.bytedance.minigame.nativegame.pipeline.UnityNativeAssertManager;
import com.bytedance.minigame.preload.UnityGamePackageRefresher;
import com.bytedance.minigame.preload.UnityGamePreloadTask;
import com.bytedance.minigame.stark.container.StarkInitializer;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.event.UnityWebGLErrorEvent;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLLauncher;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher;
import com.bytedance.minigame.webglgame.launch.UnityGameWebGlRealLauncher;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResComm;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.bytedance.minigame.webglgame.localtest.StarkWebGLLocalTest;
import com.bytedance.minigame.webglgame.model.StarkWebGLPackage;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleModel;
import com.bytedance.unisus.uniservice.security.UnisusSecurityService;
import com.bytedance.unisus.uniservice.ttpkg.PackageFile;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.interactgame.business.account.InteractPlatformServiceImpl;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType;
import com.minigame.merge.miniapp.base.file.transfer.MiniGameUserDirTransferManager;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.minigame.merge.miniapp.business.rank.RankListRequester;
import com.minigame.merge.miniapp.business.route.MiniAppAppRouterServiceImpl;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.minigame.merge.miniapp.fansgroup.FansGroupServiceImpl;
import com.minigame.merge.miniapp.game.DiversionTool;
import com.minigame.merge.miniapp.game.live.GameLiveServiceV2Impl;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.jsbridge.GameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.jsbridge.UnityGameRuntimeCache;
import com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService;
import com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.manager.UserInfoRequester;
import com.minigame.merge.miniapp.mix.IUnityMixService;
import com.minigame.merge.miniapp.mix.MixEngineService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.prefetch.PreTTRequestManager;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.UnityPackagePointExtraParams;
import com.minigame.merge.miniapp.service.AbsImageXRequester;
import com.minigame.merge.miniapp.titlemenu.DiamondPaySettingRequester;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.ScCommonModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.base.route.RouteServiceImpl;
import com.tt.miniapp.component.livereservation.LiveReservationCardController;
import com.tt.miniapp.component.livereservation.LiveReservationCardView;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.container.MiniAppBaseContainerActivity;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.dialog.LoadHelper;
import com.tt.miniapp.encrypt.EncryptModel;
import com.tt.miniapp.encrypt.EncryptModelBuilder;
import com.tt.miniapp.encrypt.GetUserCryptoKeyApiHandler;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.jsbridge.DataBuffer;
import com.tt.miniapp.jsbridge.DataBufferUtils;
import com.tt.miniapp.jsbridge.EnumJsType;
import com.tt.miniapp.jsbridge.JsFileFromInfo;
import com.tt.miniapp.jsbridge.JsFileSourceHelper;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.JsRuntimeCache$createIdleJsc$2$3;
import com.tt.miniapp.jsbridge.JsRuntimeCache$preloadPdf$1$2;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.MiniAppJsRuntimeService;
import com.tt.miniapp.jsbridge.NativeMessagePortSwitch;
import com.tt.miniapp.jsbridge.RouteData;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsbridge.V8Env;
import com.tt.miniapp.jsbridge.V8Serializer;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.livecast.core.LiveBizActionHandler;
import com.tt.miniapp.livecast.core.LiveCastStatus;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import com.tt.miniapp.livecast.core.reader.ProducerProcessFrameReader;
import com.tt.miniapp.manager.UserInfoManagerFlavor;
import com.tt.miniapp.monitor.WebViewBlankDetector;
import com.tt.miniapp.net.preconnect.TTRequestPreConnect;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.preload.PreloadInfoRecorder;
import com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider;
import com.tt.miniapp.process.bdpipc.host.TTWebViewIpcProvider;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapp.stability.IndicatorsManager;
import com.tt.miniapp.stability.StabilityCheckPolicyAPI;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.PictureService;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.tt.miniapp.webbridge.async.UpdateFollowAwemeUserHandler;
import com.tt.miniapphost.ad.video.handler.VideoAdShareBusiness;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.ExceptionUtils;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.miniapphost.util.TimeMeter;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS39S0100100_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS587S0200000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(C476420IfV c476420IfV, C476420IfV c476420IfV2, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l1 = c476420IfV;
        this.l0 = c476420IfV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(C477710Iha c477710Iha, RegulusManager.Timing timing, int i) {
        super(2);
        this.$t = i;
        this.l0 = c477710Iha;
        this.l1 = timing;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(C478070IiA c478070IiA, C478070IiA c478070IiA2, AbstractC478080IiB<Object> abstractC478080IiB) {
        super(2);
        this.$t = abstractC478080IiB;
        this.l0 = c478070IiA;
        this.l1 = c478070IiA2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InterfaceC478500Iir interfaceC478500Iir, MiniAppPlatformServiceImpl miniAppPlatformServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppPlatformServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(C1807840x2J c1807840x2J, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1807840x2J;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Application application, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l0 = application;
        this.l1 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Application application, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = application;
        this.l1 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Application application, JSONArray jSONArray, int i) {
        super(2);
        this.$t = i;
        this.l1 = application;
        this.l0 = jSONArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Dialog dialog, Runnable runnable, int i) {
        super(2);
        this.$t = i;
        this.l0 = dialog;
        this.l1 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Context context, C472490IYa c472490IYa, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = c472490IYa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Context context, Context context2, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Context context, BdpAppPreloadEntity bdpAppPreloadEntity, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = bdpAppPreloadEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Context context, PreloadEntryType preloadEntryType, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = preloadEntryType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Context context, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Bitmap bitmap, C473820IbJ c473820IbJ, int i) {
        super(2);
        this.$t = i;
        this.l1 = bitmap;
        this.l0 = c473820IbJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(View view, BlankViewUtil.DetectResult detectResult, int i) {
        super(2);
        this.$t = i;
        this.l1 = view;
        this.l0 = detectResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InteractionGameLaunchScheduler interactionGameLaunchScheduler, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = interactionGameLaunchScheduler;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InteractIndependentStartUseCase interactIndependentStartUseCase, C480700ImP c480700ImP, int i) {
        super(2);
        this.$t = i;
        this.l1 = interactIndependentStartUseCase;
        this.l0 = c480700ImP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(GameJsCoreService gameJsCoreService, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = gameJsCoreService;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl, InteractViewService interactViewService, int i) {
        super(2);
        this.$t = i;
        this.l1 = interactLaunchSchedulerServiceImpl;
        this.l0 = interactViewService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = interactLaunchSchedulerServiceImpl;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l1 = interactLaunchSchedulerServiceImpl;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InteractGameView interactGameView, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = interactGameView;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InteractPkgSourceImpl interactPkgSourceImpl, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = interactPkgSourceImpl;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InteractPkgSourceImpl interactPkgSourceImpl, JsRuntimeService jsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l1 = interactPkgSourceImpl;
        this.l0 = jsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AppLaunchScheduler appLaunchScheduler, C0IXY c0ixy, int i) {
        super(2);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.l0 = c0ixy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AppLaunchScheduler appLaunchScheduler, LoadStateManager loadStateManager, int i) {
        super(2);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.l0 = loadStateManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AppLaunchScheduler appLaunchScheduler, AsyncUpdateMetaCallback asyncUpdateMetaCallback, int i) {
        super(2);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.l0 = asyncUpdateMetaCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AppLaunchScheduler appLaunchScheduler, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(RegulusManager.Timing timing, JsWorker jsWorker, int i) {
        super(2);
        this.$t = i;
        this.l0 = timing;
        this.l1 = jsWorker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(DetectionCallback detectionCallback, SensitiveServiceImpl sensitiveServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = detectionCallback;
        this.l1 = sensitiveServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppFileDao miniAppFileDao, C472300IXh c472300IXh, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.l1 = c472300IXh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppFileDao miniAppFileDao, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppFileDao;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppFileDao miniAppFileDao, JscCoreService jscCoreService, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.l1 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppFileDao miniAppFileDao, TMARuntime tMARuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.l1 = tMARuntime;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS587S0200000_11(com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r3, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r4, java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<kotlin.Pair<java.lang.String, byte[]>>> r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 175 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 2
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 2
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS587S0200000_11.<init>(com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao, java.util.LinkedHashMap, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppMetaInfo miniAppMetaInfo, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppMetaInfo;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppMetaInfo miniAppMetaInfo, InteractionGameLaunchScheduler interactionGameLaunchScheduler, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppMetaInfo;
        this.l1 = interactionGameLaunchScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(XPluginPkgInfo xPluginPkgInfo, TMARuntime tMARuntime, int i) {
        super(2);
        this.$t = i;
        this.l1 = xPluginPkgInfo;
        this.l0 = tMARuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsPkgSource absPkgSource, PluginFileDao pluginFileDao, int i) {
        super(2);
        this.$t = i;
        this.l1 = absPkgSource;
        this.l0 = pluginFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppPkgSourcesImpl;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppPkgSourcesImpl;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, JsRuntimeService jsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppPkgSourcesImpl;
        this.l0 = jsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(PkgReader pkgReader, InteractPkgSourceImpl interactPkgSourceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = pkgReader;
        this.l1 = interactPkgSourceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(PkgReader pkgReader, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = pkgReader;
        this.l1 = miniAppPkgSourcesImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(PluginMetaInfo pluginMetaInfo, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = pluginMetaInfo;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(PreloadTask preloadTask, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = preloadTask;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(PreloadTask preloadTask, Ref.LongRef longRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = preloadTask;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(MiniAppPlatformServiceImpl miniAppPlatformServiceImpl, MiniAppPlatformServiceImpl miniAppPlatformServiceImpl2, ExtendDataFetchListener<LoginPlatformResult, LoginError> extendDataFetchListener) {
        super(2);
        this.$t = extendDataFetchListener;
        this.l1 = miniAppPlatformServiceImpl;
        this.l0 = miniAppPlatformServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(AwemeCloudRequester awemeCloudRequester, AwemeCloudRequester awemeCloudRequester2, NetResult<C487340Ix7> netResult) {
        super(2);
        this.$t = netResult;
        this.l1 = awemeCloudRequester;
        this.l0 = awemeCloudRequester2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(GetIdentityInfoApiHandler getIdentityInfoApiHandler, AppPermissionRequest appPermissionRequest, int i) {
        super(2);
        this.$t = i;
        this.l1 = getIdentityInfoApiHandler;
        this.l0 = appPermissionRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(LiveMountApiHandler liveMountApiHandler, C488380Iyn c488380Iyn, int i) {
        super(2);
        this.$t = i;
        this.l1 = liveMountApiHandler;
        this.l0 = c488380Iyn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(LiveMountApiHandler liveMountApiHandler, C488400Iyp c488400Iyp, int i) {
        super(2);
        this.$t = i;
        this.l1 = liveMountApiHandler;
        this.l0 = c488400Iyp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(ShareRequester shareRequester, ShareInfoModel shareInfoModel, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareRequester;
        this.l0 = shareInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MetaInfo metaInfo, MixEngineService mixEngineService, int i) {
        super(2);
        this.$t = i;
        this.l0 = metaInfo;
        this.l1 = mixEngineService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(AbsentValue absentValue, AbsentValue<N> absentValue2, Function2<? super Flow, ? super R, Chain<N>> function2) {
        super(2);
        this.$t = function2;
        this.l0 = absentValue;
        this.l1 = absentValue2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(Accumulate accumulate, Accumulate<MiniAppTTWebLoadStateManager.State> accumulate2, TTWebViewIpcProvider tTWebViewIpcProvider) {
        super(2);
        this.$t = tTWebViewIpcProvider;
        this.l0 = accumulate;
        this.l1 = accumulate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(Accumulate accumulate, Accumulate<Integer> accumulate2, ArrayList<WebPageCache.PendingPreload> arrayList) {
        super(2);
        this.$t = arrayList;
        this.l0 = accumulate;
        this.l1 = accumulate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(Accumulate accumulate, Accumulate<Integer> accumulate2, List<String> list) {
        super(2);
        this.$t = list;
        this.l0 = accumulate;
        this.l1 = accumulate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(Accumulate accumulate, Accumulate<C> accumulate2, Ref.ObjectRef<Chain<N>> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l0 = accumulate;
        this.l1 = accumulate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, C473820IbJ c473820IbJ, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = c473820IbJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, TMIRuntime tMIRuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = tMIRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, TMPRuntime tMPRuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = tMPRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, InteractGameView interactGameView, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = interactGameView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, TMGRuntime tMGRuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, TMARuntime tMARuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = tMARuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(SimpleDataFetchListener simpleDataFetchListener, SimpleDataFetchListener<C0J6U> simpleDataFetchListener2, UserInfoManager userInfoManager) {
        super(2);
        this.$t = userInfoManager;
        this.l0 = simpleDataFetchListener;
        this.l1 = simpleDataFetchListener2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(SimpleDataFetchListener simpleDataFetchListener, SimpleDataFetchListener<com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.LoginPlatformResult> simpleDataFetchListener2, InteractPlatformServiceImpl interactPlatformServiceImpl) {
        super(2);
        this.$t = interactPlatformServiceImpl;
        this.l0 = simpleDataFetchListener;
        this.l1 = simpleDataFetchListener2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(TriggerType triggerType, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = triggerType;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(FavoriteService.AddFavoriteConfig addFavoriteConfig, FavoriteServiceImpl favoriteServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = addFavoriteConfig;
        this.l1 = favoriteServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(FavoriteService.AddFavoriteConfig addFavoriteConfig, com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl favoriteServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = addFavoriteConfig;
        this.l1 = favoriteServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpStartUpParam bdpStartUpParam, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = bdpStartUpParam;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener, int i) {
        super(2);
        this.$t = i;
        this.l1 = bdpStartUpParam;
        this.l0 = bdpAppStatusListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(SchemaInfo schemaInfo, Application application, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.l0 = application;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(SchemaInfo schemaInfo, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(SchemaInfo schemaInfo, PkgReader pkgReader, int i) {
        super(2);
        this.$t = i;
        this.l1 = schemaInfo;
        this.l0 = pkgReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(SchemaInfo schemaInfo, SchemaInfo schemaInfo2, IInteractionGameAppInfoRequestListener<MiniAppMetaInfo, ErrorCodeEvent, MetaInvalidEvent> iInteractionGameAppInfoRequestListener) {
        super(2);
        this.$t = iInteractionGameAppInfoRequestListener;
        this.l0 = schemaInfo;
        this.l1 = schemaInfo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsJointAuthAppInfoRequester absJointAuthAppInfoRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absJointAuthAppInfoRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsDiamondPaySettingVisibleRequester absDiamondPaySettingVisibleRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absDiamondPaySettingVisibleRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsMicroApkConfig absMicroApkConfig, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absMicroApkConfig;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsPermissionRequest absPermissionRequest, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absPermissionRequest;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsTradeEvaluationRequest absTradeEvaluationRequest, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absTradeEvaluationRequest;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsCustomerServiceRequester absCustomerServiceRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absCustomerServiceRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsFavoriteRequester absFavoriteRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absFavoriteRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsFollowRequester absFollowRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absFollowRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsGetAnalysisInfoRequester absGetAnalysisInfoRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absGetAnalysisInfoRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsHistoryRequester absHistoryRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absHistoryRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsReportPayRequester absReportPayRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absReportPayRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsUserInfoRequester absUserInfoRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absUserInfoRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(ScGamePkgSourceImpl scGamePkgSourceImpl, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = scGamePkgSourceImpl;
        this.l0 = miniAppMetaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(ScGamePkgSourceImpl scGamePkgSourceImpl, PluginFileDao pluginFileDao, int i) {
        super(2);
        this.$t = i;
        this.l1 = scGamePkgSourceImpl;
        this.l0 = pluginFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(UnityGameLaunchServiceImpl unityGameLaunchServiceImpl, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = unityGameLaunchServiceImpl;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(UnityJsEngine unityJsEngine, UnityJsModel unityJsModel, int i) {
        super(2);
        this.$t = i;
        this.l1 = unityJsEngine;
        this.l0 = unityJsModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(UnityJsEngine unityJsEngine, UnityJsEngine unityJsEngine2, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = unityJsEngine;
        this.l0 = unityJsEngine2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsShowFavoriteGuideApiHandler.ParamParser paramParser, ShowFavoriteGuideApiHandler showFavoriteGuideApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = paramParser;
        this.l1 = showFavoriteGuideApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(OperateGameLiveApiHandler operateGameLiveApiHandler, AbsOperateGameLiveApiHandler.ParamParser paramParser, int i) {
        super(2);
        this.$t = i;
        this.l1 = operateGameLiveApiHandler;
        this.l0 = paramParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(CreateLoadSubPkgTaskHandlerSync createLoadSubPkgTaskHandlerSync, AbsCreateLoadSubPackageTaskSyncApiHandler.ParamParser paramParser, int i) {
        super(2);
        this.$t = i;
        this.l1 = createLoadSubPkgTaskHandlerSync;
        this.l0 = paramParser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester absCustomerServiceRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absCustomerServiceRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester absFavoriteRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absFavoriteRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absFollowRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester absReportPayRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absReportPayRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsSubscribeRequester absSubscribeRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absSubscribeRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AbsSuffixMetaRequester absSuffixMetaRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absSuffixMetaRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absUserInfoRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester absHistoryRequester, ReqInfoCollect reqInfoCollect, int i) {
        super(2);
        this.$t = i;
        this.l1 = absHistoryRequester;
        this.l0 = reqInfoCollect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(UnityNativeGameAbility unityNativeGameAbility, StarkLocations starkLocations, int i) {
        super(2);
        this.$t = i;
        this.l1 = unityNativeGameAbility;
        this.l0 = starkLocations;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(UnityNativeAssertManager unityNativeAssertManager, C472300IXh c472300IXh, int i) {
        super(2);
        this.$t = i;
        this.l1 = unityNativeAssertManager;
        this.l0 = c472300IXh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(UnityNativeAssertManager unityNativeAssertManager, StarkLocations starkLocations, int i) {
        super(2);
        this.$t = i;
        this.l1 = unityNativeAssertManager;
        this.l0 = starkLocations;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(UnityGamePreloadTask unityGamePreloadTask, Ref.LongRef longRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = unityGamePreloadTask;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(UnityGameWebGLLauncher unityGameWebGLLauncher, UnityGameWebGLLauncher unityGameWebGLLauncher2, Map<String, Object> map) {
        super(2);
        this.$t = map;
        this.l1 = unityGameWebGLLauncher;
        this.l0 = unityGameWebGLLauncher2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher, UnityGameWebGLPrePackageLoadLauncher unityGameWebGLPrePackageLoadLauncher2, ArrayList<String> arrayList) {
        super(2);
        this.$t = arrayList;
        this.l1 = unityGameWebGLPrePackageLoadLauncher;
        this.l0 = unityGameWebGLPrePackageLoadLauncher2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(UnityGameWebGlRealLauncher unityGameWebGlRealLauncher, UnityGameWebGlRealLauncher unityGameWebGlRealLauncher2, Map<String, Object> map) {
        super(2);
        this.$t = map;
        this.l1 = unityGameWebGlRealLauncher;
        this.l0 = unityGameWebGlRealLauncher2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BaseBundleModel baseBundleModel, MiniAppJsRuntimeService miniAppJsRuntimeService, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseBundleModel;
        this.l1 = miniAppJsRuntimeService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester, com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester2, NetResult<RefreshSidModel> netResult) {
        super(2);
        this.$t = netResult;
        this.l1 = awemeCloudRequester;
        this.l0 = awemeCloudRequester2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(RankListRequester rankListRequester, C480030IlK c480030IlK, int i) {
        super(2);
        this.$t = i;
        this.l1 = rankListRequester;
        this.l0 = c480030IlK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl2, ExtendOperateListener<NavigateToMiniAppError> extendOperateListener) {
        super(2);
        this.$t = extendOperateListener;
        this.l1 = miniAppAppRouterServiceImpl;
        this.l0 = miniAppAppRouterServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, C0JDC c0jdc, int i) {
        super(2);
        this.$t = i;
        this.l1 = subscribeFeedServiceImpl;
        this.l0 = c0jdc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, SubscribeFeedServiceImpl subscribeFeedServiceImpl2, Function3<? super Boolean, ? super Integer, ? super String, Unit> function3) {
        super(2);
        this.$t = function3;
        this.l1 = subscribeFeedServiceImpl;
        this.l0 = subscribeFeedServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(FansGroupServiceImpl fansGroupServiceImpl, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l1 = fansGroupServiceImpl;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(GameLiveServiceV2Impl gameLiveServiceV2Impl, GameLiveServiceV2Impl gameLiveServiceV2Impl2, Function1<? super Integer, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = gameLiveServiceV2Impl;
        this.l0 = gameLiveServiceV2Impl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JscCoreService jscCoreService, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = jscCoreService;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JscCoreService jscCoreService, TMGRuntime tMGRuntime, int i) {
        super(2);
        this.$t = i;
        this.l1 = jscCoreService;
        this.l0 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(JscCoreService jscCoreService, JscCoreService jscCoreService2, Function0<Chain<Throwable>> function0) {
        super(2);
        this.$t = function0;
        this.l1 = jscCoreService;
        this.l0 = jscCoreService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(TMGRuntime tMGRuntime, ViewGroup viewGroup, int i) {
        super(2);
        this.$t = i;
        this.l1 = tMGRuntime;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(TMGRuntime tMGRuntime, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = tMGRuntime;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(TMGRuntime tMGRuntime, JscCoreService jscCoreService, int i) {
        super(2);
        this.$t = i;
        this.l0 = tMGRuntime;
        this.l1 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniGameLaunchScheduler miniGameLaunchScheduler, AsyncUpdateMetaCallback asyncUpdateMetaCallback, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniGameLaunchScheduler;
        this.l0 = asyncUpdateMetaCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniGameLaunchScheduler miniGameLaunchScheduler, LaunchData launchData, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniGameLaunchScheduler;
        this.l0 = launchData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(MiniGameLiveCastWrapper miniGameLiveCastWrapper, MiniGameLiveCastWrapper miniGameLiveCastWrapper2, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = miniGameLiveCastWrapper;
        this.l0 = miniGameLiveCastWrapper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(UserInfoRequester userInfoRequester, UserInfoParams userInfoParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = userInfoRequester;
        this.l0 = userInfoParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester shareRequester, com.minigame.merge.option.share.ShareInfoModel shareInfoModel, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareRequester;
        this.l0 = shareInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(ScCommonModule scCommonModule, UNBridgeContext uNBridgeContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = scCommonModule;
        this.l0 = uNBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(PluginManager.PluginEntry pluginEntry, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l1 = pluginEntry;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppContext miniAppContext, FeatureCenterServiceImpl featureCenterServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppContext;
        this.l1 = featureCenterServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppContext miniAppContext, IBdpScreenshotFeedbackService.VoucherParams voucherParams, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppContext;
        this.l1 = voucherParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(MiniAppContext miniAppContext, MiniAppContext miniAppContext2, Ref.ObjectRef<Bitmap> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l0 = miniAppContext;
        this.l1 = miniAppContext2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl, com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl miniAppAppRouterServiceImpl2, ExtendOperateListener<com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError> extendOperateListener) {
        super(2);
        this.$t = extendOperateListener;
        this.l1 = miniAppAppRouterServiceImpl;
        this.l0 = miniAppAppRouterServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(GetUserCryptoKeyApiHandler getUserCryptoKeyApiHandler, TTCode tTCode, int i) {
        super(2);
        this.$t = i;
        this.l1 = getUserCryptoKeyApiHandler;
        this.l0 = tTCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(DataBuffer dataBuffer, GameJsCoreService gameJsCoreService, int i) {
        super(2);
        this.$t = i;
        this.l0 = dataBuffer;
        this.l1 = gameJsCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(DataBuffer dataBuffer, com.tt.miniapp.jsbridge.JscCoreService jscCoreService, int i) {
        super(2);
        this.$t = i;
        this.l0 = dataBuffer;
        this.l1 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(DataBuffer dataBuffer, Long l, int i) {
        super(2);
        this.$t = i;
        this.l0 = dataBuffer;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JsFileFromInfo jsFileFromInfo, JsLoaderBase jsLoaderBase, int i) {
        super(2);
        this.$t = i;
        this.l0 = jsFileFromInfo;
        this.l1 = jsLoaderBase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(JsRuntime jsRuntime, JsRuntime jsRuntime2, Ref.ObjectRef<File> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l1 = jsRuntime;
        this.l0 = jsRuntime2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JsRuntimeService jsRuntimeService, ApiInvokeInfo apiInvokeInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = jsRuntimeService;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.tt.miniapp.jsbridge.JscCoreService jscCoreService, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = jscCoreService;
        this.l0 = schemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.tt.miniapp.jsbridge.JscCoreService jscCoreService, RouteData routeData, int i) {
        super(2);
        this.$t = i;
        this.l1 = jscCoreService;
        this.l0 = routeData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(com.tt.miniapp.jsbridge.JscCoreService jscCoreService, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l1 = jscCoreService;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppJsRuntimeService miniAppJsRuntimeService, BaseBundleModel baseBundleModel, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppJsRuntimeService;
        this.l0 = baseBundleModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(RouteData routeData, com.tt.miniapp.jsbridge.JscCoreService jscCoreService, int i) {
        super(2);
        this.$t = i;
        this.l0 = routeData;
        this.l1 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(TMARuntime tMARuntime, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l1 = tMARuntime;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(TMARuntime tMARuntime, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = tMARuntime;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(TMARuntime tMARuntime, BaseBundleModel baseBundleModel, int i) {
        super(2);
        this.$t = i;
        this.l1 = tMARuntime;
        this.l0 = baseBundleModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JsWorker jsWorker, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = jsWorker;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JsWorker jsWorker, PreLaunchJsStatus preLaunchJsStatus, int i) {
        super(2);
        this.$t = i;
        this.l1 = jsWorker;
        this.l0 = preLaunchJsStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JsWorker jsWorker, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l1 = jsWorker;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JsWorker jsWorker, byte[] bArr, int i) {
        super(2);
        this.$t = i;
        this.l1 = jsWorker;
        this.l0 = bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(PreLaunchJsStatus preLaunchJsStatus, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = preLaunchJsStatus;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(PreLaunchJsStatus preLaunchJsStatus, JsWorker jsWorker, int i) {
        super(2);
        this.$t = i;
        this.l0 = preLaunchJsStatus;
        this.l1 = jsWorker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppLiveCastWrapper;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, Rect rect, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppLiveCastWrapper;
        this.l0 = rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = miniAppLiveCastWrapper;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, MiniAppLiveCastWrapper miniAppLiveCastWrapper2, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = miniAppLiveCastWrapper;
        this.l0 = miniAppLiveCastWrapper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(StopLossService.TriggerType triggerType, RouteServiceImpl routeServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = triggerType;
        this.l1 = routeServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(NestWebView nestWebView, MiniAppFileDao miniAppFileDao, int i) {
        super(2);
        this.$t = i;
        this.l1 = nestWebView;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(NestWebView nestWebView, WebJsFileResult webJsFileResult, int i) {
        super(2);
        this.$t = i;
        this.l1 = nestWebView;
        this.l0 = webJsFileResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(WebJsFileResult webJsFileResult, NestWebView nestWebView, int i) {
        super(2);
        this.$t = i;
        this.l0 = webJsFileResult;
        this.l1 = nestWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(VideoAdShareBusiness videoAdShareBusiness, MiniAppAdModel miniAppAdModel, int i) {
        super(2);
        this.$t = i;
        this.l1 = videoAdShareBusiness;
        this.l0 = miniAppAdModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(File file, PkgReader pkgReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = file;
        this.l1 = pkgReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(Object obj, C c, Function3<? super Flow, ? super R, ? super Accumulate<C>, Chain<N>> function3) {
        super(2);
        this.$t = function3;
        this.l1 = obj;
        this.l0 = c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(ArrayList arrayList, ArrayList<PkgFileData> arrayList2, Accumulate<Integer> accumulate) {
        super(2);
        this.$t = accumulate;
        this.l1 = arrayList;
        this.l0 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(EnumMap enumMap, EnumMap<Policy.ImgTask, Double> enumMap2, SecurityImageTaskManager securityImageTaskManager) {
        super(2);
        this.$t = securityImageTaskManager;
        this.l0 = enumMap;
        this.l1 = enumMap2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS587S0200000_11(java.util.LinkedHashMap r3, java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<kotlin.Pair<java.lang.String, byte[]>>> r4, com.minigame.merge.miniapp.jsbridge.TMGRuntime r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 177 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 2
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 2
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS587S0200000_11.<init>(java.util.LinkedHashMap, com.minigame.merge.miniapp.jsbridge.TMGRuntime, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(LinkedHashMap linkedHashMap, LinkedHashMap<String, ArrayList<Pair<String, byte[]>>> linkedHashMap2, LinkedHashMap<String, ArrayList<Pair<String, byte[]>>> linkedHashMap3) {
        super(2);
        this.$t = linkedHashMap3;
        this.l0 = linkedHashMap;
        this.l1 = linkedHashMap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(List list, List<String> list2, com.tt.miniapp.jsbridge.JscCoreService jscCoreService) {
        super(2);
        this.$t = jscCoreService;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(Map map, Map<String, Object> map2, UnityGameWebGLLauncher unityGameWebGLLauncher) {
        super(2);
        this.$t = unityGameWebGLLauncher;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(AtomicBoolean atomicBoolean, LiveReservationCardController liveReservationCardController, int i) {
        super(2);
        this.$t = i;
        this.l0 = atomicBoolean;
        this.l1 = liveReservationCardController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(Function0 function0, Function0<Unit> function02, Function0<Unit> function03) {
        super(2);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, CountDownLatch countDownLatch) {
        super(2);
        this.$t = countDownLatch;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JSONObject jSONObject, MGDataManager mGDataManager, int i) {
        super(2);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = mGDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JSONObject jSONObject, com.minigame.merge.miniapp.game.more.common.MGDataManager mGDataManager, int i) {
        super(2);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = mGDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(JSONObject jSONObject, UpdateFollowAwemeUserHandler updateFollowAwemeUserHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = updateFollowAwemeUserHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(int[] iArr, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = iArr;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(boolean[] zArr, UserInfoManager userInfoManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = zArr;
        this.l1 = userInfoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(boolean[] zArr, com.minigame.merge.miniapp.manager.UserInfoManager userInfoManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = zArr;
        this.l1 = userInfoManager;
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
            case BuildConfig.VERSION_CODE /* 121 */:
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Function1 function1, Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = function1;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, int[] iArr, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = iArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return MiniAppMetaLoader.requestNewMetaAndSave((Context) aLambdaS587S0200000_11.l0, (SchemaInfo) aLambdaS587S0200000_11.l1, TriggerType.async);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        MiniAppMetaInfo newMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        ((ScGamePkgSourceImpl) aLambdaS587S0200000_11.l1).reportMetaTimeline(newMetaInfo);
        ((MiniAppMetaInfo) aLambdaS587S0200000_11.l0).setAsyncUpdateMeta(newMetaInfo);
        return newMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig pluginConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(pluginConfig, "pluginConfig");
        ((ScGamePkgSourceImpl) aLambdaS587S0200000_11.l1).tryAddToAppConfig(pluginConfig);
        return TuplesKt.to((PluginFileDao) aLambdaS587S0200000_11.l0, pluginConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        ((UnityGameLaunchServiceImpl) aLambdaS587S0200000_11.l1).metaRequestHandler.onMetaReady((BdpAppContext) aLambdaS587S0200000_11.l0, it);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((UnityJsEngine) aLambdaS587S0200000_11.l1).loadWebGLBundlesScript((UnityJsModel) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return MiniAppSources.loadFileDaoAndCached((Application) aLambdaS587S0200000_11.l0, (SchemaInfo) aLambdaS587S0200000_11.l1, TriggerType.normal, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return MiniAppSources.loadFileDaoAndCached((Application) aLambdaS587S0200000_11.l0, (SchemaInfo) aLambdaS587S0200000_11.l1, TriggerType.normal, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).startLogicLaunch((SchemaInfo) aLambdaS587S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return StarkPipelineManager.INSTANCE.getLaunchPipeline(((UnityNativeAssertManager) aLambdaS587S0200000_11.l1).getFileDao(), (C472300IXh) aLambdaS587S0200000_11.l0, LiveAudienceAvatarConfig.DEFAULT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fd = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fd, "fd");
        return UnityGamePackageRefresher.INSTANCE.switchEngineType(fd, (Function0) aLambdaS587S0200000_11.l1, (Function0) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        StarkInitializer.INSTANCE.initWhenMetaReady((MiniAppFileDao) aLambdaS587S0200000_11.l0, (C472300IXh) aLambdaS587S0200000_11.l1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        return StarkPipelineManager.INSTANCE.getLaunchPipeline((MiniAppFileDao) aLambdaS587S0200000_11.l0, (C472300IXh) aLambdaS587S0200000_11.l1, "preload");
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        UnityGameWebGLLauncher unityGameWebGLLauncher = (UnityGameWebGLLauncher) aLambdaS587S0200000_11.l1;
        return unityGameWebGLLauncher.launchWebGL(unityGameWebGLLauncher.loadingView, (Map) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return MiniAppMetaLoader.requestNewMetaAndSave((Context) aLambdaS587S0200000_11.l0, (SchemaInfo) aLambdaS587S0200000_11.l1, TriggerType.async);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        UnisusServiceManager.serviceInstanceMap.put(UnisusSecurityService.class, new UnisusSecurityService((Context) aLambdaS587S0200000_11.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        MiniAppMetaInfo newMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        ((InteractPkgSourceImpl) aLambdaS587S0200000_11.l1).reportMetaTimeline(newMetaInfo);
        ((MiniAppMetaInfo) aLambdaS587S0200000_11.l0).setAsyncUpdateMeta(newMetaInfo);
        return newMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((C476420IfV) aLambdaS587S0200000_11.l1).requestTargetUser((HashMap) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow append = (Flow) obj;
        Intrinsics.checkNotNullParameter(append, "$this$append");
        return ((JscCoreService) aLambdaS587S0200000_11.l1).makeAppEnterForegroundData((SchemaInfo) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((JscCoreService) aLambdaS587S0200000_11.l1).appLaunchData((SchemaInfo) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((TMGRuntime) aLambdaS587S0200000_11.l0).prepareEnv(((JscCoreService) aLambdaS587S0200000_11.l1).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return super/*com.tt.miniapp.jsbridge.JsRuntime*/.prepareEnv((BdpAppContext) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        ((Ref.ObjectRef) aLambdaS587S0200000_11.l1).element = param.data;
        ((CountDownLatch) aLambdaS587S0200000_11.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((UserInfoRequester) aLambdaS587S0200000_11.l1).requestUserInfo((UserInfoParams) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return MiniAppMetaLoader.requestNewMetaAndSave((Context) aLambdaS587S0200000_11.l0, (SchemaInfo) aLambdaS587S0200000_11.l1, TriggerType.async);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime jsc = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        return JsRuntime.sendBufferDataToJsCore$default(jsc, (DataBuffer) aLambdaS587S0200000_11.l0, (Long) aLambdaS587S0200000_11.l1, null, 4, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th == null) {
            return DataBufferUtils.eventAndParamToByteArray("onAppEnterForeground", ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).makeAppEnterForegroundData((SchemaInfo) aLambdaS587S0200000_11.l0));
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).appLaunchData((SchemaInfo) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).sendOnAppRouteToIdeForAnnie((RouteData) aLambdaS587S0200000_11.l0);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).sendOnAppRouteToIdeForAnnie((RouteData) aLambdaS587S0200000_11.l0);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Throwable {
        Flow join = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (th == null) {
            return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).mJsc.sendJsonDataToJsCore("onWindowResize", (JSONObject) aLambdaS587S0200000_11.l0);
        }
        throw th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return super/*com.tt.miniapp.jsbridge.JsRuntime*/.prepareEnv((BdpAppContext) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((PreLaunchJsStatus) aLambdaS587S0200000_11.l1).setHandlePrefetchResult(((BdpAppContext) aLambdaS587S0200000_11.l0).getUniqueId());
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        final JsWorker jsWorker = (JsWorker) aLambdaS587S0200000_11.l1;
        final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS587S0200000_11.l0;
        return jsWorker.exeInJsc("onAppStrategyInit", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker$onAppStrategyInit$1$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) throws JSONException, ErrorCodeEvent {
                try {
                    JSONObject jSONObjectRuntimeEnv = V8Env.INSTANCE.runtimeEnv(bdpAppContext, null);
                    JSONObject jSONObjectOptJSONObject = jSONObjectRuntimeEnv.optJSONObject("appInfo");
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.put("uniqueId", bdpAppContext.getUniqueId());
                    }
                    JsWorker jsWorker2 = jsWorker;
                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        ByteBuffer serializedData = V8Serializer.serialize(byteBufferAlloc, jSONObjectRuntimeEnv);
                        if (jsWorker2.enableNativBridge) {
                            UniApp uniApp = jsWorker2.uniApp;
                            Intrinsics.checkNotNull(uniApp);
                            Intrinsics.checkNotNullExpressionValue(serializedData, "serializedData");
                            uniApp.sendToJSC("onAppStrategyInit", serializedData);
                        } else {
                            ctx.push("onAppStrategyInit");
                            ctx.pushSerialized(serializedData);
                            ctx.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
                        }
                    } finally {
                        BufferPool.release(byteBufferAlloc);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.jsw.JsWorker$onAppStrategyInit$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    throw new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CONFIG_EXECUTE_ERROR, "onAppStrategyInit error:", e, null);
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        final JsWorker jsWorker = (JsWorker) aLambdaS587S0200000_11.l1;
        final JSONObject jSONObject = (JSONObject) aLambdaS587S0200000_11.l0;
        return jsWorker.exeInJsc("onStrategyLifeCycle", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker$onStrategyLifeCycle$1$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) throws ErrorCodeEvent {
                try {
                    JsWorker jsWorker2 = jsWorker;
                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                    JSONObject jSONObject2 = jSONObject;
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        ByteBuffer serializedData = V8Serializer.serialize(byteBufferAlloc, jSONObject2);
                        if (jsWorker2.enableNativBridge) {
                            UniApp uniApp = jsWorker2.uniApp;
                            Intrinsics.checkNotNull(uniApp);
                            Intrinsics.checkNotNullExpressionValue(serializedData, "serializedData");
                            uniApp.sendToJSC("onStrategyLifeCycle", serializedData);
                        } else {
                            ctx.push("onStrategyLifeCycle");
                            ctx.pushSerialized(serializedData);
                            ctx.global().getObject("ttJSBridge").callMethod("subscribeHandler", 2);
                        }
                    } finally {
                        BufferPool.release(byteBufferAlloc);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.jsw.JsWorker$onStrategyLifeCycle$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    throw new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CONFIG_EXECUTE_ERROR, "onStrategyLifeCycle error:", e, null);
                }
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((JsWorker) aLambdaS587S0200000_11.l1).removePreLaunchJsStatus((PreLaunchJsStatus) aLambdaS587S0200000_11.l0);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).observerAppContextLifeCycle((BdpAppContext) aLambdaS587S0200000_11.l0);
        ((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).resumeScreencast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Rect rect = (Rect) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(rect, "rect");
        return ((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).startLiveCast((BdpAppContext) aLambdaS587S0200000_11.l0, rect);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        IndicatorsManager.INSTANCE.requestStabilityAuthorizeQuota((MiniAppContext) aLambdaS587S0200000_11.l0, (Bitmap) obj2, (IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return Chain.Companion.create().waitIfAbsent(((NestWebView) aLambdaS587S0200000_11.l1).getWebviewReadyResult((MiniAppFileDao) aLambdaS587S0200000_11.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        return ((NestWebView) aLambdaS587S0200000_11.l1).checkIndustryReadyResult((MiniAppFileDao) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        C477710Iha rule = (C477710Iha) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(rule, "rule");
        C477680IhX c477680IhX = RegulusManager.LIZ;
        return RegulusManager.LIZ((RegulusManager.Timing) aLambdaS587S0200000_11.l0, rule, (JsWorker) aLambdaS587S0200000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        UnisusServiceManager.serviceInstanceMap.put(UnisusSecurityService.class, new UnisusSecurityService((Context) aLambdaS587S0200000_11.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        AppConfig pluginConfig = (AppConfig) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(pluginConfig, "pluginConfig");
        ((AbsPkgSource) aLambdaS587S0200000_11.l1).tryAddToAppConfig(pluginConfig);
        return TuplesKt.to((PluginFileDao) aLambdaS587S0200000_11.l0, pluginConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return MiniAppMetaLoader.requestNewMetaAndSave((Context) aLambdaS587S0200000_11.l0, (SchemaInfo) aLambdaS587S0200000_11.l1, TriggerType.async);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        MiniAppMetaInfo newMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        ((MiniAppPkgSourcesImpl) aLambdaS587S0200000_11.l1).reportMetaTimeline(newMetaInfo);
        ((MiniAppMetaInfo) aLambdaS587S0200000_11.l0).setAsyncUpdateMeta(newMetaInfo);
        return newMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return MiniAppSources.loadFileDaoAndCached((Application) aLambdaS587S0200000_11.l0, (SchemaInfo) aLambdaS587S0200000_11.l1, TriggerType.normal, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        ((Ref.ObjectRef) aLambdaS587S0200000_11.l1).element = param.data;
        ((CountDownLatch) aLambdaS587S0200000_11.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((C479080Ijn) ((LiveMountApiHandler) aLambdaS587S0200000_11.l1).LIZLLL.getValue()).LIZIZ((C488380Iyn) aLambdaS587S0200000_11.l0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.0IiE] */
    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((Ref.ObjectRef) aLambdaS587S0200000_11.l1).element = new C478110IiE(obj2);
        ((CountDownLatch) aLambdaS587S0200000_11.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow append = (Flow) obj;
        Intrinsics.checkNotNullParameter(append, "$this$append");
        return DataBufferUtils.eventAndParamToByteArray("onAppEnterForeground", ((GameJsCoreService) aLambdaS587S0200000_11.l1).makeAppEnterForegroundData((SchemaInfo) aLambdaS587S0200000_11.l0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(InnerLiveCastIpcProvider innerLiveCastIpcProvider, ProducerProcessFrameReader producerProcessFrameReader, int i) {
        super(2);
        this.$t = i;
        this.l0 = innerLiveCastIpcProvider;
        this.l1 = producerProcessFrameReader;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Application application = ((InteractionGameLaunchScheduler) aLambdaS587S0200000_11.l1).getMApp().a;
        Intrinsics.checkNotNullExpressionValue(application, "mApp.applicationContext");
        return MiniAppMetaLoader.requestNewMetaAndSave(application, (SchemaInfo) aLambdaS587S0200000_11.l0, TriggerType.async);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((BdpAppContext) aLambdaS587S0200000_11.l0).getService(MpTimeLineReporterService.class);
        for (TLPoint tLPoint : ((TMPRuntime) aLambdaS587S0200000_11.l1).LIZLLL.getPoints()) {
            mpTimeLineReporterService.addPoint(tLPoint.name, tLPoint.timestamp, tLPoint.cpuTime, tLPoint.extra);
        }
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i("LaunchSchedulerServiceI", "start view launch");
        ((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).mCreateSonicViewTime = TimeMeter.newAndStart();
        ((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).startViewLaunch();
        return ((InteractViewService) aLambdaS587S0200000_11.l0).getSonicViewIdSafety();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        TMGRuntime tMGRuntime;
        Flow map = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        final UnityJsEngine unityJsEngine = (UnityJsEngine) aLambdaS587S0200000_11.l1;
        if (it instanceof TMGRuntime) {
            tMGRuntime = (TMGRuntime) it;
        } else {
            tMGRuntime = null;
        }
        unityJsEngine.jsRuntime = tMGRuntime;
        if (tMGRuntime != null) {
            final Function2 function2 = (Function2) aLambdaS587S0200000_11.l0;
            tMGRuntime.LJIIIZ(new InterfaceC472470IXy() { // from class: com.bytedance.minigame.common.engine.UnityJsEngine$registerServices$2$1
                @Override // X.InterfaceC472470IXy
                public void firstPaintCallback() {
                    GameEngineType engineType;
                    IMglGameEngineAbility iMglGameEngineAbility;
                    BdpLogger.i("UnityWebGlEngine", "engine first paint callback");
                    if (unityJsEngine.getUseEngineFirstFrameCallback()) {
                        Object[] objArr = new Object[1];
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("engine first frame callback curEngine is ");
                        TMGRuntime tMGRuntime2 = unityJsEngine.jsRuntime;
                        if (tMGRuntime2 != null && (iMglGameEngineAbility = tMGRuntime2.LJFF) != null) {
                            engineType = iMglGameEngineAbility.getEngineType();
                        } else {
                            engineType = null;
                        }
                        sb.append(engineType);
                        objArr[0] = StringBuilderCache.release(sb);
                        BdpLogger.i("UnityWebGlEngine", objArr);
                        unityJsEngine.loadingView.updateGameLoadProgress(WebGlGameLoadingState.LOAD_WASM_SUCCESS.getProgress());
                        function2.invoke(null, Boolean.TRUE);
                        if (DebugUtil.DEBUG) {
                            ToastManager.Companion.getGlobalInstance().showToast(unityJsEngine.appContext.getApplicationContext(), "【使用引擎首帧】");
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        BaseOperateResult result = (BaseOperateResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!((AbsShowFavoriteGuideApiHandler.ParamParser) aLambdaS587S0200000_11.l0).type.equals("customize")) {
            if (result.isSuccess()) {
                ((ShowFavoriteGuideApiHandler) aLambdaS587S0200000_11.l1).callbackOk();
            } else {
                ShowFavoriteGuideApiHandler showFavoriteGuideApiHandler = (ShowFavoriteGuideApiHandler) aLambdaS587S0200000_11.l1;
                showFavoriteGuideApiHandler.callbackData(showFavoriteGuideApiHandler.buildCommonError(result));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return fileDao.loadAppConfig("").map(new ALambdaS331S0300000_11((CreateLoadSubPkgTaskHandlerSync) aLambdaS587S0200000_11.l1, (AbsCreateLoadSubPackageTaskSyncApiHandler.ParamParser) aLambdaS587S0200000_11.l0, fileDao, 101));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "config env end then initUnityPlayerEnv");
        UnityNativeGameAbility unityNativeGameAbility = (UnityNativeGameAbility) aLambdaS587S0200000_11.l1;
        StarkLocations starkLocations = (StarkLocations) aLambdaS587S0200000_11.l0;
        Intrinsics.checkNotNull(starkLocations);
        unityNativeGameAbility.initUnityPlayerEnv(starkLocations);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i(UnityNativeAssertManager.TAG, "native launch");
        UnityNativeGameAbility unityNativeGameAbility = ((UnityNativeAssertManager) aLambdaS587S0200000_11.l1).unityNativeGameAbility;
        if (unityNativeGameAbility != null) {
            unityNativeGameAbility.configJsEnv$unity_basic_release((StarkLocations) aLambdaS587S0200000_11.l0);
        }
        C489900J2z.LIZ().LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        boolean z;
        Flow join = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        UnityGameWebGLLauncher unityGameWebGLLauncher = (UnityGameWebGLLauncher) aLambdaS587S0200000_11.l1;
        Map<String, Object> map = (Map) aLambdaS587S0200000_11.l0;
        if (unityGameWebGLLauncher.gameEngineInfo.LIZIZ == GameEngine.UnityWebGL) {
            z = true;
        } else {
            z = false;
        }
        return unityGameWebGLLauncher.openAfterDownload(map, zBooleanValue, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        TMGRuntime tMGRuntime = ((UnityGameWebGLPrePackageLoadLauncher) aLambdaS587S0200000_11.l1).jsRuntime;
        final ArrayList arrayList = (ArrayList) aLambdaS587S0200000_11.l0;
        return tMGRuntime.exeInJsc("get unity webgl bundle infos from jsc", new JsEngine.ScopeCallback() { // from class: com.bytedance.minigame.webglgame.launch.UnityGameWebGLPrePackageLoadLauncher$launchWebGL$4$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                jsScopedContext.global().callMethod("__tt_get_preload_unity_webgl_bundle_infos__", 0);
                JsObject jsObjectPopObject = jsScopedContext.popObject();
                int iArrayGetLength = jsObjectPopObject.arrayGetLength();
                for (int i = 0; i < iArrayGetLength; i++) {
                    arrayList.add(jsObjectPopObject.getString(i));
                }
            }
        }).certain(AFLambdaS473S0000000_11.get$arr$(10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i(((UnityGameWebGlRealLauncher) aLambdaS587S0200000_11.l1).tag, "launchWebGL");
        UnityGameWebGlRealLauncher unityGameWebGlRealLauncher = (UnityGameWebGlRealLauncher) aLambdaS587S0200000_11.l1;
        UnityGameWebGLLauncher.StarkWebGLLauncherListener starkWebGLLauncherListener = unityGameWebGlRealLauncher.launchListener;
        if (starkWebGLLauncherListener != null) {
            starkWebGLLauncherListener.launchGame(unityGameWebGlRealLauncher.getWebGLModel(), (Map) aLambdaS587S0200000_11.l0);
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        JsRuntime jsRuntime = (JsRuntime) aLambdaS587S0200000_11.l1;
        String string = ((File) ((Ref.ObjectRef) aLambdaS587S0200000_11.l0).element).toURI().toString();
        Intrinsics.checkNotNullExpressionValue(string, "file.toURI().toString()");
        return jsRuntime.exeJsFileIfNot(string, null, false, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e(((MiniAppAppRouterServiceImpl) aLambdaS587S0200000_11.l1).getTAG(), it);
        ((ExtendOperateListener) aLambdaS587S0200000_11.l0).onCompleted(ExtendOperateResult.Companion.createInternalError("request meta failed"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter((Unit) obj2, "<anonymous parameter 0>");
        AbsFansGroupRequester.CheckGroupInfoParams checkGroupInfoParams = new AbsFansGroupRequester.CheckGroupInfoParams();
        checkGroupInfoParams.mp_id = ((FansGroupServiceImpl) aLambdaS587S0200000_11.l1).getAppContext().getAppInfo().getAppId();
        checkGroupInfoParams.open_id = ((Bundle) aLambdaS587S0200000_11.l0).getString("openid", "");
        checkGroupInfoParams.code = ((Bundle) aLambdaS587S0200000_11.l0).getString("code", "");
        return checkGroupInfoParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        JscCoreService jscCoreService = (JscCoreService) aLambdaS587S0200000_11.l1;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 3");
        return ((JscCoreService) aLambdaS587S0200000_11.l1).appLaunchData((SchemaInfo) aLambdaS587S0200000_11.l0).map(new ALambdaS948S0100000_11((JscCoreService) aLambdaS587S0200000_11.l1, 382));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Intrinsics.checkNotNullParameter(it, "it");
        String tag = ((JscCoreService) aLambdaS587S0200000_11.l1).getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unity----- bind gameEngine start -->");
        sb.append(it);
        BdpLogger.i(tag, StringBuilderCache.release(sb));
        return (Chain) ((Function0) aLambdaS587S0200000_11.l0).invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        BdpLogger.d(((JscCoreService) aLambdaS587S0200000_11.l1).getTAG(), "unity---- webgl-bundle.js start");
        return (Chain) ((Function0) aLambdaS587S0200000_11.l0).invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        BdpLogger.d(((JscCoreService) aLambdaS587S0200000_11.l1).getTAG(), "unity--- game.js start");
        ((com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class)).setLoadState("cp_js_loading");
        return (Chain) ((Function0) aLambdaS587S0200000_11.l0).invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        final MetaInfo metaInfo = ((JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null && metaInfo.isMixEngine) {
            TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS587S0200000_11.l0;
            final JscCoreService jscCoreService = (JscCoreService) aLambdaS587S0200000_11.l1;
            Chain<Throwable> chainExeInJsc = tMGRuntime.exeInJsc("registerScConfig", new JsEngine.ScopeCallback() { // from class: X.0IWQ
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext it) {
                    IUnityMixService iUnityMixService = (IUnityMixService) jscCoreService.getAppContext().getService(IUnityMixService.class);
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    iUnityMixService.registerNativeSCConfig(it, metaInfo);
                }
            });
            if (chainExeInJsc != null) {
                return chainExeInJsc;
            }
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        TMGRuntime it = (TMGRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(((JscCoreService) aLambdaS587S0200000_11.l1).getTAG(), "mgl--- setupEngine waitBindSurface ready");
        return ((TMGRuntime) aLambdaS587S0200000_11.l0).LJIIJJI().certain(new ALambdaS632S0200000_11((JscCoreService) aLambdaS587S0200000_11.l1, (TMGRuntime) aLambdaS587S0200000_11.l0, 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((BdpAppContext) aLambdaS587S0200000_11.l0).getService(MpTimeLineReporterService.class);
        for (TLPoint tLPoint : ((TMGRuntime) aLambdaS587S0200000_11.l1).LJIJJLI.getPoints()) {
            mpTimeLineReporterService.addPoint(tLPoint.name, tLPoint.timestamp, tLPoint.cpuTime, tLPoint.extra);
        }
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((BdpAppContext) aLambdaS587S0200000_11.l0).getService(MpTimeLineReporterService.class);
        for (TLPoint tLPoint : ((TMGRuntime) aLambdaS587S0200000_11.l1).LJIJJLI.getPoints()) {
            mpTimeLineReporterService.addPoint(tLPoint.name, tLPoint.timestamp, tLPoint.cpuTime, tLPoint.extra);
        }
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        TMGRuntime jsc = (TMGRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        Application context = (Application) aLambdaS587S0200000_11.l0;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return iBdpScGameService.preloadWebglBundle(context, (MiniAppFileDao) aLambdaS587S0200000_11.l1, jsc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        C484670Iso c484670Iso = ((MiniGameLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ;
        boolean z = fileDao.metaInfo.isScGame;
        c484670Iso.f = z;
        if (z) {
            return ((UnityGameLaunchService) c484670Iso.getService(UnityGameLaunchService.class)).startLaunch(((MiniGameLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ, (LaunchData) aLambdaS587S0200000_11.l0);
        }
        return Chain.Companion.simple(fileDao);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Lazy lazy = InteractBlankDetector.LIZ;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS587S0200000_11.l0;
        InteractGameView interactGameView = (InteractGameView) aLambdaS587S0200000_11.l1;
        return Chain.Companion.create().join(new ALambdaS948S0100000_11(interactGameView, 72)).join(new ALambdaS587S0200000_11(interactGameView, bdpAppContext, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        boolean z = true;
        if (((boolean[]) aLambdaS587S0200000_11.l0).length != 0) {
            C0JJ3 hostClientUserInfo = ((com.minigame.merge.miniapp.manager.UserInfoManager) aLambdaS587S0200000_11.l1).getHostClientUserInfo();
            boolean[] zArr = (boolean[]) aLambdaS587S0200000_11.l0;
            if (!hostClientUserInfo.LJFF || TextUtils.isEmpty(hostClientUserInfo.LJI)) {
                z = false;
            }
            zArr[0] = z;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        ShareMessageModel shareMessageModel = (ShareMessageModel) param.data;
        if (shareMessageModel == null) {
            return new NetResult(null, param.headers, param.errInfo);
        }
        com.minigame.merge.option.share.ShareInfoModel.updateShareInfo(((AbsShareRequest) ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS587S0200000_11.l1)).appContext, (com.minigame.merge.option.share.ShareInfoModel) aLambdaS587S0200000_11.l0, shareMessageModel.data);
        return new NetResult((com.minigame.merge.option.share.ShareInfoModel) aLambdaS587S0200000_11.l0, param.headers, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        BdpLogger.i("InteractionMetaController", "#requestGameMeta (3. onRemoteDebugFinish)");
        InteractionMetaController.INSTANCE.preMakeInteractiveUrl((SchemaInfo) aLambdaS587S0200000_11.l0, fileDao.metaInfo);
        ((IInteractionGameAppInfoRequestListener) aLambdaS587S0200000_11.l1).requestAppInfoSuccess(fileDao.metaInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e(((com.tt.miniapp.business.route.MiniAppAppRouterServiceImpl) aLambdaS587S0200000_11.l1).getTAG(), it);
        ((ExtendOperateListener) aLambdaS587S0200000_11.l0).onCompleted(ExtendOperateResult.Companion.createInternalError("request meta failed"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((JsRuntimeService) aLambdaS587S0200000_11.l1).sendJsonDataToJsCore(((ApiInvokeInfo) aLambdaS587S0200000_11.l0).getApiName(), ((ApiInvokeInfo) aLambdaS587S0200000_11.l0).getJsonParams().toJson());
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "#startLoadAppLaunch 3");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).appLaunchData((SchemaInfo) aLambdaS587S0200000_11.l0).map(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, 542));
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.sendBufferDataToJsCore((DataBuffer) aLambdaS587S0200000_11.l0, 1L, new ALambdaS842S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, 565));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        boolean z;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS587S0200000_11.l1;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS587S0200000_11.l0;
        appLaunchScheduler.getClass();
        if (DebugUtil.isLocalTest() && schemaInfo.getLynxSchemaForTest() != null) {
            z = true;
        } else {
            z = false;
        }
        Chain<MiniAppFileDao> chainLoadMiniAppFileDao = ((AbsPkgSource) appLaunchScheduler.LIZ.getService(AbsPkgSource.class)).loadMiniAppFileDao();
        chainLoadMiniAppFileDao.trace("ensureAnniePageRouteParams");
        return chainLoadMiniAppFileDao.map(new ALambdaS101S0210000_11(schemaInfo, appLaunchScheduler, z, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        return ((AbsPkgSource) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(AbsPkgSource.class)).loadPageDependAllAppService(((RouteData) aLambdaS587S0200000_11.l0).pageUrl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Chain<Object> chainCreate = Chain.Companion.create();
        final List list = (List) aLambdaS587S0200000_11.l0;
        return chainCreate.asList(new Function2<Flow, Object, List<? extends String>>() { // from class: com.tt.miniapp.jsbridge.JscCoreService$sendOnAppRoute$7$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, Object obj3) {
                Flow asList = flow;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                List<String> appServiceList = list;
                Intrinsics.checkNotNullExpressionValue(appServiceList, "appServiceList");
                return appServiceList;
            }
        }).eachJoin(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, 559));
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (((BaseBundleModel) aLambdaS587S0200000_11.l0) != null) {
            if (!((MiniAppJsRuntimeService) aLambdaS587S0200000_11.l1).getHasInit()) {
                throw new Event("must call initJsRuntime first");
            }
            throw new Event("appContext is destroyed");
        }
        throw new Event("must call bindBaseBundle first");
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        final TMARuntime tMARuntime = (TMARuntime) aLambdaS587S0200000_11.l1;
        final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS587S0200000_11.l0;
        return tMARuntime.exeInJsc("onIndustrySDKReady", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.TMARuntime$industrySdkReady$2$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext ctx) {
                TMARuntime tMARuntime2 = tMARuntime;
                Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                tMARuntime2.sendToJSC(ctx, "onIndustrySDKReady", V8Env.INSTANCE.runtimeEnv(bdpAppContext, tMARuntime));
            }
        }).certain(AFLambdaS473S0000000_11.get$arr$(29));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((BdpAppContext) aLambdaS587S0200000_11.l0).getService(MpTimeLineReporterService.class);
        for (TLPoint tLPoint : ((TMARuntime) aLambdaS587S0200000_11.l1).tlPointCache.getPoints()) {
            mpTimeLineReporterService.addPoint(tLPoint.name, tLPoint.timestamp, tLPoint.cpuTime, tLPoint.extra);
        }
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        final JsWorker jsWorker = (JsWorker) aLambdaS587S0200000_11.l1;
        final byte[] bArr = (byte[]) aLambdaS587S0200000_11.l0;
        return jsWorker.exeInJsc("inject regulus js", new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker$injectRegulusJs$1$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                try {
                    jsScopedContext.eval(bArr, (String) null);
                    jsScopedContext.pop();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.jsw.JsWorker$injectRegulusJs$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    jsWorker.logError("JsWorker", "#injectRegulusJs (inject regulus js error)", th);
                    throw th;
                }
            }
        }).map(AFLambdaS424S0000000_11.get$arr$(204));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        TMARuntime tMARuntime;
        Flow map = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof TMARuntime) || (tMARuntime = (TMARuntime) it) == null) {
            return null;
        }
        tMARuntime.handleWorkerPrefetch(((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LJFF, ((C0IXY) aLambdaS587S0200000_11.l0).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((PreLaunchJsStatus) aLambdaS587S0200000_11.l0).resetHandlePrefetch();
        BdpPool.execute(new ALambdaS842S0100000_11((JsWorker) aLambdaS587S0200000_11.l1, 567));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i("live_cast_importance_key", "MiniAppLiveCaster start requestLiveBizStartCast");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1;
        LiveBizActionHandler liveBizActionHandler = miniAppLiveCastWrapper.actionHandler;
        String str = miniAppLiveCastWrapper.appId;
        Rect rect = (Rect) aLambdaS587S0200000_11.l0;
        liveBizActionHandler.requestLiveBizStartCast(str, rect.right - rect.left, rect.bottom - rect.top, null, new LiveBizActionHandler.LiveCastResultCallback<Surface>() { // from class: com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$prepareLiveBiz$1$1
            @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler.LiveCastResultCallback
            public void onError(Throwable tr) {
                Intrinsics.checkNotNullParameter(tr, "tr");
                BdpLogger.e("live_cast_importance_key", "startScreencast liveCore surface fail", tr);
                puppetValueSuspendChain.error(tr);
            }

            @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler.LiveCastResultCallback
            public void onSucceed(Surface surface) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiniAppLiveCaster requestLiveBizStartCast success surface:");
                sb.append(surface);
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
                puppetValueSuspendChain.resume(surface);
            }
        });
        return (Surface) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Surface surface = (Surface) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        IFrameReader frameReader = ((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).liveCaster.getFrameReader();
        if (frameReader instanceof CustomerProcessFrameReader) {
            LiveCastController.setLiveCoreSurface(((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).appId, surface, (CustomerProcessFrameReader) frameReader);
        }
        return ((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).liveCaster.prepareLiveCaster((Activity) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((InnerLiveCastIpcProvider) aLambdaS587S0200000_11.l0).stop(((ProducerProcessFrameReader) aLambdaS587S0200000_11.l1).getAppId(), new IpcBaseCallback<String>() { // from class: com.tt.miniapp.livecast.core.reader.ProducerProcessFrameReader$stop$1$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop hostReader statusCode:");
                sb.append(i);
                sb.append(" message:");
                sb.append(str);
                BdpLogger.i("ProducerProcessFrameReader", StringBuilderCache.release(sb));
                puppetValueSuspendChain.resume(null);
            }
        });
        return (Throwable) puppetValueSuspendChain.suspend(300L, TimeUnit.MILLISECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (Build.VERSION.SDK_INT >= 26) {
            return IndicatorsManager.INSTANCE.currentPageScreenShotFilePath((MiniAppContext) aLambdaS587S0200000_11.l0, ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getType());
        }
        BdpLogger.i("IndicatorsManager", "not meeting the screenshot criteria");
        throw new Event("not meeting the screenshot criteria");
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        if (Build.VERSION.SDK_INT >= 26) {
            return IndicatorsManager.INSTANCE.currentPageScreenShotFilePath((MiniAppContext) aLambdaS587S0200000_11.l0, ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getType());
        }
        BdpLogger.i("IndicatorsManager", "not meeting the screenshot criteria");
        throw new Event("not meeting the screenshot criteria");
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (TextUtils.equals(((MiniAppViewService) ((MiniAppContext) aLambdaS587S0200000_11.l0).getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath(), ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getPagePath())) {
            return bitmap;
        }
        throw new Event("The user has exited the exception page ");
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String jsString = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsString, "jsString");
        ((WebJsFileResult) aLambdaS587S0200000_11.l0).fileLoadedTimeMillis = System.currentTimeMillis();
        ((NestWebView) aLambdaS587S0200000_11.l1).addNewJsFile("industrySdk/webview.js");
        final NestWebView nestWebView = (NestWebView) aLambdaS587S0200000_11.l1;
        return nestWebView.evalJavascript("industrySdk webview.js", jsString, new ValueCallback() { // from class: com.tt.miniapp.view.webcore.NestWebView$triggerIndustryReady$2$2$1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str) {
                NestWebView nestWebView2 = nestWebView;
                String str2 = nestWebView2.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("triggerIndustryReady callback result:");
                sb.append(str);
                nestWebView2.logInfo(str2, StringBuilderCache.release(sb));
            }
        }).map(new ALambdaS948S0100000_11((WebJsFileResult) aLambdaS587S0200000_11.l0, 655));
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (zBooleanValue) {
            return ((NestWebView) aLambdaS587S0200000_11.l1).triggerIndustryReady().map(new ALambdaS587S0200000_11((NestWebView) aLambdaS587S0200000_11.l1, (MiniAppFileDao) aLambdaS587S0200000_11.l0, 264));
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObject = (JSONObject) aLambdaS587S0200000_11.l0;
        jSONObject.putOpt("uid", (String) obj);
        jSONObject.putOpt("secUid", (String) obj2);
        BdpPool.postMain(new ALambdaS536S0200000_11((JSONObject) aLambdaS587S0200000_11.l0, (UpdateFollowAwemeUserHandler) aLambdaS587S0200000_11.l1, 151));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        MiniAppAdModel showModelParams = (MiniAppAdModel) obj;
        AdCallback showCallbackParams = (AdCallback) obj2;
        Intrinsics.checkNotNullParameter(showModelParams, "showModelParams");
        Intrinsics.checkNotNullParameter(showCallbackParams, "showCallbackParams");
        final VideoAdShareBusiness videoAdShareBusiness = (VideoAdShareBusiness) aLambdaS587S0200000_11.l1;
        final MiniAppAdModel miniAppAdModel = (MiniAppAdModel) aLambdaS587S0200000_11.l0;
        return Boolean.valueOf(videoAdShareBusiness.share(new VideoAdShareBusiness.ShareCallback() { // from class: com.tt.miniapphost.ad.video.handler.VideoAdShareBusiness$1$1
            @Override // com.tt.miniapphost.ad.video.handler.VideoAdShareBusiness.ShareCallback
            public void onCancel() {
                BdpLogger.i("VideoAdShareBusiness", "onVideoAdStateChange: error, share, onCancel");
                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put("count", 0);
                jsonBuilder.put("mode", "share");
                miniAppAdModel2.onAdStateChanged("close", jsonBuilder.build());
                videoAdShareBusiness.reportMpNoAdShareResult("cancel", null);
            }

            @Override // com.tt.miniapphost.ad.video.handler.VideoAdShareBusiness.ShareCallback
            public void onSuccess() {
                BdpLogger.i("VideoAdShareBusiness", "onVideoAdStateChange: error, share, onSuccess");
                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put("count", 1);
                jsonBuilder.put("mode", "share");
                miniAppAdModel2.onAdStateChanged("close", jsonBuilder.build());
                videoAdShareBusiness.reportMpNoAdShareResult("success", null);
            }

            @Override // com.tt.miniapphost.ad.video.handler.VideoAdShareBusiness.ShareCallback
            public void onError(int i, String msg, int i2, String errorType) throws JSONException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                BdpLogger.w("VideoAdShareBusiness", "onVideoAdStateChange: error, share, onError", Integer.valueOf(i), msg, Integer.valueOf(i2), errorType);
                miniAppAdModel.onAdError(i, msg, i2, errorType, "share");
                videoAdShareBusiness.reportMpNoAdShareResult("fail", msg);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        AbstractC475370Ido task = (AbstractC475370Ido) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(task, "task");
        Application applicationContext = ((MiniAppContext) aLambdaS587S0200000_11.l0).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
        T t2 = ((Ref.ObjectRef) aLambdaS587S0200000_11.l1).element;
        Intrinsics.checkNotNull(t2);
        return task.LIZ(applicationContext, (Bitmap) t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) ((BdpAppContext) aLambdaS587S0200000_11.l0).getService(MpTimeLineReporterService.class);
        for (TLPoint tLPoint : ((TMIRuntime) aLambdaS587S0200000_11.l1).tlPointCache.getPoints()) {
            mpTimeLineReporterService.addPoint(tLPoint.name, tLPoint.timestamp, tLPoint.cpuTime, tLPoint.extra);
        }
        return event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        C471770IVg[] c471770IVgArr = {new C471770IVg(true, "webview.js"), new C471770IVg(false, "page-frame.js")};
        MiniAppSources miniAppSources = MiniAppSources.INSTANCE;
        String str = ((PluginManager.PluginEntry) aLambdaS587S0200000_11.l1).id;
        PluginContext pluginContextLJIIIZ = ((MiniAppFileDao) aLambdaS587S0200000_11.l0).metaInfo.LJIIIZ();
        miniAppSources.getClass();
        return MiniAppSources.LJ(str, pluginContextLJIIIZ, c471770IVgArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(it, "it");
        return ((MiniAppPkgSourcesImpl) aLambdaS587S0200000_11.l1).loadXPluginServicePath(((MiniAppFileDao) aLambdaS587S0200000_11.l0).metaInfo.LJIIIZ(), it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        String xPluginId = (String) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        return ((MiniAppPkgSourcesImpl) aLambdaS587S0200000_11.l1).loadXPluginServicePath(((MiniAppFileDao) aLambdaS587S0200000_11.l0).metaInfo.LJIIIZ(), xPluginId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow nullJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(nullJoin, "$this$nullJoin");
        Application context = (Application) aLambdaS587S0200000_11.l1;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        MiniAppMetaRequester miniAppMetaRequester = new MiniAppMetaRequester(context, TriggerType.jump_batch);
        String string = ((JSONArray) aLambdaS587S0200000_11.l0).toString();
        Intrinsics.checkNotNullExpressionValue(string, "appIdsArr.toString()");
        return miniAppMetaRequester.requestMiniAppBatchMeta(new BatchMetaParams("current", string)).certain((AppConfig$loadNaviAppsMetaTask$5$1) new Function3<Flow, List<? extends MiniAppMetaInfo>, Throwable, Map<String, MiniAppMetaInfo>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.config.AppConfig$loadNaviAppsMetaTask$5$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Map<String, MiniAppMetaInfo> invoke(Flow flow, List<? extends MiniAppMetaInfo> list, Throwable th) {
                Flow certain = flow;
                List<? extends MiniAppMetaInfo> list2 = list;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (list2 != null) {
                    HashMap map = new HashMap();
                    for (MetaInfo metaInfo : list2) {
                        map.put(metaInfo.appId, metaInfo);
                    }
                    return map;
                }
                BdpLogger.e("AppConfig", "requestBatchAppInfoFail：", th2);
                return Collections.emptyMap();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.origin == null && ((Number) ((Accumulate) aLambdaS587S0200000_11.l0).acc).intValue() < ((List) aLambdaS587S0200000_11.l1).size()) {
            ((Accumulate) aLambdaS587S0200000_11.l0).fold();
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        PluginMetaInfo meta = (PluginMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Chain<Object> chainCreate = Chain.Companion.create();
        Object obj3 = PluginSources.LIZIZ;
        chainCreate.lock(obj3);
        Chain<N> chainJoin = chainCreate.join(new ALambdaS331S0300000_11((Context) aLambdaS587S0200000_11.l0, meta, (InterfaceC471810IVk) aLambdaS587S0200000_11.l1, 17));
        chainJoin.unlock(obj3);
        return chainJoin;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [C, com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager$State] */
    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ((Accumulate) aLambdaS587S0200000_11.l0).acc = ((TTWebViewIpcProvider) aLambdaS587S0200000_11.l1).getLoadState();
        ((Accumulate) aLambdaS587S0200000_11.l0).fold();
        return new C0IXI(100, "", 0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        InteractIndependentStartUseCase interactIndependentStartUseCase = (InteractIndependentStartUseCase) aLambdaS587S0200000_11.l1;
        C480700ImP c480700ImP = (C480700ImP) aLambdaS587S0200000_11.l0;
        if (c480700ImP == null) {
            interactIndependentStartUseCase.getClass();
        } else {
            Iterator it = ((ArrayList) interactIndependentStartUseCase.g).iterator();
            while (it.hasNext()) {
                ((InterfaceC480660ImL) it.next()).LIZ(c480700ImP);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        boolean z = true;
        if (((boolean[]) aLambdaS587S0200000_11.l0).length != 0) {
            UserInfoManagerFlavor.UserInfo hostClientUserInfo = ((UserInfoManager) aLambdaS587S0200000_11.l1).getHostClientUserInfo();
            boolean[] zArr = (boolean[]) aLambdaS587S0200000_11.l0;
            if (!hostClientUserInfo.isLogin || TextUtils.isEmpty(hostClientUserInfo.userId)) {
                z = false;
            }
            zArr[0] = z;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        GameJsCoreService gameJsCoreService = (GameJsCoreService) aLambdaS587S0200000_11.l1;
        gameJsCoreService.mJsc.logInfo(gameJsCoreService.getTAG(), "#startLoadAppLaunch 3");
        return ((GameJsCoreService) aLambdaS587S0200000_11.l1).appLaunchData((SchemaInfo) aLambdaS587S0200000_11.l0).map(new ALambdaS948S0100000_11((GameJsCoreService) aLambdaS587S0200000_11.l1, 27));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        DetectionCallback detectionCallback = (DetectionCallback) aLambdaS587S0200000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Canceled (service status: ");
        sb.append(((SensitiveServiceImpl) aLambdaS587S0200000_11.l1).h);
        sb.append(')');
        detectionCallback.onFail(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        DetectionCallback detectionCallback = (DetectionCallback) aLambdaS587S0200000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Canceled (service status: ");
        sb.append(((SensitiveServiceImpl) aLambdaS587S0200000_11.l1).h);
        sb.append(')');
        detectionCallback.onFail(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC475130IdQ interfaceC475130IdQ = (InterfaceC475130IdQ) aLambdaS587S0200000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Canceled (service status: ");
        sb.append(((SensitiveServiceImpl) aLambdaS587S0200000_11.l1).h);
        sb.append(')');
        interfaceC475130IdQ.LIZ(null, StringBuilderCache.release(sb), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow catchCancel = (Flow) obj;
        CancelEvent it = (CancelEvent) obj2;
        Intrinsics.checkNotNullParameter(catchCancel, "$this$catchCancel");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC475130IdQ interfaceC475130IdQ = (InterfaceC475130IdQ) aLambdaS587S0200000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Canceled (service status: ");
        sb.append(((SensitiveServiceImpl) aLambdaS587S0200000_11.l1).h);
        sb.append(')');
        interfaceC475130IdQ.LIZ(null, StringBuilderCache.release(sb), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.sendBufferDataToJsCore((DataBuffer) aLambdaS587S0200000_11.l0, 1L, new ALambdaS842S0100000_11((GameJsCoreService) aLambdaS587S0200000_11.l1, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult input = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.data == 0) {
            BdpAppContext bdpAppContext = ((ShareRequester) aLambdaS587S0200000_11.l1).LIZ;
            ShareInfoModel shareInfoModel = (ShareInfoModel) aLambdaS587S0200000_11.l0;
            C484580Isf.LIZ(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, ShareErr.UPLOAD_USER_INFO, input.errInfo.netMsg);
        }
        return new NetResult(input.data, input.headers, input.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpAppContext bdpAppContext = ((ShareRequester) aLambdaS587S0200000_11.l1).LIZ;
        ShareInfoModel shareInfoModel = (ShareInfoModel) aLambdaS587S0200000_11.l0;
        C484580Isf.LIZ(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, ShareErr.UPLOAD_USER_INFO, "throwable");
        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.fatalError;
        return new NetResult(null, null, new ErrorInfo(errorCode.code, errorCode.msg));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C478070IiA c478070IiA = (C478070IiA) aLambdaS587S0200000_11.l0;
        AbstractC478080IiB abstractC478080IiB = (AbstractC478080IiB) aLambdaS587S0200000_11.l1;
        HostAppUserInfo hostAppUserInfo = ((HostInfoService) abstractC478080IiB.LIZ.getService(HostInfoService.class)).getHostAppUserInfo();
        c478070IiA.LIZ.LIZJ = abstractC478080IiB.getPlatformSessionParam();
        c478070IiA.LIZ.LJIIIIZZ = hostAppUserInfo.getUserId();
        c478070IiA.LIZ.LJIIIZ = hostAppUserInfo.getSecUserId();
        return c478070IiA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Accumulate accumulate = (Accumulate) aLambdaS587S0200000_11.l0;
        if (accumulate.LIZ) {
            accumulate.LIZ = false;
            T t2 = ((Ref.ObjectRef) aLambdaS587S0200000_11.l1).element;
            Intrinsics.checkNotNull(t2);
            map.LIZIZ((Chain) t2);
        }
        return obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS587S0200000_11(InterfaceC475130IdQ interfaceC475130IdQ, InterfaceC475130IdQ<C477860Ihp> interfaceC475130IdQ2, SensitiveServiceImpl sensitiveServiceImpl) {
        super(2);
        this.$t = sensitiveServiceImpl;
        this.l0 = interfaceC475130IdQ;
        this.l1 = interfaceC475130IdQ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        ErrorCode.META meta;
        Flow join = (Flow) obj;
        MiniAppFileDao fd = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(fd, "fd");
        BdpLogger.i("ScMetaChecker", "onCheckMetaValid");
        if (fd.metaInfo.state() == 2) {
            meta = ErrorCode.META.OFFLINE;
        } else {
            int iVersionState = fd.metaInfo.versionState();
            if (iVersionState != 0) {
                if (iVersionState != 1) {
                    if (iVersionState != 2) {
                        if (iVersionState != 4) {
                            if (iVersionState != 5) {
                                if (iVersionState != 6) {
                                    meta = ErrorCode.META.META_VERSION_STATE_UNKNOWN;
                                } else {
                                    meta = ErrorCode.META.FORCE_FALLBACK_TO_NOT_ONLINE;
                                }
                            } else {
                                meta = ErrorCode.META.NOT_ONLINE;
                            }
                        } else {
                            meta = ErrorCode.META.QRCODE_EXPIRED;
                        }
                    } else {
                        meta = ErrorCode.META.HOST_MISMATCH;
                    }
                } else {
                    meta = ErrorCode.META.PERMISSION_DENY;
                }
            }
            return Chain.Companion.simple(fd);
        }
        if (meta != null) {
            UnityGameLaunchServiceImpl unityGameLaunchServiceImpl = (UnityGameLaunchServiceImpl) aLambdaS587S0200000_11.l1;
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS587S0200000_11.l0;
            BdpLogger.e("LaunchScheduler", "meta invalid", meta);
            unityGameLaunchServiceImpl.metaRequestHandler.onMetaInvalid(bdpAppContext, meta);
            String desc = meta.getDesc();
            Intrinsics.checkNotNullExpressionValue(desc, "it.desc");
            throw new ErrorCodeEvent(meta, desc, null, null);
        }
        return Chain.Companion.simple(fd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        MiniAppFileDao filedao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        Intrinsics.checkNotNullParameter(filedao, "filedao");
        return Chain.Companion.simple(filedao).asMulti().appendJoin(new ALambdaS587S0200000_11(filedao, (BdpAppContext) aLambdaS587S0200000_11.l0, 109)).appendJoin(new ALambdaS331S0300000_11((UnityGameLaunchServiceImpl) aLambdaS587S0200000_11.l1, (BdpAppContext) aLambdaS587S0200000_11.l0, filedao, 93)).combine(AFLambdaS424S0000000_11.get$arr$(101)).map(new ALambdaS948S0100000_11(filedao, 237));
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow append = (Flow) obj;
        Intrinsics.checkNotNullParameter(append, "$this$append");
        MiniGameStartUpManager miniGameStartUpManager = MiniGameStartUpManager.INSTANCE;
        if (miniGameStartUpManager.needToTransferUserDir((Context) aLambdaS587S0200000_11.l0, ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId())) {
            boolean zLIZIZ = MiniGameUserDirTransferManager.LIZIZ((Context) aLambdaS587S0200000_11.l0, ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transfer when start minigame, result=");
            sb.append(zLIZIZ);
            BdpLogger.i("MiniGameStartUpManager", StringBuilderCache.release(sb));
            miniGameStartUpManager.reportMpFsOpen((SchemaInfo) aLambdaS587S0200000_11.l1, zLIZIZ);
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
        String appId = ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId();
        webGLUserDirTransferManager.getClass();
        if (WebGLUserDirTransferManager.LIZIZ(appId) && WebGLUserDirTransferManager.LIZLLL((Context) aLambdaS587S0200000_11.l0, ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId())) {
            return WebGLUserDirTransferManager.LIZ((Context) aLambdaS587S0200000_11.l0, ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId());
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow append = (Flow) obj;
        Intrinsics.checkNotNullParameter(append, "$this$append");
        MiniGameStartUpManager miniGameStartUpManager = MiniGameStartUpManager.INSTANCE;
        if (miniGameStartUpManager.needToTransferUserDir((Context) aLambdaS587S0200000_11.l0, ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId())) {
            boolean zLIZIZ = MiniGameUserDirTransferManager.LIZIZ((Context) aLambdaS587S0200000_11.l0, ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transfer when start minigame, result=");
            sb.append(zLIZIZ);
            BdpLogger.i("MiniGameStartUpManager", StringBuilderCache.release(sb));
            miniGameStartUpManager.reportMpFsOpen((SchemaInfo) aLambdaS587S0200000_11.l1, zLIZIZ);
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
        String appId = ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId();
        webGLUserDirTransferManager.getClass();
        if (WebGLUserDirTransferManager.LIZIZ(appId) && WebGLUserDirTransferManager.LIZLLL((Context) aLambdaS587S0200000_11.l0, ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId())) {
            return WebGLUserDirTransferManager.LIZ((Context) aLambdaS587S0200000_11.l0, ((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId());
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(join, "$this$join");
        BdpLogger.i(UnityNativeAssertManager.TAG, "#set pkg load end");
        GameTimeline gameTimeline = (GameTimeline) ((UnityNativeAssertManager) aLambdaS587S0200000_11.l1).getAppContext().getService(GameTimeline.class);
        Map<String, Object> downloadInfos = ((StarkLocations) aLambdaS587S0200000_11.l0).getDownloadInfos();
        Intrinsics.checkNotNullExpressionValue(downloadInfos, "locations.getDownloadInfos()");
        gameTimeline.pkgLoadEndEventForUnity(downloadInfos);
        ((com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((UnityNativeAssertManager) aLambdaS587S0200000_11.l1).getAppContext().getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class)).updateUnityGameState(((StarkLocations) aLambdaS587S0200000_11.l0).getDownloadInfos());
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws UnityWebGLErrorEvent {
        Flow join = (Flow) obj;
        List<UnityWebGLResComm.DownloadFileTask> it = (List) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Map) aLambdaS587S0200000_11.l0).put(UnityPackagePointExtraParams.UnityPackageDownloadStart.toString(), Long.valueOf(System.currentTimeMillis()));
        String strDownloadFiles = ((UnityGameWebGLLauncher) aLambdaS587S0200000_11.l1).downloadFiles(it);
        ((Map) aLambdaS587S0200000_11.l0).put(UnityPackagePointExtraParams.UnityPackageDownloadEnd.toString(), Long.valueOf(System.currentTimeMillis()));
        if (TextUtils.isEmpty(strDownloadFiles)) {
            return Chain.Companion.simple(it);
        }
        String str = UnityGameWebGLLauncher.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download package error: ");
        sb.append(strDownloadFiles);
        BdpLogger.e(str, StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(strDownloadFiles);
        throw new UnityWebGLErrorEvent(strDownloadFiles, LaunchSchedulerListener.UCResult.WebGLPackageDownloadFailed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i(((UnityGameWebGlRealLauncher) aLambdaS587S0200000_11.l1).tag, "launchWebGLReal");
        ((com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager) ((UnityGameWebGlRealLauncher) aLambdaS587S0200000_11.l1).appContext.getService(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager.class)).updateUnityGameState((Map) aLambdaS587S0200000_11.l0);
        ((GameTimeline) ((UnityGameWebGlRealLauncher) aLambdaS587S0200000_11.l1).appContext.getService(GameTimeline.class)).pkgLoadEndEventForUnity((Map) aLambdaS587S0200000_11.l0);
        StarkWebGLLocalTest starkWebGLLocalTest = StarkWebGLLocalTest.INSTANCE;
        if (starkWebGLLocalTest.checkIsLocalTest(((UnityGameWebGlRealLauncher) aLambdaS587S0200000_11.l1).fileDao)) {
            starkWebGLLocalTest.prepareForLocalTest();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult loginResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(loginResult, "loginResult");
        LoginMiniAppModel loginMiniAppModel = (LoginMiniAppModel) loginResult.data;
        if (loginMiniAppModel != null) {
            com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester = new com.minigame.merge.interactgame.cloud.AwemeCloudRequester(((AbsAwemeCloudRequester) ((com.minigame.merge.interactgame.cloud.AwemeCloudRequester) aLambdaS587S0200000_11.l1)).appContext);
            LoginMiniAppModel.DataModel dataModel = loginMiniAppModel.data;
            String str = dataModel.cloudCode;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = dataModel.cloudAnonymousCode;
            if (str3 != null) {
                str2 = str3;
            }
            awemeCloudRequester.LIZ(str, str2, true);
        } else {
            BdpLogger.i("AwemeCloudRequester", "open platform login fail");
            com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester2 = (com.minigame.merge.interactgame.cloud.AwemeCloudRequester) aLambdaS587S0200000_11.l1;
            AwemeCloudConstant$ResultType awemeCloudConstant$ResultType = AwemeCloudConstant$ResultType.LoginFail;
            ErrorInfo errorInfo = ((NetResult) aLambdaS587S0200000_11.l0).errInfo;
            awemeCloudRequester2.getClass();
            com.minigame.merge.interactgame.cloud.AwemeCloudRequester.LIZIZ(awemeCloudConstant$ResultType, errorInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult<AddCollectModel> param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (((FavoriteService.AddFavoriteConfig) aLambdaS587S0200000_11.l0).getNotifyResult()) {
            ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS587S0200000_11.l1).addFavNotifyUserResult((FavoriteService.AddFavoriteConfig) aLambdaS587S0200000_11.l0, param);
        }
        AddCollectModel addCollectModel = param.data;
        if (addCollectModel != null) {
            return DataFetchResult.Companion.createOK(new FavoriteService.AddFavoriteResult(addCollectModel.data.isFirst, addCollectModel._rawJson_));
        }
        return ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS587S0200000_11.l1).transToFailResult(param.errInfo, new ALambdaS842S0100000_11(param, (NetResult<C475990Ieo>) 368));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws NumberFormatException, ReqParamError {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String appIdParam = ((RankListRequester) aLambdaS587S0200000_11.l1).getAppIdParam();
        String platformSessionParam = ((RankListRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam();
        int i = Integer.parseInt(((RankListRequester) aLambdaS587S0200000_11.l1).getAidParam());
        C480040IlL c480040IlL = new C480040IlL(((C480030IlK) aLambdaS587S0200000_11.l0).LIZ(), ((C480030IlK) aLambdaS587S0200000_11.l0).LIZLLL());
        C480030IlK c480030IlK = (C480030IlK) aLambdaS587S0200000_11.l0;
        c480040IlL.LIZJ = c480030IlK.LIZJ();
        c480040IlL.LIZLLL = c480030IlK.LIZIZ();
        C480020IlJ c480020IlJ = new C480020IlJ(appIdParam, platformSessionParam, i, c480040IlL);
        c480020IlJ.LJ = ((C480030IlK) aLambdaS587S0200000_11.l0).LJ();
        return new C480010IlI(c480020IlJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        T t2 = it.data;
        C0IU8 c0iu8 = (C0IU8) t2;
        if (c0iu8 != null && c0iu8.LIZ) {
            ((GameLiveServiceV2Impl) aLambdaS587S0200000_11.l1).doShowGameLiveGuidePanel(2, (Function1) aLambdaS587S0200000_11.l0);
        } else {
            C0IU8 c0iu82 = (C0IU8) t2;
            if (c0iu82 != null && !c0iu82.LIZ) {
                ((Function1) aLambdaS587S0200000_11.l0).invoke(4);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check server permission failed, info=");
                sb.append(it.errInfo);
                BdpLogger.e("GameLiveServiceV2Impl", StringBuilderCache.release(sb));
                ((Function1) aLambdaS587S0200000_11.l0).invoke(6);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        List<MetaInfo> list = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (list != null) {
            BdpLogger.i("_MG_MGBoxFileIPCUtil", "requestAppInfo: succeed");
            JSONObject jSONObject = new JSONObject();
            for (MetaInfo metaInfo : list) {
                jSONObject.put(metaInfo.appId, MGUtil.meteInfo2Str(metaInfo, null));
            }
            ((JSONObject) aLambdaS587S0200000_11.l1).put("targetInfoMap", jSONObject);
            ((com.minigame.merge.miniapp.game.more.common.MGDataManager) aLambdaS587S0200000_11.l0).initReadContent((JSONObject) aLambdaS587S0200000_11.l1);
        } else {
            BdpLogger.w("_MG_MGBoxFileIPCUtil", "requestAppInfo: failed.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsRuntime it = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof TMGRuntime) {
            TMGRuntime tMGRuntime = (TMGRuntime) it;
            tMGRuntime.bindMiniFileDao((MiniAppFileDao) aLambdaS587S0200000_11.l0);
            tMGRuntime.LJII(((JscCoreService) aLambdaS587S0200000_11.l1).getAppContext());
            BdpLogger.i(((JscCoreService) aLambdaS587S0200000_11.l1).getTAG(), "mgl--- bindJscBindMeta end");
            return null;
        }
        if (!(it instanceof TMIRuntime)) {
            return null;
        }
        ((TMIRuntime) it).bindMiniFileDao((MiniAppFileDao) aLambdaS587S0200000_11.l0);
        BdpLogger.i(((JscCoreService) aLambdaS587S0200000_11.l1).getTAG(), "interaction game sdk--- bindJscBindMeta end");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(((InteractPkgSourceImpl) aLambdaS587S0200000_11.l1).TAG, "async update mini app meta failed");
        try {
            ((JsRuntimeService) aLambdaS587S0200000_11.l0).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) ((InteractPkgSourceImpl) aLambdaS587S0200000_11.l1).getAppContext().getService(CpApiService.class)).getApiRuntime(), "onUpdateFailed", BdpCpApiInvokeParam.EMPTY).build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pk.InteractPkgSourceImpl$asyncUpdateMiniAppMetaAndPkg$3$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onUpdateVersionFailed", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((LinkedHashMap) aLambdaS587S0200000_11.l0).isEmpty()) {
            return Chain.Companion.simple(null);
        }
        final TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS587S0200000_11.l1;
        final LinkedHashMap linkedHashMap = (LinkedHashMap) aLambdaS587S0200000_11.l0;
        Chain<Throwable> chainExeInJsc = tMGRuntime.exeInJsc("inject predefine js", new JsEngine.ScopeCallback() { // from class: X.0IWS
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                for (Map.Entry<String, ArrayList<Pair<String, byte[]>>> entry : linkedHashMap.entrySet()) {
                    ArrayList<Pair<String, byte[]>> value = entry.getValue();
                    TMGRuntime tMGRuntime2 = tMGRuntime;
                    Iterator<T> it2 = value.iterator();
                    long length = 0;
                    int i = 0;
                    while (it2.hasNext()) {
                        Pair pair = (Pair) it2.next();
                        try {
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            jsScopedContext.eval((byte[]) pair.getSecond(), (String) pair.getFirst());
                            jsScopedContext.pop();
                            i++;
                            length += ((byte[]) pair.getSecond()).length;
                        } catch (Throwable th2) {
                            th = th2;
                            CatcherTrace.reportThrowable(th, "c.mi.me.m.j.NormalGameRuntimeCache$preloadAppJsc$6$2$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("#preloadAppJsc (inject predefine js error) file=");
                            sb.append(pair);
                            tMGRuntime2.logError("NormalGameRuntimeCache", StringBuilderCache.release(sb), th);
                        }
                    }
                    tMGRuntime.LJIILLIIL.put(entry.getKey(), TuplesKt.to(Integer.valueOf(i), Long.valueOf(length)));
                }
                tMGRuntime.LJIIZILJ += SystemClock.elapsedRealtime() - jElapsedRealtime;
            }
        });
        chainExeInJsc.runOnAsync();
        return chainExeInJsc.map(AFLambdaS424S0000000_11.get$arr$(153));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (!((LinkedHashMap) aLambdaS587S0200000_11.l1).isEmpty() && NormalGameRuntimeCache.LJI) {
            final TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS587S0200000_11.l0;
            final LinkedHashMap linkedHashMap = (LinkedHashMap) aLambdaS587S0200000_11.l1;
            Chain<Throwable> chainExeInJsc = tMGRuntime.exeInJsc("inject predefined unity data", new JsEngine.ScopeCallback() { // from class: X.0IWY
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    for (Map.Entry<String, ArrayList<Pair<String, byte[]>>> entry : linkedHashMap.entrySet()) {
                        ArrayList<Pair<String, byte[]>> value = entry.getValue();
                        TMGRuntime tMGRuntime2 = tMGRuntime;
                        Iterator<T> it = value.iterator();
                        int i = 0;
                        int i2 = 0;
                        long length = 0;
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            try {
                                jsScopedContext.push((String) pair.getFirst());
                                ByteBuffer byteBufferAlloc = BufferPool.alloc();
                                try {
                                    Object[] objArr = new Object[1];
                                    objArr[i] = pair.getSecond();
                                    jsScopedContext.pushSerialized(V8Serializer.serialize(byteBufferAlloc, objArr));
                                    BufferPool.release(byteBufferAlloc);
                                    jsScopedContext.global().callMethod("__tt_define_file_data__", 2);
                                    i2++;
                                    length += ((byte[]) pair.getSecond()).length;
                                } catch (Throwable th) {
                                    BufferPool.release(byteBufferAlloc);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.mi.me.m.j.NormalGameRuntimeCache$preloadAppJsc$6$3$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("#preloadAppJsc (inject unity predefine data error) file: ");
                                sb.append((String) pair.getFirst());
                                sb.append(", data size: ");
                                sb.append(((byte[]) pair.getSecond()).length);
                                tMGRuntime2.logError("NormalGameRuntimeCache", StringBuilderCache.release(sb), th2);
                            }
                            i = 0;
                        }
                        Pair<Integer, Long> pair2 = tMGRuntime.LJIILLIIL.get(entry.getKey());
                        if (pair2 == null) {
                            pair2 = TuplesKt.to(Integer.valueOf(i), 0L);
                        }
                        Intrinsics.checkNotNullExpressionValue(pair2, "jsc.predefinePkgRoot[entry.key]?: (0 to 0L)");
                        tMGRuntime.LJIILLIIL.put(entry.getKey(), TuplesKt.to(Integer.valueOf(pair2.getFirst().intValue() + i2), Long.valueOf(pair2.getSecond().longValue() + length)));
                    }
                    tMGRuntime.LJIIZILJ += SystemClock.elapsedRealtime() - jElapsedRealtime;
                }
            });
            chainExeInJsc.runOnAsync();
            return chainExeInJsc.map(AFLambdaS424S0000000_11.get$arr$(154));
        }
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        final TMGRuntime jsc = (TMGRuntime) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(jsc);
        final LinkedHashMap linkedHashMap = (LinkedHashMap) aLambdaS587S0200000_11.l0;
        Chain chainJoin = chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache$preloadAppJsc$6$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj3) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Iterator<Map.Entry<String, ArrayList<Pair<String, byte[]>>>> it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, ArrayList<Pair<String, byte[]>>> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                    HashMap<String, Pair<Integer, Long>> map2 = jsc.LJIILLIIL;
                    String key = next.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                    if (map2.containsKey(key)) {
                        it.remove();
                    }
                }
                return Unit.INSTANCE;
            }
        }).join(new ALambdaS587S0200000_11((LinkedHashMap) aLambdaS587S0200000_11.l0, (LinkedHashMap<String, ArrayList<Pair<String, byte[]>>>) jsc, (TMGRuntime) 177)).join(new ALambdaS587S0200000_11((LinkedHashMap) aLambdaS587S0200000_11.l1, (LinkedHashMap<String, ArrayList<Pair<String, byte[]>>>) jsc, (TMGRuntime) 178));
        chainJoin.unlock(jsc);
        return chainJoin;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsRuntime jsRuntime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        String absolutePath = ((PkgReader) aLambdaS587S0200000_11.l0).getPkgFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "pkgReader.getPkgFile().absolutePath");
        byte[] keySeed = ((PkgReader) aLambdaS587S0200000_11.l0).getPkgInfo().getKeySeed();
        boolean z = false;
        if (keySeed != null && keySeed.length != 0) {
            z = true;
        }
        jsRuntime.notifyLoadSubPkg(absolutePath, z);
        ((InteractPkgSourceImpl) aLambdaS587S0200000_11.l1).reportMiniAppPkgTimeline((PkgReader) aLambdaS587S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Exception exc = (Exception) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (exc == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadPackage (load success) appId=");
            sb.append(((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId());
            sb.append(" pkgName=");
            sb.append(((PkgReader) aLambdaS587S0200000_11.l0).pkgRoot());
            BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb));
            return exc;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#preloadPackage (load error) appId=");
        sb2.append(((SchemaInfo) aLambdaS587S0200000_11.l1).getAppId());
        sb2.append(" pkgName=");
        sb2.append(((PkgReader) aLambdaS587S0200000_11.l0).pkgRoot());
        BdpLogger.e("NormalGameRuntimeCache", StringBuilderCache.release(sb2), exc);
        return exc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable v;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        SurfaceView surfaceViewLJIIIIZZ = ((TMGRuntime) aLambdaS587S0200000_11.l1).LJIIIIZZ();
        TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS587S0200000_11.l1;
        tMGRuntime.LJII(tMGRuntime.LJIIIZ);
        ViewGroup.LayoutParams layoutParams = ((TMGRuntime) aLambdaS587S0200000_11.l1).LJII;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceViewLJIIIIZZ, layoutParams);
        C496360JRv.LJIIZILJ(surfaceViewLJIIIIZZ);
        ((ViewGroup) aLambdaS587S0200000_11.l0).addView(surfaceViewLJIIIIZZ, 0);
        BdpLogger.i("TMGRuntime", "bindSurfaceView end");
        if (((TMGRuntime) aLambdaS587S0200000_11.l1).LJIILL) {
            ((ViewGroup) aLambdaS587S0200000_11.l0).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        Chain.Companion companion = Chain.Companion;
        AbsentValue<Throwable>.Value<Throwable> value = ((TMGRuntime) aLambdaS587S0200000_11.l1).LJI.getValue();
        if (value != null) {
            v = value.getV();
        } else {
            v = null;
        }
        return companion.simple(v);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        PkgSources pkgSources = (PkgSources) ((MiniGameLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getService(PkgSources.class);
        Application application = ((MiniGameLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.a;
        Intrinsics.checkNotNullExpressionValue(application, "mApp.applicationContext");
        SchemaInfo schemeInfo = ((MiniGameLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.e.getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        pkgSources.asyncUpdateMiniAppMetaAndPkg(application, schemeInfo, fileDao.metaInfo, (AsyncUpdateMetaCallback) aLambdaS587S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (th != null) {
            BdpLogger.e("MiniGameLiveCastService", "结束投屏失败", th.getMessage());
            Dialog dialog = (Dialog) aLambdaS587S0200000_11.l0;
            if (dialog == null) {
                return null;
            }
            dialog.dismiss();
            return Unit.INSTANCE;
        }
        BdpLogger.i("MiniGameLiveCastService", "real stop cast");
        Dialog dialog2 = (Dialog) aLambdaS587S0200000_11.l0;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
        Runnable runnable = (Runnable) aLambdaS587S0200000_11.l1;
        if (runnable == null) {
            return null;
        }
        runnable.run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester shareRequester = (com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS587S0200000_11.l1;
        com.minigame.merge.option.share.ShareInfoModel shareInfoModel = (com.minigame.merge.option.share.ShareInfoModel) aLambdaS587S0200000_11.l0;
        shareRequester.getClass();
        DefaultShareInfoObj defaultShareInfoObj = new DefaultShareInfoObj(shareRequester.LJFF());
        defaultShareInfoObj.title = shareInfoModel.title;
        defaultShareInfoObj.description = shareInfoModel.desc;
        if (!TextUtils.isEmpty(shareInfoModel.imageUrl)) {
            defaultShareInfoObj.uri = shareInfoModel.imageUrl;
        }
        defaultShareInfoObj.query = shareInfoModel.queryString;
        defaultShareInfoObj.channel = shareInfoModel.innerChannel;
        defaultShareInfoObj.templateid = shareInfoModel.templateId;
        defaultShareInfoObj.session = shareRequester.LJI();
        return new DefaultShareInfoParams(defaultShareInfoObj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mix_type: ");
        sb.append(((MetaInfo) aLambdaS587S0200000_11.l0).mixType);
        BdpLogger.i("MixEngineService", StringBuilderCache.release(sb));
        if (((MetaInfo) aLambdaS587S0200000_11.l0).mixType == 2 && ((MixEngineService) aLambdaS587S0200000_11.l1).checkInvalidLibVersion()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lib_version too low (");
            sb2.append(C482950Iq2.LIZJ(((MixEngineService) aLambdaS587S0200000_11.l1).getContext()));
            sb2.append(')');
            BdpLogger.i("MixEngineService", StringBuilderCache.release(sb2));
            ErrorCode.JSCORE jscore = ErrorCode.JSCORE.LIB_VERSION_TOO_LOW;
            String desc = jscore.getDesc();
            Intrinsics.checkNotNullExpressionValue(desc, "error.desc");
            throw new ErrorCodeEvent(jscore, desc, null, null);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Context context = (Context) aLambdaS587S0200000_11.l0;
        PreloadEntryType preloadEntryType = (PreloadEntryType) aLambdaS587S0200000_11.l1;
        synchronized (join) {
            for (MiniGameLaunchInfo miniGameLaunchInfo : MiniGameLaunchInfoPool.LJIIIZ) {
                if (miniGameLaunchInfo.LIZ().isProcessExist() && miniGameLaunchInfo.getCurBindInfo() == null) {
                    return Chain.Companion.simple(Boolean.TRUE);
                }
            }
            for (MiniGameLaunchInfo miniGameLaunchInfo2 : MiniGameLaunchInfoPool.LJIIIZ) {
                if (miniGameLaunchInfo2.getCurBindInfo() == null) {
                    MiniGameLaunchInfoPool.LJIILL(context, miniGameLaunchInfo2.LIZ(), preloadEntryType);
                    return miniGameLaunchInfo2.LIZ().waitConnected();
                }
            }
            LaunchInfo launchInfoLJIILIIL = MiniGameLaunchInfoPool.LJIILIIL(MiniGameLaunchInfoPool.LJIIIZ);
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnCPU(500L);
            return chainCreate.join(new ALambdaS331S0300000_11(context, launchInfoLJIILIIL, preloadEntryType, 150));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String sonicViewId = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(sonicViewId, "sonicViewId");
        int width = ((InteractGameView) aLambdaS587S0200000_11.l1).getWidth();
        int height = ((InteractGameView) aLambdaS587S0200000_11.l1).getHeight();
        if (height > 0 && width > 0) {
            float scale = BlankViewUtil.INSTANCE.getScale(480.0f, ((BdpAppContext) aLambdaS587S0200000_11.l0).getApplicationContext());
            return ((SonicRenderService) ((BdpAppContext) aLambdaS587S0200000_11.l0).getService(SonicRenderService.class)).getSonicViewSnapShot(sonicViewId, (int) (width * scale), (int) (height * scale));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalidate width or height width:");
        sb.append(width);
        sb.append(" height:");
        sb.append(height);
        BdpLogger.e("InteractBlankDetector", StringBuilderCache.release(sb));
        return Chain.Companion.simple(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (miniAppMetaInfo != null && miniAppMetaInfo.versionCode != ((ScCommonModule) aLambdaS587S0200000_11.l1).getAppContext().getAppInfo().getVersionCode()) {
            Activity currentActivity = ((ScCommonModule) aLambdaS587S0200000_11.l1).getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.finishAndRemoveTask();
            }
            LaunchAppService.restartApp$default((LaunchAppService) ((ScCommonModule) aLambdaS587S0200000_11.l1).getAppContext().getService(LaunchAppService.class), true, null, 2, null);
            final ScCommonModule scCommonModule = (ScCommonModule) aLambdaS587S0200000_11.l1;
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0InY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BdpLogger.e(scCommonModule.LIZIZ, "System.exit(0) in restart");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                }
            }, 100L);
        } else {
            ((UNBridgeContext) aLambdaS587S0200000_11.l0).callBackFailed(1, "has no update");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (StopLossService.Companion.isDefaultOrStopLossSuccess(iIntValue)) {
            if (iIntValue == 0 && ((StopLossService.TriggerType) aLambdaS587S0200000_11.l0) == StopLossService.TriggerType.ROUTE_NAVIGATE_TO) {
                map.put(((RouteServiceImpl) aLambdaS587S0200000_11.l1).needCancelNavigateToAnimation, Boolean.TRUE);
                return null;
            }
            return null;
        }
        BdpLogger.d("StopLossService", "route failed by stop loss cancel");
        return new C483960Irf(1009, "route cancel");
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable tr = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(tr, "tr");
        BdpLogger.e("LiveReservationCardController", tr.getMessage());
        if (!((AtomicBoolean) aLambdaS587S0200000_11.l0).get()) {
            LiveReservationCardController liveReservationCardController = (LiveReservationCardController) aLambdaS587S0200000_11.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server error, code = -1, msg = ");
            sb.append(tr.getMessage());
            sb.append(')');
            liveReservationCardController.callBackOnAwemeLiveBookError(StringBuilderCache.release(sb), 1, "F");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        MiniAppMetaInfo miniAppMetaInfo;
        Flow join = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (event == null) {
            MiniAppFileDao bindFileDao = ((TMARuntime) aLambdaS587S0200000_11.l1).getBindFileDao();
            if (bindFileDao != null) {
                miniAppMetaInfo = bindFileDao.metaInfo;
            } else {
                miniAppMetaInfo = null;
            }
            if (IndustrySDKLazyLoadAB.LIZIZ(miniAppMetaInfo, ((BaseBundleModel) aLambdaS587S0200000_11.l0).getBaseBundleModel().getVersionInfo())) {
                return MiniAppIndustrySdkManager.LJIIZILJ().join(new ALambdaS948S0100000_11((TMARuntime) aLambdaS587S0200000_11.l1, 531)).map((JsRuntimeCache$createIdleJsc$2$3) new Function2<Flow, Throwable, Unit>() { // from class: com.tt.miniapp.jsbridge.JsRuntimeCache$createIdleJsc$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) throws Throwable {
                        Flow map = flow;
                        Throwable th2 = th;
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        if (th2 == null) {
                            return Unit.INSTANCE;
                        }
                        throw th2;
                    }
                });
            }
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        throw event;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        AbsPkgSource absPkgSource = (AbsPkgSource) ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getService(AbsPkgSource.class);
        Application applicationContext = ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "mApp.applicationContext");
        SchemaInfo schemeInfo = ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getAppInfo().getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        absPkgSource.asyncUpdateMiniAppMetaAndPkg(applicationContext, schemeInfo, fileDao.metaInfo, (AsyncUpdateMetaCallback) aLambdaS587S0200000_11.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [C, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        Accumulate accumulate = (Accumulate) aLambdaS587S0200000_11.l0;
        accumulate.acc = Integer.valueOf(((Number) accumulate.acc).intValue() + 1);
        if (((Number) ((Accumulate) aLambdaS587S0200000_11.l0).acc).intValue() < ((List) aLambdaS587S0200000_11.l1).size()) {
            ((Accumulate) aLambdaS587S0200000_11.l0).fold();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (IndustrySDKLazyLoadAB.LIZIZ(((MiniAppFileDao) aLambdaS587S0200000_11.l0).metaInfo, ((TMARuntime) aLambdaS587S0200000_11.l1).baseBundle.getBaseBundleModel().getVersionInfo())) {
            return MiniAppIndustrySdkManager.LJIIZILJ().join(new ALambdaS948S0100000_11((TMARuntime) aLambdaS587S0200000_11.l1, 533)).map((JsRuntimeCache$preloadPdf$1$2) new Function2<Flow, Throwable, Unit>() { // from class: com.tt.miniapp.jsbridge.JsRuntimeCache$preloadPdf$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) throws Throwable {
                    Flow map = flow;
                    Throwable th2 = th;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    if (th2 == null) {
                        return Unit.INSTANCE;
                    }
                    throw th2;
                }
            });
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow join = (Flow) obj;
        byte[][] arrData = (byte[][]) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(arrData, "arrData");
        final byte[] bArr = arrData[0];
        if (bArr != null) {
            String srcString = new EnumJsType.XPluginService(((XPluginPkgInfo) aLambdaS587S0200000_11.l1).LIZ().id, ((XPluginPkgInfo) aLambdaS587S0200000_11.l1).LIZ().version).toSrcString();
            join.put("__isInPreload_", Boolean.TRUE);
            TMARuntime tMARuntime = (TMARuntime) aLambdaS587S0200000_11.l0;
            final XPluginPkgInfo xPluginPkgInfo = (XPluginPkgInfo) aLambdaS587S0200000_11.l1;
            return tMARuntime.exeJsTaskIfNot(srcString, new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntimeCache$preloadPdf$5$2$1$1
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    byte[] bArr2 = bArr;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ttplugin://");
                    sb.append(xPluginPkgInfo.LIZ().id);
                    sb.append('/');
                    sb.append(xPluginPkgInfo.LIZ().version);
                    sb.append("/service.js");
                    jsScopedContext.eval(bArr2, StringBuilderCache.release(sb));
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XPluginId:");
        sb.append(((XPluginPkgInfo) aLambdaS587S0200000_11.l1).LIZ().id);
        sb.append(" service.js is null!");
        throw new Event(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow eachJoin = (Flow) obj;
        XPluginPkgInfo xPluginPkgInfo = (XPluginPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(xPluginPkgInfo, "xPluginPkgInfo");
        if (((TMARuntime) aLambdaS587S0200000_11.l1).getBindFileDao() == null) {
            C0IX7 c0ix7 = new C0IX7(xPluginPkgInfo.LIZ(), "service.js");
            if (((TMARuntime) aLambdaS587S0200000_11.l1).preloadXPluginInfo.contains(c0ix7.LIZLLL)) {
                return Chain.Companion.simple(null);
            }
            ((TMARuntime) aLambdaS587S0200000_11.l1).preloadXPluginInfo.add(c0ix7.LIZLLL);
            return ((MiniAppFileDao) aLambdaS587S0200000_11.l0).metaInfo.LJIIIZ().loadXPluginFileData(xPluginPkgInfo.LIZ().id, new C471770IVg[]{new C471770IVg(true, "service.js")}).join(new ALambdaS587S0200000_11(xPluginPkgInfo, (TMARuntime) aLambdaS587S0200000_11.l1, 212));
        }
        throw new Event("#preloadXPlugin is canceled, fileDao not null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        return ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).waitStartAppLaunchTaskPost().map(AFLambdaS424S0000000_11.get$arr$(197)).join(new ALambdaS587S0200000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, (RouteData) aLambdaS587S0200000_11.l0, 220)).asList(new ALambdaS587S0200000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, (RouteData) aLambdaS587S0200000_11.l0, 221)).eachJoin(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, 554));
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        SchemaInfo schemeInfo = ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            Chain<Object> chainCreate = Chain.Companion.create();
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.priority(BdpTask.Priority.V_HIGH);
            chainCreate.postOnTask(builder);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare app route data path:");
            sb.append(((RouteData) aLambdaS587S0200000_11.l0).getPath());
            chainCreate.trace(StringBuilderCache.release(sb));
            return chainCreate.map(new ALambdaS331S0300000_11((RouteData) aLambdaS587S0200000_11.l0, (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, schemeInfo, 161));
        }
        throw new Event("sendOnAppRoute must set schemaInfo to appContext");
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        JSONObject data = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!((RouteData) aLambdaS587S0200000_11.l0).needLineUp) {
            return Chain.Companion.simple(data);
        }
        ((PageTimeline) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(PageTimeline.class)).lineUpStart(((RouteData) aLambdaS587S0200000_11.l0).routeId);
        return ((LineUpService) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(LineUpService.class)).waitIfPageNeedLineUp(((RouteData) aLambdaS587S0200000_11.l0).pageUrl, false).map(new ALambdaS331S0300000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, (RouteData) aLambdaS587S0200000_11.l0, data, 162));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        ErrorCodeEvent errorCodeEvent;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = it instanceof ErrorCodeEvent;
        if (z && ((ErrorCodeEvent) it).errorCode == ErrorCode.META.LYNX_META_RENDER_TYPE_ERROR) {
            AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS587S0200000_11.l1;
            appLaunchScheduler.LJI((SchemaInfo) aLambdaS587S0200000_11.l0, appLaunchScheduler.LJFF);
        } else {
            BdpAppContextLogger log = ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#executeAppServiceAndRoute (catch error) ");
            sb.append(it);
            log.e("AbsLaunchScheduler", StringBuilderCache.release(sb));
            if (z) {
                errorCodeEvent = (ErrorCodeEvent) it;
            } else {
                errorCodeEvent = new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "miniapp startup error", it, null);
            }
            ((PageTimeline) ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getService(PageTimeline.class)).loadFailed(((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LJFF, errorCodeEvent);
            ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZIZ().startUpError(errorCodeEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1;
        synchronized (miniAppLiveCastWrapper.mLock) {
            miniAppLiveCastWrapper.mStatus = LiveCastStatus.CASTING;
        }
        Activity activity = (Activity) aLambdaS587S0200000_11.l0;
        if ((activity instanceof MiniAppBaseContainerActivity) && ((MiniAppBaseContainerActivity) activity).getMLiveCastBackgroundListener() == null) {
            ((MiniAppBaseContainerActivity) ((Activity) aLambdaS587S0200000_11.l0)).setMLiveCastBackgroundListener(((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).getMBeforeBackgroundListener());
        }
        ((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).dispatchToAll(AFLambdaS364S0000000_11.get$arr$(84));
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws BlankViewUtil.StopEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i("WebViewBlankDetector", "detectBlankView start");
        int width = ((View) aLambdaS587S0200000_11.l1).getWidth();
        int height = ((View) aLambdaS587S0200000_11.l1).getHeight();
        if (width > 0 && height > 0) {
            return Unit.INSTANCE;
        }
        BlankViewUtil.DetectResult detectResult = (BlankViewUtil.DetectResult) aLambdaS587S0200000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width and height must be > 0 width:");
        sb.append(width);
        sb.append(" height:");
        sb.append(height);
        detectResult.setErrMsg(StringBuilderCache.release(sb));
        throw new BlankViewUtil.StopEvent((BlankViewUtil.DetectResult) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        boolean z;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS587S0200000_11.l1;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS587S0200000_11.l0;
        appLaunchScheduler.getClass();
        String startPage = schemaInfo.getStartPage();
        if (startPage == null) {
            startPage = "";
        }
        if (DebugUtil.DEBUG && schemaInfo.getLynxSchemaForTest() != null) {
            z = true;
        } else {
            z = false;
        }
        AbsPkgSource absPkgSource = (AbsPkgSource) appLaunchScheduler.LIZ.getService(AbsPkgSource.class);
        Chain<N> map = absPkgSource.loadMiniAppFileDaoAndConfig(startPage).map(new ALambdaS50S0310000_11(appLaunchScheduler, absPkgSource, schemaInfo, z, 0));
        map.trace("createPageRouteParams");
        return map.map(new ALambdaS101S0210000_11(appLaunchScheduler, schemaInfo, z, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        PictureService.Companion.getTitleBarAndBottomBarHeight((BdpAppContext) aLambdaS587S0200000_11.l0, (int[]) aLambdaS587S0200000_11.l1);
        return WebViewBlankDetector.Companion.getScreenshotFromMainThread((BdpAppContext) aLambdaS587S0200000_11.l0, new BlankViewUtil.DetectResult(false, false, false, false, "", null, null, null, null, null, "", -1L, -1L, -1L, -1L, -1L, false, -1, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        PreloadInfoRecorder preloadInfoRecorder = PreloadInfoRecorder.INSTANCE;
        Context context = (Context) aLambdaS587S0200000_11.l0;
        String appId = ((BdpAppPreloadEntity) aLambdaS587S0200000_11.l1).getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "entity.appId");
        PreloadInfoRecorder.PreloadRecord preloadRecord = preloadInfoRecorder.getPreloadRecord(context, appId);
        if (preloadRecord != null) {
            preloadInfoRecorder.reportPreloadRecordEvent(null, System.currentTimeMillis(), preloadRecord, false);
        }
        Context context2 = (Context) aLambdaS587S0200000_11.l0;
        String appId2 = ((BdpAppPreloadEntity) aLambdaS587S0200000_11.l1).getAppId();
        Intrinsics.checkNotNullExpressionValue(appId2, "entity.appId");
        preloadInfoRecorder.setPreloadRecord(context2, appId2, ((BdpAppPreloadEntity) aLambdaS587S0200000_11.l1).getSchemaInfo().toSchema());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        IndicatorsManager indicatorsManager = IndicatorsManager.INSTANCE;
        if (!indicatorsManager.checkInSilence((MiniAppContext) aLambdaS587S0200000_11.l0)) {
            if (indicatorsManager.freePopupScreenshotVoucher(((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getType())) {
                if (bitmap != null) {
                    IBdpScreenshotFeedbackService.VoucherParams voucherParams = (IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1;
                    MiniAppContext miniAppContext = (MiniAppContext) aLambdaS587S0200000_11.l0;
                    if (voucherParams.getType() != 1 && voucherParams.getType() != 2) {
                        indicatorsManager.submitScreenShot(miniAppContext, bitmap, true, false, voucherParams);
                    } else {
                        IndicatorsManager.referDelayedReportData = new SoftReference<>(new IndicatorsManager.DelayedReportData(miniAppContext, bitmap, true, false, voucherParams));
                    }
                    return Unit.INSTANCE;
                }
                return null;
            }
            indicatorsManager.showConfirmationWindow((MiniAppContext) aLambdaS587S0200000_11.l0, bitmap, (IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1);
            return Unit.INSTANCE;
        }
        throw new Event("in silence, not allow to take screenshots");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [C, java.lang.Integer, java.lang.Number] */
    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (zBooleanValue) {
            int size = ((ArrayList) aLambdaS587S0200000_11.l1).size();
            Accumulate accumulate = (Accumulate) aLambdaS587S0200000_11.l0;
            ?? ValueOf = Integer.valueOf(((Number) accumulate.acc).intValue() + 1);
            accumulate.acc = ValueOf;
            if (size > ValueOf.intValue()) {
                ((Accumulate) aLambdaS587S0200000_11.l0).fold();
                return null;
            }
            return null;
        }
        throw new ErrorCodeEvent(ErrorCode.WEBVIEW.APPEND_PAGE_FRAME, "loadScriptAsync web is destroyed", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        if (errorCodeEvent != null) {
            return Chain.Companion.simple(errorCodeEvent);
        }
        ((WebJsFileResult) aLambdaS587S0200000_11.l0).setTriggerTimeMillis(System.currentTimeMillis());
        NestWebView nestWebView = (NestWebView) aLambdaS587S0200000_11.l1;
        nestWebView.logInfo(nestWebView.TAG, "triggerIndustryReady start");
        return ((NestWebView) aLambdaS587S0200000_11.l1).loadIndustryJs().join(new ALambdaS587S0200000_11((WebJsFileResult) aLambdaS587S0200000_11.l0, (NestWebView) aLambdaS587S0200000_11.l1, 262)).certain(new ALambdaS632S0200000_11((WebJsFileResult) aLambdaS587S0200000_11.l0, (NestWebView) aLambdaS587S0200000_11.l1, 14));
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow mapIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(mapIfAbsent, "$this$mapIfAbsent");
        ((WebJsFileResult) aLambdaS587S0200000_11.l0).fileLoadedTimeMillis = System.currentTimeMillis();
        WebMessagePort[] webMessagePortArrInitNativeMessagePort = ((NestWebView) aLambdaS587S0200000_11.l1).initNativeMessagePort();
        if (webMessagePortArrInitNativeMessagePort != null) {
            NestWebView nestWebView = (NestWebView) aLambdaS587S0200000_11.l1;
            nestWebView.nativeMessagePort.set(nestWebView.toNativeMessagePort(webMessagePortArrInitNativeMessagePort[0]));
            nestWebView.postWebMessage(new WebMessage("init_message_port", new WebMessagePort[]{webMessagePortArrInitNativeMessagePort[1]}), Uri.parse("*"));
        }
        ((WebJsFileResult) aLambdaS587S0200000_11.l0).runJsTimeMillis = System.currentTimeMillis();
        WebJsFileResult webJsFileResult = (WebJsFileResult) aLambdaS587S0200000_11.l0;
        long j = webJsFileResult.runJsTimeMillis;
        webJsFileResult.fileEvalTimeMillis = j;
        webJsFileResult.setFinishTimeMillis(j);
        return ((WebJsFileResult) aLambdaS587S0200000_11.l0).finishResult.setValueIfAbsent(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Flow join = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (errorCodeEvent == null) {
            if (!NativeMessagePortSwitch.getEnable()) {
                NestWebView nestWebView = (NestWebView) aLambdaS587S0200000_11.l1;
                nestWebView.logInfo(nestWebView.TAG, "waitNativeMessagePort native MessagePort not enabled");
                ((WebJsFileResult) aLambdaS587S0200000_11.l0).runJsTimeMillis = System.currentTimeMillis();
                WebJsFileResult webJsFileResult = (WebJsFileResult) aLambdaS587S0200000_11.l0;
                long j = webJsFileResult.runJsTimeMillis;
                webJsFileResult.fileEvalTimeMillis = j;
                webJsFileResult.setFinishTimeMillis(j);
                ((WebJsFileResult) aLambdaS587S0200000_11.l0).finishResult.setValueIfAbsent(null);
                return Chain.Companion.simple(null);
            }
            ((WebJsFileResult) aLambdaS587S0200000_11.l0).setTriggerTimeMillis(System.currentTimeMillis());
            Chain<Object> chainCreate = Chain.Companion.create();
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onMainUrgent();
            chainCreate.runOnTask(builder);
            WebJsFileResult webJsFileResult2 = (WebJsFileResult) aLambdaS587S0200000_11.l0;
            return chainCreate.mapIfAbsent(webJsFileResult2.triggerResult, new ALambdaS587S0200000_11(webJsFileResult2, (NestWebView) aLambdaS587S0200000_11.l1, 267));
        }
        throw errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (errorCodeEvent != null) {
            return Chain.Companion.simple(errorCodeEvent);
        }
        Chain<N> chainWaitIfAbsent = Chain.Companion.create().waitIfAbsent(((WebJsFileResult) aLambdaS587S0200000_11.l0).finishResult, ((NestWebView) aLambdaS587S0200000_11.l1).mFrameTimeoutSec * 1000);
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11((WebJsFileResult) aLambdaS587S0200000_11.l0, 660);
        return chainWaitIfAbsent.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.view.webcore.NestWebView$waitPathFrameReady$1$invoke$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        ErrorCodeEvent errorCodeEvent;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpAppContextLogger log = ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#executeAppServiceAndRoute (catch error) ");
        sb.append(it);
        log.e("AbsLaunchScheduler", StringBuilderCache.release(sb));
        if (it instanceof ErrorCodeEvent) {
            if (((ErrorCodeEvent) it).errorCode == ErrorCode.META.WEB_META_RENDER_TYPE_ERROR) {
                AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS587S0200000_11.l1;
                appLaunchScheduler.LJFF((SchemaInfo) aLambdaS587S0200000_11.l0, appLaunchScheduler.LJFF);
                return Unit.INSTANCE;
            }
            errorCodeEvent = (ErrorCodeEvent) it;
        } else {
            errorCodeEvent = new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "miniapp startup error", it, null);
        }
        ((PageTimeline) ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getService(PageTimeline.class)).loadFailed(((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LJFF, errorCodeEvent);
        ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZIZ().startUpError(errorCodeEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [C, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        Accumulate accumulate = (Accumulate) aLambdaS587S0200000_11.l0;
        accumulate.acc = Integer.valueOf(((Number) accumulate.acc).intValue() + 1);
        if (((Number) ((Accumulate) aLambdaS587S0200000_11.l0).acc).intValue() < ((ArrayList) aLambdaS587S0200000_11.l1).size()) {
            ((Accumulate) aLambdaS587S0200000_11.l0).fold();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (!((LineUpService) ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getService(LineUpService.class)).isAppNeedLineUp()) {
            if (Intrinsics.areEqual(((SchemaInfo) aLambdaS587S0200000_11.l0).getFirstPageIsAnnie(), Boolean.TRUE)) {
                ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZJ().delayTask("TTRequestPreConnect", new ALambdaS842S0100000_11((AppLaunchScheduler) aLambdaS587S0200000_11.l1, 42));
            } else {
                TTRequestPreConnect.INSTANCE.preConnect(((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ);
                return fileDao;
            }
        }
        return fileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        C0IXI state = (C0IXI) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LIZ == 0) {
            ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getLog().i("AbsLaunchScheduler", "download ttwebview success");
            LoadStateManager loadStateManager = (LoadStateManager) aLambdaS587S0200000_11.l0;
            loadStateManager.hotReloadResult = "success";
            loadStateManager.hotReloadDuration = Long.valueOf(state.LIZJ);
        } else {
            BdpAppContextLogger log = ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fallback native webview ");
            sb.append(state);
            log.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
            LoadStateManager loadStateManager2 = (LoadStateManager) aLambdaS587S0200000_11.l0;
            loadStateManager2.hotReloadResult = "fallback";
            loadStateManager2.hotReloadDuration = Long.valueOf(state.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.e("InteractionMetaController", "#requestGameMeta (catch error)", it);
        if (it instanceof MetaInvalidEvent) {
            MetaInvalidEvent metaInvalidEvent = (MetaInvalidEvent) it;
            InteractionMetaController.INSTANCE.preMakeInteractiveUrl((SchemaInfo) aLambdaS587S0200000_11.l0, metaInvalidEvent.metaInfo);
            ((IInteractionGameAppInfoRequestListener) aLambdaS587S0200000_11.l1).onAppInfoInvalid(metaInvalidEvent.metaInfo, it);
        } else if (it instanceof ErrorCodeEvent) {
            ((IInteractionGameAppInfoRequestListener) aLambdaS587S0200000_11.l1).requestAppInfoFail(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (event != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#createWorker (failed) worker=");
            sb.append(((JsWorker) aLambdaS587S0200000_11.l1).workerPortIdStr);
            BdpLogger.e("RegulusManager", StringBuilderCache.release(sb), event);
            return Chain.Companion.simple(event);
        }
        RegulusManager.LIZIZ.set(1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#createWorker (success) worker=");
        sb2.append(((JsWorker) aLambdaS587S0200000_11.l1).workerPortIdStr);
        BdpLogger.i("RegulusManager", StringBuilderCache.release(sb2));
        ((DebugWebViewControl) ((BdpAppContext) aLambdaS587S0200000_11.l0).getService(DebugWebViewControl.class)).setWorker((JsWorker) aLambdaS587S0200000_11.l1);
        return ((JsWorker) aLambdaS587S0200000_11.l1).onAppStrategyInit((BdpAppContext) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow asList = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        EnumMap enumMap = (EnumMap) aLambdaS587S0200000_11.l0;
        SecurityImageTaskManager securityImageTaskManager = (SecurityImageTaskManager) aLambdaS587S0200000_11.l1;
        for (Map.Entry entry : enumMap.entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "it.key");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "it.value");
            double dDoubleValue = ((Number) value).doubleValue();
            securityImageTaskManager.getClass();
            if (C475240Idb.LIZ[((Policy.ImgTask) key).ordinal()] == 1) {
                arrayList.add(new QRDecodeTask(dDoubleValue));
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        NativeComponentService nativeComponentService = (NativeComponentService) ((MiniAppContext) aLambdaS587S0200000_11.l0).getService(NativeComponentService.class);
        Iterator it = ((List) ((FeatureCenterServiceImpl) aLambdaS587S0200000_11.l1).h.getValue()).iterator();
        while (it.hasNext()) {
            if (!nativeComponentService.getComponentsByName((String) it.next()).isEmpty()) {
                throw new Event("cancel");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable err = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(err, "err");
        String routeId = ((BdpStartUpParam) aLambdaS587S0200000_11.l1).getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#checkLaunchInfoStatusAndStart (catch error) routeId=");
        sb.append(routeId);
        BdpLogger.e("MiniAppStartUpManager", StringBuilderCache.release(sb), err);
        ErrorCodeEvent errorCodeEvent = new ErrorCodeEvent(ErrorCode.MAIN.START_MINI_APP_ERROR, "", err, null);
        ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, errorCodeEvent);
        LoadHelper.handleHostProcessFail((Context) aLambdaS587S0200000_11.l0, errorCodeEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        boolean z = BdpTrace.ENABLE;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId:");
            sb.append(((MiniAppMetaInfo) aLambdaS587S0200000_11.l1).appId);
            sb.append(" save meta start");
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        final MiniAppFileDao miniAppFileDao = new MiniAppFileDao((Context) aLambdaS587S0200000_11.l0, (MiniAppMetaInfo) aLambdaS587S0200000_11.l1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS587S0200000_11.l1;
        final Context context = (Context) aLambdaS587S0200000_11.l0;
        MiniAppFileManager.lockRun(miniAppFileDao.LIZ, miniAppFileDao.metaInfo.appId, new Runnable() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader$saveOrReplaceLocalMeta$1$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v16, types: [T, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo] */
            @Override // java.lang.Runnable
            public final void run() {
                MiniAppFileDao miniAppFileDao2 = miniAppFileDao;
                Context context2 = miniAppFileDao2.LIZ;
                MiniAppMetaInfo miniAppMetaInfo2 = miniAppFileDao2.metaInfo;
                File metaFile = MiniAppFileManager.getMetaFile(context2, miniAppMetaInfo2.appId, miniAppMetaInfo2.versionCode, RequestType.normal);
                if (metaFile.exists()) {
                    if (BdpTrace.ENABLE) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("appId:");
                        sb2.append(miniAppMetaInfo.appId);
                        sb2.append(" delete old meta");
                        BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(metaFile);
                }
                File parentFile = metaFile.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                try {
                    IOUtils.writeStringToFile(metaFile.getAbsolutePath(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(miniAppFileDao.metaInfo.allData), "utf-8");
                    objectRef.element = miniAppMetaInfo;
                    MiniAppFileDao miniAppFileDao3 = miniAppFileDao;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MiniAppMetaInfo metaInfo = miniAppMetaInfo;
                    miniAppFileDao3.getClass();
                    Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                    miniAppFileDao3.LJ(new ALambdaS39S0100100_11(jCurrentTimeMillis, metaInfo, 0));
                    Context context3 = context;
                    MiniAppMetaInfo miniAppMetaInfo3 = miniAppMetaInfo;
                    String appId = miniAppMetaInfo3.appId;
                    long j = miniAppMetaInfo3.versionCode;
                    Intrinsics.checkNotNullParameter(context3, "context");
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    MiniAppFileManager.LJ(context3, appId, "latest_version_code").set(j);
                    MiniAppFileManager.LJIIZILJ(context, miniAppMetaInfo);
                    BdpTask.Builder builder = new BdpTask.Builder();
                    builder.nonCancel();
                    builder.priority(BdpTask.Priority.V_LOW);
                    builder.runnable(new ALambdaS536S0200000_11(context, miniAppMetaInfo, 20));
                    builder.start();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ap.MiniAppMetaLoader$saveOrReplaceLocalMeta$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    if (BdpTrace.ENABLE) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("appId:");
                        sb3.append(miniAppMetaInfo.appId);
                        sb3.append(" save meta error:");
                        sb3.append(Log.getStackTraceString(e));
                        BdpTrace.appendTrace(StringBuilderCache.release(sb3), null);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(metaFile);
                }
            }
        });
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appId:");
            sb2.append(((MiniAppMetaInfo) aLambdaS587S0200000_11.l1).appId);
            sb2.append(" save meta success, end");
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
        }
        return (MiniAppMetaInfo) objectRef.element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((PluginManager.PluginEntry) aLambdaS587S0200000_11.l1).path);
        sb.append("-frame.js");
        C471770IVg[] c471770IVgArr = {new C471770IVg(true, "webview.js"), new C471770IVg(false, "page-frame.js"), new C471770IVg(true, StringBuilderCache.release(sb))};
        MiniAppSources miniAppSources = MiniAppSources.INSTANCE;
        String str = ((PluginManager.PluginEntry) aLambdaS587S0200000_11.l1).id;
        PluginContext pluginContextLJIIIZ = ((MiniAppFileDao) aLambdaS587S0200000_11.l0).metaInfo.LJIIIZ();
        miniAppSources.getClass();
        return MiniAppSources.LJ(str, pluginContextLJIIIZ, c471770IVgArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppPkgInfo pkgInfo = (MiniAppPkgInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
        PkgReader pkgReaderAndCached = ((MiniAppFileDao) aLambdaS587S0200000_11.l0).getPkgReaderAndCached(pkgInfo);
        ((MiniAppPkgSourcesImpl) aLambdaS587S0200000_11.l1).notifyV8LoadPkg(pkgReaderAndCached);
        String strRelease = "app-service.js";
        if (!pkgInfo.isMain) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pkgInfo.root);
            sb.append("app-service.js");
            strRelease = StringBuilderCache.release(sb);
        }
        if (pkgReaderAndCached.LJII != null) {
            return Chain.Companion.simple(strRelease);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        if (Intrinsics.areEqual(pkgReaderAndCached.getSourceType(), PkgSourceType.Local.INSTANCE)) {
            chainCreate.postOnCPU();
        } else {
            chainCreate.postOnIO();
        }
        return chainCreate.map(new ALambdaS230S1100000_11(pkgReaderAndCached, strRelease, 23));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsRuntime jsRuntime = (JsRuntime) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        String absolutePath = ((PkgReader) aLambdaS587S0200000_11.l0).getPkgFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "pkgLoader.getPkgFile().absolutePath");
        byte[] keySeed = ((PkgReader) aLambdaS587S0200000_11.l0).getPkgInfo().getKeySeed();
        boolean z = false;
        if (keySeed != null && keySeed.length != 0) {
            z = true;
        }
        jsRuntime.notifyLoadSubPkg(absolutePath, z);
        ((MiniAppPkgSourcesImpl) aLambdaS587S0200000_11.l1).reportMiniAppPkgTimeline((PkgReader) aLambdaS587S0200000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!((File) aLambdaS587S0200000_11.l0).exists()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            PkgReader.PkgReuseResult pkgReuseResultLJIIZILJ = ((PkgReader) aLambdaS587S0200000_11.l1).LJIIZILJ();
            ((PkgReader) aLambdaS587S0200000_11.l1).LJIILL = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reuse pkg:");
            sb.append(((PkgReader) aLambdaS587S0200000_11.l1).pkgMd5());
            sb.append(" result=");
            sb.append(pkgReuseResultLJIIZILJ);
            BdpLogger.i("PkgReader", StringBuilderCache.release(sb));
            if (pkgReuseResultLJIIZILJ == PkgReader.PkgReuseResult.REUSE_SUCCESS || pkgReuseResultLJIIZILJ == PkgReader.PkgReuseResult.REUSE_COPY_FAIL) {
                BdpPool.postIOQuickly(new ALambdaS536S0200000_11((PkgReader) aLambdaS587S0200000_11.l1, pkgReuseResultLJIIZILJ, 25));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        C474180Ibt c474180Ibt = new C474180Ibt((Context) aLambdaS587S0200000_11.l0);
        C472490IYa params = (C472490IYa) aLambdaS587S0200000_11.l1;
        Intrinsics.checkNotNullParameter(params, "params");
        if (BaseMetaRequester.Companion.getMetaHostType(c474180Ibt.LIZ) == 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(StringsKt__StringsJVMKt.replace$default("https://ma.zijieapi.com", "https", "http", false, 4, (Object) null));
            sb.append(".boe-gateway.byted.org");
            params.LIZIZ = StringBuilderCache.release(sb);
            params.LIZJ = "/api/apps/template-plugin/meta";
        }
        return c474180Ibt.LIZ(params);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        boolean z = BdpTrace.ENABLE;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("plugin:");
            sb.append(((PluginMetaInfo) aLambdaS587S0200000_11.l1).LIZIZ());
            sb.append(" save meta start");
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        final PluginFileDao pluginFileDao = new PluginFileDao((PluginMetaInfo) aLambdaS587S0200000_11.l1, (Context) aLambdaS587S0200000_11.l0);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final PluginMetaInfo pluginMetaInfo = (PluginMetaInfo) aLambdaS587S0200000_11.l1;
        pluginFileDao.LJFF(new Runnable() { // from class: X.0IVl
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v12, types: [T, com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo] */
            /* JADX WARN: Type inference failed for: r0v14, types: [T, com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo] */
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                File fileLIZIZ = pluginFileDao.LIZIZ();
                if (fileLIZIZ.exists()) {
                    if (BdpTrace.ENABLE) {
                        BdpTrace.appendTrace(O.C("plugin:", pluginMetaInfo.LIZIZ(), " meta exist, end"), null);
                    }
                    objectRef.element = pluginMetaInfo;
                    return;
                }
                File parentFile = fileLIZIZ.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                try {
                    IOUtils.writeStringToFile(fileLIZIZ.getAbsolutePath(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(pluginFileDao.metaInfo.LIZ), "utf-8");
                    objectRef.element = pluginMetaInfo;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.plu.PluginMetaLoader$saveOrReplaceExistMeta$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    if (BdpTrace.ENABLE) {
                        BdpTrace.appendTrace(O.C("plugin:", pluginMetaInfo.LIZIZ(), " save meta error:", Log.getStackTraceString(e)), null);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZIZ);
                }
            }
        });
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("plugin:");
            sb2.append(((PluginMetaInfo) aLambdaS587S0200000_11.l1).LIZIZ());
            sb2.append(" save meta success, end");
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
        }
        return (PluginMetaInfo) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [C, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        Accumulate accumulate = (Accumulate) aLambdaS587S0200000_11.l0;
        accumulate.acc = Integer.valueOf(((Number) accumulate.acc).intValue() + 1);
        if (((Number) ((Accumulate) aLambdaS587S0200000_11.l0).acc).intValue() < ((List) aLambdaS587S0200000_11.l1).size()) {
            ((Accumulate) aLambdaS587S0200000_11.l0).fold();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C478440Iil c478440Iil = (C478440Iil) param.data;
        if (c478440Iil != null) {
            JSONObject jSONObject = new JSONObject();
            MiniAppPlatformServiceImpl miniAppPlatformServiceImpl = (MiniAppPlatformServiceImpl) aLambdaS587S0200000_11.l1;
            jSONObject.put("code", c478440Iil.LIZ.LIZIZ);
            jSONObject.put("anonymousCode", c478440Iil.LIZ.LIZJ);
            jSONObject.put("isLogin", c478440Iil.LIZ.LIZ);
            Lazy<JSONObject> lazy = com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester.LIZIZ;
            BdpAppContext appContext = miniAppPlatformServiceImpl.getAppContext();
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            if (C478450Iim.LIZ(appContext)) {
                jSONObject.put("cloudCode", c478440Iil.LIZ.LJII);
                jSONObject.put("cloudAnonymousCode", c478440Iil.LIZ.LJIIIIZZ);
                throw null;
            }
            throw null;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C0J6U c0j6u = (C0J6U) param.data;
        if (c0j6u != null) {
            SimpleDataFetchListener simpleDataFetchListener = (SimpleDataFetchListener) aLambdaS587S0200000_11.l0;
            DataFetchResult.Companion companion = DataFetchResult.Companion;
            c0j6u.LJII = ((DeviceInfoService) ((UserInfoManager) aLambdaS587S0200000_11.l1).getAppContext().getService(DeviceInfoService.class)).getRealtimeDeviceInfo().getDeviceId();
            simpleDataFetchListener.onCompleted(companion.createOK(c0j6u));
        } else {
            ((SimpleDataFetchListener) aLambdaS587S0200000_11.l0).onCompleted(NetResultHelper.convertDataServerError(param.errInfo));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult loginResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(loginResult, "loginResult");
        C478440Iil c478440Iil = (C478440Iil) loginResult.data;
        if (c478440Iil != null) {
            AwemeCloudRequester awemeCloudRequester = new AwemeCloudRequester(((AwemeCloudRequester) aLambdaS587S0200000_11.l1).LIZ);
            C478470Iio c478470Iio = c478440Iil.LIZ;
            String str = c478470Iio.LJII;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = c478470Iio.LJIIIIZZ;
            if (str3 != null) {
                str2 = str3;
            }
            awemeCloudRequester.LIZLLL(str, str2, true);
        } else {
            BdpLogger.i("AwemeCloudRequester", "open platform login fail");
            AwemeCloudRequester.LJ((AwemeCloudRequester) aLambdaS587S0200000_11.l1, com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType.LoginFail, ((NetResult) aLambdaS587S0200000_11.l0).errInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        final AuthorizeEventManager authorizeEventManager = ((AuthorizationService) ((GetIdentityInfoApiHandler) aLambdaS587S0200000_11.l1).LIZ.getService(AuthorizationService.class)).getAuthorizeEventManager();
        ((AuthorizationService) ((GetIdentityInfoApiHandler) aLambdaS587S0200000_11.l1).LIZ.getService(AuthorizationService.class)).getAuthorizeManager().requestBdpAppPermission((AppPermissionRequest) aLambdaS587S0200000_11.l0, new AppAuthorizeCallback() { // from class: X.0JWu
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.IDENTITY_INFO.getPermissionId());
                puppetValueSuspendChain.resume(AuthDenyError.INSTANCE);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                authorizeEventManager.reportAppPermissionSuccess(MiniAppPermissions.IDENTITY_INFO.getPermissionId());
                puppetValueSuspendChain.resume(null);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                authorizeEventManager.reportAppPermissionAuthDeny(MiniAppPermissions.IDENTITY_INFO.getPermissionId());
                if (result.isPrivacyScopeBeyondError()) {
                    puppetValueSuspendChain.resume(PrivacyScopeBeyondError.INSTANCE);
                } else if (result.isPrivacyAuthDeny()) {
                    puppetValueSuspendChain.resume(PrivacyAuthDenyError.INSTANCE);
                } else {
                    puppetValueSuspendChain.resume(AuthDenyError.INSTANCE);
                }
            }
        }, null);
        return (NotThrowException) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult<C475990Ieo> param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        if (((FavoriteService.AddFavoriteConfig) aLambdaS587S0200000_11.l0).getNotifyResult()) {
            ((FavoriteServiceImpl) aLambdaS587S0200000_11.l1).addFavNotifyUserResult((FavoriteService.AddFavoriteConfig) aLambdaS587S0200000_11.l0, param);
        }
        C475990Ieo c475990Ieo = param.data;
        if (c475990Ieo != null) {
            return DataFetchResult.Companion.createOK(new FavoriteService.AddFavoriteResult(c475990Ieo.LIZ.LIZ, c475990Ieo.LIZIZ));
        }
        return ((FavoriteServiceImpl) aLambdaS587S0200000_11.l1).transToFailResult(param.errInfo, new ALambdaS842S0100000_11(param, (NetResult<C475990Ieo>) 219));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        List<MetaInfo> list = (List) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (list != null) {
            BdpLogger.i("_MG_MGBoxFileIPCUtil", "requestAppInfo: succeed");
            JSONObject jSONObject = new JSONObject();
            for (MetaInfo metaInfo : list) {
                jSONObject.put(metaInfo.appId, com.bytedance.bdp.app.miniapp.se.game.MGUtil.meteInfo2Str(metaInfo, null));
            }
            ((JSONObject) aLambdaS587S0200000_11.l1).put("targetInfoMap", jSONObject);
            ((MGDataManager) aLambdaS587S0200000_11.l0).initReadContent((JSONObject) aLambdaS587S0200000_11.l1);
        } else {
            BdpLogger.w("_MG_MGBoxFileIPCUtil", "requestAppInfo: failed.");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C479520IkV c479520IkV = (C479520IkV) param.data;
        if (c479520IkV == null) {
            return new NetResult(null, param.headers, param.errInfo);
        }
        ((ShareRequester) aLambdaS587S0200000_11.l1).LJIIZILJ((ShareInfoModel) aLambdaS587S0200000_11.l0, c479520IkV);
        ShareInfoModel shareInfoModel = (ShareInfoModel) aLambdaS587S0200000_11.l0;
        Map<String, String> map2 = param.headers;
        int i = (int) c479520IkV.LIZ;
        String str = c479520IkV.LIZJ;
        if (str == null) {
            str = "";
        }
        return new NetResult(shareInfoModel, map2, new ErrorInfo(i, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C479510IkU c479510IkU = (C479510IkU) param.data;
        if (c479510IkU == null) {
            return new NetResult(null, param.headers, param.errInfo);
        }
        ShareRequester shareRequester = (ShareRequester) aLambdaS587S0200000_11.l1;
        ShareInfoModel shareInfoModel = (ShareInfoModel) aLambdaS587S0200000_11.l0;
        long j = c479510IkU.LIZ;
        C479500IkT c479500IkT = new C479500IkT(c479510IkU.LIZIZ.LIZ);
        C479490IkS c479490IkS = c479510IkU.LIZIZ;
        c479500IkT.LIZ = c479490IkS.LIZIZ;
        c479500IkT.LIZIZ = c479490IkS.LIZJ;
        c479500IkT.LIZJ = c479490IkS.LIZLLL;
        c479500IkT.LIZLLL = c479490IkS.LJ;
        c479500IkT.LJ = c479490IkS.LJFF;
        c479500IkT.LJFF = c479490IkS.LJI;
        c479500IkT.LJI = c479490IkS.LJII;
        c479500IkT.LJII = c479490IkS.LJIIIIZZ;
        C479520IkV c479520IkV = new C479520IkV(j, c479500IkT, c479510IkU.LIZJ);
        c479520IkV.LIZJ = c479510IkU.LIZLLL;
        shareRequester.LJIIZILJ(shareInfoModel, c479520IkV);
        ShareInfoModel shareInfoModel2 = (ShareInfoModel) aLambdaS587S0200000_11.l0;
        Map<String, String> map2 = param.headers;
        int i = (int) c479510IkU.LIZ;
        String str = c479510IkU.LIZLLL;
        if (str == null) {
            str = "";
        }
        return new NetResult(shareInfoModel2, map2, new ErrorInfo(i, str));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws SuspendEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Bundle userInfo = ((MainCustomIpcProvider) HostProcessHelper.getProvider(MainCustomIpcProvider.class)).getUserInfo(((C1807840x2J) aLambdaS587S0200000_11.l1).LIZ.getAppInfo().getAppId());
        if (userInfo == null || !userInfo.getBoolean("isLogin")) {
            final PuppetValue puppetValueSuspendChain = map.suspendChain();
            ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).login((Activity) aLambdaS587S0200000_11.l0, null, new BdpLoginCallback() { // from class: X.0JMz
                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onSuccess(BdpUserInfo userInfo2) {
                    Intrinsics.checkNotNullParameter(userInfo2, "userInfo");
                    puppetValueSuspendChain.resume(Boolean.TRUE);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onCancel(String errorCode, String msg) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    puppetValueSuspendChain.resume(Boolean.FALSE);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onFail(String errorCode, String msg) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    puppetValueSuspendChain.resume(Boolean.FALSE);
                }
            }, ((C1807840x2J) aLambdaS587S0200000_11.l1).LIZ.getAppInfo().getAppId());
            puppetValueSuspendChain.suspend();
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.bytedance.bdp.appbase.chain.Chain] */
    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Accumulate accumulate = new Accumulate(aLambdaS587S0200000_11.l1);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? map2 = Chain.Companion.create().map(new ALambdaS172S0400000_11((Function3) aLambdaS587S0200000_11.l0, (Function3<? super Flow, ? super Accumulate, ? super Accumulate<C>, Chain<N>>) map, (Flow) obj2, accumulate, 19)).catchJava(FoldEvent.class, new C473350IaY(new ALambdaS948S0100000_11(accumulate, CameraPositionSearchWaitTime.DEFAULT))).map(new ALambdaS587S0200000_11(accumulate, objectRef, 84));
        objectRef.element = map2;
        map.LIZIZ(map2);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Throwable {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AbsentValue.Value valueLIZ = ((AbsentValue) aLambdaS587S0200000_11.l0).LIZ(new ALambdaS484S0200000_11(map, (Flow) objectRef, 2), false);
        PuppetValue puppetValue = (PuppetValue) objectRef.element;
        if (puppetValue != null) {
            return puppetValue.suspend();
        }
        if (valueLIZ != null) {
            return valueLIZ.getV();
        }
        try {
            map.LIZIZ(((Chain) ((Function2) aLambdaS587S0200000_11.l1).invoke(map, obj2)).certain(new ALambdaS998S0100000_11((AbsentValue) aLambdaS587S0200000_11.l0, 12)));
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.cha5.Chain$joinIfAbsent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((AbsentValue) aLambdaS587S0200000_11.l0).setError(th);
            Throwable error = ((AbsentValue) aLambdaS587S0200000_11.l0).getError();
            if (error != null) {
                throw error;
            }
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(MiniAppFileDao miniAppFileDao, MiniAppPkgSourcesImpl miniAppPkgSourcesImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.l1 = miniAppPkgSourcesImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        boolean z;
        Flow map = (Flow) obj;
        MiniAppMetaInfo newMetaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        ((MiniAppMetaInfo) aLambdaS587S0200000_11.l0).setAsyncUpdateMeta(newMetaInfo);
        Application application = ((InteractionGameLaunchScheduler) aLambdaS587S0200000_11.l1).getMApp().a;
        Intrinsics.checkNotNullExpressionValue(application, "mApp.applicationContext");
        if (MiniAppMetaLoader.checkMetaValid(application, newMetaInfo) != null) {
            Chain.Companion.simple(Unit.INSTANCE);
        }
        if (((MiniAppMetaInfo) aLambdaS587S0200000_11.l0).versionCode != newMetaInfo.versionCode) {
            z = true;
        } else {
            z = false;
        }
        C484670Iso mApp = ((InteractionGameLaunchScheduler) aLambdaS587S0200000_11.l1).getMApp();
        boolean zAreEqual = Intrinsics.areEqual(((MiniAppMetaInfo) aLambdaS587S0200000_11.l0).version, newMetaInfo.version);
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS587S0200000_11.l0;
        C482310Ip0.LJJJJLI(mApp, zAreEqual, miniAppMetaInfo.version, miniAppMetaInfo.versionCode);
        try {
            IApiRuntime apiRuntime = ((CpApiService) ((InteractionGameLaunchScheduler) aLambdaS587S0200000_11.l1).getMApp().getService(CpApiService.class)).getApiRuntime();
            JsRuntimeService jsRuntimeService = (JsRuntimeService) ((InteractionGameLaunchScheduler) aLambdaS587S0200000_11.l1).getMApp().getService(JsRuntimeService.class);
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            OnCheckForUpdateApiInvokeParamBuilder onCheckForUpdateApiInvokeParamBuilderCreate = OnCheckForUpdateApiInvokeParamBuilder.create();
            onCheckForUpdateApiInvokeParamBuilderCreate.hasUpdate(Boolean.valueOf(z));
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onCheckForUpdateApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …                 .build()");
            jsRuntimeService.handleApiInvoke(companion.create(apiRuntime, "onCheckForUpdate", bdpCpApiInvokeParamBuild).build());
        } catch (Exception e) {
            BdpLogger.e("onCheckForUpdate", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        MiniAppFileDao it = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        Intrinsics.checkNotNullParameter(it, "it");
        C472300IXh c472300IXh = C472290IXg.LIZ;
        C472300IXh c472300IXhLIZIZ = C472290IXg.LIZIZ((MiniAppFileDao) aLambdaS587S0200000_11.l1);
        MiniAppFileDao fileDao = (MiniAppFileDao) aLambdaS587S0200000_11.l1;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        C472300IXh c472300IXhLIZIZ2 = C472290IXg.LIZIZ(fileDao);
        int i = c472300IXhLIZIZ2.LIZ;
        GameEngineVersion gameEngineVersion = GameEngineVersion.Unity2019_4_4_LTS;
        if (i < gameEngineVersion.getEngineCode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid engineCode: ");
            sb.append(c472300IXhLIZIZ2.LIZ);
            sb.append(", using default engineCode: ");
            sb.append(C472290IXg.LIZIZ.LIZ);
            BdpLogger.w("StarkEngineManager", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init StarkEngineManager ");
            sb2.append(c472300IXhLIZIZ2.LIZ);
            BdpLogger.i("StarkEngineManager", StringBuilderCache.release(sb2));
            if (c472300IXhLIZIZ2.LIZIZ == GameEngine.UnityInstantGame && C472330IXk.LIZLLL(fileDao)) {
                BdpLogger.d("StarkEngineManager", "IG本地调试强行用SinglePackagePipeline");
                GameEngine gameEngine = GameEngine.Unity;
                Intrinsics.checkNotNullParameter(gameEngine, "<set-?>");
                c472300IXhLIZIZ2.LIZIZ = gameEngine;
                c472300IXhLIZIZ2.LIZJ = gameEngineVersion;
                c472300IXhLIZIZ2.LIZ = gameEngineVersion.getEngineCode();
            }
            C472290IXg.LIZIZ = c472300IXhLIZIZ2;
        }
        StarkInitializer.INSTANCE.initWhenMetaReady((MiniAppFileDao) aLambdaS587S0200000_11.l1, c472300IXhLIZIZ, false);
        return ((JscCoreService) ((BdpAppContext) aLambdaS587S0200000_11.l0).getService(JscCoreService.class)).bindJscBindMeta();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        boolean zAreEqual;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.i("UnityWebGlEngine", "loadWebGLBundlesScript start");
        ((UnityJsEngine) aLambdaS587S0200000_11.l1).loadingView.updateGameLoadProgress(WebGlGameLoadingState.LOAD_BUNDLES_START.getProgress());
        StarkWebGLPackage webGLPackage = ((UnityJsModel) aLambdaS587S0200000_11.l0).getWebGLPackage();
        if (webGLPackage != null) {
            zAreEqual = Intrinsics.areEqual(webGLPackage.getUsingPackageUrl(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual || !((UnityJsModel) aLambdaS587S0200000_11.l0).getWebglEnv()) {
            return null;
        }
        StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
        String appId = ((UnityJsEngine) aLambdaS587S0200000_11.l1).appContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String strLIZIZ = C480980Imr.LIZIZ(starkWebGLPaths.getPackageDir(appId, ((UnityJsEngine) aLambdaS587S0200000_11.l1).appContext.getAppInfo().getVersionType().name(), ((UnityJsEngine) aLambdaS587S0200000_11.l1).appContext.getAppInfo().getVersion()), "scwebgl-bundles.js");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load webgl bundles file from ");
        sb.append(strLIZIZ);
        sb.append("...");
        BdpLogger.d("UnityWebGlEngine", StringBuilderCache.release(sb));
        File file = new File(strLIZIZ);
        if (!file.isFile()) {
            return null;
        }
        BdpLogger.d("UnityWebGlEngine", "eval scwebgl-bundles.js...");
        TMGRuntime tMGRuntime = ((UnityJsEngine) aLambdaS587S0200000_11.l1).jsRuntime;
        if (tMGRuntime == null) {
            return null;
        }
        String string = file.toURI().toString();
        Intrinsics.checkNotNullExpressionValue(string, "srcFile.toURI().toString()");
        Chain<Throwable> chainExeJsFileIfNot = tMGRuntime.exeJsFileIfNot(string, null, false, null);
        if (chainExeJsFileIfNot == null) {
            return null;
        }
        return chainExeJsFileIfNot.getOrNull();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws NumberFormatException {
        int i;
        Object obj3;
        Throwable err = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(err, "err");
        String routeId = ((BdpStartUpParam) aLambdaS587S0200000_11.l1).getRouteId();
        Intrinsics.checkNotNullExpressionValue(routeId, "startUpParam.routeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#openGameView (catch error) routeId=");
        sb.append(routeId);
        BdpLogger.e("MiniGameStartUpManager", StringBuilderCache.release(sb), err);
        String message = err.getMessage();
        if (message == null) {
            message = "unknown error";
        }
        if (err instanceof ErrorCodeEvent) {
            ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) err;
            String code = errorCodeEvent.errorCode.getCode();
            Intrinsics.checkNotNullExpressionValue(code, "err.errorCode.code");
            i = Integer.parseInt(code);
            message = errorCodeEvent.detailMsg;
            if (StringsKt__StringsKt.isBlank(message)) {
                message = errorCodeEvent.errorCode.getDesc();
                Intrinsics.checkNotNullExpressionValue(message, "err.errorCode.desc");
            }
        } else {
            i = -1;
        }
        BdpPageTimelineService bdpPageTimelineService = (BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class);
        BdpLoadFailedType.OtherFailed otherFailed = BdpLoadFailedType.OtherFailed.INSTANCE;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", i);
            Result.m1866constructorimpl(jSONObject);
            obj3 = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.co.MiniGameStartUpManager$openMiniGameView$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj3 = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj3);
        Object obj4 = obj3;
        if (zM1872isFailureimpl) {
            obj4 = null;
        }
        bdpPageTimelineService.loadFailed(routeId, otherFailed, message, (JSONObject) obj4);
        BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) aLambdaS587S0200000_11.l0;
        if (bdpAppStatusListener == null) {
            return null;
        }
        bdpAppStatusListener.onLaunchFinish(i, message, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (iIntValue != 0) {
            switch (iIntValue) {
                case 21101:
                    ((OperateGameLiveApiHandler) aLambdaS587S0200000_11.l1).callbackUnsupported();
                    break;
                case 21102:
                    ((OperateGameLiveApiHandler) aLambdaS587S0200000_11.l1).callbackNonManual();
                    break;
                case 21103:
                    OperateGameLiveApiHandler operateGameLiveApiHandler = (OperateGameLiveApiHandler) aLambdaS587S0200000_11.l1;
                    if (Intrinsics.areEqual("start", ((AbsOperateGameLiveApiHandler.ParamParser) aLambdaS587S0200000_11.l0).type)) {
                        str = "started";
                    } else {
                        str = "stopped";
                    }
                    operateGameLiveApiHandler.callbackUseless(str);
                    break;
                case 21104:
                    ((OperateGameLiveApiHandler) aLambdaS587S0200000_11.l1).callbackDenied(((AbsOperateGameLiveApiHandler.ParamParser) aLambdaS587S0200000_11.l0).type);
                    break;
                default:
                    ((OperateGameLiveApiHandler) aLambdaS587S0200000_11.l1).callbackFailed(((AbsOperateGameLiveApiHandler.ParamParser) aLambdaS587S0200000_11.l0).type, String.valueOf(iIntValue));
                    break;
            }
        } else {
            OperateGameLiveApiHandler operateGameLiveApiHandler2 = (OperateGameLiveApiHandler) aLambdaS587S0200000_11.l1;
            AbsOperateGameLiveApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsOperateGameLiveApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.isLiving(Boolean.valueOf(zBooleanValue));
            operateGameLiveApiHandler2.callbackOk(callbackParamBuilderCreate.build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String str;
        Flow map = (Flow) obj;
        String entry = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(entry, "entry");
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "after download js env");
        UnityNativeGameAbility unityNativeGameAbility = (UnityNativeGameAbility) aLambdaS587S0200000_11.l1;
        BdpAppContext appContext = ((UnityNativeGameAbility) aLambdaS587S0200000_11.l1).getAppContext();
        MiniAppFileDao fileDao = ((UnityNativeGameAbility) aLambdaS587S0200000_11.l1).getFileDao();
        UnityNativeGameAbility unityNativeGameAbility2 = (UnityNativeGameAbility) aLambdaS587S0200000_11.l1;
        unityNativeGameAbility.unityJsEngine = new UnityJsEngine(appContext, fileDao, unityNativeGameAbility2.rootView, unityNativeGameAbility2.getLaunchData());
        UnityJsModel unityJsModel = new UnityJsModel();
        StarkLocations starkLocations = (StarkLocations) aLambdaS587S0200000_11.l0;
        unityJsModel.setIndex(C480980Imr.LIZIZ(StarkWebGLPaths.INSTANCE.getJsCoreDir(), entry));
        unityJsModel.setWebglEnv(false);
        if (starkLocations != null) {
            str = starkLocations.apkPath;
        } else {
            str = null;
        }
        unityJsModel.setNativeApkPath(str);
        UnityJsEngine unityJsEngine = ((UnityNativeGameAbility) aLambdaS587S0200000_11.l1).unityJsEngine;
        if (unityJsEngine == null) {
            return null;
        }
        unityJsEngine.initJsEngine(unityJsModel, false, new LinkedHashMap(), AFLambdaS424S0000000_11.get$arr$(BuildConfig.VERSION_CODE), new ALambdaS948S0100000_11((UnityNativeGameAbility) aLambdaS587S0200000_11.l1, 298), new ALambdaS948S0100000_11((UnityNativeGameAbility) aLambdaS587S0200000_11.l1, 299), AFLambdaS364S0000000_11.get$arr$(51));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        Boolean boolValueOf;
        String strOptString;
        Flow map = (Flow) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        AbstractC484120Irv.Companion.getClass();
        String str = AbstractC484120Irv.TAG;
        BdpLogger.i(str, "config env start");
        JSONArray jSONArrayOptJSONArray = null;
        if (!zBooleanValue) {
            ((UnityNativeGameAbility) aLambdaS587S0200000_11.l1).jsConfigResult.setValueIfAbsent(new Pair<>(Boolean.FALSE, null));
        } else {
            BdpLogger.i(str, "writeNativeGameJsConfigFile");
            JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mgl_unity_native_jscall_flag");
            if (jSONObjectLIZIZ != null) {
                boolValueOf = Boolean.valueOf(jSONObjectLIZIZ.optBoolean("nativeCallJsFlag"));
            } else {
                boolValueOf = null;
            }
            JSONObject jSONObjectLIZIZ2 = C472780IZd.LIZIZ("mgl_unity_native_jscall_flag");
            if (jSONObjectLIZIZ2 != null) {
                strOptString = jSONObjectLIZIZ2.optString("unitySDKVersion");
            } else {
                strOptString = null;
            }
            JSONObject jSONObjectLIZIZ3 = C472780IZd.LIZIZ("mgl_unity_native_jscall_exceptapilist");
            if (jSONObjectLIZIZ3 != null) {
                jSONArrayOptJSONArray = jSONObjectLIZIZ3.optJSONArray("exceptApiList");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("nativeCallJsFlag", boolValueOf).put("exceptApiList", jSONArrayOptJSONArray).put("unitySDKVersion", strOptString);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
            C480910Imk.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            BdpLogger.i(str, "before download js env");
            UnityWebGLResLoader unityWebGLResLoader = UnityWebGLResLoader.INSTANCE;
            Application hostApplication = HostAppInfoUtil.getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
            unityWebGLResLoader.tryDownloadUnityJsCore(hostApplication).map(new ALambdaS587S0200000_11((UnityNativeGameAbility) aLambdaS587S0200000_11.l1, (StarkLocations) aLambdaS587S0200000_11.l0, 135)).start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        Throwable err = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(err, "err");
        BdpLogger.e("InteractGameStartUpManager", "launch app", err);
        ExceptionUtils.reportCustomException(null, (SchemaInfo) aLambdaS587S0200000_11.l1, null, "InteractGameStartUpManager_doOnMainProcessBeforeColdLaunch_prepareLaunch", err, null);
        final Application application = (Application) aLambdaS587S0200000_11.l0;
        String code = ErrorCode.MAIN.START_MINI_APP_ERROR.getCode();
        if (ProcessUtil.isMainProcess(application)) {
            BdpLogger.e("InteractGameStartUpManager", "showLoadFailDialog fail", new Throwable());
            BdpLogger.e("InteractGameStartUpManager", "errorCode:", code, "errMsg:", "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", 5000);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "");
            jSONObject.put("errCode2", code);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "");
            jSONObject2.put("errCode2", code);
            AppBrandMonitor.event(null, null, null, "mp_start_error", jSONObject, null, jSONObject2);
            final StringBuilder sb = new StringBuilder();
            sb.append(ResUtils.getString(R.string.__res_0x7f1159e7));
            sb.append(code);
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0InR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context = application;
                    if (context == null) {
                        return;
                    }
                    if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                        builder.setParams(null);
                        builder.setTitle(null);
                        builder.setContent(sb.toString());
                        builder.showCancel(false);
                        builder.setCancelText(null);
                        builder.setCancelColor(null);
                        builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f11598c));
                        builder.setConfirmColor(null);
                        BdpModalConfig bdpModalConfigBuild = builder.build();
                        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
                        Activity activity = (Activity) application;
                        Intrinsics.checkNotNull(activity);
                        bdpHostBaseUIService.showModal(activity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: X.0InS
                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final void onCancelClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final void onConfirmClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onConfirmClickWithContent(String str) {
                                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onShow() {
                                BdpShowModalCallback.CC.$default$onShow(this);
                            }
                        });
                        return;
                    }
                    ToastManager globalInstance = ToastManager.Companion.getGlobalInstance();
                    Context context2 = application;
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "errMsg.toString()");
                    globalInstance.showToast(context2, string);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadTaskId:");
        sb.append(((UnityGamePreloadTask) aLambdaS587S0200000_11.l1).taskId);
        sb.append(" start run appId");
        UnityGamePreloadTask unityGamePreloadTask = (UnityGamePreloadTask) aLambdaS587S0200000_11.l1;
        BdpLogger.i("UnityGamePreloadTask", StringBuilderCache.release(sb), ((UnityGamePreloadTask) aLambdaS587S0200000_11.l1).schemaInfo.getAppId(), " triggerType:", unityGamePreloadTask.triggerType, "priority:", Integer.valueOf(unityGamePreloadTask.priority));
        ((Ref.LongRef) aLambdaS587S0200000_11.l0).element = SystemClock.uptimeMillis();
        ((UnityGamePreloadTask) aLambdaS587S0200000_11.l1).setTaskFlow(join);
        UnityGamePreloadTask unityGamePreloadTask2 = (UnityGamePreloadTask) aLambdaS587S0200000_11.l1;
        synchronized (join) {
            if (unityGamePreloadTask2.isPause()) {
                unityGamePreloadTask2.setPause(false);
                unityGamePreloadTask2.stateListener.onPreloadResume(unityGamePreloadTask2);
            } else {
                unityGamePreloadTask2.stateListener.onPreloadStart(unityGamePreloadTask2);
                TeaEvent.INSTANCE.miniAppPreloadPkgStart(unityGamePreloadTask2.schemaInfo, unityGamePreloadTask2.extraParams.extraMap);
            }
        }
        final UnityGamePreloadTask unityGamePreloadTask3 = (UnityGamePreloadTask) aLambdaS587S0200000_11.l1;
        join.put("__PkgLoadProcessCallback", new PkgLoadProcessCallback() { // from class: com.bytedance.minigame.preload.UnityGamePreloadTask$getTask$1$2
            @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback
            public void progress(long j, long j2, PkgInfo pkgInfo) {
                Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
                int iMax = Math.max(0, (int) Math.min(100.0f, (j2 / j) * 100));
                UnityGamePreloadTask unityGamePreloadTask4 = unityGamePreloadTask3;
                unityGamePreloadTask4.stateListener.onPreloadProgress(unityGamePreloadTask4, iMax);
            }
        });
        UnityGamePreloadTask unityGamePreloadTask4 = (UnityGamePreloadTask) aLambdaS587S0200000_11.l1;
        MiniAppMetaInfo miniAppMetaInfo = unityGamePreloadTask4.inputMetaInfo;
        if (miniAppMetaInfo != null) {
            return Chain.Companion.simple(miniAppMetaInfo);
        }
        return MiniAppMetaLoader.loadUsableLocalMeta(unityGamePreloadTask4.context, unityGamePreloadTask4.schemaInfo.getAppId(), TriggerType.normal);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        String str;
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
            String str2 = loginMiniAppModel.data.session;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            ((SimpleDataFetchListener) aLambdaS587S0200000_11.l0).onCompleted(DataFetchResult.Companion.createOK(new com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.LoginPlatformResult(str2, jSONObject)));
            if ((loginMiniAppModel.data.cloudCode != null && (!StringsKt__StringsKt.isBlank(r0))) || ((str = loginMiniAppModel.data.cloudAnonymousCode) != null && (!StringsKt__StringsKt.isBlank(str)))) {
                BdpAppContext appContext = ((InteractPlatformServiceImpl) aLambdaS587S0200000_11.l1).getAppContext();
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                com.minigame.merge.interactgame.cloud.AwemeCloudRequester awemeCloudRequester = new com.minigame.merge.interactgame.cloud.AwemeCloudRequester(appContext);
                LoginMiniAppModel.DataModel dataModel = loginMiniAppModel.data;
                String str4 = dataModel.cloudCode;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = dataModel.cloudAnonymousCode;
                if (str5 != null) {
                    str3 = str5;
                }
                awemeCloudRequester.LIZ(str4, str3, false);
            }
        } else {
            ((SimpleDataFetchListener) aLambdaS587S0200000_11.l0).onCompleted(NetResultHelper.convertDataServerError(param.errInfo));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z2 = true;
        if (it.errInfo.errCode == DefLocalErrorCode.success.code) {
            z = true;
        } else {
            z = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestSubscribeFeedStatus failed, errCode=");
            sb.append(it.errInfo.errCode);
            sb.append(", errMsg=");
            sb.append(it.errInfo.msg);
            BdpLogger.i("SubscribeFeedCardService", StringBuilderCache.release(sb));
        }
        if (!z) {
            if (!NetUtil.isNetworkAvailable(((SubscribeFeedServiceImpl) aLambdaS587S0200000_11.l1).getAppContext().getCurrentActivity())) {
                ((Function3) aLambdaS587S0200000_11.l0).invoke(Boolean.FALSE, 8, "");
            } else {
                ((Function3) aLambdaS587S0200000_11.l0).invoke(Boolean.FALSE, 9, it.errInfo.msg);
            }
        } else {
            Function3 function3 = (Function3) aLambdaS587S0200000_11.l0;
            SubscribeFeedStatusModel subscribeFeedStatusModel = (SubscribeFeedStatusModel) it.data;
            if (subscribeFeedStatusModel == null || !subscribeFeedStatusModel.isSubscribe()) {
                z2 = false;
            }
            function3.invoke(Boolean.valueOf(z2), 0, "");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        boolean z;
        Boolean boolValueOf;
        String popupPicUrl;
        boolean z2;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.errInfo.errCode == DefLocalErrorCode.success.code) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestSubscribeFeedAbility failed, errCode=");
            sb.append(it.errInfo.errCode);
            sb.append(", errMsg=");
            sb.append(it.errInfo.msg);
            BdpLogger.i("SubscribeFeedCardService", StringBuilderCache.release(sb));
            if (!NetUtil.isNetworkAvailable(((SubscribeFeedServiceImpl) aLambdaS587S0200000_11.l1).getAppContext().getCurrentActivity())) {
                ((C0JDC) aLambdaS587S0200000_11.l0).onDialogShowResult(8, "");
            } else {
                ErrorInfo errorInfo = it.errInfo;
                if (errorInfo.errCode == 28006035) {
                    ((C0JDC) aLambdaS587S0200000_11.l0).onDialogShowResult(0, "");
                } else {
                    ((C0JDC) aLambdaS587S0200000_11.l0).onDialogShowResult(9, errorInfo.msg);
                }
            }
            map.cancel();
            return null;
        }
        SubscribeFeedTemplateModel subscribeFeedTemplateModel = (SubscribeFeedTemplateModel) it.data;
        if (subscribeFeedTemplateModel != null) {
            if (!TextUtils.isEmpty(subscribeFeedTemplateModel.getPopupContent()) && !TextUtils.isEmpty(subscribeFeedTemplateModel.getPopupPicUrl())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            ((C0JDC) aLambdaS587S0200000_11.l0).onDialogShowResult(9, "request template error");
            map.cancel();
            return null;
        }
        BdpLogger.i("SubscribeFeedCardService", "requestSubscribeFeedSettings success");
        SubscribeFeedServiceImpl subscribeFeedServiceImpl = (SubscribeFeedServiceImpl) aLambdaS587S0200000_11.l1;
        SubscribeFeedTemplateModel subscribeFeedTemplateModel2 = (SubscribeFeedTemplateModel) it.data;
        if (subscribeFeedTemplateModel2 != null && (popupPicUrl = subscribeFeedTemplateModel2.getPopupPicUrl()) != null) {
            str = popupPicUrl;
        }
        subscribeFeedServiceImpl.preloadSnapshotCover(str);
        return (SubscribeFeedTemplateModel) it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        JscCoreService jscCoreService = (JscCoreService) aLambdaS587S0200000_11.l1;
        jscCoreService.mJsc.logInfo(jscCoreService.getTAG(), "create game appLaunchData");
        JSONObject query = ((SchemaInfo) aLambdaS587S0200000_11.l0).getQuery();
        if (query == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(query)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        OnAppLaunchApiInvokeParamBuilder onAppLaunchApiInvokeParamBuilderCreate = OnAppLaunchApiInvokeParamBuilder.create();
        onAppLaunchApiInvokeParamBuilderCreate.path("");
        onAppLaunchApiInvokeParamBuilderCreate.query(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        onAppLaunchApiInvokeParamBuilderCreate.scene(((SchemaInfo) aLambdaS587S0200000_11.l0).getScene());
        onAppLaunchApiInvokeParamBuilderCreate.subScene(((SchemaInfo) aLambdaS587S0200000_11.l0).getSubScene());
        String shareTicket = ((SchemaInfo) aLambdaS587S0200000_11.l0).getShareTicket();
        if (shareTicket == null) {
            shareTicket = "";
        }
        onAppLaunchApiInvokeParamBuilderCreate.shareTicket(shareTicket);
        onAppLaunchApiInvokeParamBuilderCreate.group_id(((DiversionTool) ((JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(DiversionTool.class)).getGroupId());
        onAppLaunchApiInvokeParamBuilderCreate.aweme_uid(((DiversionTool) ((JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(DiversionTool.class)).getAwemeId());
        onAppLaunchApiInvokeParamBuilderCreate.refererInfo(C476400IfT.LIZ((SchemaInfo) aLambdaS587S0200000_11.l0));
        onAppLaunchApiInvokeParamBuilderCreate.originStartPage("");
        onAppLaunchApiInvokeParamBuilderCreate.extra(((JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getAppInfo().getExtraJson());
        return onAppLaunchApiInvokeParamBuilderCreate.build().toJson().toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS587S0200000_11.l1;
        Object obj3 = miniGameLiveCastWrapper.LJIIIZ;
        Function0 function0 = (Function0) aLambdaS587S0200000_11.l0;
        synchronized (obj3) {
            if (miniGameLiveCastWrapper.LJIIIIZZ.compareTo(com.minigame.merge.miniapp.livecast.core.LiveCastStatus.PAUSED) >= 0) {
                String str = miniGameLiveCastWrapper.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("live cast has been paused status:");
                sb.append(miniGameLiveCastWrapper.LJIIIIZZ.getValue());
                sb.append(" callback:");
                sb.append(function0);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                if (function0 != null) {
                }
                return Chain.Companion.simple(new IllegalStateException("live cast has been paused"));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pauseScreencast status:");
            sb2.append(((MiniGameLiveCastWrapper) aLambdaS587S0200000_11.l1).LJIIIIZZ.getValue());
            sb2.append(" callback:");
            sb2.append((Function0) aLambdaS587S0200000_11.l0);
            BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb2));
            return ((MiniGameLiveCastWrapper) aLambdaS587S0200000_11.l1).LIZIZ.LIZJ().map(new ALambdaS948S0100000_11((MiniGameLiveCastWrapper) aLambdaS587S0200000_11.l1, 447));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String screenOrientation;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        DefaultShareInfoModel defaultShareInfoModel = (DefaultShareInfoModel) param.data;
        if (defaultShareInfoModel == null) {
            return new NetResult(null, param.headers, param.errInfo);
        }
        com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester shareRequester = (com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS587S0200000_11.l1;
        com.minigame.merge.option.share.ShareInfoModel shareInfoModel = (com.minigame.merge.option.share.ShareInfoModel) aLambdaS587S0200000_11.l0;
        shareRequester.getClass();
        DefaultShareInfoModel.DataModel dataModel = defaultShareInfoModel.data;
        if (!TextUtils.isEmpty(dataModel.title)) {
            shareInfoModel.title = dataModel.title;
        }
        if (!TextUtils.isEmpty(dataModel.description)) {
            shareInfoModel.desc = dataModel.description;
        }
        if (!TextUtils.isEmpty(dataModel.imageurl)) {
            shareInfoModel.imageUrl = dataModel.imageurl;
        }
        ((com.minigame.merge.option.share.ShareInfoModel) aLambdaS587S0200000_11.l0).innerChannel = "token";
        AppConfig appConfigCache = ((PkgSources) ((AbsShareRequest) ((com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS587S0200000_11.l1)).appContext.getService(PkgSources.class)).getAppConfigCache();
        if (appConfigCache != null) {
            screenOrientation = appConfigCache.getScreenOrientation();
        } else {
            screenOrientation = "portrait";
        }
        ((com.minigame.merge.option.share.ShareInfoModel) aLambdaS587S0200000_11.l0).shareAppInfo.orientation = TextUtils.equals(screenOrientation, "landscape") ? 1 : 0;
        return new NetResult((com.minigame.merge.option.share.ShareInfoModel) aLambdaS587S0200000_11.l0, param.headers, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String startPage;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String str = "";
        if (((BdpAppContext) aLambdaS587S0200000_11.l0).getAppInfo().isSCGame()) {
            IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
            String appId = ((BdpAppContext) aLambdaS587S0200000_11.l0).getAppInfo().getAppId();
            if (appId != null) {
                str = appId;
            }
            String packageDir = iBdpScGameService.getPackageDir(str, ((MiniAppMetaInfo) aLambdaS587S0200000_11.l1).getVersionType().toString(), ((MiniAppMetaInfo) aLambdaS587S0200000_11.l1).version);
            PreTTRequestManager preTTRequestManager = PreTTRequestManager.LIZ;
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS587S0200000_11.l0;
            File file = new File(packageDir, "app-config.json");
            preTTRequestManager.getClass();
            Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
            SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo != null && file.exists()) {
                PreTTRequestManager.LJ(bdpAppContext, schemeInfo, FilesKt__FileReadWriteKt.readText$default(file, null, 1, null), true);
            }
        } else {
            MiniAppFileDao miniAppFileDao = new MiniAppFileDao(((BdpAppContext) aLambdaS587S0200000_11.l0).getApplicationContext(), (MiniAppMetaInfo) aLambdaS587S0200000_11.l1);
            SchemaInfo schemeInfo2 = ((BdpAppContext) aLambdaS587S0200000_11.l0).getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null && (startPage = schemeInfo2.getStartPage()) != null) {
                str = startPage;
            }
            MiniAppPkgInfo[] pkgInfoDependByPageUrl = miniAppFileDao.getPkgInfoDependByPageUrl(str);
            if (pkgInfoDependByPageUrl.length != 0) {
                PkgReader pkgReaderAndCached = miniAppFileDao.getPkgReaderAndCached(pkgInfoDependByPageUrl[0]);
                PreTTRequestManager preTTRequestManager2 = PreTTRequestManager.LIZ;
                BdpAppContext bdpAppContext2 = (BdpAppContext) aLambdaS587S0200000_11.l0;
                preTTRequestManager2.getClass();
                PreTTRequestManager.LIZLLL(bdpAppContext2, pkgReaderAndCached, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws BlankScreenUtil.StopEvent {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        BdpLogger.d("BlankScreenUtil", "detectBlankView start");
        Bitmap bitmap = (Bitmap) aLambdaS587S0200000_11.l1;
        if (bitmap != null) {
            if (bitmap.getWidth() > 0 && ((Bitmap) aLambdaS587S0200000_11.l1).getHeight() > 0) {
                AbsImageXRequester absImageXRequester = BlankScreenUtil.LIZ;
                float width = 480.0f / ((Bitmap) aLambdaS587S0200000_11.l1).getWidth();
                if (width >= 1.0f) {
                    width = 1.0f;
                }
                Bitmap bitmap2 = (Bitmap) aLambdaS587S0200000_11.l1;
                Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                if (width > 0.0f && width < 1.0f) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap2, (int) (bitmap2.getWidth() * width), (int) (bitmap2.getHeight() * width), true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(bitmap, width , height,true)");
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                }
                return bitmap2;
            }
            C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS587S0200000_11.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("width and height must be > 0 width:");
            sb.append(((Bitmap) aLambdaS587S0200000_11.l1).getWidth());
            sb.append(" height:");
            sb.append(((Bitmap) aLambdaS587S0200000_11.l1).getHeight());
            c473820IbJ.LIZ(StringBuilderCache.release(sb));
            throw new BlankScreenUtil.StopEvent((C473820IbJ) aLambdaS587S0200000_11.l0);
        }
        C473820IbJ c473820IbJ2 = (C473820IbJ) aLambdaS587S0200000_11.l0;
        c473820IbJ2.getClass();
        c473820IbJ2.LJFF = "bitmap is null";
        throw new BlankScreenUtil.StopEvent((C473820IbJ) aLambdaS587S0200000_11.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AbsImageXRequester absImageXRequester = BlankScreenUtil.LIZ;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS587S0200000_11.l0;
        C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS587S0200000_11.l1;
        if (!BlankScreenUtil.LJ() || (c473820IbJ.LIZ && c473820IbJ.LIZJ)) {
            return bitmap;
        }
        BdpLogger.i("BlankScreenUtil", "半白屏检测 start");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TaskConfig taskConfig = new TaskConfig("bdp_half_blank_screen_detection");
        JSONObject jSONObject = new JSONObject();
        PuppetValue puppetValueSuspendChain = map.suspendChain();
        final C473930IbU c473930IbU = new C473930IbU(c473820IbJ, jElapsedRealtime, map, puppetValueSuspendChain, bitmap);
        if (ProcessUtil.isMainProcess(bdpAppContext.getApplicationContext())) {
            BdpLogger.i("BlankScreenUtil", "「半白屏检测」在主进程触发");
            ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).partialBlankCheck(bitmap, taskConfig, jSONObject, c473930IbU, true);
        } else {
            BdpLogger.i("BlankScreenUtil", "「半白屏检测」在子进程触发");
            String absolutePath = null;
            File fileLIZ = C459600HtT.LIZ(bdpAppContext.getApplicationContext(), bitmap, true, null, 24);
            map.put("snapshot_file", fileLIZ);
            MainStrategyProvider mainStrategyProvider = (MainStrategyProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainStrategyProvider.class);
            if (fileLIZ != null) {
                absolutePath = fileLIZ.getAbsolutePath();
            }
            mainStrategyProvider.partialBlankCheck(absolutePath, taskConfig, jSONObject, true, new IpcBaseCallback<TaskResultIpcWrapper>() { // from class: com.minigame.merge.miniapp.util.BlankScreenUtil$checkPartialBlank$1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, TaskResultIpcWrapper taskResultIpcWrapper) {
                    if (i == 100 && taskResultIpcWrapper != null) {
                        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS536S0200000_11(taskResultIpcWrapper, c473930IbU, 101));
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("partialBlankCheck ipc fail, message: ");
                    sb.append(str);
                    BdpLogger.e("BlankScreenUtil", StringBuilderCache.release(sb));
                }
            });
        }
        return (Bitmap) puppetValueSuspendChain.suspend();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        C488690IzI c488690IzI;
        Long l;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        ((AtomicBoolean) aLambdaS587S0200000_11.l0).set(true);
        C488700IzJ c488700IzJ = (C488700IzJ) result.data;
        String strOptString = null;
        Long l2 = null;
        if (c488700IzJ != null) {
            c488690IzI = c488700IzJ.LIZ;
            if (c488690IzI != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestGetBooking success, livingstatus: ");
                sb.append(c488690IzI.LJFF);
                sb.append(", bookingstatus: ");
                sb.append(c488690IzI.LJII);
                BdpLogger.i("LiveReservationCardController", StringBuilderCache.release(sb));
                LiveReservationCardView liveReservationCardView = ((LiveReservationCardController) aLambdaS587S0200000_11.l1).getLiveReservationCardView();
                C488690IzI c488690IzI2 = ((LiveReservationCardController) aLambdaS587S0200000_11.l1).bookingModel;
                if (c488690IzI2 != null) {
                    l = c488690IzI2.LJFF;
                } else {
                    l = null;
                }
                boolean z = !Intrinsics.areEqual(l, c488690IzI.LJFF);
                C488690IzI c488690IzI3 = ((LiveReservationCardController) aLambdaS587S0200000_11.l1).bookingModel;
                if (c488690IzI3 != null) {
                    l2 = c488690IzI3.LJII;
                }
                liveReservationCardView.setupBookData(c488690IzI, z, true ^ Intrinsics.areEqual(l2, c488690IzI.LJII));
            }
            ((LiveReservationCardController) aLambdaS587S0200000_11.l1).bookingModel = c488690IzI;
            return Unit.INSTANCE;
        }
        c488690IzI = null;
        ((LiveReservationCardController) aLambdaS587S0200000_11.l1).getLiveReservationCardView().setupBookData(null, true, true);
        LiveReservationCardController liveReservationCardController = (LiveReservationCardController) aLambdaS587S0200000_11.l1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("server error, code = ");
        sb2.append(result.errInfo.errCode);
        sb2.append(", msg = ");
        JSONObject jSONObject = result.origin;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("err_tips");
        }
        sb2.append(strOptString);
        liveReservationCardController.callBackOnAwemeLiveBookError(StringBuilderCache.release(sb2), 1, "F");
        ((LiveReservationCardController) aLambdaS587S0200000_11.l1).bookingModel = c488690IzI;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String str;
        long jLongValue;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.errInfo.errCode;
        if (i == 0) {
            C476650Ifs c476650Ifs = (C476650Ifs) it.data;
            if (c476650Ifs != null) {
                str = c476650Ifs.LIZ;
            } else {
                str = null;
            }
            String str2 = "";
            if (str == null) {
                ((GetUserCryptoKeyApiHandler) aLambdaS587S0200000_11.l1).callbackServerError("");
            } else {
                JsonUtils.Companion companion = JsonUtils.Companion;
                TTCode tTCode = (TTCode) aLambdaS587S0200000_11.l0;
                EncryptModel encryptModelData = new EncryptModelBuilder(companion.safeToJsonObj(SafetyUtil.AESDecrypt(tTCode.i, tTCode.v, str))).data();
                GetUserCryptoKeyApiHandler getUserCryptoKeyApiHandler = (GetUserCryptoKeyApiHandler) aLambdaS587S0200000_11.l1;
                C476680Ifv c476680Ifv = new C476680Ifv();
                String str3 = encryptModelData.encryptKey;
                if (str3 == null) {
                    str3 = "";
                }
                c476680Ifv.LIZ.put("encryptKey", str3);
                String str4 = encryptModelData.iv;
                if (str4 != null) {
                    str2 = str4;
                }
                c476680Ifv.LIZ.put("iv", str2);
                Long l = encryptModelData.version;
                long jLongValue2 = 0;
                if (l == null) {
                    jLongValue = 0;
                } else {
                    jLongValue = l.longValue();
                }
                c476680Ifv.LIZ.put("version", Long.valueOf(jLongValue));
                Long l2 = encryptModelData.expireTime;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
                c476680Ifv.LIZ.put("expireTime", Long.valueOf(jLongValue2));
                getUserCryptoKeyApiHandler.callbackOk(c476680Ifv.LIZ);
            }
        } else if (i == -10005) {
            ((GetUserCryptoKeyApiHandler) aLambdaS587S0200000_11.l1).callbackRequestFail();
        } else {
            ((GetUserCryptoKeyApiHandler) aLambdaS587S0200000_11.l1).callbackServerError(String.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        UnisusBaseBundleModel baseBundleModel;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String str = ((JsFileFromInfo) aLambdaS587S0200000_11.l0).from;
        if (str == null) {
            return new JsLoaderBase.JsData(null, "not from baseBundle", null, JsLoaderBase.LoadScriptErrorCode.OTHER);
        }
        if (JsFileSourceHelper.INSTANCE.isFromInBizBundle(str)) {
            baseBundleModel = ((JsLoaderBase) aLambdaS587S0200000_11.l1).getBaseBundle().getBizBundleModel(str);
        } else {
            baseBundleModel = ((JsLoaderBase) aLambdaS587S0200000_11.l1).getBaseBundle().getBaseBundleModel();
        }
        if (baseBundleModel == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no biz model:");
            sb.append(str);
            return new JsLoaderBase.JsData(null, StringBuilderCache.release(sb), null, null);
        }
        File file = baseBundleModel.getFile(((JsFileFromInfo) aLambdaS587S0200000_11.l0).fileName);
        if (file.exists()) {
            byte[] bytes = IOUtils.readBytes(file.getAbsolutePath());
            if (bytes != null) {
                return new JsLoaderBase.JsData(bytes, "success", null, null);
            }
            return new JsLoaderBase.JsData(null, "read file failed", null, JsLoaderBase.LoadScriptErrorCode.OTHER);
        }
        return new JsLoaderBase.JsData(null, "success", null, JsLoaderBase.LoadScriptErrorCode.FILE_NOT_FOUNT);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        boolean zBooleanValue;
        PathConfig pathConfig;
        Flow asList = (Flow) obj;
        List<String> list = (List) obj2;
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        AppConfig appConfigCache = ((AbsPkgSource) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache != null && (pathConfig = appConfigCache.getPathConfig(((RouteData) aLambdaS587S0200000_11.l0).getPath())) != null) {
            zBooleanValue = ((Boolean) pathConfig.LJIIIIZZ.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1;
        for (String str : list) {
            if (!zBooleanValue && !PluginFileManager.LJI(str)) {
                zBooleanValue = false;
            } else {
                zBooleanValue = true;
            }
            if (!jscCoreService.mJsc.isJsFileExeSuc(str)) {
                arrayList.add(str);
            }
        }
        if (zBooleanValue) {
            JsRuntimeService jsRuntimeService = ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).mJsc;
            EnumJsType.IndustrySdkService industrySdkService = EnumJsType.IndustrySdkService.INSTANCE;
            if (!jsRuntimeService.isJsFileExeSuc(industrySdkService.toSrcString())) {
                arrayList.add(0, industrySdkService.toSrcString());
            }
        }
        asList.put("_waitJsFilesDone_", arrayList);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        MiniAppMetaInfo miniAppMetaInfo;
        Flow join = (Flow) obj;
        Void r6 = (Void) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(RemoteDebugManager.class);
        RouteData routeData = (RouteData) aLambdaS587S0200000_11.l0;
        remoteDebugManager.sendAppRoute(routeData.renderViewId, AppConfigParser.getPagePath(routeData.pageUrl), RenderType.WEB);
        RouteData routeData2 = (RouteData) aLambdaS587S0200000_11.l0;
        if (routeData2.renderType == RenderType.ANNIE) {
            ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).sendOnAppRouteToIdeForAnnie(routeData2);
        }
        BdpPool.execute(new ALambdaS536S0200000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, (RouteData) aLambdaS587S0200000_11.l0, 123));
        MiniAppFileDao miniAppFileDaoCache = ((AbsPkgSource) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(AbsPkgSource.class)).getMiniAppFileDaoCache();
        if ((miniAppFileDaoCache == null || (miniAppMetaInfo = miniAppFileDaoCache.metaInfo) == null || miniAppMetaInfo.LJIILJJIL(((RouteData) aLambdaS587S0200000_11.l0).pageUrl) == null) && PluginFileManager.getPluginName(((RouteData) aLambdaS587S0200000_11.l0).pageUrl) == null) {
            return Chain.Companion.simple(r6);
        }
        return ((AbsPkgSource) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(AbsPkgSource.class)).loadPageDependAllAppService("").join(new ALambdaS948S0100000_11((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1, 560));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        Flow mapIfAbsent = (Flow) obj;
        MiniAppFileDao fileDao = (MiniAppFileDao) obj2;
        Intrinsics.checkNotNullParameter(mapIfAbsent, "$this$mapIfAbsent");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        ((MiniAppJsRuntimeService) aLambdaS587S0200000_11.l1).getAppContext().getAppInfo().setMetaInfo(fileDao.metaInfo);
        if (!((MiniAppJsRuntimeService) aLambdaS587S0200000_11.l1).getAppContext().isDestroyed()) {
            TMARuntime tMARuntimeTakeJsRuntime = JsRuntimeCache.takeJsRuntime(fileDao, (BaseBundleModel) aLambdaS587S0200000_11.l0, ((RemoteDebugManager) ((MiniAppJsRuntimeService) aLambdaS587S0200000_11.l1).getAppContext().getService(RemoteDebugManager.class)).getMIsRemoteDebug(), ((RemoteDebugManager) ((MiniAppJsRuntimeService) aLambdaS587S0200000_11.l1).getAppContext().getService(RemoteDebugManager.class)).isProfileWithoutPreload());
            MiniAppJsRuntimeService miniAppJsRuntimeService = (MiniAppJsRuntimeService) aLambdaS587S0200000_11.l1;
            if (tMARuntimeTakeJsRuntime.newPdfPkgInfo.get(fileDao.cachePkgId) != null) {
                ((LoadStateManager) miniAppJsRuntimeService.getAppContext().getService(LoadStateManager.class)).usePredefineJsc = 1;
            }
            if (tMARuntimeTakeJsRuntime.isJscReady()) {
                ((LoadStateManager) miniAppJsRuntimeService.getAppContext().getService(LoadStateManager.class)).isPreloadJsSdk = 1;
            }
            tMARuntimeTakeJsRuntime.bindAppContext(miniAppJsRuntimeService.getAppContext());
            String coldRouteId = ((LaunchScheduler) miniAppJsRuntimeService.getAppContext().getService(LaunchScheduler.class)).getColdRouteId();
            String preloadId = tMARuntimeTakeJsRuntime.getCreateInfo().getPreloadId();
            Intrinsics.checkNotNullExpressionValue(coldRouteId, "coldRouteId");
            BdpPreloadTimelineUtil.jscUsed(preloadId, coldRouteId);
            miniAppJsRuntimeService.reportJscPoint(coldRouteId, tMARuntimeTakeJsRuntime, fileDao);
            return tMARuntimeTakeJsRuntime;
        }
        throw new Event("appContext is destroyed2");
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1;
        Object obj3 = miniAppLiveCastWrapper.mLock;
        Function0 function0 = (Function0) aLambdaS587S0200000_11.l0;
        synchronized (obj3) {
            if (miniAppLiveCastWrapper.mStatus.compareTo(LiveCastStatus.PAUSED) >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("live cast has been paused status:");
                sb.append(miniAppLiveCastWrapper.mStatus.getValue());
                sb.append(" callback:");
                sb.append(function0);
                BdpLogger.i("MiniAppLiveCastWrapper", StringBuilderCache.release(sb));
                if (function0 != null) {
                }
                return Chain.Companion.simple(new IllegalStateException("live cast has been paused"));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pauseScreencast status:");
            sb2.append(((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).mStatus.getValue());
            sb2.append(" callback:");
            sb2.append((Function0) aLambdaS587S0200000_11.l0);
            BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb2));
            return ((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1).liveCaster.stopLiveCast().map(new ALambdaS948S0100000_11((MiniAppLiveCastWrapper) aLambdaS587S0200000_11.l1, 583));
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws CancelEvent {
        Flow join = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int[] iArr = (int[]) aLambdaS587S0200000_11.l1;
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (iArr[i] > 0) {
                if (BlankViewUtil.INSTANCE.isSolidColor(bitmap)) {
                    throw new CancelEvent("ignore white screen detection");
                }
            } else {
                i++;
            }
        }
        BlankViewUtil.DetectorConfig detectorConfig = new BlankViewUtil.DetectorConfig(new BlankViewUtil.DetectionMode("full_blank", true, false, null, null), new BlankViewUtil.DetectionMode("partial_blank", false, true, null, null), new BlankViewUtil.DetectionMode("close", true, false, null, null), new BlankViewUtil.DetectionMode("disappear", false, false, null, null), false, false, false, false, false, false, false, 5, false);
        BlankViewUtil.DetectionMode modeFullBlank = detectorConfig.getModeFullBlank();
        IndicatorsManager indicatorsManager = IndicatorsManager.INSTANCE;
        modeFullBlank.setEnable(indicatorsManager.enableScreenshots((BdpAppContext) aLambdaS587S0200000_11.l0, 1));
        detectorConfig.getModePartialBlank().setEnable(indicatorsManager.enableScreenshots((BdpAppContext) aLambdaS587S0200000_11.l0, 2));
        detectorConfig.getModePartialBlank().setUploadImage(false);
        BlankViewUtil.DetectResult detectResult = new BlankViewUtil.DetectResult(false, false, false, false, "", null, null, null, null, null, "", -1L, -1L, -1L, -1L, -1L, false, -1, null);
        detectResult.setBitmap(bitmap);
        return BlankViewUtil.detectBlankView((BdpAppContext) aLambdaS587S0200000_11.l0, bitmap, detectorConfig, detectResult, (int[]) aLambdaS587S0200000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        ((NestWebView) aLambdaS587S0200000_11.l1).startTrace();
        ((WebJsFileResult) aLambdaS587S0200000_11.l0).setTriggerTimeMillis(System.currentTimeMillis());
        if (BdpTrace.ENABLE) {
            BdpTrace.appendTrace("start load page-frame.html", null);
        }
        ((NestWebView) aLambdaS587S0200000_11.l1).tlPointCache.addPoint(new TLPoint("load_pageFrameHtml_begin"));
        NestWebView nestWebView = (NestWebView) aLambdaS587S0200000_11.l1;
        nestWebView.logInfo(nestWebView.TAG, "loadTemplate");
        File file = ((NestWebView) aLambdaS587S0200000_11.l1).baseBundle.getBaseBundleModel().getFile("page-frame.html");
        if (!file.exists()) {
            Chain.Companion companion = Chain.Companion;
            ErrorCode.WEBVIEW webview = ErrorCode.WEBVIEW.TEMPLATE_NOT_FOUND;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TemplateFile not found: ");
            sb.append(file.getAbsolutePath());
            return companion.simple(new ErrorCodeEvent(webview, StringBuilderCache.release(sb), null, null));
        }
        ((NestWebView) aLambdaS587S0200000_11.l1).observerHtmlFinish();
        ((WebJsFileResult) aLambdaS587S0200000_11.l0).fileLoadedTimeMillis = System.currentTimeMillis();
        String pageFrameUrl = ((NestWebView) aLambdaS587S0200000_11.l1).getPageFrameUrl();
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onMainUrgent();
        builder.nonCancel();
        chainCreate.runOnTask(builder);
        return chainCreate.map(new ALambdaS180S1200000_11((WebJsFileResult) aLambdaS587S0200000_11.l0, (NestWebView) aLambdaS587S0200000_11.l1, pageFrameUrl, 57));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        int i;
        boolean z;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C477680IhX c477680IhX = RegulusManager.LIZ;
        AtomicInteger atomicInteger = RegulusManager.LIZLLL.get(((C477710Iha) aLambdaS587S0200000_11.l0).LIZ);
        if (atomicInteger != null) {
            i = atomicInteger.get();
        } else {
            i = 0;
        }
        if (i >= 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C477710Iha) aLambdaS587S0200000_11.l0).LIZ());
            sb.append(" is forbidden, skip load");
            BdpLogger.i("RegulusManager", StringBuilderCache.release(sb));
        } else if (RegulusManager.LIZJ.containsKey(((C477710Iha) aLambdaS587S0200000_11.l0).LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((C477710Iha) aLambdaS587S0200000_11.l0).LIZ());
            sb2.append(" is loaded, skip load");
            BdpLogger.i("RegulusManager", StringBuilderCache.release(sb2));
        } else {
            File fileLIZJ = RegulusManager.LIZJ((C477710Iha) aLambdaS587S0200000_11.l0);
            if (fileLIZJ != null) {
                return fileLIZJ;
            }
            RegulusManager.Timing timing = (RegulusManager.Timing) aLambdaS587S0200000_11.l1;
            final C477710Iha c477710Iha = (C477710Iha) aLambdaS587S0200000_11.l0;
            final File file = (File) RegulusManager.LJIIIIZZ.getValue();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("asyncDownloadRuleFile for ");
            sb3.append(c477710Iha.LIZIZ);
            BdpLogger.i("RegulusManager", StringBuilderCache.release(sb3));
            long jCurrentTimeMillis = System.currentTimeMillis();
            Chain<Object> chainCreate = Chain.Companion.create();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("downloadRuleFile: ");
            sb4.append(c477710Iha.LIZIZ);
            chainCreate.trace(StringBuilderCache.release(sb4));
            chainCreate.runOnIO();
            Chain<N> map2 = chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager$downloadRuleFile$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj3) throws Throwable {
                    int i2;
                    boolean z2;
                    Integer numValueOf;
                    String message;
                    Throwable throwable;
                    Flow map3 = flow;
                    Intrinsics.checkNotNullParameter(map3, "$this$map");
                    if (!file.exists() && !file.mkdirs()) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Failed to create directory: ");
                        sb5.append(file);
                        String strRelease = StringBuilderCache.release(sb5);
                        throw new ErrorCodeEvent(new ErrorCode(RegulusErrorCode.DIR_CREATE_FAIL, strRelease) { // from class: X.0JDl
                            public final RegulusErrorCode a;
                            public final String b;

                            public final boolean equals(Object obj4) {
                                if (this == obj4) {
                                    return true;
                                }
                                if (!(obj4 instanceof C492620JDl)) {
                                    return false;
                                }
                                C492620JDl c492620JDl = (C492620JDl) obj4;
                                return this.a == c492620JDl.a && Intrinsics.areEqual(this.b, c492620JDl.b);
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final int getLoadErrorCode() {
                                return -1;
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getLoadFailedTypeName() {
                                return "";
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final int getMonitorStatus() {
                                return -1;
                            }

                            public final int hashCode() {
                                int iHashCode = this.a.hashCode() * 31;
                                String str = this.b;
                                return iHashCode + (str == null ? 0 : str.hashCode());
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getCode() {
                                return this.a.toString();
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getDesc() {
                                return this.a.name();
                            }

                            public final String toString() {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(this.a);
                                sb6.append(": ");
                                sb6.append(this.b);
                                return StringBuilderCache.release(sb6);
                            }

                            {
                                Intrinsics.checkNotNullParameter(code, "code");
                                this.a = code;
                                this.b = strRelease;
                            }
                        }, strRelease, null, null);
                    }
                    Lazy lazy = RegulusManager.LJIIIZ;
                    File file2 = (File) lazy.getValue();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(c477710Iha.LIZ());
                    sb6.append(".zip");
                    File file3 = new File(file2, StringBuilderCache.release(sb6));
                    File file4 = (File) lazy.getValue();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(c477710Iha.LIZ());
                    sb7.append(".js");
                    File file5 = new File(file4, StringBuilderCache.release(sb7));
                    File file6 = file;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(c477710Iha.LIZ());
                    sb8.append(".js");
                    File file7 = new File(file6, StringBuilderCache.release(sb8));
                    int iMin = Math.min(c477710Iha.LIZLLL.size(), 3);
                    BdpAppContext bdpAppContext = null;
                    BdpDownloadResponse bdpDownloadResponseExecuteDownload = null;
                    int i3 = 0;
                    while (true) {
                        if (i3 < iMin) {
                            String str = c477710Iha.LIZLLL.get(i3);
                            BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(bdpAppContext, BdpFromSource.regulus);
                            builder.url(str);
                            builder.targetFile(file3);
                            BdpDownloadRequest bdpDownloadRequestBuild = builder.build();
                            try {
                                BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
                                Object value = RegulusManager.LJFF.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "<get-application>(...)");
                                bdpDownloadResponseExecuteDownload = companion.with((Application) value).executeDownload(bdpDownloadRequestBuild, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("download attempt ");
                                sb9.append(i3);
                                sb9.append(" failed:");
                                BdpLogger.e("RegulusManager", StringBuilderCache.release(sb9), e);
                            }
                            if (!bdpDownloadResponseExecuteDownload.isSuccessful()) {
                                i3++;
                                bdpAppContext = null;
                            } else {
                                z2 = true;
                                i2 = 1;
                                break;
                            }
                        } else {
                            i2 = 1;
                            z2 = false;
                            break;
                        }
                    }
                    Object[] objArr = new Object[i2];
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("download result for ");
                    sb10.append(file3.getName());
                    sb10.append(": ");
                    sb10.append(z2);
                    objArr[0] = StringBuilderCache.release(sb10);
                    BdpLogger.i("RegulusManager", objArr);
                    if (!z2) {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append('[');
                        if (bdpDownloadResponseExecuteDownload != null) {
                            numValueOf = Integer.valueOf(bdpDownloadResponseExecuteDownload.getCode());
                        } else {
                            numValueOf = null;
                        }
                        sb11.append(numValueOf);
                        sb11.append("]: ");
                        if (bdpDownloadResponseExecuteDownload != null) {
                            message = bdpDownloadResponseExecuteDownload.getMessage();
                        } else {
                            message = null;
                        }
                        sb11.append(message);
                        String strRelease2 = StringBuilderCache.release(sb11);
                        ErrorCode errorCode = new ErrorCode(RegulusErrorCode.DOWNLOAD_ERROR, strRelease2) { // from class: X.0JDl
                            public final RegulusErrorCode a;
                            public final String b;

                            public final boolean equals(Object obj4) {
                                if (this == obj4) {
                                    return true;
                                }
                                if (!(obj4 instanceof C492620JDl)) {
                                    return false;
                                }
                                C492620JDl c492620JDl = (C492620JDl) obj4;
                                return this.a == c492620JDl.a && Intrinsics.areEqual(this.b, c492620JDl.b);
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final int getLoadErrorCode() {
                                return -1;
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getLoadFailedTypeName() {
                                return "";
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final int getMonitorStatus() {
                                return -1;
                            }

                            public final int hashCode() {
                                int iHashCode = this.a.hashCode() * 31;
                                String str2 = this.b;
                                return iHashCode + (str2 == null ? 0 : str2.hashCode());
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getCode() {
                                return this.a.toString();
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getDesc() {
                                return this.a.name();
                            }

                            public final String toString() {
                                StringBuilder sb62 = StringBuilderCache.get();
                                sb62.append(this.a);
                                sb62.append(": ");
                                sb62.append(this.b);
                                return StringBuilderCache.release(sb62);
                            }

                            {
                                Intrinsics.checkNotNullParameter(code, "code");
                                this.a = code;
                                this.b = strRelease2;
                            }
                        };
                        if (bdpDownloadResponseExecuteDownload != null) {
                            throwable = bdpDownloadResponseExecuteDownload.getThrowable();
                        } else {
                            throwable = null;
                        }
                        throw new ErrorCodeEvent(errorCode, strRelease2, throwable, null);
                    }
                    String strFileMd5 = IOUtils.fileMd5(file3);
                    Intrinsics.checkNotNullExpressionValue(strFileMd5, "fileMd5(zipFile)");
                    if (StringsKt__StringsJVMKt.startsWith$default(strFileMd5, c477710Iha.LJ, false, 2, null)) {
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("MD5 verification success: ");
                        sb12.append(c477710Iha.LIZIZ);
                        sb12.append(", ");
                        sb12.append(strFileMd5);
                        BdpLogger.i("RegulusManager", StringBuilderCache.release(sb12));
                        try {
                            try {
                                if (file5.exists()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file5);
                                }
                                RandomAccessFile randomAccessFile = new RandomAccessFile(file5, "rw");
                                try {
                                    FileChannel channel = randomAccessFile.getChannel();
                                    try {
                                        FileLock fileLockLock = channel.lock(0L, Long.MAX_VALUE, false);
                                        try {
                                            try {
                                                if (file3.exists()) {
                                                    ZipFile zipFile = new ZipFile(file3);
                                                    try {
                                                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                                        try {
                                                            if (enumerationEntries.hasMoreElements()) {
                                                                try {
                                                                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                                                    if (!enumerationEntries.hasMoreElements()) {
                                                                        InputStream input = zipFile.getInputStream(zipEntryNextElement);
                                                                        try {
                                                                            FileOutputStream fileOutputStream = new FileOutputStream(file5);
                                                                            try {
                                                                                Intrinsics.checkNotNullExpressionValue(input, "input");
                                                                                try {
                                                                                    ByteStreamsKt.copyTo$default(input, fileOutputStream, 0, 2, null);
                                                                                    try {
                                                                                        CloseableKt.closeFinally(fileOutputStream, null);
                                                                                        try {
                                                                                            CloseableKt.closeFinally(input, null);
                                                                                            try {
                                                                                                CloseableKt.closeFinally(zipFile, null);
                                                                                                try {
                                                                                                    AutoCloseableKt.closeFinally(fileLockLock, null);
                                                                                                    try {
                                                                                                        CloseableKt.closeFinally(channel, null);
                                                                                                        try {
                                                                                                            CloseableKt.closeFinally(randomAccessFile, null);
                                                                                                            if (file3.exists()) {
                                                                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                                                                                            }
                                                                                                            try {
                                                                                                                File file8 = file;
                                                                                                                final C477710Iha c477710Iha2 = c477710Iha;
                                                                                                                File[] fileArrListFiles = file8.listFiles(new FilenameFilter() { // from class: X.0IhW
                                                                                                                    @Override // java.io.FilenameFilter
                                                                                                                    public final boolean accept(File file9, String name) {
                                                                                                                        Intrinsics.checkNotNullExpressionValue(name, "name");
                                                                                                                        StringBuilder sb13 = StringBuilderCache.get();
                                                                                                                        sb13.append(c477710Iha2.LIZ);
                                                                                                                        sb13.append('_');
                                                                                                                        if (!StringsKt__StringsJVMKt.startsWith$default(name, StringBuilderCache.release(sb13), false, 2, null) || StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "preview", false, 2, (Object) null)) {
                                                                                                                            return false;
                                                                                                                        }
                                                                                                                        return true;
                                                                                                                    }
                                                                                                                });
                                                                                                                if (fileArrListFiles != null) {
                                                                                                                    for (File file9 : fileArrListFiles) {
                                                                                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file9);
                                                                                                                    }
                                                                                                                }
                                                                                                                Files.move(file5.toPath(), file7.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                                                                                                                BdpLogger.i("RegulusManager", "File moved successfully: " + file7.getAbsolutePath());
                                                                                                                return Unit.INSTANCE;
                                                                                                            } catch (Exception e2) {
                                                                                                                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                                                                                String str2 = "Failed to move file to " + file7.getAbsolutePath() + ": " + e2.getMessage();
                                                                                                                BdpLogger.e("RegulusManager", str2, e2);
                                                                                                                throw new ErrorCodeEvent(new ErrorCode(RegulusErrorCode.LOAD_ERROR, str2) { // from class: X.0JDl
                                                                                                                    public final RegulusErrorCode a;
                                                                                                                    public final String b;

                                                                                                                    public final boolean equals(Object obj4) {
                                                                                                                        if (this == obj4) {
                                                                                                                            return true;
                                                                                                                        }
                                                                                                                        if (!(obj4 instanceof C492620JDl)) {
                                                                                                                            return false;
                                                                                                                        }
                                                                                                                        C492620JDl c492620JDl = (C492620JDl) obj4;
                                                                                                                        return this.a == c492620JDl.a && Intrinsics.areEqual(this.b, c492620JDl.b);
                                                                                                                    }

                                                                                                                    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                    public final int getLoadErrorCode() {
                                                                                                                        return -1;
                                                                                                                    }

                                                                                                                    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                    public final String getLoadFailedTypeName() {
                                                                                                                        return "";
                                                                                                                    }

                                                                                                                    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                    public final int getMonitorStatus() {
                                                                                                                        return -1;
                                                                                                                    }

                                                                                                                    public final int hashCode() {
                                                                                                                        int iHashCode = this.a.hashCode() * 31;
                                                                                                                        String str22 = this.b;
                                                                                                                        return iHashCode + (str22 == null ? 0 : str22.hashCode());
                                                                                                                    }

                                                                                                                    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                    public final String getCode() {
                                                                                                                        return this.a.toString();
                                                                                                                    }

                                                                                                                    @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                    public final String getDesc() {
                                                                                                                        return this.a.name();
                                                                                                                    }

                                                                                                                    public final String toString() {
                                                                                                                        StringBuilder sb62 = StringBuilderCache.get();
                                                                                                                        sb62.append(this.a);
                                                                                                                        sb62.append(": ");
                                                                                                                        sb62.append(this.b);
                                                                                                                        return StringBuilderCache.release(sb62);
                                                                                                                    }

                                                                                                                    {
                                                                                                                        Intrinsics.checkNotNullParameter(code, "code");
                                                                                                                        this.a = code;
                                                                                                                        this.b = str2;
                                                                                                                    }
                                                                                                                }, str2, e2, null);
                                                                                                            }
                                                                                                        } catch (Exception e3) {
                                                                                                            e = e3;
                                                                                                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                                                                            StringBuilder sb13 = StringBuilderCache.get();
                                                                                                            sb13.append("Failed to unzip for ");
                                                                                                            sb13.append(c477710Iha.LIZ());
                                                                                                            sb13.append(": ");
                                                                                                            sb13.append(e.getMessage());
                                                                                                            String strRelease3 = StringBuilderCache.release(sb13);
                                                                                                            throw new ErrorCodeEvent(new ErrorCode(RegulusErrorCode.UNZIP_ERROR, strRelease3) { // from class: X.0JDl
                                                                                                                public final RegulusErrorCode a;
                                                                                                                public final String b;

                                                                                                                public final boolean equals(Object obj4) {
                                                                                                                    if (this == obj4) {
                                                                                                                        return true;
                                                                                                                    }
                                                                                                                    if (!(obj4 instanceof C492620JDl)) {
                                                                                                                        return false;
                                                                                                                    }
                                                                                                                    C492620JDl c492620JDl = (C492620JDl) obj4;
                                                                                                                    return this.a == c492620JDl.a && Intrinsics.areEqual(this.b, c492620JDl.b);
                                                                                                                }

                                                                                                                @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                public final int getLoadErrorCode() {
                                                                                                                    return -1;
                                                                                                                }

                                                                                                                @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                public final String getLoadFailedTypeName() {
                                                                                                                    return "";
                                                                                                                }

                                                                                                                @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                public final int getMonitorStatus() {
                                                                                                                    return -1;
                                                                                                                }

                                                                                                                public final int hashCode() {
                                                                                                                    int iHashCode = this.a.hashCode() * 31;
                                                                                                                    String str22 = this.b;
                                                                                                                    return iHashCode + (str22 == null ? 0 : str22.hashCode());
                                                                                                                }

                                                                                                                @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                public final String getCode() {
                                                                                                                    return this.a.toString();
                                                                                                                }

                                                                                                                @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                public final String getDesc() {
                                                                                                                    return this.a.name();
                                                                                                                }

                                                                                                                public final String toString() {
                                                                                                                    StringBuilder sb62 = StringBuilderCache.get();
                                                                                                                    sb62.append(this.a);
                                                                                                                    sb62.append(": ");
                                                                                                                    sb62.append(this.b);
                                                                                                                    return StringBuilderCache.release(sb62);
                                                                                                                }

                                                                                                                {
                                                                                                                    Intrinsics.checkNotNullParameter(code, "code");
                                                                                                                    this.a = code;
                                                                                                                    this.b = strRelease3;
                                                                                                                }
                                                                                                            }, strRelease3, e, null);
                                                                                                        }
                                                                                                    } catch (Throwable th) {
                                                                                                        th = th;
                                                                                                        try {
                                                                                                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                                            try {
                                                                                                                throw th;
                                                                                                            } catch (Throwable th2) {
                                                                                                                th = th2;
                                                                                                                try {
                                                                                                                    CloseableKt.closeFinally(randomAccessFile, th);
                                                                                                                    throw th;
                                                                                                                } catch (Exception e4) {
                                                                                                                    e = e4;
                                                                                                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                                                                                    StringBuilder sb132 = StringBuilderCache.get();
                                                                                                                    sb132.append("Failed to unzip for ");
                                                                                                                    sb132.append(c477710Iha.LIZ());
                                                                                                                    sb132.append(": ");
                                                                                                                    sb132.append(e.getMessage());
                                                                                                                    String strRelease32 = StringBuilderCache.release(sb132);
                                                                                                                    throw new ErrorCodeEvent(new ErrorCode(RegulusErrorCode.UNZIP_ERROR, strRelease32) { // from class: X.0JDl
                                                                                                                        public final RegulusErrorCode a;
                                                                                                                        public final String b;

                                                                                                                        public final boolean equals(Object obj4) {
                                                                                                                            if (this == obj4) {
                                                                                                                                return true;
                                                                                                                            }
                                                                                                                            if (!(obj4 instanceof C492620JDl)) {
                                                                                                                                return false;
                                                                                                                            }
                                                                                                                            C492620JDl c492620JDl = (C492620JDl) obj4;
                                                                                                                            return this.a == c492620JDl.a && Intrinsics.areEqual(this.b, c492620JDl.b);
                                                                                                                        }

                                                                                                                        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                        public final int getLoadErrorCode() {
                                                                                                                            return -1;
                                                                                                                        }

                                                                                                                        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                        public final String getLoadFailedTypeName() {
                                                                                                                            return "";
                                                                                                                        }

                                                                                                                        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                        public final int getMonitorStatus() {
                                                                                                                            return -1;
                                                                                                                        }

                                                                                                                        public final int hashCode() {
                                                                                                                            int iHashCode = this.a.hashCode() * 31;
                                                                                                                            String str22 = this.b;
                                                                                                                            return iHashCode + (str22 == null ? 0 : str22.hashCode());
                                                                                                                        }

                                                                                                                        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                        public final String getCode() {
                                                                                                                            return this.a.toString();
                                                                                                                        }

                                                                                                                        @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                                                                                                                        public final String getDesc() {
                                                                                                                            return this.a.name();
                                                                                                                        }

                                                                                                                        public final String toString() {
                                                                                                                            StringBuilder sb62 = StringBuilderCache.get();
                                                                                                                            sb62.append(this.a);
                                                                                                                            sb62.append(": ");
                                                                                                                            sb62.append(this.b);
                                                                                                                            return StringBuilderCache.release(sb62);
                                                                                                                        }

                                                                                                                        {
                                                                                                                            Intrinsics.checkNotNullParameter(code, "code");
                                                                                                                            this.a = code;
                                                                                                                            this.b = strRelease32;
                                                                                                                        }
                                                                                                                    }, strRelease32, e, null);
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable th3) {
                                                                                                            th = th3;
                                                                                                            th = null;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th4) {
                                                                                                    th = th4;
                                                                                                    try {
                                                                                                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                                        try {
                                                                                                            throw th;
                                                                                                        } catch (Throwable th5) {
                                                                                                            th = th5;
                                                                                                            try {
                                                                                                                CloseableKt.closeFinally(channel, th);
                                                                                                                throw th;
                                                                                                            } catch (Throwable th6) {
                                                                                                                th = th6;
                                                                                                                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (Throwable th7) {
                                                                                                        th = th7;
                                                                                                        th = null;
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th8) {
                                                                                                th = th8;
                                                                                                try {
                                                                                                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                                    try {
                                                                                                        throw th;
                                                                                                    } catch (Throwable th9) {
                                                                                                        th = th9;
                                                                                                        try {
                                                                                                            AutoCloseableKt.closeFinally(fileLockLock, th);
                                                                                                            throw th;
                                                                                                        } catch (Throwable th10) {
                                                                                                            th = th10;
                                                                                                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th11) {
                                                                                                    th = th11;
                                                                                                    th = null;
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th12) {
                                                                                            th = th12;
                                                                                            try {
                                                                                                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                                try {
                                                                                                    throw th;
                                                                                                } catch (Throwable th13) {
                                                                                                    th = th13;
                                                                                                    CloseableKt.closeFinally(zipFile, th);
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (Throwable th14) {
                                                                                                th = th14;
                                                                                                th = null;
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th15) {
                                                                                        th = th15;
                                                                                        try {
                                                                                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                            try {
                                                                                                throw th;
                                                                                            } catch (Throwable th16) {
                                                                                                th = th16;
                                                                                                CloseableKt.closeFinally(input, th);
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Throwable th17) {
                                                                                            th = th17;
                                                                                            th = null;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th18) {
                                                                                    th = th18;
                                                                                    try {
                                                                                        CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                        try {
                                                                                            throw th;
                                                                                        } catch (Throwable th19) {
                                                                                            th = th19;
                                                                                            try {
                                                                                                CloseableKt.closeFinally(fileOutputStream, th);
                                                                                                throw th;
                                                                                            } catch (Throwable th20) {
                                                                                                th = th20;
                                                                                                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.regulus.RegulusManager$downloadRuleFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th21) {
                                                                                        th = th21;
                                                                                        th = null;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th22) {
                                                                                th = th22;
                                                                            }
                                                                        } catch (Throwable th23) {
                                                                            th = th23;
                                                                        }
                                                                    } else {
                                                                        throw new IllegalArgumentException("ZIP文件包含多个文件，只支持单个文件的ZIP");
                                                                    }
                                                                } catch (Throwable th24) {
                                                                    th = th24;
                                                                }
                                                            } else {
                                                                StringBuilder sb14 = StringBuilderCache.get();
                                                                sb14.append("ZIP is empty: ");
                                                                sb14.append(file3.getName());
                                                                throw new IllegalArgumentException(StringBuilderCache.release(sb14));
                                                            }
                                                        } catch (Throwable th25) {
                                                            th = th25;
                                                        }
                                                    } catch (Throwable th26) {
                                                        th = th26;
                                                    }
                                                } else {
                                                    StringBuilder sb15 = StringBuilderCache.get();
                                                    sb15.append("ZIP not exist: ");
                                                    sb15.append(file3.getAbsolutePath());
                                                    throw new IllegalArgumentException(StringBuilderCache.release(sb15));
                                                }
                                            } catch (Throwable th27) {
                                                th = th27;
                                            }
                                        } catch (Throwable th28) {
                                            th = th28;
                                        }
                                    } catch (Throwable th29) {
                                        th = th29;
                                    }
                                } catch (Throwable th30) {
                                    th = th30;
                                }
                            } finally {
                                if (file3.exists()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append("wrong MD5: ");
                        sb16.append(c477710Iha.LJ);
                        sb16.append(" vs ");
                        sb16.append(strFileMd5);
                        String strRelease4 = StringBuilderCache.release(sb16);
                        throw new ErrorCodeEvent(new ErrorCode(RegulusErrorCode.WRONG_MD5, strRelease4) { // from class: X.0JDl
                            public final RegulusErrorCode a;
                            public final String b;

                            public final boolean equals(Object obj4) {
                                if (this == obj4) {
                                    return true;
                                }
                                if (!(obj4 instanceof C492620JDl)) {
                                    return false;
                                }
                                C492620JDl c492620JDl = (C492620JDl) obj4;
                                return this.a == c492620JDl.a && Intrinsics.areEqual(this.b, c492620JDl.b);
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final int getLoadErrorCode() {
                                return -1;
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getLoadFailedTypeName() {
                                return "";
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final int getMonitorStatus() {
                                return -1;
                            }

                            public final int hashCode() {
                                int iHashCode = this.a.hashCode() * 31;
                                String str22 = this.b;
                                return iHashCode + (str22 == null ? 0 : str22.hashCode());
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getCode() {
                                return this.a.toString();
                            }

                            @Override // com.bytedance.bdp.appbase.errorcode.ErrorCode
                            public final String getDesc() {
                                return this.a.name();
                            }

                            public final String toString() {
                                StringBuilder sb62 = StringBuilderCache.get();
                                sb62.append(this.a);
                                sb62.append(": ");
                                sb62.append(this.b);
                                return StringBuilderCache.release(sb62);
                            }

                            {
                                Intrinsics.checkNotNullParameter(code, "code");
                                this.a = code;
                                this.b = strRelease4;
                            }
                        }, strRelease4, null, null);
                    }
                }
            });
            final ALambdaS75S0200100_11 aLambdaS75S0200100_11 = new ALambdaS75S0200100_11(timing, c477710Iha, jCurrentTimeMillis, 1);
            map2.catchJava(ErrorCodeEvent.class, new ICnCall() { // from class: X.0Ho4
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object param, Flow flow) {
                    Function2 function2 = aLambdaS75S0200100_11;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return function2.invoke(flow, param);
                }
            }).start();
            return fileLIZJ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow eachJoin = (Flow) obj;
        MiniAppMetaInfo newMeta = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(eachJoin, "$this$eachJoin");
        Intrinsics.checkNotNullParameter(newMeta, "newMeta");
        if (newMeta.getVersionType() != SchemaInfo.VersionType.current) {
            return Chain.Companion.simple(newMeta);
        }
        if (((TriggerType) aLambdaS587S0200000_11.l1) == TriggerType.preload) {
            if (newMeta.versionCode != MiniAppFileManager.LIZLLL((Context) aLambdaS587S0200000_11.l0, newMeta.appId)) {
                MiniAppFileManager.LJIILIIL((Context) aLambdaS587S0200000_11.l0, newMeta.appId);
            } else {
                if (MiniAppFileManager.getLocalPreDownloadCounter((Context) aLambdaS587S0200000_11.l0, newMeta.appId) > MiniAppFileManager.getLocalLaunchCounter((Context) aLambdaS587S0200000_11.l0, newMeta.appId)) {
                    MiniAppFileManager.LJIILIIL((Context) aLambdaS587S0200000_11.l0, newMeta.appId);
                }
            }
        }
        Context context = (Context) aLambdaS587S0200000_11.l0;
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.map(new ALambdaS587S0200000_11(newMeta, context, 39)).map(AFLambdaS424S0000000_11.get$arr$(32));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        BdpLogger.i(((MiniAppPkgSourcesImpl) aLambdaS587S0200000_11.l1).TAG, "async update mini app meta failed");
        try {
            ApiInvokeInfo apiInvokeInfoBuild = ApiInvokeInfo.Builder.Companion.create(((CpApiService) ((MiniAppPkgSourcesImpl) aLambdaS587S0200000_11.l1).getAppContext().getService(CpApiService.class)).getApiRuntime(), "onUpdateFailed", BdpCpApiInvokeParam.EMPTY).build();
            ((JsRuntimeService) aLambdaS587S0200000_11.l0).handleApiInvoke(apiInvokeInfoBuild);
            ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendMsgToLynxTmaCore(((MiniAppPkgSourcesImpl) aLambdaS587S0200000_11.l1).getAppContext(), apiInvokeInfoBuild.getApiName(), apiInvokeInfoBuild.getJsonParams().toJson());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ba.MiniAppPkgSourcesImpl$asyncUpdateMiniAppMetaAndPkg$3$6", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("onUpdateVersionFailed", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadTaskId:");
        sb.append(((PreloadTask) aLambdaS587S0200000_11.l1).taskId);
        sb.append(" isGame:");
        sb.append(((PreloadTask) aLambdaS587S0200000_11.l1).schemaInfo.isGame());
        sb.append(" start run appId");
        PreloadTask preloadTask = (PreloadTask) aLambdaS587S0200000_11.l1;
        BdpLogger.i("PreloadTask", StringBuilderCache.release(sb), ((PreloadTask) aLambdaS587S0200000_11.l1).schemaInfo.getAppId(), " triggerType:", preloadTask.triggerType, "priority:", Integer.valueOf(preloadTask.priority));
        ((Ref.LongRef) aLambdaS587S0200000_11.l0).element = SystemClock.uptimeMillis();
        ((PreloadTask) aLambdaS587S0200000_11.l1).setTaskFlow(join);
        PreloadTask preloadTask2 = (PreloadTask) aLambdaS587S0200000_11.l1;
        synchronized (join) {
            if (preloadTask2.isPause()) {
                preloadTask2.setPause(false);
                preloadTask2.stateListener.onPreloadResume(preloadTask2);
            } else {
                preloadTask2.stateListener.onPreloadStart(preloadTask2);
                TeaEvent.INSTANCE.miniAppPreloadPkgStart(preloadTask2.schemaInfo, preloadTask2.extraParams.extraMap);
            }
        }
        final PreloadTask preloadTask3 = (PreloadTask) aLambdaS587S0200000_11.l1;
        join.put("__PkgLoadProcessCallback", new PkgLoadProcessCallback() { // from class: X.0IYT
            @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback
            public final void progress(long j, long j2, PkgInfo pkgInfo) {
                Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
                int iMax = Math.max(0, (int) Math.min(100.0f, (j2 / j) * 100));
                PreloadTask preloadTask4 = preloadTask3;
                preloadTask4.stateListener.onPreloadProgress(preloadTask4, iMax);
            }
        });
        PreloadTask preloadTask4 = (PreloadTask) aLambdaS587S0200000_11.l1;
        MiniAppMetaInfo miniAppMetaInfo = preloadTask4.inputMetaInfo;
        if (miniAppMetaInfo != null) {
            return Chain.Companion.simple(miniAppMetaInfo);
        }
        return MiniAppMetaLoader.loadUsableLocalMeta(preloadTask4.context, preloadTask4.schemaInfo.getAppId(), TriggerType.normal);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$57(kotlin.jvm.internal.ALambdaS587S0200000_11 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r6 = (com.bytedance.bdp.appbase.chain.Flow) r6
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r7 = (com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao) r7
            java.lang.String r0 = "$this$nullJoin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.l1
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType r1 = r0.triggerType
            com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType r0 = com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType.silence
            r2 = 1
            r3 = 0
            if (r1 != r0) goto L69
            X.0IYU r0 = com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.Companion
            r0.getClass()
            kotlin.Lazy<java.lang.Boolean> r0 = com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.ignoreHostDegrade$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L69
        L28:
            r1 = 0
        L29:
            java.lang.Object r0 = r5.l0
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            boolean r0 = r0.element
            java.lang.String r4 = "PreloadTask"
            if (r0 != 0) goto L96
            if (r1 == 0) goto L96
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "in deep clean preloadDegrade, cancel preloadTaskId:"
            r1.append(r0)
            java.lang.Object r0 = r5.l1
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            int r0 = r0.taskId
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r3] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r4, r2)
            java.lang.Object r3 = r5.l1
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r3 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r3
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r0 = r3.inputMetaInfo
            if (r0 == 0) goto L7f
            com.bytedance.bdp.appbase.chain.Chain$Companion r1 = com.bytedance.bdp.appbase.chain.Chain.Companion
            r0 = 13
            kotlin.jvm.internal.AFLambdaS364S0000000_11 r0 = kotlin.jvm.internal.AFLambdaS364S0000000_11.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS364S0000000_11 r0 = (kotlin.jvm.internal.AFLambdaS364S0000000_11) r0
            com.bytedance.bdp.appbase.chain.Chain r0 = r1.create(r0)
            return r0
        L69:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService> r0 = com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r1 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService r1 = (com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService) r1
            java.lang.String r0 = "pkg"
            boolean r0 = r1.canPreDownloadResourceByHost(r0)
            if (r0 != 0) goto L28
            r1 = 1
            goto L29
        L7f:
            android.content.Context r2 = r3.context
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r3.schemaInfo
            com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType r0 = r3.triggerType
            com.bytedance.bdp.appbase.chain.Chain r1 = com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader.requestNewMetaAndSave(r2, r1, r0)
            r0 = 61
            kotlin.jvm.internal.AFLambdaS424S0000000_11 r0 = kotlin.jvm.internal.AFLambdaS424S0000000_11.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS424S0000000_11 r0 = (kotlin.jvm.internal.AFLambdaS424S0000000_11) r0
            com.bytedance.bdp.appbase.chain.Chain r0 = r1.map(r0)
            return r0
        L96:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preloadTaskId:"
            r1.append(r0)
            java.lang.Object r0 = r5.l1
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            int r0 = r0.taskId
            r1.append(r0)
            java.lang.String r0 = " start refresh pkg"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r3] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r2)
            java.lang.Object r0 = r5.l1
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            java.lang.String r2 = r0.preloadId
            r0 = 70000(0x11170, double:3.45846E-319)
            com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil.delayFinish(r2, r0, r3)
            java.lang.Object r0 = r5.l1
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            android.content.Context r1 = r0.context
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r2 = r0.schemaInfo
            boolean r3 = r0.isPreloadAllSubPkg()
            java.lang.Object r0 = r5.l1
            com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask r0 = (com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask) r0
            com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType r4 = r0.triggerType
            com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r5 = r0.inputMetaInfo
            boolean r6 = r0.isPreloadAllPlugins()
            com.bytedance.bdp.appbase.chain.Chain r0 = com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources.LJFF(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS587S0200000_11.invoke$57(kotlin.jvm.internal.ALambdaS587S0200000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String entryPath;
        String curPage;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        String appId = ((LiveMountApiHandler) aLambdaS587S0200000_11.l1).LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String appName = ((LiveMountApiHandler) aLambdaS587S0200000_11.l1).LIZ.getAppInfo().getAppName();
        String icon = ((LiveMountApiHandler) aLambdaS587S0200000_11.l1).LIZ.getAppInfo().getIcon();
        AppConfig appConfigCache = ((AbsPkgSource) ((LiveMountApiHandler) aLambdaS587S0200000_11.l1).LIZ.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null || (entryPath = appConfigCache.getEntryPath()) == null) {
            entryPath = "";
        }
        C488650IzE c488650IzE = new C488650IzE(appId, appName, icon, entryPath, ((LiveMountApiHandler) aLambdaS587S0200000_11.l1).LIZ.getAppInfo().getToken());
        C488400Iyp c488400Iyp = (C488400Iyp) aLambdaS587S0200000_11.l0;
        String str = c488400Iyp.LIZ;
        if (!TextUtils.isEmpty(c488400Iyp.LIZIZ)) {
            curPage = ((C488400Iyp) aLambdaS587S0200000_11.l0).LIZIZ;
            Intrinsics.checkNotNull(curPage);
        } else {
            curPage = ((MiniAppStatusService) ((LiveMountApiHandler) aLambdaS587S0200000_11.l1).LIZ.getService(MiniAppStatusService.class)).getCurPage();
            if (curPage == null) {
                curPage = "";
            }
        }
        Intrinsics.checkNotNullExpressionValue(curPage, "if (!TextUtils.isEmpty(p… \"\"\n                    }");
        return new C488380Iyn(c488650IzE, str, curPage, null, ((C488400Iyp) aLambdaS587S0200000_11.l0).LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String str;
        JSONObject jSONObject;
        Flow map = (Flow) obj;
        C479120Ijr liveMessageModel = (C479120Ijr) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(liveMessageModel, "liveMessageModel");
        int i = (int) liveMessageModel.LIZ;
        if (i != 0) {
            if (i != 12014) {
                LiveMountApiHandler liveMountApiHandler = (LiveMountApiHandler) aLambdaS587S0200000_11.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get share/live_message fail: err_no = ");
                sb.append(liveMessageModel.LIZ);
                liveMountApiHandler.callbackInternalError(StringBuilderCache.release(sb));
            } else {
                BdpAppContext context = ((LiveMountApiHandler) aLambdaS587S0200000_11.l1).LIZ;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                C481660Inx.LIZ(context, liveMessageModel.LIZIZ.LIZIZ, null);
                LiveMountApiHandler liveMountApiHandler2 = (LiveMountApiHandler) aLambdaS587S0200000_11.l1;
                liveMountApiHandler2.callbackData(ApiCallbackData.Builder.createFail(liveMountApiHandler2.getApiName(), "user has no permission", 21113, 13, "U").build());
            }
            return (C488380Iyn) map.canceled();
        }
        LiveMountApiHandler liveMountApiHandler3 = (LiveMountApiHandler) aLambdaS587S0200000_11.l1;
        C488380Iyn c488380Iyn = (C488380Iyn) aLambdaS587S0200000_11.l0;
        liveMountApiHandler3.getClass();
        C479130Ijs c479130Ijs = liveMessageModel.LIZIZ;
        if (!TextUtils.isEmpty(c479130Ijs.LIZ)) {
            str = c479130Ijs.LIZ;
        } else {
            str = c488380Iyn.LIZIZ;
        }
        try {
            String str2 = c479130Ijs.LIZIZ;
            if (str2 == null) {
                str2 = "{}";
            }
            jSONObject = new JSONObject(str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.l.liv392", "merser1livmeres1", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        return C488380Iyn.LIZ(c488380Iyn, str, null, null, jSONObject, 13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String screenOrientation;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C479580Ikb c479580Ikb = (C479580Ikb) param.data;
        if (c479580Ikb == null) {
            return new NetResult(null, param.headers, param.errInfo);
        }
        ShareRequester shareRequester = (ShareRequester) aLambdaS587S0200000_11.l1;
        ShareInfoModel shareInfoModel = (ShareInfoModel) aLambdaS587S0200000_11.l0;
        shareRequester.getClass();
        C479570Ika c479570Ika = c479580Ikb.LIZ;
        if (!TextUtils.isEmpty(c479570Ika.LIZ)) {
            shareInfoModel.title = c479570Ika.LIZ;
        }
        if (!TextUtils.isEmpty(c479570Ika.LIZIZ)) {
            shareInfoModel.desc = c479570Ika.LIZIZ;
        }
        if (!TextUtils.isEmpty(c479570Ika.LIZJ)) {
            shareInfoModel.imageUrl = c479570Ika.LIZJ;
        }
        ((ShareInfoModel) aLambdaS587S0200000_11.l0).innerChannel = "token";
        if (((AbsPkgSource) ((ShareRequester) aLambdaS587S0200000_11.l1).LIZ.getService(AbsPkgSource.class)).getAppConfigCache() != null) {
            AppConfig appConfigCache = ((AbsPkgSource) ((ShareRequester) aLambdaS587S0200000_11.l1).LIZ.getService(AbsPkgSource.class)).getAppConfigCache();
            Intrinsics.checkNotNull(appConfigCache);
            screenOrientation = appConfigCache.getScreenOrientation();
        } else {
            screenOrientation = "portrait";
        }
        ((ShareInfoModel) aLambdaS587S0200000_11.l0).shareAppInfo.orientation = TextUtils.equals(screenOrientation, "landscape") ? 1 : 0;
        return new NetResult((ShareInfoModel) aLambdaS587S0200000_11.l0, param.headers, param.errInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        boolean z;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        ShareRequester shareRequester = (ShareRequester) aLambdaS587S0200000_11.l1;
        ShareInfoModel shareInfoModel = (ShareInfoModel) aLambdaS587S0200000_11.l0;
        shareRequester.getClass();
        C479550IkY c479550IkY = new C479550IkY(shareRequester.LJII());
        c479550IkY.LIZIZ = shareRequester.getAppIdParam();
        c479550IkY.LIZJ = shareInfoModel.title;
        c479550IkY.LIZLLL = shareInfoModel.imageUrl;
        c479550IkY.LJ = shareInfoModel.desc;
        c479550IkY.LJFF = shareInfoModel.innerChannel;
        c479550IkY.LJI = shareInfoModel.shareType;
        c479550IkY.LJII = shareInfoModel.shareToken;
        c479550IkY.LJIIIIZZ = shareInfoModel.queryString;
        String valueFromQuery = shareInfoModel.getValueFromQuery("circle_id");
        String valueFromQuery2 = shareInfoModel.getValueFromQuery("post_id");
        JSONObject jSONObject = new JSONObject();
        if (valueFromQuery != null && valueFromQuery.length() != 0) {
            jSONObject.put("circle_id", valueFromQuery);
        }
        if (valueFromQuery2 != null && valueFromQuery2.length() != 0) {
            jSONObject.put("post_id", valueFromQuery2);
        }
        c479550IkY.LJIIL = jSONObject;
        JSONArray jSONArray = shareInfoModel.taskIds;
        if (jSONArray != null && jSONArray.length() > 0) {
            c479550IkY.LJIIIZ = shareInfoModel.taskIds.toString();
        }
        JSONObject bdpLog = shareInfoModel.shareExtra.getBdpLogParam();
        String signature = ((SignatureContextService) shareRequester.LIZ.getService(SignatureContextService.class)).getSignature();
        if (signature.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            JsonUtils.Companion companion = JsonUtils.Companion;
            Intrinsics.checkNotNullExpressionValue(bdpLog, "bdpLog");
            companion.safePutObj(bdpLog, "xxig", signature);
        }
        if (Intrinsics.areEqual(shareInfoModel.from, "rewardVideo")) {
            JsonUtils.Companion companion2 = JsonUtils.Companion;
            Intrinsics.checkNotNullExpressionValue(bdpLog, "bdpLog");
            companion2.safePutObj(bdpLog, "is_from_ad_share", ProfileManager.VERSION);
        }
        if (valueFromQuery != null && valueFromQuery.length() != 0) {
            JsonUtils.Companion companion3 = JsonUtils.Companion;
            Intrinsics.checkNotNullExpressionValue(bdpLog, "bdpLog");
            companion3.safePutObj(bdpLog, "circle_id", valueFromQuery);
        }
        if (valueFromQuery2 != null && valueFromQuery2.length() != 0) {
            JsonUtils.Companion companion4 = JsonUtils.Companion;
            Intrinsics.checkNotNullExpressionValue(bdpLog, "bdpLog");
            companion4.safePutObj(bdpLog, "post_id", valueFromQuery2);
        }
        c479550IkY.LJIIJ = bdpLog;
        c479550IkY.LJIIJJI = shareInfoModel.shareExtra.toJson();
        return ((ShareRequester) aLambdaS587S0200000_11.l1).LIZJ(new C477240Igp(c479550IkY));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = miniAppMetaInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, "https://ma.zijieapi.com", "/api/apps/v1/video/get_analysis_info");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse("https://ma.zijieapi.com").buildUpon().path("/api/apps/v1/video/get_analysis_info");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", ((C478890IjU) ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1)).LIZIZ);
            String str = ((C478890IjU) ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1)).LIZLLL;
            if (str == null) {
                str = "";
            }
            jSONObject.put("room_id", str);
            String str2 = ((C478890IjU) ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1)).LIZJ;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("video_id", str2);
            jSONObject.put(Constants.APP_ID, ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            String str3 = ((C478890IjU) ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1)).LJ;
            if (str3 != null) {
                jSONObject.put("uid", str3);
            }
            String str4 = ((C478890IjU) ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1)).LJFF;
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put("schema", str4);
            bdpRequest.setData(((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsGetAnalysisInfoRequester absGetAnalysisInfoRequester = (AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absGetAnalysisInfoRequester.getClass();
            ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1).doRequest("GetAnalysisInfo", bdpRequest);
            ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                C478910IjW data = C478900IjV.LIZ(jSONObject2);
                AbsGetAnalysisInfoRequester absGetAnalysisInfoRequester2 = (AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1;
                Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                absGetAnalysisInfoRequester2.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                netResult = new NetResult<>(data, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
            } else {
                AbsGetAnalysisInfoRequester absGetAnalysisInfoRequester3 = (AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absGetAnalysisInfoRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsGetAnalysisInfoRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String hostUrl = ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).getHostUrl("ReportPay");
            ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, hostUrl, "/api/apps/order/upload_order_info");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(hostUrl).buildUpon().path("/api/apps/order/upload_order_info");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).getAidParam());
            String appIdParam = ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).getAppIdParam();
            if (appIdParam != null) {
                jSONObject.put(Constants.APP_ID, appIdParam);
            }
            String userId = ((HostInfoService) ((C476360IfP) ((AbsReportPayRequester) aLambdaS587S0200000_11.l1)).LIZ.getService(HostInfoService.class)).getHostAppUserInfo().getUserId();
            if (userId != null) {
                jSONObject.put("uid", userId);
            }
            String secUserId = ((HostInfoService) ((C476360IfP) ((AbsReportPayRequester) aLambdaS587S0200000_11.l1)).LIZ.getService(HostInfoService.class)).getHostAppUserInfo().getSecUserId();
            if (secUserId != null) {
                jSONObject.put("sec_user_id", secUserId);
            }
            ((C476360IfP) ((AbsReportPayRequester) aLambdaS587S0200000_11.l1)).getClass();
            String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
            if (strValueOf != null) {
                jSONObject.put("order_no", strValueOf);
            }
            bdpRequest.setData(((AbsReportPayRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsReportPayRequester absReportPayRequester = (AbsReportPayRequester) aLambdaS587S0200000_11.l1;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absReportPayRequester.getClass();
            ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).doRequest("ReportPay", bdpRequest);
            ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("errcode");
                if (i == 0) {
                    AbsReportPayRequester absReportPayRequester2 = (AbsReportPayRequester) aLambdaS587S0200000_11.l1;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absReportPayRequester2.getClass();
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(jSONObject2, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("errmsg"), null, null));
                }
            } else {
                AbsReportPayRequester absReportPayRequester3 = (AbsReportPayRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absReportPayRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsReportPayRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        String newHostUrl;
        HashMap map;
        String appId;
        Flow map2 = (Flow) obj;
        Intrinsics.checkNotNullParameter(map2, "$this$map");
        try {
            newHostUrl = ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("OpenId");
            ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/user/openid");
            map = new HashMap();
            appId = ((SandboxAppService) ((com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester) ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1)).LIZ.getService(SandboxAppService.class)).getAppId();
        } finally {
            try {
                ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        if (appId != null) {
            if (appId.length() == 0) {
                throw new ReqParamError("appid is empty!");
            }
            map.put("appid", appId);
            ((com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester) ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1)).getClass();
            String appId2 = BdpAppInfoUtil.getInstance().getAppId();
            if (appId2 != null) {
                if (appId2.length() == 0) {
                    throw new ReqParamError("aid is empty!");
                }
                map.put("aid", appId2);
                Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/user/openid");
                for (Map.Entry entry : map.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("GET");
                bdpRequest.setNeedAddCommonParam(true);
                bdpRequest.addHeader("X-Tma-Host-Sessionid", ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
                AbsUserInfoRequester absUserInfoRequester = (AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                absUserInfoRequester.getClass();
                ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map, bdpRequest);
                BdpResponse bdpResponseDoRequest = ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).doRequest("OpenId", bdpRequest);
                ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                    int i = jSONObject.getInt("err_no");
                    if (i == 0) {
                        C478330Iia data = C478340Iib.LIZ(jSONObject);
                        AbsUserInfoRequester absUserInfoRequester2 = (AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                        Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                        absUserInfoRequester2.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
                    }
                } else {
                    AbsUserInfoRequester absUserInfoRequester3 = (AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absUserInfoRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                ((AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            }
            throw new ReqParamError("aid is null");
        }
        throw new ReqParamError("appid is null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        InteractViewService interactViewService = (InteractViewService) ((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).getAppContext().getService(InteractViewService.class);
        String sonicViewIdOrNull = interactViewService.getSonicViewIdOrNull();
        if (sonicViewIdOrNull == null) {
            sonicViewIdOrNull = "0";
        }
        String floatSonicViewIdOrNull = interactViewService.getFloatSonicViewIdOrNull();
        if (floatSonicViewIdOrNull == null) {
            floatSonicViewIdOrNull = "0";
        }
        if (Intrinsics.areEqual(sonicViewIdOrNull, "0")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalidate sonic id:");
            sb.append(sonicViewIdOrNull);
            BdpLogger.logOrThrow("LaunchSchedulerServiceI", StringBuilderCache.release(sb));
        }
        if (Intrinsics.areEqual(floatSonicViewIdOrNull, "0") && interactViewService.hasSubView()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invalidate subView sonic id:");
            sb2.append(floatSonicViewIdOrNull);
            BdpLogger.logOrThrow("LaunchSchedulerServiceI", StringBuilderCache.release(sb2));
        }
        final JSONObject jSONObject = (JSONObject) aLambdaS587S0200000_11.l0;
        if (jSONObject != null) {
            TMPRuntime mTMPRuntime = ((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).getMTMPRuntime();
            mTMPRuntime.getClass();
            mTMPRuntime.postOnJsc(new JsEngine.ScopeCallback() { // from class: X.0IY3
                @Override // com.he.jsbinding.JsEngine.ScopeCallback
                public final void run(JsScopedContext jsScopedContext) {
                    JSONObject jSONObject2 = jSONObject;
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        jsScopedContext.pushSerialized(V8Serializer.serialize(byteBufferAlloc, jSONObject2));
                        BufferPool.release(byteBufferAlloc);
                        jsScopedContext.global().set("extGameConfig");
                    } catch (Throwable th) {
                        BufferPool.release(byteBufferAlloc);
                        throw th;
                    }
                }
            });
        }
        ((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).reportSonicReady();
        int viewWidth = interactViewService.getViewWidth();
        int viewHeight = interactViewService.getViewHeight();
        int floatViewWidth = interactViewService.getFloatViewWidth();
        int floatViewHeight = interactViewService.getFloatViewHeight();
        if (Intrinsics.areEqual(((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).getLaunchType(), "independent")) {
            Pair<Integer, Integer> pairLIZ = C472670IYs.LIZ(((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).getAppContext(), viewWidth, viewHeight);
            viewWidth = pairLIZ.getFirst().intValue();
            viewHeight = pairLIZ.getSecond().intValue();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sonicView ready sonicId:");
        sb3.append(sonicViewIdOrNull);
        sb3.append(" width:");
        sb3.append(viewWidth);
        sb3.append(" height:");
        sb3.append(viewHeight);
        BdpLogger.i("LaunchSchedulerServiceI", StringBuilderCache.release(sb3));
        TMPRuntime mTMPRuntime2 = ((InteractLaunchSchedulerServiceImpl) aLambdaS587S0200000_11.l1).getMTMPRuntime();
        C472650IYq c472650IYq = new C472650IYq();
        c472650IYq.LIZ.put("sonicId", sonicViewIdOrNull);
        c472650IYq.LIZ.put("width", Integer.valueOf(viewWidth));
        c472650IYq.LIZ.put("height", Integer.valueOf(viewHeight));
        c472650IYq.LIZ.put("subViewSonicId", floatSonicViewIdOrNull);
        c472650IYq.LIZ.put("subViewWidth", Integer.valueOf(floatViewWidth));
        c472650IYq.LIZ.put("subViewHeight", Integer.valueOf(floatViewHeight));
        return mTMPRuntime2.sendJsonDataToJsCore("onSonicViewReady", new BdpCpApiInvokeParam(c472650IYq.LIZ).toJson().toJson(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String gameHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("generateUrl");
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/apps/im/url/generate");
            HashMap map2 = new HashMap();
            JSONObject jSONObject = new JSONObject();
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester absCustomerServiceRequester = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1;
            jSONObject.put("aid", absCustomerServiceRequester.getAidParam());
            jSONObject.put("appid", absCustomerServiceRequester.getAppIdParam());
            jSONObject.put("os", absCustomerServiceRequester.getOSTypeParam());
            Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/im/url/generate");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
            bdpRequest.addHeader("Content-Type", "application/json; encoding=utf-8");
            bdpRequest.setMethod("POST");
            bdpRequest.setData(((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester absCustomerServiceRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absCustomerServiceRequester2.check_GenerateUrl_RequestValidOrThrow(map2, headers);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).doRequest("generateUrl", bdpRequest);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    GenerateUrlModel model = GenerateUrlModel.Companion.parseModel(jSONObject2);
                    com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester absCustomerServiceRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absCustomerServiceRequester3.check_GenerateUrl_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester absCustomerServiceRequester4 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absCustomerServiceRequester4.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsCustomerServiceRequester$requestGenerateUrl$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester absCustomerServiceRequester5 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absCustomerServiceRequester5, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String gameHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("GetCollectList");
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/apps/collect/getcollectlist");
            HashMap map2 = new HashMap();
            map2.put("aid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).getAidParam());
            map2.put("appid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/collect/getcollectlist");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("GET");
            bdpRequest.setNeedAddCommonParam(true);
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester absFavoriteRequester = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absFavoriteRequester.check_GetCollectList_RequestValidOrThrow(map2, headers);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).doRequest("GetCollectList", bdpRequest);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject.getInt("error");
                if (i == 0) {
                    GetCollectListModel model = GetCollectListModel.Companion.parseModel(jSONObject);
                    com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester absFavoriteRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absFavoriteRequester2.check_GetCollectList_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("message"), null, null));
                }
            } else {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester absFavoriteRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absFavoriteRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsFavoriteRequester$requestGetCollectList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester absFavoriteRequester4 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFavoriteRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absFavoriteRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String gameHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("MediaFollow");
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/apps/follow/media/follow");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/follow/media/follow");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getAidNumParam());
            jSONObject.put(Constants.APP_ID, ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            String platformSessionParam = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam();
            if (platformSessionParam != null) {
                jSONObject.put("session", platformSessionParam);
            }
            jSONObject.put("device_id", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getDevicesIdNumParam());
            bdpRequest.setData(((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absFollowRequester.check_MediaFollow_RequestValidOrThrow(map2, headers);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).doRequest("MediaFollow", bdpRequest);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    MediaFollowModel model = MediaFollowModel.Companion.parseModel(jSONObject2);
                    com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absFollowRequester2.check_MediaFollow_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absFollowRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsFollowRequester$requestMediaFollow$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester4 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absFollowRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String gameHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("MediaGet");
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/apps/follow/media/get");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/follow/media/get");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getAidNumParam());
            jSONObject.put(Constants.APP_ID, ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            String platformSessionParam = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam();
            if (platformSessionParam != null) {
                jSONObject.put("session", platformSessionParam);
            }
            jSONObject.put("device_id", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getDevicesIdNumParam());
            bdpRequest.setData(((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absFollowRequester.check_MediaGet_RequestValidOrThrow(map2, headers);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).doRequest("MediaGet", bdpRequest);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    MediaGetModel model = MediaGetModel.Companion.parseModel(jSONObject2);
                    com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absFollowRequester2.check_MediaGet_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absFollowRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsFollowRequester$requestMediaGet$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester4 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absFollowRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String gameHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("state");
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/apps/follow/state");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/follow/state");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getAidNumParam());
            jSONObject.put(Constants.APP_ID, ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            String platformSessionParam = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam();
            if (platformSessionParam != null) {
                jSONObject.put("session", platformSessionParam);
            }
            jSONObject.put("device_id", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).getDevicesIdNumParam());
            bdpRequest.setData(((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absFollowRequester.check_State_RequestValidOrThrow(map2, headers);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).doRequest("state", bdpRequest);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    StateModel model = StateModel.Companion.parseModel(jSONObject2);
                    com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absFollowRequester2.check_State_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absFollowRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsFollowRequester$requestState$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester absFollowRequester4 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFollowRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absFollowRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String hostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).getHostUrl("ReportPay");
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, hostUrl, "/api/apps/order/upload_order_info");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(hostUrl).buildUpon().path("/api/apps/order/upload_order_info");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).getAidParam());
            String appIdParam = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).getAppIdParam();
            if (appIdParam != null) {
                jSONObject.put(Constants.APP_ID, appIdParam);
            }
            String uidParam = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).getUidParam();
            if (uidParam != null) {
                jSONObject.put("uid", uidParam);
            }
            String secUidParam = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).getSecUidParam();
            if (secUidParam != null) {
                jSONObject.put("sec_user_id", secUidParam);
            }
            String orderOnParam = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).getOrderOnParam();
            if (orderOnParam != null) {
                jSONObject.put("order_no", orderOnParam);
            }
            bdpRequest.setData(((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester absReportPayRequester = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absReportPayRequester.check_ReportPay_RequestValidOrThrow(map2, headers);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).doRequest("ReportPay", bdpRequest);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("errcode");
                if (i == 0) {
                    com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester absReportPayRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absReportPayRequester2.check_ReportPay_ResultValidOrThrow(jSONObject2, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(jSONObject2, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("errmsg"), null, null));
                }
            } else {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester absReportPayRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absReportPayRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsReportPayRequester$requestReportPay$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester absReportPayRequester4 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absReportPayRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String gameHostUrl = ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("SubscribeQuery");
            ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/apps/subscribe_notification/user/v2/query");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/subscribe_notification/user/v2/query");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).getAidNumParam());
            jSONObject.put(Constants.APP_ID, ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            bdpRequest.setData(((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsSubscribeRequester absSubscribeRequester = (AbsSubscribeRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absSubscribeRequester.check_SubscribeQuery_RequestValidOrThrow(map2, headers);
            ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).doRequest("SubscribeQuery", bdpRequest);
            ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    SubscribeQueryModel model = SubscribeQueryModel.Companion.parseModel(jSONObject2);
                    AbsSubscribeRequester absSubscribeRequester2 = (AbsSubscribeRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absSubscribeRequester2.check_SubscribeQuery_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsSubscribeRequester absSubscribeRequester3 = (AbsSubscribeRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absSubscribeRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((AbsSubscribeRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsSubscribeRequester$requestSubscribeQuery$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((AbsSubscribeRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((AbsSubscribeRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                AbsSubscribeRequester absSubscribeRequester4 = (AbsSubscribeRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absSubscribeRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String newHostUrl;
        String str;
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            if (!((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).appContext.getAppInfo().isInteractGame()) {
                newHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("OpenId");
            } else {
                newHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("OpenId");
            }
            if (((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).appContext.getAppInfo().isInteractGame()) {
                str = "/api/apps/user/openid";
            } else {
                str = "/mgplatform/api/apps/user/openid";
            }
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, str);
            HashMap map2 = new HashMap();
            String query_OpenId_Appid = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getQuery_OpenId_Appid();
            if (query_OpenId_Appid.length() == 0) {
                throw new ReqParamError("appid is empty!");
            }
            map2.put("appid", query_OpenId_Appid);
            String query_OpenId_Aid = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getQuery_OpenId_Aid();
            if (query_OpenId_Aid.length() == 0) {
                throw new ReqParamError("aid is empty!");
            }
            map2.put("aid", query_OpenId_Aid);
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path(str);
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("GET");
            bdpRequest.setNeedAddCommonParam(true);
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absUserInfoRequester.check_OpenId_RequestValidOrThrow(map2, headers);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).doRequest("OpenId", bdpRequest);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject.getInt("err_no");
                if (i == 0) {
                    OpenIdModel model = OpenIdModel.Companion.parseModel(jSONObject);
                    com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absUserInfoRequester2.check_OpenId_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
                }
            } else {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absUserInfoRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsUserInfoRequester$requestOpenId$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester4 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absUserInfoRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String newHostUrl;
        String str;
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            if (!((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).appContext.getAppInfo().isInteractGame()) {
                newHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("QueryHealth");
            } else {
                newHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("QueryHealth");
            }
            if (((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).appContext.getAppInfo().isInteractGame()) {
                str = "/api/apps/health/query_health";
            } else {
                str = "/mgplatform/api/apps/health/query_health";
            }
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, str);
            HashMap map2 = new HashMap();
            map2.put(Constants.APP_ID, ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            map2.put("session_id", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam());
            map2.put("aid", ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).getAidParam());
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path(str);
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("GET");
            com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absUserInfoRequester.check_QueryHealth_RequestValidOrThrow(map2, headers);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).doRequest("QueryHealth", bdpRequest);
            ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject.getInt("errcode");
                if (i == 0) {
                    QueryHealthModel model = QueryHealthModel.Companion.parseModel(jSONObject);
                    com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absUserInfoRequester2.check_QueryHealth_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("message"), null, null));
                }
            } else {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absUserInfoRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsUserInfoRequester$requestQueryHealth$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester absUserInfoRequester4 = (com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absUserInfoRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        String str;
        Collection<String> collectionLIZIZ;
        byte[] fileData;
        Flow map = (Flow) obj;
        LinkedHashMap it = (LinkedHashMap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) GameRuntimeCache.LIZLLL.getValue()).booleanValue()) {
            MiniAppMetaInfo miniAppMetaInfo = ((MiniAppFileDao) aLambdaS587S0200000_11.l0).metaInfo;
            if (miniAppMetaInfo.mixType == 2) {
                List<MiniAppPkgInfo> pkgList = miniAppMetaInfo.getPkgList();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : pkgList) {
                    if (ArraysKt___ArraysKt.contains(NormalGameRuntimeCache.LIZIZ, ((MiniAppPkgInfo) obj3).root)) {
                        arrayList.add(obj3);
                    }
                }
                UnityGameRuntimeCache unityGameRuntimeCache = UnityGameRuntimeCache.LIZ;
                long jLongValue = ((Number) UnityGameRuntimeCache.LJIIJJI.getValue()).longValue();
                long jLongValue2 = ((Number) UnityGameRuntimeCache.LJIIL.getValue()).longValue();
                long jLongValue3 = ((Number) UnityGameRuntimeCache.LJIILIIL.getValue()).longValue();
                int iIntValue = ((Number) UnityGameRuntimeCache.LJIIIZ.getValue()).intValue();
                LinkedHashMap linkedHashMap = (LinkedHashMap) aLambdaS587S0200000_11.l1;
                MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS587S0200000_11.l0;
                Iterator it2 = arrayList.iterator();
                long length = 0;
                long j = 0;
                while (it2.hasNext()) {
                    MiniAppPkgInfo miniAppPkgInfo = (MiniAppPkgInfo) it2.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unity preload pkg");
                    sb.append(miniAppPkgInfo.root);
                    BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb));
                    ArrayList arrayList2 = new ArrayList();
                    linkedHashMap.put(miniAppPkgInfo.root, arrayList2);
                    boolean zAreEqual = Intrinsics.areEqual(miniAppPkgInfo.root, "data-package/");
                    boolean z = !Intrinsics.areEqual(miniAppPkgInfo.root, "data-package/");
                    if (zAreEqual) {
                        str = ".webgl.data.unityweb.bin";
                    } else {
                        str = ".webgl.wasm.code.unityweb.wasm";
                    }
                    PkgReader pkgReaderAndCached = miniAppFileDao.getPkgReaderAndCached(miniAppPkgInfo);
                    pkgReaderAndCached.waitDecoderFinish();
                    TTAPkgInfo tTAPkgInfo = pkgReaderAndCached.LJII;
                    if (tTAPkgInfo != null && (collectionLIZIZ = tTAPkgInfo.LIZIZ()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : collectionLIZIZ) {
                            if (StringsKt__StringsJVMKt.endsWith$default((String) obj4, str, false, 2, null)) {
                                arrayList3.add(obj4);
                            }
                        }
                        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList3);
                        if (str2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("unity preload pkg");
                            sb2.append(miniAppPkgInfo.root);
                            sb2.append(" fileName: ");
                            sb2.append(str2);
                            BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb2));
                            TTAPkgFile tTAPkgFileLIZ = tTAPkgInfo.LIZ(str2);
                            if (tTAPkgFileLIZ != null) {
                                int i = tTAPkgFileLIZ.size;
                                if (!z || i <= jLongValue) {
                                    if (!zAreEqual || i <= jLongValue2) {
                                        if (j < iIntValue && length + i < jLongValue3 && (fileData = pkgReaderAndCached.getFileData(str2)) != null) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("unity preload pkg");
                                            sb3.append(miniAppPkgInfo.root);
                                            sb3.append(" fileName: ");
                                            sb3.append(str2);
                                            sb3.append(", data size: ");
                                            sb3.append(fileData.length);
                                            BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb3));
                                            arrayList2.add(TuplesKt.to(str2, fileData));
                                            length += fileData.length;
                                            j++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("unity preload pkg info list: ");
                sb4.append(arrayList);
                BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb4));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        long j;
        Flow join = (Flow) obj;
        JSONObject data = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(data, "data");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        com.tt.miniapp.jsbridge.JscCoreService jscCoreService = (com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1;
        JsRuntimeService jsRuntimeService = jscCoreService.mJsc;
        String tag = jscCoreService.getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#sendOnAppRoute send renderType:");
        sb.append(((RouteData) aLambdaS587S0200000_11.l0).renderType.getTypeName());
        sb.append(" routeType:");
        sb.append(((RouteData) aLambdaS587S0200000_11.l0).routeType);
        sb.append(" webId:");
        sb.append(((RouteData) aLambdaS587S0200000_11.l0).renderViewId);
        sb.append(" pageUrl=");
        sb.append(((RouteData) aLambdaS587S0200000_11.l0).pageUrl);
        jsRuntimeService.logInfo(tag, StringBuilderCache.release(sb));
        ((PageTimeline) ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext().getService(PageTimeline.class)).sendAppRoute((RouteData) aLambdaS587S0200000_11.l0);
        JsRuntimeService jsRuntimeService2 = ((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).mJsc;
        Integer numValueOf = Integer.valueOf(((RouteData) aLambdaS587S0200000_11.l0).renderViewId);
        if (Intrinsics.areEqual(((RouteData) aLambdaS587S0200000_11.l0).routeType, "appLaunch")) {
            j = 4;
        } else {
            j = 6;
        }
        Chain<N> map = jsRuntimeService2.sendStringDataToJsCore("onAppRoute", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, numValueOf, Long.valueOf(j)).map(AFLambdaS424S0000000_11.get$arr$(201));
        ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendOnAppRouteFromWebView(((com.tt.miniapp.jsbridge.JscCoreService) aLambdaS587S0200000_11.l1).getAppContext(), data);
        List listEmptyList = (List) join.get("_waitJsFilesDone_");
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(map, (Chain<Throwable>) 558)).appendJoin(new ALambdaS587S0200000_11(listEmptyList, (List<String>) aLambdaS587S0200000_11.l1, (com.tt.miniapp.jsbridge.JscCoreService) 225)).combine(AFLambdaS424S0000000_11.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        String strOptString;
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        if (!IndicatorsManager.INSTANCE.checkReqCountLimit((MiniAppContext) aLambdaS587S0200000_11.l0)) {
            String appId = ((MiniAppContext) aLambdaS587S0200000_11.l0).getAppInfo().getAppId();
            if (appId != null) {
                ConcurrentHashMap<String, AtomicInteger> concurrentHashMap = IndicatorsManager.quotaReqCountMap;
                AtomicInteger atomicInteger = new AtomicInteger(0);
                atomicInteger.incrementAndGet();
                AtomicInteger atomicIntegerPutIfAbsent = concurrentHashMap.putIfAbsent(appId, atomicInteger);
                if (atomicIntegerPutIfAbsent != null) {
                    atomicIntegerPutIfAbsent.incrementAndGet();
                }
            }
            String appId2 = ((MiniAppContext) aLambdaS587S0200000_11.l0).getAppInfo().getAppId();
            String str = "";
            if (appId2 == null) {
                appId2 = "";
            }
            long type = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getType();
            String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(((MiniAppContext) aLambdaS587S0200000_11.l0).getAppInfo().getAppId());
            if (deviceId == null) {
                deviceId = "";
            }
            C481260InJ c481260InJ = new C481260InJ(appId2, type, deviceId);
            C481280InL c481280InL = new C481280InL();
            c481260InJ.LJ = c481280InL;
            c481280InL.LIZIZ = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getPagePath();
            int type2 = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getType();
            String string = null;
            if (type2 != 4) {
                if (type2 != 5) {
                    if (type2 == 6 || type2 == 7) {
                        C481300InN c481300InN = new C481300InN();
                        c481300InN.LIZ = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getHttpPath();
                        Integer httpCode = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getHttpCode();
                        if (httpCode != null) {
                            string = httpCode.toString();
                        }
                        c481300InN.LIZIZ = string;
                        c481280InL.LIZLLL = c481300InN;
                    }
                } else {
                    c481280InL.LIZ = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getVideoEvent();
                }
            } else {
                C481310InO c481310InO = new C481310InO();
                String title = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getTitle();
                if (title == null) {
                    title = "";
                }
                c481310InO.LIZ = title;
                String content = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getContent();
                if (content != null) {
                    str = content;
                }
                c481310InO.LIZIZ = str;
                c481280InL.LIZJ = c481310InO;
            }
            StabilityCheckPolicyAPI stabilityCheckPolicyAPI = new StabilityCheckPolicyAPI((MiniAppContext) aLambdaS587S0200000_11.l0);
            C475650IeG c475650IeG = new C475650IeG(c481260InJ);
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_evidence_config");
            if (settings != null && (strOptString = settings.optString("get_quota_url")) != null && URLUtil.isNetworkUrl(strOptString)) {
                Uri uri = Uri.parse(strOptString);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getScheme());
                sb.append("://");
                sb.append(uri.getHost());
                c475650IeG.LIZIZ = StringBuilderCache.release(sb);
                c475650IeG.LIZJ = String.valueOf(uri.getPath());
            }
            return stabilityCheckPolicyAPI.requestStabilityAuthorizeQuotaApi(c475650IeG);
        }
        throw new Event("quota req limit");
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws Event {
        String strOptString;
        Flow join = (Flow) obj;
        BlankViewUtil.DetectResult result = (BlankViewUtil.DetectResult) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload screenshot:");
        sb.append(result.getErrMsg());
        sb.append("imageUri ");
        sb.append(result.getImageUri());
        BdpLogger.d("IndicatorsManager", StringBuilderCache.release(sb));
        String imageUri = result.getImageUri();
        if (imageUri != null && imageUri.length() != 0) {
            String appId = ((MiniAppContext) aLambdaS587S0200000_11.l0).getAppInfo().getAppId();
            String str = "";
            if (appId == null) {
                appId = "";
            }
            String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(((MiniAppContext) aLambdaS587S0200000_11.l0).getAppInfo().getAppId());
            if (deviceId == null) {
                deviceId = "";
            }
            String imageUri2 = result.getImageUri();
            if (imageUri2 == null) {
                imageUri2 = "";
            }
            C481270InK c481270InK = new C481270InK(appId, ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getType(), deviceId, imageUri2);
            C481290InM c481290InM = new C481290InM();
            c481290InM.LIZIZ = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getPagePath();
            c481270InK.LJFF = c481290InM;
            int type = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getType();
            String string = null;
            if (type != 4) {
                if (type != 5) {
                    if (type == 6 || type == 7) {
                        C481320InP c481320InP = new C481320InP();
                        c481320InP.LIZ = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getHttpPath();
                        Integer httpCode = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getHttpCode();
                        if (httpCode != null) {
                            string = httpCode.toString();
                        }
                        c481320InP.LIZIZ = string;
                        c481290InM.LIZLLL = c481320InP;
                    }
                } else {
                    String videoEvent = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getVideoEvent();
                    if (videoEvent != null) {
                        str = videoEvent;
                    }
                    c481290InM.LIZ = str;
                }
            } else {
                C481330InQ c481330InQ = new C481330InQ();
                String title = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getTitle();
                if (title == null) {
                    title = "";
                }
                c481330InQ.LIZ = title;
                String content = ((IBdpScreenshotFeedbackService.VoucherParams) aLambdaS587S0200000_11.l1).getContent();
                if (content != null) {
                    str = content;
                }
                c481330InQ.LIZIZ = str;
                c481290InM.LIZJ = c481330InQ;
            }
            StabilityCheckPolicyAPI stabilityCheckPolicyAPI = new StabilityCheckPolicyAPI((MiniAppContext) aLambdaS587S0200000_11.l0);
            C475640IeF c475640IeF = new C475640IeF(c481270InK);
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_evidence_config");
            if (settings != null && (strOptString = settings.optString("submit_evidence_url")) != null && URLUtil.isNetworkUrl(strOptString)) {
                Uri uri = Uri.parse(strOptString);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(uri.getScheme());
                sb2.append("://");
                sb2.append(uri.getHost());
                c475640IeF.LIZIZ = StringBuilderCache.release(sb2);
                c475640IeF.LIZJ = String.valueOf(uri.getPath());
            }
            return stabilityCheckPolicyAPI.requestUploadScreenshot(c475640IeF);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("upload screenshot exception: ");
        sb3.append(result.getErrMsg());
        throw new Event(StringBuilderCache.release(sb3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        IBaseBundleVersionInfo versionInfo;
        Map map;
        Flow join = (Flow) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        ((PageTimeline) ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LIZ.getService(PageTimeline.class)).setCreateLaunchRouteParamTime(Long.valueOf(System.currentTimeMillis()));
        final PageRouteParams pageRouteParams = (PageRouteParams) it.getFirst();
        final AppConfig appConfig = (AppConfig) it.getSecond();
        if (pageRouteParams.renderType == RenderType.WEB) {
            AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS587S0200000_11.l1;
            String appId = ((SchemaInfo) aLambdaS587S0200000_11.l0).getAppId();
            String path = pageRouteParams.getPath();
            appLaunchScheduler.getClass();
            PathConfig pathConfig = appConfig.getPathConfig(path);
            BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
            BaseBundleModel baseBundle = ((JsRuntimeService) appLaunchScheduler.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
            if (baseBundle != null) {
                versionInfo = baseBundle.getBaseBundleModel().getVersionInfo();
            } else {
                versionInfo = null;
            }
            if (pathConfig != null && (map = (Map) pathConfig.LJIILLIIL.getValue()) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadLynxComponent: ");
                    sb.append((String) entry.getKey());
                    BdpLogger.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
                    bdpAnnieContainerService.preloadLynxPage(AppConfigParser.LIZ((String) entry.getValue(), appId, versionInfo), false);
                }
            }
            AppLaunchScheduler appLaunchScheduler2 = (AppLaunchScheduler) aLambdaS587S0200000_11.l1;
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS587S0200000_11.l0;
            appLaunchScheduler2.LIZ.getLog().i("AbsLaunchScheduler", "#doAppServiceAndRoute");
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.nonCancel();
            BdpTask.Priority priority = BdpTask.Priority.V_HIGH;
            builder.priority(priority);
            builder.trace("observerStartAppServiceFinish start");
            builder.runnable(new ALambdaS842S0100000_11(appLaunchScheduler2, 32));
            builder.start();
            Chain<Object> chainCreate = Chain.Companion.create();
            BdpTask.Builder builder2 = new BdpTask.Builder();
            builder2.nonCancel();
            builder2.onOWN();
            builder2.priority(priority);
            chainCreate.postOnTask(builder2);
            MultiOptional<Object> multiOptionalAsMulti = chainCreate.asMulti();
            multiOptionalAsMulti.autoPost();
            multiOptionalAsMulti.trace("executeAppService&AppLaunch");
            MultiOptional1<Object, N1> multiOptional1AppendJoin = multiOptionalAsMulti.appendJoin(new ALambdaS948S0100000_11(appLaunchScheduler2, 76));
            multiOptional1AppendJoin.trace("executeAppRouteV2");
            return multiOptional1AppendJoin.appendJoin(new ALambdaS172S0400000_11(appLaunchScheduler2, schemaInfo, pageRouteParams, appConfig, 5)).combine(AFLambdaS424S0000000_11.get$arr$(19));
        }
        Lazy lazy = BdpAnnieConfig.LIZ;
        if (BdpAnnieConfig.LIZ(((SchemaInfo) aLambdaS587S0200000_11.l0).getAppId())) {
            ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LJIIIZ();
        }
        if (((Boolean) BdpAnnieConfig.LJFF.getValue()).booleanValue()) {
            final AppLaunchScheduler appLaunchScheduler3 = (AppLaunchScheduler) aLambdaS587S0200000_11.l1;
            BdpPool.urgentRunOnMain(new Runnable() { // from class: X.0IXG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((AppbrandViewWindowRoot) appLaunchScheduler3.LJ.getValue()).setupLaunch(appConfig, pageRouteParams);
                }
            }, "setupLaunch");
        } else {
            ((AppbrandViewWindowRoot) ((AppLaunchScheduler) aLambdaS587S0200000_11.l1).LJ.getValue()).setupLaunch(appConfig, pageRouteParams);
        }
        return Chain.Companion.simple(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws JSONException {
        int iBuildNativeErrorCode;
        String str;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C478440Iil c478440Iil = (C478440Iil) param.data;
        if (c478440Iil != null) {
            Lazy<JSONObject> lazy = com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester.LIZIZ;
            BdpAppContext appContext = ((MiniAppPlatformServiceImpl) aLambdaS587S0200000_11.l1).getAppContext();
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            boolean zLIZ = C478450Iim.LIZ(appContext);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", c478440Iil.LIZ.LIZIZ);
            jSONObject.put("anonymousCode", c478440Iil.LIZ.LIZJ);
            jSONObject.put("isLogin", c478440Iil.LIZ.LIZ);
            if (zLIZ) {
                jSONObject.put("cloudCode", c478440Iil.LIZ.LJII);
                jSONObject.put("cloudAnonymousCode", c478440Iil.LIZ.LJIIIIZZ);
            }
            String str2 = c478440Iil.LIZ.LIZLLL;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            ((ExtendDataFetchListener) aLambdaS587S0200000_11.l0).onCompleted(ExtendDataFetchResult.Companion.createOK(new LoginPlatformResult(str2, jSONObject)));
            if (((c478440Iil.LIZ.LJII != null && (!StringsKt__StringsKt.isBlank(r0))) || ((str = c478440Iil.LIZ.LJIIIIZZ) != null && (!StringsKt__StringsKt.isBlank(str)))) && !zLIZ) {
                BdpAppContext appContext2 = ((MiniAppPlatformServiceImpl) aLambdaS587S0200000_11.l1).getAppContext();
                Intrinsics.checkNotNullExpressionValue(appContext2, "appContext");
                AwemeCloudRequester awemeCloudRequester = new AwemeCloudRequester(appContext2);
                C478470Iio c478470Iio = c478440Iil.LIZ;
                String str4 = c478470Iio.LJII;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = c478470Iio.LJIIIIZZ;
                if (str5 != null) {
                    str3 = str5;
                }
                awemeCloudRequester.LIZLLL(str4, str3, false);
            }
        } else {
            ErrorInfo errorInfo = param.errInfo;
            Throwable th = errorInfo.tr;
            if (th != null) {
                iBuildNativeErrorCode = BdpRequestHelper.INSTANCE.buildNativeErrorCode(th);
            } else {
                iBuildNativeErrorCode = errorInfo.errCode;
            }
            switch (iBuildNativeErrorCode) {
                case -108:
                case -107:
                case -106:
                case -104:
                case -103:
                case -102:
                    ((ExtendDataFetchListener) aLambdaS587S0200000_11.l0).onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) LoginError.USER_NETWORK_ERROR, BdpRequestHelper.INSTANCE.buildNativeErrorMsg(iBuildNativeErrorCode), (String) null));
                    break;
                case -105:
                default:
                    ((ExtendDataFetchListener) aLambdaS587S0200000_11.l0).onCompleted(NetResultHelper.convertExtendDataServerError(param.errInfo, null));
                    break;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("queryJoinAuthAppInfo");
            ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/v1/union_auth/info");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/v1/union_auth/info");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.setNeedAddCommonParam(true);
            bdpRequest.setDyeTagType(Boolean.FALSE);
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("c_client_key", ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            jSONObject.put("session", ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam());
            jSONObject.put("aid", ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).getAidParam());
            bdpRequest.setData(((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsJointAuthAppInfoRequester absJointAuthAppInfoRequester = (AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absJointAuthAppInfoRequester.getClass();
            ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).doRequest("queryJoinAuthAppInfo", bdpRequest);
            ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    C0JBH data = C0JBG.LIZ(jSONObject2);
                    AbsJointAuthAppInfoRequester absJointAuthAppInfoRequester2 = (AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absJointAuthAppInfoRequester2.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(data, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsJointAuthAppInfoRequester absJointAuthAppInfoRequester3 = (AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absJointAuthAppInfoRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsJointAuthAppInfoRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        String gameHostUrl;
        HashMap map;
        String devicePlatform;
        Flow map2 = (Flow) obj;
        Intrinsics.checkNotNullParameter(map2, "$this$map");
        try {
            gameHostUrl = ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("DiamondPaySettingVisible");
            ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/payment/get_password_free_visible");
            map = new HashMap();
            map.put(Constants.APP_ID, ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            map.put("aid", ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getAidParam());
            map.put("device_id", ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getDeviceIdParam());
            ((DiamondPaySettingRequester) ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1)).getClass();
            devicePlatform = BdpAppInfoUtil.getInstance().getDevicePlatform();
            Intrinsics.checkNotNullExpressionValue(devicePlatform, "getInstance().devicePlatform");
        } finally {
            try {
                ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        if (devicePlatform.length() == 0) {
            throw new ReqParamError("device_platform is empty!");
        }
        map.put("device_platform", devicePlatform);
        map.put("os", ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getOSTypeParam());
        map.put(Constants.EXTRA_KEY_APP_VERSION, ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getHostVersionCodeParam());
        map.put("version_name", ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getHostVersionCodeParam());
        map.put("version_code", ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getHostVersionCodeParam());
        map.put("x-tma-host-sessionid", ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
        Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/payment/get_password_free_visible");
        for (Map.Entry entry : map.entrySet()) {
            builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setUrl(builderPath.build().toString());
        bdpRequest.setMethod("GET");
        AbsDiamondPaySettingVisibleRequester absDiamondPaySettingVisibleRequester = (AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1;
        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
        absDiamondPaySettingVisibleRequester.getClass();
        ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map, bdpRequest);
        BdpResponse bdpResponseDoRequest = ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).doRequest("DiamondPaySettingVisible", bdpRequest);
        ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
        if (bdpResponseDoRequest.isSuccessful()) {
            JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
            int i = jSONObject.getInt("err_no");
            if (i == 0) {
                C476460IfZ data = C476470Ifa.LIZ(jSONObject);
                AbsDiamondPaySettingVisibleRequester absDiamondPaySettingVisibleRequester2 = (AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1;
                Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                absDiamondPaySettingVisibleRequester2.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                netResult = new NetResult<>(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
            } else {
                netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_msg"), null, null));
            }
        } else {
            AbsDiamondPaySettingVisibleRequester absDiamondPaySettingVisibleRequester3 = (AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1;
            int code = bdpResponseDoRequest.getCode();
            String message = bdpResponseDoRequest.getMessage();
            if (message == null) {
                message = "";
            }
            netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absDiamondPaySettingVisibleRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
        }
        ((AbsDiamondPaySettingVisibleRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).getNewHostUrl("GetProactiveMsgConfig");
            ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/v1/proactive_msg/query_config/");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/v1/proactive_msg/query_config/");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).getHostSessionParam());
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("device_id", ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).getDeviceIdParam());
            jSONObject.put(Constants.APP_ID, ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).getAppIdParam());
            bdpRequest.setData(((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsMicroApkConfig absMicroApkConfig = (AbsMicroApkConfig) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absMicroApkConfig.check_GetProactiveMsgConfig_RequestValidOrThrow(map2, headers);
            ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).doRequest("GetProactiveMsgConfig", bdpRequest);
            ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    C0J6I c0j6iLIZ = C0J6F.LIZ(jSONObject2);
                    AbsMicroApkConfig absMicroApkConfig2 = (AbsMicroApkConfig) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absMicroApkConfig2.check_GetProactiveMsgConfig_ResultValidOrThrow(c0j6iLIZ, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c0j6iLIZ, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsMicroApkConfig absMicroApkConfig3 = (AbsMicroApkConfig) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absMicroApkConfig3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Iew, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).getNewHostUrl("UploadUser");
            ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/v1/proactive_msg/upload_device_id/");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/v1/proactive_msg/upload_device_id/");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).getHostSessionParam());
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("device_id", ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).getDeviceIdParam());
            jSONObject.put(Constants.APP_ID, ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).getAppIdParam());
            bdpRequest.setData(((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsMicroApkConfig absMicroApkConfig = (AbsMicroApkConfig) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absMicroApkConfig.check_UploadUser_RequestValidOrThrow(map2, headers);
            ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).doRequest("UploadUser", bdpRequest);
            ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                final JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    ?? r8 = new Object(jSONObject2) { // from class: X.0Iew
                        public static final /* synthetic */ int LIZ = 0;

                        {
                            Intrinsics.checkNotNullParameter(jSONObject2, "_rawJson_");
                        }
                    };
                    jSONObject2.optString("data", null);
                    AbsMicroApkConfig absMicroApkConfig2 = (AbsMicroApkConfig) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absMicroApkConfig2.check_UploadUser_ResultValidOrThrow(r8, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(r8, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsMicroApkConfig absMicroApkConfig3 = (AbsMicroApkConfig) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absMicroApkConfig3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsMicroApkConfig) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).getNewHostUrl("queryLiveAddressAuth");
            ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/eleme/utils/v1/query_auth");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/eleme/utils/v1/query_auth");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.APP_ID, ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).getAppIdParam());
            jSONObject.put(Scene.SCENE_SERVICE, ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).getSceneParam());
            bdpRequest.setData(((AbsPermissionRequest) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsPermissionRequest absPermissionRequest = (AbsPermissionRequest) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absPermissionRequest.check_QueryLiveAddressAuth_RequestValidOrThrow(map2, headers);
            ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).doRequest("queryLiveAddressAuth", bdpRequest);
            ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    C478390Iig c478390IigLIZ = C478380Iif.LIZ(jSONObject2);
                    AbsPermissionRequest absPermissionRequest2 = (AbsPermissionRequest) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absPermissionRequest2.check_QueryLiveAddressAuth_ResultValidOrThrow(c478390IigLIZ, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c478390IigLIZ, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsPermissionRequest absPermissionRequest3 = (AbsPermissionRequest) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absPermissionRequest3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsPermissionRequest) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getNewHostUrl("microAppCanComment");
            ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/comment/microapp/can_comment_v2");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/comment/microapp/can_comment_v2");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getHostSessionParam());
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getAidParam());
            jSONObject.put(Constants.APP_ID, ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getAppIdParam());
            jSONObject.put("os", ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getOSTypeParam());
            jSONObject.put("device_id", ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getDeviceIdParam());
            bdpRequest.setData(((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            bdpRequest.setConnectTimeOut(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            bdpRequest.setWriteTimeOut(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            bdpRequest.setReadTimeOut(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            AbsTradeEvaluationRequest absTradeEvaluationRequest = (AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absTradeEvaluationRequest.check_MicroAppCanComment_RequestValidOrThrow(map2, headers);
            ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).doRequest("microAppCanComment", bdpRequest);
            ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    C0J68 c0j68LIZ = C0J67.LIZ(jSONObject2);
                    AbsTradeEvaluationRequest absTradeEvaluationRequest2 = (AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absTradeEvaluationRequest2.check_MicroAppCanComment_ResultValidOrThrow(c0j68LIZ, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c0j68LIZ, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsTradeEvaluationRequest absTradeEvaluationRequest3 = (AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absTradeEvaluationRequest3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getNewHostUrl("microAppCommentOverview");
            ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/comment/microapp/overview");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/comment/microapp/overview");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getHostSessionParam());
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getAidParam());
            jSONObject.put(Constants.APP_ID, ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getAppIdParam());
            jSONObject.put("os", ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getOSTypeParam());
            jSONObject.put("device_id", ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).getDeviceIdParam());
            bdpRequest.setData(((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            bdpRequest.setConnectTimeOut(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            bdpRequest.setWriteTimeOut(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            bdpRequest.setReadTimeOut(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            AbsTradeEvaluationRequest absTradeEvaluationRequest = (AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absTradeEvaluationRequest.check_MicroAppCommentOverview_RequestValidOrThrow(map2, headers);
            ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).doRequest("microAppCommentOverview", bdpRequest);
            ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    AbsTradeEvaluationRequest absTradeEvaluationRequest2 = (AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absTradeEvaluationRequest2.check_MicroAppCommentOverview_ResultValidOrThrow(jSONObject2, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(jSONObject2, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsTradeEvaluationRequest absTradeEvaluationRequest3 = (AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absTradeEvaluationRequest3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsTradeEvaluationRequest) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        HashMap map;
        BdpRequest bdpRequest;
        JSONObject jSONObject;
        String str;
        Flow map2 = (Flow) obj;
        Intrinsics.checkNotNullParameter(map2, "$this$map");
        try {
            String newHostUrl = ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("generateUrl");
            ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/im/url/generate");
            map = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/im/url/generate");
            for (Map.Entry entry : map.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("x-tma-host-sessionid", ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
            bdpRequest.addHeader("Content-Type", "application/json");
            jSONObject = new JSONObject();
            jSONObject.put("aid", ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).getAidParam());
            jSONObject.put("appid", ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            str = ((UserInfoManager) ((C476810Ig8) ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1)).LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().userId;
        } finally {
            try {
                ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        if (str != null) {
            jSONObject.put("uid", str);
            jSONObject.put("os", ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).getOSTypeParam());
            bdpRequest.setData(((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsCustomerServiceRequester absCustomerServiceRequester = (AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absCustomerServiceRequester.getClass();
            ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).doRequest("generateUrl", bdpRequest);
            ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    String dataPm = JSONObjectProtectorUtils.getString(jSONObject2, "data");
                    Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
                    if (dataPm.length() == 0) {
                        throw new RespParamError("server data:data is empty!");
                    }
                    C476820Ig9 c476820Ig9 = new C476820Ig9(dataPm, jSONObject2);
                    AbsCustomerServiceRequester absCustomerServiceRequester2 = (AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absCustomerServiceRequester2.getClass();
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c476820Ig9, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsCustomerServiceRequester absCustomerServiceRequester3 = (AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absCustomerServiceRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            ((AbsCustomerServiceRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
            return netResult;
        }
        throw new ReqParamError("uid is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("GetCollectList");
            ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/collect/getcollectlist");
            HashMap map2 = new HashMap();
            map2.put("aid", ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).getAidParam());
            map2.put("appid", ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/collect/getcollectlist");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("GET");
            bdpRequest.addHeader("X-Tma-Host-Sessionid", ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
            AbsFavoriteRequester absFavoriteRequester = (AbsFavoriteRequester) aLambdaS587S0200000_11.l1;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absFavoriteRequester.getClass();
            ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).doRequest("GetCollectList", bdpRequest);
            ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject.getInt("error");
                if (i == 0) {
                    C475830IeY data = C475810IeW.LIZ(jSONObject);
                    AbsFavoriteRequester absFavoriteRequester2 = (AbsFavoriteRequester) aLambdaS587S0200000_11.l1;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absFavoriteRequester2.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("message"), null, null));
                }
            } else {
                AbsFavoriteRequester absFavoriteRequester3 = (AbsFavoriteRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absFavoriteRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsFavoriteRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("MediaFollow");
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/follow/media/follow");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/follow/media/follow");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getAidNumParam());
            jSONObject.put(Constants.APP_ID, ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            jSONObject.put("session", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam());
            jSONObject.put("device_id", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getDevicesIdNumParam());
            bdpRequest.setData(((AbsFollowRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsFollowRequester absFollowRequester = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absFollowRequester.getClass();
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsFollowRequester) aLambdaS587S0200000_11.l1).doRequest("MediaFollow", bdpRequest);
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "json.getJSONObject(\"data\")");
                    C475690IeK c475690IeK = new C475690IeK(new C475680IeJ(JSONObjectProtectorUtils.getLong(jSONObject3, "followed"), jSONObject3), jSONObject2);
                    AbsFollowRequester absFollowRequester2 = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absFollowRequester2.getClass();
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c475690IeK, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsFollowRequester absFollowRequester3 = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absFollowRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("MediaGet");
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/follow/media/get");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/follow/media/get");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getAidNumParam());
            jSONObject.put(Constants.APP_ID, ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            jSONObject.put("session", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam());
            jSONObject.put("device_id", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getDevicesIdNumParam());
            bdpRequest.setData(((AbsFollowRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsFollowRequester absFollowRequester = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absFollowRequester.getClass();
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsFollowRequester) aLambdaS587S0200000_11.l1).doRequest("MediaGet", bdpRequest);
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    JSONObject dataPm = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
                    Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
                    C475660IeH c475660IeH = new C475660IeH(dataPm, jSONObject2);
                    AbsFollowRequester absFollowRequester2 = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absFollowRequester2.getClass();
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c475660IeH, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsFollowRequester absFollowRequester3 = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absFollowRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String newHostUrl = ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("state");
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/follow/state");
            HashMap map2 = new HashMap();
            Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/follow/state");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("POST");
            bdpRequest.addHeader("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getAidNumParam());
            jSONObject.put(Constants.APP_ID, ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            jSONObject.put("session", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getPlatformSessionParam());
            jSONObject.put("device_id", ((AbsFollowRequester) aLambdaS587S0200000_11.l1).getDevicesIdNumParam());
            bdpRequest.setData(((AbsFollowRequester) aLambdaS587S0200000_11.l1).postJsonToBytes(jSONObject, bdpRequest));
            AbsFollowRequester absFollowRequester = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
            absFollowRequester.getClass();
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsFollowRequester) aLambdaS587S0200000_11.l1).doRequest("state", bdpRequest);
            ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject2.getInt("err_no");
                if (i == 0) {
                    JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "json.getJSONObject(\"data\")");
                    C475710IeM c475710IeM = new C475710IeM(new C475700IeL(JSONObjectProtectorUtils.getLong(jSONObject3, "followed"), jSONObject3), jSONObject2);
                    AbsFollowRequester absFollowRequester2 = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absFollowRequester2.getClass();
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c475710IeM, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), ((AbsFollowRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                }
            } else {
                AbsFollowRequester absFollowRequester3 = (AbsFollowRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absFollowRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
        } finally {
            try {
                ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        ((AbsFollowRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(Context context, InterfaceC471810IVk interfaceC471810IVk, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = interfaceC471810IVk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        String newHostUrl;
        HashMap map;
        Flow map2 = (Flow) obj;
        Intrinsics.checkNotNullParameter(map2, "$this$map");
        try {
            newHostUrl = ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).getNewHostUrl("QueryHistory");
            ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, newHostUrl, "/api/apps/v2/history/list");
            map = new HashMap();
            map.put("device_id", ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).getDeviceIdParam());
            ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).getClass();
        } finally {
            try {
                ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
                return netResult;
            } catch (Throwable th) {
            }
        }
        if ("\"\"".length() == 0) {
            throw new ReqParamError("tma_jssdk_version is empty!");
        }
        map.put("tma_jssdk_version", "\"\"");
        ((C476060Iev) ((AbsHistoryRequester) aLambdaS587S0200000_11.l1)).getClass();
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (MODEL.length() == 0) {
            throw new ReqParamError("device_type is empty!");
        }
        map.put("device_type", MODEL);
        map.put("aid", ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).getAidParam());
        ((C476060Iev) ((AbsHistoryRequester) aLambdaS587S0200000_11.l1)).getClass();
        String updateVersionCode = BdpAppInfoUtil.getInstance().getUpdateVersionCode();
        Intrinsics.checkNotNullExpressionValue(updateVersionCode, "getInstance().updateVersionCode");
        if (updateVersionCode.length() == 0) {
            throw new ReqParamError("host_version_name is empty!");
        }
        map.put("host_version_name", updateVersionCode);
        ((C476060Iev) ((AbsHistoryRequester) aLambdaS587S0200000_11.l1)).getClass();
        String channel = BdpAppInfoUtil.getInstance().getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getInstance().channel");
        if (channel.length() == 0) {
            throw new ReqParamError("channel is empty!");
        }
        map.put("channel", channel);
        ((C476060Iev) ((AbsHistoryRequester) aLambdaS587S0200000_11.l1)).getClass();
        String osVersion = BdpAppInfoUtil.getInstance().getOsVersion();
        Intrinsics.checkNotNullExpressionValue(osVersion, "getInstance().osVersion");
        if (osVersion.length() == 0) {
            throw new ReqParamError("os_version is empty!");
        }
        map.put("os_version", osVersion);
        ((C476060Iev) ((AbsHistoryRequester) aLambdaS587S0200000_11.l1)).getClass();
        String devicePlatform = BdpAppInfoUtil.getInstance().getDevicePlatform();
        Intrinsics.checkNotNullExpressionValue(devicePlatform, "getInstance().devicePlatform");
        if (devicePlatform.length() == 0) {
            throw new ReqParamError("device_platform is empty!");
        }
        map.put("device_platform", devicePlatform);
        Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/v2/history/list");
        for (Map.Entry entry : map.entrySet()) {
            builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setUrl(builderPath.build().toString());
        bdpRequest.setMethod("GET");
        bdpRequest.addHeader("X-Tma-Host-Sessionid", ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
        AbsHistoryRequester absHistoryRequester = (AbsHistoryRequester) aLambdaS587S0200000_11.l1;
        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
        absHistoryRequester.getClass();
        ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map, bdpRequest);
        BdpResponse bdpResponseDoRequest = ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).doRequest("QueryHistory", bdpRequest);
        ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
        if (bdpResponseDoRequest.isSuccessful()) {
            JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
            int i = jSONObject.getInt("err_no");
            if (i == 0) {
                C1C84 data = C2229511C7u.LIZ(jSONObject);
                AbsHistoryRequester absHistoryRequester2 = (AbsHistoryRequester) aLambdaS587S0200000_11.l1;
                Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                absHistoryRequester2.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                netResult = new NetResult<>(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
            } else {
                netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
            }
        } else {
            AbsHistoryRequester absHistoryRequester3 = (AbsHistoryRequester) aLambdaS587S0200000_11.l1;
            int code = bdpResponseDoRequest.getCode();
            String message = bdpResponseDoRequest.getMessage();
            if (message == null) {
                message = "";
            }
            netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absHistoryRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
        }
        ((AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "");
        return netResult;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult netResult;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        try {
            String gameHostUrl = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("SuffixMeta");
            ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/apps/suffix_meta");
            HashMap map2 = new HashMap();
            map2.put("aid", ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getAidParam());
            map2.put("appid", ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getAppIdParam());
            map2.put("device_id", ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getDeviceIdParam());
            String query_SuffixMeta_Version = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Version();
            if (query_SuffixMeta_Version != null) {
                map2.put("version", query_SuffixMeta_Version);
            }
            String query_SuffixMeta_Sdkversion = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Sdkversion();
            if (query_SuffixMeta_Sdkversion != null) {
                map2.put("sdk_version", query_SuffixMeta_Sdkversion);
            }
            String query_SuffixMeta_Versioncode = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Versioncode();
            if (query_SuffixMeta_Versioncode != null) {
                map2.put("version_code", query_SuffixMeta_Versioncode);
            }
            String query_SuffixMeta_Bdpversioncode = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Bdpversioncode();
            if (query_SuffixMeta_Bdpversioncode != null) {
                map2.put("bdp_version_code", query_SuffixMeta_Bdpversioncode);
            }
            String query_SuffixMeta_Bdpdeviceid = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Bdpdeviceid();
            if (query_SuffixMeta_Bdpdeviceid != null) {
                map2.put("bdp_device_id", query_SuffixMeta_Bdpdeviceid);
            }
            String query_SuffixMeta_Channel = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Channel();
            if (query_SuffixMeta_Channel != null) {
                map2.put("channel", query_SuffixMeta_Channel);
            }
            String query_SuffixMeta_Deviceplatform = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Deviceplatform();
            if (query_SuffixMeta_Deviceplatform != null) {
                map2.put("device_platform", query_SuffixMeta_Deviceplatform);
            }
            String query_SuffixMeta_Bdpdeviceplatform = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Bdpdeviceplatform();
            if (query_SuffixMeta_Bdpdeviceplatform != null) {
                map2.put("bdp_device_platform", query_SuffixMeta_Bdpdeviceplatform);
            }
            String query_SuffixMeta_Osversion = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Osversion();
            if (query_SuffixMeta_Osversion != null) {
                map2.put("os_version", query_SuffixMeta_Osversion);
            }
            String query_SuffixMeta_Tmajssdkversion = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).getQuery_SuffixMeta_Tmajssdkversion();
            if (query_SuffixMeta_Tmajssdkversion != null) {
                map2.put("tma_jssdk_version", query_SuffixMeta_Tmajssdkversion);
            }
            Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/suffix_meta");
            for (Map.Entry entry : map2.entrySet()) {
                builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            BdpRequest bdpRequest = new BdpRequest();
            bdpRequest.setUrl(builderPath.build().toString());
            bdpRequest.setMethod("GET");
            AbsSuffixMetaRequester absSuffixMetaRequester = (AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1;
            Map<String, String> headers = bdpRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
            absSuffixMetaRequester.check_SuffixMeta_RequestValidOrThrow(map2, headers);
            ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map2, bdpRequest);
            BdpResponse bdpResponseDoRequest = ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).doRequest("SuffixMeta", bdpRequest);
            ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
            if (bdpResponseDoRequest.isSuccessful()) {
                JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                int i = jSONObject.getInt("error");
                if (i == 0) {
                    SuffixMetaModel model = SuffixMetaModel.Companion.parseModel(jSONObject);
                    AbsSuffixMetaRequester absSuffixMetaRequester2 = (AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1;
                    Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                    Map<String, String> headers3 = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                    absSuffixMetaRequester2.check_SuffixMeta_ResultValidOrThrow(model, headers2, map2, headers3);
                    com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    netResult = new NetResult(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("message"), null, null));
                }
            } else {
                AbsSuffixMetaRequester absSuffixMetaRequester3 = (AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1;
                int code = bdpResponseDoRequest.getCode();
                String message = bdpResponseDoRequest.getMessage();
                if (message == null) {
                    message = "";
                }
                netResult = new NetResult(null, null, bdpResponseDoRequest.getHeaders(), absSuffixMetaRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
            }
            AbsNetRequester.stageFinish$default((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, null, 4, null);
            return netResult;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.net18.apt.m.se.AbsSuffixMetaRequester$requestSuffixMeta$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                NetResult netResult2 = new NetResult(null, null, new HashMap(), ((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1).createErrorInfo(null, null, null, th));
                AbsNetRequester.stageFinish$default((AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1, (ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult2, null, 4, null);
                return netResult2;
            } catch (Throwable th2) {
                AbsSuffixMetaRequester absSuffixMetaRequester4 = (AbsSuffixMetaRequester) aLambdaS587S0200000_11.l1;
                ReqInfoCollect reqInfoCollect = (ReqInfoCollect) aLambdaS587S0200000_11.l0;
                Intrinsics.checkNotNull(null);
                AbsNetRequester.stageFinish$default(absSuffixMetaRequester4, reqInfoCollect, null, null, 4, null);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) {
        NetResult<?> netResult;
        String gameHostUrl;
        HashMap map;
        String query_QueryHistory_Tmajssdkversion;
        Flow map2 = (Flow) obj;
        Intrinsics.checkNotNullParameter(map2, "$this$map");
        try {
            gameHostUrl = ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getGameHostUrl("QueryHistory");
            ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageStartUp((ReqInfoCollect) aLambdaS587S0200000_11.l0, gameHostUrl, "/mgplatform/api/apps/v2/history/list");
            map = new HashMap();
            map.put("device_id", ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getDeviceIdParam());
            query_QueryHistory_Tmajssdkversion = ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getQuery_QueryHistory_Tmajssdkversion();
        } finally {
            try {
                ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "micro_game");
                return netResult;
            } catch (Throwable th) {
            }
        }
        if (query_QueryHistory_Tmajssdkversion.length() == 0) {
            throw new ReqParamError("tma_jssdk_version is empty!");
        }
        map.put("tma_jssdk_version", query_QueryHistory_Tmajssdkversion);
        String query_QueryHistory_Devicetype = ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getQuery_QueryHistory_Devicetype();
        if (query_QueryHistory_Devicetype.length() == 0) {
            throw new ReqParamError("device_type is empty!");
        }
        map.put("device_type", query_QueryHistory_Devicetype);
        map.put("aid", ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getAidParam());
        String query_QueryHistory_Hostversionname = ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getQuery_QueryHistory_Hostversionname();
        if (query_QueryHistory_Hostversionname.length() == 0) {
            throw new ReqParamError("host_version_name is empty!");
        }
        map.put("host_version_name", query_QueryHistory_Hostversionname);
        String query_QueryHistory_Channel = ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getQuery_QueryHistory_Channel();
        if (query_QueryHistory_Channel.length() == 0) {
            throw new ReqParamError("channel is empty!");
        }
        map.put("channel", query_QueryHistory_Channel);
        String query_QueryHistory_Osversion = ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getQuery_QueryHistory_Osversion();
        if (query_QueryHistory_Osversion.length() == 0) {
            throw new ReqParamError("os_version is empty!");
        }
        map.put("os_version", query_QueryHistory_Osversion);
        String query_QueryHistory_Deviceplatform = ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getQuery_QueryHistory_Deviceplatform();
        if (query_QueryHistory_Deviceplatform.length() == 0) {
            throw new ReqParamError("device_platform is empty!");
        }
        map.put("device_platform", query_QueryHistory_Deviceplatform);
        Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/v2/history/list");
        for (Map.Entry entry : map.entrySet()) {
            builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setUrl(builderPath.build().toString());
        bdpRequest.setMethod("GET");
        bdpRequest.setNeedAddCommonParam(true);
        bdpRequest.addHeader("X-Tma-Host-Sessionid", ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).getHostSessionParam());
        com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester absHistoryRequester = (com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1;
        Map<String, String> headers = bdpRequest.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
        absHistoryRequester.check_QueryHistory_RequestValidOrThrow(map, headers);
        ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageRequest((ReqInfoCollect) aLambdaS587S0200000_11.l0, map, bdpRequest);
        BdpResponse bdpResponseDoRequest = ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).doRequest("QueryHistory", bdpRequest);
        ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageResponse((ReqInfoCollect) aLambdaS587S0200000_11.l0, bdpResponseDoRequest);
        if (bdpResponseDoRequest.isSuccessful()) {
            JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
            int i = jSONObject.getInt("err_no");
            if (i == 0) {
                QueryHistoryModel model = QueryHistoryModel.Companion.parseModel(jSONObject);
                com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester absHistoryRequester2 = (com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1;
                Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                Map<String, String> headers3 = bdpRequest.getHeaders();
                Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                absHistoryRequester2.check_QueryHistory_ResultValidOrThrow(model, headers2, map, headers3);
                com.bytedance.bdp.appbase.netapi.base.ErrorCode errorCode = DefLocalErrorCode.success;
                netResult = new NetResult<>(model, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
            } else {
                netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
            }
        } else {
            com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester absHistoryRequester3 = (com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1;
            int code = bdpResponseDoRequest.getCode();
            String message = bdpResponseDoRequest.getMessage();
            if (message == null) {
                message = "";
            }
            netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absHistoryRequester3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
        }
        ((com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester) aLambdaS587S0200000_11.l1).stageFinish((ReqInfoCollect) aLambdaS587S0200000_11.l0, netResult, "micro_game");
        return netResult;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS587S0200000_11 aLambdaS587S0200000_11, Object obj, Object obj2) throws CancelEvent {
        Object next;
        PkgReader pkgReaderAndCached;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        ArrayList arrayList = new ArrayList();
        List<MiniAppPkgInfo> pkgList = ((MiniAppFileDao) aLambdaS587S0200000_11.l1).metaInfo.getPkgList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : pkgList) {
            if (((MiniAppPkgInfo) obj3).isSharedPlugin()) {
                arrayList2.add(obj3);
            }
        }
        arrayList.addAll(arrayList2);
        List<MiniAppPkgInfo> pkgList2 = ((MiniAppFileDao) aLambdaS587S0200000_11.l1).metaInfo.getPkgList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : pkgList2) {
            if (((MiniAppPkgInfo) obj4).isMain) {
                arrayList3.add(obj4);
            }
        }
        arrayList.addAll(arrayList3);
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((MiniAppPkgInfo) next).isMain) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MiniAppPkgInfo miniAppPkgInfo = (MiniAppPkgInfo) next;
        if (miniAppPkgInfo != null && (pkgReaderAndCached = ((MiniAppFileDao) aLambdaS587S0200000_11.l1).getPkgReaderAndCached(miniAppPkgInfo)) != null) {
            byte[] fileData = pkgReaderAndCached.getFileData("preload-modules.json");
            if (fileData != null) {
                JSONObject jSONObject = new JSONObject(new String(fileData, Charsets.UTF_8));
                Iterator it2 = arrayList.iterator();
                long length = 0;
                long j = 0;
                while (it2.hasNext()) {
                    MiniAppPkgInfo miniAppPkgInfo2 = (MiniAppPkgInfo) it2.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(miniAppPkgInfo2.root);
                    if (jSONArrayOptJSONArray != null) {
                        ArrayList arrayList4 = new ArrayList();
                        ((LinkedHashMap) aLambdaS587S0200000_11.l0).put(miniAppPkgInfo2.root, arrayList4);
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length2; i++) {
                            NormalGameRuntimeCache normalGameRuntimeCache = NormalGameRuntimeCache.LIZ;
                            if (length < ((Number) NormalGameRuntimeCache.LJIIL.getValue()).longValue() && j < ((Number) NormalGameRuntimeCache.LJIIJ.getValue()).intValue()) {
                                String fileName = jSONArrayOptJSONArray.optString(i);
                                if (fileName != null && fileName.length() != 0) {
                                    PkgReader pkgReaderAndCached2 = ((MiniAppFileDao) aLambdaS587S0200000_11.l1).getPkgReaderAndCached(miniAppPkgInfo2);
                                    Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
                                    byte[] fileData2 = pkgReaderAndCached2.getFileData(fileName);
                                    if (fileData2 != null) {
                                        arrayList4.add(TuplesKt.to(fileName, fileData2));
                                        length += fileData2.length;
                                        j++;
                                    }
                                }
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("mgl--- predefine to limit totalSize: ");
                                sb.append(length);
                                BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb));
                                break;
                            }
                        }
                    }
                }
                Iterator<XPluginPkgInfo> it3 = ((MiniAppFileDao) aLambdaS587S0200000_11.l1).metaInfo.LJI().iterator();
                while (it3.hasNext()) {
                    String str = it3.next().LIZ().id;
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str);
                    if (jSONArrayOptJSONArray2 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ((LinkedHashMap) aLambdaS587S0200000_11.l0).put(str, arrayList5);
                        int length3 = jSONArrayOptJSONArray2.length();
                        for (int i2 = 0; i2 < length3; i2++) {
                            NormalGameRuntimeCache normalGameRuntimeCache2 = NormalGameRuntimeCache.LIZ;
                            if (length >= ((Number) NormalGameRuntimeCache.LJIIL.getValue()).longValue() || j >= ((Number) NormalGameRuntimeCache.LJIIJ.getValue()).intValue()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("mgl--- predefine to limit totalSize: ");
                                sb2.append(length);
                                BdpLogger.i("NormalGameRuntimeCache", StringBuilderCache.release(sb2));
                                break;
                            }
                            String fileName2 = jSONArrayOptJSONArray2.optString(i2);
                            if (fileName2 != null && fileName2.length() != 0) {
                                PackageFile packageFile = ((MiniAppFileDao) aLambdaS587S0200000_11.l1).metaInfo.LJIIIZ().pluginGroup.open(str).packageFile;
                                Intrinsics.checkNotNullExpressionValue(fileName2, "fileName");
                                byte[] sync = packageFile.readSync(fileName2);
                                if (sync != null) {
                                    arrayList5.add(TuplesKt.to(fileName2, sync));
                                    length += sync.length;
                                    j++;
                                }
                            }
                        }
                    }
                }
                return (LinkedHashMap) aLambdaS587S0200000_11.l0;
            }
            throw new CancelEvent("can not found preload modules json");
        }
        throw new CancelEvent("can not found main reader");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS587S0200000_11(BdpAppContext bdpAppContext, UnityGameLaunchServiceImpl unityGameLaunchServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = unityGameLaunchServiceImpl;
    }
}
