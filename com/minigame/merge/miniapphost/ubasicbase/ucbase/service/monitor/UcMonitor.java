package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor;

import X.C492380JCn;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UcMonitor {
    public static volatile BdpMonitor LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;

    public enum MonitorType {
        StatusDuration,
        StatusRate,
        Duration,
        CommonLog,
        Event
    }

    public static boolean LJ() {
        boolean z;
        if (LIZ == null) {
            return false;
        }
        synchronized (C492380JCn.class) {
            if (C492380JCn.LIZ == null) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z) {
            return false;
        }
        return true;
    }

    public static synchronized void LIZLLL(String str) {
        if (LJ()) {
            return;
        }
        IMglHostAppService iMglHostAppService = (IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class);
        JSONObject jSONObject = new JSONObject();
        if (iMglHostAppService == null) {
            BdpLogger.logOrToast("UcMonitor", "BdpInfoService is null ");
            return;
        }
        try {
            jSONObject.put("device_id", iMglHostAppService.getHostInfo().getDeviceId(str));
            jSONObject.put("channel", iMglHostAppService.getHostInfo().getChannel());
            jSONObject.put("host_aid", iMglHostAppService.getHostInfo().getAppId());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, "16.0.2.1");
            jSONObject.put("update_version_code", 16000201);
            jSONObject.put("host_ver", iMglHostAppService.getHostInfo().getVersionName());
            jSONObject.put("bdp_ver", BdpManager.getInst().getSDKInfo().getBdpSDKVersion());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.mon.ucm", "in", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("UcMonitor", e.getMessage());
        }
        LIZIZ = iMglHostAppService.getHostInfo().getAppId();
        LIZJ = iMglHostAppService.getHostInfo().getUpdateVersionCode();
        LIZLLL = iMglHostAppService.getHostInfo().getPluginVersion();
        LIZ = ((BdpMonitorService) BdpManager.getInst().getService(BdpMonitorService.class)).createMonitor(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), "8765", jSONObject, Arrays.asList("https://mon.snssdk.com/monitor/appmonitor/v2/settings", "https://monsetting.toutiao.com/monitor/appmonitor/v2/settings"));
        C492380JCn.LIZIZ(LIZ);
    }

    public static JSONObject LJII(IAppInfo iAppInfo, JSONObject jSONObject) {
        return LJIIIIZZ(iAppInfo.getSchemeInfo(), iAppInfo.getMetaInfo(), jSONObject);
    }

    public static void LJFF(IAppInfo iAppInfo, String str, JSONObject jSONObject) {
        if (LJ()) {
            LIZ.monitorCommonLog(str, LJII(iAppInfo, jSONObject));
            return;
        }
        LIZLLL(iAppInfo.getAppId());
        synchronized (BdpAppMonitor.class) {
            if (LJ()) {
                LIZ.monitorCommonLog(str, LJII(iAppInfo, jSONObject));
            } else {
                C492380JCn.LIZ(MonitorType.CommonLog, null, 0, null, jSONObject, str, null, null);
            }
        }
    }

    public static JSONObject LJIIIIZZ(SchemaInfo schemaInfo, MetaInfo metaInfo, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("aid", LIZIZ);
            jSONObject2.put("huv", LIZJ);
            if (!TextUtils.isEmpty(LIZLLL)) {
                jSONObject2.put("plugin_ver", LIZLLL);
            }
            BdpAppEventHelper.combineCommonParamsToJson(schemaInfo, metaInfo, jSONObject);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.mon.ucm", "sebdplext10", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.d("UcMonitor", e.getMessage());
            return jSONObject2;
        }
    }

    public static void LIZ(IAppInfo iAppInfo, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (LJ()) {
            LIZ.monitorDuration(str, jSONObject, LJII(iAppInfo, jSONObject2));
            return;
        }
        LIZLLL(iAppInfo.getAppId());
        synchronized (BdpAppMonitor.class) {
            if (LJ()) {
                LIZ.monitorDuration(str, jSONObject, LJII(iAppInfo, jSONObject2));
            } else {
                C492380JCn.LIZ(MonitorType.Duration, str, 0, jSONObject, LJII(iAppInfo, jSONObject2), null, null, null);
            }
        }
    }

    public static void LIZIZ(IAppInfo iAppInfo, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        SchemaInfo schemeInfo;
        MetaInfo metaInfo = null;
        if (iAppInfo != null) {
            schemeInfo = iAppInfo.getSchemeInfo();
            metaInfo = iAppInfo.getMetaInfo();
        } else {
            schemeInfo = null;
        }
        LIZJ(schemeInfo, metaInfo, str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void LJI(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("err_msg", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("extra_info", str3);
            LJIIJ(schemaInfo, miniAppMetaInfo, "mp_special_error", 9400, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.mon.ucm", "rer", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.d("UcMonitor", e);
        }
    }

    public static void LJIIIZ(IAppInfo iAppInfo, String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        String str2;
        SchemaInfo schemeInfo = iAppInfo.getSchemeInfo();
        MetaInfo metaInfo = iAppInfo.getMetaInfo();
        if (LJ()) {
            LIZ.monitorStatusAndDuration(str, i, jSONObject, LJIIIIZZ(schemeInfo, metaInfo, jSONObject2));
            return;
        }
        if (metaInfo != null) {
            str2 = metaInfo.appId;
        } else {
            str2 = "";
        }
        LIZLLL(str2);
        synchronized (BdpAppMonitor.class) {
            if (LJ()) {
                LIZ.monitorStatusAndDuration(str, i, jSONObject, LJIIIIZZ(schemeInfo, metaInfo, jSONObject2));
            } else {
                C492380JCn.LIZ(MonitorType.StatusDuration, str, i, jSONObject, LJIIIIZZ(schemeInfo, metaInfo, jSONObject2), null, null, null);
            }
        }
    }

    public static void LJIIJ(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, int i, JSONObject jSONObject) {
        if (LJ()) {
            LIZ.monitorStatusRate(str, i, LJIIIIZZ(schemaInfo, metaInfo, jSONObject));
            return;
        }
        String str2 = "";
        if (metaInfo != null) {
            str2 = metaInfo.appId;
        }
        LIZLLL(str2);
        synchronized (BdpAppMonitor.class) {
            if (LJ()) {
                LIZ.monitorStatusRate(str, i, LJIIIIZZ(schemaInfo, metaInfo, jSONObject));
            } else {
                C492380JCn.LIZ(MonitorType.StatusRate, str, i, null, LJIIIIZZ(schemaInfo, metaInfo, jSONObject), null, null, null);
            }
        }
    }

    public static void LIZJ(SchemaInfo schemaInfo, MetaInfo metaInfo, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String str2;
        if (LJ()) {
            LIZ.monitorEvent(str, jSONObject, jSONObject2, LJIIIIZZ(schemaInfo, metaInfo, jSONObject3));
            return;
        }
        if (metaInfo != null) {
            str2 = metaInfo.appId;
        } else {
            str2 = "";
        }
        LIZLLL(str2);
        synchronized (BdpAppMonitor.class) {
            if (LJ()) {
                LIZ.monitorEvent(str, jSONObject, jSONObject2, LJIIIIZZ(schemaInfo, metaInfo, jSONObject3));
            } else {
                C492380JCn.LIZ(MonitorType.Event, str, 0, null, LJIIIIZZ(schemaInfo, metaInfo, jSONObject3), null, jSONObject, jSONObject2);
            }
        }
    }
}
