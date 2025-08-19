package com.ss.android.ugc.aweme.miniapp.ad;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class MiniAppAdRouteOutCertUtils {
    public static final MiniAppAdRouteOutCertUtils LIZ = new MiniAppAdRouteOutCertUtils();

    public static void LIZIZ() {
        if (AdRouteOutCertExp.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("41027586", new HashMap(), null);
        }
    }

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        if (!AdRouteOutCertExp.LIZ() || jSONObject == null || str == null) {
            return;
        }
        switch (str.hashCode()) {
            case 317063772:
                if (!str.equals("open_url_app")) {
                    return;
                }
                break;
            case 633785270:
                if (!str.equals("deeplink_failed")) {
                    return;
                }
                break;
            case 1364425027:
                if (!str.equals("open_url_appback")) {
                    return;
                }
                break;
            case 1686894506:
                if (!str.equals("deeplink_success")) {
                    return;
                }
                break;
            default:
                return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("ticket", "69289730");
            jSONObject.put("ad_extra_data", jSONObjectOptJSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.min157", "tratictadexd", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
