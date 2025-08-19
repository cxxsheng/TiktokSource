package com.bytedance.apm.util;

import X.C1267400iyd;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ApmNetMonitorOptAB;
import com.ss.android.ugc.aweme.lancet.APMMonitorOpt;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ParseUtils {
    public static List parseMapList(JSONObject jSONObject, String str) {
        return com_bytedance_apm_util_ParseUtils_com_ss_android_ugc_aweme_lancet_APMMonitorOpt_parseMapList(jSONObject, str);
    }

    public static List parseMapPatterns(JSONObject jSONObject, String str) {
        return com_bytedance_apm_util_ParseUtils_com_ss_android_ugc_aweme_lancet_APMMonitorOpt_parseMapPatterns(jSONObject, str);
    }

    public static JSONObject getJsonObject(JSONObject jSONObject, String str) {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    public static List<String> parseListFromStr(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString(str, "");
        if (TextUtils.isEmpty(strOptString)) {
            return Collections.EMPTY_LIST;
        }
        return Arrays.asList(strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
    }

    public static List<String> com_bytedance_apm_util_ParseUtils__parseMapList$___twin___(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (C1267400iyd.LIZJ(jSONObjectOptJSONObject)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optInt(next) == 1) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ParseUtils", "com_bytedance_apm_util_ParseUtils__parseMapList$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static List<Pattern> com_bytedance_apm_util_ParseUtils__parseMapPatterns$___twin___(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (C1267400iyd.LIZJ(jSONObjectOptJSONObject)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optInt(next) == 1) {
                    arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(next));
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ParseUtils", "com_bytedance_apm_util_ParseUtils__parseMapPatterns$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean isHostEquals(String str, List<String> list) {
        if (!com.bytedance.apm6.util.ListUtils.LIZIZ(list) && !TextUtils.isEmpty(str)) {
            try {
                String host = Uri.parse(str).getHost();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (host.equalsIgnoreCase(it.next())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.uti.ParseUtils", "isHostEquals", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static List<String> parseList(JSONObject jSONObject, String str) {
        boolean z;
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                if (!TextUtils.isEmpty(string)) {
                    arrayList.add(string);
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ParseUtils", "parseList", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static List<Pattern> parsePatterns(JSONObject jSONObject, String str) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(string));
                    }
                }
                return arrayList;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ParseUtils", "parsePatterns", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static List com_bytedance_apm_util_ParseUtils_com_ss_android_ugc_aweme_lancet_APMMonitorOpt_parseMapList(JSONObject jSONObject, String str) {
        if (TextUtils.equals("api_allow_list", str) && ApmNetMonitorOptAB.LIZ()) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (C1267400iyd.LIZJ(jSONObjectOptJSONObject)) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectOptJSONObject.optInt(next) == 1 && !APMMonitorOpt.hasWildcardChar(next)) {
                        arrayList.add(next);
                    }
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.ParseUtils", "com_bytedance_apm_util_ParseUtils_com_ss_android_ugc_aweme_lancet_APMMonitorOpt_parseMapList", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return com_bytedance_apm_util_ParseUtils__parseMapList$___twin___(jSONObject, str);
    }

    public static List com_bytedance_apm_util_ParseUtils_com_ss_android_ugc_aweme_lancet_APMMonitorOpt_parseMapPatterns(JSONObject jSONObject, String str) {
        if (TextUtils.equals("api_allow_list", str) && ApmNetMonitorOptAB.LIZ()) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (C1267400iyd.LIZJ(jSONObjectOptJSONObject)) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectOptJSONObject.optInt(next) == 1 && APMMonitorOpt.hasWildcardChar(next)) {
                        String strTrim = next.trim();
                        if (!strTrim.startsWith("^/") && (!strTrim.startsWith("^") || strTrim.startsWith("^http"))) {
                            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strTrim));
                        }
                    }
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.ParseUtils", "com_bytedance_apm_util_ParseUtils_com_ss_android_ugc_aweme_lancet_APMMonitorOpt_parseMapPatterns", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return com_bytedance_apm_util_ParseUtils__parseMapPatterns$___twin___(jSONObject, str);
    }

    public static boolean isMatch(String str, List<String> list, List<Pattern> list2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!com.bytedance.apm6.util.ListUtils.LIZIZ(list)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        try {
            String path = new URI(str).getPath();
            if (!com.bytedance.apm6.util.ListUtils.LIZIZ(list2)) {
                Iterator<Pattern> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (it2.next().matcher(path).matches()) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.ParseUtils", "ismat", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
