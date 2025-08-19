package com.bytedance.bdp.appbase.base.monitor;

import android.app.Application;
import android.os.DeadObjectException;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpExceptionMonitor {
    public static void reportCustomException(AppInfo appInfo, String str, Throwable th) {
        reportCustomException(appInfo, str, th, null, null, null);
    }

    public static void reportCustomException(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, Throwable th) {
        reportCustomException(schemaInfo, metaInfo, str, th, null, null, null);
    }

    public static void reportCustomException(IAppInfo iAppInfo, String str, Throwable th, JSONObject jSONObject, JSONObject jSONObject2, BdpAppEvent.EventSender eventSender) {
        if (iAppInfo != null) {
            reportCustomException(iAppInfo.getSchemeInfo(), iAppInfo.getMetaInfo(), str, th, jSONObject, jSONObject2, eventSender);
        } else {
            reportCustomException(null, null, str, th, jSONObject, jSONObject2, eventSender);
        }
    }

    public static void reportExceptionEvent(AppInfo appInfo, String str, String str2, String str3, String str4, JSONObject jSONObject, BdpAppEvent.EventSender eventSender) {
        SchemaInfo schemeInfo;
        MetaInfo metaInfo;
        if (appInfo != null) {
            schemeInfo = appInfo.getSchemeInfo();
            metaInfo = appInfo.getMetaInfo();
        } else {
            schemeInfo = null;
            metaInfo = null;
        }
        reportExceptionEvent(schemeInfo, metaInfo, str, str2, str3, str4, jSONObject, eventSender);
    }

    public static void reportCustomException(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, Throwable th, JSONObject jSONObject, JSONObject jSONObject2, BdpAppEvent.EventSender eventSender) {
        reportCustomException(schemaInfo, metaInfo, str, null, null, th, jSONObject, jSONObject2, eventSender);
    }

    public static void reportExceptionEvent(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, String str2, String str3, String str4, JSONObject jSONObject, BdpAppEvent.EventSender eventSender) {
        BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_exception_catch_event", schemaInfo, metaInfo);
        builder.kv("crash_type", str);
        builder.kv("exc_place", str2);
        builder.kv("exc_filename", str3);
        builder.kv("exc_methodname", str4);
        builder.addKVJsonObject(jSONObject);
        builder.flush(eventSender);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void reportIPCCustomException(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, String str2, String str3, Throwable th, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = jSONObject2;
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        try {
            jSONObject3.put("is_ipc_exception", th instanceof DeadObjectException);
            Application application = BdpBaseApp.getApplication();
            jSONObject3.put("is_mainprocess_alive", ProcessUtil.checkProcessExist(application, application.getPackageName()));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.mon.bdp62", "ripccusexc", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("BdpExceptionMonitor", "reportIPCCustomException", e);
        }
        reportCustomException(schemaInfo, metaInfo, str, str2, str3, th, jSONObject, jSONObject3, null);
    }

    public static void reportCustomException(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, String str2, String str3, Throwable th, JSONObject jSONObject, JSONObject jSONObject2, BdpAppEvent.EventSender eventSender) {
        StackTraceElement stackTraceElement;
        String methodName = str3;
        String fileName = str2;
        JSONObject jSONObject3 = jSONObject;
        JSONObject jSONObject4 = new JSONObject();
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        try {
            jSONObject4.put("exc_place", str);
            if (TextUtils.isEmpty(fileName) || TextUtils.isEmpty(methodName)) {
                Throwable cause = th;
                while (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                if (cause.getStackTrace().length > 0 && (stackTraceElement = cause.getStackTrace()[0]) != null) {
                    fileName = stackTraceElement.getFileName();
                    methodName = stackTraceElement.getMethodName();
                }
            }
            jSONObject4.put("exc_filename", fileName);
            jSONObject4.put("exc_methodname", methodName);
            jSONObject3.put("exc_msg", Log.getStackTraceString(th));
            BdpAppMonitor.event(schemaInfo, metaInfo, "mp_exception_catch", jSONObject4, null, jSONObject3);
            reportExceptionEvent(schemaInfo, metaInfo, "ensure", str, fileName, methodName, jSONObject2, eventSender);
            Map<String, String> map = (Map) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), Map.class);
            map.put("bdp_version", BdpAppInfoUtil.getInstance().getBdpSDKVersion());
            BdpEnsureService bdpEnsureService = (BdpEnsureService) BdpManager.getInst().getService(BdpEnsureService.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpExceptionMonitor_");
            sb.append(str);
            bdpEnsureService.ensureNotReachHere(th, StringBuilderCache.release(sb), map);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.app.ba.mon.bdp62", "rcusexc", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("BdpExceptionMonitor", "reportException", th2);
        }
    }
}
