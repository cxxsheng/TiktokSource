package com.ss.android.ugc.aweme.hamlet.impl.world;

import X.C0HF5;
import X.C0OED;
import X.C0YR2;
import X.C1223300hpV;
import X.C12QP;
import X.C12QU;
import X.C12RJ;
import X.C12RY;
import X.C12SJ;
import X.C12TL;
import X.C19797812Rh;
import X.C19800512Si;
import X.C435710Gw2;
import X.C444950HQc;
import android.net.Uri;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.env.api.EnvConfig;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scene.Scene;
import com.bytedance.scx.utils.SCXMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.net.BaseResponse;
import com.ss.android.ugc.aweme.hamlet.impl.net.HamletBaseResponse;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class WorldTechMonitor {
    public static long LJFF;
    public static boolean LJI;
    public static boolean LJIIIIZZ;
    public static String LJIIIZ;
    public static long LJIIJ;
    public static boolean LJIIJJI;
    public static boolean LJIIL;
    public static final WorldTechMonitor LIZ = new WorldTechMonitor();
    public static final String LIZIZ = "WorldMonitor";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";
    public static String LJII = "";
    public static final C12RY LJIILIIL = new C12SJ() { // from class: X.12RY
        @Override // X.C12SJ
        public final void LIZJ(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            WorldTechMonitor.timeStatistics(data);
        }

        @Override // X.C12SJ
        public final void LIZ(String eventName, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            WorldTechMonitor worldTechMonitor = WorldTechMonitor.LIZ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            worldTechMonitor.report(eventName, jSONObject, true);
        }

        @Override // X.C12SJ
        public final void LIZIZ(String scene, String str) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scx_");
            sb.append(scene);
            WorldTechMonitor.monitorException(StringBuilderCache.release(sb), str);
        }
    };

    @JvmStatic
    public static final void monitorWorldPlayStart() {
        LJIIJ = System.currentTimeMillis();
    }

    public final boolean hasXPlayLogId() {
        return StringExtKt.isNotNullOrEmpty(LJIIIZ);
    }

    public final void injectSCXReporter() {
        C12SJ c12sj = SCXMonitor.LIZ;
        SCXMonitor.LIZ = LJIILIIL;
    }

    @JvmStatic
    public static final void reStartWorld() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZLLL = string;
        LJI = false;
    }

    @JvmStatic
    public static final void restartEngine() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZJ = string;
        LJI = false;
    }

    @JvmStatic
    public static final void startWorld() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZLLL = string;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        LIZJ = string2;
        LJFF = C0HF5.LIZIZ() / 1048576;
        LJIIIZ = null;
    }

    public final String getEnv() {
        EnvConfig envConfigLIZIZ = C1223300hpV.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(envConfigLIZIZ.LIZIZ());
        sb.append('@');
        String lowerCase = envConfigLIZIZ.getEnv().name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void setGameUrl(String str) {
        LJII = str;
    }

    @JvmStatic
    public static final void setPreload(boolean z) {
        LJI = z;
    }

    @JvmStatic
    public static final void setRecording(boolean z) {
        LJIIIIZZ = z;
    }

    @JvmStatic
    public static final void updateEngineType(String str) {
        LJ = str;
    }

    public final void setRecovery(boolean z) {
        LJIIL = z;
    }

    public final void setXPlayHasFirstFrame(boolean z) {
        LJIIJJI = z;
    }

    public final void setXPlayLogId(String str) {
        LJIIIZ = str;
    }

    @JvmStatic
    public static final void monitorWorldPlayEnd(String str) {
        if (LJIIJ == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", "world_play_duration");
        jSONObject.put("duration", System.currentTimeMillis() - LJIIJ);
        jSONObject.put("message", str);
        LIZ.report("hamlet_world_tech_container_flow", jSONObject, true);
        LJIIJ = 0L;
    }

    @JvmStatic
    public static final void netApiRequest(Call<?> call) {
        if (call == null) {
            return;
        }
        String url = call.request().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        reportNetApi(0, "req", 0L, C435710Gw2.LIZ(url), call.request().getUrl(), null);
    }

    @JvmStatic
    public static final void timeStatistics(JSONObject bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LIZ.report("hamlet_world_tech_time_statistics", bundle, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[timeStatistics]");
        sb.append(bundle);
        C12RJ.LIZ(StringBuilderCache.release(sb), null, false, true);
    }

    public final Integer getCodeFromResponse(SsResponse<String> ssResponse) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(ssResponse.body()).optJSONObject("base_resp");
            if (jSONObjectOptJSONObject != null) {
                return Integer.valueOf(jSONObjectOptJSONObject.optInt("status_code"));
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.WorldTechMonitor", "getCodeFromResponse", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @JvmStatic
    public static final void putCommonParams(JSONObject json) {
        String apkVersion;
        String str;
        Map mapMapOf;
        WorldMetaData worldMetaData;
        Intrinsics.checkNotNullParameter(json, "json");
        json.put("params_for_special", "hamlet");
        json.put("engine_type", LJ);
        json.put("run_id", LIZJ);
        json.put("launch_id", LIZLLL);
        C12QU c12qu = WorldActivityManager.LIZJ;
        if (c12qu == null || (worldMetaData = c12qu.LIZIZ) == null || (apkVersion = worldMetaData.getApkVersion()) == null) {
            apkVersion = "";
        }
        json.put("apk_version_name", apkVersion);
        json.put("is_recovery", LJIIL ? 1 : 0);
        json.put("xplay_has_first_frame", LJIIJJI ? 1 : 0);
        json.put("xplay_log_id", LJIIIZ);
        synchronized (C0OED.LIZ) {
            if (Intrinsics.areEqual(((LinkedHashMap) C0OED.LIZIZ).get("controller_state"), (Object) 0)) {
                str = "single_operator";
            } else if (Intrinsics.areEqual(((LinkedHashMap) C0OED.LIZIZ).get("controller_state"), (Object) 1)) {
                str = "duo_operator";
            } else if (Intrinsics.areEqual(((LinkedHashMap) C0OED.LIZIZ).get("controller_state"), (Object) 2)) {
                str = "duo_watcher";
            } else {
                str = "";
            }
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("role_type", str));
        }
        C0YR2.LIZIZ(mapMapOf, json);
        C0YR2.LIZIZ(C12QP.LIZ.LIZJ(), json);
    }

    @JvmStatic
    public static final void monitorException(String scene, Throwable th) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        monitorException(scene, Log.getStackTraceString(th));
    }

    @JvmStatic
    public static final void engineEvent(String eventName, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_name", eventName);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str);
        LIZ.report("hamlet_world_tech_engine_event", jSONObject, false);
    }

    @JvmStatic
    public static final void engineFlow(String state, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("engine_state", state);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str);
        LIZ.report("hamlet_world_tech_engine_flow", jSONObject, false);
    }

    public final void menuFirstScreen(long j, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str);
        report("hamlet_world_menu_first_screen", jSONObject, true);
    }

    @JvmStatic
    public static final void monitorResCacheDirSize(long j, String resType) throws JSONException {
        Intrinsics.checkNotNullParameter(resType, "resType");
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dir_");
        sb.append(resType);
        jSONObject.put(Scene.SCENE_SERVICE, StringBuilderCache.release(sb));
        jSONObject.put("resource_size", j);
        LIZ.report("hamlet_world_tech_res_cache_monitor", jSONObject, false);
    }

    @JvmStatic
    public static final void trackEvent(String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (str != null) {
            try {
                LIZ.report(eventName, new JSONObject(str), true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldTechMonitor", "trae", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = LogUtil.LIZ;
                LogUtil.LIZJ(LIZIZ, "trackEvent", th);
            }
        }
    }

    @JvmStatic
    public static final void monitorException(String scene, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        jSONObject.put("detail", str2);
        LIZ.report("hamlet_world_tech_exception", jSONObject, true);
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(", detail:");
        sb.append(str);
        LogUtil.LIZIZ("monitorException", StringBuilderCache.release(sb));
        if (C12TL.LIZJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[exception]");
            sb2.append(scene);
            sb2.append(", ");
            sb2.append(str);
            C12RJ.LIZ(StringBuilderCache.release(sb2), null, false, false);
        }
    }

    @JvmStatic
    public static final void netApiError(Call<?> call, Throwable t2) throws JSONException {
        Intrinsics.checkNotNullParameter(t2, "t");
        if (call == null) {
            return;
        }
        String url = call.request().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        reportNetApi(-1, "rsp", 0L, C435710Gw2.LIZ(url), Log.getStackTraceString(t2), null);
        if (C12TL.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[net error]");
            String url2 = call.request().getUrl();
            Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
            sb.append(C435710Gw2.LIZ(url2));
            sb.append(", ");
            sb.append(Log.getStackTraceString(t2));
            C12RJ.LIZ(StringBuilderCache.release(sb), null, false, false);
        }
    }

    @JvmStatic
    public static final <T extends HamletBaseResponse> void netApiResponse(Call<?> call, SsResponse<T> ssResponse) throws JSONException {
        int iIntValue;
        Integer code;
        if (call == null || ssResponse == null) {
            return;
        }
        String strLIZ = C444950HQc.LIZ(ssResponse);
        T tBody = ssResponse.body();
        String url = call.request().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        String strLIZ2 = C435710Gw2.LIZ(url);
        BaseResponse baseResp = tBody.getBaseResp();
        if (baseResp != null && (code = baseResp.getCode()) != null) {
            iIntValue = code.intValue();
        } else {
            iIntValue = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logId=");
        sb.append(strLIZ);
        reportNetApi(iIntValue, "rsp", 0L, strLIZ2, StringBuilderCache.release(sb), C19800512Si.LIZLLL(tBody));
    }

    @JvmStatic
    public static final void netApiResponseString(Call<?> call, SsResponse<String> ssResponse) throws JSONException {
        int iIntValue;
        long j;
        if (call == null || ssResponse == null) {
            return;
        }
        String strLIZ = C444950HQc.LIZ(ssResponse);
        String strBody = ssResponse.body();
        String url = call.request().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        String strLIZ2 = C435710Gw2.LIZ(url);
        Integer codeFromResponse = LIZ.getCodeFromResponse(ssResponse);
        if (codeFromResponse != null) {
            iIntValue = codeFromResponse.intValue();
        } else {
            iIntValue = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logId=");
        sb.append(strLIZ);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZLLL = C19800512Si.LIZLLL(strBody);
        RetrofitMetrics metrics = call.request().getMetrics();
        if (metrics != null) {
            j = metrics.executeTime;
        } else {
            j = 0;
        }
        reportNetApi(iIntValue, "rsp", j, strLIZ2, strRelease, strLIZLLL);
    }

    @JvmStatic
    public static final void putCommonParams(JSONObject jSONObject, boolean z) {
        int i;
        try {
            int i2 = 1;
            if (LJI) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_preload", i);
            jSONObject.put("game_url", LJII);
            if (!C12TL.LIZJ()) {
                i2 = 0;
            }
            jSONObject.put("is_debug", i2);
            if (z) {
                jSONObject.put("total_memory_mb", LJFF);
                jSONObject.put("available_memory_mb", C0HF5.LIZ());
            }
            putCommonParams(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldTechMonitor", "putCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZJ(LIZIZ, "putCommonParams", th);
        }
    }

    public final void perfStatistics(String scene, C19797812Rh prefData) {
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(prefData, "prefData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        if (LJIIIIZZ) {
            str = "recording";
        } else {
            str = "";
        }
        jSONObject.put("scene_state", str);
        jSONObject.put("min_value", Float.valueOf(prefData.LIZIZ));
        jSONObject.put("max_value", Float.valueOf(prefData.LIZ));
        jSONObject.put("avg_value", Float.valueOf(prefData.LIZJ));
        report("hamlet_world_tech_perf_statistics", jSONObject, true);
    }

    @JvmStatic
    public static final void engineResult(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i);
        jSONObject.put("message", str);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str2);
        LIZ.report("hamlet_world_tech_launch_engine_result", jSONObject, true);
    }

    public final void report(String str, JSONObject jSONObject, boolean z) {
        putCommonParams(jSONObject, z);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor", "com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor", "report", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "0");
    }

    @JvmStatic
    public static final void enterRoomFlow(Integer num, String scene, String str) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.put("status", iIntValue);
        jSONObject.put("message", str);
        LIZ.report("hamlet_world_tech_enter_room_flow", jSONObject, true);
    }

    public final void menuRuntimeError(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", str);
        jSONObject.put("error_msg", str2);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str3);
        report("hamlet_world_menu_runtime_fatal_error", jSONObject, true);
        Lazy lazy = LogUtil.LIZ;
        String str4 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("menuRuntimeError:");
        sb.append(str);
        sb.append(',');
        sb.append(str2);
        LogUtil.LIZIZ(str4, StringBuilderCache.release(sb));
        if (C12TL.LIZJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[menu error]");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(str2);
            C12RJ.LIZ(StringBuilderCache.release(sb2), null, false, false);
        }
    }

    @JvmStatic
    public static final void containerFlow(long j, String action, String str, String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", action);
        jSONObject.put("message", str);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str2);
        jSONObject.put("duration", j);
        LIZ.report("hamlet_world_tech_container_flow", jSONObject, true);
    }

    @JvmStatic
    public static final void monitorResCacheHit(String scene, String str, String str2, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            str = ExtKt.removeQuery(uri);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldTechMonitor", "monitorResCacheHit", "java/lang/Throwable", ProfileManager.VERSION);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("res_url", str);
        jSONObject.put("result", z ? 1 : 0);
        jSONObject.put("message", str2);
        LIZ.report("hamlet_world_tech_res_cache_monitor", jSONObject, false);
    }

    public final void perfStatics(String scene, float f, float f2, float f3) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        if (LJIIIIZZ) {
            str = "recording";
        } else {
            str = "";
        }
        jSONObject.put("scene_state", str);
        jSONObject.put("min_value", Float.valueOf(f));
        jSONObject.put("max_value", Float.valueOf(f2));
        jSONObject.put("avg_value", Float.valueOf(f3));
        report("hamlet_world_tech_perf_statistics", jSONObject, true);
    }

    @JvmStatic
    public static final void monitorVBridge(int i, String scene, String tunnel, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tunnel, "tunnel");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("result", i);
        jSONObject.put("message", str);
        jSONObject.put("tunnel", tunnel);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str2);
        LIZ.report("hamlet_world_tech_vbridge_monitor", jSONObject, false);
    }

    public final void menuLoadStatus(int i, long j, String schema, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schema", schema);
        jSONObject.put("result", i);
        jSONObject.put("duration", j);
        jSONObject.put("error_msg", str);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str2);
        report("hamlet_world_menu_load_status", jSONObject, true);
        Lazy lazy = LogUtil.LIZ;
        String str3 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("menuLoadStatus:");
        sb.append(i);
        sb.append(',');
        sb.append(j);
        LogUtil.LIZ(str3, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void reportNetApi(int i, String type, long j, String apiUrl, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, type);
        StringBuilder sb = StringBuilderCache.get();
        WorldTechMonitor worldTechMonitor = LIZ;
        sb.append(worldTechMonitor.getEnv());
        sb.append(apiUrl);
        jSONObject.put("api_url", StringBuilderCache.release(sb));
        jSONObject.put("error_code", i);
        jSONObject.put("error_msg", str);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str2);
        if (j > 0) {
            jSONObject.put("duration", j);
        }
        worldTechMonitor.report("hamlet_world_tech_net_api_monitor", jSONObject, true);
        if (C12TL.LIZJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[net ");
            sb2.append(type);
            sb2.append(']');
            sb2.append(apiUrl);
            sb2.append(", ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(str2);
            sb2.append(",duration:");
            sb2.append(j);
            C12RJ.LIZ(StringBuilderCache.release(sb2), null, false, false);
        }
    }

    @JvmStatic
    public static final void monitorResCache(String scene, int i, String str, String resUrl, float f, long j, long j2, long j3, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        if (i == 1) {
            try {
                Uri uri = Uri.parse(resUrl);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                resUrl = ExtKt.removeQuery(uri);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldTechMonitor", "monitorResCache", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("result", i);
        jSONObject.put("message", str);
        jSONObject.put("res_url", resUrl);
        jSONObject.put(MiPushMessage.KEY_EXTRA, str2);
        jSONObject.put("download_speed", Float.valueOf(f));
        jSONObject.put("resource_size", j3);
        jSONObject.put("download_time", j);
        jSONObject.put("real_download_time", j2);
        LIZ.report("hamlet_world_tech_res_cache_monitor", jSONObject, false);
    }
}
