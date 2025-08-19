package com.ss.android.ugc.aweme.common;

import X.C01JC;
import X.C19818512Zg;
import X.C777750UWc;
import X.C777760UWd;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.lib.AppLogNewUtils;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class TrackerAttributionWrapper {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new TrackerAttributionWrapper();
    }

    @JvmStatic
    public static final Map<String, String> LIZIZ(Map<String, String> map) {
        Set<Map.Entry<String, String>> setEntrySet;
        HashMap map2 = new HashMap();
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry<String, String> entry : setEntrySet) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        return map2;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void LIZ(String str, Bundle bundle, String str2, String str3, String str4, String str5) {
        try {
            if (C777760UWd.LIZ() && bundle != null && bundle.getString(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME) == null) {
                bundle.putString(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
            }
            if (C01JC.LIZ() && bundle != null) {
                if (bundle.getString("event_origin_class_name") == null) {
                    bundle.putString("event_origin_class_name", str3);
                }
                if (bundle.getString("event_fun_name") == null) {
                    bundle.putString("event_fun_name", str4);
                }
                if (bundle.getString("event_fun_descriptor") == null) {
                    bundle.putString("event_fun_descriptor", str5);
                }
                if (bundle.getString("event_fun_is_static") == null) {
                    bundle.putString("event_fun_is_static", "0");
                }
            }
            AppLogNewUtils.onEventV3Bundle(str, bundle);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "applneutoev3bun", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "appLogNewUtilsOnEventV3Bundle bundle");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void LIZLLL(String str, String str2, String str3, String str4, String str5, String isStatic) {
        Intrinsics.checkNotNullParameter(isStatic, "isStatic");
        try {
            JSONObject jSONObject = new JSONObject();
            if (C777760UWd.LIZ()) {
                jSONObject.putOpt(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
            }
            if (C01JC.LIZ()) {
                jSONObject.putOpt("event_origin_class_name", str3);
                jSONObject.putOpt("event_fun_name", str4);
                jSONObject.putOpt("event_fun_descriptor", str5);
                jSONObject.putOpt("event_fun_is_static", isStatic);
            }
            if (C777750UWc.LIZ()) {
                jSONObject.putOpt("opt_json_copy_xyz", 1);
            }
            MobClickHelper.onEventV3(str, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void LIZJ(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        try {
            if (C777760UWd.LIZ() || C01JC.LIZ()) {
                map = LIZIZ(map);
                if (C777760UWd.LIZ()) {
                    HashMap map2 = (HashMap) map;
                    if (map2.get(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME) == null) {
                        map2.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
                    }
                }
                if (C01JC.LIZ()) {
                    HashMap map3 = (HashMap) map;
                    if (map3.get("event_origin_class_name") == null) {
                        map3.put("event_origin_class_name", str3);
                    }
                    if (map3.get("event_fun_name") == null) {
                        map3.put("event_fun_name", str4);
                    }
                    if (map3.get("event_fun_descriptor") == null) {
                        map3.put("event_fun_descriptor", str5);
                    }
                    if (map3.get("event_fun_is_static") == null) {
                        map3.put("event_fun_is_static", str6);
                    }
                }
            }
            C19818512Zg.LIZ(str, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclcom57oev3", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickCombinerOnEventV3");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void LJFF(String str, Map map, List list, String str2, String str3, String str4, String str5) {
        try {
            if (C777760UWd.LIZ() || C01JC.LIZ()) {
                map = LIZIZ(map);
                if (C777760UWd.LIZ()) {
                    HashMap map2 = (HashMap) map;
                    if (map2.get(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME) == null) {
                        map2.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
                    }
                }
                if (C01JC.LIZ()) {
                    HashMap map3 = (HashMap) map;
                    if (map3.get("event_origin_class_name") == null) {
                        map3.put("event_origin_class_name", str3);
                    }
                    if (map3.get("event_fun_name") == null) {
                        map3.put("event_fun_name", str4);
                    }
                    if (map3.get("event_fun_descriptor") == null) {
                        map3.put("event_fun_descriptor", str5);
                    }
                    if (map3.get("event_fun_is_static") == null) {
                        map3.put("event_fun_is_static", "0");
                    }
                }
            }
            MobClickHelper.onEventV3WithContext(str, (Map<String, String>) map, (List<ITrackContext>) list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3wcon5", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3WithContext map");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void mobClickHelperOnEventV3(String str, Map<String, String> map, String str2, String str3, String str4, String str5, String str6) {
        try {
            if (C777760UWd.LIZ() || C01JC.LIZ()) {
                map = LIZIZ(map);
                if (C777760UWd.LIZ()) {
                    HashMap map2 = (HashMap) map;
                    if (map2.get(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME) == null) {
                        map2.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
                    }
                }
                if (C01JC.LIZ()) {
                    HashMap map3 = (HashMap) map;
                    if (map3.get("event_origin_class_name") == null) {
                        map3.put("event_origin_class_name", str3);
                    }
                    if (map3.get("event_fun_name") == null) {
                        map3.put("event_fun_name", str4);
                    }
                    if (map3.get("event_fun_descriptor") == null) {
                        map3.put("event_fun_descriptor", str5);
                    }
                    if (map3.get("event_fun_is_static") == null) {
                        map3.put("event_fun_is_static", str6);
                    }
                }
            }
            MobClickHelper.onEventV3(str, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3 map");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void LJ(String str, String str2, String str3, String str4, String str5, String str6, JSONObject jSONObject) {
        try {
            if (C777760UWd.LIZ() || C01JC.LIZ()) {
                jSONObject = AppLogNewUtils.copyJson(jSONObject);
                if (jSONObject != null) {
                    if (C777760UWd.LIZ() && !jSONObject.has(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)) {
                        jSONObject.putOpt(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
                    }
                    if (C01JC.LIZ()) {
                        if (!jSONObject.has("event_origin_class_name")) {
                            jSONObject.putOpt("event_origin_class_name", str3);
                        }
                        if (!jSONObject.has("event_fun_name")) {
                            jSONObject.putOpt("event_fun_name", str4);
                        }
                        if (!jSONObject.has("event_fun_descriptor")) {
                            jSONObject.putOpt("event_fun_descriptor", str5);
                        }
                        if (!jSONObject.has("event_fun_is_static")) {
                            jSONObject.putOpt("event_fun_is_static", str6);
                        }
                    }
                    if (C777750UWc.LIZ() && !jSONObject.has("opt_json_copy_xyz")) {
                        jSONObject.putOpt("opt_json_copy_xyz", 1);
                    }
                } else {
                    jSONObject = null;
                }
            }
            AppLogNewUtils.onEventV3(str, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3j", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3Json");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void appLogNewUtilsOnEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4, String str5, String isStatic) {
        Intrinsics.checkNotNullParameter(isStatic, "isStatic");
        try {
            if (C777760UWd.LIZ() || C01JC.LIZ()) {
                jSONObject = AppLogNewUtils.copyJson(jSONObject);
                if (jSONObject != null) {
                    if (C777760UWd.LIZ() && !jSONObject.has(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)) {
                        jSONObject.putOpt(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
                    }
                    if (C01JC.LIZ()) {
                        if (!jSONObject.has("event_origin_class_name")) {
                            jSONObject.putOpt("event_origin_class_name", str3);
                        }
                        if (!jSONObject.has("event_fun_name")) {
                            jSONObject.putOpt("event_fun_name", str4);
                        }
                        if (!jSONObject.has("event_fun_descriptor")) {
                            jSONObject.putOpt("event_fun_descriptor", str5);
                        }
                        if (!jSONObject.has("event_fun_is_static")) {
                            jSONObject.putOpt("event_fun_is_static", isStatic);
                        }
                    }
                    if (C777750UWc.LIZ() && !jSONObject.has("opt_json_copy_xyz")) {
                        jSONObject.putOpt("opt_json_copy_xyz", 1);
                    }
                } else {
                    jSONObject = null;
                }
            }
            AppLogNewUtils.onEventV3(str, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "applneutoev3", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "appLogNewUtilsOnEventV3 json");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void mobClickHelperOnEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4, String str5, String str6) {
        try {
            if (C777760UWd.LIZ() || C01JC.LIZ()) {
                jSONObject = AppLogNewUtils.copyJson(jSONObject);
                if (jSONObject != null) {
                    if (C777760UWd.LIZ() && !jSONObject.has(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)) {
                        jSONObject.putOpt(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
                    }
                    if (C01JC.LIZ()) {
                        if (!jSONObject.has("event_origin_class_name")) {
                            jSONObject.putOpt("event_origin_class_name", str3);
                        }
                        if (!jSONObject.has("event_fun_name")) {
                            jSONObject.putOpt("event_fun_name", str4);
                        }
                        if (!jSONObject.has("event_fun_descriptor")) {
                            jSONObject.putOpt("event_fun_descriptor", str5);
                        }
                        if (!jSONObject.has("event_fun_is_static")) {
                            jSONObject.putOpt("event_fun_is_static", str6);
                        }
                    }
                    if (C777750UWc.LIZ() && !jSONObject.has("opt_json_copy_xyz")) {
                        jSONObject.putOpt("opt_json_copy_xyz", 1);
                    }
                } else {
                    jSONObject = null;
                }
            }
            MobClickHelper.onEventV3(str, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3 json");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void mobClickHelperOnEventV3(String str, Bundle bundle, String str2, String str3, String str4, String str5, String str6) {
        try {
            if (C777760UWd.LIZ() && bundle != null && bundle.getString(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME) == null) {
                bundle.putString(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
            }
            if (C01JC.LIZ() && bundle != null) {
                if (bundle.getString("event_origin_class_name") == null) {
                    bundle.putString("event_origin_class_name", str3);
                }
                if (bundle.getString("event_fun_name") == null) {
                    bundle.putString("event_fun_name", str4);
                }
                if (bundle.getString("event_fun_descriptor") == null) {
                    bundle.putString("event_fun_descriptor", str5);
                }
                if (bundle.getString("event_fun_is_static") == null) {
                    bundle.putString("event_fun_is_static", str6);
                }
            }
            MobClickHelper.onEventV3(str, bundle);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3 bundle");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void LJII(String str, Map<String, String> map, List<String> list, String str2, String str3, String str4, String str5, String str6) {
        try {
            if (C777760UWd.LIZ() || C01JC.LIZ()) {
                map = LIZIZ(map);
                if (C777760UWd.LIZ()) {
                    HashMap map2 = (HashMap) map;
                    if (map2.get(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME) == null) {
                        map2.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
                    }
                }
                if (C01JC.LIZ()) {
                    HashMap map3 = (HashMap) map;
                    if (map3.get("event_origin_class_name") == null) {
                        map3.put("event_origin_class_name", str3);
                    }
                    if (map3.get("event_fun_name") == null) {
                        map3.put("event_fun_name", str4);
                    }
                    if (map3.get("event_fun_descriptor") == null) {
                        map3.put("event_fun_descriptor", str5);
                    }
                    if (map3.get("event_fun_is_static") == null) {
                        map3.put("event_fun_is_static", str6);
                    }
                }
            }
            MobClickHelper.onEventV3WithTrackSources(str, map, list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3wtrasou1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3WithTrackSources map");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "埋点归因插桩专用 请勿直接调用")
    @JvmStatic
    public static final void LJI(String str, JSONObject jSONObject, List<? extends ITrackContext> list, String str2, String str3, String str4, String str5, String str6) {
        try {
            if (C777760UWd.LIZ() || C01JC.LIZ()) {
                jSONObject = AppLogNewUtils.copyJson(jSONObject);
                if (jSONObject != null) {
                    if (C777760UWd.LIZ() && !jSONObject.has(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)) {
                        jSONObject.putOpt(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str2);
                    }
                    if (C01JC.LIZ()) {
                        if (!jSONObject.has("event_origin_class_name")) {
                            jSONObject.putOpt("event_origin_class_name", str3);
                        }
                        if (!jSONObject.has("event_fun_name")) {
                            jSONObject.putOpt("event_fun_name", str4);
                        }
                        if (!jSONObject.has("event_fun_descriptor")) {
                            jSONObject.putOpt("event_fun_descriptor", str5);
                        }
                        if (!jSONObject.has("event_fun_is_static")) {
                            jSONObject.putOpt("event_fun_is_static", str6);
                        }
                    }
                    if (C777750UWc.LIZ() && !jSONObject.has("opt_json_copy_xyz")) {
                        jSONObject.putOpt("opt_json_copy_xyz", 1);
                    }
                } else {
                    jSONObject = null;
                }
            }
            MobClickHelper.onEventV3WithContext(str, jSONObject, (List<ITrackContext>) list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.tra4", "mclheloev3wcon5", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "mobClickHelperOnEventV3WithContext json");
        }
    }
}
