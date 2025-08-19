package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import X.C1699130uCy;
import X.C20187213s3;
import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.scene.Scene;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class OfflineReportEvent {
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public static int LJII;
    public static int LJIIIIZZ;
    public static int LJIIIZ;
    public static int LJIIJ;
    public static int LJIIJJI;
    public static int LJIIL;
    public static int LJIILIIL;
    public static int LJIILJJIL;
    public static int LJIILL;
    public static long LJIILLIIL;
    public static long LJIIZILJ;
    public static double LJIJI;
    public static long LJIJJLI;
    public static int LJIL;
    public static int LJJ;
    public static long LJJIFFI;
    public static long LJJII;
    public static int LJJIIJ;
    public static int LJJIIZI;
    public static int LJJIJIIJI;
    public static long LJJIJIIJIL;
    public static long LJJIJL;
    public static long LJJIJLIJ;
    public static int LJJIL;
    public static int LJJIZ;
    public static long LJJJ;
    public static long LJJJI;
    public static int LJJJIL;
    public static int LJJJJ;
    public static long LJJJJJ;
    public static long LJJJJJL;
    public static long LJJJJLI;
    public static long LJJJJLL;
    public static long LJJJJZ;
    public static long LJJJLIIL;
    public static long LJJJLL;
    public static int LJJJLZIJ;
    public static int LJJLIIIIJ;
    public static int LJJLIIIJJI;
    public static int LJJLIIIJJIZ;
    public static int LJJLIIJ;
    public static int LJJLJ;
    public static int LJJLJLI;
    public static long LJJLL;
    public static long LJJZ;
    public static boolean LJJZZI;
    public static int LIZ = 1;
    public static int LJIJ = 2;
    public static int LJIJJ = 5;
    public static int LJJI = 1;
    public static int LJJIII = 1;
    public static int LJJIIJZLJL = 1;
    public static int LJJIIZ = 1;
    public static int LJJIJ = 2;
    public static int LJJIJIL = 1;
    public static String LJJJJI = "";
    public static String LJJJJIZL = "";
    public static int LJJJJL = 2;
    public static boolean LJJJJZI = true;
    public static String LJJJZ = "personal_center";
    public static final Integer LJJL = 1;
    public static int LJJLI = -1;
    public static int LJJLIIIJ = 4;
    public static int LJJLIIIJILLIZJL = 4;
    public static int LJJLIIIJL = 1;
    public static String LJJLIIIJLJLI = "click_pop";
    public static String LJJLIIIJLLLLLLLZ = "";
    public static String LJJLIL = "launch";

    public static int LIZ() {
        Context context;
        WeakReference<Context> weakReference = C20187213s3.LJFF;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(context);
        if (!networkTypeFast.isAvailable()) {
            return 4;
        }
        if (networkTypeFast == NetworkUtils.NetworkType.MOBILE_5G) {
            return 3;
        }
        if (networkTypeFast.is4GOrHigher() || !networkTypeFast.isWifi()) {
            return 2;
        }
        return 1;
    }

    public static void LJIILLIIL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action", LJJLIIIJILLIZJL);
        eventMapBuilderNewBuilder.appendParam("total_vv", C20187213s3.LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("total_duration", C20187213s3.LJIIL / 1000);
        eventMapBuilderNewBuilder.appendParam("exit_method", LJJLIIIJLJLI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_exit_notification", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportRevisitGuideEvent", "()V", "0");
    }

    public static void LJIIZILJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("duration", LJJIFFI);
        eventMapBuilderNewBuilder.appendParam("open_type", LJJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_setting_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportSettingEvent", "()V", "0");
        LJJIFFI = 0L;
    }

    public static void LJ() {
        if (LJJIIJ == 0) {
            LJJIIJ = OfflineKevaUtils.LIZLLL();
        }
        if (C20187213s3.LJ == null) {
            LJJIIJZLJL = 1;
        } else if (LJJJLZIJ == 1 && OfflineKevaUtils.LJIIIIZZ() > 0) {
            LJJIIJZLJL = 2;
        } else {
            LJJIIJZLJL = 3;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("cache_count_setting", LJJIII);
        eventMapBuilderNewBuilder.appendParam("cache_count_setting_previous", LJJIIJ);
        eventMapBuilderNewBuilder.appendParam("cache_status", LJJIIJZLJL);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJJZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_cache_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportCacheSettingEvent", "()V", "0");
    }

    public static void LJIIIIZZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("duration", LJIJJLI);
        eventMapBuilderNewBuilder.appendParam("has_cache", LJIL);
        eventMapBuilderNewBuilder.appendParam("is_cleaned", LJJ);
        eventMapBuilderNewBuilder.appendParam("video_type", LJJL);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJJZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportEnterEvent", "()V", "0");
        LJJ = 0;
        LJIJJLI = 0L;
    }

    public static void LJIIJ() {
        if (C20187213s3.LJ == null) {
            LJJIIJZLJL = 1;
        } else if (LJJJLZIJ == 1 && OfflineKevaUtils.LJIIIIZZ() > 0) {
            LJJIIJZLJL = 2;
        } else {
            LJJIIJZLJL = 3;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("cache_status", LJJIIJZLJL);
        eventMapBuilderNewBuilder.appendParam("video_type", LJJL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportOfflineExit", "()V", "0");
    }

    public static void LJIJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", LJJJJI);
        eventMapBuilderNewBuilder.appendParam("video_id", LJJJJIZL);
        eventMapBuilderNewBuilder.appendParam("duration", LJJJJJ);
        eventMapBuilderNewBuilder.appendParam("play_duration", LJJJJJL);
        eventMapBuilderNewBuilder.appendParam("is_finished", LJJJJL);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJJZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_video_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportVideoPlayEvent", "()V", "0");
    }

    public static void LJIJI() {
        if (LJJJJLI == 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - LJJJJLI;
        LJIIZILJ = j;
        if (LJIL == 1) {
            LJIILLIIL = j - LJJJJZ;
        } else {
            long j2 = LJJJLIIL;
            if (j2 > 0) {
                LJIILLIIL = (jUptimeMillis - j2) - LJJJJZ;
            }
        }
        if (LJIILLIIL < 0) {
            LJIILLIIL = 0L;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("is_first", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("network_status", LJIJ);
        eventMapBuilderNewBuilder.appendParam("vv_count", LIZJ);
        eventMapBuilderNewBuilder.appendParam("uvv_count", LIZLLL);
        eventMapBuilderNewBuilder.appendParam("finish_count", LJ);
        eventMapBuilderNewBuilder.appendParam("unique_finish_count", LJFF);
        eventMapBuilderNewBuilder.appendParam("offline_vv_count", LJI);
        eventMapBuilderNewBuilder.appendParam("offline_finish_count", LJII);
        eventMapBuilderNewBuilder.appendParam("follow_count", LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("offline_follow_count", LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("like_count", LJIIJ);
        eventMapBuilderNewBuilder.appendParam("offline_like_count", LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("favor_count", 0);
        eventMapBuilderNewBuilder.appendParam("offline_favor_count", 0);
        eventMapBuilderNewBuilder.appendParam("share_count", LJIILJJIL);
        eventMapBuilderNewBuilder.appendParam("offline_share_count", LJIILL);
        long j3 = 1000;
        eventMapBuilderNewBuilder.appendParam("play_duration", LJIILLIIL / j3);
        eventMapBuilderNewBuilder.appendParam("stay_duration", LJIIZILJ / j3);
        eventMapBuilderNewBuilder.appendParam("network_level", LJIJJ);
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(LJIJI));
        eventMapBuilderNewBuilder.appendParam("comment_count", LJIIL);
        eventMapBuilderNewBuilder.appendParam("offline_comment_count", LJIILIIL);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJJZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_consumption", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportWatchEvent", "()V", "0");
        LIZJ = 0;
        LIZLLL = 0;
        LJ = 0;
        LJFF = 0;
        LJI = 0;
        LJII = 0;
        LJIIIIZZ = 0;
        LJIIIZ = 0;
        LJIIJ = 0;
        LJIIJJI = 0;
        LJIILJJIL = 0;
        LJIILL = 0;
        LJIIL = 0;
        LJIILIIL = 0;
        LJIILLIIL = 0L;
        LJIIZILJ = 0L;
        LJJJJZ = 0L;
        LJJJJLL = 0L;
        LJJJJZI = true;
        LJJJJLI = 0L;
        LJJJLIIL = 0L;
    }

    public static void LIZIZ(int i) {
        LJJIIZI = i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("block_type", LJJIIZI);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJJZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_cache_load_block", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportCacheBlock", "(I)V", "0");
    }

    public static void LJI(int i) {
        if (SystemClock.uptimeMillis() - LJJJLL <= 1000) {
            return;
        }
        LJJJLL = SystemClock.uptimeMillis();
        LJJJJ = i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("exit_reason", LJJJJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_cache_load_recover", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportCachingResume", "(I)V", "0");
    }

    public static void LJII(String enter) {
        Intrinsics.checkNotNullParameter(enter, "enter");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enter);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_click_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportClickDownload", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(int i) {
        int i2;
        LJJIJIL = i;
        LJJIJIIJI = OfflineKevaUtils.LJIIIIZZ();
        LJJIJIIJIL = OfflineKevaUtils.LJ() / 1048576;
        if (OfflineModeCacheVideoManager.LIZ().LJ()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        LJJIJ = i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("cache_status", LJJIJ);
        eventMapBuilderNewBuilder.appendParam("cache_count", LJJIJIIJI);
        eventMapBuilderNewBuilder.appendParam("cache_size", LJJIJIIJIL);
        eventMapBuilderNewBuilder.appendParam("clean_type", LJJIJIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_cache_clean", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportCacheClean", "(I)V", "0");
    }

    public static void LJFF(int i) {
        LJJJIL = i;
        LJJJI = (SystemClock.uptimeMillis() - LJJIJL) / 1000;
        LJJIZ = OfflineKevaUtils.LJIIIIZZ();
        LJJJ = OfflineKevaUtils.LJ() / 1048576;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("one_percent_duratioin", LJJIJLIJ);
        eventMapBuilderNewBuilder.appendParam("total_percent", LJJIL);
        eventMapBuilderNewBuilder.appendParam("total_cache_count", LJJIZ);
        eventMapBuilderNewBuilder.appendParam("total_cache_size", LJJJ);
        eventMapBuilderNewBuilder.appendParam("total_duration", LJJJI);
        eventMapBuilderNewBuilder.appendParam("exit_reason", LJJJIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_cache_load_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportCachingBlock", "(I)V", "0");
    }

    public static void LJIIL(Set awemeSet) {
        Intrinsics.checkNotNullParameter(awemeSet, "awemeSet");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(awemeSet);
        Iterator it = awemeSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (arrayList.contains(aweme)) {
                if (C1699130uCy.LJIIIIZZ(aweme)) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((Aweme) next).getMixId(), aweme.getMixId())) {
                            arrayList2.add(next);
                        }
                    }
                    CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS888S0100000_4(aweme, 196));
                    LJIIJJI(arrayList2.size(), aweme);
                } else {
                    arrayList.remove(aweme);
                    i++;
                }
            }
        }
        if (i > 0) {
            LJIIJJI(i, null);
        }
    }

    public static void LIZLLL(int i) {
        Lazy lazy = OfflineKevaUtils.LIZ;
        long j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("offline_guide_cache", System.currentTimeMillis());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 1) {
            if (i == 2) {
                LJJLIIIIJ = (int) ((jCurrentTimeMillis - j) / 86400000);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeLong("offline_guide_use", jCurrentTimeMillis);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, LJJLI);
                eventMapBuilderNewBuilder.appendParam("days_interval", LJJLIIIIJ);
                eventMapBuilderNewBuilder.appendParam("action", LJJLIIIJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_consumption_notification", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportCacheGuideEvent", "(I)V", "0");
            }
        } else {
            LJJLIIIIJ = (int) ((jCurrentTimeMillis - j) / 86400000);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeLong("offline_guide_cache", jCurrentTimeMillis);
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, LJJLI);
            eventMapBuilderNewBuilder2.appendParam("available_storage_size", DeviceInfo.getAvailableInternalStorageSize() / 1048576);
            eventMapBuilderNewBuilder2.appendParam("days_interval", LJJLIIIIJ);
            eventMapBuilderNewBuilder2.appendParam("action", LJJLIIIJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_notification", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportCacheGuideEvent", "(I)V", "0");
        }
        LJJLI = -1;
    }

    public static final void LJIILJJIL(String str) {
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        int size = ((ArrayList) OfflineActiveDownloadManager.LJIIZILJ()).size();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("video_num", size);
        eventMapBuilderNewBuilder.appendParam("recommend_video_num", OfflineKevaUtils.LJIIIIZZ());
        eventMapBuilderNewBuilder.appendParam("select_video_num", size);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listLJIIZILJ = OfflineActiveDownloadManager.LJIIZILJ();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJIIZILJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (C1699130uCy.LJIIIIZZ((Aweme) next)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String mixId = ((Aweme) it2.next()).getMixId();
            Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
            linkedHashSet.add(mixId);
        }
        eventMapBuilderNewBuilder.appendParam("collection_num", linkedHashSet.size());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_management_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportOfflineModeEnterManagementPage$doReport", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJIILL(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        int i = 1;
        if (AppLog.getCurrentSessionId() != null) {
            if (LJJLIIIJLLLLLLLZ.equals(AppLog.getCurrentSessionId())) {
                LJJLJLI++;
            } else {
                String currentSessionId = AppLog.getCurrentSessionId();
                Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
                LJJLIIIJLLLLLLLZ = currentSessionId;
                LJJLJLI = 1;
            }
        }
        if (OfflineKevaUtils.LJIIIIZZ() <= 0) {
            i = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("order", LJJLJLI);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJLIL);
        eventMapBuilderNewBuilder.appendParam("network_status", LIZ());
        eventMapBuilderNewBuilder.appendParam("has_cache", i);
        eventMapBuilderNewBuilder.appendParam("action", action);
        eventMapBuilderNewBuilder.appendParam("duration", (SystemClock.elapsedRealtime() - LJJLL) / 1000);
        eventMapBuilderNewBuilder.appendParam("is_open_offline_mode", LJJLJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_net_status_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportOfflineNetStatusPage", "(Ljava/lang/String;)V", "0");
    }

    public static void LJIIIZ(int i, String aids) {
        Intrinsics.checkNotNullParameter(aids, "aids");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aid", aids);
        eventMapBuilderNewBuilder.appendParam("download_cnt", i);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_cache_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportOfflineCacheSuccess", "(Ljava/lang/String;I)V", "0");
    }

    public static void LJIIJJI(int i, Aweme aweme) {
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("local_count", i);
        if (aweme != null && C1699130uCy.LJIIIIZZ(aweme)) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        eventMapBuilderNewBuilder.appendParam("video_type", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_clear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportOfflineModeClear", "(ILcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LJIILIIL(int i, int i2, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_count", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("video_type", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportOfflineModeDownload", "(Ljava/lang/String;II)V", "0");
    }
}
