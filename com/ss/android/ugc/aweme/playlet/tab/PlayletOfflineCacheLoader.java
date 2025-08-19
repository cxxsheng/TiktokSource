package com.ss.android.ugc.aweme.playlet.tab;

import O.O;
import X.C2052107u8;
import X.C2272281Dq3;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabRevisitInsertExperiment;
import com.ss.android.ugc.aweme.playlet.setting.PlayletOfflineCacheSetting;
import com.ss.android.ugc.aweme.playlet.tab.PlayletOfflineCacheLoader;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ContainerStyle;
import com.ss.ugc.aweme.GeneralLabelStruct;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelTextInfo;
import com.ss.ugc.aweme.LabelTextStyle;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.SeriesInteractive;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.StaticLabelInfo;
import com.ss.ugc.aweme.StaticLabelStyle;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class PlayletOfflineCacheLoader {
    public static Long recentlyWatchingDataExpireTime;
    public static Aweme recentlyWatchingPlaylet;
    public static Long recentlyWatchingPosition;
    public static final PlayletOfflineCacheLoader INSTANCE = new PlayletOfflineCacheLoader();
    public static volatile boolean miSFirstInit = true;
    public static final Lazy mWorkHandler$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS297S0000000_1.get$arr$(774));

    private final Handler getMWorkHandler() {
        return (Handler) mWorkHandler$delegate.getValue();
    }

    private final String getRestoreFileName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet_");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(".pb");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void reloadCache() {
        if (!((Boolean) SeriesTabRevisitInsertExperiment.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            recentlyWatchingPlaylet = null;
            recentlyWatchingPosition = null;
            recentlyWatchingDataExpireTime = null;
        } else {
            miSFirstInit = false;
            INSTANCE.loadCache();
        }
    }

    public final Keva getKeva() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet_feed_cache_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0071: MOVE (r7 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:327793), block:B:21:0x0071 */
    private final Aweme getRestorePlaylet() throws Throwable {
        Closeable closeable;
        FileInputStream fileInputStream;
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        Closeable closeable2 = null;
        if (absolutePath == null) {
            return null;
        }
        new StringBuilder();
        String str = File.separator;
        String strC = O.C(absolutePath, str, "playlet_restore");
        new StringBuilder();
        File file = new File(O.C(strC, str, getRestoreFileName()));
        if (file.isFile()) {
            try {
                if (file.exists()) {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                            FileUtils.LIZIZ(fileInputStream);
                            return awemeDecode;
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.pla18", "gres7pla4", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("PlayletTabFeedCacheLoader", O.C("getRestorePlaylet: ", e.getMessage()));
                            FileUtils.LIZIZ(fileInputStream);
                            return null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        FileUtils.LIZIZ(closeable2);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable;
            }
        }
        return null;
    }

    private final void loadCache() throws Throwable {
        if (recentlyWatchingPlaylet != null) {
            return;
        }
        try {
            Aweme restorePlaylet = getRestorePlaylet();
            long j = getKeva().getLong("recently_watching_position", 0L);
            long j2 = getKeva().getLong("recently_watching_data_expire_time", 0L);
            if (restorePlaylet != null && System.currentTimeMillis() < j2) {
                recentlyWatchingPlaylet = restorePlaylet;
                recentlyWatchingPosition = Long.valueOf(j);
                recentlyWatchingDataExpireTime = Long.valueOf(j2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.pla18", "loca", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PlayletTabFeedCacheLoader", O.C("initCache: ", e.getMessage()));
        }
    }

    @JvmStatic
    public static final Aweme getCache() throws Throwable {
        long jLongValue;
        Aweme aweme;
        Object objCreateFailure;
        if (!((Boolean) SeriesTabRevisitInsertExperiment.LIZIZ.getValue()).booleanValue() || !AccountProxyService.userService().isLogin()) {
            return null;
        }
        if (miSFirstInit && recentlyWatchingPlaylet == null) {
            miSFirstInit = false;
            INSTANCE.loadCache();
        }
        if (recentlyWatchingPlaylet != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = recentlyWatchingDataExpireTime;
            long jLongValue2 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis >= jLongValue || (aweme = recentlyWatchingPlaylet) == null) {
                return null;
            }
            Long l2 = recentlyWatchingPosition;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            }
            try {
                PlayProgressStruct playProgressStruct = new PlayProgressStruct();
                playProgressStruct.playProgress = jLongValue2;
                playProgressStruct.lastModifiedTime = System.currentTimeMillis() / 1000;
                aweme.playProgress = playProgressStruct;
                GeneralLabelStruct generalLabelStruct = new GeneralLabelStruct();
                generalLabelStruct.strategy = 1;
                LabelCandidate labelCandidate = new LabelCandidate();
                labelCandidate.businessId = "series_revist";
                labelCandidate.priority = 12061L;
                labelCandidate.type = 0;
                StaticLabelInfo staticLabelInfo = new StaticLabelInfo();
                StaticLabelStyle staticLabelStyle = new StaticLabelStyle();
                staticLabelStyle.containerNumber = 1;
                staticLabelInfo.style = staticLabelStyle;
                LabelContainer labelContainer = new LabelContainer();
                labelContainer.id = "series_revist_label";
                labelContainer.template = 0;
                ContainerStyle containerStyle = new ContainerStyle();
                containerStyle.color = "#FFFFFF";
                containerStyle.transparency = 100;
                containerStyle.borderRadius = 4;
                containerStyle.padding = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 4});
                containerStyle.height = 20;
                labelContainer.style = containerStyle;
                LabelElement labelElement = new LabelElement();
                labelElement.type = 0;
                LabelTextInfo labelTextInfo = new LabelTextInfo();
                labelTextInfo.content = "上次看到本集";
                LabelTextStyle labelTextStyle = new LabelTextStyle();
                labelTextStyle.size = 12;
                labelTextStyle.bold = true;
                labelTextStyle.fontColor = "#161823";
                labelTextStyle.maxCharacter = 20;
                labelTextInfo.style = labelTextStyle;
                labelElement.text = labelTextInfo;
                labelContainer.elements = CollectionsKt__CollectionsKt.mutableListOf(labelElement);
                staticLabelInfo.containers = CollectionsKt__CollectionsKt.mutableListOf(labelContainer);
                labelCandidate.staticLabel = staticLabelInfo;
                generalLabelStruct.candidates = CollectionsKt__CollectionsKt.mutableListOf(labelCandidate);
                aweme.generalLabel = generalLabelStruct;
                aweme.setExtraInfoModel(null);
                try {
                    if (TextUtils.isEmpty(aweme.extraInfo)) {
                        objCreateFailure = new JSONObject();
                    } else {
                        objCreateFailure = new JSONObject(aweme.extraInfo);
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.tab.pla18", "gca", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                JSONObject jSONObject = new JSONObject();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = jSONObject;
                }
                ((JSONObject) objCreateFailure).put("series_tab_insert_type", "this_episode");
                aweme.extraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objCreateFailure);
                return aweme;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.pla18", "gca", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadCache: ");
                sb.append(e.getMessage());
                ALog.e("PlayletTabFeedCacheLoader", StringBuilderCache.release(sb));
                return aweme;
            }
        }
        return null;
    }

    private final boolean matchSaveStrategy(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        SeriesInteractive seriesInteractive;
        if (!aweme.isSeriesAweme() || C2272281Dq3.LIZIZ.LIZJ(aweme) || ((seriesStructV2 = aweme.seriesInfo) != null && (seriesInteractive = seriesStructV2.seriesInteractive) != null && seriesInteractive.enableConfig)) {
            return false;
        }
        return true;
    }

    private final boolean createFile(File file) throws IOException {
        if (!file.exists()) {
            try {
                file.createNewFile();
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.pla18", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("PlayletTabFeedCacheLoader", O.C("createFile: ", e.getMessage()));
                return false;
            }
        }
        return true;
    }

    public final boolean cacheRestorePlaylet(Aweme aweme) throws Throwable {
        FileOutputStream fileOutputStream;
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return false;
        }
        new StringBuilder();
        String str = File.separator;
        String strC = O.C(absolutePath, str, "playlet_restore");
        File file = new File(strC);
        if (!file.exists()) {
            file.mkdir();
        }
        new StringBuilder();
        File file2 = new File(O.C(strC, str, getRestoreFileName()));
        if (createFile(file2)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aweme);
                FileUtils.LIZIZ(fileOutputStream);
                return true;
            } catch (Exception e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.pla18", "cares7pla4", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("PlayletTabFeedCacheLoader", O.C("cacheRestorePlaylet: ", e.getMessage()));
                FileUtils.LIZIZ(fileOutputStream2);
                return false;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                FileUtils.LIZIZ(fileOutputStream2);
                throw th;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void updateCache(final Aweme aweme, final Long l, boolean z) {
        if (((Boolean) SeriesTabRevisitInsertExperiment.LIZIZ.getValue()).booleanValue() && AccountProxyService.userService().isLogin() && aweme != null && l != null) {
            PlayletOfflineCacheLoader playletOfflineCacheLoader = INSTANCE;
            if (!playletOfflineCacheLoader.matchSaveStrategy(aweme)) {
                return;
            }
            try {
                recentlyWatchingPlaylet = aweme;
                recentlyWatchingPosition = l;
                final long jCurrentTimeMillis = System.currentTimeMillis() + (((C2052107u8) PlayletOfflineCacheSetting.LIZIZ.getValue()).LIZIZ() * 1000);
                recentlyWatchingDataExpireTime = Long.valueOf(jCurrentTimeMillis);
                if (z) {
                    Runnable runnable = new Runnable() { // from class: X.14dT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PlayletOfflineCacheLoader playletOfflineCacheLoader2 = PlayletOfflineCacheLoader.INSTANCE;
                            String string = playletOfflineCacheLoader2.getKeva().getString("recently_watching_playlet_aid", null);
                            if (TextUtils.isEmpty(string) || !TextUtils.equals(aweme.getAid(), string)) {
                                if (playletOfflineCacheLoader2.cacheRestorePlaylet(aweme)) {
                                    playletOfflineCacheLoader2.getKeva().storeString("recently_watching_playlet_aid", aweme.getAid());
                                } else {
                                    return;
                                }
                            }
                            playletOfflineCacheLoader2.getKeva().storeLong("recently_watching_position", l.longValue());
                            playletOfflineCacheLoader2.getKeva().storeLong("recently_watching_data_expire_time", jCurrentTimeMillis);
                        }
                    };
                    if (PlayletInnerFpsOptExperiment.LIZIZ().LJFF() && playletOfflineCacheLoader.getMWorkHandler() != null) {
                        Handler mWorkHandler = playletOfflineCacheLoader.getMWorkHandler();
                        if (mWorkHandler != null) {
                            mWorkHandler.post(runnable);
                            return;
                        }
                        return;
                    }
                    runnable.run();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.pla18", "uca", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCache: ");
                sb.append(e.getMessage());
                ALog.e("PlayletTabFeedCacheLoader", StringBuilderCache.release(sb));
            }
        }
    }
}
