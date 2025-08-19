package com.bytedance.iesgurd.settings;

import X.AbstractC1561250qca;
import X.C1557550qWc;
import X.C1560200qat;
import X.C1560300qb3;
import X.C1560310qb4;
import X.C1560490qbM;
import X.C1560670qbe;
import X.C1560830qbu;
import X.C1560840qbv;
import X.C345870DaQ;
import X.InterfaceC1560910qc2;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.RequestExecutor;
import com.bytedance.geckox.policy.meta.MetaDataItemNew;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.settings.model.SettingsLocal;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.gkfs.GeckoFileSystem;
import com.bytedance.gkfs.GkFSExecutor;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.iesgurd.core.ReportNode;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.model.RequestBodySettings;
import com.bytedance.iesgurd.model.RequestBodyUpdate;
import com.bytedance.iesgurd.request.UpdateRequest;
import com.bytedance.iesgurd.settings.GlobalSettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GlobalSettingsManager {
    public static GlobalConfigSettings LIZ;
    public static String LIZIZ;
    public static final C1560310qb4 LIZJ;
    public static C1560670qbe LIZLLL;
    public static final AtomicBoolean LJ;
    public static final AtomicBoolean LJFF;
    public static C1560300qb3 LJI;
    public static String LJII;
    public static ReqType LJIIIIZZ;
    public static ReqType LJIIIZ;
    public static SettingsExtra LJIIJ;

    public static final /* synthetic */ C1560300qb3 LIZ() {
        C1560300qb3 c1560300qb3 = LJI;
        if (c1560300qb3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statisticData");
        }
        return c1560300qb3;
    }

    public static void LIZIZ() {
        LIZ = null;
        LIZIZ = "0";
        C1560310qb4 c1560310qb4 = LIZJ;
        c1560310qb4.getClass();
        GeckoLogger.LIZ("settings cache deleted");
        C1560490qbM c1560490qbM = C1560840qbv.LIZ;
        c1560490qbM.LIZIZ(c1560310qb4.LIZ);
        SharedPreferences sharedPreferences = c1560490qbM.LIZ;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("gecko_settings").apply();
        }
    }

    public static void LIZJ() {
        GlobalConfigSettings.SettingsConfig settingsConfig;
        GlobalConfigSettings globalConfigSettings = LIZ;
        if (globalConfigSettings != null && (settingsConfig = globalConfigSettings.getSettingsConfig()) != null && settingsConfig.getPollingInterval() > 0) {
            long pollingInterval = settingsConfig.getPollingInterval() * 1000;
            C1560830qbu.LIZ.LIZ.LIZIZ(new AbstractC1561250qca<Object>() { // from class: X.0qbR
                @Override // X.AbstractC1561250qca
                public final int LIZIZ() {
                    return 0;
                }

                @Override // X.AbstractC1561250qca
                public final void LIZ() {
                    GlobalConfigSettings globalConfigSettings2 = GlobalSettingsManager.LIZ;
                    GlobalSettingsManager.LIZLLL(ReqType.POLLING, false);
                }
            }, pollingInterval, pollingInterval);
        }
    }

    static {
        SettingsLocal settingsLocal;
        String appVersion;
        String env;
        String strLIZ;
        LIZIZ = "0";
        C1560310qb4 c1560310qb4 = new C1560310qb4();
        LIZJ = c1560310qb4;
        LJ = new AtomicBoolean(false);
        LJFF = new AtomicBoolean(false);
        C1560200qat.LJIIIZ.LIZ();
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig globalConfig = geckoGlobalManagerInst.getGlobalConfig();
        SettingsExtra settingsExtra = null;
        String strLIZ2 = C1560840qbv.LIZ.LIZ(c1560310qb4.LIZ, "gecko_settings_local", null);
        if (strLIZ2 != null) {
            try {
                settingsLocal = (SettingsLocal) C345870DaQ.LIZIZ.LIZ.fromJson(strLIZ2, SettingsLocal.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.iesgurd.set1.GlobalSettingsStoreManager", "getSettingsLocal", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            settingsLocal = null;
        }
        Intrinsics.checkExpressionValueIsNotNull(globalConfig, "globalConfig");
        String strName = globalConfig.getEnv().name();
        String currentVersion = globalConfig.getAppVersion();
        if (settingsLocal != null) {
            env = settingsLocal.getEnv();
            appVersion = settingsLocal.getAppVersion();
        } else {
            appVersion = null;
            env = null;
        }
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        Context contextLIZIZ = C1560200qat.LIZIZ();
        if (contextLIZIZ != null && (strLIZ = C1560840qbv.LIZ.LIZ(contextLIZIZ, "gecko_settings_extra", null)) != null) {
            try {
                settingsExtra = (SettingsExtra) C345870DaQ.LIZIZ.LIZ.fromJson(strLIZ, SettingsExtra.class);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.iesgurd.set1.GlobalSettingsStoreManager$Companion", "getSettingsExtra", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        LJIIJ = settingsExtra;
        C1560310qb4 c1560310qb42 = LIZJ;
        Intrinsics.checkExpressionValueIsNotNull(currentVersion, "currentVersion");
        SettingsLocal settingsLocal2 = new SettingsLocal(strName, currentVersion);
        c1560310qb42.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settings local cache stored: ");
        sb.append(settingsLocal2.getAppVersion());
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        C1560840qbv.LIZ.LIZJ(c1560310qb42.LIZ, "gecko_settings_local", GsonProtectorUtils.toJson(C345870DaQ.LIZIZ.LIZ, settingsLocal2));
        if (env != null) {
            if (Intrinsics.areEqual(strName, env) && Intrinsics.areEqual(currentVersion, appVersion)) {
                GlobalConfigSettings globalConfigSettingsLIZ = c1560310qb42.LIZ();
                LIZ = globalConfigSettingsLIZ;
                if (globalConfigSettingsLIZ != null) {
                    String version = globalConfigSettingsLIZ.getVersion();
                    Intrinsics.checkExpressionValueIsNotNull(version, "globalSettings!!.version");
                    LIZIZ = version;
                }
            } else if (!Intrinsics.areEqual(strName, env)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("env changed, delete gecko cache, from ");
                sb2.append(env);
                sb2.append(" to ");
                sb2.append(strName);
                GeckoLogger.LIZ(StringBuilderCache.release(sb2));
                C1557550qWc.LIZ();
                LIZIZ();
            } else if (!Intrinsics.areEqual(currentVersion, appVersion)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("app_version changed, from ");
                sb3.append(appVersion);
                sb3.append(" to ");
                sb3.append(currentVersion);
                GeckoLogger.LIZ(StringBuilderCache.release(sb3));
                GlobalConfigSettings globalConfigSettingsLIZ2 = c1560310qb42.LIZ();
                LIZ = globalConfigSettingsLIZ2;
                LIZIZ = "0";
                if (globalConfigSettingsLIZ2 != null && globalConfigSettingsLIZ2.getResourceMeta() != null) {
                    GlobalConfigSettings globalConfigSettings = LIZ;
                    if (globalConfigSettings == null) {
                        Intrinsics.throwNpe();
                    }
                    GlobalConfigSettings.ResourceMeta resourceMeta = globalConfigSettings.getResourceMeta();
                    Intrinsics.checkExpressionValueIsNotNull(resourceMeta, "globalSettings!!.resourceMeta");
                    resourceMeta.setAccessKeys(MapsKt__MapsKt.emptyMap());
                }
            }
        }
        LIZLLL = new C1560670qbe(new InterfaceC1560910qc2() { // from class: X.0qbU
            @Override // X.InterfaceC1560910qc2
            public final void execute() {
                GeckoLogger.LIZ("sync global settings retry");
                GlobalConfigSettings globalConfigSettings2 = GlobalSettingsManager.LIZ;
                ReqType reqType = GlobalSettingsManager.LJIIIIZZ;
                if (reqType == null) {
                    Intrinsics.throwNpe();
                }
                GlobalSettingsManager.LIZLLL(reqType, true);
            }
        });
    }

    public static void LIZLLL(final ReqType reqType, final boolean z) {
        ((ThreadPoolExecutor) GeckoExecutors.LIZ.getValue()).execute(new Runnable() { // from class: X.0qaz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalConfigSettings.ReqMeta reqMeta;
                AtomicBoolean atomicBoolean = GlobalSettingsManager.LJFF;
                if (atomicBoolean.get()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("settings is syncing, return, next fetch type is ");
                    sb.append(reqType);
                    GeckoLogger.LIZ(StringBuilderCache.release(sb));
                    GlobalSettingsManager.LJIIIZ = reqType;
                    return;
                }
                atomicBoolean.set(true);
                GeckoLogger geckoLogger = GeckoLogger.LIZJ;
                ReportNode reportNode = ReportNode.SYNC_GLOBAL_SETTING;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("settings start, retry: ");
                sb2.append(z);
                sb2.append(", reqType: ");
                sb2.append(reqType);
                String strRelease = StringBuilderCache.release(sb2);
                geckoLogger.getClass();
                GeckoLogger.LIZJ(reportNode, strRelease);
                GlobalSettingsManager.LJIIIIZZ = reqType;
                GlobalSettingsManager.LJI = new C1560300qb3();
                GlobalSettingsManager.LIZ().LJ = z;
                if (reqType == ReqType.NORMAL) {
                    C1560200qat.LIZ.set(true);
                }
                if (GlobalSettingsManager.LJ.compareAndSet(false, true)) {
                    Set<String> set = C1560190qas.LIZ;
                    AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
                    if (appSettingsManagerInst.getRegisterBySPI()) {
                        GeckoLogger.LIZ("register by spi");
                        try {
                            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                            Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
                            Thread looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                            Intrinsics.checkExpressionValueIsNotNull(looperThread, "Looper.getMainLooper().thread");
                            ServiceLoader loader = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ServiceLoaderLancet_load(IGeckoRegister.class, looperThread.getContextClassLoader());
                            Intrinsics.checkExpressionValueIsNotNull(loader, "loader");
                            Iterator it = loader.iterator();
                            while (it.hasNext()) {
                                IGeckoRegister it2 = (IGeckoRegister) it.next();
                                List<IGeckoRegister> list = C1560190qas.LIZJ;
                                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                                ((CopyOnWriteArrayList) list).add(it2);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.iesgurd.co.RegisterManager", "registerDirAndCustomParams", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C1560190qas.LIZJ;
                    if (!copyOnWriteArrayList.isEmpty()) {
                        StringBuilder sb3 = new StringBuilder();
                        StringBuilder sb4 = new StringBuilder();
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            IGeckoRegister iGeckoRegister = (IGeckoRegister) it3.next();
                            String name = iGeckoRegister.getClass().getName();
                            if (((CopyOnWriteArraySet) C1560190qas.LIZ).contains(name)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(name);
                                sb5.append(';');
                                sb3.append(StringBuilderCache.release(sb5));
                            } else {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(name);
                                sb6.append(';');
                                sb4.append(StringBuilderCache.release(sb6));
                            }
                            C1560190qas.LIZIZ(iGeckoRegister, false);
                        }
                        C1559850qaK.LIZ(EventSubType.RIGISTER_CLASS, sb4.toString(), sb3.toString());
                    }
                    GlobalConfigSettings globalConfigSettings = GlobalSettingsManager.LIZ;
                    GlobalSettingsManager.LIZJ();
                }
                try {
                    GlobalConfigSettings globalConfigSettings2 = GlobalSettingsManager.LIZ;
                    GlobalSettingsManager.LJ(reqType, z);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.iesgurd.set1.GlobalSettingsManager$syncGlobalSettings$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalSettingsManager.LIZ().LIZJ = th2.getMessage();
                    GlobalSettingsManager.LIZ().LIZ();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("sync global settings exception:");
                    sb7.append(th2.getMessage());
                    GeckoLogger.LIZ(StringBuilderCache.release(sb7));
                    C1560670qbe c1560670qbe = GlobalSettingsManager.LIZLLL;
                    if (c1560670qbe == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mExponentialBackoffRetry");
                    }
                    if (c1560670qbe.LIZLLL.compareAndSet(false, true)) {
                        c1560670qbe.LIZ();
                    }
                }
                if (reqType == ReqType.NORMAL) {
                    Map<String, ConcurrentHashMap<String, MetaDataItemNew>> map = C1560330qb6.LIZ;
                    AppSettingsManager appSettingsManagerInst2 = AppSettingsManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst2, "AppSettingsManager.inst()");
                    final Map<String, String> cleanGroupMap = appSettingsManagerInst2.getCleanGroupMap();
                    if (cleanGroupMap != null) {
                        C1560330qb6.LIZLLL.LIZIZ(new AbstractC1561250qca<Void>() { // from class: X.0qb5
                            @Override // X.AbstractC1561250qca
                            public final int LIZIZ() {
                                return 5;
                            }

                            @Override // X.AbstractC1561250qca
                            public final void LIZ() {
                                for (String accessKey : cleanGroupMap.keySet()) {
                                    Map<String, ConcurrentHashMap<String, MetaDataItemNew>> map2 = C1560330qb6.LIZ;
                                    Intrinsics.checkExpressionValueIsNotNull(accessKey, "accessKey");
                                    C1560330qb6.LJ(accessKey);
                                }
                            }
                        }, 0L, 0L);
                    }
                    C1560330qb6.LIZLLL.LIZIZ(new AbstractC1561250qca<Void>() { // from class: X.0qbd
                        @Override // X.AbstractC1561250qca
                        public final int LIZIZ() {
                            return 5;
                        }

                        @Override // X.AbstractC1561250qca
                        public final void LIZ() throws IOException {
                            C1560330qb6.LJIIIZ();
                        }
                    }, 2000L, 120000L);
                    new C1570170qqy("upload_online_stats").LIZIZ(new AbstractC1561250qca<Object>() { // from class: X.0qb1
                        @Override // X.AbstractC1561250qca
                        public final int LIZIZ() {
                            return 10;
                        }

                        @Override // X.AbstractC1561250qca
                        public final void LIZ() throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
                            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
                            GlobalConfigSettings globalSettings = geckoGlobalManagerInst.getGlobalSettings();
                            if (globalSettings != null) {
                                jSONObject.put("settings_version", globalSettings.getVersion());
                            }
                            C1560380qbB.LIZJ();
                            C1560390qbC c1560390qbC = C1560390qbC.LJIIIIZZ;
                            Pair<Integer, Integer> pairLIZLLL = c1560390qbC.LIZLLL();
                            int iIntValue = pairLIZLLL.getFirst().intValue();
                            int iIntValue2 = pairLIZLLL.getSecond().intValue();
                            if (iIntValue > 0) {
                                jSONObject.put("low_storage_threshold", iIntValue);
                            }
                            if (iIntValue2 > 0) {
                                jSONObject.put("sensitive_storage_threshold", iIntValue2);
                            }
                            int i = C1560380qbB.LIZ;
                            if (i < 30) {
                                jSONObject.put("storage_status", 1);
                            } else if (iIntValue > 0 && i < iIntValue) {
                                jSONObject.put("storage_status", 2);
                            } else if (iIntValue2 > 0 && i < iIntValue2) {
                                jSONObject.put("storage_status", 3);
                            }
                            List<String> listLIZJ = c1560390qbC.LIZJ();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry : ((ConcurrentHashMap) C1560340qb7.LIZJ).entrySet()) {
                                Object key = entry.getKey();
                                if (listLIZJ == null || !listLIZJ.contains(key)) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap.put(key, linkedHashMap2);
                                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                                        Long id = ((ChannelMeta) entry2.getValue()).getId();
                                        if (id != null) {
                                            linkedHashMap2.put(entry2.getKey(), Long.valueOf(id.longValue()));
                                        }
                                    }
                                }
                            }
                            jSONObject.put("available_meta_ids", GsonProtectorUtils.toJson(new Gson(), linkedHashMap));
                            C1559850qaK.LIZJ("geckosdk_online_stats", jSONObject);
                        }
                    }, 0L, 300000);
                    ((Handler) GeckoExecutors.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0prR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
                            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
                            GeckoGlobalConfig globalConfig = geckoGlobalManagerInst.getGlobalConfig();
                            Intrinsics.checkExpressionValueIsNotNull(globalConfig, "GeckoGlobalManager.inst().globalConfig");
                            Context context = globalConfig.getContext();
                            if (context != null) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                                Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "context.filesDir");
                                sb8.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath());
                                sb8.append("/keva/repo/gecko_channel_meta");
                                File file = new File(StringBuilderCache.release(sb8));
                                if (file.exists() && file.isDirectory()) {
                                    C1560420qbF.LIZJ(file);
                                }
                                GeckoGlobalManager geckoGlobalManagerInst2 = GeckoGlobalManager.inst();
                                Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst2, "GeckoGlobalManager.inst()");
                                ArrayList arrayList = new ArrayList(geckoGlobalManagerInst2.getAccessKeyDirs().keySet());
                                if (!arrayList.isEmpty()) {
                                    GeckoGlobalManager geckoGlobalManagerInst3 = GeckoGlobalManager.inst();
                                    Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst3, "GeckoGlobalManager.inst()");
                                    GeckoGlobalConfig globalConfig2 = geckoGlobalManagerInst3.getGlobalConfig();
                                    Intrinsics.checkExpressionValueIsNotNull(globalConfig2, "GeckoGlobalManager.inst().globalConfig");
                                    String appVersion = globalConfig2.getAppVersion();
                                    Intrinsics.checkExpressionValueIsNotNull(appVersion, "GeckoGlobalManager.inst().globalConfig.appVersion");
                                    String strLIZ = C1560840qbv.LIZ.LIZ(context.getApplicationContext(), "build_in_app_version", null);
                                    if (!Intrinsics.areEqual(strLIZ, appVersion)) {
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("build-in reinstall app,disable offline channels,app version:");
                                        sb9.append(appVersion);
                                        sb9.append(',');
                                        sb9.append("cache app version:");
                                        sb9.append(strLIZ);
                                        sb9.append(",accessKeys:");
                                        sb9.append(arrayList);
                                        GeckoLogger.LIZ(StringBuilderCache.release(sb9));
                                        C1532000prP.LIZIZ.set(true);
                                        Iterator it4 = arrayList.iterator();
                                        while (it4.hasNext()) {
                                            String str = (String) it4.next();
                                            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                                            StringBuilder sb10 = StringBuilderCache.get();
                                            sb10.append("gecko_build_in");
                                            sb10.append(File.separator);
                                            sb10.append(str);
                                            File[] fileArrListFiles = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir2, StringBuilderCache.release(sb10)).listFiles();
                                            if (fileArrListFiles != null) {
                                                for (File it5 : fileArrListFiles) {
                                                    Intrinsics.checkExpressionValueIsNotNull(it5, "it");
                                                    if (it5.isDirectory()) {
                                                        String channel = it5.getName();
                                                        String strLIZ2 = C1532000prP.LIZ(str);
                                                        Intrinsics.checkExpressionValueIsNotNull(channel, "channel");
                                                        if (!C1532000prP.LJ(context, strLIZ2, channel)) {
                                                            C1532000prP.LJIIIZ(context, str, channel, true);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C1560840qbv.LIZ.LIZJ(context.getApplicationContext(), "build_in_app_version", appVersion);
                                    }
                                }
                                C1557550qWc.LIZIZ();
                                C1560490qbM c1560490qbM = C1560840qbv.LIZ;
                                String strLIZ3 = c1560490qbM.LIZ(context, "gecko_daily_task", "2021-09-15");
                                String str2 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                                if (!Intrinsics.areEqual(str2, strLIZ3)) {
                                    c1560490qbM.LIZJ(context, "gecko_daily_task", str2);
                                    StringBuilder sb11 = StringBuilderCache.get();
                                    sb11.append("do daily task, date: ");
                                    sb11.append(str2);
                                    GeckoLogger.LIZ(StringBuilderCache.release(sb11));
                                    ((Executor) GeckoExecutors.LJFF.getValue()).execute(new Runnable() { // from class: X.0qb0
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() throws JSONException {
                                            String string;
                                            Object appVersion2;
                                            int i;
                                            Pair pair;
                                            int length;
                                            final Ref.LongRef longRef = new Ref.LongRef();
                                            longRef.element = 0L;
                                            ArrayList arrayList2 = new ArrayList();
                                            GeckoGlobalManager geckoGlobalManagerInst4 = GeckoGlobalManager.inst();
                                            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst4, "GeckoGlobalManager.inst()");
                                            Map<String, String> accessKeyDirs = geckoGlobalManagerInst4.getAccessKeyDirs();
                                            Intrinsics.checkExpressionValueIsNotNull(accessKeyDirs, "GeckoGlobalManager.inst().accessKeyDirs");
                                            int length2 = 0;
                                            for (Map.Entry<String, String> entry : accessKeyDirs.entrySet()) {
                                                String accessKey = entry.getKey();
                                                File[] fileArrListFiles2 = new File(entry.getValue(), accessKey).listFiles(new FileFilter() { // from class: X.0qbm
                                                    @Override // java.io.FileFilter
                                                    public final boolean accept(File pathname) {
                                                        Intrinsics.checkExpressionValueIsNotNull(pathname, "pathname");
                                                        return pathname.isDirectory();
                                                    }
                                                });
                                                if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                                                    int length3 = fileArrListFiles2.length;
                                                    long jLJ = 0;
                                                    int i2 = 0;
                                                    while (true) {
                                                        string = "";
                                                        if (i2 >= length3) {
                                                            break;
                                                        }
                                                        File it6 = fileArrListFiles2[i2];
                                                        Intrinsics.checkExpressionValueIsNotNull(it6, "it");
                                                        String absolutePath = it6.getAbsolutePath();
                                                        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "it.absolutePath");
                                                        C1557370qWK.LIZLLL(null, absolutePath);
                                                        File[] versions = it6.listFiles(new FileFilter() { // from class: X.0qbl
                                                            @Override // java.io.FileFilter
                                                            public final boolean accept(File pathname) {
                                                                Intrinsics.checkExpressionValueIsNotNull(pathname, "pathname");
                                                                return pathname.isDirectory();
                                                            }
                                                        });
                                                        if (versions != null) {
                                                            for (File file2 : versions) {
                                                                File file3 = new File(file2, "res.zip");
                                                                if (file3.exists()) {
                                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                                                }
                                                            }
                                                        }
                                                        if (versions != null && (length = versions.length) > 1) {
                                                            Intrinsics.checkExpressionValueIsNotNull(versions, "versions");
                                                            for (File file4 : versions) {
                                                                StringBuilder sb12 = StringBuilderCache.get();
                                                                sb12.append(string);
                                                                Intrinsics.checkExpressionValueIsNotNull(file4, "file");
                                                                sb12.append(file4.getName());
                                                                sb12.append(',');
                                                                string = StringBuilderCache.release(sb12);
                                                            }
                                                            new C1560430qbG(EventSubType.MULTI_VERSION, accessKey, it6.getName(), string, String.valueOf(length), 32).LIZIZ();
                                                        }
                                                        jLJ += C1560420qbF.LJ(it6);
                                                        i2++;
                                                    }
                                                    longRef.element += jLJ;
                                                    length2 += fileArrListFiles2.length;
                                                    JSONObject jSONObject = new JSONObject();
                                                    jSONObject.put("access_key", accessKey);
                                                    jSONObject.put("access_key_resource_usage", jLJ);
                                                    jSONObject.put("channel_count", fileArrListFiles2.length);
                                                    Set<String> set2 = C1560190qas.LIZ;
                                                    Intrinsics.checkExpressionValueIsNotNull(accessKey, "accessKey");
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) C1560190qas.LIZIZ).get(accessKey);
                                                    if ((concurrentHashMap == null || (appVersion2 = concurrentHashMap.get("business_version")) == null) && (appVersion2 = C1560200qat.LJ.getAppVersion()) == null) {
                                                        appVersion2 = "";
                                                    }
                                                    jSONObject.put("business_version", appVersion2);
                                                    Map<String, ConcurrentHashMap<String, MetaDataItemNew>> map2 = C1560330qb6.LIZ;
                                                    if (accessKey.length() == 0) {
                                                        pair = new Pair(0, "");
                                                    } else {
                                                        ConcurrentHashMap concurrentHashMapLJ = C1560330qb6.LJ(accessKey);
                                                        if (concurrentHashMapLJ != null) {
                                                            StringBuilder sb13 = new StringBuilder();
                                                            i = 0;
                                                            for (Map.Entry entry2 : concurrentHashMapLJ.entrySet()) {
                                                                String str3 = (String) entry2.getKey();
                                                                if (!((MetaDataItemNew) entry2.getValue()).getAllowUpdate()) {
                                                                    i++;
                                                                    sb13.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                                    sb13.append(str3);
                                                                }
                                                            }
                                                            if (sb13.length() > 0) {
                                                                sb13.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                            }
                                                            string = sb13.toString();
                                                            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
                                                        } else {
                                                            i = 0;
                                                        }
                                                        pair = new Pair(Integer.valueOf(i), string);
                                                    }
                                                    jSONObject.put("blocklist_count", ((Number) pair.getFirst()).intValue());
                                                    jSONObject.put("block_channels", pair.getSecond());
                                                    arrayList2.add(jSONObject);
                                                }
                                            }
                                            Iterator it7 = arrayList2.iterator();
                                            while (it7.hasNext()) {
                                                JSONObject jSONObject2 = (JSONObject) it7.next();
                                                jSONObject2.put("gecko_total_resource_usage", longRef.element);
                                                jSONObject2.put("total_channel_count", length2);
                                                C1559850qaK.LIZJ("geckosdk_access_key_resource_info", jSONObject2);
                                            }
                                            GkFSExecutor.LIZ(new Runnable() { // from class: X.0qcO
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    try {
                                                        C2221251Bpw c2221251BpwLIZLLL = GeckoFileSystem.LIZLLL();
                                                        if (c2221251BpwLIZLLL != null) {
                                                            C2221351Bq6.LIZJ(null, c2221251BpwLIZLLL, longRef.element);
                                                        }
                                                    } catch (Throwable th3) {
                                                        CatcherTrace.reportThrowable(th3, "c.b.gec5.ta.InitDelayTask$runDailyTask$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                        C2221351Bq6.LIZJ(th3, null, 0L);
                                                    }
                                                }
                                            });
                                        }
                                    });
                                }
                            }
                        }
                    }, 120000L);
                }
                GlobalConfigSettings globalConfigSettings3 = GlobalSettingsManager.LIZ;
                GlobalSettingsManager.LJFF.set(false);
                ReqType reqType2 = GlobalSettingsManager.LJIIIZ;
                ReqType reqType3 = ReqType.REGISTER_LATE;
                if (reqType2 == reqType3) {
                    GeckoLogger.LIZ("sync global settings with REGISTER_LATE");
                    GlobalSettingsManager.LIZLLL(reqType3, false);
                }
                GlobalSettingsManager.LJIIIZ = null;
                GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
                Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
                if (!geckoGlobalManagerInst.isGeckoEnable()) {
                    GeckoLogger.LIZ("coldStart update failed, gecko disable");
                } else {
                    AtomicBoolean atomicBoolean2 = C1559830qaI.LIZ;
                    if (!atomicBoolean2.get()) {
                        GeckoLogger.LIZ("coldStart update");
                        atomicBoolean2.set(true);
                        C1559830qaI.LIZ(ReqType.QUEUE, null);
                    }
                }
                GlobalConfigSettings globalConfigSettings4 = GlobalSettingsManager.LIZ;
                if (globalConfigSettings4 != null && (reqMeta = globalConfigSettings4.getReqMeta()) != null) {
                    int pollingInterval = reqMeta.getPollingInterval();
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("loop update by settings: ");
                    sb8.append(pollingInterval);
                    GeckoLogger.LIZ(StringBuilderCache.release(sb8));
                    if (C1560250qay.LIZIZ != pollingInterval) {
                        if (C1560250qay.LIZ.get()) {
                            C1560250qay.LIZIZ();
                        }
                        C1560250qay.LIZIZ = pollingInterval;
                    }
                    if (C1560250qay.LIZ()) {
                        AtomicBoolean atomicBoolean3 = C1560250qay.LIZ;
                        if (!atomicBoolean3.get()) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("loop start: ");
                            sb9.append(C1560250qay.LIZIZ);
                            GeckoLogger.LIZ(StringBuilderCache.release(sb9));
                            atomicBoolean3.set(true);
                            long j = C1560250qay.LIZIZ * 1000;
                            C1560830qbu.LIZ.LIZ.LIZIZ(new AbstractC1561250qca<Object>() { // from class: X.0qaw
                                @Override // X.AbstractC1561250qca
                                public final int LIZIZ() {
                                    return 3;
                                }

                                @Override // X.AbstractC1561250qca
                                public final void LIZ() {
                                    if (!C1560250qay.LIZ()) {
                                        GeckoLogger.LIZ("loop disable, cancel");
                                        C1560250qay.LIZIZ();
                                    } else {
                                        RequestBodyUpdate requestBodyUpdate = new RequestBodyUpdate(ReqType.POLLING);
                                        requestBodyUpdate.initCustom();
                                        new UpdateRequest(requestBodyUpdate).LJFF();
                                    }
                                }
                            }, j, j);
                            return;
                        }
                        return;
                    }
                    if (!C1560250qay.LIZ.get()) {
                        return;
                    }
                    C1560250qay.LIZIZ();
                }
            }
        });
    }

    public static void LJ(ReqType reqType, boolean z) {
        C1560300qb3 c1560300qb3 = LJI;
        if (c1560300qb3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statisticData");
        }
        c1560300qb3.LJFF = reqType;
        C1560300qb3 c1560300qb32 = LJI;
        if (c1560300qb32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statisticData");
        }
        c1560300qb32.LJIIIIZZ = LIZIZ;
        String str = LJII;
        if (str != null) {
            C1560300qb3 c1560300qb33 = LJI;
            if (c1560300qb33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statisticData");
            }
            c1560300qb33.LJI = str;
        }
        RequestBodySettings requestBodySettings = new RequestBodySettings(reqType, LIZIZ);
        if (z) {
            requestBodySettings.getReqInfo().setRetry(true);
        }
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig globalConfig = geckoGlobalManagerInst.getGlobalConfig();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        Intrinsics.checkExpressionValueIsNotNull(globalConfig, "globalConfig");
        sb.append(globalConfig.getHost());
        sb.append("/gkx/api/settings/v3");
        new RequestExecutor(requestBodySettings, StringBuilderCache.release(sb), true, LJII, AFLambdaS389S0000000_31.get$arr$(41)).LIZIZ();
    }
}
