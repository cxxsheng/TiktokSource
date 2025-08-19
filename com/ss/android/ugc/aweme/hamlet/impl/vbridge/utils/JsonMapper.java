package com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsonMapper {
    public static JSONArray toJson(List<?> list) {
        return toJson(list.toArray());
    }

    public static boolean isBasicData(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Boolean) && !(obj instanceof Character) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Double)) {
            return false;
        }
        return true;
    }

    public static JSONArray toJson(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Object obj : objArr) {
            if (obj != null) {
                if (isBasicData(obj)) {
                    jSONArray.put(obj);
                } else if (obj instanceof List) {
                    jSONArray.put(toJson((List<?>) obj));
                } else if (obj instanceof Map) {
                    jSONArray.put(toJson((Map<String, Object>) obj));
                } else {
                    jSONArray.put(toJson(obj));
                }
            }
        }
        return jSONArray;
    }

    public static JSONObject toJson(Object obj) throws IllegalAccessException, JSONException, SecurityException, IllegalArgumentException {
        if (obj == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field != null) {
                field.setAccessible(true);
                try {
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        if (isBasicData(obj2)) {
                            jSONObject.put(field.getName(), obj2);
                        } else if (obj2 instanceof List) {
                            jSONObject.put(field.getName(), toJson((List<?>) obj2));
                        } else if (obj2 instanceof Map) {
                            jSONObject.put(field.getName(), toJson((Map<String, Object>) obj2));
                        } else if (obj2.getClass().isArray()) {
                            jSONObject.put(field.getName(), toJson((Object[]) obj2));
                        } else {
                            jSONObject.put(field.getName(), toJson(obj2));
                        }
                    }
                } catch (IllegalAccessException | IllegalArgumentException | JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.JsonMapper", "tj", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return jSONObject;
    }

    public static JSONObject toJson(Map<String, Object> map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry != null) {
                try {
                    Object value = entry.getValue();
                    if (isBasicData(value)) {
                        jSONObject.put(entry.getKey(), value);
                    } else if (value instanceof List) {
                        jSONObject.put(entry.getKey(), toJson((List<?>) value));
                    } else if (value instanceof Map) {
                        jSONObject.put(entry.getKey(), toJson((Map<String, Object>) value));
                    } else if (value.getClass().isArray()) {
                        jSONObject.put(entry.getKey(), toJson((Object[]) value));
                    } else {
                        jSONObject.put(entry.getKey(), toJson(value));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.JsonMapper", "tj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return jSONObject;
    }
}
