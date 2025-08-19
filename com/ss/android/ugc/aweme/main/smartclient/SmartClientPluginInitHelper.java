package com.ss.android.ugc.aweme.main.smartclient;

import X.C1294050jfc;
import X.C1294070jfe;
import X.C13W9;
import X.C19948512ue;
import X.C215293197g;
import X.C2219431Bn0;
import X.C997103oM;
import X.InterfaceC1257520iih;
import X.InterfaceC789150Uqk;
import Y.AContinuationS685S0100000_40;
import android.app.Application;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.ILegouMallService;
import com.bytedance.aweme.smart_client_api.SmartClientLiteModeConfig;
import com.bytedance.aweme.smart_client_api.SmartClientLog;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.aweme.smart_client_api.utils.IHostUidCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.LiteHostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.LiteHostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.PreHostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.PreHostSetupWatcher;
import com.bytedance.pitaya.api.util.ContextContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl.LegouMallServiceDefaultImpl;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachServiceImpl;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.anchor.preload.PoiPreloadServiceImp;
import com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SmartClientPluginInitHelper {
    public static boolean hasLoadedPlugin;
    public static boolean hasReportedPluginReady;
    public static boolean hasTryLoadPitaya;
    public static long pitayaInitBeginTime;
    public static long pitayaPluginLoadTime;
    public static final SmartClientPluginInitHelper INSTANCE = new SmartClientPluginInitHelper();
    public static String callerClassName = "unknown";
    public static double randomSample = Math.random();

    public final boolean hasTryLoadPitaya() {
        return hasTryLoadPitaya;
    }

    private final void registerHostWatcher() {
        HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper.registerHostWatcher.1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                IExternalInnerPushService innerPushService;
                SmartClientPluginInitHelper.INSTANCE.reportLiteInit(3, z);
                C13W9.LIZIZ(z);
                SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSetupNormal success = ");
                sb.append(z);
                smartClientLog.i("BusinessTasks", StringBuilderCache.release(sb));
                if (ABManager.getInstance().getBooleanValue(true, "enable_pull_live_push_use_smart_client", 31744, false)) {
                    SmartClientManager.INSTANCE.registerAttributeProvider("innerpush_livetrigger", AFLambdaS353S0000000_1.get$arr$(333));
                }
                InnerPushService.createIInnerPushServicebyMonsterPlugin(false).initInnerPushPitaya(false);
                IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (innerPushService = iIMServiceCreateIIMServicebyMonsterPlugin.getInnerPushService()) != null) {
                    innerPushService.LIZ();
                }
                if (MsgReachFrameConfigAB.LIZ()) {
                    MsgReachServiceImpl.LIZ().LJIIIZ();
                }
                C215293197g.LIZIZ.LJJIFFI().LIZ();
                SmartServiceManager smartServiceManagerInstance = SmartServiceManager.Companion.instance();
                C19948512ue c19948512ue = new C19948512ue();
                c19948512ue.LJIIJJI(Boolean.valueOf(z), "success");
                c19948512ue.LJIIJJI(Long.valueOf(MLConstants.LIZ()), "gap");
                smartServiceManagerInstance.onNotifyCommonEvent("on_pitaya_setup_normal", c19948512ue);
            }
        });
        LiteHostSetupWatcher.INSTANCE.registerListener(new LiteHostSetupListener() { // from class: com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper.registerHostWatcher.2
            @Override // com.bytedance.pitaya.api.mutilinstance.LiteHostSetupListener
            public void onLiteHostSetup(boolean z) {
                SmartClientPluginInitHelper.INSTANCE.reportLiteInit(2, z);
                C13W9.LIZIZ(z);
                SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSetupLite success = ");
                sb.append(z);
                smartClientLog.i("BusinessTasks", StringBuilderCache.release(sb));
                if (MsgReachFrameConfigAB.LIZ()) {
                    MsgReachServiceImpl.LIZ().LJIIIZ();
                }
                SmartServiceManager smartServiceManagerInstance = SmartServiceManager.Companion.instance();
                C19948512ue c19948512ue = new C19948512ue();
                c19948512ue.LJIIJJI(Boolean.valueOf(z), "success");
                c19948512ue.LJIIJJI(Long.valueOf(MLConstants.LIZ()), "gap");
                smartServiceManagerInstance.onNotifyCommonEvent("on_pitaya_setup_lite", c19948512ue);
            }
        });
        PreHostSetupWatcher.INSTANCE.registerListener(new PreHostSetupListener() { // from class: com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper.registerHostWatcher.3
            @Override // com.bytedance.pitaya.api.mutilinstance.PreHostSetupListener
            public void onPreHostSetup(boolean z) {
                SmartClientPluginInitHelper.INSTANCE.reportPreInit(1, z);
                C13W9.LIZIZ(z);
                SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSetupPre success = ");
                sb.append(z);
                smartClientLog.i("BusinessTasks", StringBuilderCache.release(sb));
                SmartServiceManager smartServiceManagerInstance = SmartServiceManager.Companion.instance();
                C19948512ue c19948512ue = new C19948512ue();
                c19948512ue.LJIIJJI(Boolean.valueOf(z), "success");
                c19948512ue.LJIIJJI(Long.valueOf(MLConstants.LIZ()), "gap");
                smartServiceManagerInstance.onNotifyCommonEvent("on_pitaya_setup_pre", c19948512ue);
                InnerPushService.createIInnerPushServicebyMonsterPlugin(false).initInnerPushPitaya(true);
                List<String> listLJFF = C1294050jfc.LIZ().LJFF();
                int iLJI = C1294050jfc.LIZ().LJI();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preLoadPack = ");
                sb2.append(listLJFF);
                sb2.append(" preLoadPackDelay = ");
                sb2.append(iLJI);
                smartClientLog.i("BusinessTasks", StringBuilderCache.release(sb2));
                if (iLJI >= 0) {
                    Task<Void> taskDelay = Task.delay(iLJI * 1000);
                    Intrinsics.checkNotNullExpressionValue(taskDelay, "delay(...)");
                    Intrinsics.checkNotNullExpressionValue(taskDelay.continueWith(new AContinuationS685S0100000_40(listLJFF, 3), Task.BACKGROUND_EXECUTOR), "continueWith(...)");
                }
            }
        });
    }

    private final String getCallerClassName() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        if (stackTrace.length < 5) {
            return "unknown";
        }
        try {
            String name = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(stackTrace[4].getClassName()).getName();
            Intrinsics.checkNotNull(name);
            return name;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.sma12.sma33", "gcal7clana", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return "unknown";
        }
    }

    private final void beforeSetup(SmartClientLiteModeConfig smartClientLiteModeConfig) {
        boolean z;
        if (smartClientLiteModeConfig != null && smartClientLiteModeConfig.getSetupMode() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C13W9.LIZ();
            if (!C13W9.LIZJ) {
                C13W9.LIZJ = true;
                SmartClientLog.INSTANCE.i("BusinessTasks", "beforeSetupLite");
                return;
            }
            return;
        }
        if (smartClientLiteModeConfig != null && smartClientLiteModeConfig.getSetupMode() == 1) {
            C13W9.LIZ();
            if (C13W9.LIZIZ) {
                return;
            }
            C13W9.LIZIZ = true;
            SmartClientLog.INSTANCE.i("BusinessTasks", "beforeSetupPre");
            return;
        }
        C13W9.LIZ();
        if (C13W9.LIZLLL) {
            return;
        }
        C13W9.LIZLLL = true;
        SmartClientLog.INSTANCE.i("BusinessTasks", "beforeSetupNormal");
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin.registerPitayaGrassEvent();
        }
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin2 = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin2 != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin2.registerLeafCategoriesEvent();
        }
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin3 = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin3 != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin3.registerPitayaShopFeedsAnchorPreloadEvent();
        }
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin4 = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin4 != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin4.registerECFeedCardEvent();
        }
        IPoiPreloadServer iPoiPreloadServerLJI = PoiPreloadServiceImp.LJI();
        if (iPoiPreloadServerLJI != null) {
            iPoiPreloadServerLJI.LJFF();
        }
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin5 = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin5 != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin5.registerLoadMallBottomTabEvent();
        }
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin6 = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin6 != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin6.registerEcomTopTabMallActionRecordTabEvent();
        }
        ILegouMallService iLegouMallServiceLIZ = LegouMallServiceDefaultImpl.LIZ();
        if (iLegouMallServiceLIZ == null) {
            return;
        }
        iLegouMallServiceLIZ.LJFF();
    }

    private final void initPitayaHost(SmartClientLiteModeConfig smartClientLiteModeConfig, SmartClientPluginInitListener smartClientPluginInitListener) {
        SmartClientLog.INSTANCE.i("PluginInitHelper", "Start Init Pitaya Host Instance");
        pitayaInitBeginTime = System.currentTimeMillis();
        SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        String strValueOf = String.valueOf(appContextManager.getUpdateVersionCode());
        String channel = appContextManager.getChannel();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
        smartClientManager.initSmartClientSDK((Application) applicationContext, strValueOf, channel, serverDeviceId, new IHostUidCallback() { // from class: X.13WD
            @Override // com.bytedance.aweme.smart_client_api.utils.IHostUidCallback
            public final String getUid() {
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId == null) {
                    return "0";
                }
                return curUserId;
            }
        }, smartClientLiteModeConfig);
        if (smartClientPluginInitListener != null) {
            smartClientPluginInitListener.onSuccess();
        }
    }

    public final void reportLiteInit(int i, boolean z) {
        if (randomSample > 0.99d && C1294070jfe.LIZ().LIZJ()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - pitayaInitBeginTime;
            int iLIZ = C1294070jfe.LIZ().LIZ();
            int iLIZ2 = C1294070jfe.LIZ().LIZ();
            SmartClientLog.INSTANCE.i("PluginInitHelper", "reportLiteInit sinceLaunch=" + jCurrentTimeMillis + ", delayTime=" + iLIZ + ", taskPriority=" + iLIZ2 + ", setupMode=" + i + ", load_plugin_dur=" + pitayaPluginLoadTime + ", init_dur=" + jCurrentTimeMillis2);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("smart_client_plugin_pre_init", new JSONObject().put("duration", jCurrentTimeMillis).put("delay_time", iLIZ).put("success", z).put("task_priority", iLIZ2).put("setup_mode", i).put("load_plugin_dur", pitayaPluginLoadTime).put("pitaya_init_dur", jCurrentTimeMillis2), "com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper", "com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper", "reportLiteInit", "(IZ)V", "0");
        }
    }

    public final void reportPreInit(int i, boolean z) {
        if (randomSample > 0.99d && C1294050jfc.LIZ().LIZJ()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - pitayaInitBeginTime;
            int iLIZ = C1294050jfc.LIZ().LIZ();
            int iLIZ2 = C1294050jfc.LIZ().LIZ();
            SmartClientLog.INSTANCE.i("PluginInitHelper", "reportPreInit sinceLaunch=" + jCurrentTimeMillis + ", delayTime=" + iLIZ + ", taskPriority=" + iLIZ2 + ", setupMode=" + i + ", load_plugin_dur=" + pitayaPluginLoadTime + ", init_dur=" + jCurrentTimeMillis2);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("smart_client_plugin_pre_init", new JSONObject().put("duration", jCurrentTimeMillis).put("delay_time", iLIZ).put("success", z).put("task_priority", iLIZ2).put("setup_mode", i).put("load_plugin_dur", pitayaPluginLoadTime).put("pitaya_init_dur", jCurrentTimeMillis2), "com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper", "com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper", "reportPreInit", "(IZ)V", "0");
        }
    }

    private final boolean loadPluginSync(SmartClientLiteModeConfig smartClientLiteModeConfig, boolean z, SmartClientPluginInitListener smartClientPluginInitListener) throws InterruptedException {
        if (!SmartClientExperiment.isOpenSmartClient()) {
            SmartClientLog.INSTANCE.w("PluginInitHelper", "loadPlugin : isOpenSmartClient = false");
            reportPluginTime(smartClientLiteModeConfig, 2, 0L);
            return false;
        }
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z && SmartClientExperiment.isPluginForceInstall()) {
                SmartClientLog.INSTANCE.i("PluginInitHelper", "loadPlugin - plugin force install");
                if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
                    C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                    c2219431Bn0.LIZIZ = "com.bytedance.aweme.smart_client_plugin";
                    c2219431Bn0.LIZ = applicationContext;
                    c2219431Bn0.LIZJ = true;
                    c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.13WA
                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onFailed(String str, boolean z2, int i) {
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onFailedInMainThread(String str, boolean z2, int i) {
                            C789140Uqj.LIZ(this, str, z2, i);
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onSuccessInMainThread(String str, boolean z2) {
                            C789140Uqj.LIZIZ(this, str, z2);
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final void onFailed(String str, boolean z2) {
                            SmartClientPluginInitHelper smartClientPluginInitHelper = SmartClientPluginInitHelper.INSTANCE;
                            SmartClientPluginInitHelper.pitayaPluginLoadTime = System.currentTimeMillis() - jCurrentTimeMillis;
                            booleanRef.element = false;
                            countDownLatch.countDown();
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final void onSuccess(String str, boolean z2) {
                            SmartClientPluginInitHelper.hasLoadedPlugin = true;
                            SmartClientPluginInitHelper.pitayaPluginLoadTime = System.currentTimeMillis() - jCurrentTimeMillis;
                            booleanRef.element = true;
                            countDownLatch.countDown();
                        }
                    };
                    iPluginServiceCreateIPluginServicebyMonsterPlugin.install(c2219431Bn0.LIZ());
                }
                countDownLatch.await();
            } else {
                PluginLoadTask pluginLoadTaskAddOnFail = Hive.INSTANCE.getPlugin("com.bytedance.aweme.smart_client_plugin").addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.13WB
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                    public final void onSuccess(String str) {
                        SmartClientPluginInitHelper.hasLoadedPlugin = true;
                        SmartClientPluginInitHelper.pitayaPluginLoadTime = System.currentTimeMillis() - jCurrentTimeMillis;
                        booleanRef.element = true;
                        countDownLatch.countDown();
                    }
                }).addOnFail(new PluginLoadFailCallback() { // from class: X.13W8
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                        PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final void onFail(String str, int i) {
                        SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadPlugin - failed track ");
                        sb.append(str);
                        sb.append(" typeCode ");
                        sb.append(i);
                        smartClientLog.e("PluginInitHelper", StringBuilderCache.release(sb));
                        SmartClientPluginInitHelper smartClientPluginInitHelper = SmartClientPluginInitHelper.INSTANCE;
                        SmartClientPluginInitHelper.pitayaPluginLoadTime = System.currentTimeMillis() - jCurrentTimeMillis;
                        booleanRef.element = false;
                        countDownLatch.countDown();
                    }
                });
                pluginLoadTaskAddOnFail.LJFF(null);
                pluginLoadTaskAddOnFail.requireByUser("pitaya_plugin");
                countDownLatch.await();
            }
            return booleanRef.element;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.sma12.sma33", "loplusy", "java/lang/Exception", ProfileManager.VERSION);
            SmartClientLog.INSTANCE.e("PluginInitHelper", "loadPlugin - catch exception", e);
            if (smartClientPluginInitListener != null) {
                smartClientPluginInitListener.onFailed();
            }
            return false;
        }
    }

    private final void reportPluginTime(SmartClientLiteModeConfig smartClientLiteModeConfig, int i, long j) {
        Integer numValueOf;
        if (randomSample > 0.99d && !hasReportedPluginReady) {
            hasReportedPluginReady = true;
            long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            int i2 = SmartClientTask.b;
            int i3 = SmartClientTask.a;
            if (smartClientLiteModeConfig != null) {
                numValueOf = Integer.valueOf(smartClientLiteModeConfig.getSetupMode());
            } else {
                numValueOf = null;
            }
            SmartClientLog.INSTANCE.i("PluginInitHelper", "reportPluginTime caller=" + callerClassName + " sinceLaunch=" + jCurrentTimeMillis + ", delayTime=" + i2 + ", taskPriority=" + i3 + ", setupMode=" + numValueOf);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("smart_client_plugin_ready", new JSONObject().put("duration", jCurrentTimeMillis).put("delay_time", i2).put("code", i).put("task_priority", i3).put("setup_mode", numValueOf).put("load_plugin_dur", j).put("caller", callerClassName), "com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper", "com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper", "reportPluginTime", "(Lcom/bytedance/aweme/smart_client_api/SmartClientLiteModeConfig;IJ)V", "0");
        }
    }

    public final boolean loadPlugin(SmartClientLiteModeConfig smartClientLiteModeConfig, boolean z, SmartClientPluginInitListener smartClientPluginInitListener) {
        synchronized (this) {
            hasTryLoadPitaya = true;
            SmartClientPluginInitHelper smartClientPluginInitHelper = INSTANCE;
            callerClassName = smartClientPluginInitHelper.getCallerClassName();
            SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadPlugin caller = ");
            sb.append(callerClassName);
            smartClientLog.i("PluginInitHelper", StringBuilderCache.release(sb));
            smartClientPluginInitHelper.beforeSetup(smartClientLiteModeConfig);
            if (!hasLoadedPlugin) {
                if (!smartClientPluginInitHelper.loadPluginSync(smartClientLiteModeConfig, z, smartClientPluginInitListener)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadPlugin failed dur = ");
                    sb2.append(pitayaPluginLoadTime);
                    sb2.append("ms");
                    smartClientLog.e("PluginInitHelper", StringBuilderCache.release(sb2));
                    smartClientPluginInitHelper.reportPluginTime(smartClientLiteModeConfig, 1, 0L);
                    if (smartClientPluginInitListener != null) {
                        smartClientPluginInitListener.onFailed();
                    }
                    return false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loadPlugin success dur = ");
                sb3.append(pitayaPluginLoadTime);
                sb3.append("ms");
                smartClientLog.i("PluginInitHelper", StringBuilderCache.release(sb3));
                smartClientPluginInitHelper.reportPluginTime(smartClientLiteModeConfig, 0, pitayaPluginLoadTime);
                smartClientPluginInitHelper.registerHostWatcher();
                InterfaceC1257520iih interfaceC1257520iih = new InterfaceC1257520iih() { // from class: X.13WC
                    @Override // X.InterfaceC1257520iih
                    public final Context getContext() {
                        SmartClientLog.INSTANCE.i("ContextCallback", "getContext");
                        return AppContextManager.INSTANCE.getApplicationContext();
                    }
                };
                ContextContainer.INSTANCE.getClass();
                ContextContainer.LIZIZ = interfaceC1257520iih;
            }
            smartClientPluginInitHelper.initPitayaHost(smartClientLiteModeConfig, smartClientPluginInitListener);
            return true;
        }
    }
}
