package com.bytedance.bdp.app.miniapp.pkg.app;

import O.O;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.meta.impl.pkg.AtomicFileCounter;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppFileManager {
    public static final MiniAppFileManager INSTANCE = new MiniAppFileManager();
    public static final Regex LIZ = new Regex("appid_(tt[a-z0-9]+)");
    public static final Regex LIZIZ = new Regex("ver_(\\d+)-([a-z]+)");
    public static final Regex LIZJ = new Regex("plugid_([a-z0-9]+)");
    public static final HashMap<String, AtomicBoolean> LIZLLL = new HashMap<>();

    public static final Regex getAPP_VERSION_DIR_REGEX() {
        return LIZIZ;
    }

    @JvmStatic
    public static final AtomicBoolean LJIIIZ(String str) {
        AtomicBoolean atomicBoolean;
        HashMap<String, AtomicBoolean> map = LIZLLL;
        synchronized (map) {
            atomicBoolean = map.get(str);
            if (atomicBoolean == null) {
                atomicBoolean = new AtomicBoolean(false);
                map.put(str, atomicBoolean);
            }
        }
        return atomicBoolean;
    }

    @JvmStatic
    public static final File getAppBaseDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "bdp/launchcache");
    }

    @JvmStatic
    public static final synchronized long getLastSilenceUpdateTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AtomicFileCounter(getAppBaseDir(context), "silence_update_time").get();
    }

    @JvmStatic
    public static final File getSharedPluginBaseDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "bdp/sharedplugin");
    }

    @JvmStatic
    public static final HashSet<String> LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashSet<String> hashSet = new HashSet<>();
        String[] list = getAppBaseDir(context).list();
        if (list == null) {
            return hashSet;
        }
        for (String str : list) {
            MatchResult matchResultMatchEntire = LIZ.matchEntire(str);
            if (matchResultMatchEntire != null) {
                try {
                    boolean z = true;
                    String str2 = matchResultMatchEntire.getGroupValues().get(1);
                    if (str2.length() != 0) {
                        z = false;
                    }
                    if (!z) {
                        hashSet.add(str2);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.min22", "galcacappids", "java/lang/Throwable", ProfileManager.VERSION);
                    if (BdpTrace.ENABLE) {
                        BdpTrace.appendTrace(O.C("miniapp getAllCachedAppIds e:", Log.getStackTraceString(th)), null);
                    }
                }
            }
        }
        return hashSet;
    }

    @JvmStatic
    public static final long LJIILL(Context context) {
        AtomicFileCounter atomicFileCounter = new AtomicFileCounter(getAppBaseDir(context), "global_counter");
        long jAddAndGet = atomicFileCounter.addAndGet(1L);
        if (jAddAndGet == 1) {
            long j = new AtomicFileCounter(getAppBaseDir(context), "global_download_counter").get();
            if (j > 0) {
                try {
                    File appBaseDir = getAppBaseDir(context);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(j);
                    sb.append(".global_download_counter");
                    IOUtils.delete(new File(appBaseDir, StringBuilderCache.release(sb)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.min22", "nexglcou2", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            long j2 = new AtomicFileCounter(getAppBaseDir(context), "global_launch_counter").get();
            if (j2 > 0) {
                try {
                    File appBaseDir2 = getAppBaseDir(context);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(j);
                    sb2.append(".global_download_counter");
                    IOUtils.delete(new File(appBaseDir2, StringBuilderCache.release(sb2)));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.pk.ap.min22", "nexglcou2", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            long jMax = Math.max(j, j2);
            if (jMax > 0) {
                return atomicFileCounter.addAndGet(jMax);
            }
        }
        return jAddAndGet;
    }

    @JvmStatic
    public static final boolean LIZIZ(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (LJ(context, appId, "cloud_clean_data_flag").get() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final long LIZLLL(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return LJ(context, appId, "latest_version_code").get();
    }

    @JvmStatic
    public static final File LJFF(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new File(getAppDir(context, appId), "_.extra");
    }

    @JvmStatic
    public static final long LJIIIIZZ(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        JSONObject orNull = LJII(context, appId).getOrNull();
        if (orNull == null) {
            return -1L;
        }
        return orNull.optLong("last_startup_time", -1L);
    }

    @JvmStatic
    public static final synchronized void LJIILIIL(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        LJ(context, appId, "local_pre_download_counter").set(LJIILL(context));
    }

    @JvmStatic
    public static final Chain<Long> getLatestUsedTime(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return LJII(context, appId).map(new ALambdaS230S1100000_11(appId, context, 11));
    }

    @JvmStatic
    public static final long getLocalLaunchCounter(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return LJ(context, appId, "local_launch_counter").get();
    }

    @JvmStatic
    public static final long getLocalPreDownloadCounter(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return LJ(context, appId, "local_pre_download_counter").get();
    }

    @JvmStatic
    public static final synchronized void increaseNormalLaunchCounter(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        LJ(context, appId, "local_launch_counter").set(LJIILL(context));
    }

    @JvmStatic
    public static final synchronized void setSilenceUpdateTime(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        new AtomicFileCounter(getAppBaseDir(context), "silence_update_time").set(j);
    }

    @JvmStatic
    public static final Chain<JSONObject> LJI(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append("-extraJson");
        Object objRelease = StringBuilderCache.release(sb);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        chainCreate.lock(objRelease);
        Chain map = chainCreate.map(new ALambdaS230S1100000_11(context, appId, 9));
        map.unlock(objRelease);
        return map;
    }

    @JvmStatic
    public static final Chain<JSONObject> LJII(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append("-extraJson");
        Object objRelease = StringBuilderCache.release(sb);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(objRelease);
        Chain map = chainCreate.map(new ALambdaS230S1100000_11(context, appId, 10));
        map.unlock(objRelease);
        return map;
    }

    @JvmStatic
    public static final File LJIIJ(Context context, String md5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(md5, "md5");
        File sharedPluginBaseDir = getSharedPluginBaseDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("plugid_");
        sb.append(md5);
        return new File(sharedPluginBaseDir, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final File LJIIJJI(Context context, String md5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(md5, "md5");
        File sharedPluginBaseDir = getSharedPluginBaseDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(md5);
        sb.append(".lock");
        return new File(sharedPluginBaseDir, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final Chain<List<String>> getAllNDayActiveIds(Context context, final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        return chainCreate.map(new ALambdaS948S0100000_11(context, 97)).asList((AnonymousClass2) new Function2<Flow, HashSet<String>, List<? extends String>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager.getAllNDayActiveIds.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, HashSet<String> hashSet) {
                Flow asList = flow;
                HashSet<String> it = hashSet;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                Intrinsics.checkNotNullParameter(it, "it");
                return new ArrayList(it);
            }
        }).eachJoin(new ALambdaS948S0100000_11(context, 98)).map(new Function2<Flow, List<? extends Pair<? extends String, ? extends Long>>, List<? extends String>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager.getAllNDayActiveIds.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends String> invoke(Flow flow, List<? extends Pair<? extends String, ? extends Long>> list) {
                Flow map = flow;
                List<? extends Pair<? extends String, ? extends Long>> it = list;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList = new ArrayList();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = i;
                Iterator<T> it2 = it.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    if (((Number) pair.getSecond()).longValue() > jCurrentTimeMillis - ((((Math.max(i2, 0) * 60) * 60) * 24) * 1000)) {
                        arrayList.add(pair.getFirst());
                    }
                }
                return arrayList;
            }
        });
    }

    @JvmStatic
    public static final File getAppDir(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        File appBaseDir = getAppBaseDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appid_");
        sb.append(appId);
        return new File(appBaseDir, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final File getLockFile(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        File appBaseDir = getAppBaseDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append(".lock");
        return new File(appBaseDir, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJIIZILJ(Context context, MiniAppMetaInfo metaInfo) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        File appVerDir = getAppVerDir(context, metaInfo.appId, metaInfo.versionCode, RequestType.normal);
        int i = 0;
        if (metaInfo.thirdPartyAppId.length() == 0) {
            File[] fileArrListFiles = appVerDir.listFiles(new FilenameFilter() { // from class: X.0IW0
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String name) {
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    return StringsKt__StringsJVMKt.endsWith$default(name, ".third_party_appid", false, 2, null);
                }
            });
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                while (i < length) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    i++;
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(metaInfo.thirdPartyAppId);
        sb.append(".third_party_appid");
        final String strRelease = StringBuilderCache.release(sb);
        File[] fileArrListFiles2 = appVerDir.listFiles(new FilenameFilter() { // from class: X.0IVz
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String name) {
                Intrinsics.checkNotNullExpressionValue(name, "name");
                if (!StringsKt__StringsJVMKt.endsWith$default(name, ".third_party_appid", false, 2, null) || Intrinsics.areEqual(name, strRelease)) {
                    return false;
                }
                return true;
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(metaInfo.thirdPartyAppId);
        sb2.append(".third_party_appid");
        File file = new File(appVerDir, StringBuilderCache.release(sb2));
        if (!file.exists()) {
            file.createNewFile();
        }
        if (fileArrListFiles2 != null) {
            int length2 = fileArrListFiles2.length;
            while (i < length2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles2[i]);
                i++;
            }
        }
    }

    @JvmStatic
    public static final int LJIIL(Context context, String appId) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Integer num = (Integer) LJII(context, appId).map(AFLambdaS424S0000000_11.get$arr$(30)).getOrNull();
        if (num != null && (iIntValue = num.intValue()) != 0) {
            return iIntValue;
        }
        File metaFile = getMetaFile(context, appId, LIZLLL(context, appId), RequestType.normal);
        if (metaFile.exists()) {
            try {
                MiniAppMetaInfo miniAppMetaInfo = new MiniAppMetaInfo(new JSONObject(IOUtils.readString(metaFile.getAbsolutePath(), "utf-8")), TriggerType.normal, MetaSource.Local.INSTANCE);
                int i = miniAppMetaInfo.type;
                if (i != 0) {
                    BdpPool.postIOQuickly(new ALambdaS104S0201000_11(context, miniAppMetaInfo, i, 0));
                }
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ap.min22", "gtectybexormet1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#getTechTypeByExtraOrMeta, parse meta of ");
                sb.append(appId);
                sb.append(" fail");
                BdpLogger.e("MiniAppFileManager", StringBuilderCache.release(sb), e);
            }
        }
        return 0;
    }

    @JvmStatic
    public static final String syncExtractFile(MiniAppFileDao fileDao, String path) throws IOException {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(path, "path");
        fileDao.getClass();
        File file = new File(fileDao.LIZIZ(), "install");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#syncExtractFile (mkdirs failed) installDir=");
            sb.append(file);
            BdpLogger.e("MiniAppFileManager", StringBuilderCache.release(sb));
            return null;
        }
        byte[] fileData = fileDao.getPkgReaderAndCached(fileDao.getPkgInfoDependByFilePath(path)).getFileData(path);
        if (fileData == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#syncExtractFile (getFileData null) path=");
            sb2.append(path);
            BdpLogger.e("MiniAppFileManager", StringBuilderCache.release(sb2));
            return null;
        }
        File file2 = new File(file, path);
        String canonicalPath = file2.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "extractFile.canonicalPath");
        String canonicalPath2 = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath2, "installDir.canonicalPath");
        if (!StringsKt__StringsJVMKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, null)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#syncExtractFile invalid path=");
            sb3.append(path);
            BdpLogger.e("MiniAppFileManager", StringBuilderCache.release(sb3));
            return null;
        }
        if (file2.exists() && file2.length() == fileData.length) {
            return file2.getAbsolutePath();
        }
        try {
            if (file2.exists()) {
                IOUtils.delete(file2);
            }
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            String absolutePath = file2.getAbsolutePath();
            IOUtils.writeBytesToFile(absolutePath, fileData);
            return absolutePath;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.ap.min22", "syextfi", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("#syncExtractFile (write failed) extractFile=");
            sb4.append(file2.getAbsoluteFile());
            BdpLogger.e("MiniAppFileManager", StringBuilderCache.release(sb4), e);
            return null;
        }
    }

    @JvmStatic
    public static final AtomicFileCounter LJ(Context context, String str, String str2) {
        return new AtomicFileCounter(getAppDir(context, str), str2);
    }

    @JvmStatic
    public static final void lockRun(Context context, String appId, Runnable runnable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LJIILJJIL(context, appId, runnable, false, false);
    }

    @JvmStatic
    public static final boolean tryLockRun(Context context, String appId, Runnable runnable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return LJIILJJIL(context, appId, runnable, true, false);
    }

    @JvmStatic
    public static final boolean LIZJ(Context context, String appId, Long l) {
        long jLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (l != null) {
            jLIZLLL = l.longValue();
        } else {
            jLIZLLL = LIZLLL(context, appId);
        }
        File appVerDir = getAppVerDir(context, appId, jLIZLLL, RequestType.normal);
        if (!appVerDir.exists() || new AtomicFileCounter(appVerDir, "cloud_clean_pkg_flag").get() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJIILLIIL(Context context, String appId, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        AtomicFileCounter atomicFileCounterLJ = LJ(context, appId, "cloud_clean_data_flag");
        if (z) {
            try {
                File fileLIZ = atomicFileCounterLJ.LIZ(false);
                if (fileLIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.met3.im.pk.ato1", "del", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AtomicFileCounter", e);
                return;
            }
        }
        atomicFileCounterLJ.set(1L);
    }

    @JvmStatic
    public static final Chain<Boolean> LJIJ(Context context, String appId, Function1<? super JSONObject, ? extends JSONObject> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(block, "block");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append("-extraJson");
        Object objRelease = StringBuilderCache.release(sb);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(objRelease);
        chainCreate.postOnCPU();
        Chain map = chainCreate.map(new ALambdaS180S1200000_11(context, (Context) appId, (String) block, (Function1<? super JSONObject, ? extends JSONObject>) 10));
        map.unlock(objRelease);
        return map;
    }

    @JvmStatic
    public static final File getMetaFile(Context context, String appId, long j, RequestType requestType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        return new File(getAppVerDir(context, appId, j, requestType), "_.meta");
    }

    @JvmStatic
    public static final File getAppVerDir(Context context, String appId, long j, RequestType requestType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        File appDir = getAppDir(context, appId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ver_");
        sb.append(j);
        sb.append('-');
        sb.append(requestType);
        return new File(appDir, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final boolean LJIILJJIL(Context context, String str, Runnable runnable, boolean z, boolean z2) throws IOException {
        File lockFile;
        RandomAccessFile randomAccessFile;
        if (z2) {
            lockFile = LJIIJJI(context, str);
        } else {
            lockFile = getLockFile(context, str);
        }
        FileLock fileLockLock = null;
        if (!lockFile.exists()) {
            File parentFile = lockFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (!lockFile.createNewFile()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin meta file{");
                sb.append(lockFile.getName());
                sb.append("} create failed");
                String strRelease = StringBuilderCache.release(sb);
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace(strRelease, null);
                }
                throw new IOException(strRelease);
            }
        }
        AtomicBoolean atomicBooleanLJIIIZ = LJIIIZ(str);
        synchronized (atomicBooleanLJIIIZ) {
            if (!atomicBooleanLJIIIZ.compareAndSet(false, true)) {
                runnable.run();
                return true;
            }
            try {
                randomAccessFile = new RandomAccessFile(lockFile, "rw");
                try {
                    if (z) {
                        fileLockLock = randomAccessFile.getChannel().tryLock();
                        if (fileLockLock == null) {
                            atomicBooleanLJIIIZ.set(false);
                            IOUtils.close(randomAccessFile);
                            return false;
                        }
                    } else {
                        fileLockLock = randomAccessFile.getChannel().lock();
                    }
                    runnable.run();
                    atomicBooleanLJIIIZ.set(false);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    IOUtils.close(randomAccessFile);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    atomicBooleanLJIIIZ.set(false);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    IOUtils.close(randomAccessFile);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
            }
        }
    }
}
