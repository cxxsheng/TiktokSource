package com.bytedance.crash.entity;

import X.C0I80;
import X.C1264610iu8;
import X.C1265410ivQ;
import X.C1265480ivX;
import X.C1265590ivi;
import X.C1265600ivj;
import X.C1266670ixS;
import X.C435020Guv;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.dumper.LocaleInfo;
import com.bytedance.crash.general.HardwareInfo;
import com.bytedance.crash.general.RomInfo;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.RuntimeLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class Header {
    public static int sIs64Bit = -1;
    public long mJiffy = -1;
    public final JSONObject mJson = new JSONObject();

    public static void addOtherHeader(Header header) {
    }

    public static void addRuntimeHeader(Header header) {
    }

    public static void packRom(JSONObject jSONObject) throws JSONException {
        com_bytedance_crash_entity_Header_com_ss_android_ugc_aweme_lancet_RuntimeLancet_packRom(jSONObject);
    }

    public JSONObject getHeaderJson() {
        return this.mJson;
    }

    public long getJiffy() {
        return this.mJiffy;
    }

    public JSONObject getJson() {
        return this.mJson;
    }

    public int getAid() {
        return this.mJson.optInt("aid");
    }

    public CrashType getCrashType() {
        return CrashType.getType(this.mJson.optString("crash_type"));
    }

    public String getDeviceId() {
        return this.mJson.optString("device_id");
    }

    public long getLastUpdateTime() {
        return this.mJson.optLong("last_update_time");
    }

    public static boolean is64BitDevice() {
        if (sIs64Bit == -1) {
            sIs64Bit = C435020Guv.LIZ().contains("64") ? 1 : 0;
        }
        if (sIs64Bit == 1) {
            return true;
        }
        return false;
    }

    private void setHardwareInfo() throws JSONException {
        JSONObject jSONObject = this.mJson;
        C1265590ivi c1265590iviLIZ = C1265590ivi.LIZ();
        if (c1265590iviLIZ != null) {
            if (c1265590iviLIZ.LJ == null) {
                synchronized (c1265590iviLIZ) {
                    if (c1265590iviLIZ.LJ == null) {
                        c1265590iviLIZ.LJ = HardwareInfo.get(c1265590iviLIZ.LIZIZ, c1265590iviLIZ.LIZ);
                    }
                }
            }
            c1265590iviLIZ.LJ.putTo(jSONObject);
        }
        this.mJiffy = C1265590ivi.LIZJ();
    }

    private void setRomInfo() {
        JSONObject jSONObject = this.mJson;
        C1265590ivi c1265590iviLIZ = C1265590ivi.LIZ();
        if (c1265590iviLIZ != null) {
            if (c1265590iviLIZ.LIZLLL == null) {
                synchronized (c1265590iviLIZ) {
                    if (c1265590iviLIZ.LIZLLL == null) {
                        c1265590iviLIZ.LIZLLL = RomInfo.get(c1265590iviLIZ.LIZ);
                    }
                }
            }
            c1265590iviLIZ.LIZLLL.putTo(jSONObject);
        }
    }

    public JSONObject expandHeader(Map<String, Object> map) {
        return this.mJson;
    }

    public static Header createHeader(Context context) {
        return new Header();
    }

    private void setAppInfo(long j) {
        C1265590ivi.LJFF(j, this.mJson);
    }

    private void setLocale(File file) {
        LocaleInfo.putTo(this.mJson, file);
    }

    private void setCrashType(CrashType crashType) throws JSONException {
        C1265410ivQ.LJIIIZ(getJson(), "crash_type", crashType.getName());
    }

    private void setCommonParams(File file) throws IOException {
        if (file != null) {
            JSONObject jSONObject = this.mJson;
            String strLJFF = C1265480ivX.LJFF(new File(file, "common_params.json"));
            if (strLJFF != null) {
                try {
                    C1265410ivQ.LIZLLL(jSONObject, new JSONObject(strLJFF));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.dumper.CommonParamInfo", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public void setDeviceId(String str) throws JSONException {
        try {
            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
            if (appMonitor != null) {
                this.mJson.put("device_id", appMonitor.getDeviceId("0"));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ent1.Header", "setDeviceId", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setUserId(long j) throws JSONException {
        try {
            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
            if (appMonitor != null) {
                this.mJson.put("user_id", appMonitor.getUserId());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ent1.Header", "setUserId", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void com_bytedance_crash_entity_Header__packRom$___twin___(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        C1265590ivi c1265590iviLIZ = C1265590ivi.LIZ();
        if (c1265590iviLIZ != null) {
            if (c1265590iviLIZ.LIZLLL == null) {
                synchronized (c1265590iviLIZ) {
                    if (c1265590iviLIZ.LIZLLL == null) {
                        c1265590iviLIZ.LIZLLL = RomInfo.get(c1265590iviLIZ.LIZ);
                    }
                }
            }
            c1265590iviLIZ.LIZLLL.putTo(jSONObject2);
        }
        try {
            jSONObject.put("rom", jSONObject2.optString("rom"));
            jSONObject.put("rom_version", jSONObject2.optString("rom_version"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ent1.Header", "com_bytedance_crash_entity_Header__packRom$___twin___", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void com_bytedance_crash_entity_Header_com_ss_android_ugc_aweme_lancet_RuntimeLancet_packRom(JSONObject jSONObject) throws JSONException {
        if (!C0I80.LIZ) {
            com_bytedance_crash_entity_Header__packRom$___twin___(jSONObject);
            if (TextUtils.isEmpty(RuntimeLancet.romCache) || TextUtils.isEmpty(RuntimeLancet.romVersionCache)) {
                RuntimeLancet.romCache = jSONObject.optString("rom");
                RuntimeLancet.romVersionCache = jSONObject.optString("rom_version");
                return;
            }
            return;
        }
        try {
            if (!TextUtils.isEmpty(RuntimeLancet.romCache) && !TextUtils.isEmpty(RuntimeLancet.romVersionCache)) {
                jSONObject.put("rom", RuntimeLancet.romCache);
                jSONObject.put("rom_version", RuntimeLancet.romVersionCache);
            } else {
                com_bytedance_crash_entity_Header__packRom$___twin___(jSONObject);
                RuntimeLancet.romCache = jSONObject.optString("rom");
                RuntimeLancet.romVersionCache = jSONObject.optString("rom_version");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ent1.Header", "com_bytedance_crash_entity_Header_com_ss_android_ugc_aweme_lancet_RuntimeLancet_packRom", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void setInitParams(EventMonitor eventMonitor, CrashType crashType) throws JSONException {
        int i;
        C1265410ivQ.LJIIIZ(this.mJson, "device_id", eventMonitor.getDeviceId("0"));
        C1265410ivQ.LJIIIZ(this.mJson, "user_id", Long.valueOf(eventMonitor.getUserId()));
        C1265410ivQ.LJIIIZ(this.mJson, "channel", eventMonitor.getChannel());
        C1265410ivQ.LJIIIZ(this.mJson, "mp_params", eventMonitor.getMPParams());
        try {
            i = Integer.parseInt(eventMonitor.getAppId());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ent1.Header", "setInitParams", "java/lang/Throwable", ProfileManager.VERSION);
            i = 4444;
        }
        C1265410ivQ.LJIIIZ(this.mJson, "aid", Integer.valueOf(i));
        C1266670ixS version = eventMonitor.getVersion();
        String str = version.LIZLLL;
        if (str != null) {
            C1265410ivQ.LJIIIZ(this.mJson, Constants.EXTRA_KEY_APP_VERSION, str);
        }
        long j = version.LIZ;
        if (j != 0) {
            C1265410ivQ.LJIIIZ(this.mJson, "version_code", Long.valueOf(j));
        }
        long j2 = version.LIZIZ;
        if (j2 != 0) {
            C1265410ivQ.LJIIIZ(this.mJson, "update_version_code", Long.valueOf(j2));
        }
        long j3 = version.LIZJ;
        if (j3 != 0) {
            C1265410ivQ.LJIIIZ(this.mJson, "manifest_version_code", Long.valueOf(j3));
        }
        Map<String, Object> commParams = eventMonitor.getCommParams();
        if (commParams != null) {
            for (String str2 : commParams.keySet()) {
                if (commParams.get(str2) != null) {
                    C1265410ivQ.LJIIIZ(this.mJson, str2, commParams.get(str2));
                }
            }
        }
    }

    private void setUniqueKey(CrashType crashType, int i, long j) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android_");
        sb.append(getDeviceId());
        sb.append("_");
        sb.append(j);
        sb.append("_");
        sb.append(i);
        sb.append("_");
        sb.append(crashType.getName());
        C1265410ivQ.LJIIIZ(getJson(), "unique_key", StringBuilderCache.release(sb));
    }

    private void setCommonHeader(long j, CrashType crashType, int i, File file) throws JSONException {
        setRomInfo();
        setHardwareInfo();
        setCrashType(crashType);
        setUniqueKey(crashType, i, j);
        setLocale(file);
    }

    public static Header createEventHeader(EventMonitor eventMonitor, long j, CrashType crashType, int i) throws JSONException {
        Header header = new Header();
        header.setAppInfo(j);
        header.setInitParams(eventMonitor, crashType);
        header.setCommonHeader(j, crashType, i, null);
        return header;
    }

    public static Header createHeaderWithoutCommon(C1265600ivj c1265600ivj, long j, CrashType crashType, int i) {
        int i2;
        Header header = new Header();
        header.setAppInfo(j);
        JSONObject jSONObject = header.mJson;
        if (!jSONObject.has("device_id")) {
            C1265410ivQ.LJIIIZ(jSONObject, "device_id", c1265600ivj.getDeviceId("0"));
        }
        if (!jSONObject.has("channel")) {
            C1265410ivQ.LJIIIZ(jSONObject, "channel", c1265600ivj.LIZ(j));
        }
        try {
            i2 = Integer.parseInt(c1265600ivj.getAppId());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ent1.Header", "createHeaderWithoutCommon", "java/lang/Throwable", ProfileManager.VERSION);
            i2 = 4444;
        }
        C1265410ivQ.LJIIIZ(jSONObject, "aid", Integer.valueOf(i2));
        C1266670ixS c1266670ixSLIZIZ = c1265600ivj.LIZIZ(j);
        String str = c1266670ixSLIZIZ.LIZLLL;
        if (str != null) {
            C1265410ivQ.LJIIIZ(jSONObject, Constants.EXTRA_KEY_APP_VERSION, str);
        }
        long j2 = c1266670ixSLIZIZ.LIZ;
        if (j2 != 0) {
            C1265410ivQ.LJIIIZ(jSONObject, "version_code", Long.valueOf(j2));
        }
        long j3 = c1266670ixSLIZIZ.LIZIZ;
        if (j3 != 0) {
            C1265410ivQ.LJIIIZ(jSONObject, "update_version_code", Long.valueOf(j3));
        }
        long j4 = c1266670ixSLIZIZ.LIZJ;
        if (j4 != 0) {
            C1265410ivQ.LJIIIZ(jSONObject, "manifest_version_code", Long.valueOf(j4));
        }
        header.setCommonHeader(j, crashType, i, null);
        return header;
    }

    private void setInitParams(C1265600ivj c1265600ivj, long j, long j2, File file) throws JSONException, IOException {
        int i;
        boolean z;
        String str;
        C1266670ixS c1266670ixSLIZJ;
        String str2;
        JSONObject jSONObject = this.mJson;
        String strLJ = c1265600ivj.LIZ.LJ(j2);
        if (TextUtils.isEmpty(strLJ)) {
            strLJ = "0";
        }
        C1265410ivQ.LJIIIZ(jSONObject, "device_id", strLJ);
        C1265410ivQ.LJIIIZ(this.mJson, "user_id", Long.valueOf(c1265600ivj.LIZ.LJI(j2)));
        C1265410ivQ.LJIIIZ(this.mJson, "channel", c1265600ivj.LIZ(j2));
        C1265410ivQ.LJIIIZ(this.mJson, "mp_params", c1265600ivj.getMPParams());
        try {
            i = Integer.parseInt(c1265600ivj.LIZ.LIZIZ(j2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ent1.Header", "setInitParams", "java/lang/Throwable", ProfileManager.VERSION);
            i = 4444;
        }
        C1265410ivQ.LJIIIZ(this.mJson, "aid", Integer.valueOf(i));
        JSONObject jSONObject2 = this.mJson;
        String strLJFF = C1265480ivX.LJFF(new File(file, "version.json"));
        if (strLJFF != null) {
            try {
                C1265410ivQ.LIZLLL(jSONObject2, new JSONObject(strLJFF));
                C1264610iu8.LIZ();
                z = true;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.dumper.AppVersion", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            z = false;
        }
        if (z) {
            try {
                JSONObject jSONObject3 = this.mJson;
                C1265410ivQ.LJIIIZ(jSONObject3, "init_version_name", jSONObject3.opt("version_name"));
                JSONObject jSONObject4 = this.mJson;
                C1265410ivQ.LJIIIZ(jSONObject4, "init_update_version_code", jSONObject4.opt("update_version_code"));
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.cr.ent1.Header", "setInitParams", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C1265410ivQ.LJIIIZ(this.mJson, "version_type", "crash_dump");
            return;
        }
        long lastUpdateTime = getLastUpdateTime();
        if (lastUpdateTime > 0 && j > lastUpdateTime && (c1266670ixSLIZJ = c1265600ivj.LIZJ(lastUpdateTime)) != null && c1266670ixSLIZJ.LIZ != 0 && (str2 = c1266670ixSLIZJ.LIZLLL) != null) {
            C1265410ivQ.LJIIIZ(this.mJson, Constants.EXTRA_KEY_APP_VERSION, str2);
            C1265410ivQ.LJIIIZ(this.mJson, "update_version_code", Long.valueOf(c1266670ixSLIZJ.LIZIZ));
            C1265410ivQ.LJIIIZ(this.mJson, "version_code", Long.valueOf(c1266670ixSLIZJ.LIZ));
            C1265410ivQ.LJIIIZ(this.mJson, "manifest_version_code", Long.valueOf(c1266670ixSLIZJ.LIZJ));
            C1265410ivQ.LJIIIZ(this.mJson, "version_type", "last_update_time");
            return;
        }
        C1266670ixS c1266670ixSLIZIZ = c1265600ivj.LIZIZ(j2);
        if (c1266670ixSLIZIZ != null && c1266670ixSLIZIZ.LIZ != 0 && (str = c1266670ixSLIZIZ.LIZLLL) != null) {
            C1265410ivQ.LJIIIZ(this.mJson, Constants.EXTRA_KEY_APP_VERSION, str);
            C1265410ivQ.LJIIIZ(this.mJson, "update_version_code", Long.valueOf(c1266670ixSLIZIZ.LIZIZ));
            C1265410ivQ.LJIIIZ(this.mJson, "version_code", Long.valueOf(c1266670ixSLIZIZ.LIZ));
            C1265410ivQ.LJIIIZ(this.mJson, "manifest_version_code", Long.valueOf(c1266670ixSLIZIZ.LIZJ));
            C1265410ivQ.LJIIIZ(this.mJson, "version_type", "crash_time");
            return;
        }
        C1265410ivQ.LJIIIZ(this.mJson, "version_type", "app_info");
    }

    public static Header createCrashHeader(C1265600ivj c1265600ivj, long j, long j2, CrashType crashType, int i, File file) throws JSONException, IOException {
        Header header = new Header();
        header.setAppInfo(j);
        header.setInitParams(c1265600ivj, j, j2, file);
        header.setCommonParams(file);
        header.setCommonHeader(j2, crashType, i, file);
        return header;
    }
}
