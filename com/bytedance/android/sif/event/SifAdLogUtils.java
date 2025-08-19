package com.bytedance.android.sif.event;

import X.C1541980q7V;
import X.C1548490qI0;
import com.bytedance.android.ad.bridges.log.SifLog;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SifAdLogUtils {
    public static final /* synthetic */ int LIZ = 0;

    public enum DisplayType {
        CARD("card"),
        FULL_SCREEN("fullscreen");

        public final String refer;

        public final String getRefer() {
            return this.refer;
        }

        DisplayType(String str) {
            this.refer = str;
        }
    }

    public static void LIZ(C1548490qI0 c1548490qI0, DisplayType type) throws JSONException {
        long jLongValue;
        Intrinsics.checkNotNullParameter(type, "type");
        if (c1548490qI0 != null) {
            Lazy lazy = SifLog.LIZ;
            C1541980q7V c1541980q7V = new C1541980q7V();
            c1541980q7V.LIZIZ(c1548490qI0.LJIIIZ(), "log_extra");
            Long value = c1548490qI0.LIZLLL().getValue();
            if (value != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            c1541980q7V.LIZJ = jLongValue;
            c1541980q7V.LJFF = "screenshot_monitor";
            c1541980q7V.LIZ = "anti_cheat";
            c1541980q7V.LIZIZ(type.getRefer(), "refer");
            c1541980q7V.LJFF(true);
        }
    }

    public static void LIZIZ(C1548490qI0 c1548490qI0, long j, boolean z) throws JSONException {
        long jLongValue;
        if (c1548490qI0 != null) {
            Lazy lazy = SifLog.LIZ;
            C1541980q7V c1541980q7V = new C1541980q7V();
            c1541980q7V.LIZIZ(c1548490qI0.LJIIIZ(), "log_extra");
            Long value = c1548490qI0.LIZLLL().getValue();
            if (value != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            c1541980q7V.LIZJ = jLongValue;
            c1541980q7V.LIZIZ(Long.valueOf(j), "ext_value");
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.putOpt("render_type", "lynx");
            }
            jSONObject.putOpt("stay_time", Long.valueOf(j));
            jSONObject.putOpt("ext_value", Long.valueOf(j));
            c1541980q7V.LIZ(jSONObject);
            c1541980q7V.LJFF = "stay_page";
            c1541980q7V.LIZ = "ad_wap_stat";
            c1541980q7V.LJFF(true);
        }
    }
}
