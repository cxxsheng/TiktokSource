package com.bytedance.novel.open_novel_impl.report;

import X.C1259950imc;
import X.C997103oM;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class NovelTabReport {
    public static final NovelTabReport LIZ = new NovelTabReport();

    public static void LIZ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("reload_count", i);
        LJIIIIZZ("dylite_homepage_tab_error_page_click", jSONObject);
    }

    public static void LIZLLL(String str) {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "errorMsg is null";
        }
        jSONObject.put("error_msg", str);
        LJIIIIZZ("dylite_homepage_tab_error_page_show", jSONObject);
    }

    public static void LJIIIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1259950imc c1259950imc = C997103oM.LIZ;
        long j = jCurrentTimeMillis - c1259950imc.LJIIIIZZ;
        long j2 = jCurrentTimeMillis - c1259950imc.LJIIL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("cold_boot_duration", j);
        jSONObject.put("homepage_duration", j2);
        LJIIIIZZ("dylite_novel_tab_fragment_create", jSONObject);
    }

    public static void LIZIZ(String tabName, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("is_page_out", i);
        jSONObject.put("current_tab", tabName);
        LJIIIIZZ("dylite_homepage_tab_is_page_out", jSONObject);
    }

    public static void LJIIIIZZ(String evenName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(evenName, "evenName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(evenName, jsonObject, "com.bytedance.novel.open_novel_impl.report.NovelTabReport", "com.bytedance.novel.open_novel_impl.report.NovelTabReport", "report", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    public static void LIZJ(String currentTag, boolean z) {
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", "start");
        jSONObject.put("isPreload", z);
        jSONObject.put("current_tab", currentTag);
        LJIIIIZZ("dylite_homepage_tab_load_start", jSONObject);
    }

    public static void LJII(String tabName, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        int i2 = 0;
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null && (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.novel") || iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.novel"))) {
            i = 1;
        } else {
            i = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_init", i);
        jSONObject.put("plugin_name", "novel_plugin");
        jSONObject.put("container_type", "bullet");
        if (z) {
            i2 = 1;
        }
        jSONObject.put("is_cold_start", i2);
        jSONObject.put("current_tab", tabName);
        LJIIIIZZ("dylite_homepage_tab_plugin_init_status", jSONObject);
    }

    public static void LJI(long j, String errorMessage, boolean z, String tabName, boolean z2) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        JSONObject jSONObject = new JSONObject();
        int i2 = 1;
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("is_success", i);
        jSONObject.put("container_type", "bullet");
        jSONObject.put("duration", j);
        jSONObject.put("error_msg", errorMessage);
        if (!z2) {
            i2 = 0;
        }
        jSONObject.put("is_cold_start", i2);
        jSONObject.put("current_tab", tabName);
        LJIIIIZZ("dylite_homepage_tab_plugin_process", jSONObject);
    }

    public static void LJ(boolean z, String status, String str, String url, String tabName, long j, boolean z2, int i) throws JSONException {
        int i2;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", status);
        jSONObject.put("preload", z2);
        jSONObject.put("container_type", "bullet");
        jSONObject.put("duration", j);
        jSONObject.put("error_msg", str);
        jSONObject.put("url", url);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        jSONObject.put("is_reload", i2);
        jSONObject.put("reload_count", i);
        jSONObject.put("current_tab", tabName);
        LJIIIIZZ("dylite_homepage_tab_load_uri_process", jSONObject);
    }
}
