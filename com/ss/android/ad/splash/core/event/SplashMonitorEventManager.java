package com.ss.android.ad.splash.core.event;

import X.C18WZ;
import X.C18YD;
import Y.ARunnableS54S1100000_44;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashMonitorEventManager {
    public static final Lazy<SplashMonitorEventManager> LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS342S0000000_44.get$arr$(91));
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public static void LIZ(String str, HashMap map) {
        C18WZ.LIZIZ().execute(new ARunnableS54S1100000_44(map, str, 9));
    }

    public static void LIZJ(int i, long j) {
        HashMap map = new HashMap();
        map.put("status", Integer.valueOf(i));
        if (j != 0) {
            map.put("duration", Integer.valueOf((int) (System.currentTimeMillis() - j)));
        }
        LIZ("bdas_lynx_template_parse_event", map);
    }

    public static void LIZLLL(C18YD splashAd, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        HashMap map = new HashMap();
        map.put("tag", "splash_ad");
        map.put("value", Long.valueOf(splashAd.k));
        LIZ(eventName, map);
    }

    public static void LJ(String str, boolean z) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("error", str);
        int i = 0;
        map.put("request_success", 0);
        map.put("from_downgrade", Integer.valueOf(z ? 1 : 0));
        if (C18WZ.LJIJ == 0) {
            i = 1;
        }
        map.put("is_hot_launch", Integer.valueOf(i));
        if (C18WZ.LJJIII != 0) {
            map.put("app_launch_to_response", Long.valueOf(System.currentTimeMillis() - C18WZ.LJJIII));
        }
        LIZ("bdas_splash_monitor_preload", map);
    }

    public static void LIZIZ(boolean z, boolean z2, boolean z3) {
        HashMap map = new HashMap();
        map.put("is_ad_id_same", Integer.valueOf(z ? 1 : 0));
        map.put("local_has_first_refresh_ad", Integer.valueOf(z2 ? 1 : 0));
        map.put("preload_has_first_refresh_ad", Integer.valueOf(z3 ? 1 : 0));
        LIZ("bdas_first_refresh_ad_cover", map);
    }

    public final void LJI(int i, long j, Boolean bool) {
        int i2;
        if (C18WZ.LJIJ == 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("is_hot_launch", Integer.valueOf(i2));
        if (i2 == 0) {
            map.put("splash_init_to_real_show", Long.valueOf(jCurrentTimeMillis - this.LIZ));
        }
        map.put("pick_finish_to_start_show", Long.valueOf(this.LIZLLL - this.LIZJ));
        map.put("start_show_to_real_show", Long.valueOf(jCurrentTimeMillis - this.LIZLLL));
        map.put("resource_type", Integer.valueOf(i));
        map.put("cid", Long.valueOf(j));
        if (bool != null) {
            map.put("video_is_h265", Boolean.valueOf(bool.booleanValue()));
        }
        LIZ("bdas_splash_monitor_show_splash", map);
    }

    public static void LJFF(int i, int i2, int i3, boolean z) {
        int i4;
        HashMap map = new HashMap();
        map.put("distance_y", Integer.valueOf(i2));
        map.put("distance_x", Integer.valueOf(i));
        if (z) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        map.put("is_valid", Integer.valueOf(i4));
        map.put("style", Integer.valueOf(i3));
        LIZ("bdas_style_slide_info", map);
    }

    public static void LJIIIZ(String cid, String version, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(version, "version");
        HashMap map = new HashMap();
        map.put("cid", cid);
        map.put("version", version);
        map.put("is_update_version", Boolean.valueOf(z));
        map.put("has_cache", Boolean.valueOf(z2));
        map.put("has_response_model", Boolean.valueOf(z3));
        LIZ("bdas_splash_model_version_update", map);
    }

    public static void LJII(int i, long j, int i2, String str, boolean z) {
        int i3;
        HashMap map = new HashMap();
        map.put("status", Integer.valueOf(z ? 1 : 0));
        map.put("render_type", Integer.valueOf(i));
        map.put("compliance_type", Integer.valueOf(i2));
        if (C18WZ.LJIJ == 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        map.put("is_hot_launch", Integer.valueOf(i3));
        if (str != null) {
            map.put("msg", str);
        }
        if (j != 0) {
            map.put("duration", Integer.valueOf((int) (System.currentTimeMillis() - j)));
        }
        LIZ("bdas_lynx_page_load_event", map);
    }
}
