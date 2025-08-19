package com.ss.android.ugc.aweme.feed.statistics;

import X.C2254181D4r;
import X.C986103ma;
import android.os.SystemClock;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class FeedDrawStatistics {
    public static C2254181D4r LIZIZ;
    public static C2254181D4r LIZJ;
    public static C2254181D4r LIZLLL;
    public static C2254181D4r LJ;
    public static final FeedDrawStatistics LIZ = new FeedDrawStatistics();
    public static long LJFF = Long.MAX_VALUE;
    public static long LJI = Long.MAX_VALUE;
    public static long LJII = Long.MAX_VALUE;
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(178));

    public static void LJIIIZ() {
        if (LJFF == Long.MAX_VALUE) {
            LJFF = SystemClock.elapsedRealtime();
        }
    }

    public static void LJIIJ() {
        if (LJI == Long.MAX_VALUE) {
            LJI = SystemClock.elapsedRealtime();
        }
    }

    public static void LJIIJJI() {
        if (LJII == Long.MAX_VALUE) {
            LJII = SystemClock.elapsedRealtime();
        }
    }

    public static void LJIILIIL() {
        LJ("重置首帧数据");
        LIZIZ = new C2254181D4r(0, 27);
        LIZLLL = new C2254181D4r(0, 27);
        LJ = new C2254181D4r(0, 27);
        LIZJ = new C2254181D4r(0, 27);
    }

    public static void LJ(String str) {
        C986103ma.LIZ("FeedDrawStatistics", str);
    }

    public static boolean LIZLLL(long... jArr) {
        for (long j : jArr) {
            if (j == Long.MAX_VALUE || j <= 0) {
                return false;
            }
        }
        return true;
    }

    public final void LJIIL(int i) {
        LJFF(this, true, 0, i, 2);
        LJI(i, true);
        LJII(i, true);
        FamiliarFeedStashType familiarFeedStashType = FamiliarFeedStashType.CACHE;
        if (i != familiarFeedStashType.getValue()) {
            LJIIIIZZ(this, true, 0, i, 2);
            return;
        }
        C2254181D4r c2254181D4r = LIZJ;
        if (c2254181D4r != null) {
            c2254181D4r.LJ = familiarFeedStashType.getValue();
        }
        LJ("已读缓存,不记录 first_unread_familiar_show_time");
    }

    public static void LIZIZ(long j, EventMapBuilder eventMapBuilder) {
        long j2 = LJII;
        long j3 = j2 - j;
        if (LIZLLL(j2, j3)) {
            eventMapBuilder.appendParam("create_request_duration_ms", j3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createToRequestDuration=");
            sb.append(j3);
            LJ(StringBuilderCache.release(sb));
        }
    }

    public static void LJI(int i, boolean z) {
        C2254181D4r c2254181D4r = LIZLLL;
        if (c2254181D4r != null && c2254181D4r.LIZIZ) {
            return;
        }
        C2254181D4r c2254181D4r2 = LIZIZ;
        if (c2254181D4r2 != null && !c2254181D4r2.LIZJ) {
            return;
        }
        if (!z) {
            LIZLLL = new C2254181D4r(0, 31);
            return;
        }
        if (c2254181D4r == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - c2254181D4r.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration_ms", jElapsedRealtime);
        eventMapBuilderNewBuilder.appendParam("cache_type", i);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_create_show_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics", "com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics", "mobFeedDrawTimeFromFragmentCreate", "(ZI)V", "0");
        C2254181D4r c2254181D4r3 = LIZLLL;
        if (c2254181D4r3 != null) {
            c2254181D4r3.LIZIZ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("familiar_create_show_time: ");
        sb.append(jElapsedRealtime);
        LJ(StringBuilderCache.release(sb));
    }

    public static void LJII(int i, boolean z) {
        C2254181D4r c2254181D4r;
        Object objValueOf;
        C2254181D4r c2254181D4r2 = LJ;
        if ((c2254181D4r2 != null && c2254181D4r2.LIZIZ) || ((c2254181D4r = LIZIZ) != null && !c2254181D4r.LIZJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh time: return, cacheType=");
            sb.append(i);
            LJ(StringBuilderCache.release(sb));
            return;
        }
        if (!z) {
            LJ = new C2254181D4r(0, 31);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refresh time: ");
            C2254181D4r c2254181D4r3 = LJ;
            if (c2254181D4r3 != null) {
                objValueOf = Long.valueOf(c2254181D4r3.LIZ);
            } else {
                objValueOf = null;
            }
            sb2.append(objValueOf);
            LJ(StringBuilderCache.release(sb2));
            return;
        }
        if (i != 0 || c2254181D4r2 == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - c2254181D4r2.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration_ms", jElapsedRealtime);
        long j = c2254181D4r2.LIZ;
        long j2 = LJII;
        long j3 = j - j2;
        if (LIZLLL(j2, j2)) {
            eventMapBuilderNewBuilder.appendParam("request_refresh_duration_ms", j3);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("requestToRefreshDuration=");
            sb3.append(j3);
            LJ(StringBuilderCache.release(sb3));
        }
        eventMapBuilderNewBuilder.appendParam("cache_type", i);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_refresh_show_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics", "com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics", "mobRefresh", "(I)V", "0");
        C2254181D4r c2254181D4r4 = LJ;
        if (c2254181D4r4 != null) {
            c2254181D4r4.LIZIZ = true;
        }
        LJ("refreshToShowDuration=" + jElapsedRealtime);
    }

    public static void LIZ(long j, long j2, EventMapBuilder eventMapBuilder) {
        long j3 = LJFF;
        long j4 = j3 - j;
        long j5 = j2 - j3;
        long j6 = LJII;
        long j7 = j6 - j3;
        long j8 = LJI;
        long j9 = j8 - j3;
        long j10 = j2 - j8;
        if (LIZLLL(j3, j6, j8, j4, j5, j7, j9)) {
            eventMapBuilder.appendParam("create_cache_duration_ms", j4);
            eventMapBuilder.appendParam("cache_show_duration_ms", j5);
            eventMapBuilder.appendParam("cache_request_duration_ms", j7);
            eventMapBuilder.appendParam("cache_read_duration", j9);
            eventMapBuilder.appendParam("cache_end_show_duration_ms", j10);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createToCacheDuration=");
            sb.append(j4);
            sb.append(",cacheToShowDuration=");
            sb.append(j5);
            sb.append(", cacheToRequestDuration=");
            sb.append(j7);
            sb.append(", cacheReadDuration=");
            sb.append(j9);
            sb.append(", cacheEndToShowDuration=");
            sb.append(j10);
            LJ(StringBuilderCache.release(sb));
        }
    }

    public static EventMapBuilder LIZJ(int i, C2254181D4r c2254181D4r, boolean z) {
        long j;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2254181D4r c2254181D4r2 = LIZLLL;
        if (c2254181D4r2 != null) {
            j = c2254181D4r2.LIZ;
        } else {
            j = 0;
        }
        long j2 = c2254181D4r.LIZ;
        long j3 = jElapsedRealtime - j2;
        long j4 = j - j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheType=");
        sb.append(i);
        sb.append(", clickToShowDuration=");
        sb.append(j3);
        sb.append(", clickToCreateDuration=");
        sb.append(j4);
        LJ(StringBuilderCache.release(sb));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration_ms", j3);
        eventMapBuilderNewBuilder.appendParam("click_create_duration_ms", j4);
        eventMapBuilderNewBuilder.appendParam("cache_type", i);
        eventMapBuilderNewBuilder.appendParam("enter_method", c2254181D4r.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        if (z) {
            LIZ(j, jElapsedRealtime, eventMapBuilderNewBuilder);
            LIZIZ(j, eventMapBuilderNewBuilder);
        } else if (i != 0) {
            LIZ(j, jElapsedRealtime, eventMapBuilderNewBuilder);
        } else {
            LIZIZ(j, eventMapBuilderNewBuilder);
        }
        if (FTPortraitExp.LIZ()) {
            eventMapBuilderNewBuilder.appendParam("familiar_tab_special_user", FTPortraitBuildManager.LJ());
            eventMapBuilderNewBuilder.appendParam("familiar_tab_low_consumption_depth_times", FTPortraitBuildManager.e.LJIILL());
            eventMapBuilderNewBuilder.appendParam("hide_dot_time_without_consume_times", FTPortraitBuildManager.LIZ());
            eventMapBuilderNewBuilder.appendParam("only_publish_landing_without_consume_times", FTPortraitBuildManager.LIZLLL());
        }
        return eventMapBuilderNewBuilder;
    }

    public static void LJFF(FeedDrawStatistics feedDrawStatistics, boolean z, int i, int i2, int i3) {
        EventMapBuilder eventMapBuilderLIZJ;
        SceneMonitor sceneMonitor;
        SceneMonitor sceneMonitor2;
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        feedDrawStatistics.getClass();
        C2254181D4r c2254181D4r = LIZIZ;
        if (c2254181D4r != null && (c2254181D4r.LIZIZ || !c2254181D4r.LIZJ)) {
            return;
        }
        if (!z) {
            LJ("first_familiar_show_time:点击朋友 tab");
            if (ABManager.getInstance().getBooleanValue(true, "familiar_tab_domino_monitor", 31744, false) && (sceneMonitor2 = (SceneMonitor) LJIIIIZZ.getValue()) != null) {
                sceneMonitor2.LJIILL();
            }
            LIZIZ = new C2254181D4r(i, 23);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("first_familiar_show_time:朋友 tab 首帧, cacheType=");
        sb.append(i2);
        LJ(StringBuilderCache.release(sb));
        C2254181D4r c2254181D4r2 = LIZIZ;
        if (c2254181D4r2 == null || (eventMapBuilderLIZJ = LIZJ(i2, c2254181D4r2, false)) == null) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("first_familiar_show_time", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics", "com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics", "mobFeedDrawTimeFromClickTab", "(ZII)V", "0");
        C2254181D4r c2254181D4r3 = LIZIZ;
        if (c2254181D4r3 != null) {
            c2254181D4r3.LIZIZ = true;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_tab_domino_monitor", 31744, false) || (sceneMonitor = (SceneMonitor) LJIIIIZZ.getValue()) == null) {
            return;
        }
        sceneMonitor.LJIILLIIL();
    }

    public static void LJIIIIZZ(FeedDrawStatistics feedDrawStatistics, boolean z, int i, int i2, int i3) {
        int value;
        boolean z2 = false;
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        feedDrawStatistics.getClass();
        C2254181D4r c2254181D4r = LIZJ;
        if (c2254181D4r != null && (c2254181D4r.LIZIZ || !c2254181D4r.LIZJ)) {
            return;
        }
        if (!z) {
            LJ("first_unread_familiar_show_time:点击朋友 tab");
            LIZJ = new C2254181D4r(i, 23);
            return;
        }
        if (c2254181D4r == null) {
            return;
        }
        int i4 = c2254181D4r.LJ;
        FamiliarFeedStashType familiarFeedStashType = FamiliarFeedStashType.CACHE;
        if (i4 == familiarFeedStashType.getValue() && i2 == FamiliarFeedStashType.NONE.getValue()) {
            z2 = true;
            value = familiarFeedStashType.getValue();
        } else {
            value = i2;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("first_unread_familiar_show_time", LIZJ(value, c2254181D4r, z2).builder(), "com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics", "com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics", "mobUnreadFeedDrawTime", "(ZII)V", "0");
        C2254181D4r c2254181D4r2 = LIZJ;
        if (c2254181D4r2 != null) {
            c2254181D4r2.LIZIZ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("first_unread_familiar_show_time:朋友 tab 首帧, cacheType=");
        sb.append(i2);
        sb.append(", cacheAndRequest=");
        sb.append(z2);
        LJ(StringBuilderCache.release(sb));
    }
}
