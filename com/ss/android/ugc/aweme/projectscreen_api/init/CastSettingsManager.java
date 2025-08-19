package com.ss.android.ugc.aweme.projectscreen_api.init;

import X.C395601Yx;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastBdleExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastBdlePlayOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastBdleResolutionOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastCacheResolutionOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastCompatibleExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastHotspotEnableExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastPlayUrlHttpOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastQuickExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastResearchCardExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastResolutionMixExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastSceneIdOptEnableExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastSearchPanelOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastSearchPanelOptV2Experiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastShowNotificationSceneExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastStartQueryTimeExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastTryCastMediaOpt2Experiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastUiOptExperiment;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastSettingsManager {
    public static String LIZ;
    public static String LIZIZ;
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final SharedPreferences LIZLLL = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "sdk_key_ott_cast_sdk", 0);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(449));

    public static JSONObject LIZ() {
        if (LIZJ() != null) {
            try {
                CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
                StringBuilder sb = new StringBuilder("getAwemeBusinessSettings: ");
                Lazy lazy = LJ;
                sb.append((JSONObject) lazy.getValue());
                castSourceUILog.d("CastSettingsManager", sb.toString());
                return (JSONObject) lazy.getValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.cas3", "gawbusset1", "java/lang/Exception", ProfileManager.VERSION);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }

    public static JSONObject LIZIZ() {
        String strLIZJ = LIZJ();
        JSONObject jSONObjectOptJSONObject = null;
        if (strLIZJ != null) {
            try {
                jSONObjectOptJSONObject = new JSONObject(strLIZJ).optJSONObject("source_feature_config");
                CastSourceUILog.INSTANCE.d("CastSettingsManager", "getCastFeatureSettings: " + jSONObjectOptJSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.cas3", "gcasfeaset1", "java/lang/Exception", ProfileManager.VERSION);
                CastSourceUILog.INSTANCE.d("CastSettingsManager", "getCastFeatureSettings failed: settingsStr=".concat(strLIZJ));
            }
        }
        if (jSONObjectOptJSONObject == null) {
            return new JSONObject();
        }
        return jSONObjectOptJSONObject;
    }

    public static String LIZJ() {
        boolean z;
        JSONObject jSONObject;
        int iOptInt;
        boolean z2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        Lazy lazy;
        String str;
        String stringValue;
        String stringValue2;
        String stringValue3;
        String stringValue4;
        int iOptInt2;
        boolean z3;
        boolean z4;
        String string = LIZ;
        if (string == null) {
            try {
                string = LIZLLL.getString("sdk_key_ott_cast_sdk", "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.cas3", "gset1bsp", "java/lang/Exception", ProfileManager.VERSION);
                string = null;
            }
        }
        boolean z5 = true;
        if (LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        if (string == null) {
            return null;
        }
        String str2 = LIZIZ;
        if (str2 != null) {
            return str2;
        }
        try {
            jSONObject = new JSONObject(string);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("source_feature_config");
            if (jSONObjectOptJSONObject != null) {
                C395601Yx.LIZIZ();
                JSONObject jSONObject7 = C395601Yx.LIZ;
                if (jSONObject7 != null) {
                    if (jSONObject7.optInt("enable") == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    jSONObjectOptJSONObject.put("cast_pre_search_enable", z4);
                    try {
                        jSONObjectOptJSONObject.put("cast_pre_search_config", new JSONObject(jSONObject7.optString("config")));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ini.cas3", "adjset1con", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                Lazy lazy2 = CastResearchCardExperiment.LIZ;
                JSONObject jSONObject8 = (JSONObject) lazy2.getValue();
                if (jSONObject8 != null) {
                    iOptInt = jSONObject8.optInt("research_card_enable", -1);
                } else {
                    iOptInt = -1;
                }
                if (iOptInt >= 0 && CastResearchCardExperiment.LIZIZ() != null && CastResearchCardExperiment.LIZ() != null && CastResearchCardExperiment.LIZJ() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    JSONObject jSONObject9 = (JSONObject) lazy2.getValue();
                    if (jSONObject9 != null) {
                        iOptInt2 = jSONObject9.optInt("research_card_enable", -1);
                    } else {
                        iOptInt2 = -1;
                    }
                    if (iOptInt2 == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jSONObjectOptJSONObject.put("research_card_enable", z3);
                    jSONObjectOptJSONObject.put("research_card_show_frequency_control", CastResearchCardExperiment.LIZIZ());
                    jSONObjectOptJSONObject.put("disable_research_condition", CastResearchCardExperiment.LIZ());
                    jSONObjectOptJSONObject.put("research_card_show_strategies", CastResearchCardExperiment.LIZJ());
                }
                jSONObjectOptJSONObject.put("send_try_cast_media_opt_2", ((Boolean) CastTryCastMediaOpt2Experiment.LIZ.getValue()).booleanValue());
                jSONObjectOptJSONObject.put("cast_resolution_mix", ((Boolean) CastResolutionMixExperiment.LIZ.getValue()).booleanValue());
                jSONObjectOptJSONObject.put("cache_resolution_opt", ((Boolean) CastCacheResolutionOptExperiment.LIZ.getValue()).booleanValue());
                int intValue = ABManager.getInstance().getIntValue(true, "cast_play_exit_guide_opt", 31744, -1);
                if (intValue >= 0) {
                    jSONObjectOptJSONObject.put("cast_play_exit_guide_opt", intValue);
                }
                jSONObjectOptJSONObject.put("play_url_head_http_opt", ((Boolean) CastPlayUrlHttpOptExperiment.LIZ.getValue()).booleanValue());
                jSONObjectOptJSONObject.put("first_query_delay_time", ((Number) CastStartQueryTimeExperiment.LIZ.getValue()).intValue());
                try {
                    stringValue4 = ABManager.getInstance().getStringValue(true, "cast_feedback_diagnosis_config", 31744, "{\"enable\":1,\"from_experiment\":1}");
                    Intrinsics.checkNotNull(stringValue4);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pro11.ex.cas12", "gcasfeedia12con", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!StringsKt__StringsKt.isBlank(stringValue4)) {
                    jSONObject2 = new JSONObject(stringValue4);
                } else {
                    jSONObject2 = null;
                }
                if (jSONObject2 != null) {
                    jSONObjectOptJSONObject.put("feedback_diagnosis_config", jSONObject2);
                }
                String str3 = (String) CastShowNotificationSceneExperiment.LIZ.getValue();
                if (str3 != null) {
                    jSONObjectOptJSONObject.put("enable_show_notification_scene", str3);
                }
                jSONObjectOptJSONObject.put("screen_cast_should_stop_position", ABManager.getInstance().getBooleanValue(true, "cast_should_stop_position_before_play", 31744, false));
                try {
                    stringValue3 = ABManager.getInstance().getStringValue(true, "screen_cast_redirect_config", 31744, "");
                    Intrinsics.checkNotNull(stringValue3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.pro11.ex.cas15", "gcasurred1con", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!StringsKt__StringsKt.isBlank(stringValue3)) {
                    jSONObject3 = new JSONObject(stringValue3);
                } else {
                    jSONObject3 = null;
                }
                if (jSONObject3 != null) {
                    jSONObjectOptJSONObject.put("url_redirect_config", jSONObject3);
                }
                Lazy lazy3 = CastQuickExperiment.LIZ;
                try {
                    stringValue2 = ABManager.getInstance().getStringValue(true, "cast_quick_config", 31744, "{\"enable\": false,\"default\": false}");
                    Intrinsics.checkNotNull(stringValue2);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.pro11.ex.cas17", "gcasquicon", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!StringsKt__StringsKt.isBlank(stringValue2)) {
                    jSONObject4 = new JSONObject(stringValue2);
                } else {
                    jSONObject4 = null;
                }
                if (jSONObject4 != null) {
                    jSONObjectOptJSONObject.put("cast_quick_enable", jSONObject4);
                }
                jSONObjectOptJSONObject.put("screen_cast_enable_via_hotspot", ((Boolean) CastHotspotEnableExperiment.LIZ.getValue()).booleanValue());
                jSONObjectOptJSONObject.put("cast_dy_search_ui_panel_opt", ((Boolean) CastSearchPanelOptExperiment.LIZ.getValue()).booleanValue());
                jSONObjectOptJSONObject.put("cast_new_ui_opt", CastUiOptExperiment.LIZ());
                Lazy lazy4 = CastBdleExperiment.LIZ;
                try {
                    stringValue = ABManager.getInstance().getStringValue(true, "cast_bdle_fun", 31744, "{\"enable\": false,\"encrypt\": 0}");
                    Intrinsics.checkNotNull(stringValue);
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.pro11.ex.CastBdleExperiment", "getCastBdleConfig", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!StringsKt__StringsKt.isBlank(stringValue)) {
                    jSONObject5 = new JSONObject(stringValue);
                } else {
                    jSONObject5 = null;
                }
                if (jSONObject5 != null) {
                    jSONObjectOptJSONObject.put("cast_bdle_fun", jSONObject5);
                }
                try {
                    lazy = CastCompatibleExperiment.LIZ;
                    str = (String) lazy.getValue();
                    Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.pro11.ex.CastCompatibleExperiment", "getCastCompatibleConfig", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!StringsKt__StringsKt.isBlank(str)) {
                    jSONObject6 = new JSONObject((String) lazy.getValue());
                } else {
                    jSONObject6 = null;
                }
                if (jSONObject6 != null) {
                    jSONObjectOptJSONObject.put("screen_cast_top_speed_cast_config_android", jSONObject6);
                }
                jSONObjectOptJSONObject.put("cast_dy_search_ui_panel_opt_v2", ((Number) CastSearchPanelOptV2Experiment.LIZ.getValue()).intValue());
                jSONObjectOptJSONObject.put("cast_scene_id_track_opt", CastSceneIdOptEnableExperiment.LIZ());
                jSONObjectOptJSONObject.put("cast_enter_inner", CastInnerEnableExperiment.LIZ());
                jSONObjectOptJSONObject.put("cast_bdle_play_opt", ((Boolean) CastBdlePlayOptExperiment.LIZ.getValue()).booleanValue());
                jSONObjectOptJSONObject.put("cast_bdle_resolution_opt", ((Boolean) CastBdleResolutionOptExperiment.LIZ.getValue()).booleanValue());
            } else {
                z5 = false;
            }
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.pro11.ini.cas3", "adjset1con", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (z5) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            if (!z) {
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        if (z) {
            LIZIZ = string;
            return string;
        }
        return string;
    }
}
