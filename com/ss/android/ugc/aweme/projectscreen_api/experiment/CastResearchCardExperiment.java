package com.ss.android.ugc.aweme.projectscreen_api.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

@ABKey("cast_research_card_config")
/* loaded from: classes.dex */
public final class CastResearchCardExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CastResearchCardExperiment$config$2) new Function0<JSONObject>() { // from class: com.ss.android.ugc.aweme.projectscreen_api.experiment.CastResearchCardExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            try {
                return new JSONObject(ABManager.getInstance().getStringValue(true, "cast_research_card_config", 31744, "{\"research_card_enable\":-1,\"research_card_show_frequency_control\":{\"x_days\":7,\"max_show_times\":1},\"disable_research_condition\":{\"x_show_times_and_no_consume_condition\":2,\"need_hide_if_consumed_condition\":0},\"research_card_show_strategies\":[{\"cast_user_type\":\"all_user\",\"search_count_today_condition\":-1,\"consecutive_search_failed_count_condition\":-1}]}"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.CastResearchCardExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    });
    public static JSONObject LIZIZ;
    public static JSONObject LIZJ;
    public static JSONArray LIZLLL;

    public static JSONObject LIZ() {
        String strOptString;
        boolean z;
        JSONObject jSONObject = LIZJ;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) LIZ.getValue();
        if (jSONObject2 != null && (strOptString = jSONObject2.optString("disable_research_condition", "")) != null) {
            if (strOptString.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    LIZJ = new JSONObject(strOptString);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.cas6", "gdis4res28con", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return LIZJ;
    }

    public static JSONObject LIZIZ() {
        String strOptString;
        boolean z;
        JSONObject jSONObject = LIZIZ;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) LIZ.getValue();
        if (jSONObject2 != null && (strOptString = jSONObject2.optString("research_card_show_frequency_control", "")) != null) {
            if (strOptString.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    LIZIZ = new JSONObject(strOptString);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.cas6", "gfrecon10con", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return LIZIZ;
    }

    public static JSONArray LIZJ() {
        String strOptString;
        boolean z;
        JSONArray jSONArray = LIZLLL;
        if (jSONArray != null) {
            return jSONArray;
        }
        JSONObject jSONObject = (JSONObject) LIZ.getValue();
        if (jSONObject != null && (strOptString = jSONObject.optString("research_card_show_strategies", "")) != null) {
            if (strOptString.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    LIZLLL = new JSONArray(strOptString);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.cas6", "gsstr10", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return LIZLLL;
    }
}
