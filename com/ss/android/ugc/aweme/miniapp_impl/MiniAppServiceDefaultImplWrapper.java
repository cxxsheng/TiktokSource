package com.ss.android.ugc.aweme.miniapp_impl;

import X.C2359861HJd;
import X.InterfaceC485140ItZ;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.StartUpPendingLog;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowDesignateAwemeUserCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnProfileCardOpenCallback;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.IServiceInstanceCreator;
import com.ss.android.ugc.aweme.miniapp.entrance.PluginServiceWrapper;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppUrlTransformApi;
import com.ss.android.ugc.aweme.miniapp_api.api.MiniAppSchemaTicketDecodeResponse;
import com.ss.android.ugc.aweme.miniapp_api.api.SchemaDecodeData;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.game.GetSocialGameListCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.game.SocialGameSourceType;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerLevel;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerType;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppServiceInstanceCreator;
import com.ss.android.ugc.aweme.miniapp_api.services.IMobClickCombinerIpcService;
import com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService;
import com.ss.android.ugc.aweme.miniapp_api.services.InitType;
import com.ss.android.ugc.aweme.miniapp_api.services.MobClickCombinerIpcServiceProxy;
import com.ss.android.ugc.aweme.miniapp_api.services.TTDownloaderIpcServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS243S1100000_51;
import kotlin.jvm.internal.ALambdaS45S1101000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class MiniAppServiceDefaultImplWrapper extends PluginServiceWrapper<IMiniAppNewService> implements IMiniAppNewService {
    public static volatile MiniAppServiceDefaultImplWrapper LIZIZ;

    /* loaded from: classes47.dex */
    public static final class b {
    }

    /* loaded from: classes30.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[InitType.values().length];
            try {
                iArr[InitType.MINI_APP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.MiniAppServiceDefaultImplWrapper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[InitType.MINI_GAME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.MiniAppServiceDefaultImplWrapper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    public static MiniAppServiceDefaultImplWrapper LJFF() {
        if (LIZIZ == null) {
            synchronized (MiniAppServiceDefaultImplWrapper.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MiniAppServiceDefaultImplWrapper();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.entrance.PluginServiceWrapper
    public final Class<? extends IServiceInstanceCreator<IMiniAppNewService>> LIZIZ() {
        return IMiniAppServiceInstanceCreator.class;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.entrance.PluginServiceWrapper
    public final BizType LJ() {
        return BizType.MINI_APP;
    }

    public static final class a implements Runnable {
        public CallbackRunnable _d_p;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MiniAppServiceDefaultImplWrapper.this.LIZJ(false);
            MiniAppServiceDefaultImplWrapper.this.getClass();
            MiniGameServiceDefaultImpl.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void forceRequestMiniAppCloud() {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.forceRequestMiniAppCloud();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final Class<?> getMiniAppProxyActivityClass() {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            return iMiniAppNewServiceLIZJ.getMiniAppProxyActivityClass();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void reportMicroGameLocalCache() {
        IMergeMiniGameService iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF();
        if (iMergeMiniGameServiceLJFF != null) {
            iMergeMiniGameServiceLJFF.reportMicroGameLocalCache();
        }
    }

    /* loaded from: classes47.dex */
    public static final class e implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ Ref.ObjectRef<String> c;
        public final /* synthetic */ ExtraParams d;
        public final /* synthetic */ Thread e;

        public e(Activity activity, Ref.ObjectRef<String> objectRef, ExtraParams extraParams, Thread thread) {
            this.b = activity;
            this.c = objectRef;
            this.d = extraParams;
            this.e = thread;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MiniAppServiceDefaultImplWrapper.this.openMiniApp(this.b, this.c.element, this.d);
            LockSupport.unpark(ThreadMethodProxy.getAttachThread(this.e));
        }
    }

    /* loaded from: classes47.dex */
    public static final class f implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Object b;
        public final /* synthetic */ String c;

        public f(Object obj, String str) {
            this.b = obj;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BdpLogger.i("MiniAppServiceWrapper", "handleMiniAppShortSchema, openMiniApp");
            MiniAppServiceDefaultImplWrapper.this.openMiniApp((Context) this.b, this.c, (ExtraParams) null);
        }
    }

    /* loaded from: classes47.dex */
    public static final class g implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ String c;
        public final /* synthetic */ ExtraParams d;
        public final /* synthetic */ Thread e;

        public g(Activity activity, String str, ExtraParams extraParams, Thread thread) {
            this.b = activity;
            this.c = str;
            this.d = extraParams;
            this.e = thread;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MiniAppServiceDefaultImplWrapper.this.openMiniApp(this.b, this.c, this.d);
            LockSupport.unpark(ThreadMethodProxy.getAttachThread(this.e));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final IMobClickCombinerIpcService getMobClickCombinerIpcService() {
        IMobClickCombinerIpcService mobClickCombinerIpcService;
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ == null || (mobClickCombinerIpcService = iMiniAppNewServiceLIZJ.getMobClickCombinerIpcService()) == null) {
            return new MobClickCombinerIpcServiceProxy();
        }
        return mobClickCombinerIpcService;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final ITTDownloaderIpcService getTTDownloaderIpcService() {
        ITTDownloaderIpcService tTDownloaderIpcService;
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ == null || (tTDownloaderIpcService = iMiniAppNewServiceLIZJ.getTTDownloaderIpcService()) == null) {
            return new TTDownloaderIpcServiceProxy();
        }
        return tTDownloaderIpcService;
    }

    /* loaded from: classes16.dex */
    public static final class d extends JSONObject {
        public d() throws JSONException {
            try {
                put("entrance_form", "share");
                put("enter_from_merge", "share_alert");
                put("enter_position", "scan");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.MiniAppServiceDefaultImplWrapper$handleMicroAppUrl$1", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public MiniAppServiceDefaultImplWrapper() {
        if (ProcessUtil.isMainProcess(ApplicationHolder.getApplication())) {
            ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new a());
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void initOnMiniProcessStart() {
        IMergeMiniGameService iMergeMiniGameServiceLJFF;
        IMergeMiniGameService iMergeMiniGameServiceLJFF2;
        StartUpPendingLog.LIZ.LIZ("Invoking initOnMiniProcessStart");
        String curProcessName = ToolUtils.getCurProcessName(ApplicationHolder.getApplication());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (ProcessUtil.isMiniAppProcess(appContextManager.getApplicationContext(), curProcessName)) {
            initMiniApp(InitType.MINI_APP, "child_process_create");
            if (!((Boolean) MiniAppSeparateInitSwitch.LIZ.getValue()).booleanValue() && (iMergeMiniGameServiceLJFF2 = MiniGameServiceDefaultImpl.LJFF()) != null) {
                iMergeMiniGameServiceLJFF2.initOnMiniProcessStart();
                return;
            }
            return;
        }
        if (!ProcessUtil.isMiniGameProcess(appContextManager.getApplicationContext(), curProcessName) || (iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF()) == null) {
            return;
        }
        iMergeMiniGameServiceLJFF.initOnMiniProcessStart();
    }

    /* loaded from: classes4.dex */
    public static final class i implements BdpAppStatusListener {
        public final /* synthetic */ BdpAppStatusListener LIZ;
        public final /* synthetic */ MiniAppServiceDefaultImplWrapper LIZIZ;
        public final /* synthetic */ String LIZJ;

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onAppConfigDataReady(JSONObject jSONObject) {
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onAppConfigDataReady(jSONObject);
            }
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onAppExit(int i) {
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onAppExit(i);
            }
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onLaunchProgress(int i) {
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onLaunchProgress(i);
            }
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onMetaReady(JSONObject jSONObject) {
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onMetaReady(jSONObject);
            }
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onScreenStateChange(int i) {
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onScreenStateChange(i);
            }
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onAppCreate(IBdpAppInstance instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onAppCreate(instance);
            }
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final boolean onAppFallback(String str) {
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                return bdpAppStatusListener.onAppFallback(str);
            }
            return false;
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final BdpStartUpParam onPluginInstalled(BdpStartUpParam bdpStartUpParam) {
            IMiniAppNewService iMiniAppNewServiceLIZJ = this.LIZIZ.LIZJ(false);
            if (iMiniAppNewServiceLIZJ != null) {
                return iMiniAppNewServiceLIZJ.buildStartUpParam(this.LIZJ);
            }
            return null;
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public void onCustomEvent(String event, Bundle bundle) {
            Intrinsics.checkNotNullParameter(event, "event");
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onCustomEvent(event, bundle);
            }
        }

        public i(BdpAppStatusListener bdpAppStatusListener, MiniAppServiceDefaultImplWrapper miniAppServiceDefaultImplWrapper, String str) {
            this.LIZ = bdpAppStatusListener;
            this.LIZIZ = miniAppServiceDefaultImplWrapper;
            this.LIZJ = str;
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onLaunchFinish(int i, String msg, Bundle bundle) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            BdpAppStatusListener bdpAppStatusListener = this.LIZ;
            if (bdpAppStatusListener != null) {
                bdpAppStatusListener.onLaunchFinish(i, msg, bundle);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean isMiniGameSchema(String str) {
        return C2359861HJd.LIZ(str);
    }

    public static final class h implements InterfaceC485140ItZ {
        public final /* synthetic */ IMiniAppNewService LIZ;
        public final /* synthetic */ Context LIZIZ;
        public final /* synthetic */ ExtraParams LIZJ;

        @Override // X.InterfaceC485140ItZ
        public final void LIZ(String schema) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            this.LIZ.openMiniApp(this.LIZIZ, schema, this.LIZJ);
        }

        public h(IMiniAppNewService iMiniAppNewService, Context context, ExtraParams extraParams) {
            this.LIZ = iMiniAppNewService;
            this.LIZIZ = context;
            this.LIZJ = extraParams;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final BdpStartUpParam buildStartUpParam(String str) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            return iMiniAppNewServiceLIZJ.buildStartUpParam(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final String getJsSdkVersion(Application application) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            return iMiniAppNewServiceLIZJ.getJsSdkVersion(application);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean hasUsedMiniAppWithinNDays(int i2) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ == null) {
            return false;
        }
        return iMiniAppNewServiceLIZJ.hasUsedMiniAppWithinNDays(i2);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean hasUsedMiniGameWithinNDays(int i2) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ == null) {
            return false;
        }
        return iMiniAppNewServiceLIZJ.hasUsedMiniGameWithinNDays(i2);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void initMiniAppCloud(final boolean z) {
        PluginServiceWrapper.LIZ(this, false, new Function2<IMiniAppNewService, String, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.MiniAppServiceDefaultImplWrapper.initMiniAppCloud.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(IMiniAppNewService iMiniAppNewService, String str) {
                IMiniAppNewService service = iMiniAppNewService;
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                service.initMiniAppCloud(z);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void tryMoveMiniAppActivityToFront(String str) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.tryMoveMiniAppActivityToFront(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void tryMoveMiniGameActivityToFront(String str) {
        IMergeMiniGameService iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF();
        if (iMergeMiniGameServiceLJFF != null) {
            iMergeMiniGameServiceLJFF.tryMoveMiniAppActivityToFront(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean checkMiniAppEnable(Context context) {
        IMergeMiniGameService iMergeMiniGameServiceLJFF;
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ == null || !iMiniAppNewServiceLIZJ.checkMiniAppEnable(context) || (iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF()) == null || !iMergeMiniGameServiceLJFF.checkMiniAppEnable(context)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void notifyFollowAwemeState(int i2) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.notifyFollowAwemeState(i2);
        }
        IMergeMiniGameService iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF();
        if (iMergeMiniGameServiceLJFF != null) {
            iMergeMiniGameServiceLJFF.notifyFollowAwemeState(i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void updateMicroRecord(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.updateMicroRecord(schema);
        }
    }

    public static List LJII(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "bdp"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "appbrand"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "mgl"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "TT"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "bdp"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "TT"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "bdp"));
        arrayList.add(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "mgl"));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean handleMicroAppUrl(String url) {
        IMergeMiniGameService iMergeMiniGameServiceLJFF;
        Intrinsics.checkNotNullParameter(url, "url");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = url;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.enterFrom("scan");
        builder.scene(MicroConstants.Scene.GLOBAL_SCAN);
        builder.position("");
        ExtraParams extraParamsBuild = builder.build();
        Uri uri = Uri.parse((String) objectRef.element);
        String host = uri.getHost();
        if (!BdpApiUtils.isAppBrandSchema((String) objectRef.element) && !Intrinsics.areEqual("tmatest", host) && !Intrinsics.areEqual("mgltest", host)) {
            return false;
        }
        if (BdpApiUtils.isAppBrandSchema((String) objectRef.element)) {
            ?? SchemaAppendEntranceParams = BdpApiUtils.schemaAppendEntranceParams((String) objectRef.element, new d());
            Intrinsics.checkNotNullExpressionValue(SchemaAppendEntranceParams, "schemaAppendEntranceParams(...)");
            objectRef.element = SchemaAppendEntranceParams;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MiniAppServiceDefaultImplWrapper_handleMicroAppUrl");
            transmitHandler.post(new e(currentActivity, objectRef, extraParamsBuild, threadCurrentThread));
            LockSupport.park();
            String str = (String) objectRef.element;
            LJI("enter_microapp", str);
            LJI("mp_show", str);
            LJI("mp_click", str);
            return true;
        }
        if (Intrinsics.areEqual("tmatest", host)) {
            handleTmaTest(currentActivity, uri);
            return true;
        }
        if (!Intrinsics.areEqual("mgltest", host) || (iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF()) == null) {
            return true;
        }
        iMergeMiniGameServiceLJFF.handleTmaTest(currentActivity, uri);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean handleMiniAppShortSchema(String url) throws ExecutionException, InterruptedException {
        SchemaDecodeData data;
        String schema;
        Intrinsics.checkNotNullParameter(url, "url");
        String queryParameter = Uri.parse(url).getQueryParameter("ticket");
        if (queryParameter == null) {
            return false;
        }
        try {
            MiniAppSchemaTicketDecodeResponse miniAppSchemaTicketDecodeResponse = MicroAppUrlTransformApi.Companion.create().decodeTicket(queryParameter).get();
            if (miniAppSchemaTicketDecodeResponse == null || (data = miniAppSchemaTicketDecodeResponse.getData()) == null || (schema = data.getSchema()) == null) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decode schema ticket, result = ");
            sb.append(schema);
            BdpLogger.i("MiniAppServiceWrapper", StringBuilderCache.release(sb));
            if (!BdpApiUtils.isMicroAppSchema(schema)) {
                return false;
            }
            Object currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null && (currentActivity = ApplicationHolder.getCurrentActivity()) == null) {
                currentActivity = ApplicationHolder.getApplication();
            }
            ThreadUtils.runOnUiThread(new f(currentActivity, schema));
            LJI("enter_microapp", schema);
            LJI("mp_show", schema);
            LJI("mp_click", schema);
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.min38", "hmiappsho2sc", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppServiceWrapper", e2);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleUrlToMicroApp(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.MiniAppServiceDefaultImplWrapper.handleUrlToMicroApp(java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean checkMiniAppShortcutEnable(Context context, String str) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ == null) {
            return false;
        }
        return iMiniAppNewServiceLIZJ.checkMiniAppShortcutEnable(context, str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void getShareInfo(String str, ShareInfoCallback shareInfoCallback) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.getShareInfo(str, shareInfoCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean handleTmaTest(Context context, Uri uri) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ == null) {
            return false;
        }
        return iMiniAppNewServiceLIZJ.handleTmaTest(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void initWebViewSuffix(ContextWrapper contextWrapper, String str) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.initWebViewSuffix(contextWrapper, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void remoteMobV3(String str, JSONObject jSONObject) {
        PluginServiceWrapper.LIZ(this, false, new ALambdaS243S1100000_51(str, jSONObject, 9));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean isMinAppAvailable(Context context, String str) {
        IMergeMiniGameService iMergeMiniGameServiceLJFF;
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if ((iMiniAppNewServiceLIZJ == null || !iMiniAppNewServiceLIZJ.isMinAppAvailable(context, str)) && ((iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF()) == null || !iMergeMiniGameServiceLJFF.checkMiniAppEnable(context))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void reportTeaEventOnMiniAppProcess(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.reportTeaEventOnMiniAppProcess(eventName, params);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void initMiniApp(InitType type, String from) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invoking initMiniApp: ");
        sb.append(type);
        sb.append(", ");
        sb.append(from);
        BdpLogger.d("MiniAppServiceWrapper", StringBuilderCache.release(sb), new RuntimeException());
        int i2 = c.LIZ[type.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                PluginServiceWrapper.LIZ(this, false, new ALambdaS243S1100000_51(type, from, 7));
                IMergeMiniGameService iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF();
                if (iMergeMiniGameServiceLJFF != null) {
                    iMergeMiniGameServiceLJFF.initMiniApp(from);
                    return;
                }
                return;
            }
            IMergeMiniGameService iMergeMiniGameServiceLJFF2 = MiniGameServiceDefaultImpl.LJFF();
            if (iMergeMiniGameServiceLJFF2 == null) {
                return;
            }
            iMergeMiniGameServiceLJFF2.initMiniApp(from);
            return;
        }
        StartUpPendingLog.LIZ.LIZ("Call init mini app");
        PluginServiceWrapper.LIZ(this, Intrinsics.areEqual("child_process_create", from), new ALambdaS243S1100000_51(type, from, 6));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void preloadAppProcess(final int i2, final Map<String, String> map) {
        IMergeMiniGameService iMergeMiniGameServiceLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invoking preloadAppProcess: ");
        sb.append(i2);
        BdpLogger.d("MiniAppServiceWrapper", StringBuilderCache.release(sb), new RuntimeException());
        if (i2 != 2 && i2 != 7) {
            if (i2 != 0 && i2 != 1 && i2 != 16) {
                return;
            }
            PluginServiceWrapper.LIZ(this, false, new Function2<IMiniAppNewService, String, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.MiniAppServiceDefaultImplWrapper.preloadAppProcess.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(IMiniAppNewService iMiniAppNewService, String str) {
                    IMiniAppNewService service = iMiniAppNewService;
                    Intrinsics.checkNotNullParameter(service, "service");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    service.preloadAppProcess(i2, map);
                    BdpLogger.i("MiniAppServiceWrapper", "Preload by async complete");
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if ((map != null && map.get("preload_degrade_reason") != null) || (iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF()) == null) {
            return;
        }
        iMergeMiniGameServiceLJFF.preloadAppProcess(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r10, java.lang.String r11) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            java.lang.String r4 = "scan"
            r2.appendParam(r0, r4)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "scan_cam"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "app_id"
            java.lang.String r3 = X.C022H.LIZIZ(r11, r0)
            r5 = r10
            int r1 = r5.hashCode()
            r0 = 123482092(0x75c2fec, float:1.6565043E-34)
            if (r1 == r0) goto L59
            r0 = 1046016612(0x3e58f264, float:0.21186215)
            if (r1 == r0) goto L4b
            r0 = 1251382297(0x4a969419, float:4934156.5)
            if (r1 != r0) goto L34
            java.lang.String r0 = "mp_show"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L62
        L34:
            java.util.Map r6 = r2.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            java.lang.String r7 = "com.ss.android.ugc.aweme.miniapp_impl.MiniAppServiceDefaultImplWrapper"
            java.lang.String r8 = "com.ss.android.ugc.aweme.miniapp_impl.MiniAppServiceDefaultImplWrapper"
            java.lang.String r9 = "doMobEvent"
            java.lang.String r10 = "(Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        L4b:
            java.lang.String r0 = "enter_microapp"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L34
            java.lang.String r0 = "microapp_id"
            r2.appendParam(r0, r3)
            goto L34
        L59:
            java.lang.String r0 = "mp_click"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L62
            goto L34
        L62:
            java.lang.String r1 = "entrance_form"
            java.lang.String r0 = "share"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = "share_alert"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "enter_position"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "mp_id"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "_param_for_special"
            java.lang.String r0 = "micro_app"
            r2.appendParam(r1, r0)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.MiniAppServiceDefaultImplWrapper.LJI(java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void preloadMiniApp(String str, Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invoking preloadMiniApp: ");
        sb.append(str);
        BdpLogger.d("MiniAppServiceWrapper", StringBuilderCache.release(sb), new RuntimeException());
        if (C2359861HJd.LIZ(str)) {
            if (map != null && map.get("preload_degrade_reason") != null) {
                return;
            }
            IMergeMiniGameService iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF();
            if (iMergeMiniGameServiceLJFF != null) {
                iMergeMiniGameServiceLJFF.preloadMiniApp(str);
                return;
            }
            IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                baseLibDepend.preloadMiniApp(str);
                return;
            }
            return;
        }
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
        if (schemaInfo != null && schemaInfo.getTechType() != 1 && schemaInfo.getTechType() != 16 && schemaInfo.getTechType() != 0) {
            IBaseLibDepend baseLibDepend2 = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend2 != null) {
                baseLibDepend2.preloadMiniApp(str, map);
                return;
            }
            return;
        }
        PluginServiceWrapper.LIZ(this, false, new ALambdaS243S1100000_51(str, (String) map, (Map<String, String>) 8));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.followDesignateAwemeUser(activity, str, followDesignateAwemeUserCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void dispatchStaticCommand(String appId, String eventName, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.dispatchStaticCommand(appId, eventName, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void getGameList(SocialGameSourceType socialGameSourceType, GetSocialGameListCallback getSocialGameListCallback, Map<String, Object> map) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.getGameList(socialGameSourceType, getSocialGameListCallback, map);
        } else {
            if (getSocialGameListCallback == null) {
                return;
            }
            getSocialGameListCallback.onResult(new ArrayList(), 1, "default");
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void onRequestPermissionsResult(Activity activity, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.onRequestPermissionsResult(activity, permissions, grantResults);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final long getMiniAppCleanableStorageSize(Context context, CleanTriggerType type, CleanTriggerLevel level) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(level, "level");
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            return iMiniAppNewServiceLIZJ.getMiniAppCleanableStorageSize(context, type, level);
        }
        long fileSize = 0;
        if (level == CleanTriggerLevel.DEEP_CLEAN) {
            Iterator it = ((ArrayList) LJII(context)).iterator();
            while (it.hasNext()) {
                fileSize += IOUtils.getFileSize((File) it.next());
            }
        }
        return fileSize;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean openMiniApp(Context context, String str, ExtraParams extraParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invoking openMiniApp: ");
        sb.append(str);
        sb.append(", ");
        sb.append(extraParams);
        BdpLogger.d("MiniAppServiceWrapper", StringBuilderCache.release(sb), new RuntimeException());
        return openMiniApp(context, str, extraParams, null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void cleanMiniAppStorage(Context context, CleanTriggerType type, CleanTriggerLevel level) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(level, "level");
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.cleanMiniAppStorage(context, type, level);
            return;
        }
        if (level == CleanTriggerLevel.DEEP_CLEAN) {
            try {
                Iterator it = ((ArrayList) LJII(context)).iterator();
                while (it.hasNext()) {
                    IOUtils.delete((File) it.next());
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.min38", "cle1miappsto2", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_temp_clean_config");
        if (settingJson == null || settingJson.optInt("enable", 0) != 1) {
            return;
        }
        try {
            IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "bdp/sandbox/temp"));
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.min38", "cle1miappsto2", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final boolean openMiniApp(Context context, MicroAppInfo microAppInfo, ExtraParams extraParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invoking openMiniApp: ");
        sb.append(microAppInfo);
        sb.append(", ");
        sb.append(extraParams);
        BdpLogger.d("MiniAppServiceWrapper", StringBuilderCache.release(sb), new RuntimeException());
        ExtraParams extraParamsLIZJ = C2359861HJd.LIZJ(extraParams);
        if (microAppInfo == null) {
            return false;
        }
        microAppInfo.setSchema(C2359861HJd.LIZLLL(microAppInfo.getSchema()));
        if (TextUtils.isEmpty(microAppInfo.getSchema())) {
            return false;
        }
        if (C2359861HJd.LIZ(BdpApiUtils.buildSchema(microAppInfo))) {
            IMergeMiniGameService iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF();
            if (iMergeMiniGameServiceLJFF == null) {
                return false;
            }
            return iMergeMiniGameServiceLJFF.openMiniApp(context, BdpApiUtils.buildSchema(microAppInfo), extraParamsLIZJ);
        }
        return openMiniApp(context, BdpApiUtils.buildSchema(microAppInfo), extraParamsLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void preloadMiniApp(String str, int i2, Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invoking preloadMiniApp: ");
        sb.append(str);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(map);
        BdpLogger.d("MiniAppServiceWrapper", StringBuilderCache.release(sb), new RuntimeException());
        if (i2 != 2 && i2 != 7) {
            if (i2 != 0 && i2 != 1 && i2 != 16) {
                IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
                if (baseLibDepend != null) {
                    baseLibDepend.preloadMiniApp(str, i2, map);
                    return;
                }
                return;
            }
            PluginServiceWrapper.LIZ(this, false, new ALambdaS45S1101000_51(str, i2, map, 0));
            return;
        }
        if (map != null && map.get("preload_degrade_reason") != null) {
            return;
        }
        IMergeMiniGameService iMergeMiniGameServiceLJFF = MiniGameServiceDefaultImpl.LJFF();
        if (iMergeMiniGameServiceLJFF != null) {
            iMergeMiniGameServiceLJFF.preloadMiniApp(str, i2, map);
            return;
        }
        IMiniGameBaseLibDepend baseLibDepend2 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend2 == null) {
            return;
        }
        baseLibDepend2.preloadMiniApp(str, i2, map);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void openProfileCard(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.openProfileCard(activity, str, str2, onProfileCardOpenCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.showInvitePanel(activity, map, map2, onInvitePanelCallback);
        } else {
            if (onInvitePanelCallback == null) {
                return;
            }
            onInvitePanelCallback.onError("internal error");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01da  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v4, types: [long] */
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean openMiniApp(android.content.Context r19, java.lang.String r20, com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams r21, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener r22) throws org.json.JSONException, java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.MiniAppServiceDefaultImplWrapper.openMiniApp(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener):boolean");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void logExcitingVideoAd(Context context, String str, long j, String str2, JSONObject jSONObject) {
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.logExcitingVideoAd(context, str, j, str2, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService
    public final void openAwemeCameraActivity(Activity activity, String fromAppId, HashMap<String, String> commonParams, BdpAwemeService.AwemeCameraRequest request, BdpAwemeService.AwemeCameraCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fromAppId, "fromAppId");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMiniAppNewService iMiniAppNewServiceLIZJ = LIZJ(false);
        if (iMiniAppNewServiceLIZJ != null) {
            iMiniAppNewServiceLIZJ.openAwemeCameraActivity(activity, fromAppId, commonParams, request, callback);
        }
    }
}
