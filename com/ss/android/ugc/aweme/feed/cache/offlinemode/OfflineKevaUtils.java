package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.OfflineModeLiteExp;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class OfflineKevaUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(236));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(235));

    public static long LJ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("has_cache_bytes", 0L);
    }

    public static boolean LJII() {
        return ((Keva) LIZIZ.getValue()).getBoolean("offline_off_first_usr", true);
    }

    public static int LJIIIIZZ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("local_video_count", 0);
    }

    public static int LJIIIZ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("true_cache_count", 100);
    }

    public static int LJIIJJI() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("user_enable", 0);
    }

    public static String LJFF() {
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getString("current_aid", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LJI() {
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getString("user_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static int LIZLLL() {
        int i;
        if (LJIIJJI() != 2 && LJIIJJI() != 3 && !OfflineModeLiteExp.LIZ()) {
            i = 100;
        } else {
            i = 50;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("cache_count", i);
    }

    public static boolean LJIIJ() {
        Keva repo = Keva.getRepo("offline_mode_keva");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offline_use_data_dialog_checkbox");
        sb.append(AccountProxyService.userService().getCurUserId());
        return repo.getBoolean(StringBuilderCache.release(sb), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ() {
        /*
            java.lang.String r0 = "offline_mode_keva"
            com.bytedance.keva.Keva r2 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.String r0 = "getRepo(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = "offline_active_download_aids"
            java.lang.String r0 = ""
            java.lang.String r5 = r2.getString(r1, r0)
            if (r5 == 0) goto L1c
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L33
            if (r0 != 0) goto L1c
            goto L1e
        L1c:
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 != 0) goto L52
            X.088N r0 = new X.088N     // Catch: java.lang.Exception -> L33
            r0.<init>()     // Catch: java.lang.Exception -> L33
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L33
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L33
            java.lang.Object r0 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L33
            goto L53
        L33:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.ca.of.off5"
            java.lang.String r2 = "gact2dowaid1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r5)
            java.lang.String r0 = "KevaStoreGsonObjectError"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L52:
            r0 = 0
        L53:
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L5c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils.LIZ():java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZIZ() {
        /*
            java.lang.String r0 = "offline_mode_keva"
            com.bytedance.keva.Keva r2 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.String r0 = "getRepo(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = "offline_active_download_played_aids"
            java.lang.String r0 = ""
            java.lang.String r5 = r2.getString(r1, r0)
            if (r5 == 0) goto L1c
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L33
            if (r0 != 0) goto L1c
            goto L1e
        L1c:
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 != 0) goto L52
            X.088O r0 = new X.088O     // Catch: java.lang.Exception -> L33
            r0.<init>()     // Catch: java.lang.Exception -> L33
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L33
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L33
            java.lang.Object r0 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L33
            goto L53
        L33:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.ca.of.off5"
            java.lang.String r2 = "gact2dowpla6aid1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r5)
            java.lang.String r0 = "KevaStoreGsonObjectError"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L52:
            r0 = 0
        L53:
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L5c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils.LIZIZ():java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZJ() {
        /*
            java.lang.String r0 = "offline_mode_keva"
            com.bytedance.keva.Keva r2 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.String r0 = "getRepo(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = "offline_active_download_played_aids_for_stat"
            java.lang.String r0 = ""
            java.lang.String r5 = r2.getString(r1, r0)
            if (r5 == 0) goto L1c
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L33
            if (r0 != 0) goto L1c
            goto L1e
        L1c:
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 != 0) goto L52
            X.088P r0 = new X.088P     // Catch: java.lang.Exception -> L33
            r0.<init>()     // Catch: java.lang.Exception -> L33
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L33
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L33
            java.lang.Object r0 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L33
            goto L53
        L33:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.ca.of.off5"
            java.lang.String r2 = "gact2dowpla6aid1fosta5"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r5)
            java.lang.String r0 = "KevaStoreGsonObjectError"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L52:
            r0 = 0
        L53:
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L5c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils.LIZJ():java.util.Map");
    }

    public static void LJIILLIIL(boolean z) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeBoolean("offline_back_to_feed", z);
    }

    public static void LJIIZILJ(long j) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeLong("has_cache_bytes", j);
    }

    public static void LJIJ(long j) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeLong("cache_time", j);
    }

    public static void LJIJJ(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeInt("local_video_count", i);
    }

    public static void LJIJJLI(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeInt("true_cache_count", i);
    }

    public static void LJIL(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeInt("user_enable", i);
    }

    public static void LJIJI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeString("user_id", uid);
    }

    public static long LJIIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Keva repo = Keva.getRepo("offline_mode_keva");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offline_active_start_time_aid");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(aid);
        return repo.getLong(StringBuilderCache.release(sb), -1L);
    }

    public static void LJIILIIL(Map aids) {
        Intrinsics.checkNotNullParameter(aids, "aids");
        Keva repo = Keva.getRepo("offline_mode_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        try {
            repo.storeString("offline_active_download_aids", GsonUtil.toJson(aids));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off5", "seact2dowaid1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("KevaStoreGsonObjectError", "can not read or parse data to " + Map.class.getSimpleName() + ", content=" + aids, e);
        }
    }

    public static void LJIILJJIL(Map playedAids) {
        Intrinsics.checkNotNullParameter(playedAids, "playedAids");
        Keva repo = Keva.getRepo("offline_mode_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        try {
            repo.storeString("offline_active_download_played_aids", GsonUtil.toJson(playedAids));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off5", "seact2dowpla6aid1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("KevaStoreGsonObjectError", "can not read or parse data to " + Map.class.getSimpleName() + ", content=" + playedAids, e);
        }
    }

    public static void LJIILL(Map playedAids) {
        Intrinsics.checkNotNullParameter(playedAids, "playedAids");
        Keva repo = Keva.getRepo("offline_mode_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        try {
            repo.storeString("offline_active_download_played_aids_for_stat", GsonUtil.toJson(playedAids));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off5", "seact2dowpla6aid1fosta5", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("KevaStoreGsonObjectError", "can not read or parse data to " + Map.class.getSimpleName() + ", content=" + playedAids, e);
        }
    }
}
