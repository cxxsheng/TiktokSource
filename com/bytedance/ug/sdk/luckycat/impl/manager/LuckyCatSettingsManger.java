package com.bytedance.ug.sdk.luckycat.impl.manager;

import X.C1155510g4A;
import X.C1155870g4k;
import X.C1156780g6D;
import X.C1160410gC4;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatSettingsManger {
    public final C1155510g4A LIZ = new C1155510g4A();

    public final boolean LIZ() {
        Object objLJIIJ = LJIIJ("common", "enable_canvas");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return true;
    }

    public final boolean LIZIZ() {
        Object objLJIIJ = LJIIJ("common", "enable_fallback_only_lucky_schema");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return true;
    }

    public final boolean LIZJ() {
        Object objLJIIJ = LJIIJ("container_config", "fmp_optimize_config", "enable_game_opt_route");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return false;
    }

    public final boolean LIZLLL() {
        Object objLJIIJ = LJIIJ("common", "enable_gecko_pass_is_build_32");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return true;
    }

    public final boolean LJ() {
        Object objLJIIJ = LJIIJ("common", "enable_gecko_register");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return true;
    }

    public final boolean LJI() {
        Object objLJIIJ = LJIIJ("common", "enable_pad_adapter");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return true;
    }

    public final boolean LJII() {
        Object objLJIIJ = LJIIJ("container_config", "release_download_manager_when_page_destroy");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return true;
    }

    public final JSONObject LJIIIZ() {
        Object objLJIIJ = LJIIJ("common", "device_score_config");
        if (objLJIIJ instanceof JSONObject) {
            return (JSONObject) objLJIIJ;
        }
        return null;
    }

    public final boolean LJFF() {
        C1155510g4A c1155510g4A = this.LIZ;
        c1155510g4A.LIZ();
        if (c1155510g4A.c == null) {
            return true;
        }
        Object objLJIIJ = LJIIJ("pia_config", "enable_luckycat_pia_webview");
        if (!(objLJIIJ instanceof Boolean)) {
            return false;
        }
        return ((Boolean) objLJIIJ).booleanValue();
    }

    public final List<String> LJIILJJIL() {
        String string;
        Object objLJIIJ = LJIIJ("container_config", "remove_schema_params");
        if (objLJIIJ instanceof JSONArray) {
            string = ((JSONArray) objLJIIJ).toString();
        } else {
            string = "[\"__dev\"]";
        }
        return (List) GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<List<String>>() { // from class: X.089j
        }.getType());
    }

    public final List<C1155870g4k> LJIIIIZZ() {
        Object objLJIIJ = LJIIJ("container_optimization", "ab_rules");
        if (objLJIIJ instanceof JSONArray) {
            try {
                return (List) GsonProtectorUtils.fromJson(new Gson(), ((JSONArray) objLJIIJ).toString(), new TypeToken<List<C1155870g4k>>() { // from class: X.0g4q
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyCatSettingsManger", "getContainerOptimizationAbRules", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ContainerOptimizationAbRules syntax error");
                sb.append(e.getMessage());
                C1160410gC4.LIZIZ("LuckyCatSettingsManger", StringBuilderCache.release(sb));
            }
        }
        return Collections.emptyList();
    }

    public final List<C1156780g6D> LJIIL() {
        String string;
        try {
            Type type = new TypeToken<ArrayList<C1156780g6D>>() { // from class: X.0g4p
            }.getType();
            try {
                string = LJIIJ("page_dependencies").toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyCatSettingsManger", "getPageDependencies", "java/lang/Exception", ProfileManager.VERSION);
                string = null;
            }
            if (string == null) {
                string = "[]";
            }
            return (List) new Gson().fromJson(string, type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatSettingsManger", "getPageDependencies", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return new ArrayList();
        }
    }

    public final List<String> LJIILIIL() {
        Object objLJIIJ = LJIIJ("router_track_params", "proxy_report_params");
        if (objLJIIJ instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) objLJIIJ;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    if (jSONArray.optString(i) != null) {
                        arrayList.add(jSONArray.optString(i));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyCatSettingsManger", "getProxyReportParams", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final List<String> LJIILL() {
        Object objLJIIJ = LJIIJ("router_track_params", "route_report_params");
        if (objLJIIJ instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) objLJIIJ;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    if (jSONArray.optString(i) != null) {
                        arrayList.add(jSONArray.optString(i));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyCatSettingsManger", "getRouteReportParams", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final Object LJIIJJI(String str) {
        if ("".equals(str)) {
            return null;
        }
        return LJIIJ(str.split("\\."));
    }

    public final Object LJIIJ(String... strArr) {
        C1155510g4A c1155510g4A = this.LIZ;
        if (strArr == null) {
            c1155510g4A.getClass();
        } else {
            c1155510g4A.LIZ();
            JSONObject jSONObject = c1155510g4A.c;
            Object objOpt = null;
            for (String str : strArr) {
                if (jSONObject != null && (objOpt = jSONObject.opt(str)) != null) {
                    if (objOpt instanceof JSONObject) {
                        jSONObject = (JSONObject) objOpt;
                    }
                }
            }
            return objOpt;
        }
        return null;
    }
}
