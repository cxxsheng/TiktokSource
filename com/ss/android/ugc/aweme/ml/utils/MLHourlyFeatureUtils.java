package com.ss.android.ugc.aweme.ml.utils;

import X.C134Q;
import X.C1760160vnP;
import X.C19939412tB;
import X.C19952112vE;
import X.C620002Nf;
import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class MLHourlyFeatureUtils {
    public static final HashMap<String, Pair<String, String>> LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("hf_ci_ai_har0", new Pair("hourly_cl_ai_har0_rate_7d", "cl_ai_har")), TuplesKt.to("hf_ci_ai_har1", new Pair("hourly_cl_ai_har1_rate_7d", "cl_ai_har")), TuplesKt.to("hf_ci_ai_har2", new Pair("hourly_cl_ai_har2_rate_7d", "cl_ai_har")), TuplesKt.to("hf_ci_ai_har3", new Pair("hourly_cl_ai_har3_rate_7d", "cl_ai_har")), TuplesKt.to("hf_cl_ai_har_ext4", new Pair("hourly_cl_ai_har_ext4_rate_7d", "cl_ai_har_ext")), TuplesKt.to("hf_cl_ai_har_ext5", new Pair("hourly_cl_ai_har_ext5_rate_7d", "cl_ai_har_ext")), TuplesKt.to("hf_cl_ai_har_ext6", new Pair("hourly_cl_ai_har_ext6_rate_7d", "cl_ai_har_ext")), TuplesKt.to("hf_cl_ai_har_ext999", new Pair("hourly_cl_ai_har_ext999_rate_7d", "cl_ai_har_ext")), TuplesKt.to("hf_cl_ai_har_ori0", new Pair("hourly_cl_ai_har_ori0_rate_7d", "cl_ai_har_ori")), TuplesKt.to("hf_cl_ai_har_ori1", new Pair("hourly_cl_ai_har_ori1_rate_7d", "cl_ai_har_ori")), TuplesKt.to("hf_cl_ai_har_ori2", new Pair("hourly_cl_ai_har_ori2_rate_7d", "cl_ai_har_ori")), TuplesKt.to("hf_slide_speed", new Pair("hourly_slide_speed_avg_7d", "slide_speed")), TuplesKt.to("hf_is_crossed_hand", new Pair("hourly_is_crossed_hand1_rate_7d", "is_crossed_hand")), TuplesKt.to("hf_cl_ai_pythia_main_instant", new Pair("hourly_cl_ai_pythia_main_instant_avg_7d", "cl_ai_pythia_main_instant")), TuplesKt.to("hf_memory_available", new Pair("hourly_memory_available_avg_7d", "memory_available")), TuplesKt.to("hf_ui_drop", new Pair("hourly_ui_drop_avg_7d", "ui_drop")), TuplesKt.to("hf_cur_speed", new Pair("hourly_cur_speed_avg_7d", "cur_speed")), TuplesKt.to("hf_is_wifi", new Pair("hourly_is_wifi_rate_7d", "is_wifi")), TuplesKt.to("hf_is_mobile", new Pair("hourly_is_mobile_rate_7d", "is_mobile")), TuplesKt.to("hf_net_quality_lv", new Pair("hourly_net_quality_lv_avg_7d", "net_quality_lv")), TuplesKt.to("hf_tcp_rtt", new Pair("hourly_tcp_rtt_avg_7d", "tcp_rtt")), TuplesKt.to("hf_http_rtt", new Pair("hourly_http_rtt_avg_7d", "http_rtt")), TuplesKt.to("hf_tcp_band", new Pair("hourly_tcp_band_avg_7d", "tcp_band")), TuplesKt.to("hf_battery_pct", new Pair("hourly_battery_pct_avg_7d", "battery_pct")), TuplesKt.to("hf_is_charge", new Pair("hourly_is_charge1_rate_7d", "is_charge")), TuplesKt.to("hf_battery_temperature", new Pair("hourly_battery_temperature_avg_7d", "battery_temperature")), TuplesKt.to("hf_brightness_screen", new Pair("hourly_brightness_screen_avg_7d", "brightness_screen")));
    public static final ConcurrentHashMap<String, Float> LIZIZ = new ConcurrentHashMap<>();
    public static final Disposable LIZJ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(84), 63));

    public static Float LIZ(String featureName) {
        String str;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        ConcurrentHashMap<String, Float> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.containsKey(featureName)) {
            return concurrentHashMap.get(featureName);
        }
        Pair<String, String> pair = LIZ.get(featureName);
        if (pair == null) {
            return null;
        }
        Object objLJFF = C19939412tB.b.LJFF(pair.getFirst(), null);
        if (!(objLJFF instanceof String) || (str = (String) objLJFF) == null) {
            str = "";
        }
        if (str.length() <= 0) {
            return null;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        C19952112vE.LJII();
        int i = C19952112vE.LIZ;
        if (i < 0 || i >= listSplit$default.size()) {
            return null;
        }
        float fLIZIZ = C1760160vnP.LIZIZ(0.0f, (String) listSplit$default.get(i));
        concurrentHashMap.put(featureName, Float.valueOf(fLIZIZ));
        return Float.valueOf(fLIZIZ);
    }

    public static Float LIZIZ(String featureName) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        String strSubstring = featureName.substring(0, featureName.length() - 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Pair<String, String> pair = LIZ.get(strSubstring);
        if (pair == null) {
            return null;
        }
        Float fLIZ = LIZ(strSubstring);
        float fFloatValue2 = 0.0f;
        if (fLIZ != null) {
            fFloatValue = fLIZ.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Number numberLIZJ = C620002Nf.LIZJ(C134Q.b.LJFF(pair.getSecond(), null));
        if (numberLIZJ != null) {
            fFloatValue2 = numberLIZJ.floatValue();
        }
        return Float.valueOf(fFloatValue2 - fFloatValue);
    }
}
