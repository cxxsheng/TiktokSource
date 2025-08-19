package com.ss.android.ugc.aweme.miniapp_api.services;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.settings.PreloadMiniAppJSBOpt;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class MiniAppPreloadUtils {
    public static Map<String, String> createExtraParamsByPreloadDegrade(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = new HashMap(1);
        map.put("preload_degrade_reason", str);
        return map;
    }

    public static String getSchemaFromParams(JSONObject jSONObject) {
        if (jSONObject.has("schema")) {
            return jSONObject.optString("schema");
        }
        if (jSONObject.has("mini_app_url")) {
            return jSONObject.optString("mini_app_url");
        }
        if (jSONObject.has("miniapp_schema")) {
            return jSONObject.optString("miniapp_schema");
        }
        return null;
    }

    public static boolean preloadMiniAppForJsb(JSONObject jSONObject) {
        String schemaFromParams = getSchemaFromParams(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMiniAppForJsb: ");
        sb.append(jSONObject);
        BdpLogger.i("MiniAppPreloadUtils", StringBuilderCache.release(sb));
        if (schemaFromParams == null) {
            return false;
        }
        preloadSchema(jSONObject, schemaFromParams);
        return true;
    }

    public static void preloadSchema(final JSONObject jSONObject, final String str) {
        if (PreloadMiniAppJSBOpt.opt()) {
            BdpPool.executeQuickly(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_api.services.a
                @Override // java.lang.Runnable
                public final void run() {
                    MiniAppPreloadUtils.doPreloadSchema(jSONObject, str);
                }
            });
        } else {
            doPreloadSchema(jSONObject, str);
        }
    }

    public static void doPreloadSchema(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString("degrade_reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadSchema degradeReason=");
        sb.append(strOptString);
        BdpLogger.i("MiniAppPreloadUtils", StringBuilderCache.release(sb));
        MiniAppServiceProxy.inst().getService().preloadMiniApp(str, createExtraParamsByPreloadDegrade(strOptString));
    }
}
