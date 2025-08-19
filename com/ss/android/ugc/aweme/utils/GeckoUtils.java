package com.ss.android.ugc.aweme.utils;

import X.C1532120prb;
import X.C1532150pre;
import X.C1540780q5Z;
import X.C3131013e;
import X.C997103oM;
import X.InterfaceC1532160prf;
import Y.ACallableS6S2000000_27;
import Y.AObjectS124S0000000_31;
import Y.ARunnableS158S0000000_31;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.resource.AnnieGeckoAppRegister;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.caijing.sdk.infra.base.impl.gecko.GeckoRegisterImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.debugtool.GeckoDebugTool;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.sdk.webview.GeckoCleanAk;
import com.ss.android.sdk.webview.GeckoResourceCleanGroups;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.cert.CertGeckoRegister;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.gecko.GeckoXNetImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.gecko.CampaignGeckoRegister;
import com.ss.android.ugc.aweme.utils.gecko.ClueGeckoRegister;
import com.ss.android.ugc.aweme.utils.gecko.CreatorGeckoRegister;
import com.ss.android.ugc.aweme.utils.gecko.CustomerGeckoRegister;
import com.ss.android.ugc.aweme.utils.gecko.ECSearchMarketingResourceGecko;
import com.ss.android.ugc.aweme.utils.gecko.GeckoExperiments;
import com.ss.android.ugc.aweme.utils.gecko.GeckoExperimentsType;
import com.ss.android.ugc.aweme.utils.gecko.GeckoSPIExperiment;
import com.ss.android.ugc.aweme.utils.gecko.LifeServiceGeckoRegister;
import com.ss.android.ugc.aweme.web.GeckoXClientManager;
import com.ss.android.ugc.aweme.web.HotsoonGeckoRegister;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class GeckoUtils {
    public static IStatisticMonitor mAppLogMonitor;
    public static Context mContext;
    public static GeckoGlobalConfig.IMonitorConfig monitorConfig;
    public static AtomicBoolean registered;
    public static String sVersion;

    public static boolean isNeedServerMonitor() {
        return false;
    }

    public static /* synthetic */ void lambda$initGeckoGlobal$3() {
    }

    public static GeckoGlobalConfig.IMonitorConfig getMonitorConfig() {
        return monitorConfig;
    }

    public static IStatisticMonitor getStatisticMonitor() {
        return mAppLogMonitor;
    }

    public static boolean isLocalTestChannel() {
        return false;
    }

    public static /* synthetic */ Object lambda$registerCustomParams$5() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    public static boolean enableCDNStatistic() {
        return geckoExperiment().getEnableCDNStatistic();
    }

    public static boolean enableEncrypt() {
        return geckoExperiment().getEnableEncrypt();
    }

    public static GeckoExperimentsType geckoExperiment() {
        GeckoExperimentsType geckoExperimentsType = (GeckoExperimentsType) GeckoExperiments.LIZJ.getValue();
        if (geckoExperimentsType == null) {
            return new GeckoExperimentsType();
        }
        return geckoExperimentsType;
    }

    public static INetWork geckoXNetImpl() {
        getContext();
        return new GeckoXNetImpl();
    }

    public static Context getContext() {
        if (mContext == null) {
            mContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        return mContext;
    }

    public static GeckoClient getGeckoClient() {
        return initGeckoXClient(C1532150pre.LJ.LIZ());
    }

    public static GeckoClient getNormalGeckoXClient() {
        return getGeckoXClient(C1532150pre.LJ.LIZ());
    }

    public static GeckoClient initGeckoXMultiClient() {
        return getGeckoXClient(C1532150pre.LJ.LIZ());
    }

    public static boolean isGeckoLocalTestChannel() {
        return "gecko_inhouse".equals(AppContextManager.INSTANCE.getChannel());
    }

    public static /* synthetic */ void lambda$initGeckoGlobal$1() {
        GeckoGlobalManager.inst().registerGecko(new IGeckoRegister() { // from class: X.0g5V
            @Override // com.bytedance.geckox.settings.IGeckoRegister
            public final Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
                Pair<Integer, String> luckyCatVersionInfo = GoldBoosterDowngradeImpl.LIZ().getLuckyCatVersionInfo();
                if (luckyCatVersionInfo != null) {
                    String strValueOf = String.valueOf(luckyCatVersionInfo.getFirst());
                    final StringBuilder sb = new StringBuilder();
                    if (strValueOf.length() == 6) {
                        sb.append(strValueOf.substring(0, 2));
                        sb.append(".");
                        sb.append(strValueOf.substring(2, 4));
                        sb.append(".");
                        sb.append(strValueOf.substring(4));
                    }
                    HashMap map = new HashMap();
                    map.put("business_version", new OptionCheckUpdateParams.CustomValue() { // from class: X.0g5W
                        @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
                        public final Object getValue() {
                            return sb.toString();
                        }
                    });
                    return map;
                }
                return null;
            }

            @Override // com.bytedance.geckox.settings.IGeckoRegister
            public final String registerRootDir(Context context) {
                return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "luckycat_gecko_root_dir").getAbsolutePath();
            }
        });
    }

    public static /* synthetic */ void lambda$initGeckoGlobal$2() {
        GeckoGlobalManager.inst().registerGecko(new HotsoonGeckoRegister());
    }

    public static void resetGeckoGlobalDeviceId() {
        GeckoGlobalManager.inst().resetDeviceId(DeviceRegisterManager.getDeviceId());
    }

    static {
        GeckoLogger.addLogger(new com.bytedance.geckox.logger.Logger() { // from class: X.0p5C
            @Override // com.bytedance.geckox.logger.Logger
            public final void w(String str, String str2) {
                ALog.w(str, str2);
            }

            @Override // com.bytedance.geckox.logger.Logger
            public final void d(String str, Object... objArr) {
                if (objArr.length == 1) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        ALog.i(str, (String) obj);
                        return;
                    }
                }
                ALog.i(str, GsonUtil.toJson(objArr));
            }

            @Override // com.bytedance.geckox.logger.Logger
            public final void e(String str, String str2, Throwable th) {
                ALog.e(str, str2, th);
            }

            @Override // com.bytedance.geckox.logger.Logger
            public final void w(String str, String str2, Throwable th) {
                ALog.w(str, str2, th);
            }
        });
        registered = new AtomicBoolean(false);
        mAppLogMonitor = new IStatisticMonitor() { // from class: X.0qah
            @Override // com.bytedance.geckox.statistic.IStatisticMonitor
            public final void LIZ(String str, JSONObject jSONObject) {
                if (!TextUtils.isEmpty(str) && jSONObject != null) {
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.utils.GeckoUtils", "com.ss.android.ugc.aweme.utils.GeckoUtils$3", "upload", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }
            }
        };
        monitorConfig = new GeckoGlobalConfig.IMonitorConfig() { // from class: X.0qag
            @Override // com.bytedance.geckox.GeckoGlobalConfig.IMonitorConfig
            public final Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.geckox.GeckoGlobalConfig.IMonitorConfig
            public final String getMonitorHost() {
                return "https://mon.snssdk.com";
            }

            @Override // com.bytedance.geckox.GeckoGlobalConfig.IMonitorConfig
            public final String getPackageId() {
                return null;
            }

            @Override // com.bytedance.geckox.GeckoGlobalConfig.IMonitorConfig
            public final boolean isOversea() {
                return false;
            }

            @Override // com.bytedance.geckox.GeckoGlobalConfig.IMonitorConfig
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.geckox.GeckoGlobalConfig.IMonitorConfig
            public final String getUpdateVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }
        };
    }

    public static boolean isBoe() {
        return ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe();
    }

    public static boolean isLocalTestForAlpha() {
        String mainFunction = AppContextManager.getMainFunction();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldUseTestResource main function:");
        sb.append(mainFunction);
        ALog.i("GeckoX", StringBuilderCache.release(sb));
        return "get_alpha_test_package".equals(mainFunction);
    }

    public static void registerAccessKey2Dir() {
        C1532150pre c1532150pre = C1532150pre.LJ;
        GeckoGlobalManager.inst().registerAccessKey2Dir(c1532150pre.LIZ(), c1532150pre.LJI().getAbsolutePath());
    }

    public static void registerCustomParams() {
        HashMap map = new HashMap();
        map.put("business_version", new OptionCheckUpdateParams.CustomValue() { // from class: X.0qaq
            @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
            public final Object getValue() {
                return GeckoUtils.lambda$registerCustomParams$5();
            }
        });
        GeckoGlobalManager.inst().registerCustomParams(C1532150pre.LJ.LIZ(), map);
    }

    public static String getDefaultGeckoXDeployment() {
        if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe()) {
            return "boe";
        }
        if (!isLocalTestChannel() || isLocalTestForAlpha()) {
            if (isGeckoLocalTestChannel() && isLocalTestForAlpha()) {
                return "local_test";
            }
            return "online";
        }
        return "local_test";
    }

    public static String getGeckoXDeployment() {
        String str = "online";
        if (!AppContextManager.INSTANCE.getChannel().toLowerCase(Locale.ENGLISH).equals("test")) {
            return "online";
        }
        Keva repo = Keva.getRepo("hybrid_debug_settings");
        String string = repo.getString("gecko_deployment", getDefaultGeckoXDeployment());
        if (!"Online".equals(string)) {
            if ("Boe".equals(string)) {
                str = "boe";
            } else if ("Inhouse".equals(string)) {
                str = "local_test";
            } else {
                str = string;
            }
        }
        if (!str.equals(string)) {
            repo.storeString("gecko_deployment", str);
        }
        return str;
    }

    public static void initGeckoGlobal() {
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.0qap
            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDidLoadLocally(boolean z) {
                GeckoUtils.resetGeckoGlobalDeviceId();
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onDeviceRegistrationInfoChanged(String str, String str2) {
                GeckoUtils.resetGeckoGlobalDeviceId();
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public final void onRemoteConfigUpdate(boolean z, boolean z2) {
                GeckoUtils.resetGeckoGlobalDeviceId();
            }
        });
        registerAccessKey2Dir();
        registerCustomParams();
        AwemePaasTargetUtilsKt.call(new AObjectS124S0000000_31(2));
        GeckoGlobalManager.inst().registerGecko(new LifeServiceGeckoRegister());
        GeckoGlobalManager.inst().registerGecko(new CreatorGeckoRegister());
        GeckoGlobalManager.inst().registerGecko(new CampaignGeckoRegister());
        GeckoGlobalManager.inst().registerGecko(new ECSearchMarketingResourceGecko());
        GeckoGlobalManager.inst().registerGecko(new CustomerGeckoRegister());
        GeckoGlobalManager.inst().registerGecko(new ClueGeckoRegister());
    }

    public static GeckoGlobalConfig getGlobalConfig() {
        GeckoGlobalConfig.ENVType eNVType;
        if ("local_test".equals(getGeckoXDeployment())) {
            eNVType = GeckoGlobalConfig.ENVType.DEV;
        } else if ("boe".equals(getGeckoXDeployment())) {
            eNVType = GeckoGlobalConfig.ENVType.BOE;
        } else {
            eNVType = GeckoGlobalConfig.ENVType.PROD;
        }
        String deviceId = DeviceRegisterManager.getDeviceId();
        GeckoGlobalConfig.Builder builder = new GeckoGlobalConfig.Builder(getContext());
        builder.netStack((INetWork) new GeckoXNetImpl());
        builder.statisticMonitor(getStatisticMonitor());
        C1532150pre.LJ.getClass();
        String str = C1532120prb.LIZ;
        builder.host("gecko.zijieapi.com");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        builder.appVersion(appContextManager.getBussinessVersionName());
        builder.appId(appContextManager.getAppId());
        if (TextUtils.isEmpty(deviceId)) {
            deviceId = "0";
        }
        builder.deviceId(deviceId);
        builder.env(eNVType);
        builder.appChannel(appContextManager.getChannel());
        builder.monitorConfig(getMonitorConfig());
        builder.requestTagHeaderProvider(new GeckoGlobalConfig.IRequestTagHeaderProvider() { // from class: X.0qam
            @Override // com.bytedance.geckox.GeckoGlobalConfig.IRequestTagHeaderProvider
            public final android.util.Pair getRequestTagHeader(boolean z) {
                return GeckoUtils.lambda$getGlobalConfig$6(z);
            }
        });
        builder.appColdStartTime(C997103oM.LIZ.LJIIIIZZ);
        return builder.build();
    }

    public static void syncGeckoSettings() {
        Lazy lazy = GeckoResourceCleanGroups.LIZIZ;
        if (lazy.getValue() != null) {
            Lazy lazy2 = GeckoCleanAk.LIZIZ;
            if (!((Map) lazy2.getValue()).isEmpty()) {
                ((Map) lazy.getValue()).putAll((Map) lazy2.getValue());
            }
        }
        AppSettingsManager.inst().setCleanGroupMap((Map) lazy.getValue());
        AppSettingsManager.inst().setCleanChannels((Map) SettingsManager.getInstance().getValueSafely("geckox_resource_clean_channel_list", Map.class, C3131013e.LIZ));
        GeckoExperimentsType geckoExperimentsTypeGeckoExperiment = geckoExperiment();
        AppSettingsManager.inst().setCheckFileBrokenNew(geckoExperimentsTypeGeckoExperiment.getCheckFileBrokenNew());
        AppSettingsManager.inst().setForbidRequestWhiteList(geckoExperimentsTypeGeckoExperiment.getForbidRequestWhiteList());
        if (!((Boolean) GeckoSPIExperiment.LIZ.getValue()).booleanValue()) {
            GeckoLogger.LIZ("register accesskey in GeckoUtils");
            GeckoGlobalManager.inst().registerGecko(new CertGeckoRegister());
            GeckoGlobalManager.inst().registerGecko(new AnnieGeckoAppRegister());
            GeckoGlobalManager.inst().registerGecko(new GeckoRegisterImpl());
            if (ServiceManagerExt.getOrNull(ILiveService.class) != null) {
                GeckoLogger.LIZ("register live accesskey in GeckoUtils");
                ((ILiveService) ServiceManagerExt.getOrNull(ILiveService.class)).registerGeckoAk();
            }
        }
        GeckoGlobalManager.inst().syncGlobalSettings();
    }

    public static void handleScanResult(Uri uri) {
        GeckoDebugTool.handleScanResult(uri);
    }

    public static boolean checkIsExists(String str) {
        return isGeckoBundleExists(str);
    }

    public static String getAnywhereChannelPath(String str) {
        return getChannelPath(C1532150pre.LJ.LIZ(), str);
    }

    public static String getLiveAnywhereChannelPath(String str) {
        return getChannelPath(C1532150pre.LJ.LIZIZ(), str);
    }

    public static boolean isGeckoBundleExists(String str) {
        return checkExist(C1532150pre.LJ.LIZ(), str);
    }

    public static /* synthetic */ android.util.Pair lambda$getGlobalConfig$6(final boolean z) {
        return BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.utils.GeckoUtils.6
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !z ? 1 : 0;
            }
        });
    }

    public static /* synthetic */ CallResult lambda$initGeckoGlobal$4(CallScope callScope) {
        callScope.on(2, new ARunnableS158S0000000_31(0));
        callScope.on(3, new ARunnableS158S0000000_31(1));
        return callScope.onDefault(new ARunnableS158S0000000_31(2));
    }

    public static GeckoClient getGeckoXClient(String str) {
        GeckoXClientManager geckoXClientManager;
        if (sVersion == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(GeckoXClientManager.class, false);
        if (serviceFromMap != null) {
            geckoXClientManager = (GeckoXClientManager) serviceFromMap;
        } else {
            if (MonsterSingleTon.com_ss_android_ugc_aweme_web_GeckoXClientManager == null) {
                synchronized (GeckoXClientManager.class) {
                    if (MonsterSingleTon.com_ss_android_ugc_aweme_web_GeckoXClientManager == null) {
                        MonsterSingleTon.com_ss_android_ugc_aweme_web_GeckoXClientManager = new GeckoXClientManager();
                    }
                }
            }
            geckoXClientManager = (GeckoXClientManager) MonsterSingleTon.com_ss_android_ugc_aweme_web_GeckoXClientManager;
        }
        if (geckoXClientManager == null) {
            return null;
        }
        GeckoClient geckoClientLIZ = geckoXClientManager.LIZ(str);
        if (geckoClientLIZ == null) {
            GeckoClient geckoClientInitGeckoXClient = initGeckoXClient(str);
            geckoXClientManager.LIZIZ(str, geckoClientInitGeckoXClient);
            return geckoClientInitGeckoXClient;
        }
        return geckoClientLIZ;
    }

    public static GeckoClient initGeckoXClient(String str) {
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (TextUtils.isEmpty(serverDeviceId)) {
            serverDeviceId = "0";
        }
        C1532150pre c1532150pre = C1532150pre.LJ;
        File fileLJI = c1532150pre.LJI();
        try {
            GeckoConfig.Builder builder = new GeckoConfig.Builder(getContext());
            c1532150pre.getClass();
            String str2 = C1532120prb.LIZ;
            builder.host("gecko.zijieapi.com");
            builder.netStack(geckoXNetImpl());
            builder.statisticMonitor(getStatisticMonitor());
            builder.needServerMonitor(isNeedServerMonitor());
            builder.appVersion(AppContextManager.INSTANCE.getBussinessVersionName());
            builder.appId(r1.getAppId());
            builder.accessKey(str);
            builder.allLocalAccessKeys(str);
            builder.deviceId(serverDeviceId);
            builder.resRootDir(fileLJI);
            builder.setEnableSync(true);
            return GeckoClient.create(builder.build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.gec", "ingecxcli", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.geckox.GeckoClient initAdGeckoXMultiClient(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.GeckoUtils.initAdGeckoXMultiClient(java.lang.String):com.bytedance.geckox.GeckoClient");
    }

    public static boolean checkExist(String str, String str2) {
        C1532150pre.LJ.getClass();
        return checkExist("offlineX", str, str2);
    }

    public static boolean checkIsExists(InterfaceC1532160prf interfaceC1532160prf, String str) {
        return checkExist(((C1532150pre) interfaceC1532160prf).LIZ(), str);
    }

    public static void clearPackageByChannel(String str, String str2) {
        Task.callInBackground(new ACallableS6S2000000_27(str, str2, 1));
    }

    public static String getChannelPath(String str, String str2) {
        C1532150pre.LJ.getClass();
        return getChannelPath("offlineX", str, str2);
    }

    public static String getRnResPath(String str, String str2) {
        C1532150pre.LJ.getClass();
        return getRnResPath("offlineX", str, str2);
    }

    public static /* synthetic */ void lambda$initAdGeckoXMultiClient$0(IAdLandPagePreloadService iAdLandPagePreloadService, String str, boolean z) {
        if (iAdLandPagePreloadService != null) {
            iAdLandPagePreloadService.LIZLLL();
            PreloadAdWebHelper preloadAdWebHelper = PreloadAdWebHelper.LIZ;
        }
    }

    public static boolean checkExist(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || getLatestChannelVersion(str, str2, str3) == null) {
            return false;
        }
        return true;
    }

    public static String getChannelPath(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            if (TextUtils.isEmpty(str)) {
                str = "gecko_offline_res_x";
            }
            if (str3.indexOf("/") == 0) {
                str3 = str3.substring(1);
            }
            if (str3.lastIndexOf("/") == str3.length() - 1) {
                str3 = str3.substring(0, str3.lastIndexOf("/"));
            }
            return ResLoadUtils.getChannelPath(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(getContext()), str), str2, str3);
        }
        return null;
    }

    public static Long getLatestChannelVersion(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            if (TextUtils.isEmpty(str)) {
                str = "gecko_offline_res_x";
            }
            try {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(getContext());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(File.separator);
                sb.append(str2);
                File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
                if (!file.exists()) {
                    return null;
                }
                File file2 = new File(file.getAbsolutePath(), str3);
                if (!file2.exists()) {
                    return null;
                }
                return C1540780q5Z.LIZIZ(file2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.gec", "glatcha2ve", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return null;
    }

    public static String getRnResPath(String str, String str2, String str3) {
        Long lLIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            if (TextUtils.isEmpty(str)) {
                str = "gecko_offline_res_x";
            }
            if (str3.indexOf("/") != 0) {
                return getChannelPath(str, str2, str3);
            }
            StringBuilder sb = new StringBuilder();
            String[] strArrSplit = str3.split("/");
            if (strArrSplit.length > 1) {
                String str4 = strArrSplit[1];
                for (int i = 2; i < strArrSplit.length; i++) {
                    sb.append(File.separator);
                    sb.append(strArrSplit[i]);
                }
                if (TextUtils.isEmpty(str4)) {
                    return null;
                }
                try {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(getContext());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    String str5 = File.separator;
                    sb2.append(str5);
                    sb2.append(str2);
                    File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb2));
                    if (!file.exists()) {
                        return null;
                    }
                    String absolutePath = file.getAbsolutePath();
                    File file2 = new File(absolutePath, str4);
                    if (!file2.exists() || (lLIZ = C1540780q5Z.LIZ(file2)) == null) {
                        return null;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(absolutePath);
                    sb3.append(str5);
                    sb3.append(str4);
                    sb3.append(str5);
                    sb3.append(lLIZ);
                    sb3.append(str5);
                    sb3.append("res");
                    String strRelease = StringBuilderCache.release(sb3);
                    if (sb.length() > 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append(sb.toString());
                        return StringBuilderCache.release(sb4);
                    }
                    return strRelease;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.gec", "grnres4pat", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        return null;
    }
}
