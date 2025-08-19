package com.tt.miniapp.navigate2;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class Nav2Util {
    public static JSONObject getReferer(SchemaInfo schemaInfo) {
        JSONObject jSONObjectBuildReferer = buildReferer(schemaInfo);
        if (jSONObjectBuildReferer.has("__origin_wg_or_app")) {
            jSONObjectBuildReferer.remove("__origin_wg_or_app");
        }
        return jSONObjectBuildReferer;
    }

    public static JSONObject buildReferer(SchemaInfo schemaInfo) {
        MiniAppSchemaParseHelper.INSTANCE.getClass();
        JSONObject jSONObjectLIZ = MiniAppSchemaParseHelper.LIZ(schemaInfo);
        if (jSONObjectLIZ == null) {
            return new JSONObject();
        }
        return jSONObjectLIZ;
    }

    public static JSONObject getReferer(IAppInfo iAppInfo) {
        return getReferer(iAppInfo.getSchemeInfo());
    }

    public static boolean isOriginWhiteGame(AppInfo appInfo) {
        if (appInfo == null) {
            return false;
        }
        return buildReferer(appInfo.getSchemeInfo()).optBoolean("__origin_wg_or_app", false);
    }

    public static void setReferExtraData(AppInfo appInfo, JSONObject jSONObject) throws JSONException {
        if (appInfo.getSchemeInfo().getRefererInfo() == null) {
            return;
        }
        try {
            appInfo.getSchemeInfo().getRefererInfo().put("extraData", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.nav8.nav9", "seref4exd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
