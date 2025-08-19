package com.bytedance.bdp.appbase.base.utils;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class EventHelper {
    public static void reportMpClickMpShow(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("entrance_form", "in_mp");
            jSONObject.put("enter_from_merge", "in_mp");
            jSONObject.put("enter_position", "in_mp");
            jSONObject.put("_param_for_special", "micro_app");
            jSONObject.put("mp_id", str);
            BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_show", null, null);
            builder.addKVJsonObject(jSONObject);
            builder.build().flush();
            BdpAppEvent.Builder builder2 = BdpAppEvent.builder("mp_click", null, null);
            builder2.addKVJsonObject(jSONObject);
            builder2.build().flush();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.ut.EventHelper", "reportMpClickMpShow", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report in_mp error: ");
            sb.append(e);
            BdpLogger.e("EventHelper", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void reportSessionLaunch(final SchemaInfo schemaInfo, final int i, final String str) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.0IsS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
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
}
