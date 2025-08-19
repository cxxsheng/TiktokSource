package com.bytedance.bdp.app.miniapp.launchcache;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaLoader;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.meta.impl.pkg.AtomicFileCounter;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS13S1102000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS42S1201000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppPkgCleaner {
    public static int LIZIZ;
    public static int LIZJ;
    public static final MiniAppPkgCleaner LIZ = new MiniAppPkgCleaner();
    public static final GroupConfig LIZLLL = BdpTask.Companion.produceGroup(1);

    public enum TriggerFrom {
        PRELOAD("preload"),
        SDK_INIT("sdk_init");

        public final String from;

        public final String getFrom() {
            return this.from;
        }

        TriggerFrom(String str) {
            this.from = str;
        }
    }

    public static boolean LJIIJJI(String str) {
        if (((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).getGameTechType(SchemaChecker.getTechTypeFromAppId(str), str) == 7) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LJII(Context context) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ == 0) {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ttpkg_config");
            if (settingJson != null) {
                iOptInt = settingJson.optInt("normal_launch_pkg_limit", 20);
            } else {
                iOptInt = SettingsDAO.getInt(context, 20, Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.NORMAL_LAUNCH_PKG_LIMIT);
            }
            LIZIZ = iOptInt;
        }
        if (LIZIZ <= 0) {
            LIZIZ = 20;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#getMaxMiniAppCount = ");
        sb.append(LIZIZ);
        BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
        return LIZIZ;
    }

    @JvmStatic
    public static final int LJIIIIZZ(Context context) throws NumberFormatException {
        int iOptInt;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZJ == 0) {
            String hostString = BdpAppInfoUtil.getInstance().getHostString(100000, null);
            if (!TextUtils.isEmpty(hostString)) {
                try {
                    Integer numValueOf = Integer.valueOf(hostString);
                    Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(maxPreloadMiniAppNumber)");
                    LIZJ = numValueOf.intValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.lau2.min54", "gmaxpremiappcou", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("MiniAppPkgCleaner", "getMaxPreloadMiniAppNumber", e);
                }
            }
            if (LIZJ == 0) {
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ttpkg_config");
                if (settingJson != null) {
                    iOptInt = settingJson.optInt("predownload_pkg_limit", 10);
                } else {
                    iOptInt = SettingsDAO.getInt(context, 10, Settings.BDP_TTPKG_CONFIG, Settings.BdpTtPkgConfig.PRELOAD_PKG_LIMIT);
                }
                LIZJ = iOptInt;
            }
            if (LIZJ < 0) {
                LIZJ = 10;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#getMaxPreloadMiniAppCount = ");
        sb.append(LIZJ);
        BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
        return LIZJ;
    }

    public static void LIZLLL(final Context context) {
        boolean zOptBoolean;
        int iOptInt;
        List<MiniAppPkgInfo> pkgList;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config");
        if (settingJson != null) {
            zOptBoolean = settingJson.optBoolean("clean_sharedplugin_enable", false);
        } else {
            zOptBoolean = false;
        }
        long j = KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "clear_minigame_shared_plugin_config").getLong("last_clear_time", 0L);
        if (settingJson != null) {
            iOptInt = settingJson.optInt("clean_sharedplugin_interval", 1);
        } else {
            iOptInt = 1;
        }
        if (zOptBoolean && LJIIL(iOptInt, System.currentTimeMillis(), j)) {
            KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "clear_minigame_shared_plugin_config").edit().putLong("last_clear_time", System.currentTimeMillis()).apply();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashSet<String> hashSetLIZ = MiniAppFileManager.LIZ(context);
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = hashSetLIZ.iterator();
            while (it.hasNext()) {
                String next = it.next();
                int iLJIIL = MiniAppFileManager.LJIIL(context, next);
                if (iLJIIL == 2 || iLJIIL == 17 || iLJIIL == 30) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                MiniAppMetaInfo miniAppMetaInfoLIZ = MiniAppMetaLoader.LIZ(context, (String) it2.next(), TriggerType.normal);
                if (miniAppMetaInfoLIZ != null && (pkgList = miniAppMetaInfoLIZ.getPkgList()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : pkgList) {
                        if (((MiniAppPkgInfo) obj).isSharedPlugin()) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((MiniAppPkgInfo) it3.next()).getMd5());
                    }
                    linkedHashSet.addAll(arrayList3);
                }
            }
            Intrinsics.checkNotNullParameter(context, "context");
            HashSet hashSet = new HashSet();
            String[] list = MiniAppFileManager.getSharedPluginBaseDir(context).list();
            if (list != null) {
                for (String str : list) {
                    MatchResult matchResultMatchEntire = MiniAppFileManager.LIZJ.matchEntire(str);
                    if (matchResultMatchEntire != null) {
                        try {
                            String str2 = matchResultMatchEntire.getGroupValues().get(1);
                            if (str2.length() != 0) {
                                hashSet.add(str2);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.min22", "galcasha1pluids", "java/lang/Throwable", ProfileManager.VERSION);
                            if (BdpTrace.ENABLE) {
                                BdpTrace.appendTrace("getAllCacheSharedPluginIds e:" + Log.getStackTraceString(th), null);
                            }
                        }
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = hashSet.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                if (!linkedHashSet.contains(next2)) {
                    arrayList4.add(next2);
                }
            }
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                final String md5 = (String) it5.next();
                Runnable runnable = new Runnable() { // from class: X.0IVy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            IOUtils.delete(MiniAppFileManager.LJIIJ(context, md5));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(MiniAppFileManager.LJIIJJI(context, md5));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("#clearUnusedAppGameSharedPluginPkg clear ");
                            sb.append(md5);
                            BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.lau2.MiniAppPkgCleaner$clearUnusedAppGameSharedPluginPkg$4$lockResult$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#clearUnusedAppGameSharedPluginPkg (delete error) plugin md5=");
                            sb2.append(md5);
                            BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb2));
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(md5, "md5");
                if (!MiniAppFileManager.LJIILJJIL(context, md5, runnable, true, true)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#clearUnusedAppGameSharedPluginPkg (tryLock failed) plugin md5=");
                    sb.append(md5);
                    BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                }
            }
        }
    }

    @JvmStatic
    public static final void cleanMiniAppCache(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        final File appDir = MiniAppFileManager.getAppDir(context, appId);
        MiniAppFileManager.lockRun(context, appId, new Runnable() { // from class: X.0IWF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IOUtils.delete(appDir);
            }
        });
    }

    @JvmStatic
    public static final void clearCacheWhenAppLaunch(final Context context, final String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Runnable runnable = new Runnable() { // from class: X.0IW7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppFileManager.increaseNormalLaunchCounter(context, appId);
                int iLJII = MiniAppPkgCleaner.LJII(context);
                HashSet<String> hashSetLIZ = MiniAppFileManager.LIZ(context);
                if (hashSetLIZ.size() <= iLJII) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Context context2 = context;
                Iterator<String> it = hashSetLIZ.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    long localLaunchCounter = MiniAppFileManager.getLocalLaunchCounter(context2, next);
                    if (localLaunchCounter > MiniAppFileManager.getLocalPreDownloadCounter(context2, next)) {
                        arrayList.add(new Pair(Long.valueOf(localLaunchCounter), next));
                    }
                }
                if (arrayList.size() <= iLJII) {
                    return;
                }
                if (arrayList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Bk
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t3).getFirst(), (Long) ((Pair) t2).getFirst());
                        }
                    });
                }
                int size = arrayList.size() - 1;
                if (iLJII <= size) {
                    while (true) {
                        final String str = (String) ((Pair) arrayList.get(size)).getSecond();
                        if (!Intrinsics.areEqual(str, appId) && ProcessManager.getBindLaunchInfo(str) == null) {
                            final Context context3 = context;
                            if (!MiniAppFileManager.tryLockRun(context3, str, new Runnable() { // from class: X.0IW8
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("#clearCacheWhenAppLaunch delete appId=");
                                        sb.append(str);
                                        BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                                        Context context4 = context3;
                                        String str2 = str;
                                        IOUtils.delete(PathUtil.getFeedbackLogFiles(context4, str2, MiniAppFileManager.LJIIL(context4, str2)));
                                        IOUtils.delete(MiniAppFileManager.getAppDir(context3, str));
                                        MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
                                        String str3 = str;
                                        miniAppPkgCleaner.getClass();
                                        if (MiniAppPkgCleaner.LJIIJJI(str3)) {
                                            ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).clearUnusedPkgWithinNDays(str);
                                        }
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.lau2.MiniAppPkgCleaner$clearCacheWhenAppLaunch$run$1$lockResult$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("#clearCacheWhenAppLaunch (delete error) appId=");
                                        sb2.append(str);
                                        BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb2));
                                    }
                                }
                            })) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("#clearCacheWhenAppLaunch (tryLock failed) appId=");
                                sb.append(str);
                                BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                            }
                        }
                        if (size == iLJII) {
                            break;
                        } else {
                            size--;
                        }
                    }
                }
                MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
                Context context4 = context;
                miniAppPkgCleaner.getClass();
                MiniAppPkgCleaner.LIZLLL(context4);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(1);
        builder.onIO();
        builder.group(LIZLLL);
        builder.runnable(runnable);
        builder.start();
        LIZ.getClass();
        LIZIZ(context, appId, true);
    }

    @JvmStatic
    public static final void LJ(final int i, final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<String> it = MiniAppFileManager.LIZ(context).iterator();
        while (it.hasNext()) {
            final String appId = it.next();
            if (ProcessManager.getBindLaunchInfo(appId) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#clearUnusedPkgWithinNDays, appId:");
                sb.append(appId);
                sb.append(" has launched, skip");
                BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
            } else {
                Intrinsics.checkNotNullExpressionValue(appId, "appId");
                MiniAppFileManager.getLatestUsedTime(context, appId).map(new Function2<Flow, Long, Unit>() { // from class: com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner$clearUnusedPkgWithinNDays$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Long l) {
                        Flow map = flow;
                        long jLongValue = l.longValue();
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
                        int i2 = i;
                        miniAppPkgCleaner.getClass();
                        if (MiniAppPkgCleaner.LJIIL(i2, jCurrentTimeMillis, jLongValue)) {
                            Context context2 = context;
                            String appId2 = appId;
                            Intrinsics.checkNotNullExpressionValue(appId2, "appId");
                            final Context context3 = context;
                            final String str = appId;
                            MiniAppFileManager.tryLockRun(context2, appId2, new Runnable() { // from class: X.0IWA
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        Context context4 = context3;
                                        String appId3 = str;
                                        Intrinsics.checkNotNullExpressionValue(appId3, "appId");
                                        Context context5 = context3;
                                        String appId4 = str;
                                        Intrinsics.checkNotNullExpressionValue(appId4, "appId");
                                        IOUtils.delete(PathUtil.getFeedbackLogFiles(context4, appId3, MiniAppFileManager.LJIIL(context5, appId4)));
                                        Context context6 = context3;
                                        String appId5 = str;
                                        Intrinsics.checkNotNullExpressionValue(appId5, "appId");
                                        IOUtils.delete(MiniAppFileManager.getAppDir(context6, appId5));
                                        MiniAppPkgCleaner miniAppPkgCleaner2 = MiniAppPkgCleaner.LIZ;
                                        String appId6 = str;
                                        Intrinsics.checkNotNullExpressionValue(appId6, "appId");
                                        miniAppPkgCleaner2.getClass();
                                        if (MiniAppPkgCleaner.LJIIJJI(appId6)) {
                                            IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
                                            String appId7 = str;
                                            Intrinsics.checkNotNullExpressionValue(appId7, "appId");
                                            iBdpScGameService.clearUnusedPkgWithinNDays(appId7);
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("#clearUnusedPkgWithinNDays, clear appDir of ");
                                        sb2.append(str);
                                        BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb2));
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.lau2.MiniAppPkgCleaner$clearUnusedPkgWithinNDays$1$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("#clearUnusedPkgWithinNDays, clear appDir of ");
                                        sb3.append(str);
                                        sb3.append(" fail");
                                        BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb3), e);
                                    }
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                }).start();
            }
        }
        ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).clearUnusedCommonPkgWithinNDays(i);
        LIZ.getClass();
        LIZLLL(context);
        BdpLogger.i("MiniAppPkgCleaner", "clearUnusedPkgWithinNDays end");
    }

    @JvmStatic
    public static final long LJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#getSizeOfUnusedPkgWithinNDays, day=");
            sb.append(i);
            sb.append(" invalid, return");
            BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb));
            return 0L;
        }
        Ref.LongRef longRef = new Ref.LongRef();
        Iterator<String> it = MiniAppFileManager.LIZ(context).iterator();
        while (it.hasNext()) {
            String appId = it.next();
            if (ProcessManager.getBindLaunchInfo(appId) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#getSizeOfUnusedPkgWithinNDays, appId:");
                sb2.append(appId);
                sb2.append(" has launched, skip");
                BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb2));
            } else {
                Intrinsics.checkNotNullExpressionValue(appId, "appId");
                MiniAppFileManager.getLatestUsedTime(context, appId).map(new ALambdaS42S1201000_11(i, longRef, context, appId, 1)).start();
            }
        }
        return longRef.element;
    }

    public static boolean LJIIL(int i, long j, long j2) {
        if (j - j2 <= Math.max(i, 0) * 60 * 60 * 24 * 1000) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(final Context context, final String str, final boolean z) {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ttpkg_unity_config");
        if (settingJson != null && settingJson.optBoolean("enable", false)) {
            Runnable runnable = new Runnable() { // from class: X.0IW5
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 296
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0IW5.run():void");
                }
            };
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.priority(1);
            builder.onIO();
            builder.group(LIZLLL);
            builder.runnable(runnable);
            builder.start();
        }
    }

    @JvmStatic
    public static final void clearCacheWhenPreloadSuccess(final Context context, final String appId, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Runnable runnable = new Runnable() { // from class: X.0IW6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                if (ProcessManager.getBindLaunchInfo(appId) == null) {
                    MiniAppPkgCleaner.LJFF(context, appId, MiniAppPkgCleaner.TriggerFrom.PRELOAD);
                }
                int iLJIIIIZZ = MiniAppPkgCleaner.LJIIIIZZ(context);
                HashSet<String> hashSetLIZ = MiniAppFileManager.LIZ(context);
                if (hashSetLIZ.size() <= iLJIIIIZZ) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Context context2 = context;
                Iterator<String> it = hashSetLIZ.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    long localLaunchCounter = MiniAppFileManager.getLocalLaunchCounter(context2, next);
                    long localPreDownloadCounter = MiniAppFileManager.getLocalPreDownloadCounter(context2, next);
                    if (localLaunchCounter < localPreDownloadCounter) {
                        arrayList.add(new Pair(Long.valueOf(localPreDownloadCounter), next));
                    }
                }
                if (arrayList.size() <= iLJIIIIZZ) {
                    return;
                }
                if (arrayList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Bl
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t3).getFirst(), (Long) ((Pair) t2).getFirst());
                        }
                    });
                }
                int size = arrayList.size() - 1;
                if (iLJIIIIZZ <= size) {
                    while (true) {
                        final String str = (String) ((Pair) arrayList.get(size)).getSecond();
                        if (!Intrinsics.areEqual(str, appId) && ProcessManager.getBindLaunchInfo(str) == null) {
                            final Context context3 = context;
                            if (!MiniAppFileManager.tryLockRun(context3, str, new Runnable() { // from class: X.0IWC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("#clearCacheWhenPreloadSuccess delete appId=");
                                        sb.append(str);
                                        BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                                        IOUtils.delete(MiniAppFileManager.getAppDir(context3, str));
                                        MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
                                        String str2 = str;
                                        miniAppPkgCleaner.getClass();
                                        if (MiniAppPkgCleaner.LJIIJJI(str2)) {
                                            ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).clearUnusedPkgWithinNDays(str);
                                        }
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.lau2.MiniAppPkgCleaner$clearCacheWhenPreloadSuccess$run$1$lockResult$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("#clearCacheWhenPreloadSuccess (delete error) appId=");
                                        sb2.append(str);
                                        BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb2));
                                    }
                                }
                            })) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("#clearCacheWhenPreloadSuccess (tryLock failed) appId=");
                                sb.append(str);
                                BdpLogger.e("MiniAppPkgCleaner", StringBuilderCache.release(sb));
                            }
                        }
                        if (size == iLJIIIIZZ) {
                            break;
                        } else {
                            size--;
                        }
                    }
                }
                MiniAppPkgCleaner miniAppPkgCleaner = MiniAppPkgCleaner.LIZ;
                Context context4 = context;
                miniAppPkgCleaner.getClass();
                MiniAppPkgCleaner.LIZLLL(context4);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(1);
        builder.onIO();
        builder.group(LIZLLL);
        builder.runnable(runnable);
        builder.start();
        LIZ.getClass();
        LIZIZ(context, appId, false);
    }

    @JvmStatic
    public static final void LJFF(Context context, String str, TriggerFrom triggerFrom) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear low version miniApp:");
        sb.append(str);
        sb.append(" dir");
        chainCreate.trace(StringBuilderCache.release(sb));
        Chain<N> map = chainCreate.map(new ALambdaS180S1200000_11(context, str, triggerFrom, 9));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(27);
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoA
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    @JvmStatic
    public static final void LIZ(Context context, String appId, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (z) {
            MiniAppFileManager miniAppFileManager = MiniAppFileManager.INSTANCE;
            String[] list = MiniAppFileManager.getAppDir(context, appId).list();
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (String str : list) {
                    MatchResult matchResultMatchEntire = MiniAppFileManager.LIZIZ.matchEntire(str);
                    if (matchResultMatchEntire != null) {
                        try {
                            arrayList.add(Long.valueOf(Long.parseLong(matchResultMatchEntire.getGroupValues().get(1))));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.min22", "getAllCacheVersionCode", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    RequestType requestType = RequestType.normal;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(MiniAppFileManager.getMetaFile(context, appId, jLongValue, requestType));
                    File appVerDir = MiniAppFileManager.getAppVerDir(context, appId, jLongValue, requestType);
                    if (appVerDir.exists()) {
                        new AtomicFileCounter(appVerDir, "cloud_clean_pkg_flag").set(1L);
                    }
                }
                return;
            }
            return;
        }
        final File appDir = MiniAppFileManager.getAppDir(context, appId);
        MiniAppFileManager.lockRun(context, appId, new Runnable() { // from class: X.0IWG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IOUtils.delete(appDir);
            }
        });
    }

    public static void clearCacheWhenSdkInit$default(final Context context, final String preloadId, int i, Object obj) {
        if ((i & 2) != 0) {
            preloadId = "";
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (!ProcessManager.isAppXProcessExist() && !ProcessManager.hasGameProcessExist() && !ProcessManager.hasUnityGameProcessExist()) {
            PluginFileManager pluginFileManager = PluginFileManager.LIZ;
            BdpPool.execute(new Runnable(preloadId, context) { // from class: X.0IVn
                public CallbackRunnable _d_p;
                public final /* synthetic */ Context a;

                {
                    this.a = context;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    if (ProcessManager.isAppXProcessExist()) {
                        return;
                    }
                    PluginFileManager pluginFileManager2 = PluginFileManager.LIZ;
                    SystemClock.elapsedRealtime();
                    String[] list = PluginFileManager.getPluginBaseDir(this.a).list();
                    ArrayList arrayList = new ArrayList();
                    if (list != null) {
                        for (String str2 : list) {
                            MatchResult matchResultMatchEntire = PluginFileManager.LIZIZ.matchEntire(str2);
                            if (matchResultMatchEntire != null && (str = matchResultMatchEntire.getGroupValues().get(1)) != null) {
                                arrayList.add(str);
                            }
                        }
                    }
                    Context context2 = this.a;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        Chain<Object> chainCreate = Chain.Companion.create();
                        chainCreate.postOnIO();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clear low version plugin:");
                        sb.append(str3);
                        sb.append(" dir");
                        chainCreate.trace(StringBuilderCache.release(sb));
                        chainCreate.join(new ALambdaS230S1100000_11(context2, str3, 37)).map(new ALambdaS230S1100000_11(context2, str3, 38)).start();
                    }
                    PluginFileManager pluginFileManager3 = PluginFileManager.LIZ;
                    SystemClock.elapsedRealtime();
                }
            });
            IOUtils.delete(new File(PathUtil.getUserDir(context), "deleteTemp"));
            IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "appbrand/launchcache"));
            IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "mgl/launchcache"));
            BdpLogger.i("MiniAppPkgCleaner", "manageLaunchCacheForSdkLaunch start");
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onIO();
            builder.group(LIZLLL);
            builder.runnable(new ALambdaS187S1100000_11(preloadId, context, 4));
            builder.start();
            return;
        }
        BdpLogger.e("MiniAppPkgCleaner", "manageLaunchCacheForSdkLaunch fail: miniAppProcessExist");
    }

    @JvmStatic
    public static final long LJIIIZ(Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashSet<String> hashSetLIZ = MiniAppFileManager.LIZ(context);
        Ref.LongRef longRef = new Ref.LongRef();
        Iterator<String> it = hashSetLIZ.iterator();
        while (it.hasNext()) {
            String appId = it.next();
            if (ProcessManager.getBindLaunchInfo(appId) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#clearUnusedPkgWithinNDays, appId:");
                sb.append(appId);
                sb.append(" has launched, skip");
                BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
            } else {
                Intrinsics.checkNotNullExpressionValue(appId, "appId");
                int iLJIIL = MiniAppFileManager.LJIIL(context, appId);
                LIZ.getClass();
                int iLJI = LJI(context, appId, iLJIIL, i, i2, i3, i4, i5, i6);
                if (iLJI > 0) {
                    MiniAppFileManager.getLatestUsedTime(context, appId).map(new ALambdaS42S1201000_11(iLJI, longRef, context, appId, 0)).start();
                }
            }
        }
        return longRef.element;
    }

    @JvmStatic
    public static final void LIZJ(Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<String> it = MiniAppFileManager.LIZ(context).iterator();
        while (it.hasNext()) {
            String appId = it.next();
            if (ProcessManager.getBindLaunchInfo(appId) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#clearUnusedPkgWithinNDays, appId:");
                sb.append(appId);
                sb.append(" has launched, skip");
                BdpLogger.i("MiniAppPkgCleaner", StringBuilderCache.release(sb));
            } else {
                Intrinsics.checkNotNullExpressionValue(appId, "appId");
                int iLJIIL = MiniAppFileManager.LJIIL(context, appId);
                LIZ.getClass();
                int iLJI = LJI(context, appId, iLJIIL, i, i2, i3, i4, i5, i6);
                if (iLJI > 0) {
                    MiniAppFileManager.getLatestUsedTime(context, appId).map(new ALambdaS13S1102000_11(iLJI, context, appId, iLJIIL, 1)).start();
                    ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).clearUnusedCommonPkgWithinNDays(i3);
                }
            }
        }
        LIZ.getClass();
        LIZLLL(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJI(android.content.Context r4, java.lang.String r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12) {
        /*
            long r3 = com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager.LJIIIIZZ(r4, r5)
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r1 = 1
            r4 = 0
            if (r0 > 0) goto L62
            r3 = 1
        Ld:
            r0 = 2
            if (r6 == r0) goto L5a
            r0 = 7
            if (r6 == r0) goto L52
            r0 = 17
            if (r6 == r0) goto L5a
            r0 = 30
            if (r6 == r0) goto L5a
            if (r3 == 0) goto L20
            if (r10 <= 0) goto L20
            r7 = r10
        L20:
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#getAutoCleanDay, get "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", techType="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", isNeverStartUpPkg="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", clearDay="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r4] = r0
            java.lang.String r0 = "MiniAppPkgCleaner"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
            return r7
        L52:
            if (r3 == 0) goto L58
            if (r12 <= 0) goto L58
            r7 = r12
            goto L20
        L58:
            r7 = r9
            goto L20
        L5a:
            if (r3 == 0) goto L60
            if (r11 <= 0) goto L60
            r7 = r11
            goto L20
        L60:
            r7 = r8
            goto L20
        L62:
            r3 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner.LJI(android.content.Context, java.lang.String, int, int, int, int, int, int, int):int");
    }
}
