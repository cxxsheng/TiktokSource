package com.tt.miniapp.base.file.localcache;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadFrequencyController;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.base.file.localcache.AppLocalCache;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.reader.IBdpReaderService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.storage.kv.StorageUtils;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppbrandConstants;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS26S1110000_11;
import kotlin.jvm.internal.ALambdaS33S1100100_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppLocalCacheManager {
    public static final MiniAppLocalCacheManager INSTANCE = new MiniAppLocalCacheManager();
    public static final Object mLock = new Object();
    public static final ConcurrentHashMap<String, AppLocalCache> mDeletingAppCaches = new ConcurrentHashMap<>();
    public static long cloudCleanStartRt = -1;
    public static long cloudCleanEndRt = -1;
    public static String cloudCleanPreloadId = "";
    public static final AtomicBoolean localCacheInit = new AtomicBoolean(false);

    public final long getCurrentTimestamp() {
        return System.currentTimeMillis();
    }

    @JvmStatic
    public static final long getCacheSize() {
        Iterator<Map.Entry<String, Long>> it = getCachePathAndSize().entrySet().iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().getValue().longValue();
        }
        return jLongValue;
    }

    @JvmStatic
    public static final long getTotalSize() {
        Iterator<Map.Entry<String, Long>> it = getPathAndSize().entrySet().iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().getValue().longValue();
        }
        return jLongValue;
    }

    @JvmStatic
    public static final Map<String, Long> getCachePathAndSize() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MiniAppLocalCacheManager", "context == null");
            }
            return linkedHashMap;
        }
        for (String str : INSTANCE.getAllInstalledApp()) {
            if (MiniAppLaunchInfoPool.getBindLaunchInfo(str) == null) {
                INSTANCE.putIfFileNotEmpty(linkedHashMap, PathUtil.getAppTempDir(hostApplication, str));
            }
        }
        return linkedHashMap;
    }

    public final List<String> getAllInstalledApp() {
        String[] list;
        ArrayList arrayList = new ArrayList();
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MiniAppLocalCacheManager", "context == null");
            }
            return arrayList;
        }
        File miniAppRootDir = AppbrandConstant.getMiniAppRootDir(hostApplication);
        if (miniAppRootDir != null && miniAppRootDir.exists() && miniAppRootDir.isDirectory() && (list = miniAppRootDir.list()) != null) {
            for (String appId : list) {
                if (!TextUtils.isEmpty(appId)) {
                    Intrinsics.checkNotNullExpressionValue(appId, "appId");
                    if (StringsKt__StringsJVMKt.startsWith$default(appId, "tt", false, 2, null)) {
                        arrayList.add(appId);
                    }
                }
            }
        }
        arrayList.addAll(MiniAppFileManager.LIZ(hostApplication));
        return arrayList;
    }

    @JvmStatic
    public static final Map<String, Long> getPathAndSize() {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("MiniAppLocalCacheManager", "context == null");
            }
            return linkedHashMap;
        }
        MiniAppLocalCacheManager miniAppLocalCacheManager = INSTANCE;
        miniAppLocalCacheManager.putIfFileNotEmpty(linkedHashMap, PathUtil.getUserDir(hostApplication));
        miniAppLocalCacheManager.putIfFileNotEmpty(linkedHashMap, PathUtil.getDeprecatedUserDir(hostApplication));
        miniAppLocalCacheManager.putIfFileNotEmpty(linkedHashMap, PathUtil.getTempDir(hostApplication));
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(hostApplication).getParentFile().getAbsolutePath(), "/shared_prefs");
        if (file.exists() && (fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager.getPathAndSize.1
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                if (TextUtils.isEmpty(file2.getName())) {
                    return false;
                }
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                if (!StringsKt__StringsJVMKt.startsWith$default(name, "com.tt.miniapp.shared_prefs_prefix_", false, 2, null)) {
                    return false;
                }
                return true;
            }
        })) != null) {
            for (File file2 : fileArrListFiles2) {
                INSTANCE.putIfFileNotEmpty(linkedHashMap, file2);
            }
        }
        File file3 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(hostApplication), "/keva/repo");
        if (file3.exists() && (fileArrListFiles = file3.listFiles(new FileFilter() { // from class: com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager.getPathAndSize.3
            @Override // java.io.FileFilter
            public final boolean accept(File file4) {
                if (TextUtils.isEmpty(file4.getName())) {
                    return false;
                }
                String name = file4.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                if (!StringsKt__StringsJVMKt.startsWith$default(name, "com.tt.miniapp.shared_prefs_prefix_", false, 2, null)) {
                    return false;
                }
                return true;
            }
        })) != null) {
            for (File file4 : fileArrListFiles) {
                INSTANCE.putIfFileNotEmpty(linkedHashMap, file4);
            }
        }
        File appBaseDir = MiniAppFileManager.getAppBaseDir(hostApplication);
        MiniAppLocalCacheManager miniAppLocalCacheManager2 = INSTANCE;
        miniAppLocalCacheManager2.putIfFileNotEmpty(linkedHashMap, appBaseDir);
        miniAppLocalCacheManager2.putIfFileNotEmpty(linkedHashMap, PluginFileManager.getPluginBaseDir(hostApplication));
        return linkedHashMap;
    }

    @JvmStatic
    public static final void manageAppLocalCache(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getManageAppLocalCacheTask(context).start();
    }

    public final long getCleanCacheInterval(Context context) {
        long j = SettingsDAO.getLong(context, 0L, Settings.BDP_FILE_SYSTEM_CONFIG, Settings.BdpFileSystemConfig.CLEAN_CACHE_INTERVAL);
        if (j == 0) {
            j = 172800;
        }
        return j * 1000;
    }

    public final long getIdleCacheTimeThreshold(Context context) {
        long j = SettingsDAO.getLong(context, 0L, Settings.BDP_FILE_SYSTEM_CONFIG, Settings.BdpFileSystemConfig.IDLE_CACHE_TIME_THRESHOLD);
        if (j == 0) {
            j = 1296000;
        }
        return j * 1000;
    }

    private final void cleanWholeTempAndUserDir(Context context) {
        try {
            IOUtils.clearDir(PathUtil.getUserDir(context));
            IOUtils.clearDir(PathUtil.getDeprecatedUserDir(context));
            IOUtils.clearDir(PathUtil.getTempDir(context));
            IOUtils.clearDir(PathUtil.getCookieDir(context));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.loc8.min18", "cle1whotem1andusdir", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppLocalCacheManager", e);
        }
    }

    public final long getPreloadDuration(String preloadId) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (cloudCleanStartRt == -1 || cloudCleanEndRt == -1 || preloadId.length() == 0 || !Intrinsics.areEqual(preloadId, cloudCleanPreloadId)) {
            return -1L;
        }
        return Math.max(-1L, cloudCleanEndRt - cloudCleanStartRt);
    }

    @JvmStatic
    public static final Chain<Unit> getManageAppLocalCacheTask(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ProcessUtils.isMainProcess(context)) {
            BdpLogger.logOrThrow("MiniAppLocalCacheManager", "this method must invoke in main process!");
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        if (!localCacheInit.compareAndSet(false, true)) {
            BdpLogger.i("MiniAppLocalCacheManager", "clean app cache has init");
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        return chainCreate.map(new ALambdaS948S0100000_11(context, 512));
    }

    @JvmStatic
    public static final void triggerTempVideoCacheClean(String dirPath, int i) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        TTVideoEngine.cleanSpecifiedCacheDir(dirPath, i);
    }

    @JvmStatic
    public static final void cleanAllMiniAppStorage(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ProcessUtils.isMainProcess(context)) {
            BdpLogger.i("MiniAppLocalCacheManager", "cleanAllMiniAppStorage must invoke in main process");
        } else {
            BdpPool.runOnAsyncIfMain(new ALambdaS124S0110000_11(context, z, 9));
        }
    }

    private final void putIfFileNotEmpty(Map<String, Long> map, File file) {
        if (file != null && file.exists()) {
            try {
                long fileSize = IOUtils.getFileSize(file);
                if (fileSize > 0) {
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                    map.put(absolutePath, Long.valueOf(fileSize));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.loc8.min18", "puiffinot1emp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("MiniAppLocalCacheManager", "get file size with exception", e);
            }
        }
    }

    @JvmStatic
    public static final void updateAppUsedTimeStamp(Context context, String appId) {
        AppLocalCache.LocalCacheCleanTask localCacheCleanTask;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        MiniAppLocalCacheManager miniAppLocalCacheManager = INSTANCE;
        long currentTimestamp = miniAppLocalCacheManager.getCurrentTimestamp();
        AppLocalCache appLocalCache = mDeletingAppCaches.get(appId);
        if (appLocalCache != null && (localCacheCleanTask = appLocalCache.getLocalCacheCleanTask()) != null) {
            localCacheCleanTask.awaitIfNeed(2000L);
            BdpLogger.i("MiniAppLocalCacheManager", "await", Long.valueOf(miniAppLocalCacheManager.getCurrentTimestamp() - currentTimestamp));
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_LOW);
        builder.runnable(new ALambdaS33S1100100_11(context, appId, currentTimestamp, 2));
        builder.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void tryClearTempDir(android.content.Context r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager.tryClearTempDir(android.content.Context, boolean):void");
    }

    public final void cleanAllMiniAppStorageInternal(Context context, boolean z) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        BdpLogger.i("MiniAppLocalCacheManager", "Start cleanAllMiniAppStorageInternal");
        try {
            MiniAppLaunchInfoPool.finishAllApp();
            cleanWholeTempAndUserDir(context);
            KVUtil.getSharedPreferences(context, "tma_launch_config").edit().clear().commit();
            KVUtil.getSharedPreferences(context, AppbrandConstants.SharePreferences.getCookieSp()).edit().clear().commit();
            KVUtil.getSharedPreferences(context, "TmaExpansionSession").edit().clear().commit();
            StorageUtil.getSidSp(context).edit().clear().commit();
            KVUtil.getSharedPreferences(context, "TmaSession").edit().clear().commit();
            BdpAppKVUtil.getInstance().getSharedPreferences(context, "TmaSession").edit().clear().commit();
            PreloadFrequencyController.INSTANCE.getClass();
            SharedPreferences sharedPreferencesLIZ = PreloadFrequencyController.LIZ(context);
            if (sharedPreferencesLIZ != null && (editorEdit = sharedPreferencesLIZ.edit()) != null && (editorClear = editorEdit.clear()) != null) {
                editorClear.commit();
            }
            InnerHostProcessBridge.updateFavoriteSet(null);
            KVUtil.getSharedPreferences(context, "sp_auto_shortcut").edit().clear().commit();
            BdpLogger.i("MiniAppLocalCacheManager", "End 1 cleanAllMiniAppStorageInternal");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.loc8.min18", "cle1almiappsto2int1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppLocalCacheManager", "cleanAllMiniAppStorage with exception 1", e);
        }
        try {
            List<String> allInstalledApp = getAllInstalledApp();
            Iterator<String> it = allInstalledApp.iterator();
            while (it.hasNext()) {
                cleanMiniAppStorage(context, it.next(), z);
            }
            for (String str : allInstalledApp) {
                StorageUtils.INSTANCE.deleteSharedPreferences(str);
                ((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).deleteSharedPreferences(str);
            }
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_subprocess_clean_switch");
            if (settings != null && !settings.optBoolean("sp_enable")) {
                BdpLogger.i("MiniAppLocalCacheManager", "Subprocess sp clean switch closed");
            } else {
                ((MiniAppInnerIpcProvider) MiniAppLaunchInfoPool.getAppXProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).deleteSharedPreferences();
                BdpLogger.i("MiniAppLocalCacheManager", "Start clean subprocess sp");
            }
            BdpLogger.i("MiniAppLocalCacheManager", "End 2 cleanAllMiniAppStorageInternal");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.ba.fil.loc8.min18", "cle1almiappsto2int1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppLocalCacheManager", "cleanAllMiniAppStorage with exception 2", e2);
        }
        KVUtil.getSharedPreferences(context, "current_user_sec_uid").edit().clear().apply();
    }

    @JvmStatic
    public static final void cleanMiniAppStorage(Context context, String appId, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!ProcessUtils.isMainProcess(context)) {
            BdpLogger.i("MiniAppLocalCacheManager", "cleanMiniAppStorage must invoke in main process");
        } else {
            BdpPool.runOnAsyncIfMain(new ALambdaS26S1110000_11(context, appId, z, 1));
        }
    }

    public final void collectIdleAppCaches(Context context, long j, long j2) {
        for (Map.Entry<String, Long> entry : AppLeastUsedRecordDao.INSTANCE.getAppLastUsedRecord(context).entrySet()) {
            String key = entry.getKey();
            if (j - entry.getValue().longValue() >= j2) {
                mDeletingAppCaches.put(key, new AppLocalCache(context, key));
            }
        }
    }

    public final void cleanMiniAppStorageInternal(Context context, String str, boolean z) {
        try {
            LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(str);
            if (bindLaunchInfo != null) {
                bindLaunchInfo.forceRelease();
            }
            new AppLocalCache(context, str).getLocalCacheCleanTask().execute();
            if (z) {
                MiniAppPkgCleaner.cleanMiniAppCache(context, str);
            }
            ((IBdpReaderService) BdpManager.getInst().getService(IBdpReaderService.class)).deleteSharedPreferences(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.fil.loc8.min18", "cle1miappsto2int1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppLocalCacheManager", "cleanMiniAppStorage with exception", e);
        }
    }
}
