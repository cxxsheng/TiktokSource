package com.bytedance.ug.sdk.luckycat.container;

import O.O;
import X.C1150310fvm;
import X.C1154970g3I;
import X.C1154980g3J;
import X.C1155470g46;
import X.C1155810g4e;
import X.C1155860g4j;
import X.C1155870g4k;
import X.C1155910g4o;
import X.C1156270g5O;
import X.C1156280g5P;
import X.C1156380g5Z;
import X.C1156550g5q;
import X.C1157470g7K;
import X.C1157710g7i;
import X.C1158290g8e;
import X.C1158470g8w;
import X.C1158610g9A;
import X.C1160410gC4;
import X.C1161010gD2;
import X.C436220Gwr;
import X.C436250Gwu;
import X.C455840HnP;
import X.C602202Gj;
import X.C818870Vxa;
import X.C823050WAi;
import X.C823180WAv;
import X.C827310WQs;
import X.HandlerC1150100fvR;
import X.InterfaceC1150110fvS;
import X.InterfaceC1155450g44;
import X.InterfaceC1157240g6x;
import X.InterfaceC1161110gDC;
import X.RunnableC436420GxB;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.depend.DeviceDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.pool.PreRenderConfig;
import com.bytedance.ies.bullet.pool.PreRenderService;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.popup.PopupConfig;
import com.bytedance.ies.bullet.service.prefetch.PrefetchService;
import com.bytedance.ies.bullet.service.router.DefaultRouterInterceptor;
import com.bytedance.ies.bullet.service.router.RouterService;
import com.bytedance.ies.bullet.service.schema.BulletSchemaMonitor;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.schema.interceptor.BulletInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.FallbackUrlInterceptor;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.bullet.settings.SettingService;
import com.bytedance.ies.bullet.ug.BulletOptimize;
import com.bytedance.ies.bullet.ug.BulletOptimizeConfig;
import com.bytedance.ies.bullet.ug.SDKInitializer;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.ILocalStorage;
import com.bytedance.ies.tools.prefetch.IMonitor;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.IPrefetchLogger;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.PrefetchProcessor;
import com.bytedance.ies.tools.prefetch.PrefetchRequest;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.network.bridge.XRequestMethod;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgeBulletStarter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.model.SchemaUIConfig;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatBulletImpl implements ILuckyCatBulletApi, InterfaceC1150110fvS {
    public WeakReference<IKitViewService> kitServiceRef;
    public volatile boolean mIsInit;
    public final HandlerC1150100fvR mMainHandler;
    public volatile PrefetchProcessor mPrefetchProcessor;
    public ResourceLoaderConfig mResourceLoaderConfig;

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public void closePopup(String str) {
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public String getBid() {
        return "BDUG_BID";
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public String getBulletTracertSessionIDKey() {
        return "__x_session_id";
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public List<String> getShowingLynxPopup(Activity activity) {
        return null;
    }

    @Override // X.InterfaceC1150110fvS
    public void handleMsg(Message message) {
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public boolean isPopupSchema(String str) {
        return false;
    }

    @Override // com.bytedance.ug.sdk.service.IUgService
    public String name() {
        return "LuckyCatBulletImpl";
    }

    public final WeakReference<IKitViewService> getKitServiceRef() {
        return this.kitServiceRef;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public void onSettingsUpdate() {
        refreshPrefix();
    }

    public LuckyCatBulletImpl() {
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC1150100fvR, "LuckyCatBulletImpl_<init>_mMainHandler");
        this.mMainHandler = handlerC1150100fvR;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public void onDogSettingUpdate() {
        C1160410gC4.LIZJ("LuckyCatBulletImpl", "onDogSettingUpdate");
        refreshPrefix();
        List<String> list = C1155810g4e.LIZ;
        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0g4l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "onDogStaticSettingUpdate");
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                Context appContext = luckyCatConfigManager.getAppContext();
                if (appContext == null) {
                    C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "onDogStaticSettingUpdate failed, reason: context is null");
                    return;
                }
                C1155810g4e c1155810g4e = C1155810g4e.LJ;
                ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
                if (iLuckyDogService == null) {
                    C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "create bulletOptimizeConfig failed, reason: ILuckyDogService is null");
                } else {
                    BulletOptimizeConfig bulletOptimizeConfig = new BulletOptimizeConfig(new SDKInitializer() { // from class: X.0g4m
                        @Override // com.bytedance.ies.bullet.ug.SDKInitializer
                        public final void initialize() {
                            ILuckyCatBulletApi iLuckyCatBulletApiLIZ = C1155410g40.b.LIZ();
                            if (iLuckyCatBulletApiLIZ != null) {
                                iLuckyCatBulletApiLIZ.initBulletServices();
                            }
                        }
                    });
                    Object staticSettingsByKey = iLuckyDogService.getStaticSettingsByKey("data.common_info.pre_config");
                    if (staticSettingsByKey == null) {
                        C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "create bulletOptimizeConfig failed, reason: optimizer config  is null");
                    } else if (!(staticSettingsByKey instanceof JSONObject)) {
                        C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "create bulletOptimizeConfig failed, reason: optimizer config  is not jsonObject");
                    } else {
                        JSONObject jSONObject = (JSONObject) staticSettingsByKey;
                        long jOptLong = jSONObject.optLong("preload_feed_delay") * 1000;
                        if (jOptLong >= 0) {
                            C1155810g4e.LIZLLL = jOptLong;
                        }
                        List<String> listLIZIZ = C1155810g4e.LIZIZ(jSONObject.optJSONArray("preload_pages"));
                        List<String> listLIZIZ2 = C1155810g4e.LIZIZ(jSONObject.optJSONArray("prefetch_pages"));
                        StringBuilder sb = new StringBuilder("preloadPages size : ");
                        ArrayList arrayList = (ArrayList) listLIZIZ;
                        sb.append(arrayList.size());
                        sb.append(", prefetchPages size : ");
                        ArrayList arrayList2 = (ArrayList) listLIZIZ2;
                        sb.append(arrayList2.size());
                        C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", sb.toString());
                        if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                            C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "create bulletOptimizeConfig failed, reason: preloadPages and prefetchPages is empty");
                        } else {
                            synchronized (c1155810g4e) {
                                List<String> list2 = C1155810g4e.LIZIZ;
                                if (C394601Yn.LIZ(listLIZIZ2, list2) && C394601Yn.LIZ(listLIZIZ, C1155810g4e.LIZ)) {
                                    C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "prefetch and preload is cache and already set");
                                    C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "isSameToCache");
                                } else {
                                    ((ArrayList) list2).clear();
                                    ((ArrayList) list2).addAll(listLIZIZ2);
                                    List<String> list3 = C1155810g4e.LIZ;
                                    ((ArrayList) list3).clear();
                                    ((ArrayList) list3).addAll(listLIZIZ);
                                    LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                                    Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
                                    List<C1155870g4k> listLJIIIIZZ = luckyCatSettingsManger.LJIIIIZZ();
                                    if (listLJIIIIZZ != null && listLJIIIIZZ.size() > 0) {
                                        try {
                                            ArrayList arrayList3 = new ArrayList();
                                            Iterator it = ((ArrayList) listLIZIZ).iterator();
                                            while (it.hasNext()) {
                                                Object next = it.next();
                                                List<String> list4 = C1155810g4e.LIZ;
                                                if (C1155810g4e.LIZ((String) next, listLJIIIIZZ, AFLambdaS383S0000000_25.get$arr$(232))) {
                                                    arrayList3.add(next);
                                                }
                                            }
                                            listLIZIZ = arrayList3;
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.bul.opt.LuckyCatBulletOptimizer", "createBulletOptimizeConfig", "java/lang/Throwable", ProfileManager.VERSION);
                                            C1160410gC4.LIZIZ("luckycat_bullet_optimize_tag", Log.getStackTraceString(th));
                                        }
                                        bulletOptimizeConfig.setPreloadPages(listLIZIZ);
                                        try {
                                            ArrayList arrayList4 = new ArrayList();
                                            Iterator it2 = ((ArrayList) listLIZIZ2).iterator();
                                            while (it2.hasNext()) {
                                                Object next2 = it2.next();
                                                List<String> list5 = C1155810g4e.LIZ;
                                                if (C1155810g4e.LIZ((String) next2, listLJIIIIZZ, AFLambdaS383S0000000_25.get$arr$(233))) {
                                                    arrayList4.add(next2);
                                                }
                                            }
                                            listLIZIZ2 = arrayList4;
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.bul.opt.LuckyCatBulletOptimizer", "createBulletOptimizeConfig", "java/lang/Throwable", ProfileManager.VERSION);
                                            C1160410gC4.LIZIZ("luckycat_bullet_optimize_tag", Log.getStackTraceString(th2));
                                        }
                                        bulletOptimizeConfig.setPrefetchPages(listLIZIZ2);
                                    } else {
                                        C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "rules is null or size is 0");
                                        bulletOptimizeConfig.setPreloadPages(listLIZIZ);
                                        bulletOptimizeConfig.setPrefetchPages(listLIZIZ2);
                                    }
                                    C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "config is null false, " + bulletOptimizeConfig.LIZIZ.size() + ' ' + bulletOptimizeConfig.LIZJ.size());
                                    C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "begin update config");
                                    LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                                    if (luckyCatConfigManager2.isDebug()) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("config : ");
                                        sb2.append(bulletOptimizeConfig);
                                        C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", StringBuilderCache.release(sb2));
                                    }
                                    BulletOptimize.INSTANCE.updateConfig(appContext, bulletOptimizeConfig);
                                    return;
                                }
                            }
                        }
                    }
                }
                C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "create config failed");
            }
        });
    }

    public final void refreshPrefix() {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            refreshPrefixInMainThread();
        } else {
            this.mMainHandler.post(new Runnable() { // from class: X.0g8h
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.refreshPrefixInMainThread();
                }
            });
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public void onFeedLoadFinish() {
        List<String> list = C1155810g4e.LIZ;
        C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "onFeedLoadFinish");
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        final Context appContext = luckyCatConfigManager.getAppContext();
        if (appContext == null) {
            C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "onFeedLoadFinish failed, reason: context is null");
            return;
        }
        long j = C1155810g4e.LIZLLL;
        if (j == 0) {
            BulletOptimize.INSTANCE.onBootFinish(appContext);
        } else {
            C1155810g4e.LIZJ.postDelayed(new Runnable() { // from class: X.0g4n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletOptimize.INSTANCE.onBootFinish(appContext);
                }
            }, j);
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public void onUpdateDogCommonPrams() {
        List<String> list = C1155810g4e.LIZ;
        C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "onUpdateDogCommonPrams");
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        Context appContext = luckyCatConfigManager.getAppContext();
        if (appContext == null) {
            C1160410gC4.LIZJ("luckycat_bullet_optimize_tag", "onUpdateDogCommonPrams failed, reason: context is null");
        } else {
            BulletOptimize.INSTANCE.onLogin(appContext);
        }
    }

    private final MonitorReportService getMonitorService() {
        String str;
        C1160410gC4.LIZJ("LuckyCatBulletImpl", "use bullet monitor config");
        MonitorConfig.Builder builder = new MonitorConfig.Builder();
        builder.containerName("BDUG_BID");
        builder.logSwitch(Boolean.TRUE);
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (luckyCatConfigManager.getAppInfo() != null) {
            str = "luckycat_lynxview";
        } else {
            str = "";
        }
        builder.bizTag(str);
        final MonitorConfig monitorConfigBuild = builder.build();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("params_for_special", "luckydog_sdk");
            monitorConfigBuild.setCategory(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletImpl", "getMonitorService", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
        return new MonitorReportService(monitorConfigBuild) { // from class: X.0g5c
            @Override // com.bytedance.ies.bullet.service.monitor.MonitorReportService
            public final void onBeforeRealReport(ReportInfo reportInfo) throws JSONException {
                Object obj;
                super.onBeforeRealReport(reportInfo);
                if (C1155490g48.LIZ().contains(reportInfo.getEventName())) {
                    JSONObject category = reportInfo.getCategory();
                    String str2 = ProfileManager.VERSION;
                    if (category != null) {
                        if (!C1156290g5Q.LIZ()) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        category.put("first_open_app", obj);
                    }
                    JSONObject category2 = reportInfo.getCategory();
                    if (category2 != null) {
                        if (LifecycleSDK.LIZ()) {
                            str2 = "0";
                        }
                        category2.put("startup_type", str2);
                    }
                    JSONObject category3 = reportInfo.getCategory();
                    if (category3 != null) {
                        category3.put("device_score", C1156390g5a.LIZ());
                    }
                    JSONObject category4 = reportInfo.getCategory();
                    if (category4 != null) {
                        category4.put("network_quality_info", TTNetInit.getEffectiveConnectionType());
                    }
                    JSONObject category5 = reportInfo.getCategory();
                    if (category5 != null) {
                        category5.put("lucky_session_id", C1154970g3I.LIZJ());
                    }
                    JSONObject category6 = reportInfo.getCategory();
                    if (category6 != null) {
                        category6.put("lucky_session_id_time", C1154970g3I.LIZLLL());
                    }
                }
            }
        };
    }

    private final void initPrefetchProcessor() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        C1158610g9A appExtraConfig = luckyCatConfigManager.getAppExtraConfig();
        if (appExtraConfig != null && appExtraConfig.LJIIJ) {
            C1160410gC4.LIZJ("LuckyCatBulletImpl", "initPrefetchProcessor delete");
            return;
        }
        if (this.mPrefetchProcessor != null) {
            return;
        }
        PrefetchProcessor.EnvConfigurator envConfiguratorInitWith = PrefetchProcessor.Companion.initWith("ug_container");
        envConfiguratorInitWith.setCacheCapacity(32);
        LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
        envConfiguratorInitWith.setDebug(luckyCatConfigManager2.isDebug());
        envConfiguratorInitWith.setNetworkExecutor((INetworkExecutor) new C455840HnP());
        C436250Gwu c436250Gwu = C436220Gwr.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(c436250Gwu, "TTExecutors.getNormalExecutor()");
        envConfiguratorInitWith.setWorkerExecutor((Executor) c436250Gwu);
        envConfiguratorInitWith.setLocalStorage((ILocalStorage) new C1158470g8w());
        envConfiguratorInitWith.setConfigProvider((IConfigProvider) new C1158290g8e());
        envConfiguratorInitWith.setLogger(new IPrefetchLogger() { // from class: X.0g8a
            @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
            public final void onLog(int i, String str) {
                C1160410gC4.LIZ("LuckyCatBulletImpl", str);
            }

            @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
            public final void onLog(int i, String str, Throwable th) {
                C1160410gC4.LIZIZ("LuckyCatBulletImpl", str);
            }
        });
        envConfiguratorInitWith.setMonitor(new IMonitor() { // from class: X.0g8k
            @Override // com.bytedance.ies.tools.prefetch.IMonitor
            public final void onConfigLoaded(boolean z, String str) {
            }

            @Override // com.bytedance.ies.tools.prefetch.IMonitor
            public final void onDataFetched(PrefetchRequest prefetchRequest, long j, boolean z, PrefetchProcess.HitState hitState) {
            }
        });
        this.mPrefetchProcessor = envConfiguratorInitWith.apply();
    }

    public final void refreshPrefixInMainThread() {
        C1156270g5O defaultGeckoConfigInfo;
        List<String> listLJI;
        Object objCreateFailure;
        ResourceLoaderConfig resourceLoaderConfig = this.mResourceLoaderConfig;
        if (resourceLoaderConfig == null) {
            return;
        }
        if (LuckyCatConfigManager.getInstance().enableMultiAk()) {
            resourceLoaderConfig.setEnableRemoteConfig(true);
            try {
                ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
                if (iLuckyDogService != null) {
                    Object staticSettingsByKey = iLuckyDogService.getStaticSettingsByKey("data.common_info.extra.container.static_prefix_ak");
                    if (staticSettingsByKey instanceof JSONObject) {
                        Iterator<String> itKeys = ((JSONObject) staticSettingsByKey).keys();
                        Intrinsics.checkExpressionValueIsNotNull(itKeys, "staticPrefixAk.keys()");
                        while (itKeys.hasNext()) {
                            String it = itKeys.next();
                            Map<String, String> defaultPrefix2Ak = resourceLoaderConfig.getDefaultPrefix2Ak();
                            if (defaultPrefix2Ak != null) {
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                String strOptString = ((JSONObject) staticSettingsByKey).optString(it);
                                Intrinsics.checkExpressionValueIsNotNull(strOptString, "staticPrefixAk.optString(it)");
                                defaultPrefix2Ak.put(it, strOptString);
                            }
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletImpl", "refreshPrefixInMainThread", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("多ak配置失败 ");
                sb.append(thM1869exceptionOrNullimpl);
                C1160410gC4.LIZ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
            }
        }
        List<String> prefix = resourceLoaderConfig.getPrefix();
        if (prefix != null && (defaultGeckoConfigInfo = C1156280g5P.b.getDefaultGeckoConfigInfo()) != null && (listLJI = defaultGeckoConfigInfo.LJI()) != null && !listLJI.isEmpty()) {
            for (String str : listLJI) {
                if (str != null && !StringsKt__StringsKt.isBlank(str) && !prefix.contains(str)) {
                    try {
                        if (TypeIntrinsics.isMutableList(prefix)) {
                            prefix.add(str);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.LuckyCatBulletImpl", "refreshPrefixInMainThread", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public void initBulletServices() {
        boolean zBooleanValue;
        ILoaderDepender bulletResourceLoaderDepender;
        List<String> listMutableListOf;
        String str;
        String str2;
        String deviceId;
        List<String> listLJI;
        if (this.mIsInit) {
            return;
        }
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (!luckyCatConfigManager.isBulletInit()) {
            C1160410gC4.LIZJ("LuckyCatBulletImpl", "try init bullet");
            long jCurrentTimeMillis = System.currentTimeMillis();
            LuckyCatConfigManager.getInstance().tryInitBullet();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bullet init time : ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
        }
        initPrefetchProcessor();
        ServiceMap.Builder builder = new ServiceMap.Builder();
        builder.bid("BDUG_BID");
        builder.register(IBridgeService.class, new BaseBridgeService() { // from class: X.0g7S
            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<MethodFinder> createMethodFinder(ContextProviderFactory contextProviderFactory) {
                return CollectionsKt__CollectionsKt.mutableListOf(new C1430110nD4(contextProviderFactory), new C1430090nD2(contextProviderFactory), new C1430120nD5(contextProviderFactory));
            }

            public static void LJJLIIIJLLLLLLLZ(final boolean z) {
                String str3;
                LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager2.isDebug() && C1150310fvm.LIZ().LIZLLL("show_use_xbridge_toast", Boolean.TRUE)) {
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
                        Context appContext = luckyCatConfigManager3.getAppContext();
                        if (z) {
                            str3 = "use xbridge3";
                        } else {
                            str3 = "use xbridge2";
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(appContext, str3, 1));
                        return;
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "LuckyCatBulletBridgeService_showBridgeInfo");
                    transmitHandler.post(new Runnable() { // from class: X.0WAu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4;
                            LuckyCatConfigManager luckyCatConfigManager4 = LuckyCatConfigManager.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager4, "LuckyCatConfigManager.getInstance()");
                            Context appContext2 = luckyCatConfigManager4.getAppContext();
                            if (z) {
                                str4 = "use xbridge3";
                            } else {
                                str4 = "use xbridge2";
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(appContext2, str4, 1));
                        }
                    });
                }
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final void beforePageRender(ContextProviderFactory contextProviderFactory) {
                LJJLIIIJLLLLLLLZ(true);
                contextProviderFactory.registerWeakHolder(Context.class, contextProviderFactory.provideInstance(Context.class));
                contextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0g7T
                    @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
                    public final String getNameSpace() {
                        return "luckycat";
                    }
                });
                final C1157510g7O c1157510g7O = new C1157510g7O(contextProviderFactory);
                contextProviderFactory.registerHolder(InterfaceC1155450g44.class, c1157510g7O);
                contextProviderFactory.registerHolder(InterfaceC1152050fya.class, new C1152840fzr(contextProviderFactory));
                contextProviderFactory.registerHolder(InterfaceC1151290fxM.class, LuckyCatConfigManager.getInstance().createAppDownloadManager(new InterfaceC1525430pgo() { // from class: X.0g7P
                    @Override // X.InterfaceC1525430pgo
                    public final void LIZ(JSONObject jSONObject) {
                        if (Intrinsics.areEqual("luckycatEventDownloadStatus", "luckycatEventDownloadStatus")) {
                            C1157510g7O c1157510g7O2 = c1157510g7O;
                            if (c1157510g7O2 != null) {
                                c1157510g7O2.sendEvent("luckycatOnDownloadStatusChang", jSONObject);
                            }
                        } else {
                            C1157510g7O c1157510g7O3 = c1157510g7O;
                            if (c1157510g7O3 != null) {
                                c1157510g7O3.sendEvent("luckycatEventDownloadStatus", jSONObject);
                            }
                        }
                        C1159330gAK.LIZJ("down_load", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                }));
                contextProviderFactory.registerHolder(XRequestMethod.IRequestInterceptor.class, new C0KZX());
            }

            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IBridgeMethod> createBridges(ContextProviderFactory contextProviderFactory) {
                Object objNewInstance;
                LJJLIIIJLLLLLLLZ(false);
                List<Class<? extends XBridgeMethod>> registeredXBridge = LuckyCatConfigManager.getInstance().getRegisteredXBridge(true);
                if (registeredXBridge == null) {
                    registeredXBridge = new ArrayList<>();
                }
                List<Class<? extends XBridgeMethod>> xBridge = C1156000g4x.b.getXBridge();
                if (xBridge != null && (true ^ xBridge.isEmpty())) {
                    registeredXBridge.addAll(xBridge);
                }
                Iterator<T> it = registeredXBridge.iterator();
                while (it.hasNext()) {
                    XBridge.INSTANCE.registerMethod((Class) it.next(), XBridgePlatformType.ALL, "luckycat");
                }
                XBridge.INSTANCE.registerMethod(XRequestMethod.class, XBridgePlatformType.ALL, "luckycat");
                XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
                xContextProviderFactory.registerWeakHolder(Context.class, contextProviderFactory.provideInstance(Context.class));
                xContextProviderFactory.registerWeakHolder(ContextProviderFactory.class, contextProviderFactory);
                xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0g7U
                    @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
                    public final String getNameSpace() {
                        return "luckycat";
                    }
                });
                final C1157510g7O c1157510g7O = new C1157510g7O(contextProviderFactory);
                xContextProviderFactory.registerHolder(InterfaceC1155450g44.class, c1157510g7O);
                xContextProviderFactory.registerHolder(InterfaceC1152050fya.class, new C1152840fzr(contextProviderFactory));
                xContextProviderFactory.registerHolder(InterfaceC1151290fxM.class, LuckyCatConfigManager.getInstance().createAppDownloadManager(new InterfaceC1525430pgo() { // from class: X.0g7Q
                    @Override // X.InterfaceC1525430pgo
                    public final void LIZ(JSONObject jSONObject) {
                        if (Intrinsics.areEqual("luckycatEventDownloadStatus", "luckycatEventDownloadStatus")) {
                            C1157510g7O c1157510g7O2 = c1157510g7O;
                            if (c1157510g7O2 != null) {
                                c1157510g7O2.sendEvent("luckycatOnDownloadStatusChang", jSONObject);
                            }
                        } else {
                            C1157510g7O c1157510g7O3 = c1157510g7O;
                            if (c1157510g7O3 != null) {
                                c1157510g7O3.sendEvent("luckycatEventDownloadStatus", jSONObject);
                            }
                        }
                        C1159330gAK.LIZJ("down_load", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                }));
                xContextProviderFactory.registerHolder(XRequestMethod.IRequestInterceptor.class, new C0KZX());
                ArrayList arrayList = new ArrayList();
                IPlatformDataProcessor iPlatformDataProcessor = null;
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.xbridge.platform.lynx.LynxPlatformDataProcessor");
                    if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                        objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                    } else {
                        objNewInstance = null;
                    }
                    if (!(objNewInstance instanceof IPlatformDataProcessor)) {
                        objNewInstance = null;
                    }
                    iPlatformDataProcessor = (IPlatformDataProcessor) objNewInstance;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletBridgeService", "getLynxPlatformDataProcessor", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (iPlatformDataProcessor != null) {
                    arrayList.add(iPlatformDataProcessor);
                }
                return XBridgeBulletStarter.registerXBridgeModuleBridge(xContextProviderFactory, contextProviderFactory, arrayList, "luckycat");
            }
        });
        builder.register(IWebKitService.class, new WebKitService(null, null));
        builder.register(IMonitorReportService.class, getMonitorService());
        builder.register(ILynxGlobalConfigService.class, new LuckyCatBulletLynxGlobalConfigService(this));
        builder.register(IWebGlobalConfigService.class, new BaseWebGlobalConfigService() { // from class: X.0g5p
            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
            public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory contextProviderFactory) {
                return new IBulletLifeCycle.Base() { // from class: X.0g3K
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        super.onLoadUriSuccess(uri, iKitViewService);
                        if (!((ArrayList) C1154970g3I.LIZIZ).isEmpty()) {
                            C1154970g3I.LIZIZ(uri.toString());
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                        String sessionId;
                        InterfaceC1151290fxM interfaceC1151290fxM;
                        super.onKitViewDestroy(uri, iKitViewService, th);
                        if (C818870Vxa.LIZ.LJII()) {
                            if (iKitViewService == null || (sessionId = iKitViewService.getSessionId()) == null) {
                                sessionId = "";
                            }
                            if (!TextUtils.isEmpty(sessionId) && (interfaceC1151290fxM = (InterfaceC1151290fxM) C1509930pHo.LIZ(sessionId).provideInstance(InterfaceC1151290fxM.class)) != null) {
                                interfaceC1151290fxM.onDestroy();
                            }
                        }
                    }
                };
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory contextProviderFactory) {
                return new BulletWebViewClient() { // from class: X.19CO
                    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
                    public final void LIZIZ(IWebKitViewService iWebKitViewService) {
                        View viewRealView;
                        this.a = iWebKitViewService;
                        View view = null;
                        if (iWebKitViewService != null) {
                            viewRealView = iWebKitViewService.realView();
                        } else {
                            viewRealView = null;
                        }
                        if (viewRealView instanceof WebView) {
                            view = viewRealView;
                        }
                        final WebView webView = (WebView) view;
                        if (webView != null) {
                            webView.setDownloadListener(new DownloadListener() { // from class: X.11Ws
                                @Override // android.webkit.DownloadListener
                                public final void onDownloadStart(final String str3, String str4, String str5, String str6, long j) throws JSONException {
                                    C1160410gC4.LIZJ("LuckyCatDownloadUtils", "current  url is can download");
                                    String url = webView.getUrl();
                                    if (str3 == null) {
                                        C1160410gC4.LIZIZ("LuckyCatDownloadUtils", "current download url is null");
                                        return;
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.putOpt("business", "ug_h5");
                                    jSONObject.putOpt("download_url", str3);
                                    jSONObject.putOpt("origin_page_url", url);
                                    AdDownloadModel.Builder builder2 = new AdDownloadModel.Builder();
                                    builder2.setDownloadUrl(str3);
                                    builder2.setExtra(jSONObject);
                                    builder2.setIsAd(false);
                                    AdDownloadModel adDownloadModelBuild = builder2.build();
                                    AdWebViewDownloadManager adWebViewDownloadManagerCreateWebAppDownloadManager = LuckyCatConfigManager.getInstance().createWebAppDownloadManager();
                                    LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                                    adWebViewDownloadManagerCreateWebAppDownloadManager.tryStartDownload(luckyCatConfigManager2.getAppContext(), "", true, adDownloadModelBuild, new C11M7() { // from class: X.11M8
                                        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                                        public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                                            Integer numValueOf;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("current download url");
                                            sb2.append(str3);
                                            sb2.append(" is fail");
                                            if (downloadShortInfo != null) {
                                                numValueOf = Integer.valueOf(downloadShortInfo.failStatus);
                                            } else {
                                                numValueOf = null;
                                            }
                                            sb2.append(numValueOf);
                                            C1160410gC4.LIZIZ("LuckyCatDownloadUtils", StringBuilderCache.release(sb2));
                                        }
                                    }, adDownloadModelBuild.hashCode());
                                }
                            });
                        }
                    }
                };
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Map<String, Object> getConstants(ContextProviderFactory contextProviderFactory) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("startup_type", Integer.valueOf(!LifecycleSDK.LIZ() ? 1 : 0));
                linkedHashMap.put("first_open_app", Integer.valueOf(C1156290g5Q.LIZ() ? 1 : 0));
                linkedHashMap.put("network_quality_info", Integer.valueOf(TTNetInit.getEffectiveConnectionType()));
                linkedHashMap.put("lucky_session_id", C1154970g3I.LIZJ());
                linkedHashMap.put("lucky_session_id_time", C1154970g3I.LIZLLL());
                LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                luckyCatSettingsManger.getClass();
                Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_inject_host_globalprops");
                if (!(objLJIIJ instanceof Boolean) || ((Boolean) objLJIIJ).booleanValue()) {
                    LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                    C1156550g5q appInfo = luckyCatConfigManager2.getAppInfo();
                    if (appInfo != null) {
                        C1160410gC4.LIZJ("bullet", "webView getConstants appInfo inject start");
                        long j = appInfo.LJ;
                        if (j == null) {
                            j = -1L;
                        }
                        linkedHashMap.put("updateVersionCode", j);
                        String str3 = appInfo.LIZIZ;
                        String str4 = "";
                        if (str3 == null) {
                            str3 = "";
                        }
                        linkedHashMap.put("channel", str3);
                        String str5 = appInfo.LIZ;
                        if (str5 == null) {
                            str5 = "";
                        }
                        linkedHashMap.put("appName", str5);
                        long j2 = appInfo.LIZLLL;
                        if (j2 == null) {
                            j2 = -1L;
                        }
                        linkedHashMap.put("appVersion", j2);
                        long j3 = appInfo.LJ;
                        if (j3 == null) {
                            j3 = -1L;
                        }
                        linkedHashMap.put("updateVersionCode", j3);
                        if (TextUtils.isEmpty(appInfo.LJFF)) {
                            C1160410gC4.LIZIZ("bullet", "webView host app inject aid is null");
                        }
                        String str6 = appInfo.LJFF;
                        if (str6 == null) {
                            str6 = "";
                        }
                        linkedHashMap.put("aid", str6);
                        String str7 = appInfo.LIZJ;
                        if (str7 != null) {
                            str4 = str7;
                        }
                        linkedHashMap.put("appVersionName", str4);
                    }
                }
                return linkedHashMap;
            }
        });
        builder.register(ISettingService.class, new SettingService());
        builder.register(IPopUpService.class, new PopUpService(new PopupConfig(BulletPopupFragment.class)));
        builder.register(InterfaceC1161110gDC.class, new C1161010gD2());
        LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
        C1158610g9A appExtraConfig = luckyCatConfigManager2.getAppExtraConfig();
        if (appExtraConfig == null || appExtraConfig.LJ) {
            builder.register(IViewService.class, new IViewService() { // from class: X.0g6K
                @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
                public final String getBid() {
                    return "BDUG_BID";
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
                public final void onRegister(String str3) {
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
                public final void onUnRegister() {
                }

                @Override // com.bytedance.ies.bullet.service.base.IViewService
                public final FrameLayout.LayoutParams getErrorViewLayoutParams(String str3) {
                    return new FrameLayout.LayoutParams(-1, -1);
                }

                @Override // com.bytedance.ies.bullet.service.base.IViewService
                public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String str3) {
                    return new FrameLayout.LayoutParams(-1, -1);
                }

                @Override // com.bytedance.ies.bullet.service.base.IViewService
                public final IBulletViewProvider.IBulletTitleBarProvider getTitleBarProvider(String str3) {
                    return IViewService.DefaultImpls.getTitleBarProvider(this, str3);
                }

                @Override // com.bytedance.ies.bullet.service.base.IViewService
                public final IErrorView createErrorView(Context context, String str3) {
                    return new C1156810g6G(context);
                }

                @Override // com.bytedance.ies.bullet.service.base.IViewService
                public final ILoadingView createLoadingView(Context context, String str3) {
                    return new ILoadingView(context) { // from class: X.0g6H
                        public final InterfaceC1156980g6X a;

                        @Override // com.bytedance.ies.bullet.service.base.ILoadingView
                        public final View getView() {
                            InterfaceC1156980g6X interfaceC1156980g6X = this.a;
                            if (interfaceC1156980g6X == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("realErrorView");
                            }
                            ViewGroup view = interfaceC1156980g6X.getView();
                            Intrinsics.checkExpressionValueIsNotNull(view, "realErrorView.view");
                            return view;
                        }

                        @Override // com.bytedance.ies.bullet.service.base.ILoadingView
                        public final void hide() {
                            InterfaceC1156980g6X interfaceC1156980g6X = this.a;
                            if (interfaceC1156980g6X == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("realErrorView");
                            }
                            ViewGroup view = interfaceC1156980g6X.getView();
                            Intrinsics.checkExpressionValueIsNotNull(view, "realErrorView.view");
                            view.setVisibility(8);
                        }

                        @Override // com.bytedance.ies.bullet.service.base.ILoadingView
                        public final void show() {
                            InterfaceC1156980g6X interfaceC1156980g6X = this.a;
                            if (interfaceC1156980g6X == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("realErrorView");
                            }
                            ViewGroup view = interfaceC1156980g6X.getView();
                            Intrinsics.checkExpressionValueIsNotNull(view, "realErrorView.view");
                            view.setVisibility(0);
                        }

                        {
                            InterfaceC1156980g6X pluginErrorView = LuckyCatConfigManager.getInstance().getPluginErrorView(context);
                            pluginErrorView = pluginErrorView == null ? new C1157110g6k(context) : pluginErrorView;
                            this.a = pluginErrorView;
                            pluginErrorView.showLoadingView();
                        }
                    };
                }
            });
        }
        C1160410gC4.LIZJ("LuckyCatBulletImpl", "initBulletServices exec");
        PrefetchProcessor prefetchProcessor = this.mPrefetchProcessor;
        if (prefetchProcessor != null) {
            builder.register(IPrefetchService.class, new PrefetchService(prefetchProcessor, "__prefetch"));
        }
        ServiceMap serviceMapBuild = builder.build();
        GlobalSchemaConfig globalSchemaConfig = new GlobalSchemaConfig(new BulletSchemaMonitor("BDUG_BID"));
        globalSchemaConfig.addInterceptor(new SchemaInterceptor() { // from class: X.0ps3
            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public final boolean convert(ISchemaMutableData iSchemaMutableData) {
                String path;
                StringBuilder sb2 = new StringBuilder();
                String scheme = iSchemaMutableData.getScheme();
                if (scheme == null || StringsKt__StringsKt.isBlank(scheme)) {
                    return false;
                }
                String string = iSchemaMutableData.getOriginUrl().toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "schemaData.originUrl.toString()");
                if (!C1155470g46.LJIIL(string) && !C1155470g46.LJIIJJI(string)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("schema ");
                    string.toString();
                    sb3.append(string);
                    sb3.append(" not luckycat schema");
                    StringBuilderCache.release(sb3);
                    return false;
                }
                SchemaUIConfig schemaUIConfig = SchemaUIConfig.createConfig(string);
                iSchemaMutableData.addParam("surl", new StringParam(C1155470g46.LJFF(string)), true);
                if (C1155470g46.LJIIL(string)) {
                    iSchemaMutableData.setPath("lynx_page");
                } else {
                    iSchemaMutableData.setPath("lynxview_popup");
                    iSchemaMutableData.addParam("view_cache_key", new StringParam(String.valueOf(System.currentTimeMillis())), false);
                }
                Intrinsics.checkExpressionValueIsNotNull(schemaUIConfig, "schemaUIConfig");
                if (schemaUIConfig.isCancelAnimation()) {
                    iSchemaMutableData.removeParam("cancel_animation");
                    iSchemaMutableData.addParam("loading_duration", new IntegerParam(0), false);
                }
                if (schemaUIConfig.isPreloadPopup()) {
                    iSchemaMutableData.removeParam("preload_popup");
                    iSchemaMutableData.addParam("show_on_success", new IntegerParam(1), false);
                } else {
                    iSchemaMutableData.removeParam("preload_popup");
                    iSchemaMutableData.addParam("show_on_success", new IntegerParam(0), false);
                }
                String statusBarTextColor = schemaUIConfig.getStatusBarTextColor();
                iSchemaMutableData.removeParam("status_bar_color");
                iSchemaMutableData.removeParam("status_bar_text_color");
                if (!TextUtils.isEmpty(statusBarTextColor)) {
                    iSchemaMutableData.addParam("status_font_mode", new StringParam(statusBarTextColor), false);
                }
                boolean zLJIIL = C1155470g46.LJIIL(string);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("is page : ");
                sb4.append(zLJIIL);
                sb2.append(StringBuilderCache.release(sb4));
                sb2.append("\n");
                if (zLJIIL && !C1155470g46.LJIIIIZZ(string)) {
                    String containerBgColor = schemaUIConfig.getContainerBgColor();
                    if (TextUtils.isEmpty(containerBgColor)) {
                        iSchemaMutableData.addParam("bg_color", new StringParam("#FFFFFF"), false);
                        iSchemaMutableData.removeParam("container_bgcolor");
                    } else {
                        iSchemaMutableData.addParam("bg_color", new StringParam(containerBgColor), false);
                        iSchemaMutableData.removeParam("container_bgcolor");
                    }
                }
                String strLJFF = C1155470g46.LJFF(string);
                if (!TextUtils.isEmpty(strLJFF)) {
                    Uri uri = Uri.parse(strLJFF);
                    Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                    path = uri.getPath();
                } else {
                    path = "";
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("path : ");
                sb5.append(path);
                sb2.append(StringBuilderCache.release(sb5));
                sb2.append("\n");
                if (LuckyCatConfigManager.getInstance().enableUseXBridge3(path)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("enable use bridge3 path: ");
                    sb6.append(path);
                    sb2.append(StringBuilderCache.release(sb6));
                    sb2.append("\n");
                    iSchemaMutableData.addParam("use_xbridge3", new StringParam(ProfileManager.VERSION), false);
                }
                if (LuckyCatConfigManager.getInstance().useBulletPrefetch(string)) {
                    sb2.append("enable bullet prefetch\n");
                    iSchemaMutableData.addParam("disable_prefetch", new BooleanParam(Boolean.FALSE), true);
                } else {
                    sb2.append("disalbe bullet prefetch\n");
                    iSchemaMutableData.addParam("disable_prefetch", new BooleanParam(Boolean.TRUE), true);
                }
                C1160410gC4.LIZJ("LuckyCatBulletImpl", sb2.toString());
                return true;
            }
        });
        globalSchemaConfig.addInterceptor(new BulletInterceptor("BDUG_BID"));
        globalSchemaConfig.addInterceptor(new FallbackUrlInterceptor());
        SchemaService.Companion.getInstance().bindConfig("BDUG_BID", globalSchemaConfig);
        ServiceCenter.Companion.instance().bind("BDUG_BID", serviceMapBuild);
        StandardServiceManager standardServiceManager = StandardServiceManager.INSTANCE;
        standardServiceManager.put("BDUG_BID", new RouterService("BDUG_BID", new DefaultRouterInterceptor()));
        standardServiceManager.put("BDUG_BID", new PreRenderService("BDUG_BID", new PreRenderConfig.Builder().build()), IPreRenderService.class);
        LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
        Context appContext = luckyCatConfigManager3.getAppContext();
        Intrinsics.checkExpressionValueIsNotNull(appContext, "LuckyCatConfigManager.getInstance().appContext");
        String defaultGeckoKey = C1156280g5P.b.getDefaultGeckoKey();
        if (StringsKt__StringsKt.isBlank(defaultGeckoKey)) {
            LuckyCatConfigManager luckyCatConfigManager4 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager4, "LuckyCatConfigManager.getInstance()");
            if (luckyCatConfigManager4.isDebug()) {
                defaultGeckoKey = "790726a9aad935da182d7f2de6d4140e";
            } else {
                defaultGeckoKey = "5732db7721bbec6f51a3dde6714837a2";
            }
        }
        String strLIZ = C827310WQs.LIZ(appContext);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("offlineDir: ");
        sb2.append(strLIZ);
        C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", StringBuilderCache.release(sb2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_new_gecko_logic");
        if (objLJIIJ instanceof Boolean) {
            zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", "getLuckyCatLynxResourceConfig, enableNewGeckoLogic = true");
            bulletResourceLoaderDepender = new GeckoXDepender();
            if (LuckyCatConfigManager.getInstance().enableMultiAk()) {
                LuckyCatConfigManager luckyCatConfigManager5 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager5, "LuckyCatConfigManager.getInstance()");
                Map<String, String> ak2FileDirMap = luckyCatConfigManager5.getAk2FileDirMap();
                if (ak2FileDirMap != null) {
                    for (Map.Entry<String, String> entry : ak2FileDirMap.entrySet()) {
                        if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getLuckyCatLynxResourceConfig multiAK, AK=");
                            sb3.append(entry.getKey());
                            sb3.append(",  offlineDir=");
                            sb3.append(entry.getValue());
                            C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", StringBuilderCache.release(sb3));
                            String key = entry.getKey();
                            Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                            String str3 = key;
                            String value = entry.getValue();
                            if (value == null) {
                                value = "";
                            }
                            GeckoConfig geckoConfig = new GeckoConfig(str3, value, bulletResourceLoaderDepender, false, false);
                            String key2 = entry.getKey();
                            Intrinsics.checkExpressionValueIsNotNull(key2, "it.key");
                            linkedHashMap.put(key2, geckoConfig);
                        }
                    }
                }
            }
        } else {
            C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", "getLuckyCatLynxResourceConfig, enableNewGeckoLogic = false");
            bulletResourceLoaderDepender = new BulletResourceLoaderDepender(appContext);
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        GeckoConfig geckoConfig2 = new GeckoConfig(defaultGeckoKey, strLIZ, bulletResourceLoaderDepender, false, false);
        LuckyCatConfigManager luckyCatConfigManager6 = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager6, "LuckyCatConfigManager.getInstance()");
        C1156550g5q appInfo = luckyCatConfigManager6.getAppInfo();
        C1156280g5P c1156280g5P = C1156280g5P.b;
        C1156270g5O defaultGeckoConfigInfo = c1156280g5P.getDefaultGeckoConfigInfo();
        if (defaultGeckoConfigInfo != null && (listLJI = defaultGeckoConfigInfo.LJI()) != null) {
            String.valueOf(listLJI.size());
        }
        C1156270g5O defaultGeckoConfigInfo2 = c1156280g5P.getDefaultGeckoConfigInfo();
        if (defaultGeckoConfigInfo2 == null || (listMutableListOf = defaultGeckoConfigInfo2.LJI()) == null || listMutableListOf.isEmpty()) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("/growth/luckycat/lynx", "/growth/luckycat/web", "/growth/luckycat/h5");
        }
        if (appInfo == null || (str = appInfo.LJFF) == null) {
            str = "";
        }
        if (appInfo == null || (str2 = appInfo.LIZJ) == null) {
            str2 = "";
        }
        try {
            deviceId = LuckyCatConfigManager.getInstance().getDidOrCacheDid(appContext);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.BulletLuckyCatLynxResourceConfig", "gdid", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyCatConfigManager luckyCatConfigManager7 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager7, "LuckyCatConfigManager.getInstance()");
            deviceId = luckyCatConfigManager7.getDeviceId();
        }
        if (deviceId == null) {
            deviceId = "";
        }
        ResourceLoaderConfig resourceLoaderConfig = new ResourceLoaderConfig("gecko.zijieapi.com", "CN", listMutableListOf, str, str2, deviceId, geckoConfig2, linkedHashMap, new DownloaderDepend(), null, null, false);
        if (LuckyCatConfigManager.getInstance().enableMultiAk()) {
            resourceLoaderConfig.setEnableRemoteConfig(true);
            LuckyCatConfigManager luckyCatConfigManager8 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager8, "LuckyCatConfigManager.getInstance()");
            Map<String, String> prefix2AKMap = luckyCatConfigManager8.getPrefix2AKMap();
            if (prefix2AKMap != null) {
                C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", "多ak注入");
                Map<String, String> defaultPrefix2Ak = resourceLoaderConfig.getDefaultPrefix2Ak();
                if (defaultPrefix2Ak != null) {
                    defaultPrefix2Ak.putAll(prefix2AKMap);
                }
            }
        }
        ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
        resourceLoader.register("BDUG_BID", resourceLoaderConfig);
        LuckyCatSettingsManger luckyCatSettingsManger2 = C818870Vxa.LIZ;
        luckyCatSettingsManger2.getClass();
        Object objLJIIJ2 = luckyCatSettingsManger2.LJIIJ("common", "enable_new_gecko_logic");
        if (!(objLJIIJ2 instanceof Boolean) || ((Boolean) objLJIIJ2).booleanValue()) {
            ResourceLoaderService resourceLoaderServiceWith = resourceLoader.with("BDUG_BID", "default_bid");
            for (Map.Entry<String, GeckoConfig> entry2 : resourceLoaderConfig.getGeckoConfigs().entrySet()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("rlService.registerGeckoConfig: ak=");
                sb4.append(entry2.getKey());
                sb4.append(",  rootDir=");
                sb4.append(entry2.getValue());
                C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", StringBuilderCache.release(sb4));
                resourceLoaderServiceWith.registerGeckoConfig(entry2.getKey(), entry2.getValue());
            }
        }
        this.mResourceLoaderConfig = resourceLoaderConfig;
        LuckyCatConfigManager luckyCatConfigManager9 = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager9, "LuckyCatConfigManager.getInstance()");
        Context appContext2 = luckyCatConfigManager9.getAppContext();
        if (appContext2 != null) {
            PrefetchV2.INSTANCE.initialize(appContext2);
        }
        PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
        prefetchV2.registerPrefetchProcessor("luckycat", new com.bytedance.ies.bullet.prefetchv2.PrefetchProcessor() { // from class: X.0g8i
            @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchProcessor
            public final com.bytedance.ies.bullet.prefetchv2.INetworkExecutor provideNetworkExecutor() {
                return new C455850HnQ();
            }
        });
        prefetchV2.registerPrefetchProcessor("lucky_page", new com.bytedance.ies.bullet.prefetchv2.PrefetchProcessor() { // from class: X.0g8j
            @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchProcessor
            public final com.bytedance.ies.bullet.prefetchv2.INetworkExecutor provideNetworkExecutor() {
                return new C455850HnQ();
            }
        });
        new Object() { // from class: X.0g8n
        };
        new DeviceDepend() { // from class: X.0gAI
            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final boolean LJ() {
                LuckyCatConfigManager luckyCatConfigManager10 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager10, "LuckyCatConfigManager.getInstance()");
                return luckyCatConfigManager10.isFoldDevice();
            }

            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final boolean LJFF() {
                LuckyCatConfigManager luckyCatConfigManager10 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager10, "LuckyCatConfigManager.getInstance()");
                return luckyCatConfigManager10.isPadDevice();
            }
        };
        Lazy lazy = AnnieXRuntime.LIZ;
        this.mIsInit = true;
    }

    public final void setKitServiceRef(WeakReference<IKitViewService> weakReference) {
        this.kitServiceRef = weakReference;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public ILuckyLynxView getLuckyLynxView(Context context) {
        initBulletServices();
        LuckyBulletView luckyBulletView = new LuckyBulletView(context);
        luckyBulletView.bind("BDUG_BID");
        luckyBulletView.setMCurrentScene(Scenes.Card);
        return new LuckyBulletViewWrapper(luckyBulletView);
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public void onGeckoUpdate(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGeckoUpdate v=");
        sb.append(jSONObject.opt("version"));
        sb.append(" group_name=");
        sb.append(jSONObject.opt("group_name"));
        sb.append(" access_key=");
        sb.append(jSONObject.opt("access_key"));
        C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
        PrefetchProcessor prefetchProcessor = this.mPrefetchProcessor;
        if (prefetchProcessor != null) {
            prefetchProcessor.updateConfig(null);
        }
    }

    private final String dealWithLuckyEntranceParams(String str) {
        try {
            if (!C1150310fvm.LIZ().LIZLLL("switch_session_id", Boolean.FALSE)) {
                return str;
            }
            String luckyEntranceEnterFrom = Uri.parse(str).getQueryParameter("lucky_entrance_enter_from");
            if (TextUtils.isEmpty(luckyEntranceEnterFrom)) {
                return str;
            }
            if (!(!((ArrayList) C1154970g3I.LIZIZ).isEmpty())) {
                Intrinsics.checkExpressionValueIsNotNull(luckyEntranceEnterFrom, "luckyEntranceEnterFrom");
                C1154970g3I.LIZ(new C1154980g3J(luckyEntranceEnterFrom, System.currentTimeMillis()));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("lucky_entrance_enter_from");
            String strLIZLLL = C602202Gj.LIZLLL(str, arrayList);
            Intrinsics.checkExpressionValueIsNotNull(strLIZLLL, "UrlUtils.removeQueryPara…ter_from\")\n            })");
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.LuckyCatBulletImpl", "dealWithLuckyEntranceParams", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception:");
            sb.append(e.getMessage());
            C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
            return str;
        }
    }

    private final boolean enablePrefetchForAB(String str) {
        C1160410gC4.LIZJ("LuckyCatBulletImpl", O.C("enablePrefetchForAB : ", str));
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        List<C1155870g4k> listLJIIIIZZ = luckyCatSettingsManger.LJIIIIZZ();
        if (listLJIIIIZZ != null && listLJIIIIZZ.size() > 0) {
            try {
                List<String> list = C1155810g4e.LIZ;
                return C1155810g4e.LIZ(str, listLJIIIIZZ, AFLambdaS383S0000000_25.get$arr$(230));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletImpl", "enablePrefetchForAB", "java/lang/Throwable", ProfileManager.VERSION);
                C1160410gC4.LIZIZ("LuckyCatBulletImpl", Log.getStackTraceString(th));
                return true;
            }
        }
        return true;
    }

    private final void sendNoSafeHostSchemaEvent(String str) throws JSONException {
        Boolean boolValueOf;
        String str2;
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            boolValueOf = Boolean.valueOf(iLuckyDogService.firstStaticSettingHasRequestBack());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str2 = "first_back";
        } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            str2 = "no_first_back";
        } else {
            str2 = "not_init";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("schema", str);
            jSONObject.put("intercept_settings", "static_settings");
            jSONObject.put("first_static_request_back", str2);
            String strLJI = C1155470g46.LJI(str);
            if (strLJI != null) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJI, "?", 0, false, 6, (Object) null);
                if (iIndexOf$default == -1) {
                    jSONObject.put("open_url", strLJI);
                } else {
                    String strSubstring = strLJI.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    jSONObject.put("open_url", strSubstring);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.LuckyCatBulletImpl", "sendNoSafeHostSchemaEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1156380g5Z.onAppLogEvent("lucky_Intercept_no_safe_host_schema", jSONObject);
    }

    private final void tryLuckyCatPrefetch(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str != null) {
            Uri uri = Uri.parse(str);
            if ((uri == null || !uri.getBooleanQueryParameter("disable_prefetch", false)) && !LuckyCatConfigManager.getInstance().useBulletPrefetch(str) && enablePrefetchForAB(str)) {
                InterfaceC1157240g6x interfaceC1157240g6x = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class);
                if (interfaceC1157240g6x != null) {
                    interfaceC1157240g6x.LIZIZ(C1155470g46.LJFF(str));
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disable prefetch. schema = ");
            sb.append(str);
            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
        }
    }

    public final void showDebugWhiteInterceptToast(String str) {
        String host;
        String strLIZJ;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (!luckyCatConfigManager.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Object staticSettingsByKey = null;
        try {
            boolean zLJIIIZ = C1155470g46.LJIIIZ(str);
            if (!zLJIIIZ) {
                if (!C1155470g46.LJIILIIL(str)) {
                    return;
                } else {
                    strLIZJ = C1155470g46.LIZJ(str);
                }
            } else {
                strLIZJ = str;
            }
            if (C1155470g46.LJII(str)) {
                if (!zLJIIIZ) {
                    str = C1155470g46.LIZLLL(Uri.parse(str));
                }
                strLIZJ = str;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.LuckyCatBulletImpl", "showDebugWhiteInterceptToast", "java/lang/Exception", ProfileManager.VERSION);
            host = null;
        }
        if (TextUtils.isEmpty(strLIZJ)) {
            return;
        }
        Uri originUri = Uri.parse(strLIZJ);
        Intrinsics.checkExpressionValueIsNotNull(originUri, "originUri");
        host = originUri.getHost();
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            staticSettingsByKey = iLuckyDogService.getStaticSettingsByKey("data.common_info.extra.container.domain_allowlist");
        }
        if (staticSettingsByKey instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) staticSettingsByKey;
            if (jSONArray.length() > 0) {
                int length = jSONArray.length();
                boolean z = false;
                for (int i = 0; i < length; i++) {
                    if (LuckyCatUtils.LJII(host, jSONArray.optString(i))) {
                        z = true;
                    }
                }
                if (z) {
                    return;
                }
            }
        }
        C823180WAv.LIZ("schema域名没有static_settings白名单内");
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public String getBulletTracertSessionID(Context context, String str) {
        if (context != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            BulletSdk.INSTANCE.ensureDefaultBidReady(context);
            return BulletTracert.INSTANCE.initTimeline(str, "ug", "lucky");
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public InterfaceC1155450g44 getLynxView(Context context, C1157710g7i c1157710g7i) {
        initBulletServices();
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        bulletContainerView.bind("BDUG_BID");
        bulletContainerView.setMCurrentScene(Scenes.Card);
        return new LuckyCatBulletView(bulletContainerView);
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public void sendEventToBulletEventCenter(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEventToBulletEventCenter, event : ");
        sb.append(str);
        sb.append(" params: ");
        DefaultXReadableMapImpl defaultXReadableMapImpl = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
        if (jSONObject != null) {
            defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObject);
        }
        EventCenter.enqueueEvent(new Event(str, System.currentTimeMillis(), defaultXReadableMapImpl));
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public void sendEventToLynxView(String str, JSONObject jSONObject) {
        IKitViewService iKitViewService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEventToLynxView event ");
        sb.append(str);
        sb.append(" params: ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
        WeakReference<IKitViewService> weakReference = this.kitServiceRef;
        if (weakReference != null && (iKitViewService = weakReference.get()) != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            ArrayList arrayList = new ArrayList();
            Object objJsonObjectToJavaOnlyMap = C1157470g7K.b.jsonObjectToJavaOnlyMap(jSONObject);
            if (objJsonObjectToJavaOnlyMap != null) {
                arrayList.add(objJsonObjectToJavaOnlyMap);
            }
            iKitViewService.sendEvent(str, arrayList, false);
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public boolean showPopup(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback, boolean z) {
        return showPopup(fragmentActivity, str, null, iLynxPopupCallback, z);
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    public boolean injectBulletTracertCategory(Context context, String str, String str2, String str3) {
        if (context == null || str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        BulletSdk.INSTANCE.ensureDefaultBidReady(context);
        return BulletTracert.INSTANCE.injectCategory(str, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean openSchema(android.content.Context r11, java.lang.String r12, com.bytedance.ug.sdk.route.IRouteRequestCallback r13, org.json.JSONObject r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletImpl.openSchema(android.content.Context, java.lang.String, com.bytedance.ug.sdk.route.IRouteRequestCallback, org.json.JSONObject):boolean");
    }

    @Override // com.bytedance.ug.sdk.luckycat.service.ILuckyCatLynxPopupService
    public boolean showPopup(FragmentActivity fragmentActivity, String str, JSONObject jSONObject, final ILynxPopupCallback iLynxPopupCallback, boolean z) {
        String strLIZIZ;
        Uri finalUri;
        initBulletServices();
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener(iLynxPopupCallback) { // from class: X.0g63
            public final ILynxPopupCallback a;

            {
                this.a = iLynxPopupCallback;
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onLoadSuccess(IBulletUIComponent iBulletUIComponent) {
                ILynxPopupCallback iLynxPopupCallback2 = this.a;
                if (iLynxPopupCallback2 != null) {
                    iLynxPopupCallback2.onLoadSucceed();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onOpen(IBulletUIComponent iBulletUIComponent) {
                ILynxPopupCallback iLynxPopupCallback2 = this.a;
                if (iLynxPopupCallback2 != null) {
                    iLynxPopupCallback2.onShow();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onClose(IBulletUIComponent iBulletUIComponent) {
                ILynxPopupCallback iLynxPopupCallback2 = this.a;
                if (iLynxPopupCallback2 != null) {
                    iLynxPopupCallback2.onClose(0);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable th) {
                ILynxPopupCallback iLynxPopupCallback2 = this.a;
                if (iLynxPopupCallback2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open bullet popup fail : ");
                    String message = th.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    sb.append(message);
                    iLynxPopupCallback2.onLoadFailed(-1, StringBuilderCache.release(sb));
                }
            }
        });
        if (jSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && !StringsKt__StringsKt.isBlank(next) && jSONObject.opt(next) != null) {
                        Object objOpt = jSONObject.opt(next);
                        Intrinsics.checkExpressionValueIsNotNull(objOpt, "initData.opt(it)");
                        linkedHashMap.put(next, objOpt);
                    }
                }
            }
            if (!linkedHashMap.isEmpty()) {
                LynxInitDataWrapper.Companion.getClass();
                routerOpenConfig.setLynxInitData(LynxInitDataWrapper.Companion.LIZ(linkedHashMap));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema : ");
        sb.append(str);
        sb.append(" + activity : ");
        sb.append(fragmentActivity);
        StringBuilderCache.release(sb);
        try {
            strLIZIZ = C1155860g4j.LIZIZ(str);
        } catch (Throwable th) {
            th = th;
            strLIZIZ = str;
        }
        try {
            finalUri = Uri.parse(C1155910g4o.LIZ(strLIZIZ));
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletImpl", "showPopup", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("open schema exception and exception msg is:");
            sb2.append(th.getMessage());
            C1160410gC4.LIZIZ("LuckyCatBulletImpl", StringBuilderCache.release(sb2));
            finalUri = Uri.parse(strLIZIZ);
            Intrinsics.checkExpressionValueIsNotNull(finalUri, "finalUri");
            C823050WAi.LIZ(finalUri);
            C1160410gC4.LIZJ("LuckyCatBulletImpl", "open schema : " + str + " + activity : " + fragmentActivity);
            return BulletSdk.INSTANCE.open(fragmentActivity, finalUri, routerOpenConfig, "BDUG_BID");
        }
        Intrinsics.checkExpressionValueIsNotNull(finalUri, "finalUri");
        C823050WAi.LIZ(finalUri);
        C1160410gC4.LIZJ("LuckyCatBulletImpl", "open schema : " + str + " + activity : " + fragmentActivity);
        return BulletSdk.INSTANCE.open(fragmentActivity, finalUri, routerOpenConfig, "BDUG_BID");
    }
}
