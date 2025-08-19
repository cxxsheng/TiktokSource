package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import X.AbstractC1023460cdB;
import X.C0G0D;
import X.C0VMG;
import X.C0VO9;
import X.C0Z3R;
import X.C1008460cEz;
import X.C1018260cUn;
import X.C1146250fpE;
import X.C1148410fsi;
import X.C1265600ivj;
import X.C1280830jKI;
import X.C1341480ku7;
import X.C1810040x5r;
import X.C1810260x6D;
import X.C19343610fH;
import X.C1HME;
import X.C21400218iD;
import X.C2244541CmP;
import X.C2322191FoM;
import X.C410960FxD;
import X.C562600LvD;
import X.C783580Uhl;
import X.C928880aAd;
import X.InterfaceC1340650ksm;
import X.InterfaceC1351250l9s;
import X.InterfaceC19333710dg;
import X.InterfaceC21652419hn;
import X.InterfaceC2322201FoN;
import X.InterfaceC927250a80;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS3S2300000_21;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS437S0100000_51;
import Y.AContinuationS695S0100000_51;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.adapter.KevaSpFastAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.ILoginListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.LoadSoCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpLoginOrOutListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnFavoriteMicroAppStatusListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.CallInBackgroundCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.bolts.ContinueCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.out.IMpUploadVidCallback;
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
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaChooseEmptyActivity;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ContactShareHelper;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.m;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.n;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.view.MicroAppDialog;
import com.ss.android.ugc.aweme.minigame_api.merge.model.MiniGameImExtra;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.ImService_extension;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.VideoService_extension;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MiniappLauncherServiceImpl;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.MiniAppConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.VideoMedia;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Import;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ImportModel;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.appbrandimpl.MiniAppRedundantServiceImpl;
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
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS106S0400000_28;
import kotlin.jvm.internal.ALambdaS171S0400000_9;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS2S2010000_12;
import kotlin.jvm.internal.ALambdaS40S0500000_42;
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
public final class BaseLibDependImpl implements IBaseLibDepend {
    public InterfaceC1340650ksm LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BaseLibDependImpl$isFixANR$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$isFixANR$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_get_all_friend_anr_config");
            if (settingJson != null) {
                return Boolean.valueOf(settingJson.optBoolean("open", false));
            }
            return Boolean.FALSE;
        }
    });
    public final String LIZJ = "https://aweme.snssdk.com";

    /* loaded from: classes47.dex */
    public static final class a {
    }

    public static final class j implements AlertDialog.NightMode {
        public static final j LIZ = new j();

        @Override // com.bytedance.ies.uikit.dialog.AlertDialog.NightMode
        public final boolean isToggled() {
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean checkVEPluginStates(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final String getQRCodeResultParamName() {
        return "scan_code_result";
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final String getQRCodeTypetParamName() {
        return "scan_code_type";
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean isDebug() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean isGameSoEnabled() {
        return true;
    }

    public static final class t implements IALogActiveUploadObserver {
        public static final t LIZ = new t();

        @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
        public final void flushAlogDataToFile() {
            ALog.syncFlush();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean isDebugConfigOpen() {
        return false;
    }

    /* loaded from: classes33.dex */
    public static final class g extends C1148410fsi {
        public final /* synthetic */ Function0<Unit> LIZ;
        public final /* synthetic */ Function0<Unit> LIZIZ;

        @Override // X.C1148410fsi
        public final void LIZ() {
        }

        @Override // X.C1148410fsi
        public final void LIZIZ() {
            this.LIZIZ.invoke();
        }

        @Override // X.C1148410fsi
        public final void LIZLLL() {
            this.LIZ.invoke();
        }

        public g(Function0<Unit> function0, Function0<Unit> function02) {
            this.LIZ = function0;
            this.LIZIZ = function02;
        }
    }

    /* loaded from: classes38.dex */
    public static final class o implements MpImageLoadCallback {
        public final /* synthetic */ MpImageLoadCallback LIZ;
        public final /* synthetic */ BaseLibDependImpl LIZIZ;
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
            BaseLibDependImpl baseLibDependImpl = this.LIZIZ;
            View view = this.LIZJ;
            String str = this.LIZLLL;
            int i = this.LJ;
            int i2 = this.LJFF;
            baseLibDependImpl.getClass();
            if ((view instanceof SimpleDraweeView) && (draweeView = (DraweeView) view) != null) {
                if (i > 0 && i2 > 0) {
                    draweeView.setAspectRatio(i / i2);
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener());
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                pipelineDraweeControllerBuilder.setUri(Uri.parse(str));
                draweeView.setController(pipelineDraweeControllerBuilder.build());
            }
            this.LIZ.onSuccess();
        }

        public o(MpImageLoadCallback mpImageLoadCallback, BaseLibDependImpl baseLibDependImpl, Context context, View view, String str, int i, int i2) {
            this.LIZ = mpImageLoadCallback;
            this.LIZIZ = baseLibDependImpl;
            this.LIZJ = view;
            this.LIZLLL = str;
            this.LJ = i;
            this.LJFF = i2;
        }
    }

    /* loaded from: classes47.dex */
    public static final class p implements AccountProxyService.OnLoginCallback {
        public final /* synthetic */ OnMpActivityResult a;

        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
        public final void onResultOK() {
            this.a.onResultOK();
        }

        public p(OnMpActivityResult onMpActivityResult) {
            this.a = onMpActivityResult;
        }

        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
        public final void onResultCancelled(Bundle bundle) {
            this.a.onResultCancelled(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void cancelCutSame() {
        InterfaceC1340650ksm interfaceC1340650ksm = this.LIZ;
        if (interfaceC1340650ksm != null) {
            interfaceC1340650ksm.cancelCutSame();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final String getDid() {
        return DeviceidManager.INSTANCE.tryGetDeviceId();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final String getLoginCookie() {
        return C1280830jKI.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final JSONObject getNiuCommonParam() {
        return new JSONObject();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final String getSessionId() {
        return C1280830jKI.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void initAlertDialog() {
        AlertDialog.setNightMode(j.LIZ);
    }

    public static final class c implements OnMpActivityResult {
        public final /* synthetic */ Intent LIZIZ;
        public final /* synthetic */ Activity LIZJ;
        public final /* synthetic */ MpResultCallback LIZLLL;

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultCancelled(Bundle bundle) {
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultOK() throws JSONException {
            BaseLibDependImpl.this.LIZ(this.LIZJ, this.LIZIZ, this.LIZLLL);
        }

        public c(Intent intent, Activity activity, MpResultCallback mpResultCallback) {
            this.LIZIZ = intent;
            this.LIZJ = activity;
            this.LIZLLL = mpResultCallback;
        }
    }

    /* loaded from: classes47.dex */
    public static final class h implements OnMpActivityResult {
        public final /* synthetic */ BaseLibDependImpl LIZ;
        public final /* synthetic */ Intent LIZIZ;
        public final /* synthetic */ Activity LIZJ;

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultCancelled(Bundle bundle) {
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultOK() {
            BaseLibDependImpl baseLibDependImpl = this.LIZ;
            Intent intent = this.LIZIZ;
            Activity activity = this.LIZJ;
            baseLibDependImpl.getClass();
            BaseLibDependImpl.LIZIZ(activity, intent);
        }

        public h(Activity activity, Intent intent, BaseLibDependImpl baseLibDependImpl) {
            this.LIZ = baseLibDependImpl;
            this.LIZIZ = intent;
            this.LIZJ = activity;
        }
    }

    /* loaded from: classes47.dex */
    public static final class w implements OnMpActivityResult {
        public final /* synthetic */ BaseLibDependImpl LIZ;
        public final /* synthetic */ Activity LIZIZ;
        public final /* synthetic */ Intent LIZJ;

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultCancelled(Bundle bundle) {
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultOK() {
            this.LIZ.LJIIL(this.LIZIZ, this.LIZJ);
        }

        public w(Activity activity, Intent intent, BaseLibDependImpl baseLibDependImpl) {
            this.LIZ = baseLibDependImpl;
            this.LIZIZ = activity;
            this.LIZJ = intent;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void closeAnchorBaseActivity() {
        MiniAppRedundantServiceImpl.createIMiniAppRedundantServicebyMonsterPlugin(false).closeAnchorBaseActivity();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final int getHostAbiBit() {
        return MiniappLauncherServiceImpl.createMiniappLauncherServicebyMonsterPlugin(false).getHostAbiBit();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final Map<String, String> getLiveRoomInfo() {
        InterfaceC927250a80 interfaceC927250a80LIZIZ = C928880aAd.LIZ.LIZIZ();
        if (interfaceC927250a80LIZIZ != null) {
            return interfaceC927250a80LIZIZ.getCurrentRoomInfo();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void initJsBridge2() {
        MiniappLauncherServiceImpl.createMiniappLauncherServicebyMonsterPlugin(false).initJsBridge2();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean isMainProcess() {
        return ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static final class f implements OnMpActivityResult {
        public final /* synthetic */ Context LIZIZ;
        public final /* synthetic */ Bundle LIZJ;
        public final /* synthetic */ MpResultCallback LIZLLL;

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultCancelled(Bundle bundle) {
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultOK() {
            BaseLibDependImpl baseLibDependImpl = BaseLibDependImpl.this;
            Context context = this.LIZIZ;
            Bundle bundle = this.LIZJ;
            MpResultCallback mpResultCallback = this.LIZLLL;
            baseLibDependImpl.getClass();
            BaseLibDependImpl.LJII(context, bundle, mpResultCallback, "doLogin");
        }

        public f(Context context, Bundle bundle, MpResultCallback mpResultCallback) {
            this.LIZIZ = context;
            this.LIZJ = bundle;
            this.LIZLLL = mpResultCallback;
        }
    }

    /* loaded from: classes47.dex */
    public static final class v implements OnMpActivityResult {
        public final /* synthetic */ OnMpActivityResult LIZ;
        public final /* synthetic */ BaseLibDependImpl LIZIZ;
        public final /* synthetic */ Activity LIZJ;
        public final /* synthetic */ Intent LIZLLL;

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultOK() {
            OnMpActivityResult onMpActivityResult = this.LIZ;
            if (onMpActivityResult != null) {
                onMpActivityResult.onResultOK();
            }
            this.LIZIZ.LIZJ(this.LIZJ, this.LIZLLL, this.LIZ);
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultCancelled(Bundle bundle) {
            OnMpActivityResult onMpActivityResult = this.LIZ;
            if (onMpActivityResult != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("extra_data", "not login");
                bundle2.putBoolean("proxy_result", false);
                bundle2.putInt("err_code", 7001);
                onMpActivityResult.onResultCancelled(bundle2);
            }
        }

        public v(OnMpActivityResult onMpActivityResult, BaseLibDependImpl baseLibDependImpl, Activity activity, Intent intent) {
            this.LIZ = onMpActivityResult;
            this.LIZIZ = baseLibDependImpl;
            this.LIZJ = activity;
            this.LIZLLL = intent;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final String getCookie() {
        BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        CookieManager cookieManager = CookieManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
        return bdpBpeaDeviceInfoService.getCookie(cookieManager, this.LIZJ, "bpea-awemeBDP_baseLibDependImpl_getCookie");
    }

    public static final class d implements OnMpActivityResult {
        public final /* synthetic */ Context LIZIZ;
        public final /* synthetic */ Bundle LIZJ;
        public final /* synthetic */ MpResultCallback LIZLLL;
        public final /* synthetic */ String LJ;

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultCancelled(Bundle bundle) {
        }

        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMpActivityResult
        public final void onResultOK() {
            if (((Boolean) BaseLibDependImpl.this.LIZIZ.getValue()).booleanValue()) {
                BaseLibDependImpl baseLibDependImpl = BaseLibDependImpl.this;
                Context context = this.LIZIZ;
                Bundle bundle = this.LIZJ;
                MpResultCallback mpResultCallback = this.LIZLLL;
                String str = this.LJ;
                baseLibDependImpl.getClass();
                BaseLibDependImpl.LJFF(context, bundle, mpResultCallback, str, "doLogin");
                return;
            }
            BaseLibDependImpl baseLibDependImpl2 = BaseLibDependImpl.this;
            Context context2 = this.LIZIZ;
            Bundle bundle2 = this.LIZJ;
            MpResultCallback mpResultCallback2 = this.LIZLLL;
            String str2 = this.LJ;
            baseLibDependImpl2.getClass();
            BaseLibDependImpl.LJ(context2, bundle2, mpResultCallback2, str2, "doLogin");
        }

        public d(Context context, Bundle bundle, MpResultCallback mpResultCallback, String str) {
            this.LIZIZ = context;
            this.LIZJ = bundle;
            this.LIZLLL = mpResultCallback;
            this.LJ = str;
        }
    }

    public static final class s implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;

        public s(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = this.a;
            int i = this.b;
            Iterator<OnFavoriteMicroAppStatusListener> it = C1HME.LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                OnFavoriteMicroAppStatusListener next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.onFavoriteMicroAppStatusChanged(str, null, i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void initTaskManager() {
        C1018260cUn c1018260cUn = new C1018260cUn();
        ExecutorService iOExecutor = BdpPool.getIOExecutor();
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

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final MpUser getCurMpUser() {
        User curUser;
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        try {
            Intrinsics.checkNotNull(iAccountUserServiceUserService);
            curUser = UserService_extension.getCurUser(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, ""));
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "gcur1mpus", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCurMpUser:UserService#getCurUser occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
            curUser = null;
        }
        MpUser mpUser = new MpUser();
        mpUser.getMpUserFromUser(curUser);
        return mpUser;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean isRecording() {
        try {
            if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).configService().shortVideoConfig().isRecording()) {
                if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().isPublishing()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.bas4", "isrec17", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* loaded from: classes47.dex */
    public static final class n implements IAccountService.ILoginOrLogoutListener {
        public final /* synthetic */ MpLoginOrOutListener a;

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "BaseLibDependImpl";
        }

        public n(MpLoginOrOutListener mpLoginOrOutListener) {
            this.a = mpLoginOrOutListener;
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            boolean z2;
            MpLoginOrOutListener mpLoginOrOutListener = this.a;
            if (i != 3 && i != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            mpLoginOrOutListener.onAccountResult(z2, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final InterfaceC1351250l9s getDetailGameVideoOperator(final AbstractC1023460cdB<Object, Object> abstractC1023460cdB) {
        return new C0Z3R<C410960FxD, BaseListPresenter<C410960FxD>>(abstractC1023460cdB) { // from class: X.0Gst
            @Override // X.C0Z3R, X.InterfaceC1351250l9s
            public final int getPageType(int i2) {
                return i2 + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
            {
                this.mModel = abstractC1023460cdB instanceof C410960FxD ? abstractC1023460cdB : new C410960FxD();
                this.mPresenter = new BaseListPresenter();
            }

            @Override // X.C0Z3R, X.InterfaceC1351250l9s
            public final void request(int i2, FeedParam feedParam, int i3, boolean z) {
                Object microAppId = feedParam.getMicroAppId();
                Object hashTagName = feedParam.getHashTagName();
                int cursor = feedParam.getCursor();
                this.mPresenter.sendRequest(4, microAppId, hashTagName, Integer.valueOf(feedParam.getCount()), Integer.valueOf(cursor));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean addFavoriteMicroAppStatusListener(OnFavoriteMicroAppStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C1HME.LIZ.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void addNpthTags(Map<String, String> codemap) {
        Intrinsics.checkNotNullParameter(codemap, "codemap");
        Npth.addTags(codemap);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void callInBackground(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C0VO9.LIZ(task);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void catchException(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        CrashlyticsWrapper.catchException(exception);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean checkPluginInstalled(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(packageName);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final View createImageView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SimpleDraweeView(context);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void enableStartUpApiWhiteList(boolean z) {
        C783580Uhl.LIZ.getClass();
        C783580Uhl.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void executeInThreadPool(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ThreadPoolHelper.getDefaultExecutor().execute(runnable);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final Intent getChooseMediaIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) MiniAppMediaChooseEmptyActivity.class);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final GidVideoResponse getVideoGid(String aliasId) throws ExecutionException {
        Intrinsics.checkNotNullParameter(aliasId, "aliasId");
        GidVideoResponse videoGid = MicroAppApi.getVideoGid(aliasId);
        Intrinsics.checkNotNullExpressionValue(videoGid, "getVideoGid(...)");
        return videoGid;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void loadLiveSoPlugin(LoadSoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AppBrandLogger.d("loadLiveSoPlugin", new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean removeFavoriteMicroAppStatusListener(OnFavoriteMicroAppStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C1HME.LIZ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void uploadAppbrandVidList(IMpUploadVidCallback iMpUploadVidCallback) {
        AppLog.registerHeaderCustomCallback(new u(AppLog.getIHeaderCustomTimelyCallback(), iMpUploadVidCallback));
    }

    /* loaded from: classes47.dex */
    public static final class i implements InterfaceC2322201FoN {
        @Override // X.InterfaceC2322201FoN
        public final C2322191FoM LIZ(C2322191FoM c2322191FoM) {
            String str;
            if (c2322191FoM != null) {
                str = c2322191FoM.LIZIZ;
            } else {
                str = null;
            }
            Lazy lazy = BlockALog.LIZ;
            if (str != null && (StringsKt__StringsJVMKt.startsWith$default(str, "Timon-", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "HBMonitorSDK_", false, 2, null))) {
                return null;
            }
            return c2322191FoM;
        }
    }

    public static void LJIIIIZZ(Runnable runnable) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseLibDependImpl_runOnUiThread");
        transmitHandler.post(runnable);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void doLogin(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(activity);
            iAccountServiceLIZLLL.login(loginParamBuilder.build());
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final String getPluginNativeLibraryDir(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        int installedVersionInCurrentProcess = iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersionInCurrentProcess(packageName);
        if (installedVersionInCurrentProcess == -1) {
            installedVersionInCurrentProcess = iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersion(packageName);
        }
        String nativeLibraryDir = iPluginServiceCreateIPluginServicebyMonsterPlugin.getNativeLibraryDir(packageName, installedVersionInCurrentProcess);
        if (nativeLibraryDir == null) {
            return "";
        }
        return nativeLibraryDir;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final boolean isBdpOpenType(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return BdpApiUtils.isBdpOpenType(BdpApiUtils.getBdpAppType(str));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void registerLoginOrOutListener(MpLoginOrOutListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountService.LIZLLL().addLoginOrLogoutListener(new n(listener));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final MiniAppUpdateResponse updateMicroAppRecord(JSONObject jsonObj) throws ExecutionException {
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        MiniAppUpdateResponse miniAppUpdateResponseUpdateMicroAppRecord = MicroAppApi.updateMicroAppRecord(GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObj)).getAsJsonObject());
        Intrinsics.checkNotNullExpressionValue(miniAppUpdateResponseUpdateMicroAppRecord, "updateMicroAppRecord(...)");
        return miniAppUpdateResponseUpdateMicroAppRecord;
    }

    /* loaded from: classes41.dex */
    public static final class u implements InterfaceC21652419hn {
        public final /* synthetic */ InterfaceC21652419hn LIZ;
        public final /* synthetic */ IMpUploadVidCallback LIZIZ;

        public u(InterfaceC21652419hn interfaceC21652419hn, IMpUploadVidCallback iMpUploadVidCallback) {
            this.LIZ = interfaceC21652419hn;
            this.LIZIZ = iMpUploadVidCallback;
        }

        @Override // X.InterfaceC21652419hn
        public final void LIZ(JSONObject jSONObject) throws JSONException {
            String appBrandVids;
            InterfaceC21652419hn interfaceC21652419hn = this.LIZ;
            if (interfaceC21652419hn != null) {
                interfaceC21652419hn.LIZ(jSONObject);
            }
            try {
                String strOptString = jSONObject.optString("ab_sdk_version");
                IMpUploadVidCallback iMpUploadVidCallback = this.LIZIZ;
                if (iMpUploadVidCallback != null) {
                    appBrandVids = iMpUploadVidCallback.getAppBrandVids(strOptString);
                } else {
                    appBrandVids = null;
                }
                jSONObject.put("ab_sdk_version", appBrandVids);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$uploadAppbrandVidList$1", "uhea", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final String getServerDeviceId(String str) {
        try {
            return UserService_extension.getServerDeviceId(new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "gser1devid", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getServerDeviceId:UserService#getServerDeviceId occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void unregister(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1810040x5r c1810040x5r = C1810260x6D.LIZ;
        if (((HashMap) c1810040x5r.LIZ).containsKey(type)) {
            ((HashMap) c1810040x5r.LIZ).remove(type);
        }
        if (((HashMap) c1810040x5r.LIZ).isEmpty()) {
            EventBus.getDefault().unregister(c1810040x5r);
        }
    }

    public static final class k<T> implements Callback {
        public final /* synthetic */ MpResultCallback LIZ;
        public final /* synthetic */ String LIZIZ;

        public k(MpResultCallback mpResultCallback, String str) {
            this.LIZ = mpResultCallback;
            this.LIZIZ = str;
        }

        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
        public final void run(Object obj) {
            RelationPanelData relationPanelData = (RelationPanelData) obj;
            MiniGameImExtra miniGameImExtra = new MiniGameImExtra();
            miniGameImExtra.secIds = relationPanelData.getExtra().getStringArray("sec_ids");
            miniGameImExtra.groupIds = relationPanelData.getExtra().getStringArray("group_ids");
            MpResultCallback mpResultCallback = this.LIZ;
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.type(this.LIZIZ);
            builder.extra(miniGameImExtra);
            boolean z = true;
            if (relationPanelData.getShareStatus() != 1) {
                z = false;
            }
            builder.success(z);
            mpResultCallback.onCallBack(builder.build());
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final LoginModel getLoginModel(String str) {
        String str2;
        UrlModel avatarThumb;
        List<String> urlList;
        LoginModel loginModel = new LoginModel();
        if (AccountProxyService.userService() != null) {
            try {
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
                ClientKey clientKey = ClientKey.MicroApp;
                loginModel.isLogin = UserService_extension.isLogin(iAccountUserServiceUserService, new OfgAppIdToken(clientKey, str));
                IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
                Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService2, "userService(...)");
                User curUser = UserService_extension.getCurUser(iAccountUserServiceUserService2, new OfgAppIdToken(clientKey, str));
                if (curUser == null || (avatarThumb = curUser.getAvatarThumb()) == null || (urlList = avatarThumb.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                    str2 = "";
                }
                loginModel.avatarUrl = str2;
                return loginModel;
            } catch (OfgException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "glogmod", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLoginModel:UserService#isLogin occurred ofg exception! err=");
                sb.append(e2);
                BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
            }
        }
        return loginModel;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void initALog(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        ALogConfig.Builder builder = new ALogConfig.Builder(context);
        builder.setMaxDirSize(20971520);
        builder.LJ = 2097152;
        if (BlockALog.getBlockALogDur() > 0) {
            builder.LJIIIIZZ = 4;
        }
        ALogConfig aLogConfigBuild = builder.build();
        ALog.setsPackageClassName(BaseLibDependImpl.class.getCanonicalName());
        if (BlockALog.getBlockALogDur() > 0) {
            ALog.addMessageInterceptor(new i());
        }
        ALog.init(aLogConfigBuild);
        if (TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "local_test_av")) {
            z = true;
        } else {
            z = false;
        }
        ALog.setDebug(z);
    }

    public static final class e<T> implements Callback {
        public final /* synthetic */ String LIZ;
        public final /* synthetic */ String LIZIZ;
        public final /* synthetic */ MpResultCallback LIZJ;
        public final /* synthetic */ int LIZLLL;

        public e(String str, String str2, MpResultCallback mpResultCallback, int i) {
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = mpResultCallback;
            this.LIZLLL = i;
        }

        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
        public final void run(Object obj) {
            List<? extends Object> list;
            Integer numValueOf;
            RelationPanelData relationPanelData = (RelationPanelData) obj;
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.type(this.LIZ);
            if (relationPanelData.getShareStatus() == 1) {
                try {
                    Serializable serializable = relationPanelData.getExtra().getSerializable("selected_contact");
                    Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.Set<*>");
                    list = CollectionsKt___CollectionsKt.toList((Set) serializable);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$enterChooseContact$relationPanelCallback$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get im contact fail, errorMsg = ");
                    sb.append(e.getMessage());
                    BdpLogger.e("BaseLibDependImpl", StringBuilderCache.release(sb));
                    list = null;
                }
                if (list == null || list.isEmpty()) {
                    try {
                        Serializable serializable2 = relationPanelData.getExtra().getSerializable("btn_clicked_contact");
                        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type kotlin.collections.Set<*>");
                        list = CollectionsKt___CollectionsKt.toList((Set) serializable2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$enterChooseContact$relationPanelCallback$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("BaseLibDependImpl", "get im contact fail, errorMsg = " + e2.getMessage());
                    }
                }
                Object[] objArr = new Object[1];
                StringBuilder sb2 = new StringBuilder("send message to ");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb2.append(C0G0D.LJI(numValueOf));
                sb2.append(" contacts through dialog from ");
                sb2.append(this.LIZIZ);
                objArr[0] = sb2.toString();
                BdpLogger.i("BaseLibDependImpl", objArr);
                MpResultCallback mpResultCallback = this.LIZJ;
                builder.success(true);
                builder.message(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ContactShareHelper.INSTANCE.mapAnyToShareResult(list).put("is_friendlist_shown", this.LIZLLL)));
                mpResultCallback.onCallBack(builder.build());
                return;
            }
            if (relationPanelData.getShareStatus() == 3) {
                BdpLogger.i("BaseLibDependImpl", "contact dialog share cancel");
                MpResultCallback mpResultCallback2 = this.LIZJ;
                builder.success(false);
                builder.message(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("is_friendlist_shown", this.LIZLLL)));
                mpResultCallback2.onCallBack(builder.build());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void downloadPlugin(Context context, String pluginName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        m.LIZ(pluginName, false, null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final MicroAppFollowRelation getFollowRelation(String fromToken, long j2) throws ExecutionException {
        Intrinsics.checkNotNullParameter(fromToken, "fromToken");
        MicroAppFollowRelation followRelation = MicroAppApi.getFollowRelation(fromToken, j2);
        Intrinsics.checkNotNullExpressionValue(followRelation, "getFollowRelation(...)");
        return followRelation;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final Dialog getLoadingDialog(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new DmtLoadingDialog(activity, str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final MpBaseResponse mutualFollowUser(long j2, long j3) throws ExecutionException {
        MpBaseResponse mpBaseResponseMutualFollowUser = MicroAppApi.mutualFollowUser(j2, j3);
        Intrinsics.checkNotNullExpressionValue(mpBaseResponseMutualFollowUser, "mutualFollowUser(...)");
        return mpBaseResponseMutualFollowUser;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void copyLink(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null) {
            ShareProxyService.extService().LJJIII(context, str, null);
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f115c1f).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final SharedPreferences getSharedPreferences(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        KevaSpFastAdapter sharedPreferences = KevaSpFastAdapter.getSharedPreferences(context, name, 0, true);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void miniAppToast(Context context, String string) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(string, "string");
        DmtToast.makeNegativeToast(context, string).show();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void preloadAppProcess(int i2, Map<String, String> map) {
        final HashMap map2;
        if (i2 != 0) {
            if (map != null) {
                map2 = new HashMap(map);
            } else {
                map2 = new HashMap();
            }
            map2.put("preload_tech_type", String.valueOf(i2));
            BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.0IcT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).preload(null, map2, null);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void updateMiniAppFavoriteStatus(String str, int i2) {
        BdpThreadUtil.runOnUIThread(new s(str, i2));
        EventBusWrapper.post(new C1341480ku7());
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void uploadAlogHandler(long j2, long j3) {
        ALogConfig aLogConfig = ALog.sConfig;
        if (aLogConfig != null) {
            ApmAgent.activeUploadAlog(aLogConfig.getLogDirPath(), j2, j3, "feedback", t.LIZ);
        }
    }

    public static void LJIIIZ(IMUser iMUser, String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("aweType", 700);
            jSONObject.putOpt("text", str);
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMessageService().LIZIZ(1, iMUser.getUid(), iMUser.getSecUid(), "", 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new LinkedHashMap(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void register(String type, EventBusCallback callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1810040x5r c1810040x5r = C1810260x6D.LIZ;
        ((HashMap) c1810040x5r.LIZ).put(type, callback);
        if (!EventBus.getDefault().isRegistered(c1810040x5r)) {
            EventBus.getDefault().register(c1810040x5r);
        }
    }

    public static void LIZIZ(Activity activity, Intent intent) {
        String stringExtra = intent.getStringExtra("creation_id");
        String stringExtra2 = intent.getStringExtra("micro_app_info");
        String stringExtra3 = intent.getStringExtra("micro_app_title");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        String stringExtra4 = intent.getStringExtra("micro_app_screen_shot_path");
        if (stringExtra4 == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("micro_app_anchor_enable", true);
        EditComposerCompat editComposerCompatEditor = CreationDslKt.editor(new ALambdaS22S2000000_12(stringExtra, stringExtra4, 15));
        PublishComposerCompat publishComposerCompatPublish = CreationDslKt.publish(new ALambdaS2S2010000_12(booleanExtra, stringExtra3, stringExtra2, 1));
        PublishCallback publishCallback = new PublishCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$doImageEditComposer$publishCallback$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "miniapp";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i2, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i2, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f2) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f2);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onFinish(this, result, model);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFinish: result = ");
                sb.append(result);
                BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i2, PublishModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onProgress(this, i2, model);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onProgress: ");
                sb.append(i2);
                BdpLogger.d("BaseLibDependImpl", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            @Deprecated(message = "请使用onStageUpdateV2")
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
            }
        };
        EditCallback editCallback = new EditCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$doImageEditComposer$editCallback$1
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
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNavEditAction: ");
                sb.append(z);
                BdpLogger.d("BaseLibDependImpl", StringBuilderCache.release(sb));
                EditCallback.DefaultImpls.onNavEditAction(this, z);
            }
        };
        com.ss.android.ugc.aweme.services.composer.common.Callback callback = new com.ss.android.ugc.aweme.services.composer.common.Callback();
        callback.setPublishCallback(publishCallback);
        callback.setEditCallback(editCallback);
        Hive.INSTANCE.loadServiceByUser(IComposerService.class, "doImageEditComposer", new ALambdaS171S0400000_9(activity, editComposerCompatEditor, publishComposerCompatPublish, callback, 0));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void preloadMiniApp(String str, Map<String, String> map) {
        HashMap map2;
        SchemaInfo schemaInfo = SchemaInfo.parse(str);
        if (schemaInfo != null) {
            String appId = schemaInfo.getAppId();
            int bdpAppType = BdpApiUtils.getBdpAppType(str);
            if (map != null) {
                map2 = new HashMap(map);
            } else {
                map2 = new HashMap();
            }
            String launchFrom = schemaInfo.getLaunchFrom();
            String location = schemaInfo.getLocation();
            String scene = schemaInfo.getScene();
            String entranceForm = schemaInfo.getEntranceForm();
            String enterFromMerge = schemaInfo.getEnterFromMerge();
            String enterPosition = schemaInfo.getEnterPosition();
            if (scene == null) {
                scene = "0";
            }
            map2.put(Scene.SCENE_SERVICE, scene);
            map2.put("launch_from", launchFrom);
            map2.put("location", location);
            map2.put("entrance_form", entranceForm);
            map2.put("enter_from_merge", enterFromMerge);
            map2.put("enter_position", enterPosition);
            map2.put("schema", str);
            com.ss.android.ugc.aweme.miniapp_impl.utils.a.LIZ(bdpAppType, appId, map2);
        }
    }

    public final void LJIIL(Activity activity, Intent intent) {
        MicroAppModel microAppModel = (MicroAppModel) GsonUtil.fromJson(intent.getStringExtra("micro_app_info"), MicroAppModel.class);
        MiniAppConfig miniAppConfig = new MiniAppConfig();
        miniAppConfig.setAppClass(intent.getSerializableExtra("micro_app_class"));
        miniAppConfig.setAppInfo(microAppModel);
        miniAppConfig.setStickerId(intent.getStringExtra("sticker_id"));
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.creationId(intent.getStringExtra("creation_id"));
        builder.translationType(3);
        builder.miniAppConfig(miniAppConfig);
        builder.shootWay("mp_record");
        builder.publishNoLanding(Boolean.TRUE);
        JSONObject jSONObject = new JSONObject(microAppModel.getExtra());
        builder.contributionHotSpot(jSONObject.optString("related_hot_sentence"));
        if (TextUtils.isEmpty(miniAppConfig.getStickerId())) {
            String strOptString = jSONObject.optString("musicId");
            String strOptString2 = jSONObject.optString("challengeId");
            String strOptString3 = jSONObject.optString("stickerId");
            if (!TextUtils.isEmpty(strOptString)) {
                Intrinsics.checkNotNull(strOptString);
                builder.autoUseMusic(strOptString);
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                builder.challengeId(strOptString2);
            }
            if (!TextUtils.isEmpty(strOptString3)) {
                builder.autoUseSticker(strOptString3);
            }
        }
        AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
        asyncService.withDialog(activity);
        asyncService.execute(new ALambdaS106S0400000_28(activity, builder, microAppModel, this, 4)).onFailure(new ALambdaS885S0100000_1(activity, 219));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0078 A[PHI: r10
      0x0078: PHI (r10v3 android.content.Context) = (r10v2 android.content.Context), (r10v6 android.content.Context) binds: [B:20:0x0067, B:22:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091 A[PHI: r10
      0x0091: PHI (r10v4 android.content.Context) = (r10v3 android.content.Context), (r10v5 android.content.Context) binds: [B:24:0x007e, B:26:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean openAdLandPage(android.content.Context r24, org.json.JSONObject r25) throws org.json.JSONException {
        /*
            r23 = this;
            r9 = 0
            r10 = r24
            if (r10 != 0) goto L6
            return r9
        L6:
            if (r25 != 0) goto L9
            return r9
        L9:
            com.ss.android.ugc.aweme.miniapp_api.model.AdParamsModel r6 = com.ss.android.ugc.aweme.miniapp_api.model.AdParamsModel.fromJson(r25)
            java.lang.String r5 = r6.logExtra
            long r0 = r6.cid
            java.lang.String r2 = r6.eventTag
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lbf
            java.lang.String r4 = r6.eventTag
        L1b:
            org.json.JSONObject r7 = r6.extra
            if (r7 != 0) goto L33
            java.lang.String r2 = "lynx_landing_page"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto Lbc
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r3 = "vessel"
            java.lang.String r2 = "microapp"
            r7.put(r3, r2)
        L33:
            java.lang.String r8 = r6.quickAppUrl
            java.lang.String r3 = r6.downloadUrl
            java.lang.String r2 = r6.openUrl
            r22 = r7
            r10 = r10
            r11 = r8
            r12 = r4
            r13 = r0
            r15 = r5
            r16 = r7
            r17 = r3
            r18 = r2
            boolean r2 = X.C12KF.LJFF(r10, r11, r12, r13, r15, r16, r17, r18)
            if (r2 != 0) goto L8f
            java.lang.String r3 = r6.openUrl
            java.lang.String r2 = r6.downloadUrl
            r10 = r10
            r11 = r3
            r12 = r4
            r13 = r0
            r15 = r5
            r16 = r7
            r17 = r2
            r18 = r3
            boolean r2 = X.C12KF.LJFF(r10, r11, r12, r13, r15, r16, r17, r18)
            if (r2 != 0) goto L8f
            java.lang.String r2 = r6.quickAppUrl
            boolean r2 = X.C12KF.LIZIZ(r2)
            if (r2 != 0) goto L78
            java.lang.String r2 = r6.quickAppUrl
            r10 = r10
            r11 = r2
            r12 = r4
            r13 = r5
            r14 = r0
            r16 = r7
            boolean r2 = X.C12KF.LJII(r10, r11, r12, r13, r14, r16)
            if (r2 != 0) goto L8f
        L78:
            java.lang.String r2 = r6.openUrl
            boolean r2 = X.C12KF.LIZIZ(r2)
            if (r2 != 0) goto L91
            java.lang.String r2 = r6.openUrl
            r10 = r10
            r11 = r2
            r12 = r4
            r13 = r5
            r14 = r0
            r16 = r7
            boolean r2 = X.C12KF.LJII(r10, r11, r12, r13, r14, r16)
            if (r2 == 0) goto L91
        L8f:
            r9 = 1
        L90:
            return r9
        L91:
            java.lang.String r3 = r6.microAppUrl
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r25)
            boolean r2 = X.C12KF.LJI(r10, r3, r7, r2, r4)
            if (r2 != 0) goto L8f
            java.lang.String r11 = r6.webUrl
            java.lang.String r12 = r6.webTitle
            java.lang.String r13 = r6.downloadUrl
            java.lang.String r14 = r6.packageName
            java.lang.String r15 = r6.appName
            int r3 = r6.downloadMode
            int r2 = r6.autoOpen
            r21 = r5
            r19 = r0
            r17 = r2
            r18 = r4
            r16 = r3
            boolean r0 = X.C12KF.LJ(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r21, r22)
            if (r0 == 0) goto L90
            goto L8f
        Lbc:
            r7 = 0
            goto L33
        Lbf:
            java.lang.String r4 = "videodetail_ad"
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl.openAdLandPage(android.content.Context, org.json.JSONObject):boolean");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void videoCut(Activity activity, Intent intent) {
        String stringExtra;
        Serializable serializableExtra;
        boolean booleanExtra;
        String stringExtra2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        String stringExtra3 = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("micro_app_info");
        } else {
            stringExtra = null;
        }
        MicroAppModel microAppModel = (MicroAppModel) GsonUtil.fromJson(stringExtra, MicroAppModel.class);
        Bundle bundle = new Bundle();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("micro_app_class");
        } else {
            serializableExtra = null;
        }
        bundle.putSerializable("micro_app_class", serializableExtra);
        bundle.putSerializable("micro_app_info", microAppModel);
        bundle.putBoolean("extra_cross_process", true);
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("extra_cross_process_boolean_extra", false);
        } else {
            booleanExtra = false;
        }
        bundle.putBoolean("extra_cross_process_boolean_extra", booleanExtra);
        if (BdpApiUtils.isMicroGameSchema(microAppModel.getSchema())) {
            bundle.putBoolean("is_minigame", true);
        }
        try {
            bundle.putString("extra_game_launch_from", new JSONObject(microAppModel.getExtra()).optString("extra_game_launch_from"));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "vicut", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("BaseLibDependImpl", e2);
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
        }
        Intrinsics.checkNotNull(stringExtra3);
        VideoMedia videoMedia = new VideoMedia(stringExtra3);
        videoMedia.setExtraBundle(bundle);
        builder.mediaInfo(videoMedia);
        builder.requestCode(1);
        AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
        asyncService.withDialog(activity);
        asyncService.execute(new ALambdaS106S0400000_28(activity, builder, microAppModel, this, 3)).onFailure(new ALambdaS885S0100000_1(activity, 218));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void preloadMiniApp(String str, int i2, Map<String, String> map) {
        com.ss.android.ugc.aweme.miniapp_impl.utils.a.LIZ(i2, str, map);
    }

    public static final class b implements IAccountService.OnLoginAndLogoutResult {
        public final /* synthetic */ ILoginListener a;

        public b(ILoginListener iLoginListener) {
            this.a = iLoginListener;
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
        public final void onResult(int i, int i2, Object obj) {
            ILoginListener iLoginListener = this.a;
            if (iLoginListener != null) {
                iLoginListener.onResult(i, i2, obj);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void appLogMisc(Context context, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppLog.recordMiscLog(context, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void log(int i2, String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(i2, str, msg);
    }

    public static void LJI(boolean z, String str, MpResultCallback mpResultCallback) {
        MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
        builder.message(str);
        builder.success(z);
        mpResultCallback.onCallBack(builder.build());
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final Dialog getDouyinContactDialog(Context context, Function0<Unit> onConfirmListener, Function0<Unit> onRefuseListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onConfirmListener, "onConfirmListener");
        Intrinsics.checkNotNullParameter(onRefuseListener, "onRefuseListener");
        InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ("mini_app");
        return interfaceC19333710dgLIZ.LIZLLL(context, c1146250fpE.LIZ(), new g(onRefuseListener, onConfirmListener));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void initMiniAppNpth(Application application, String miniAppSdkVersion, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(miniAppSdkVersion, "miniAppSdkVersion");
        Npth.initMiniApp(application, new com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.j(application), 2033, miniAppSdkVersion);
        Npth.addTags(map);
        Npth.addAttachUserData(new com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.c(map), CrashType.ALL);
        MiniappLauncherServiceImpl.createMiniappLauncherServicebyMonsterPlugin(false).gmsCrashHandlerInit();
        MiniappLauncherServiceImpl.createMiniappLauncherServicebyMonsterPlugin(false).registerException();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void setRadius(Context context, View view, float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        DraweeView draweeView = (DraweeView) view;
        if (f2 > 0.0f) {
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setCornersRadius(f2);
            GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(context.getResources()).build();
            genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
            draweeView.setHierarchy(genericDraweeHierarchyBuild);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void imageEditComposer(Activity activity, Intent intent, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent == null) {
            return;
        }
        try {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
            if (UserService_extension.isLogin(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, str))) {
                LIZIZ(activity, intent);
                return;
            }
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "imedcom6", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imageEditComposer:UserService#isLogin occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
        showLogin(activity, "", "", new h(activity, intent, this), str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void initUCNpth(Application application, int i2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(application, "application");
        String.valueOf(i2);
        Npth.init(application, new com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.j(application), true, true, true);
        HashMap map2 = new HashMap();
        map2.put("aid", 6666);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        map2.put("version_code", Long.valueOf(appContextManager.getVersionCode()));
        map2.put("update_version_code", Long.valueOf(appContextManager.getUpdateVersionCode()));
        map2.put("channel", appContextManager.getChannel());
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor != null) {
            appMonitor.setMPParams(map2);
        }
        Npth.addTags(map);
        Npth.setAttachUserData(new com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.d(map), CrashType.ALL);
        NativeBridge.LJIIJ();
        MiniappLauncherServiceImpl.createMiniappLauncherServicebyMonsterPlugin(false).gmsCrashHandlerInit();
        MiniappLauncherServiceImpl.createMiniappLauncherServicebyMonsterPlugin(false).registerException();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void videoRecord(Activity activity, Intent inputIntent, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(inputIntent, "inputIntent");
        try {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
            if (UserService_extension.isLogin(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, str))) {
                LJIIL(activity, inputIntent);
                return;
            }
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "virec", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoRecord:UserService#isLogin occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
        showLogin(activity, "", "", new w(activity, inputIntent, this), str);
    }

    public final void LIZ(Activity activity, Intent intent, MpResultCallback mpResultCallback) throws JSONException {
        MainProcessProxyParam mainProcessProxyParam;
        CutSameParam cutSameParam;
        Serializable serializableExtra = intent.getSerializableExtra("main_process_param");
        if (serializableExtra instanceof MainProcessProxyParam) {
            mainProcessProxyParam = (MainProcessProxyParam) serializableExtra;
        } else {
            mainProcessProxyParam = null;
        }
        MicroAppModel microAppModel = (MicroAppModel) GsonUtil.fromJson(intent.getStringExtra("micro_app_info"), MicroAppModel.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("micro_app_class", intent.getSerializableExtra("micro_app_class"));
        bundle.putSerializable("micro_app_info", microAppModel);
        bundle.putBoolean("extra_cross_process", true);
        bundle.putBoolean("extra_cross_process_boolean_extra", intent.getBooleanExtra("extra_cross_process_boolean_extra", false));
        if (BdpApiUtils.isMicroGameSchema(microAppModel.getSchema())) {
            bundle.putInt("template_source", 5);
        } else {
            bundle.putInt("template_source", 4);
        }
        String stringExtra = intent.getStringExtra("creation_id");
        if (!TextUtils.isEmpty(stringExtra)) {
            bundle.putString("creation_id", stringExtra);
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
            String stringExtra2 = intent.getStringExtra("creation_id");
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.creationId(stringExtra2);
            InterfaceC1340650ksm interfaceC1340650ksmLJII = ShareProxyService.extService().LJII(activity, 6, builder.build());
            this.LIZ = interfaceC1340650ksmLJII;
            if (interfaceC1340650ksmLJII != null) {
                try {
                    VideoService_extension.enterDetailOrCut(interfaceC1340650ksmLJII, cutSameParam.getId(), cutSameParam.getMaterialFilePathList(), 0, "miniapp", "miniapp", bundle, mpResultCallback, new OfgAppIdToken(ClientKey.MicroApp, microAppModel.getAppId()));
                } catch (OfgException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "docutsam", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                }
            }
            if (this.LIZ == null) {
                return;
            }
            Intrinsics.checkNotNull(microAppModel);
            LJIIJJI("", "mv_mini_app", "mv_mini_app", microAppModel);
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00cf: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:46:? (LINE:50725071), block:B:38:0x00cf */
    public final void LIZJ(Activity activity, Intent intent, final OnMpActivityResult onMpActivityResult) {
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
                    LIZLLL(activity, intent, videoComposer, iExternalService);
                } else {
                    iExternalService.abilityService().infoService().importLegal(activity, path, false, -1, 0, new ALambdaS79S0500000_50(this, activity, intent, videoComposer, iExternalService, 1), new Function4<String, Long, Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$doVideoComposer$1$1$3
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "dovicom6", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doVideoComposer：");
            sb.append(e2.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            if (onMpActivityResult2 != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("extra_data", strRelease);
                bundle2.putBoolean("proxy_result", false);
                onMpActivityResult2.onResultCancelled(bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, org.json.JSONObject] */
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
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
            LJI(false, "params error step 1", callback);
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                string2 = extras.getString(MiPushMessage.KEY_EXTRA);
            }
            objectRef.element = new JSONObject(string2);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "senme", "java/lang/Exception", ProfileManager.VERSION);
        }
        T t2 = objectRef.element;
        if (t2 == 0) {
            LJI(false, "params error step 2", callback);
        } else {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactService().LJJJJZI("", ((JSONObject) t2).optString("sec_uid"), "mini_minigame", true, new ALambdaS40S0500000_42(this, (BaseLibDependImpl) context, (Context) sharePackage, (SharePackage) objectRef, (Ref.ObjectRef<JSONObject>) callback, (MpResultCallback) 3));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void addMiniAppAnchorEvent(String str, String str2, String str3, Function2<? super Boolean, ? super String, Unit> callLoadingFinish) {
        Intrinsics.checkNotNullParameter(callLoadingFinish, "callLoadingFinish");
        MiniAppRedundantServiceImpl.createIMiniAppRedundantServicebyMonsterPlugin(false).addMiniAppAnchorEvent(str, str2, str3, callLoadingFinish);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void track(String str, List<String> list, Long l, String str2) {
        if (str == null) {
            return;
        }
        C21400218iD.LJIIIIZZ().track(str, list, l, str2);
    }

    public static void LIZLLL(Activity activity, Intent intent, VideoComposer videoComposer, IExternalService externalService) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(externalService, "externalService");
        IVideoComposerService.DefaultImpls.preview$default(externalService.videoComposerService(), activity, videoComposer, new ALambdaS912S0100000_28(intent, 233), null, 8, null);
    }

    public static void LJIIJ(String str, String str2, String str3, MicroAppModel microAppModel) {
        try {
            ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().anchorMonitoringMobForMicroApp(str, str2, str3, microAppModel, "start_tool");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.bas4", "sttoom", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void bindLoginService(Activity activity, String var2, Bundle bundle, ILoginListener listener) {
        IBindService iBindServiceBindService;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(var2, "var2");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (iBindServiceBindService = iAccountServiceLIZLLL.bindService()) != null) {
            ((C0VMG) iBindServiceBindService).LIZIZ(activity, var2, null, new b(listener));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void enterChooseContactDialog(Context context, Bundle bundle, MpResultCallback callback, String appid) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(appid, "appid");
        if (!C2244541CmP.LIZIZ()) {
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                showLogin(activity, "", "", new f(context, bundle, callback), appid);
                return;
            }
            return;
        }
        LJII(context, bundle, callback, null);
    }

    public static void LJII(Context context, Bundle bundle, MpResultCallback mpResultCallback, String str) {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        SharePackage sharePackage = (SharePackage) bundle.getParcelable("share_package");
        k kVar = new k(mpResultCallback, str);
        OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId());
        try {
            Intrinsics.checkNotNull(iIMServiceCreateIIMServicebyMonsterPlugin);
            ImService_extension.enterChooseContactCrossProcess(iIMServiceCreateIIMServicebyMonsterPlugin, context, sharePackage, "mini_game", null, false, kVar, ofgAppIdToken);
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "opcon17di", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.type("OfgException");
            builder.extra(e2.getMessage());
            builder.success(false);
            mpResultCallback.onCallBack(builder.build());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterChooseContact error appid:");
            sb.append(e2.getMessage());
            BdpLogger.e("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void boltsCall(long j2, CallInBackgroundCallback callInBackgroundCallback, ContinueCallback continueCallback, boolean z) {
        Intrinsics.checkNotNullParameter(callInBackgroundCallback, "callInBackgroundCallback");
        Intrinsics.checkNotNullParameter(continueCallback, "continueCallback");
        if (z) {
            Task.delay(j2);
            Task.callInBackground(new ACallableS437S0100000_51(callInBackgroundCallback, 6)).continueWith(new AContinuationS695S0100000_51(continueCallback, 9), Task.UI_THREAD_EXECUTOR);
        } else {
            if (j2 > 0) {
                Task<Void> taskDelay = Task.delay(j2);
                AContinuationS695S0100000_51 aContinuationS695S0100000_51 = new AContinuationS695S0100000_51(callInBackgroundCallback, 7);
                ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
                taskDelay.continueWith(aContinuationS695S0100000_51, executorService).continueWith(new AContinuationS695S0100000_51(continueCallback, 8), executorService);
                return;
            }
            Task.callInBackground(new ACallableS437S0100000_51(callInBackgroundCallback, 7)).continueWith(new AContinuationS695S0100000_51(continueCallback, 10));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void cutSame(Activity activity, Intent intent, MpResultCallback callback, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (intent == null) {
            return;
        }
        try {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
            if (UserService_extension.isLogin(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, str))) {
                LIZ(activity, intent, callback);
                return;
            }
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "cutsam", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cutSame:UserService#isLogin occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
        showLogin(activity, "", "", new c(intent, activity, callback), str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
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

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void videoComposer(Activity activity, Intent intent, OnMpActivityResult onMpActivityResult, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
            if (UserService_extension.isLogin(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, str))) {
                LIZJ(activity, intent, onMpActivityResult);
                return;
            }
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "vicom6", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoComposer:UserService#isLogin occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
        showLogin(activity, "", "", new v(onMpActivityResult, this, activity, intent), str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void enterChooseContact(Context context, Bundle bundle, MpResultCallback callback, String str) {
        boolean zIsLogin;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
            zIsLogin = UserService_extension.isLogin(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "enchocon17", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterChooseContact:UserService#isLogin occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
            zIsLogin = false;
        }
        if (!zIsLogin) {
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                showLogin(activity, "", "", new d(context, bundle, callback, str), str);
                return;
            }
            return;
        }
        if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            LJFF(context, bundle, callback, str, null);
        } else {
            LJ(context, bundle, callback, str, null);
        }
    }

    public static void LJIIJJI(String str, String str2, String str3, MicroAppModel microAppModel) throws JSONException {
        JSONObject jSONObject;
        int i2;
        Iterator<String> itKeys;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "c.s.a.u.aw.min.dep1.bas4";
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("createId", str);
        eventJsonBuilderNewBuilder.addValuePair("shoot_way", str3);
        eventJsonBuilderNewBuilder.addValuePair("enter_from", str2);
        try {
            jSONObject = new JSONObject(microAppModel.getExtra());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "sttoomo", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("anchor");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        boolean z = true;
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("show", true);
        String strOptString = jSONObject.optString("mission_id");
        if (strOptString != null && strOptString.length() != 0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        if (zOptBoolean) {
            Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("miniapp_common_anchor_allowlist", String[].class, null);
            int iOptInt = jSONObjectOptJSONObject.optInt("businessType", -1);
            if (objArr == null || !ArraysKt___ArraysKt.contains((String[]) objArr, microAppModel.getAppId())) {
                z = false;
            }
            if (z && iOptInt != -1) {
                try {
                    JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(microAppModel);
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("anchorContent");
                    if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObjectAnyToJSONObject.put(next, jSONObjectOptJSONObject2.opt(next));
                        }
                    }
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAnyToJSONObject);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "sttoomo", "java/lang/Exception", ProfileManager.VERSION);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                eventJsonBuilderNewBuilder.addValuePair("anchor_id", jSONObjectOptJSONObject.optString("anchorId"));
                eventJsonBuilderNewBuilder.addValuePair("anchor_business_type", Integer.valueOf(iOptInt));
                eventJsonBuilderNewBuilder.addValuePair("anchor_content", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                eventJsonBuilderNewBuilder.addValuePair("anchor_source", Integer.valueOf(i2));
            } else {
                eventJsonBuilderNewBuilder.addValuePair("anchor_business_type", Integer.valueOf(AnchorBusinessType.MICRO_APP.getTYPE()));
                eventJsonBuilderNewBuilder.addValuePair("anchor_content", GsonProtectorUtils.toJson(new Gson(), microAppModel));
                eventJsonBuilderNewBuilder.addValuePair("anchor_source", Integer.valueOf(i2));
            }
        }
        TerminalMonitor.monitorStatusRate("anchor_monitor_start", 0, eventJsonBuilderNewBuilder.build());
    }

    public static void LJFF(final Context context, final Bundle bundle, final MpResultCallback mpResultCallback, final String str, final String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChooseContactV2, appId = ");
        sb.append(str);
        sb.append(", type = ");
        sb.append(str2);
        BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        String str3 = "";
        final String string = bundle.getString("enter_from", "");
        ClientKey clientKey = ClientKey.MicroApp;
        if (str != null) {
            str3 = str;
        }
        final OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(clientKey, str3);
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$enterChooseContactV2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int size;
                final int i2 = 1;
                try {
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    Intrinsics.checkNotNullExpressionValue(iIMServiceCreateIIMServicebyMonsterPlugin, "getService(...)");
                    List<IMUser> allFriends = ImService_extension.getAllFriends(iIMServiceCreateIIMServicebyMonsterPlugin, ofgAppIdToken);
                    if (allFriends != null) {
                        size = allFriends.size();
                    } else {
                        size = 1;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("enterChooseContact, count = ");
                    sb2.append(size);
                    BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb2));
                    if (size <= 1) {
                        i2 = 0;
                    }
                } catch (OfgException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$enterChooseContactV2$1", "inv1", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    BdpLogger.w("BaseLibDependImpl", "enterChooseContact, error ", e2);
                    i2 = 0;
                }
                final Bundle bundle2 = bundle;
                final String str4 = string;
                final String str5 = str;
                final Context context2 = context;
                final MpResultCallback mpResultCallback2 = mpResultCallback;
                final String str6 = str2;
                BdpPool.runOnMain(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$enterChooseContactV2$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        a aVar = new a(str6, str4, mpResultCallback2, i2);
                        SharePackage sharePackage = (SharePackage) bundle2.getParcelable("share_package");
                        try {
                            IIMService iIMServiceCreateIIMServicebyMonsterPlugin2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                            Intrinsics.checkNotNullExpressionValue(iIMServiceCreateIIMServicebyMonsterPlugin2, "getService(...)");
                            boolean zAreEqual = Intrinsics.areEqual(str4, "mp_more_selected_friendlist_reward_ad");
                            ClientKey clientKey2 = ClientKey.MicroApp;
                            String str7 = str5;
                            if (str7 == null) {
                                str7 = "";
                            }
                            ImService_extension.enterChooseContactCrossProcess(iIMServiceCreateIIMServicebyMonsterPlugin2, context2, sharePackage, str4, null, zAreEqual, aVar, new OfgAppIdToken(clientKey2, str7));
                        } catch (OfgException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$enterChooseContactV2$1$1", "inv1", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                            MpResultCallback mpResultCallback3 = mpResultCallback2;
                            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                            builder.success(false);
                            mpResultCallback3.onCallBack(builder.build());
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl$enterChooseContactV2$1$1$a */
                    public static final class a<T> implements Callback {
                        public final /* synthetic */ String LIZ;
                        public final /* synthetic */ String LIZIZ;
                        public final /* synthetic */ MpResultCallback LIZJ;
                        public final /* synthetic */ int LIZLLL;

                        public a(String str, String str2, MpResultCallback mpResultCallback, int i) {
                            this.LIZ = str;
                            this.LIZIZ = str2;
                            this.LIZJ = mpResultCallback;
                            this.LIZLLL = i;
                        }

                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj) {
                            List<? extends Object> list;
                            Integer numValueOf;
                            RelationPanelData relationPanelData = (RelationPanelData) obj;
                            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                            builder.type(this.LIZ);
                            if (relationPanelData.getShareStatus() == 1) {
                                try {
                                    Serializable serializable = relationPanelData.getExtra().getSerializable("selected_contact");
                                    Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.Set<*>");
                                    list = CollectionsKt___CollectionsKt.toList((Set) serializable);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$enterChooseContactV2$1$1$relationPanelCallback$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("get im contact fail, errorMsg = ");
                                    sb.append(e.getMessage());
                                    BdpLogger.e("BaseLibDependImpl", StringBuilderCache.release(sb));
                                    list = null;
                                }
                                if (list == null || list.isEmpty()) {
                                    try {
                                        Serializable serializable2 = relationPanelData.getExtra().getSerializable("btn_clicked_contact");
                                        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type kotlin.collections.Set<*>");
                                        list = CollectionsKt___CollectionsKt.toList((Set) serializable2);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.BaseLibDependImpl$enterChooseContactV2$1$1$relationPanelCallback$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        BdpLogger.e("BaseLibDependImpl", "get im contact fail, errorMsg = " + e2.getMessage());
                                    }
                                }
                                Object[] objArr = new Object[1];
                                StringBuilder sb2 = new StringBuilder("send message to ");
                                if (list != null) {
                                    numValueOf = Integer.valueOf(list.size());
                                } else {
                                    numValueOf = null;
                                }
                                sb2.append(C0G0D.LJI(numValueOf));
                                sb2.append(" contacts through dialog from ");
                                sb2.append(this.LIZIZ);
                                objArr[0] = sb2.toString();
                                BdpLogger.i("BaseLibDependImpl", objArr);
                                MpResultCallback mpResultCallback = this.LIZJ;
                                builder.success(true);
                                builder.message(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ContactShareHelper.INSTANCE.mapAnyToShareResult(list).put("is_friendlist_shown", this.LIZLLL)));
                                mpResultCallback.onCallBack(builder.build());
                                return;
                            }
                            if (relationPanelData.getShareStatus() == 3) {
                                BdpLogger.i("BaseLibDependImpl", "contact dialog share cancel");
                                MpResultCallback mpResultCallback2 = this.LIZJ;
                                builder.success(false);
                                builder.message(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("is_friendlist_shown", this.LIZLLL)));
                                mpResultCallback2.onCallBack(builder.build());
                            }
                        }
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void openMicroAppDialogFromQrCodeShare(Activity activity, ShareInfoResp.Data shareData, String code, String channel, Map<String, String> sceneMap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sceneMap, "sceneMap");
        MicroAppDialog.b bVar = new MicroAppDialog.b();
        bVar.LIZ = shareData.appInfo.name;
        bVar.LJFF = null;
        bVar.LIZIZ = shareData.shareInfo.title;
        bVar.LJI = null;
        bVar.LIZLLL = activity.getString(R.string.__res_0x7f110cca);
        bVar.LJII = null;
        bVar.LJ = activity.getString(R.string.__res_0x7f110e8e);
        bVar.LJIIIIZZ = null;
        bVar.LIZJ = shareData.appInfo.icon;
        MicroAppDialog microAppDialog = new MicroAppDialog(activity);
        microAppDialog.setBuilder(bVar);
        microAppDialog.setLeftButtonListener(new ACListenerS40S0100000_2(microAppDialog, 3136));
        microAppDialog.setRightButtonListener(new ACListenerS3S2300000_21(code, sceneMap, channel, activity, microAppDialog, 0));
        microAppDialog.setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(microAppDialog);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void showLogin(Activity activity, String enterFrom, String enterMethod, OnMpActivityResult callback, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            UserService_extension.showLogin(activity, enterFrom, "click_mp", null, new p(callback), new OfgAppIdToken(ClientKey.MicroApp, str));
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "slog", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showLogin:UserService#showLogin occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void showMutualFollowUserDialog(Activity activity, MicroAppFollowRelation relation, long j2, View.OnClickListener leftButtonListener, View.OnClickListener rightButtonListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(relation, "relation");
        Intrinsics.checkNotNullParameter(leftButtonListener, "leftButtonListener");
        Intrinsics.checkNotNullParameter(rightButtonListener, "rightButtonListener");
        MicroAppDialog.c cVar = new MicroAppDialog.c(true, -1);
        MicroAppDialog.c cVar2 = new MicroAppDialog.c(false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#c0161823"));
        MicroAppDialog.b bVar = new MicroAppDialog.b();
        bVar.LIZ = activity.getString(R.string.__res_0x7f1131c5);
        bVar.LJFF = cVar;
        bVar.LIZIZ = activity.getString(R.string.__res_0x7f110d22);
        bVar.LJI = cVar2;
        bVar.LIZLLL = activity.getString(R.string.__res_0x7f110cca);
        bVar.LJII = null;
        bVar.LJ = activity.getString(R.string.__res_0x7f1186f3);
        bVar.LJIIIIZZ = cVar;
        bVar.LJIIIZ = false;
        MicroAppDialog microAppDialog = new MicroAppDialog(activity);
        microAppDialog.setBuilder(bVar);
        microAppDialog.setLeftButtonListener(new ACListenerS16S0200000_2(leftButtonListener, microAppDialog, 786));
        microAppDialog.setRightButtonListener(new ACListenerS16S0200000_2(rightButtonListener, microAppDialog, 787));
        microAppDialog.setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(microAppDialog);
    }

    public static void LJ(Context context, Bundle bundle, MpResultCallback mpResultCallback, String str, String str2) {
        String str3;
        int i2;
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChooseContact, appId = ");
        sb.append(str);
        sb.append(", type = ");
        sb.append(str2);
        BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb));
        String str4 = "";
        String string = bundle.getString("enter_from", "");
        ClientKey clientKey = ClientKey.MicroApp;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(clientKey, str3);
        try {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            Intrinsics.checkNotNullExpressionValue(iIMServiceCreateIIMServicebyMonsterPlugin, "getService(...)");
            List<IMUser> allFriends = ImService_extension.getAllFriends(iIMServiceCreateIIMServicebyMonsterPlugin, ofgAppIdToken);
            if (allFriends != null) {
                size = allFriends.size();
            } else {
                size = 1;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enterChooseContact, count = ");
            sb2.append(size);
            BdpLogger.i("BaseLibDependImpl", StringBuilderCache.release(sb2));
            i2 = 1;
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.bas4", "enchocon17", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            BdpLogger.w("BaseLibDependImpl", "enterChooseContact, error ", e2);
        }
        if (size <= 1) {
            i2 = 0;
        }
        e eVar = new e(str2, string, mpResultCallback, i2);
        SharePackage sharePackage = (SharePackage) bundle.getParcelable("share_package");
        try {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            Intrinsics.checkNotNullExpressionValue(iIMServiceCreateIIMServicebyMonsterPlugin2, "getService(...)");
            boolean zAreEqual = Intrinsics.areEqual(string, "mp_more_selected_friendlist_reward_ad");
            ClientKey clientKey2 = ClientKey.MicroApp;
            if (str != null) {
                str4 = str;
            }
            ImService_extension.enterChooseContactCrossProcess(iIMServiceCreateIIMServicebyMonsterPlugin2, context, sharePackage, string, null, zAreEqual, eVar, new OfgAppIdToken(clientKey2, str4));
        } catch (OfgException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.dep1.bas4", "enchocon17", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.success(false);
            mpResultCallback.onCallBack(builder.build());
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void gameVideoHandle(String type, String microAppId, String hashTagName, int i2, MpResultCallback mpResultCallback) {
        long cursor;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(microAppId, "microAppId");
        Intrinsics.checkNotNullParameter(hashTagName, "hashTagName");
        com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.n nVar = n.a.LIZ;
        nVar.getClass();
        if (TextUtils.equals("fetch_video", type)) {
            if (!TextUtils.equals(nVar.LIZJ, microAppId)) {
                nVar.LIZ = null;
                nVar.LIZIZ = null;
                nVar.LIZJ = microAppId;
            }
            if (!TextUtils.equals(nVar.LIZLLL, hashTagName)) {
                nVar.LIZ = null;
                nVar.LIZIZ = null;
                nVar.LIZLLL = hashTagName;
            }
            if (nVar.LIZ == null) {
                nVar.LIZ = new C410960FxD();
            }
            if (nVar.LIZIZ == null) {
                nVar.LIZIZ = new BaseListPresenter();
            }
            nVar.LIZIZ.bindModel(nVar.LIZ);
            FeedItemList data = nVar.LIZ.getData();
            if (data != null) {
                cursor = data.getCursor();
            } else {
                cursor = 0;
            }
            if (nVar.LIZ.isHasMore() || cursor == 0) {
                nVar.LIZIZ.sendRequest(4, microAppId, hashTagName, Long.valueOf(cursor), 10);
                return;
            }
            return;
        }
        if (!TextUtils.equals("open_video", type)) {
            return;
        }
        List<Aweme> items = nVar.LIZ.getItems();
        if (i2 < 0 || i2 >= items.size() || CollectionUtils.isEmpty(items)) {
            return;
        }
        String aid = items.get(i2).getAid();
        MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
        builder.message(aid);
        mpResultCallback.onCallBack(builder.build());
        C562600LvD.LIZ = nVar.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void setRadius(Context context, View view, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadii(f2, f3, f4, f5);
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) view).getHierarchy();
        if (genericDraweeHierarchy != null) {
            genericDraweeHierarchy.setRoundingParams(roundingParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend
    public final void setUrl(Context context, View view, String url, int i2, int i3, MpImageLoadCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        o oVar = new o(callback, this, context, view, url, i2, i3);
        ImageRequest imageRequestFromUri = ImageRequest.fromUri(url);
        Fresco.getImagePipeline().fetchDecodedImage(imageRequestFromUri, oVar).subscribe(new com.ss.android.ugc.aweme.miniapp_impl.dependImpl.c(this, oVar), CallerThreadExecutor.getInstance());
        DraweeHolder draweeHolderCreate = DraweeHolder.create(new GenericDraweeHierarchyBuilder(context.getResources()).build(), context);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeHolderCreate.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestFromUri);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build().onClick();
    }
}
