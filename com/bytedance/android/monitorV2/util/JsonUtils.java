package com.bytedance.android.monitorV2.util;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class JsonUtils {
    public static List<String> jsonArrToList(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null && jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.JsonUtils", "jarr1tli", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return new ArrayList();
        }
    }

    public static JSONObject safeToJsonOb(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return new JSONObject();
            }
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "safeToJsonOb", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
            return new JSONObject();
        }
    }

    public static Map<String, Object> safeToMap(JSONObject jSONObject) {
        try {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.opt(next));
            }
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.JsonUtils", "safeToMap", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return new HashMap();
        }
    }

    public static int safeOptInt(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.optInt(str, 0);
    }

    public static JSONArray safeOptJsonArray(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new JSONArray();
        }
        return jSONObject.optJSONArray(str);
    }

    public static JSONObject safeOptJsonObj(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject.optJSONObject(str);
    }

    public static long safeOptLong(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0L;
        }
        return jSONObject.optLong(str, 0L);
    }

    public static Object safeOptObj(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new Object();
        }
        return jSONObject.opt(str);
    }

    public static String safeOptStr(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return "";
        }
        return jSONObject.optString(str, "");
    }

    public static boolean safeCompare(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            if (jSONObject2 == null) {
                return true;
            }
            return false;
        }
        if (jSONObject2 != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        return false;
    }

    public static Object safeOptObjForArray(JSONArray jSONArray, int i) {
        try {
            return jSONArray.opt(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "safeOptObjForArray", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
            return new Object();
        }
    }

    public static void deepCopy(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    safePut(jSONObject, next, safeOptObj(jSONObject2, next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "deecop", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionUtil.handleException(e);
            }
        }
    }

    public static JSONObject merge(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.JsonUtils", "mer", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
        if (jSONObject == null) {
            return merge(new JSONObject(), jSONObject2);
        }
        if (jSONObject2 == null) {
            return jSONObject;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject2.opt(next);
            if (objOpt instanceof JSONObject) {
                safePut(jSONObject, next, merge(jSONObject.optJSONObject(next), jSONObject2.optJSONObject(next)));
            } else {
                safePut(jSONObject, next, objOpt);
            }
        }
        return jSONObject;
    }

    public static boolean safeOptBool(JSONObject jSONObject, String str, Boolean bool) {
        if (jSONObject == null) {
            return bool.booleanValue();
        }
        return jSONObject.optBoolean(str, bool.booleanValue());
    }

    public static void putIfNotBlank(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "putIfNotBlank", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
        }
    }

    public static void putIfNotNull(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "putIfNotNull", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionUtil.handleException(e);
            }
        }
    }

    public static boolean safeCompareStr(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (jSONObject == null) {
            if (jSONObject2 == null) {
                return true;
            }
            return false;
        }
        if (jSONObject2 != null) {
            return safeOptStr(jSONObject, str).equals(safeOptStr(jSONObject2, str));
        }
        return false;
    }

    public static String safeOptStr(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return str2;
        }
        try {
            return jSONObject.optString(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.JsonUtils", "safeOptStr", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return str2;
        }
    }

    public static void safePut(JSONObject jSONObject, String str, long j) throws JSONException {
        try {
            jSONObject.put(str, j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
        }
    }

    public static boolean safeCompareArgs(JSONObject jSONObject, JSONObject jSONObject2, String... strArr) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject == null || jSONObject2 == null) {
            return false;
        }
        for (String str : strArr) {
            if (!safeOptStr(jSONObject, str).equals(safeOptStr(jSONObject2, str))) {
                return false;
            }
        }
        return true;
    }

    public static void safePut(JSONObject jSONObject, String str, Object obj) throws JSONException {
        try {
            jSONObject.put(str, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
        }
    }

    public static void safePut(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
        }
    }

    public static void safePut(JSONObject jSONObject, String str, int i) throws JSONException {
        try {
            jSONObject.put(str, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.JsonUtils", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
        }
    }
}
