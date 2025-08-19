package com.ss.android.ugc.aweme.miniapp.ad;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class MiniAppAdOpenUtils {
    public static final String LIZ;

    public interface DeepLinkLogFunction {
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId());
        sb.append("://mini_app");
        LIZ = StringBuilderCache.release(sb);
    }

    public static String LIZ(Context context, String str) {
        if ((context instanceof Activity) && !TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                if (TextUtils.isEmpty(uri.getQueryParameter("launch_mode"))) {
                    str = uri.buildUpon().appendQueryParameter("launch_mode", "standard").build().toString();
                    return str;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.min27", "apsta17laumod1", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("MiniAppAdOpenUtils", e);
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
    
        if (r12.get() == false) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r18, com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo r19, java.lang.Boolean r20) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdOpenUtils.LIZJ(android.content.Context, com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo, java.lang.Boolean):void");
    }

    public static void LIZIZ(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
        IMonitorDepend monitorDepend;
        JSONObject jSONObject2;
        if (context != null && (monitorDepend = MiniAppService.inst().getMonitorDepend()) != null) {
            JSONObject jSONObject3 = null;
            String networkAccessType = null;
            if (jSONObject != null) {
                jSONObject2 = jSONObject;
            } else {
                try {
                    jSONObject2 = new JSONObject();
                } catch (JSONException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.min27", "pucomext1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    MiniAppAdRouteOutCertUtils.LIZ.getClass();
                    MiniAppAdRouteOutCertUtils.LIZ(str, jSONObject);
                    monitorDepend.mobClick(context, "umeng", str3, str, j, 0L, jSONObject3);
                }
            }
            try {
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject2.put("log_extra", str2);
                }
                jSONObject2.put("is_ad_event", ProfileManager.VERSION);
                INetWorkDepend netWorkDepend = MiniAppService.inst().getNetWorkDepend();
                if (netWorkDepend != null) {
                    networkAccessType = netWorkDepend.getNetworkAccessType(context);
                }
                if (!TextUtils.isEmpty(networkAccessType)) {
                    jSONObject2.put("nt", networkAccessType);
                }
                jSONObject3 = jSONObject2;
            } catch (JSONException e2) {
                e = e2;
                jSONObject3 = jSONObject2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.min27", "pucomext1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                MiniAppAdRouteOutCertUtils.LIZ.getClass();
                MiniAppAdRouteOutCertUtils.LIZ(str, jSONObject);
                monitorDepend.mobClick(context, "umeng", str3, str, j, 0L, jSONObject3);
            }
            MiniAppAdRouteOutCertUtils.LIZ.getClass();
            MiniAppAdRouteOutCertUtils.LIZ(str, jSONObject);
            monitorDepend.mobClick(context, "umeng", str3, str, j, 0L, jSONObject3);
        }
    }
}
