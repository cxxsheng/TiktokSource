package com.bytedance.apm6.consumer.slardar.header;

import X.C1267400iyd;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class HeaderUtils {
    public static long sHeaderKey = -1;

    public static long getTimeByHeaderId(long j) {
        if (j < 0) {
            return 0L;
        }
        return j >> 16;
    }

    public static long getUniqueHeaderId() {
        if (sHeaderKey == -1) {
            sHeaderKey = (ApmContext.getStartId() << 16) | Process.myPid();
        }
        return sHeaderKey;
    }

    public static HeaderInfo deserialize(byte[] bArr) {
        try {
            HeaderInfo headerInfo = new HeaderInfo();
            JSONObject jSONObject = new JSONObject(new String(bArr));
            headerInfo.setVersionCode(C1267400iyd.LJI("version_code", jSONObject));
            headerInfo.setVersionName(C1267400iyd.LJI("version_name", jSONObject));
            headerInfo.setManifestVersionCode(C1267400iyd.LJI("manifest_version_code", jSONObject));
            headerInfo.setUpdateVersionCode(C1267400iyd.LJI("update_version_code", jSONObject));
            headerInfo.setAppVersion(C1267400iyd.LJI(Constants.EXTRA_KEY_APP_VERSION, jSONObject));
            headerInfo.setOs(C1267400iyd.LJI("os", jSONObject));
            headerInfo.setDevicePlatform(C1267400iyd.LJI("device_platform", jSONObject));
            headerInfo.setOsVersion(C1267400iyd.LJI("os_version", jSONObject));
            headerInfo.setApiVersion(C1267400iyd.LJ("os_api", jSONObject));
            headerInfo.setDeviceModel(C1267400iyd.LJI("device_model", jSONObject));
            headerInfo.setDeviceBrand(C1267400iyd.LJI("device_brand", jSONObject));
            headerInfo.setDeviceManufacturer(C1267400iyd.LJI("device_manufacturer", jSONObject));
            headerInfo.setProcessName(C1267400iyd.LJI("process_name", jSONObject));
            headerInfo.setSid(C1267400iyd.LJFF("sid", jSONObject));
            headerInfo.setRomVersion(C1267400iyd.LJI("rom_version", jSONObject));
            headerInfo.setPackageName(C1267400iyd.LJI("package", jSONObject));
            headerInfo.setMonitorVersion(C1267400iyd.LJI("monitor_version", jSONObject));
            headerInfo.setChannel(C1267400iyd.LJI("channel", jSONObject));
            headerInfo.setAid(C1267400iyd.LJ("aid", jSONObject));
            headerInfo.setDeviceId(C1267400iyd.LJI("device_id", jSONObject));
            headerInfo.setPhoneStartTime(C1267400iyd.LJFF("phone_startup_time", jSONObject));
            headerInfo.setReleaseBuild(C1267400iyd.LJI("release_build", jSONObject));
            headerInfo.setUid(C1267400iyd.LJFF("uid", jSONObject));
            headerInfo.setVerifyInfo(C1267400iyd.LJI("verify_info", jSONObject));
            headerInfo.setCurrentUpdateVersionCode(C1267400iyd.LJI("current_update_version_code", jSONObject));
            if (jSONObject.has("config_time")) {
                headerInfo.setConfigTime(C1267400iyd.LJ("config_time", jSONObject));
            }
            try {
                headerInfo.setFilters(new JSONObject((String) jSONObject.remove("filters")));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.he.HeaderUtils", "des2", "java/lang/Exception", ProfileManager.VERSION);
            }
            headerInfo.setStableExtra(jSONObject);
            return headerInfo;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm6.con37.slardar.he.HeaderUtils", "des2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject serialize(HeaderInfo headerInfo) throws JSONException {
        if (headerInfo == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (headerInfo.getStableExtra() != null) {
                jSONObject = C1267400iyd.LIZ(jSONObject, headerInfo.getStableExtra());
            }
            if (headerInfo.getDynamicExtra() != null) {
                jSONObject = C1267400iyd.LIZ(jSONObject, headerInfo.getDynamicExtra());
            }
            jSONObject.put("version_code", headerInfo.getVersionCode());
            jSONObject.put("version_name", headerInfo.getVersionName());
            jSONObject.put("manifest_version_code", headerInfo.getManifestVersionCode());
            jSONObject.put("update_version_code", headerInfo.getUpdateVersionCode());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, headerInfo.getAppVersion());
            jSONObject.put("os", headerInfo.getOs());
            jSONObject.put("device_platform", headerInfo.getDevicePlatform());
            jSONObject.put("os_version", headerInfo.getOsVersion());
            jSONObject.put("os_api", headerInfo.getApiVersion());
            jSONObject.put("device_model", headerInfo.getDeviceModel());
            jSONObject.put("device_brand", headerInfo.getDeviceBrand());
            jSONObject.put("device_manufacturer", headerInfo.getDeviceManufacturer());
            jSONObject.put("process_name", headerInfo.getProcessName());
            jSONObject.put("sid", headerInfo.getSid());
            jSONObject.put("rom_version", headerInfo.getRomVersion());
            jSONObject.put("package", headerInfo.getPackageName());
            jSONObject.put("monitor_version", headerInfo.getMonitorVersion());
            jSONObject.put("channel", headerInfo.getChannel());
            jSONObject.put("aid", headerInfo.getAid());
            if (!TextUtils.isEmpty(headerInfo.getDeviceId())) {
                jSONObject.put("device_id", headerInfo.getDeviceId());
            }
            jSONObject.put("uid", headerInfo.getUid());
            jSONObject.put("phone_startup_time", headerInfo.getPhoneStartTime());
            jSONObject.put("release_build", headerInfo.getReleaseBuild());
            if (headerInfo.getConfigTime() != -1) {
                jSONObject.put("config_time", String.valueOf(headerInfo.getConfigTime()));
            }
            if (!TextUtils.isEmpty(headerInfo.getVerifyInfo())) {
                jSONObject.put("verify_info", headerInfo.getVerifyInfo());
            }
            jSONObject.put("current_update_version_code", headerInfo.getCurrentUpdateVersionCode());
            if (headerInfo.getNtpTime() != -1) {
                jSONObject.put("ntp_time", headerInfo.getNtpTime());
            }
            if (headerInfo.getNtpOffset() != -1) {
                jSONObject.put("ntp_offset", headerInfo.getNtpOffset());
            }
            if (headerInfo.getFilters() != null) {
                jSONObject.put("filters", headerInfo.getFilters());
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.he.HeaderUtils", "ser6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
