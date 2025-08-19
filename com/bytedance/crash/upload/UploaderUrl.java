package com.bytedance.crash.upload;

import O.O;
import X.C1263980it7;
import X.C1265410ivQ;
import X.C1265590ivi;
import X.C1288110jW2;
import X.C284240AyJ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.general.RomInfo;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class UploaderUrl {
    public static String getUrlByCrashType(CrashType crashType) {
        if (crashType == CrashType.NATIVE) {
            return NetConfig.getNativeCrashUploadUrl();
        }
        if (crashType != CrashType.ANR && crashType != CrashType.JAVA && crashType != CrashType.DART) {
            if (crashType == CrashType.LAUNCH) {
                return NetConfig.getLaunchCrashUploadUrl();
            }
            if (crashType == CrashType.ASAN) {
                return NetConfig.getAsanReportUploadUrl();
            }
            if (crashType == CrashType.COREDUMP) {
                return NetConfig.getCoreDumpUrl();
            }
            if (crashType == CrashType.NATIVE_CUSTOMIZE) {
                return NetConfig.getExceptionZipUploadUrl();
            }
            return NetConfig.getJavaCrashUploadUrl();
        }
        return NetConfig.getJavaCrashUploadUrl();
    }

    public static String getUrlByCrashTypeAndHeader(CrashType crashType, JSONObject jSONObject) {
        String urlByCrashType = getUrlByCrashType(crashType);
        if (!C1265410ivQ.LJII(jSONObject)) {
            return appendUrlParamsByHeader(urlByCrashType, jSONObject);
        }
        return urlByCrashType;
    }

    public static String urlAppendParam(String str, String str2) {
        try {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                if (!str.endsWith("?")) {
                    str = str.concat("?");
                }
            } else if (!str.endsWith("&")) {
                str = str.concat("&");
            }
            new StringBuilder();
            return O.C(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.UploaderUrl", "urlAppendParam", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    public static String appendParamsToURL(String str, Map map) {
        if (!TextUtils.isDigitsOnly(str) && map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder(str);
            if (!str.contains("?")) {
                sb.append("?");
            }
            try {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        if (!sb.toString().endsWith("?")) {
                            sb.append("&");
                        }
                        sb.append(URLEncoder.encode(entry.getKey().toString(), "UTF-8"));
                        sb.append("=");
                        sb.append(URLEncoder.encode(entry.getValue().toString(), "UTF-8"));
                    }
                }
                return sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.up.UploaderUrl", "appendParamsToURL", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return str;
    }

    public static String appendUrlParamsByMonitor(String str, EventMonitor eventMonitor) {
        HashMap map = new HashMap();
        map.put("aid", eventMonitor.getAppId());
        map.put("version_code", String.valueOf(eventMonitor.getVersionCode()));
        map.put("update_version_code", String.valueOf(eventMonitor.getUpdateVersionCode()));
        map.put(Constants.EXTRA_KEY_APP_VERSION, String.valueOf(eventMonitor.getVersionName()));
        if (!TextUtils.isEmpty(eventMonitor.getChannel())) {
            map.put("channel", eventMonitor.getChannel());
        }
        map.put("device_id", eventMonitor.getDeviceId("0"));
        return appendUrlParamsByHeader(str, new JSONObject(map));
    }

    public static Map<String, String> getSubMapKeyValuePair(Map<String, Object> map, String... strArr) {
        String strValueOf;
        HashMap map2 = new HashMap();
        if (strArr != null && strArr.length != 0 && strArr.length % 2 == 0) {
            for (int i = 0; i < strArr.length; i += 2) {
                String str = strArr[i];
                Object obj = map.get(str);
                if (obj != null) {
                    strValueOf = String.valueOf(obj);
                } else {
                    strValueOf = strArr[i + 1];
                }
                map2.put(str, strValueOf);
            }
            return map2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("err keyValuePair:");
        sb.append(Arrays.toString(strArr));
        C1263980it7.LIZLLL(new IllegalArgumentException(StringBuilderCache.release(sb)));
        return map2;
    }

    public static String appendUrlParamsByHeader(String str, JSONObject jSONObject) {
        String strLIZIZ;
        HashMap map = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.opt(next));
            }
        }
        String[] strArr = new String[14];
        strArr[0] = "aid";
        strArr[1] = "4444";
        strArr[2] = "os";
        strArr[3] = "Android";
        strArr[4] = "update_version_code";
        strArr[5] = "000000";
        strArr[6] = "channel";
        strArr[7] = "unknown";
        strArr[8] = Constants.EXTRA_KEY_APP_VERSION;
        strArr[9] = "0.0.0";
        strArr[10] = "sdk_version";
        strArr[11] = C284240AyJ.LIZ;
        strArr[12] = "device_id";
        C1265590ivi c1265590iviLIZ = C1265590ivi.LIZ();
        if (c1265590iviLIZ != null) {
            if (c1265590iviLIZ.LIZLLL == null) {
                synchronized (c1265590iviLIZ) {
                    if (c1265590iviLIZ.LIZLLL == null) {
                        c1265590iviLIZ.LIZLLL = RomInfo.get(c1265590iviLIZ.LIZ);
                    }
                }
            }
            strLIZIZ = c1265590iviLIZ.LIZLLL.getRandomDeviceId();
        } else {
            strLIZIZ = C1288110jW2.LIZIZ();
        }
        strArr[13] = strLIZIZ;
        return appendParamsToURL(str, getSubMapKeyValuePair(map, strArr));
    }

    public static String appendParamToURL(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str3 != null) {
            StringBuilder sb = new StringBuilder(str);
            if (!str.contains("?")) {
                sb.append("?");
            }
            try {
                if (!sb.toString().endsWith("?")) {
                    sb.append("&");
                }
                sb.append(URLEncoder.encode(str2, "UTF-8"));
                sb.append("=");
                sb.append(URLEncoder.encode(str3, "UTF-8"));
                return sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.up.UploaderUrl", "appendParamToURL", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return str;
    }

    public static String appendAlogUrlParams(String str, String str2, String str3, String str4, long j) {
        return appendParamToURL(appendParamToURL(appendParamToURL(appendParamToURL(appendParamToURL(appendParamToURL(appendParamToURL(str, "aid", str2), "device_id", str3), "os", "Android"), "update_version_code", String.valueOf(j)), "channel", "unknown"), Constants.EXTRA_KEY_APP_VERSION, str4), "sdk_version", C284240AyJ.LIZ);
    }

    public static String appendAlogUrlParams(String str, int i, String str2, String str3, long j) {
        return appendParamToURL(appendParamToURL(appendParamToURL(appendParamToURL(appendParamToURL(appendParamToURL(appendParamToURL(str, "aid", String.valueOf(i)), "device_id", str2), "os", "Android"), "update_version_code", String.valueOf(j)), "channel", "unknown"), Constants.EXTRA_KEY_APP_VERSION, str3), "sdk_version", C284240AyJ.LIZ);
    }
}
