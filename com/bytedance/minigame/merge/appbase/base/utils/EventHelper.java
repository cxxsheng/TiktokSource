package com.bytedance.minigame.merge.appbase.base.utils;

import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpMediaType;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class EventHelper {
    public static String generateMapString(Map<String, String> map) throws JSONException {
        if (map != null) {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                try {
                    jSONObject.put(str, map.get(str));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.EventHelper", "generateMapString", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.e("EventHelper", "generateJsonObjectResponseData", e);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return null;
    }

    public static boolean isStringResponse(BdpResponse bdpResponse) {
        BdpMediaType mediaType;
        String lowerCase;
        if (bdpResponse == null || (mediaType = bdpResponse.getMediaType()) == null) {
            return false;
        }
        String lowerCase2 = "";
        if (mediaType.type() == null) {
            lowerCase = "";
        } else {
            lowerCase = mediaType.type().toLowerCase();
        }
        if (mediaType.subtype() != null) {
            lowerCase2 = mediaType.subtype().toLowerCase();
        }
        if (!lowerCase.contains("text") && !lowerCase2.contains("json") && !lowerCase2.contains("xml")) {
            return false;
        }
        return true;
    }

    public static void reportSessionLaunch(final SchemaInfo schemaInfo, final int i, final String str) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.base.utils.EventHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
                BdpAppEvent.Builder builder = BdpAppEvent.builder("sdk_session_launch", schemaInfo, null);
                builder.kv("sdk_aid", Integer.valueOf(i));
                builder.kv("sdk_version", str);
                builder.kv(Constants.EXTRA_KEY_APP_VERSION, hostInfo.getVersionName());
                builder.kv("update_version_code", hostInfo.getUpdateVersionCode());
                builder.kv("os_version", hostInfo.getOsVersion());
                builder.build().flush();
            }
        });
    }

    public static void mpSdkRequestResult(Context context, String str, Map<String, String> map, BdpResponse bdpResponse, long j, JSONObject jSONObject) {
        int i;
        BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_sdk_request_result", null, null);
        try {
            builder.kv("url", str);
            builder.kv("duration", Long.valueOf(j));
            if (NetUtil.isNetworkAvailable(context)) {
                i = 1;
            } else {
                i = 0;
            }
            builder.kv("is_net_availbale", Integer.valueOf(i));
            builder.kv("net_type", NetUtil.getNetType(context));
            builder.kv("request_headers", generateMapString(map));
            if (bdpResponse != null) {
                builder.kv("net_code", Integer.valueOf(bdpResponse.getCode()));
                builder.kv("net_message", bdpResponse.getMessage());
                String stringBody = "NOT STR";
                if (isStringResponse(bdpResponse) && (stringBody = bdpResponse.getStringBody()) != null && stringBody.length() > 3000) {
                    stringBody = stringBody.substring(0, 3000);
                }
                builder.kv("data", stringBody);
                builder.kv("err_stack", Log.getStackTraceString(bdpResponse.getThrowable()));
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        builder.kv(next, jSONObject.get(next));
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ut.EventHelper", "mpSdkRequestResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        builder.build().flush();
    }
}
