package com.bytedance.vmsdk.monitor;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.log.VLog;
import com.bytedance.vmsdk.settings.SettingsManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class VmSdkMonitor {
    public static String TAG = "VmSdkMonitor";
    public static Context mContext;
    public static VmSdkMonitorInfo mInfo;
    public static boolean mOversea;
    public static volatile SDKMonitor mSdkMonitor;
    public static boolean settingsInit;

    public static boolean isMonitorNull() {
        if (mSdkMonitor == null) {
            return true;
        }
        return false;
    }

    public static void flushBuffer() {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.flushBuffer();
        }
    }

    public static void flushReport() {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.flushReport();
        }
    }

    public static int getSettingsFlag() {
        if (!settingsInit) {
            SettingsManager.inst().initSettings(mContext);
        }
        return SettingsManager.inst().getSettingsFlag();
    }

    public static synchronized void commonInit() {
        if (mSdkMonitor != null) {
            return;
        }
        VLog.init();
        SDKMonitorUtils.setConfigUrl("8398", MonitorUrl.configUrls);
        SDKMonitorUtils.setDefaultReportUrl("8398", MonitorUrl.reportUrls);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", mInfo.getDeviceId());
            jSONObject.put("channel", mInfo.getChannel());
            jSONObject.put("host_aid", mInfo.getHostAid());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, mInfo.getAppVersion());
            jSONObject.put("update_version_code", mInfo.getUpdateVersionCode());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.mon.VmSdkMonitor", "commonInit", "org/json/JSONException", ProfileManager.VERSION);
            Logger.e(TAG, e.getMessage());
        }
        SDKMonitorUtils.initMonitor(mContext, "8398", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: com.bytedance.vmsdk.monitor.VmSdkMonitor.1
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public String getSessionId() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public Map<String, String> getCommonParams() {
                if (VmSdkMonitor.mOversea) {
                    HashMap map = new HashMap();
                    map.put("oversea", ProfileManager.VERSION);
                    return map;
                }
                return null;
            }
        });
        mSdkMonitor = SDKMonitorUtils.getInstance("8398");
        if (mSdkMonitor == null) {
            Logger.i(TAG, "VmSdkMonitor is null");
        }
    }

    public static boolean getSettings(String str) {
        if (!settingsInit) {
            SettingsManager.inst().initSettings(mContext);
        }
        return SettingsManager.inst().getSettingsFromCache(str);
    }

    public static class Logger {
        public static void d(String str, Object... objArr) {
        }

        public static void e(String str, Object... objArr) {
        }

        public static void i(String str, Object... objArr) {
        }

        public static void v(String str, Object... objArr) {
        }

        public static void w(String str, Object... objArr) {
        }

        public static String createLogMsg(Object... objArr) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                sb.append(" ");
                if (obj != null) {
                    sb.append(obj);
                } else {
                    sb.append("null");
                }
            }
            return sb.toString();
        }
    }

    public static synchronized void init(Context context, VmSdkMonitorInfo vmSdkMonitorInfo) {
        init(context, vmSdkMonitorInfo, false);
    }

    public static void monitorCommonLog(String str, JSONObject jSONObject) {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.monitorCommonLog(str, jSONObject);
        }
        Logger.i(TAG, str, jSONObject);
    }

    public static synchronized void fastInit(Context context, VmSdkMonitorInfo vmSdkMonitorInfo, boolean z) {
        mContext = context;
        mInfo = vmSdkMonitorInfo;
        mOversea = z;
    }

    public static synchronized void init(Context context, VmSdkMonitorInfo vmSdkMonitorInfo, boolean z) {
        fastInit(context, vmSdkMonitorInfo, z);
        commonInit();
    }

    public static void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.monitorDuration(str, jSONObject, jSONObject2);
        }
        Logger.i(TAG, str, jSONObject, jSONObject2);
    }

    public static void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.monitorStatusRate(str, i, jSONObject);
        }
        Logger.i(TAG, str, Integer.valueOf(i), jSONObject);
    }

    public static void monitorEvent(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("biz_name", str2);
            jSONObject.put(str3, str4);
            monitorEvent(str, jSONObject, (JSONObject) null, (JSONObject) null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.mon.VmSdkMonitor", "moe", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
        Logger.i(TAG, str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
        }
        Logger.i(TAG, str, Integer.valueOf(i), jSONObject, jSONObject2);
    }

    public static void monitorApiError(Long l, Long l2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.monitorApiError(l.longValue(), l2.longValue(), str, str2, str3, i, jSONObject);
        }
        Logger.i(TAG, l, l2, str, str2, str3, Integer.valueOf(i), jSONObject);
    }

    public static void monitorSLA(Long l, Long l2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        if (mSdkMonitor == null) {
            commonInit();
        }
        if (mSdkMonitor != null) {
            mSdkMonitor.monitorSLA(l.longValue(), l2.longValue(), str, str2, str3, i, jSONObject);
        }
        Logger.i(TAG, l, l2, str, str2, str3, Integer.valueOf(i), jSONObject);
    }
}
