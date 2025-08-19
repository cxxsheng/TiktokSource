package com.ss.android.ad.splash.core.event;

import X.C1571770qtY;
import X.C18XO;
import X.C18YD;
import X.C18YS;
import X.C20464714vi;
import X.C21331618Tf;
import X.C21342318Xi;
import X.C21342518Xk;
import X.C21345418Yn;
import X.C21363818cL;
import android.graphics.Point;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdViewEventDispatcher {
    public static final Lazy<SplashAdViewEventDispatcher> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS342S0000000_44.get$arr$(90));
    public long LIZ;

    public static int LIZJ(C21363818cL c21363818cL, int i) {
        int i2;
        if (c21363818cL != null && (i2 = c21363818cL.LJJIIZI) != -1) {
            return i2;
        }
        return i;
    }

    public static void LIZ(HashMap map, C18YD c18yd) {
        JSONObject jSONObject = c18yd.x2;
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("owner_open_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "rawLiveData.optString(\"owner_open_id\")");
        map.put("anchor_open_id", strOptString);
        String strOptString2 = jSONObject.optString("anchor_id");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "rawLiveData.optString(\"anchor_id\")");
        map.put("anchor_id", strOptString2);
        String strOptString3 = jSONObject.optString("room_id");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "rawLiveData.optString(\"room_id\")");
        map.put("room_id", strOptString3);
    }

    public static void LIZIZ(JSONObject jSONObject, C18YD c18yd) throws JSONException {
        JSONObject jSONObject2 = c18yd.x2;
        if (jSONObject2 == null) {
            return;
        }
        jSONObject.put("anchor_open_id", jSONObject2.optString("owner_open_id"));
        jSONObject.put("anchor_id", jSONObject2.optString("anchor_id"));
        jSONObject.put("room_id", jSONObject2.optString("room_id"));
    }

    public static void LJII(C18YD c18yd, int i) {
        if (c18yd == null) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("end_type", Integer.valueOf(i));
        String str = c18yd.l;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("open_url", str);
        String str3 = c18yd.v;
        if (str3 == null) {
            str3 = "";
        }
        map.put("web_url", str3);
        String str4 = c18yd.n;
        if (str4 == null) {
            str4 = "";
        }
        map.put("micro_url", str4);
        String str5 = c18yd.o;
        if (str5 != null) {
            str2 = str5;
        }
        map.put("wechat_info", str2);
        JSONObject jSONObject = c18yd.x2;
        if (jSONObject != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "it.toString()");
            map.put("raw_live", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        C18XO.LIZ().LIZLLL(c18yd, 0L, "splash_over_info", null, map);
        SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[splash_over_info]埋点", c18yd.k);
    }

    public static void LJFF(int i, C18YD splashAd) {
        IAdTrackerDepend iAdTrackerDepend;
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        if (splashAd.L == -101) {
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            C21331618Tf.LIZ().getClass();
            SplashMonitorEventManager.LIZLLL(splashAd, "bdas_play_over");
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("duration", String.valueOf(i));
        map.put("percent", "100");
        map.put("is_ad_event", ProfileManager.VERSION);
        HashMap<String, Object> map2 = new HashMap<>();
        LIZ(map2, splashAd);
        map.put("ad_fetch_time", Long.valueOf(splashAd.c));
        if (!C20464714vi.LIZIZ(splashAd.getLogExtra())) {
            String logExtra = splashAd.getLogExtra();
            Intrinsics.checkNotNullExpressionValue(logExtra, "splashAd.logExtra");
            map.put("log_extra", logExtra);
        }
        C18XO.LIZ().LIZLLL(splashAd, 0L, "play_over", map, map2);
        C21342518Xk c21342518Xk = splashAd.C;
        if (c21342518Xk != null && (iAdTrackerDepend = (IAdTrackerDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdTrackerDepend.class, null, 2, null)) != null) {
            iAdTrackerDepend.onC2SEvent(new AdTrackEventModel("play_over", c21342518Xk.LIZIZ, splashAd.k, splashAd.getLogExtra(), null, true, -1L, null));
        }
        SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[play_over]埋点", splashAd.k);
    }

    public final void LJI(C18YD splash, C18YS clickConfig) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(splash, "splash");
        Intrinsics.checkNotNullParameter(clickConfig, "clickConfig");
        if (splash.L == -101) {
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            C21331618Tf.LIZ().getClass();
            SplashMonitorEventManager.LIZLLL(splash, "bdas_click");
            return;
        }
        JSONObject jSONObject = clickConfig.LJII;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            Point point = clickConfig.LIZ;
            JSONObject jSONObject2 = clickConfig.LJIIIIZZ;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.putOpt("load_type", Integer.valueOf(splash.F));
            String str = "0";
            if (!splash.LJJJJI()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject2.putOpt("is_topview", obj);
            jSONObject2.put("ad_platform", splash.u2);
            C18XO.LIZ().getClass();
            int iLIZIZ = C18XO.LIZIZ(splash);
            jSONObject2.put("compliance_type", iLIZIZ);
            jSONObject2.put("real_compliance_type", LIZJ(splash.p, iLIZIZ));
            jSONObject2.putOpt("fake_click_check", clickConfig.LJI);
            if (point != null) {
                jSONObject2.putOpt("click_x", Integer.valueOf(point.x));
                jSONObject2.putOpt("click_y", Integer.valueOf(point.y));
            }
            int[] iArrLJIILL = C21342318Xi.LJIILL();
            jSONObject2.putOpt("screen_width", Integer.valueOf(iArrLJIILL[0]));
            jSONObject2.putOpt("screen_height", Integer.valueOf(iArrLJIILL[1]));
            if (!C20464714vi.LIZIZ(clickConfig.LJIIJ)) {
                jSONObject2.putOpt("trigger_method", clickConfig.LJIIJ);
            }
            if (splash.T1) {
                str = ProfileManager.VERSION;
            }
            jSONObject2.putOpt("is_from_realtime_v1", str);
            jSONObject2.putOpt("show_time", Long.valueOf(System.currentTimeMillis() - this.LIZ));
            LIZIZ(jSONObject2, splash);
            jSONObject.putOpt("ad_extra_data", jSONObject2);
            jSONObject.putOpt("area", 0);
            jSONObject.putOpt("log_extra", splash.getLogExtra());
            jSONObject.putOpt("is_ad_event", ProfileManager.VERSION);
            jSONObject.putOpt("show_time", Long.valueOf(System.currentTimeMillis() - this.LIZ));
            jSONObject.put("ad_fetch_time", splash.c);
            if (!C20464714vi.LIZIZ(clickConfig.LIZLLL)) {
                jSONObject.put("refer", clickConfig.LIZLLL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ev.SplashAdViewEventDispatcher", "adSendSplashAdClickEvent", "java/lang/Exception", ProfileManager.VERSION);
            IAdHostMonitorDepend iAdHostMonitorDepend = (IAdHostMonitorDepend) ExtensionsKt.LIZ(IAdHostMonitorDepend.class);
            if (iAdHostMonitorDepend != null) {
                iAdHostMonitorDepend.ensureNotReachHere(e, "click event params error", null);
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendSplashAdClickEvent: ");
            sb.append(e.getMessage());
            splashAdLogger.d("SplashAdViewEventDispatcher", StringBuilderCache.release(sb));
        }
        C18XO.LIZ().onEvent(splash.k, "splash_ad", "click", jSONObject);
        IAdTrackerDepend iAdTrackerDepend = (IAdTrackerDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdTrackerDepend.class, null, 2, null);
        if (iAdTrackerDepend != null) {
            iAdTrackerDepend.onC2SEvent(new AdTrackEventModel("click", splash.H, splash.k, splash.getLogExtra(), null, true, -1L, null));
        }
        SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[click]埋点", splash.k);
    }

    public static void LIZLLL(String label, C18YD splashAd, HashMap map, HashMap map2) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        C18XO.LIZ().getClass();
        int iLIZIZ = C18XO.LIZIZ(splashAd);
        map2.put("compliance_type", Integer.valueOf(iLIZIZ));
        map2.put("real_compliance_type", Integer.valueOf(LIZJ(splashAd.p, iLIZIZ)));
        C18XO.LIZ().LIZLLL(splashAd, 0L, label, map, map2);
    }

    public static void LJIIIIZZ(C18YD splashAd, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        if (splashAd.L == -101) {
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            C21331618Tf.LIZ().getClass();
            SplashMonitorEventManager.LIZLLL(splashAd, "bdas_play_break");
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        HashMap<String, Object> map2 = new HashMap<>();
        long j = i;
        map2.put("duration", String.valueOf(j));
        map2.put("percent", Integer.valueOf(C21345418Yn.LIZ(j, i2)));
        map2.put("category", "umeng");
        map.put("break_reason", Integer.valueOf(i3));
        LIZ(map, splashAd);
        C18XO.LIZ().LIZLLL(splashAd, splashAd.k, "play_break", map2, map);
        SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[play_break]埋点", splashAd.k);
    }

    public static void LJ(C18YD splashAd, float f, float f2, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        HashMap<String, Object> map3 = new HashMap<>();
        if (map2 != null) {
            map3.putAll(map2);
        }
        C18XO.LIZ().getClass();
        int iLIZIZ = C18XO.LIZIZ(splashAd);
        map3.put("compliance_type", Integer.valueOf(iLIZIZ));
        map3.put("real_compliance_type", Integer.valueOf(LIZJ(splashAd.p, iLIZIZ)));
        map3.put("is_topview", "0");
        map3.put("click_x", Integer.valueOf((int) f));
        map3.put("click_y", Integer.valueOf((int) f2));
        int[] iArrLJIILL = C21342318Xi.LJIILL();
        map3.put("screen_width", Integer.valueOf(iArrLJIILL[0]));
        map3.put("screen_height", Integer.valueOf(iArrLJIILL[1]));
        HashMap<String, Object> map4 = new HashMap<>();
        if (map != null) {
            map4.putAll(map);
        }
        if (!map4.containsKey("refer")) {
            map4.put("refer", "splash");
        }
        C18XO.LIZ().LIZLLL(splashAd, 0L, "otherclick", map4, map3);
    }
}
