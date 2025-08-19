package com.bytedance.bdp.appbase.base.monitor;

import X.C492390JCo;
import X.C492400JCp;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitorService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpAppMonitor {
    public static volatile BdpMonitor LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static volatile LinkedList<C492400JCp> LIZLLL = new LinkedList<>();
    public static String LJ;

    public enum MonitorType {
        StatusDuration,
        StatusRate,
        Duration,
        CommonLog,
        Event
    }

    public static void LIZ() {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.0JCs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppMonitor.init();
            }
        });
    }

    public static boolean LIZIZ() {
        if (LIZ != null && LIZLLL == null) {
            return true;
        }
        return false;
    }

    public static void flush() {
        if (LIZ != null) {
            LIZ.flushBuffer();
        }
    }

    public static void flushReport() {
        if (LIZ != null) {
            LIZ.flushReport();
        }
    }

    public static synchronized void reportCacheItems() {
        Iterator<C492400JCp> it = LIZLLL.iterator();
        while (it.hasNext()) {
            C492400JCp next = it.next();
            int i = C492390JCo.LIZ[next.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                BdpLogger.e("BdpAppMonitor", "unknown report type");
                            } else {
                                LIZ.monitorEvent(next.LIZIZ, next.LJI, next.LJII, next.LJ);
                            }
                        } else {
                            LIZ.monitorCommonLog(next.LJFF, next.LJ);
                        }
                    } else {
                        LIZ.monitorDuration(next.LIZIZ, next.LIZLLL, next.LJ);
                    }
                } else {
                    LIZ.monitorStatusRate(next.LIZIZ, next.LIZJ, next.LJ);
                }
            } else {
                LIZ.monitorStatusAndDuration(next.LIZIZ, next.LIZJ, next.LIZLLL, next.LJ);
            }
        }
        LIZLLL.clear();
        LIZLLL = null;
    }

    public static synchronized void init() {
        if (LIZIZ()) {
            return;
        }
        BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
        Application application = BdpBaseApp.getApplication();
        if (bdpInfoService == null) {
            BdpLogger.logOrToast("BdpAppMonitor", "BdpInfoService is null ");
            return;
        }
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId("");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Device id is empty: ");
        sb.append(TextUtils.isEmpty(deviceId));
        BdpLogger.d("BdpAppMonitor", StringBuilderCache.release(sb));
        if (TextUtils.equals(deviceId, "null") || TextUtils.isEmpty(deviceId) || TextUtils.equals(deviceId, "0")) {
            deviceId = LJ;
        }
        if (TextUtils.isEmpty(deviceId)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", deviceId);
            jSONObject.put("channel", bdpInfoService.getHostInfo().getChannel());
            jSONObject.put("host_aid", bdpInfoService.getHostInfo().getAppId());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, bdpInfoService.getHostInfo().getVersionName());
            jSONObject.put("update_version_code", bdpInfoService.getHostInfo().getVersionCode());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.mon.bdp33", "in", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("BdpAppMonitor", e.getMessage());
        }
        LIZIZ = bdpInfoService.getHostInfo().getAppId();
        LIZJ = bdpInfoService.getHostInfo().getUpdateVersionCode();
        LIZ = ((BdpMonitorService) BdpManager.getInst().getService(BdpMonitorService.class)).createMonitor(application, "2033", jSONObject, Arrays.asList(MonitorConfigUrl.INSTANCE.getReportUrls()));
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.0JCt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppMonitor.reportCacheItems();
            }
        });
    }

    public static void setDeviceId(String str) {
        LJ = str;
        LIZ();
    }

    public static void log(AppInfo appInfo, String str, JSONObject jSONObject) {
        if (appInfo != null) {
            log(appInfo.getSchemeInfo(), appInfo.getMetaInfo(), str, jSONObject);
        } else {
            log(null, null, str, jSONObject);
        }
    }

    public static JSONObject LIZLLL(SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
            jSONObject2.put("aid", LIZIZ);
            jSONObject2.put("huv", LIZJ);
            String pluginVersion = bdpInfoService.getHostInfo().getPluginVersion();
            if (!TextUtils.isEmpty(pluginVersion)) {
                jSONObject2.put("plugin_ver", pluginVersion);
            }
            BdpAppEventHelper.combineCommonParamsToJson(schemaInfo, metaInfo, jSONObject);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.mon.bdp33", "sebdplext10", "java/lang/Exception", ProfileManager.VERSION);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("BdpAppMonitor", e.getMessage());
            }
            return jSONObject2;
        }
    }

    public static void duration(AppInfo appInfo, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (appInfo != null) {
            duration(appInfo.getSchemeInfo(), appInfo.getMetaInfo(), str, jSONObject, jSONObject2);
        } else {
            duration(null, null, str, jSONObject, jSONObject2);
        }
    }

    public static void statusRate(IAppInfo iAppInfo, String str, int i, JSONObject jSONObject) {
        if (iAppInfo != null) {
            statusRate(iAppInfo.getSchemeInfo(), iAppInfo.getMetaInfo(), str, i, jSONObject);
        } else {
            statusRate(null, null, str, i, jSONObject);
        }
    }

    public static void reportError(IAppInfo iAppInfo, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("err_msg", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("extra_info", str3);
            statusRate(iAppInfo, "mp_special_error", 9400, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.mon.bdp33", "rer", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void log(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, JSONObject jSONObject) {
        if (LIZIZ()) {
            LIZ.monitorCommonLog(str, LIZLLL(schemaInfo, metaInfo, jSONObject));
        } else {
            LIZ();
            if (LIZIZ()) {
                LIZ.monitorCommonLog(str, LIZLLL(schemaInfo, metaInfo, jSONObject));
            } else {
                LIZJ(MonitorType.CommonLog, null, 0, null, jSONObject, str, null, null);
            }
        }
        if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpAppMonitor", str, jSONObject);
        }
    }

    public static void event(AppInfo appInfo, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (appInfo != null) {
            event(appInfo.getSchemeInfo(), appInfo.getMetaInfo(), str, jSONObject, jSONObject2, jSONObject3);
        } else {
            event(null, null, str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void statusAndDuration(IAppInfo iAppInfo, String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        if (iAppInfo != null) {
            statusAndDuration(iAppInfo.getSchemeInfo(), iAppInfo.getMetaInfo(), str, i, jSONObject, jSONObject2);
        } else {
            statusAndDuration(null, null, str, i, jSONObject, jSONObject2);
        }
    }

    public static void duration(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (LIZIZ()) {
            LIZ.monitorDuration(str, jSONObject, LIZLLL(schemaInfo, metaInfo, jSONObject2));
        } else {
            LIZ();
            if (LIZIZ()) {
                LIZ.monitorDuration(str, jSONObject, LIZLLL(schemaInfo, metaInfo, jSONObject2));
            } else {
                LIZJ(MonitorType.Duration, str, 0, jSONObject, LIZLLL(schemaInfo, metaInfo, jSONObject2), null, null, null);
            }
        }
        if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpAppMonitor", str, jSONObject, jSONObject2);
        }
    }

    public static void statusRate(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, int i, JSONObject jSONObject) {
        if (LIZIZ()) {
            LIZ.monitorStatusRate(str, i, LIZLLL(schemaInfo, metaInfo, jSONObject));
        } else {
            LIZ();
            if (LIZIZ()) {
                LIZ.monitorStatusRate(str, i, LIZLLL(schemaInfo, metaInfo, jSONObject));
            } else {
                LIZJ(MonitorType.StatusRate, str, i, null, LIZLLL(schemaInfo, metaInfo, jSONObject), null, null, null);
            }
        }
        if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpAppMonitor", str, Integer.valueOf(i), jSONObject);
        }
    }

    public static void event(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (LIZIZ()) {
            LIZ.monitorEvent(str, jSONObject, jSONObject2, LIZLLL(schemaInfo, metaInfo, jSONObject3));
        } else {
            LIZ();
            if (LIZIZ()) {
                LIZ.monitorEvent(str, jSONObject, jSONObject2, LIZLLL(schemaInfo, metaInfo, jSONObject3));
            } else {
                LIZJ(MonitorType.Event, str, 0, null, LIZLLL(schemaInfo, metaInfo, jSONObject3), null, jSONObject, jSONObject2);
            }
        }
        if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpAppMonitor", str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void statusAndDuration(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        if (LIZIZ()) {
            LIZ.monitorStatusAndDuration(str, i, jSONObject, LIZLLL(schemaInfo, metaInfo, jSONObject2));
        } else {
            LIZ();
            if (LIZIZ()) {
                LIZ.monitorStatusAndDuration(str, i, jSONObject, LIZLLL(schemaInfo, metaInfo, jSONObject2));
            } else {
                LIZJ(MonitorType.StatusDuration, str, i, jSONObject, LIZLLL(schemaInfo, metaInfo, jSONObject2), null, null, null);
            }
        }
        if (DebugUtil.debug() && DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpAppMonitor", str, Integer.valueOf(i), jSONObject, jSONObject2);
        }
    }

    public static void LIZJ(final MonitorType monitorType, final String str, final int i, final JSONObject jSONObject, final JSONObject jSONObject2, final String str2, final JSONObject jSONObject3, final JSONObject jSONObject4) {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.0JCr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppMonitor.queueCacheItem(monitorType, str, i, jSONObject, jSONObject2, str2, jSONObject3, jSONObject4);
            }
        });
    }

    public static synchronized void queueCacheItem(MonitorType monitorType, String str, int i, JSONObject jSONObject, JSONObject jSONObject2, String str2, JSONObject jSONObject3, JSONObject jSONObject4) {
        if (LIZLLL != null) {
            LIZLLL.add(new C492400JCp(monitorType, str, i, jSONObject, jSONObject2, str2, jSONObject3, jSONObject4));
        } else {
            BdpLogger.e("BdpAppMonitor", "queueCacheItem error");
        }
    }
}
