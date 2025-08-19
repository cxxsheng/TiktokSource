package com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl;

import X.AbstractC1023460cdB;
import X.C0VMG;
import X.C0VO9;
import X.C0Z3R;
import X.C1008460cEz;
import X.C1018260cUn;
import X.C1146250fpE;
import X.C1148410fsi;
import X.C1267460iyj;
import X.C1280830jKI;
import X.C1809990x5m;
import X.C1810050x5s;
import X.C19343610fH;
import X.C19GM;
import X.C1HMA;
import X.C1HMD;
import X.C1HMF;
import X.C21400218iD;
import X.C2244541CmP;
import X.C2254981D7t;
import X.C2254991D7u;
import X.C2351591Gug;
import X.C410950FxC;
import X.C410960FxD;
import X.C562600LvD;
import X.C783580Uhl;
import X.C928880aAd;
import X.InterfaceC1340650ksm;
import X.InterfaceC1351250l9s;
import X.InterfaceC19333710dg;
import X.InterfaceC21652419hn;
import X.InterfaceC927250a80;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS3S2300000_21;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS0S2001100_9;
import Y.ACallableS437S0100000_51;
import Y.AContinuationS695S0100000_51;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.adapter.KevaSpFastAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.api.MiniGameAppApi;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.ILiveStreamEndListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.ILoginListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.LoadSoCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpLoginOrOutListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnFavoriteMicroAppStatusListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult;
import com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.GidVideoResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.LoginModel;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppFollowRelation;
import com.ss.android.ugc.aweme.miniapp_api.model.MiniAppUpdateResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MpBaseResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MpUser;
import com.ss.android.ugc.aweme.miniapp_api.model.ShareInfoResp;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.miniapp_api.model.params.CutSameParam;
import com.ss.android.ugc.aweme.miniapp_api.model.params.MainProcessProxyParam;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.m;
import com.ss.android.ugc.aweme.minigame.MergeMiniGameRedundantServiceImpl;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.out.IGameMpUploadVidCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.model.MiniGameImExtra;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameRedundantService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGamePublishServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.media.MiniAppMediaChooseEmptyActivity;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.view.MicroAppDialog;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.ImService_extension;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.VideoService_extension;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MiniGameMergeLauncherServiceImpl;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.MiniAppConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.VideoMedia;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Import;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ImportModel;
import com.ss.android.ugc.aweme.services.video.IMiniGameMergePublishService;
import com.ss.android.ugc.aweme.services.video.IMiniGamePublishCallback;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creation.BizData;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS17S2200000_12;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS40S0500000_42;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS79S0500000_50;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class MiniGameBaseLibDependImpl implements IMiniGameBaseLibDepend {
    public InterfaceC1340650ksm LIZ;
    public final String LIZIZ = "https://aweme.snssdk.com";

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean checkVEPluginStates(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final String getQRCodeResultParamName() {
        return "scan_code_result";
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final String getQRCodeTypetParamName() {
        return "scan_code_type";
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean isDebug() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean isGameSoEnabled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean isDebugConfigOpen() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void cancelCutSame() {
        InterfaceC1340650ksm interfaceC1340650ksm = this.LIZ;
        if (interfaceC1340650ksm != null) {
            interfaceC1340650ksm.cancelCutSame();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final String getDid() {
        return DeviceidManager.INSTANCE.tryGetDeviceId();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final String getLoginCookie() {
        return C1280830jKI.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final JSONObject getNiuCommonParam() {
        return new JSONObject();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final String getServerDeviceId() {
        return TeaAgent.getServerDeviceId();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final String getSessionId() {
        return C1280830jKI.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void initAlertDialog() {
        AlertDialog.setNightMode(new AlertDialog.NightMode() { // from class: X.1HMH
            @Override // com.bytedance.ies.uikit.dialog.AlertDialog.NightMode
            public final boolean isToggled() {
                return false;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void unregisterLiveStreamEndListener() {
        C928880aAd.LIZ.LIZLLL = null;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final int getHostAbiBit() {
        return MiniGameMergeLauncherServiceImpl.createMiniGameLauncherServicebyMonsterPlugin(false).getHostAbiBit();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final Map<String, String> getLiveRoomInfo() {
        InterfaceC927250a80 interfaceC927250a80LIZIZ = C928880aAd.LIZ.LIZIZ();
        if (interfaceC927250a80LIZIZ != null) {
            return interfaceC927250a80LIZIZ.getCurrentRoomInfo();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void initJsBridge2() {
        MiniGameMergeLauncherServiceImpl.createMiniGameLauncherServicebyMonsterPlugin(false).initJsBridge2();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean isMainProcess() {
        return ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final String getCookie() {
        CookiesManagerEntry.Companion companion = CookiesManagerEntry.Companion;
        CookieManager cookieManager = CookieManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
        return companion.getCookie(cookieManager, this.LIZIZ, TokenCert.Companion.with("bpea-mgl_dev_cookie_host"));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final MpUser getCurMpUser() {
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        MpUser mpUser = new MpUser();
        mpUser.getMpUserFromUser(iAccountUserServiceUserService.getCurUser());
        return mpUser;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void pauseLiveStream() {
        ILiveMiniAppService iLiveMiniAppService;
        C928880aAd.LIZ.getClass();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveMiniAppService = (ILiveMiniAppService) liveService.liveMiniAppService(ILiveMiniAppService.class)) != null) {
            iLiveMiniAppService.changeLiveStreamStatus(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final LoginModel getLoginModel() {
        String str;
        List<String> urlList;
        LoginModel loginModel = new LoginModel();
        User userLIZ = C2244541CmP.LIZ();
        if (userLIZ != null) {
            loginModel.isLogin = C2244541CmP.LIZIZ();
            UrlModel avatarThumb = userLIZ.getAvatarThumb();
            if (avatarThumb == null || (urlList = avatarThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            loginModel.avatarUrl = str;
        }
        return loginModel;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void initTaskManager() {
        C1018260cUn c1018260cUn = new C1018260cUn();
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        if (iOExecutor == null) {
            iOExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(4);
        }
        c1018260cUn.LIZ = iOExecutor;
        C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
        synchronized (c1008460cEzLIZIZ) {
            c1008460cEzLIZIZ.LIZIZ = c1018260cUn.LIZ;
            c1008460cEzLIZIZ.LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void resumeLiveStream() {
        ILive live;
        ILiveMiniAppService iLiveMiniAppService;
        C928880aAd.LIZ.getClass();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveMiniAppService = (ILiveMiniAppService) liveService.liveMiniAppService(ILiveMiniAppService.class)) != null) {
            iLiveMiniAppService.changeLiveStreamStatus(1);
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
            live.unMuteLivePlayer();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean isRecording() {
        try {
            if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).configService().shortVideoConfig().isRecording()) {
                if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().isPublishing()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.dep1.min13", "isrec17", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final InterfaceC1351250l9s getDetailGameVideoOperator(final AbstractC1023460cdB<Object, Object> abstractC1023460cdB) {
        return new C0Z3R<C410950FxC, BaseListPresenter<C410950FxC>>(abstractC1023460cdB) { // from class: X.0Gss
            @Override // X.C0Z3R, X.InterfaceC1351250l9s
            public final int getPageType(int i) {
                return i + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
            {
                this.mModel = abstractC1023460cdB instanceof C410950FxC ? abstractC1023460cdB : new AbstractC1023460cdB<Aweme, FeedItemList>() { // from class: X.0FxC
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC1023460cdB
                    public final List<Aweme> getItems() {
                        T t2 = this.mData;
                        if (t2 == 0) {
                            return null;
                        }
                        return ((FeedItemList) t2).getItems();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC1023460cdB
                    public final boolean isHasMore() {
                        T t2 = this.mData;
                        if (t2 != 0 && ((FeedItemList) t2).isHasMore()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.C0G80
                    public final boolean checkParams(Object... objArr) {
                        if (objArr != null && objArr.length == 5) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.AbstractC1023460cdB
                    public final void refreshList(Object... objArr) {
                        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S2001100_9((String) objArr[1], (String) objArr[2], 0L, 0), 0);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC1023460cdB
                    public final void loadMoreList(Object... objArr) {
                        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S2001100_9((String) objArr[1], (String) objArr[2], ((FeedItemList) this.mData).getCursor(), 0), 0);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
                    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
                    @Override // X.C0G80
                    public final void handleData(Object obj) {
                        boolean z;
                        int isTop;
                        Aweme awemeLJIJ;
                        ?? r10 = (FeedItemList) obj;
                        if (r10 != 0) {
                            if (r10.getFetchType() == 0) {
                                z = true;
                            } else {
                                z = false;
                                if (r10 != 0) {
                                }
                            }
                            if (!CollectionUtils.isEmpty(r10.getItems())) {
                                int size = r10.getItems().size();
                                for (int i = 0; i < size; i++) {
                                    Aweme aweme = r10.getItems().get(i);
                                    if (aweme == null) {
                                        isTop = -1;
                                    } else {
                                        isTop = aweme.getIsTop();
                                        if (aweme.isSelfSee() || aweme.isProhibited()) {
                                            awemeLJIJ = AwemeService.LJIJI().LJIJ(0, aweme);
                                        }
                                        if (!z && isTop >= 0) {
                                            awemeLJIJ.setIsTop(isTop);
                                        }
                                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(awemeLJIJ.getAid());
                                        sb.append(0);
                                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), r10.getRequestId());
                                        r10.getItems().set(i, awemeLJIJ);
                                    }
                                    awemeLJIJ = AwemeService.LJIJI().LLIIIZ(aweme);
                                    if (!z) {
                                    }
                                    IRequestIdService iRequestIdServiceLJ2 = RequestIdService.LJ();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(awemeLJIJ.getAid());
                                    sb2.append(0);
                                    iRequestIdServiceLJ2.LIZJ(i, StringBuilderCache.release(sb2), r10.getRequestId());
                                    r10.getItems().set(i, awemeLJIJ);
                                }
                                int i2 = this.mListQueryType;
                                if (i2 != 1) {
                                    if (i2 == 4) {
                                        T t2 = this.mData;
                                        if (t2 == 0) {
                                            this.mData = r10;
                                            return;
                                        }
                                        if (CollectionUtils.isEmpty(((FeedItemList) t2).getItems())) {
                                            ((FeedItemList) this.mData).setItems(r10.getItems());
                                        } else {
                                            List<Aweme> items = ((FeedItemList) this.mData).getItems();
                                            List<Aweme> items2 = r10.getItems();
                                            List<Aweme> items3 = ((FeedItemList) this.mData).getItems();
                                            if (items2 != null && items3 != null) {
                                                ArrayList arrayList = new ArrayList();
                                                for (Aweme aweme2 : items2) {
                                                    arrayList.add(aweme2);
                                                    Iterator<Aweme> it = items3.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (TextUtils.equals(aweme2.getAid(), it.next().getAid())) {
                                                                arrayList.remove(aweme2);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                items2 = arrayList;
                                            }
                                            items.addAll(items2);
                                        }
                                        ((FeedItemList) this.mData).setMaxCursor(r10.getMaxCursor());
                                        ((FeedItemList) this.mData).setHasMore(r10.getHasMore() & ((FeedItemList) this.mData).getHasMore());
                                        ((FeedItemList) this.mData).setCursor(r10.getCursor());
                                        return;
                                    }
                                    return;
                                }
                                this.mData = r10;
                                return;
                            }
                        }
                        T t3 = this.mData;
                        if (t3 != 0) {
                            if (r10 != 0) {
                                ((FeedItemList) t3).setHasMore(r10.getHasMore());
                                ((FeedItemList) this.mData).setMaxCursor(r10.getMaxCursor());
                                ((FeedItemList) this.mData).setCursor(r10.getCursor());
                                return;
                            }
                            ((FeedItemList) t3).setHasMore(0);
                            return;
                        }
                        if (r10 == 0) {
                            ?? feedItemList = new FeedItemList();
                            this.mData = feedItemList;
                            feedItemList.setHasMore(0);
                            return;
                        }
                        this.mData = r10;
                    }
                };
                this.mPresenter = new BaseListPresenter();
            }

            @Override // X.C0Z3R, X.InterfaceC1351250l9s
            public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                Object microAppId = feedParam.getMicroAppId();
                Object hashTagName = feedParam.getHashTagName();
                int cursor = feedParam.getCursor();
                this.mPresenter.sendRequest(4, microAppId, hashTagName, Integer.valueOf(feedParam.getCount()), Integer.valueOf(cursor));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean addFavoriteMicroAppStatusListener(OnFavoriteMicroAppStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C1HMF.LIZ.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void addNpthTags(Map<String, String> codemap) {
        Intrinsics.checkNotNullParameter(codemap, "codemap");
        Npth.addTags(codemap);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void callInBackground(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C0VO9.LIZ(task);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void catchException(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        CrashlyticsWrapper.catchException(exception);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean checkPluginInstalled(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(packageName);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final View createImageView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SimpleDraweeView(context);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void enableStartUpApiWhiteList(boolean z) {
        C783580Uhl.LIZ.getClass();
        C783580Uhl.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void executeInThreadPool(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ThreadPoolHelper.getDefaultExecutor().execute(runnable);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final Intent getChooseMediaIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) MiniAppMediaChooseEmptyActivity.class);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final GidVideoResponse getVideoGid(String aliasId) throws ExecutionException {
        Intrinsics.checkNotNullParameter(aliasId, "aliasId");
        GidVideoResponse videoGid = MiniGameAppApi.getVideoGid(aliasId);
        Intrinsics.checkNotNullExpressionValue(videoGid, "getVideoGid(...)");
        return videoGid;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void loadLiveSoPlugin(LoadSoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AppBrandLogger.d("loadLiveSoPlugin", new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void registerLiveStreamEndListener(final ILiveStreamEndListener iLiveStreamEndListener) {
        C19GM c19gm = C928880aAd.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0vjB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ILiveStreamEndListener iLiveStreamEndListener2 = iLiveStreamEndListener;
                if (iLiveStreamEndListener2 != null) {
                    iLiveStreamEndListener2.onFinish();
                }
            }
        };
        c19gm.getClass();
        c19gm.LIZLLL = runnable;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean removeFavoriteMicroAppStatusListener(OnFavoriteMicroAppStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C1HMF.LIZ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final MiniAppUpdateResponse updateMicroAppRecord(String schema) throws ExecutionException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        MiniAppUpdateResponse miniAppUpdateResponseUpdateMicroAppRecord = MiniGameAppApi.updateMicroAppRecord(schema);
        Intrinsics.checkNotNullExpressionValue(miniAppUpdateResponseUpdateMicroAppRecord, "updateMicroAppRecord(...)");
        return miniAppUpdateResponseUpdateMicroAppRecord;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void uploadAppbrandVidList(final IGameMpUploadVidCallback iGameMpUploadVidCallback) {
        final InterfaceC21652419hn iHeaderCustomTimelyCallback = AppLog.getIHeaderCustomTimelyCallback();
        AppLog.registerHeaderCustomCallback(new InterfaceC21652419hn() { // from class: X.19iz
            @Override // X.InterfaceC21652419hn
            public final void LIZ(JSONObject jSONObject) throws JSONException {
                String appBrandVids;
                InterfaceC21652419hn interfaceC21652419hn = iHeaderCustomTimelyCallback;
                if (interfaceC21652419hn != null) {
                    interfaceC21652419hn.LIZ(jSONObject);
                }
                try {
                    String strOptString = jSONObject.optString("ab_sdk_version");
                    IGameMpUploadVidCallback iGameMpUploadVidCallback2 = iGameMpUploadVidCallback;
                    if (iGameMpUploadVidCallback2 != null) {
                        appBrandVids = iGameMpUploadVidCallback2.getAppBrandVids(strOptString);
                    } else {
                        appBrandVids = null;
                    }
                    jSONObject.put("ab_sdk_version", appBrandVids);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.MiniGameBaseLibDependImpl$uploadAppbrandVidList$1", "uhea", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LJI(Runnable runnable) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MiniGameBaseLibDependImpl_runOnUiThread");
        transmitHandler.post(runnable);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean checkAndUpgradeV8Plugin(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m.LIZ("com.ss.android.ugc.aweme.v8", true, new PluginInstallCallback() { // from class: X.1Fn2
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
            public final void onSuccess(String str, boolean z) {
                DmtToast.makeNeutralToast(context, "资源下载完成，请重新打开").show();
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
            public final void onCancel(String str, boolean z, int i) {
                onFailed(str, z, i);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
            public final void onFailed(String str, boolean z, int i) {
                DmtToast.makeNeutralToast(context, "资源下载失败").show();
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
            public final void onFailedWithMessage(String str, boolean z, int i, Throwable th) {
                DmtToast.makeNeutralToast(context, "资源下载失败").show();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void doLogin(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(activity);
            iAccountServiceLIZLLL.login(loginParamBuilder.build());
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean isBdpOpenType(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return BdpApiUtils.isBdpOpenType(BdpApiUtils.getBdpAppType(str));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final boolean loadSoInHost(String lib) {
        Intrinsics.checkNotNullParameter(lib, "lib");
        AppBrandLogger.d("BaseLibDependImpl", lib);
        return m.LIZ.LIZIZ(lib);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void preloadBdpAppProcess(int i) {
        if (i != 0) {
            final HashMap map = new HashMap(2);
            map.put("preload_tech_type", String.valueOf(i));
            BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.0IcV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).preload(null, map, null);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void registerLoginOrOutListener(final MpLoginOrOutListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1FRH
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "MiniGameBaseLibDependImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                boolean z2;
                MpLoginOrOutListener mpLoginOrOutListener = listener;
                if (i != 3 && i != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                mpLoginOrOutListener.onAccountResult(z2, z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void preloadMiniApp(String str) {
        SchemaInfo schemaInfo = SchemaInfo.parse(str);
        if (schemaInfo != null) {
            String appId = schemaInfo.getAppId();
            int bdpAppType = BdpApiUtils.getBdpAppType(str);
            HashMap map = new HashMap(2);
            String launchFrom = schemaInfo.getLaunchFrom();
            String location = schemaInfo.getLocation();
            String scene = schemaInfo.getScene();
            if (scene == null) {
                scene = "0";
            }
            map.put(Scene.SCENE_SERVICE, scene);
            map.put("launch_from", launchFrom);
            map.put("location", location);
            map.put("schema", str);
            C2351591Gug.LIZ(bdpAppType, appId, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void unregister(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1810050x5s c1810050x5s = C1809990x5m.LIZ;
        if (((HashMap) c1810050x5s.LIZ).containsKey(type)) {
            ((HashMap) c1810050x5s.LIZ).remove(type);
        }
        if (((HashMap) c1810050x5s.LIZ).isEmpty()) {
            EventBus.getDefault().unregister(c1810050x5s);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void preloadMiniApp(String str, int i) {
        C2351591Gug.LIZ(i, str, null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void downloadPlugin(Context context, String pluginName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        m.LIZ(pluginName, false, null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final MicroAppFollowRelation getFollowRelation(String fromToken, long j) throws ExecutionException {
        Intrinsics.checkNotNullParameter(fromToken, "fromToken");
        MicroAppFollowRelation followRelation = MiniGameAppApi.getFollowRelation(fromToken, j);
        Intrinsics.checkNotNullExpressionValue(followRelation, "getFollowRelation(...)");
        return followRelation;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final Dialog getLoadingDialog(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new DmtLoadingDialog(activity, str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final MpBaseResponse mutualFollowUser(long j, long j2) throws ExecutionException {
        MpBaseResponse mpBaseResponseMutualFollowUser = MiniGameAppApi.mutualFollowUser(j, j2);
        Intrinsics.checkNotNullExpressionValue(mpBaseResponseMutualFollowUser, "mutualFollowUser(...)");
        return mpBaseResponseMutualFollowUser;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void updateMiniAppFavoriteStatus(final String str, final int i) {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.1HM7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                int i2 = i;
                Iterator<OnFavoriteMicroAppStatusListener> it = C1HMF.LIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    OnFavoriteMicroAppStatusListener next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.onFavoriteMicroAppStatusChanged(str2, null, i2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void uploadAlogHandler(long j, long j2) {
        ApmAgent.activeUploadAlog(ALog.sConfig.getLogDirPath(), j, j2, "feedback", new IALogActiveUploadObserver() { // from class: X.1HMC
            @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
            public final void flushAlogDataToFile() {
                ALog.syncFlush();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void addMiniAppAnchorEvent(String str, String str2) {
        IMergeMiniGameRedundantService iMergeMiniGameRedundantServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMergeMiniGameRedundantService.class, false);
        if (serviceFromMap != null) {
            iMergeMiniGameRedundantServiceLIZ = (IMergeMiniGameRedundantService) serviceFromMap;
        } else {
            iMergeMiniGameRedundantServiceLIZ = MergeMiniGameRedundantServiceImpl.LIZ();
        }
        iMergeMiniGameRedundantServiceLIZ.addMiniAppAnchorEvent(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void copyLink(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null) {
            ShareProxyService.extService().LJJIII(context, str, null);
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f115c1f).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final SharedPreferences getSharedPreferences(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        KevaSpFastAdapter sharedPreferences = KevaSpFastAdapter.getSharedPreferences(context, name, 0, true);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void miniAppToast(Context context, String string) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(string, "string");
        DmtToast.makeNegativeToast(context, string).show();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void videoRecord(final Activity activity, final Intent inputIntent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(inputIntent, "inputIntent");
        if (!C2244541CmP.LIZIZ()) {
            showLogin(activity, "", "", new OnMpActivityResult() { // from class: X.1FAU
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                public final void onResultOK() {
                    this.LIZ.LJIIIIZZ(activity, inputIntent);
                }
            });
        } else {
            LJIIIIZZ(activity, inputIntent);
        }
    }

    public static void LJII(IMUser iMUser, String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("aweType", 700);
            jSONObject.putOpt("text", str);
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMessageService().LIZIZ(1, iMUser.getUid(), iMUser.getSecUid(), "", 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new LinkedHashMap(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void initALog(Context context, String extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        ALogConfig.Builder builder = new ALogConfig.Builder(context);
        builder.setMaxDirSize(20971520);
        builder.LJ = 2097152;
        ALogConfig aLogConfigBuild = builder.build();
        ALog.setsPackageClassName(MiniGameBaseLibDependImpl.class.getCanonicalName());
        ALog.init(aLogConfigBuild);
        ALog.setDebug(false);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void register(String type, EventBusCallback callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1810050x5s c1810050x5s = C1809990x5m.LIZ;
        ((HashMap) c1810050x5s.LIZ).put(type, callback);
        if (!EventBus.getDefault().isRegistered(c1810050x5s)) {
            EventBus.getDefault().register(c1810050x5s);
        }
    }

    public final void LJIIIIZZ(Activity activity, Intent intent) {
        JSONObject jSONObject;
        String stringExtra = intent.getStringExtra("micro_app_info");
        if (stringExtra == null) {
            String string = activity.getString(R.string.__res_0x7f115bcc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            miniAppToast(activity, string);
            activity.finish();
            BdpLogger.e("BaseLibDependImpl", "videoRecordAfterLogin() micro app info error !!! ");
            return;
        }
        MicroAppModel microAppModel = (MicroAppModel) GsonUtil.fromJson(stringExtra, MicroAppModel.class);
        MiniAppConfig miniAppConfig = new MiniAppConfig();
        miniAppConfig.setAppClass(intent.getSerializableExtra("micro_app_class"));
        miniAppConfig.setAppInfo(microAppModel);
        miniAppConfig.setStickerId(intent.getStringExtra("sticker_id"));
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.creationId(intent.getStringExtra("creation_id"));
        builder.translationType(3);
        builder.miniAppConfig(miniAppConfig);
        builder.shootWay("mp_record");
        String extra = microAppModel.getExtra();
        if (extra != null && extra.length() != 0) {
            jSONObject = new JSONObject(microAppModel.getExtra());
        } else {
            jSONObject = new JSONObject();
        }
        builder.contributionHotSpot(jSONObject.optString("related_hot_sentence"));
        AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class), activity);
        asyncService.withDialog(true);
        asyncService.call(true, new ALambdaS485S0200000_12(activity, builder, 182)).onFailure(new ALambdaS885S0100000_1(activity, 221));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019a  */
    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean openAdLandPage(android.content.Context r33, org.json.JSONObject r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl.openAdLandPage(android.content.Context, org.json.JSONObject):boolean");
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void videoCut(Activity activity, Intent intent) {
        String stringExtra;
        boolean booleanExtra;
        String strOptString;
        String stringExtra2;
        String stringExtra3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent != null) {
            stringExtra = intent.getStringExtra("micro_app_info");
        } else {
            stringExtra = null;
        }
        if (stringExtra == null) {
            String string = activity.getString(R.string.__res_0x7f115bcc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            miniAppToast(activity, string);
            activity.finish();
            BdpLogger.e("BaseLibDependImpl", "videoCut() micro app  info error !!! ");
            return;
        }
        MicroAppModel microAppModel = (MicroAppModel) GsonUtil.fromJson(stringExtra, MicroAppModel.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("micro_app_info", microAppModel);
        bundle.putBoolean("extra_cross_process", true);
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("extra_cross_process_boolean_extra", false);
        } else {
            booleanExtra = false;
        }
        bundle.putBoolean("extra_cross_process_boolean_extra", booleanExtra);
        if (MiniGameUtils.isMicroGameSchema(microAppModel.getSchema())) {
            bundle.putBoolean("is_minigame", true);
        }
        if (!TextUtils.isEmpty(microAppModel.getExtra())) {
            try {
                JSONObject jSONObject = new JSONObject(microAppModel.getExtra());
                bundle.putString("extra_game_launch_from", jSONObject.optString("extra_game_launch_from"));
                bundle.putBoolean("show_rp_component_switch", jSONObject.optBoolean("show_rp_component_switch", false));
                bundle.putString("red_packet_business_type", jSONObject.optString("red_packet_business_type", ""));
                strOptString = jSONObject.optString("spring_mob_data", null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.min13", "vicut", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("BaseLibDependImpl", e);
            }
        } else {
            strOptString = null;
        }
        EditConfig.Builder builder = new EditConfig.Builder();
        if (intent != null) {
            stringExtra2 = intent.getStringExtra("creation_id");
        } else {
            stringExtra2 = null;
        }
        builder.creationId(stringExtra2);
        builder.shootWay("record_screen");
        builder.launchFlag(268435456);
        if (intent != null) {
            stringExtra3 = intent.getStringExtra("file_path");
        } else {
            stringExtra3 = null;
        }
        Intrinsics.checkNotNull(stringExtra3);
        VideoMedia videoMedia = new VideoMedia(stringExtra3);
        videoMedia.setExtraBundle(bundle);
        builder.mediaInfo(videoMedia);
        builder.requestCode(1);
        if (strOptString != null) {
            builder.activityInformation(strOptString, null, null);
        }
        AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class), activity);
        asyncService.withDialog(true);
        asyncService.call(true, new ALambdaS501S0200000_28(activity, builder, 49)).onFailure(new ALambdaS885S0100000_1(activity, 220));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void preloadMiniApp(String str, int i, Map<String, String> map) {
        C2351591Gug.LIZ(i, str, map);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void appLogMisc(Context context, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppLog.recordMiscLog(context, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void log(int i, String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(i, str, msg);
    }

    public static void LIZLLL(boolean z, String str, MpResultCallback mpResultCallback) {
        MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
        builder.message(str);
        builder.success(z);
        mpResultCallback.onCallBack(builder.build());
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void checkAndUpgradeMiniappPlugin(Context context, boolean z, PluginInstallCallback pluginInstallCallback) {
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_GAME;
        miniAppPluginSelector.getClass();
        m.LIZ(MiniAppPluginSelector.LIZ(bizType).LIZJ(), z, pluginInstallCallback);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void cutSame(final Activity activity, final Intent intent, final MpResultCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (intent == null) {
            return;
        }
        if (!C2244541CmP.LIZIZ()) {
            showLogin(activity, "", "", new OnMpActivityResult() { // from class: X.1HM8
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                public final void onResultOK() {
                    this.LIZ(activity, intent, callback);
                }
            });
        } else {
            LIZ(activity, intent, callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void enterChooseContactDialog(final Context context, final Bundle bundle, final MpResultCallback callback) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C2244541CmP.LIZIZ()) {
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                showLogin(activity, "", "", new OnMpActivityResult() { // from class: X.1HMB
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                    public final void onResultCancelled(Bundle bundle2) {
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                    public final void onResultOK() {
                        MiniGameBaseLibDependImpl miniGameBaseLibDependImpl = this.LIZ;
                        Context context2 = context;
                        Bundle bundle2 = bundle;
                        MpResultCallback mpResultCallback = callback;
                        miniGameBaseLibDependImpl.getClass();
                        MiniGameBaseLibDependImpl.LJ(context2, bundle2, mpResultCallback, "doLogin");
                    }
                });
                return;
            }
            return;
        }
        LJ(context, bundle, callback, null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final Dialog getDouyinContactDialog(Context context, final Function0<Unit> onConfirmListener, final Function0<Unit> onRefuseListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onConfirmListener, "onConfirmListener");
        Intrinsics.checkNotNullParameter(onRefuseListener, "onRefuseListener");
        InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ("mini_game");
        return interfaceC19333710dgLIZ.LIZLLL(context, c1146250fpE.LIZ(), new C1148410fsi() { // from class: X.10hy
            @Override // X.C1148410fsi
            public final void LIZIZ() {
                onConfirmListener.invoke();
            }

            @Override // X.C1148410fsi
            public final void LIZLLL() {
                onRefuseListener.invoke();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void initMiniAppNpth(Application application, String miniAppSdkVersion, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(miniAppSdkVersion, "miniAppSdkVersion");
        Npth.initMiniApp(application, new C1267460iyj(application), 2033, miniAppSdkVersion);
        Npth.addTags(map);
        Npth.addAttachUserData(new AttachUserData() { // from class: X.0ac8
            @Override // com.bytedance.crash.AttachUserData
            public final Map<String, String> getUserData(CrashType crashType) {
                return map;
            }
        }, CrashType.ALL);
        MiniGameMergeLauncherServiceImpl.createMiniGameLauncherServicebyMonsterPlugin(false).gmsCrashHandlerInit();
        MiniGameMergeLauncherServiceImpl.createMiniGameLauncherServicebyMonsterPlugin(false).registerException();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void pictureRecord(final Activity activity, final Intent intent, final MpResultCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!C2244541CmP.LIZIZ()) {
            showLogin(activity, "", "", new OnMpActivityResult() { // from class: X.1HM9
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                public final void onResultOK() {
                    this.LJFF(activity, intent, callback);
                }
            });
        } else {
            LJFF(activity, intent, callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void setRadius(Context context, View view, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        DraweeView draweeView = (DraweeView) view;
        if (f > 0.0f) {
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setCornersRadius(f);
            GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(context.getResources()).build();
            genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
            draweeView.setHierarchy(genericDraweeHierarchyBuild);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void sendMessageDirectly(Context context, Bundle bundle, MpResultCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMessageService().LIZIZ(2, "", "", bundle.getString("conversation_id"), bundle.getInt("msg_type", 110), bundle.getString("msg_content"), new LinkedHashMap(), new ALambdaS515S0200000_42(this, callback, 64));
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00cf: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:46:? (LINE:50725071), block:B:38:0x00cf */
    public final void LIZIZ(Activity activity, Intent intent, final OnMpActivityResult onMpActivityResult) {
        OnMpActivityResult onMpActivityResult2;
        VideoComposer videoComposer;
        IExternalService iExternalService;
        String path;
        ArrayList<ImportModel> contents;
        ImportModel importModel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            Serializable serializableExtra = intent.getSerializableExtra("video_composer");
            if ((serializableExtra instanceof VideoComposer) && (videoComposer = (VideoComposer) serializableExtra) != null && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class))) != null) {
                Import r0 = videoComposer.getImport();
                if (r0 == null || (contents = r0.getContents()) == null || !(!contents.isEmpty()) || (importModel = contents.get(0)) == null || (path = importModel.getPath()) == null) {
                    path = "";
                }
                if (TextUtils.isEmpty(path)) {
                    if (onMpActivityResult != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("extra_data", "realPath is empty");
                        bundle.putBoolean("proxy_result", false);
                        onMpActivityResult.onResultCancelled(bundle);
                        return;
                    }
                    return;
                }
                if (!TextUtils.isEmpty(path) && (StringsKt__StringsJVMKt.startsWith$default(path, "http://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(path, "https://", false, 2, null))) {
                    LIZJ(activity, intent, videoComposer, iExternalService);
                } else {
                    iExternalService.abilityService().infoService().importLegal(activity, path, false, -1, 0, new ALambdaS79S0500000_50(this, activity, intent, videoComposer, iExternalService, 2), new Function4<String, Long, Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl$doVideoComposer$1$1$3
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Long l, Integer num, String str2) {
                            String checkType = str;
                            l.longValue();
                            int iIntValue = num.intValue();
                            String errorMsg = str2;
                            Intrinsics.checkNotNullParameter(checkType, "checkType");
                            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("errorCode:");
                            sb.append(iIntValue);
                            sb.append(",errorMsg:");
                            sb.append(errorMsg);
                            String strRelease = StringBuilderCache.release(sb);
                            OnMpActivityResult onMpActivityResult3 = onMpActivityResult;
                            if (onMpActivityResult3 != null) {
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("extra_data", strRelease);
                                bundle2.putBoolean("proxy_result", false);
                                bundle2.putInt("err_code", 6001);
                                onMpActivityResult3.onResultCancelled(bundle2);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.min13", "dovicom6", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doVideoComposer：");
            sb.append(e.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            if (onMpActivityResult2 != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("extra_data", strRelease);
                bundle2.putBoolean("proxy_result", false);
                onMpActivityResult2.onResultCancelled(bundle2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void enterChooseContact(final Context context, final Bundle bundle, final MpResultCallback callback) {
        final boolean z;
        int i;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (bundle.getBoolean("is_landScape") && IMProxy.get().getShareService().LJIILJJIL(SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
            z = true;
        } else {
            z = false;
        }
        if (!C2244541CmP.LIZIZ()) {
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                showLogin(activity, "", "", new OnMpActivityResult() { // from class: X.1HM6
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                    public final void onResultCancelled(Bundle bundle2) {
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
                    public final void onResultOK() {
                        int i2;
                        EnterRelationParams.Companion companion = EnterRelationParams.V2;
                        if (z) {
                            i2 = 20;
                        } else {
                            i2 = 1;
                        }
                        companion.getClass();
                        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(i2, null);
                        builderLIZ.LIZ.b = (SharePackage) bundle.getParcelable("share_package");
                        final MpResultCallback mpResultCallback = callback;
                        builderLIZ.setCallback(new Callback() { // from class: X.1HM4
                            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                            public final void run(Object obj) {
                                RelationPanelData relationPanelData = (RelationPanelData) obj;
                                MpResultCallback mpResultCallback2 = mpResultCallback;
                                MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                                builder.type("doLogin");
                                builder.selectedContact(relationPanelData.getExtra().getSerializable("selected_contact"));
                                builder.conversationIds(relationPanelData.getExtra().getSerializable("conversation_ids"));
                                boolean z2 = true;
                                if (relationPanelData.getShareStatus() != 1) {
                                    z2 = false;
                                }
                                builder.success(z2);
                                mpResultCallback2.onCallBack(builder.build());
                            }
                        });
                        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
                        OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId());
                        try {
                            IIMService iIMService = iIMServiceCreateIIMServicebyMonsterPlugin;
                            Intrinsics.checkNotNull(iIMService);
                            ImService_extension.enterChooseContact(iIMService, context, enterRelationParams, ofgAppIdToken);
                        } catch (OfgException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.MiniGameBaseLibDependImpl$enterChooseContact$1$1", "onResultOK", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                            MpResultCallback mpResultCallback2 = callback;
                            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                            builder.type("OfgException");
                            builder.extra(e.getMessage());
                            builder.success(false);
                            mpResultCallback2.onCallBack(builder.build());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("enterChooseContact error appid:");
                            sb.append(e.getMessage());
                            BdpLogger.e("BaseLibDependImpl", StringBuilderCache.release(sb));
                        }
                    }
                });
                return;
            }
            return;
        }
        EnterRelationParams.Companion companion = EnterRelationParams.V2;
        if (z) {
            i = 20;
        } else {
            i = 1;
        }
        companion.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(i, null);
        builderLIZ.LIZ.b = (SharePackage) bundle.getParcelable("share_package");
        builderLIZ.setCallback(new Callback() { // from class: X.1HM3
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                RelationPanelData relationPanelData = (RelationPanelData) obj;
                MpResultCallback mpResultCallback = callback;
                MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                builder.selectedContact(relationPanelData.getExtra().getSerializable("selected_contact"));
                builder.conversationIds(relationPanelData.getExtra().getSerializable("conversation_ids"));
                boolean z2 = true;
                if (relationPanelData.getShareStatus() != 1) {
                    z2 = false;
                }
                builder.success(z2);
                mpResultCallback.onCallBack(builder.build());
            }
        });
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId());
        try {
            Intrinsics.checkNotNull(iIMServiceCreateIIMServicebyMonsterPlugin);
            ImService_extension.enterChooseContact(iIMServiceCreateIIMServicebyMonsterPlugin, context, enterRelationParams, ofgAppIdToken);
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.min13", "enchocon17", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.type("OfgException");
            builder.extra(e.getMessage());
            builder.success(false);
            callback.onCallBack(builder.build());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterChooseContact error appid:");
            sb.append(e.getMessage());
            BdpLogger.e("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, org.json.JSONObject] */
    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void sendMessage(Context context, Bundle bundle, MpResultCallback callback) {
        String string;
        Bundle extras;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SharePackage sharePackage = (SharePackage) bundle.getParcelable("share_package");
        String string2 = null;
        if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
            string = extras2.getString(MiPushMessage.KEY_EXTRA);
        } else {
            string = null;
        }
        if (string == null) {
            LIZLLL(false, "params error step 1", callback);
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                string2 = extras.getString(MiPushMessage.KEY_EXTRA);
            }
            objectRef.element = new JSONObject(string2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.min13", "senme", "java/lang/Exception", ProfileManager.VERSION);
        }
        T t2 = objectRef.element;
        if (t2 == 0) {
            LIZLLL(false, "params error step 2", callback);
        } else {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactService().LJJJJZI("", ((JSONObject) t2).optString("sec_uid"), "mini_minigame", true, new ALambdaS40S0500000_42(this, (MiniGameBaseLibDependImpl) context, (Context) sharePackage, (SharePackage) objectRef, (Ref.ObjectRef<JSONObject>) callback, (MpResultCallback) 4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback] */
    public final void LIZ(Activity activity, Intent intent, MpResultCallback mpResultCallback) {
        MainProcessProxyParam mainProcessProxyParam;
        CutSameParam cutSameParam;
        Serializable serializableExtra = intent.getSerializableExtra("main_process_param");
        if (serializableExtra instanceof MainProcessProxyParam) {
            mainProcessProxyParam = (MainProcessProxyParam) serializableExtra;
        } else {
            mainProcessProxyParam = null;
        }
        String stringExtra = intent.getStringExtra("micro_app_info");
        if (stringExtra == null) {
            String string = activity.getString(R.string.__res_0x7f115bcc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            miniAppToast(activity, string);
            activity.finish();
            BdpLogger.e("BaseLibDependImpl", "doCutSame() micro app info error !!! ");
            return;
        }
        MicroAppModel microAppModel = (MicroAppModel) GsonUtil.fromJson(stringExtra, MicroAppModel.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("micro_app_info", microAppModel);
        bundle.putBoolean("extra_cross_process", true);
        bundle.putBoolean("extra_cross_process_boolean_extra", intent.getBooleanExtra("extra_cross_process_boolean_extra", false));
        if (MiniGameUtils.isMicroGameSchema(microAppModel.getSchema())) {
            bundle.putInt("template_source", 5);
        } else {
            bundle.putInt("template_source", 4);
        }
        bundle.putBoolean("use_nle_template", ABManager.getInstance().getBooleanValue(true, "mini_use_nle_template", 31744, false));
        if (mainProcessProxyParam != null && (cutSameParam = mainProcessProxyParam.getCutSameParam()) != null) {
            if (cutSameParam.getWantToCancel()) {
                InterfaceC1340650ksm interfaceC1340650ksm = this.LIZ;
                if (interfaceC1340650ksm != null) {
                    interfaceC1340650ksm.cancelCutSame();
                    return;
                }
                return;
            }
            this.LIZ = ShareProxyService.extService().getReuseMvThemeHelper(activity, 6);
            final ?? r3 = ClientKey.MicroGame;
            OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(r3, MiniGameAppInfoUtil.getInstance().getAppId());
            try {
                r3 = mpResultCallback;
                InterfaceC1340650ksm interfaceC1340650ksm2 = this.LIZ;
                if (interfaceC1340650ksm2 == null) {
                    return;
                }
                VideoService_extension.enterDetailOrCut(interfaceC1340650ksm2, cutSameParam.getId(), cutSameParam.getMaterialFilePathList(), 0, "miniapp", "miniapp", bundle, new MpResultCallback() { // from class: X.0x5o
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                    public final void onCallBack(MpCommonEvent mpCommonEvent) {
                        MpCommonEvent mpCommonEventBuild;
                        MpResultCallback mpResultCallback2 = r3;
                        if (mpCommonEvent == null) {
                            mpCommonEventBuild = new MpCommonEvent();
                        } else {
                            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                            builder.type(mpCommonEvent.getType());
                            builder.code(mpCommonEvent.getCode());
                            builder.message(mpCommonEvent.getMessage());
                            builder.success(mpCommonEvent.isSuccess());
                            builder.extra(mpCommonEvent.getExtra());
                            mpCommonEventBuild = builder.build();
                            Intrinsics.checkNotNullExpressionValue(mpCommonEventBuild, "build(...)");
                        }
                        mpResultCallback2.onCallBack(mpCommonEventBuild);
                    }
                }, ofgAppIdToken);
            } catch (OfgException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.min13", "docutsam", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                builder.type("OfgException");
                builder.extra(e.getMessage());
                builder.success(false);
                r3.onCallBack(builder.build());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enterDetailOrCut error appid:");
                sb.append(e.getMessage());
                BdpLogger.e("BaseLibDependImpl", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v23, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v31, types: [T, java.lang.String] */
    public final void LJFF(final Activity activity, final Intent intent, MpResultCallback mpResultCallback) {
        IMiniGamePublishCallback iMiniGamePublishCallbackLIZ;
        if (intent.getStringExtra("micro_app_info") == null) {
            String string = activity.getString(R.string.__res_0x7f115bcc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            miniAppToast(activity, string);
            BdpLogger.e("BaseLibDependImpl", "videoRecordAfterLogin() micro app info error !!! ");
            LIZLLL(false, "mp info error", mpResultCallback);
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? stringExtra = intent.getStringExtra("creation_id");
        objectRef.element = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            ?? string2 = UUID.randomUUID().toString();
            objectRef.element = string2;
            intent.putExtra("creation_id", (String) string2);
        }
        final String stringExtra2 = intent.getStringExtra("micro_app_info");
        final String stringExtra3 = intent.getStringExtra("micro_app_title");
        String str = "";
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        final String stringExtra4 = intent.getStringExtra("micro_app_content_title");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        String stringExtra5 = intent.getStringExtra("bgm_strategy");
        if (stringExtra5 == null) {
            stringExtra5 = "random";
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("picture_paths");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        final ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("hashtag_list");
        if (stringArrayListExtra2 == null) {
            stringArrayListExtra2 = new ArrayList<>();
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String stringExtra6 = intent.getStringExtra(MiPushMessage.KEY_DESC);
        T t2 = str;
        if (stringExtra6 != null) {
            t2 = stringExtra6;
        }
        objectRef2.element = t2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid: ");
        sb.append((String) objectRef.element);
        sb.append(" contentTitle: ");
        sb.append(stringExtra4);
        sb.append(" bgm: ");
        sb.append(stringExtra5);
        sb.append(" tag: ");
        sb.append(stringArrayListExtra2);
        sb.append(" desc: ");
        sb.append((String) objectRef2.element);
        BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        final EditComposerCompat editComposerCompatEditor = CreationDslKt.editor(new ALambdaS17S2200000_12(objectRef, (Ref.ObjectRef<String>) stringExtra3, stringExtra5, (String) stringArrayListExtra, (ArrayList<String>) 2));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append((String) objectRef2.element);
        sb2.append(' ');
        objectRef2.element = StringBuilderCache.release(sb2);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = ((String) objectRef2.element).length();
        final PublishComposerCompat publishComposerCompatPublish = CreationDslKt.publish(new Function1<PublishComposerDsl, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl$pictureRecordAfterLogin$publishComposer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PublishComposerDsl publishComposerDsl) {
                PublishComposerDsl publish = publishComposerDsl;
                Intrinsics.checkNotNullParameter(publish, "$this$publish");
                publish.text(new ALambdaS44S1300000_12(stringExtra4, (String) stringArrayListExtra2, (ArrayList<String>) objectRef2, (Ref.ObjectRef<String>) intRef, (Ref.IntRef) 11));
                publish.anchor(new ALambdaS22S2000000_12(stringExtra3, stringExtra2, 17));
                publish.landingStrategy(AFLambdaS365S0000000_12.get$arr$(524));
                return Unit.INSTANCE;
            }
        });
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniGameMergePublishService.class, false);
        if (serviceFromMap != null) {
            iMiniGamePublishCallbackLIZ = (IMiniGamePublishCallback) serviceFromMap;
        } else {
            iMiniGamePublishCallbackLIZ = MiniGamePublishServiceImpl.LIZ();
        }
        PublishCallback publishCallbackCreatePublishCallback = iMiniGamePublishCallbackLIZ.createPublishCallback();
        EditCallback editCallback = new EditCallback() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl$pictureRecordAfterLogin$editCallback$1
            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public boolean isRemainInIntent() {
                BdpLogger.d("BaseLibDependImpl", "isRemainInIntent: ");
                return EditCallback.DefaultImpls.isRemainInIntent(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public void onIntentAction(Intent intent2) {
                Intrinsics.checkNotNullParameter(intent2, "intent");
                BdpLogger.d("BaseLibDependImpl", "onIntentAction: ");
                EditCallback.DefaultImpls.onIntentAction(this, intent2);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public void onNavEditAction(boolean z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onNavEditAction: ");
                sb3.append(z);
                BdpLogger.d("BaseLibDependImpl", StringBuilderCache.release(sb3));
                EditCallback.DefaultImpls.onNavEditAction(this, z);
            }
        };
        final com.ss.android.ugc.aweme.services.composer.common.Callback callback = new com.ss.android.ugc.aweme.services.composer.common.Callback();
        callback.setPublishCallback(publishCallbackCreatePublishCallback);
        callback.setEditCallback(editCallback);
        Hive.INSTANCE.loadServiceByUser(IComposerService.class, "pictureRecordAfterLogin", new Function2<IComposerService, String, Unit>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl$pictureRecordAfterLogin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(IComposerService iComposerService, String str2) {
                IComposerService loadServiceByUser = iComposerService;
                String it = str2;
                Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
                Intrinsics.checkNotNullParameter(it, "it");
                Activity activity2 = activity;
                EditComposerCompat editComposerCompat = editComposerCompatEditor;
                PublishComposerCompat publishComposerCompat = publishComposerCompatPublish;
                BizData bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                bizData.setShootWay(intent.getStringExtra("shoot_way"));
                loadServiceByUser.startEditor(activity2, editComposerCompat, publishComposerCompat, bizData, null, null, callback);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void track(String str, List<String> list, Long l, String str2) {
        if (str == null) {
            return;
        }
        C21400218iD.LJIIIIZZ().track(str, list, l, str2);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void showLogin(Activity activity, String enterFrom, String enterMethod, final OnMpActivityResult callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AccountProxyService.showLogin(activity, enterFrom, "click_mp", null, new AccountProxyService.OnLoginCallback() { // from class: X.1FAV
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                callback.onResultOK();
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                callback.onResultCancelled(bundle);
            }
        });
    }

    public static void LIZJ(Activity activity, Intent intent, VideoComposer videoComposer, IExternalService externalService) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(externalService, "externalService");
        IVideoComposerService.DefaultImpls.preview$default(externalService.videoComposerService(), activity, videoComposer, new ALambdaS912S0100000_28(intent, 234), null, 8, null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void bindLoginService(Activity activity, String var2, Bundle bundle, final ILoginListener listener) {
        IBindService iBindServiceBindService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(var2, "var2");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (iBindServiceBindService = iAccountServiceLIZLLL.bindService()) != null) {
            ((C0VMG) iBindServiceBindService).LIZIZ(activity, var2, null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.1HMG
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i, int i2, Object obj) {
                    ILoginListener iLoginListener = listener;
                    if (iLoginListener != null) {
                        iLoginListener.onResult(i, i2, obj);
                    }
                }
            });
        }
    }

    public static void LJ(Context context, Bundle bundle, final MpResultCallback mpResultCallback, final String str) {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        SharePackage sharePackage = (SharePackage) bundle.getParcelable("share_package");
        Callback callback = new Callback() { // from class: X.1HM5
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                RelationPanelData relationPanelData = (RelationPanelData) obj;
                MiniGameImExtra miniGameImExtra = new MiniGameImExtra();
                miniGameImExtra.secIds = relationPanelData.getExtra().getStringArray("sec_ids");
                miniGameImExtra.groupIds = relationPanelData.getExtra().getStringArray("group_ids");
                MpResultCallback mpResultCallback2 = mpResultCallback;
                MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                builder.type(str);
                builder.extra(miniGameImExtra);
                boolean z = true;
                if (relationPanelData.getShareStatus() != 1) {
                    z = false;
                }
                builder.success(z);
                mpResultCallback2.onCallBack(builder.build());
            }
        };
        OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId());
        try {
            Intrinsics.checkNotNull(iIMServiceCreateIIMServicebyMonsterPlugin);
            ImService_extension.enterChooseContactCrossProcess(iIMServiceCreateIIMServicebyMonsterPlugin, context, sharePackage, "mini_game", null, false, callback, ofgAppIdToken);
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.min13", "opcon17di", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.type("OfgException");
            builder.extra(e.getMessage());
            builder.success(false);
            mpResultCallback.onCallBack(builder.build());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterChooseContact error appid:");
            sb.append(e.getMessage());
            BdpLogger.e("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void boltsCall(long j, CallInBackgroundCallback callInBackgroundCallback, ContinueCallback continueCallback, boolean z) {
        Intrinsics.checkNotNullParameter(callInBackgroundCallback, "callInBackgroundCallback");
        Intrinsics.checkNotNullParameter(continueCallback, "continueCallback");
        if (z) {
            Task.delay(j);
            Task.callInBackground(new ACallableS437S0100000_51(callInBackgroundCallback, 20)).continueWith(new AContinuationS695S0100000_51(continueCallback, 19), Task.UI_THREAD_EXECUTOR);
        } else {
            if (j > 0) {
                Task<Void> taskDelay = Task.delay(j);
                AContinuationS695S0100000_51 aContinuationS695S0100000_51 = new AContinuationS695S0100000_51(callInBackgroundCallback, 17);
                ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
                taskDelay.continueWith(aContinuationS695S0100000_51, executorService).continueWith(new AContinuationS695S0100000_51(continueCallback, 18), executorService);
                return;
            }
            Task.callInBackground(new ACallableS437S0100000_51(callInBackgroundCallback, 21)).continueWith(new AContinuationS695S0100000_51(continueCallback, 20));
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void doAlog(String type, String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if ("v".equals(type)) {
            ALog.v(tag, str);
            return;
        }
        if ("i".equals(type)) {
            ALog.i(tag, str);
            return;
        }
        if ("d".equals(type)) {
            ALog.d(tag, str);
            return;
        }
        if ("w".equals(type)) {
            ALog.w(tag, str);
            return;
        }
        if ("e".equals(type)) {
            ALog.e(tag, str);
        } else if ("et".equals(type)) {
            ALog.e(tag, str, th);
        } else {
            if (!"f".equals(type)) {
                return;
            }
            ALog.syncFlush();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void videoComposer(final Activity activity, final Intent intent, final OnMpActivityResult onMpActivityResult, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
            if (UserService_extension.isLogin(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, str))) {
                LIZIZ(activity, intent, onMpActivityResult);
                return;
            }
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.min13", "vicom6", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoComposer:UserService#isLogin occurred ofg exception! err=");
            sb.append(e);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
        showLogin(activity, "", "", new OnMpActivityResult() { // from class: X.1FAT
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
            public final void onResultOK() {
                OnMpActivityResult onMpActivityResult2 = onMpActivityResult;
                if (onMpActivityResult2 != null) {
                    onMpActivityResult2.onResultOK();
                }
                this.LIZIZ(activity, intent, onMpActivityResult);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
            public final void onResultCancelled(Bundle bundle) {
                OnMpActivityResult onMpActivityResult2 = onMpActivityResult;
                if (onMpActivityResult2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("extra_data", "not login");
                    bundle2.putBoolean("proxy_result", false);
                    bundle2.putInt("err_code", 7001);
                    onMpActivityResult2.onResultCancelled(bundle2);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void openMicroAppDialogFromQrCodeShare(Activity activity, ShareInfoResp.Data shareData, String code, String channel, Map<String, String> sceneMap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sceneMap, "sceneMap");
        C2254981D7t c2254981D7t = new C2254981D7t();
        c2254981D7t.LIZ = shareData.appInfo.name;
        c2254981D7t.LJFF = null;
        c2254981D7t.LIZIZ = shareData.shareInfo.title;
        c2254981D7t.LJI = null;
        c2254981D7t.LIZLLL = activity.getString(R.string.__res_0x7f110cca);
        c2254981D7t.LJII = null;
        c2254981D7t.LJ = activity.getString(R.string.__res_0x7f110e8e);
        c2254981D7t.LJIIIIZZ = null;
        c2254981D7t.LIZJ = shareData.appInfo.icon;
        MicroAppDialog microAppDialog = new MicroAppDialog(activity);
        microAppDialog.setBuilder(c2254981D7t);
        microAppDialog.setLeftButtonListener(new ACListenerS40S0100000_2(microAppDialog, 3151));
        microAppDialog.setRightButtonListener(new ACListenerS3S2300000_21(code, sceneMap, channel, activity, microAppDialog, 1));
        microAppDialog.setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(microAppDialog);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void showMutualFollowUserDialog(Activity activity, MicroAppFollowRelation relation, long j, View.OnClickListener leftButtonListener, View.OnClickListener rightButtonListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(relation, "relation");
        Intrinsics.checkNotNullParameter(leftButtonListener, "leftButtonListener");
        Intrinsics.checkNotNullParameter(rightButtonListener, "rightButtonListener");
        C2254991D7u c2254991D7u = new C2254991D7u(true, -1);
        C2254991D7u c2254991D7u2 = new C2254991D7u(false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#c0161823"));
        C2254981D7t c2254981D7t = new C2254981D7t();
        c2254981D7t.LIZ = activity.getString(R.string.__res_0x7f1131c5);
        c2254981D7t.LJFF = c2254991D7u;
        c2254981D7t.LIZIZ = activity.getString(R.string.__res_0x7f110d22);
        c2254981D7t.LJI = c2254991D7u2;
        c2254981D7t.LIZLLL = activity.getString(R.string.__res_0x7f110cca);
        c2254981D7t.LJII = null;
        c2254981D7t.LJ = activity.getString(R.string.__res_0x7f1186f3);
        c2254981D7t.LJIIIIZZ = c2254991D7u;
        c2254981D7t.LJIIIZ = false;
        MicroAppDialog microAppDialog = new MicroAppDialog(activity);
        microAppDialog.setBuilder(c2254981D7t);
        microAppDialog.setLeftButtonListener(new ACListenerS16S0200000_2(leftButtonListener, microAppDialog, 788));
        microAppDialog.setRightButtonListener(new ACListenerS16S0200000_2(rightButtonListener, microAppDialog, 789));
        microAppDialog.setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(microAppDialog);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void gameVideoHandle(String type, String microAppId, String hashTagName, int i, MpResultCallback mpResultCallback) {
        long cursor;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(microAppId, "microAppId");
        Intrinsics.checkNotNullParameter(hashTagName, "hashTagName");
        C1HMA c1hma = C1HMD.LIZ;
        c1hma.getClass();
        if (TextUtils.equals("fetch_video", type)) {
            if (!TextUtils.equals(c1hma.LIZJ, microAppId)) {
                c1hma.LIZ = null;
                c1hma.LIZIZ = null;
                c1hma.LIZJ = microAppId;
            }
            if (!TextUtils.equals(c1hma.LIZLLL, hashTagName)) {
                c1hma.LIZ = null;
                c1hma.LIZIZ = null;
                c1hma.LIZLLL = hashTagName;
            }
            if (c1hma.LIZ == null) {
                c1hma.LIZ = new C410960FxD();
            }
            if (c1hma.LIZIZ == null) {
                c1hma.LIZIZ = new BaseListPresenter();
            }
            c1hma.LIZIZ.bindModel(c1hma.LIZ);
            FeedItemList data = c1hma.LIZ.getData();
            if (data != null) {
                cursor = data.getCursor();
            } else {
                cursor = 0;
            }
            if (c1hma.LIZ.isHasMore() || cursor == 0) {
                c1hma.LIZIZ.sendRequest(4, microAppId, hashTagName, Long.valueOf(cursor), 10);
                return;
            }
            return;
        }
        if (!TextUtils.equals("open_video", type)) {
            return;
        }
        List<Aweme> items = c1hma.LIZ.getItems();
        if (i < 0 || i >= items.size() || CollectionUtils.isEmpty(items)) {
            return;
        }
        String aid = items.get(i).getAid();
        MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
        builder.message(aid);
        mpResultCallback.onCallBack(builder.build());
        C562600LvD.LIZ = c1hma.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void setRadius(Context context, View view, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadii(f, f2, f3, f4);
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) view).getHierarchy();
        if (genericDraweeHierarchy != null) {
            genericDraweeHierarchy.setRoundingParams(roundingParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.15ei, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend
    public final void setUrl(final Context context, final View view, final String url, final int i, final int i2, final MpImageLoadCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ?? r4 = new MpImageLoadCallback(this, context, view, url, i, i2) { // from class: X.15ei
            public final /* synthetic */ MiniGameBaseLibDependImpl LIZIZ;
            public final /* synthetic */ View LIZJ;
            public final /* synthetic */ String LIZLLL;
            public final /* synthetic */ int LJ;
            public final /* synthetic */ int LJFF;

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback
            public final void onFail() {
                this.LIZ.onFail();
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback
            public final void onSuccess() {
                DraweeView draweeView;
                MiniGameBaseLibDependImpl miniGameBaseLibDependImpl = this.LIZIZ;
                View view2 = this.LIZJ;
                String str = this.LIZLLL;
                int i3 = this.LJ;
                int i4 = this.LJFF;
                miniGameBaseLibDependImpl.getClass();
                if ((view2 instanceof SimpleDraweeView) && (draweeView = (DraweeView) view2) != null) {
                    if (i3 > 0 && i4 > 0) {
                        draweeView.setAspectRatio(i3 / i4);
                    }
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener());
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    pipelineDraweeControllerBuilder.setUri(Uri.parse(str));
                    draweeView.setController(pipelineDraweeControllerBuilder.build());
                }
                this.LIZ.onSuccess();
            }

            {
                this.LIZJ = view;
                this.LIZLLL = url;
                this.LJ = i;
                this.LJFF = i2;
            }
        };
        ImageRequest imageRequestFromUri = ImageRequest.fromUri(url);
        Fresco.getImagePipeline().fetchDecodedImage(imageRequestFromUri, r4).subscribe(new BaseBitmapDataSubscriber() { // from class: X.15el
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                MiniGameBaseLibDependImpl miniGameBaseLibDependImpl = this.LIZ;
                final MpImageLoadCallback mpImageLoadCallback = r4;
                Runnable runnable = new Runnable() { // from class: X.15ej
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        mpImageLoadCallback.onFail();
                    }
                };
                miniGameBaseLibDependImpl.getClass();
                MiniGameBaseLibDependImpl.LJI(runnable);
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                MiniGameBaseLibDependImpl miniGameBaseLibDependImpl = this.LIZ;
                final MpImageLoadCallback mpImageLoadCallback = r4;
                Runnable runnable = new Runnable() { // from class: X.15ek
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        mpImageLoadCallback.onSuccess();
                    }
                };
                miniGameBaseLibDependImpl.getClass();
                MiniGameBaseLibDependImpl.LJI(runnable);
            }
        }, CallerThreadExecutor.getInstance());
        DraweeHolder draweeHolderCreate = DraweeHolder.create(new GenericDraweeHierarchyBuilder(context.getResources()).build(), context);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeHolderCreate.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestFromUri);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build().onClick();
    }
}
