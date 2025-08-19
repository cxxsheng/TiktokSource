package com.tt.miniapphost.monitor;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AppBrandMonitor {
    public static void flush() {
        BdpAppMonitor.flush();
    }

    public static void flushReport() {
        BdpAppMonitor.flushReport();
    }

    public static void initMiniProcessDeviceId() {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapphost.monitor.AppBrandMonitor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpAppMonitor.setDeviceId(BdpAppInfoUtil.getInstance().getDeviceId(""));
            }
        });
    }

    public static JSONObject setTmaLogExtr(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject jSONObject) {
        return EcoCoreEvent.LIZ(bdpAppContext, schemaInfo, metaInfo, jSONObject);
    }

    public static void log(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, JSONObject jSONObject) {
        if (schemaInfo == null && bdpAppContext != null) {
            schemaInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo == null && bdpAppContext != null) {
            metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppMonitor.log(schemaInfo, metaInfo, str, setTmaLogExtr(bdpAppContext, schemaInfo, metaInfo, jSONObject));
    }

    public static void reportErrorMetric(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectLIZ = EcoCoreEvent.LIZ(bdpAppContext, schemaInfo, metaInfo, null);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("err_name", str);
            jSONObject2.put("err_msg", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.mon.app34", "rermet3", "java/lang/Exception", ProfileManager.VERSION);
        }
        BdpAppMonitor.event(schemaInfo, null, "mp_special_error", jSONObject, jSONObjectLIZ, jSONObject2);
    }

    public static void reportPreloadCase(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("tma_event", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.mon.app34", "rprecas1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        statusRate(bdpAppContext, schemaInfo, metaInfo, "mp_preload_case", i, jSONObject);
    }

    public static void duration(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (schemaInfo == null && bdpAppContext != null) {
            schemaInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo == null && bdpAppContext != null) {
            metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppMonitor.duration(schemaInfo, metaInfo, str, jSONObject, setTmaLogExtr(bdpAppContext, schemaInfo, metaInfo, jSONObject2));
    }

    public static void statusRate(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, int i, JSONObject jSONObject) {
        if (schemaInfo == null && bdpAppContext != null) {
            schemaInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo == null && bdpAppContext != null) {
            metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppMonitor.statusRate(schemaInfo, metaInfo, str, i, setTmaLogExtr(bdpAppContext, schemaInfo, metaInfo, jSONObject));
    }

    public static void reportError(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("err_msg", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("extra_info", str3);
            statusRate(bdpAppContext, schemaInfo, metaInfo, "mp_special_error", 9400, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.mon.app34", "rer", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void event(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        MetaInfo metaInfo2 = metaInfo;
        SchemaInfo schemeInfo = schemaInfo;
        if (schemeInfo == null && bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo2 == null && bdpAppContext != null) {
            metaInfo2 = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppMonitor.event(schemeInfo, metaInfo2, str, jSONObject, jSONObject2, setTmaLogExtr(bdpAppContext, schemeInfo, metaInfo2, jSONObject3));
    }

    public static void statusAndDuration(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        MetaInfo metaInfo2 = metaInfo;
        SchemaInfo schemeInfo = schemaInfo;
        if (schemeInfo == null && bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo2 == null && bdpAppContext != null) {
            metaInfo2 = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppMonitor.statusAndDuration(schemeInfo, metaInfo2, str, i, jSONObject, setTmaLogExtr(bdpAppContext, schemeInfo, metaInfo2, jSONObject2));
    }
}
