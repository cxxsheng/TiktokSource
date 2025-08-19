package com.huawei.hms.push.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.support.log.HMSLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class JsonUtil {
    public static JSONArray getIntJsonArray(int[] iArr) {
        JSONArray jSONArray = new JSONArray();
        if (iArr != null && iArr.length != 0) {
            for (int i : iArr) {
                jSONArray.put(i);
            }
        }
        return jSONArray;
    }

    public static JSONArray getLongJsonArray(long[] jArr) {
        JSONArray jSONArray = new JSONArray();
        if (jArr != null && jArr.length != 0) {
            for (long j : jArr) {
                jSONArray.put(j);
            }
        }
        return jSONArray;
    }

    public static JSONArray getStringJsonArray(String[] strArr) {
        JSONArray jSONArray = new JSONArray();
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                jSONArray.put(str);
            }
        }
        return jSONArray;
    }

    public static int getInt(JSONObject jSONObject, String str, int i) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    i = JSONObjectProtectorUtils.getInt(jSONObject, str);
                    return i;
                }
            } catch (JSONException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JSONException: get ");
                sb.append(str);
                sb.append(" error.");
                HMSLog.w("JsonUtil", StringBuilderCache.release(sb));
            }
        }
        return i;
    }

    public static String getString(JSONObject jSONObject, String str, String str2) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str) && jSONObject.get(str) != null) {
                    str2 = String.valueOf(jSONObject.get(str));
                    return str2;
                }
            } catch (JSONException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JSONException: get ");
                sb.append(str);
                sb.append(" error.");
                HMSLog.w("JsonUtil", StringBuilderCache.release(sb));
            }
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String[] getStringArray(JSONObject jSONObject, String str, String[] strArr) {
        String[] strArr2 = 0;
        strArr2 = 0;
        strArr2 = 0;
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    strArr2 = new String[jSONArray.length()];
                    for (int i = 0; i < jSONArray.length(); i++) {
                        strArr2[i] = jSONArray.get(i);
                    }
                }
            } catch (JSONException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JSONException: get ");
                sb.append(str);
                sb.append(" error.");
                HMSLog.w("JsonUtil", StringBuilderCache.release(sb));
            }
        }
        return strArr2;
    }

    public static void transferJsonObjectToBundle(JSONObject jSONObject, Bundle bundle, HashMap<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            a(jSONObject, entry.getKey(), entry.getValue(), bundle);
        }
    }

    public static int[] getIntArray(JSONObject jSONObject, String str, int[] iArr) {
        int[] iArr2 = null;
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    iArr2 = new int[jSONArray.length()];
                    for (int i = 0; i < jSONArray.length(); i++) {
                        iArr2[i] = ((Integer) jSONArray.get(i)).intValue();
                    }
                }
            } catch (JSONException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JSONException: get ");
                sb.append(str);
                sb.append(" error.");
                HMSLog.w("JsonUtil", StringBuilderCache.release(sb));
            }
        }
        if (iArr2 != null) {
            return iArr2;
        }
        return iArr;
    }

    public static long[] getLongArray(JSONObject jSONObject, String str, long[] jArr) {
        long[] jArr2 = null;
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    jArr2 = new long[jSONArray.length()];
                    for (int i = 0; i < jSONArray.length(); i++) {
                        jArr2[i] = JSONArrayProtectorUtils.getLong(jSONArray, i);
                    }
                }
            } catch (JSONException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JSONException: get ");
                sb.append(str);
                sb.append(" error.");
                HMSLog.w("JsonUtil", StringBuilderCache.release(sb));
            }
        }
        if (jArr2 != null) {
            return jArr2;
        }
        return jArr;
    }

    public static void a(JSONObject jSONObject, String str, Object obj, Bundle bundle) {
        if (obj == null) {
            HMSLog.w("JsonUtil", "transfer jsonObject to bundle failed, defaultValue is null.");
            return;
        }
        String[] strArr = null;
        String str2 = null;
        int[] iArr = null;
        long[] jArr = null;
        if (obj instanceof String) {
            String str3 = (String) obj;
            if (!TextUtils.isEmpty(str3)) {
                str2 = str3;
            }
            bundle.putString(str, getString(jSONObject, str, str2));
            return;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, getInt(jSONObject, str, ((Integer) obj).intValue()));
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr2 = (int[]) obj;
            if (iArr2.length != 0) {
                iArr = iArr2;
            }
            bundle.putIntArray(str, getIntArray(jSONObject, str, iArr));
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr2 = (long[]) obj;
            if (jArr2.length != 0) {
                jArr = jArr2;
            }
            bundle.putLongArray(str, getLongArray(jSONObject, str, jArr));
            return;
        }
        if (obj instanceof String[]) {
            String[] strArr2 = (String[]) obj;
            if (strArr2.length != 0) {
                strArr = strArr2;
            }
            bundle.putStringArray(str, getStringArray(jSONObject, str, strArr));
            return;
        }
        HMSLog.w("JsonUtil", "transfer jsonObject to bundle failed, invalid data type.");
    }
}
