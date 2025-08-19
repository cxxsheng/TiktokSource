package com.bytedance.sdk.xbridge.cn.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ConvertUtils {
    public static final ConvertUtils INSTANCE = new ConvertUtils();

    public static List LIZ(JSONArray json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ArrayList arrayList = new ArrayList();
        int length = json.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = json.opt(i);
            if (objOpt instanceof Long) {
                arrayList.add(Long.valueOf(json.optLong(i)));
            } else if (objOpt instanceof Double) {
                arrayList.add(Double.valueOf(json.optDouble(i)));
            } else if (objOpt instanceof Integer) {
                arrayList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(json, i)));
            } else if (objOpt instanceof String) {
                arrayList.add(json.optString(i));
            } else if (objOpt instanceof JSONObject) {
                ConvertUtils convertUtils = INSTANCE;
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(index)");
                arrayList.add(convertUtils.jsonToMap(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                ConvertUtils convertUtils2 = INSTANCE;
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(i);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(index)");
                convertUtils2.getClass();
                arrayList.add(LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                arrayList.add(Boolean.valueOf(json.optBoolean(i)));
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final Map<String, Object> jsonToMap(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object objOpt = json.opt(key);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Long.valueOf(json.optLong(key)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Double.valueOf(json.optDouble(key)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Integer.valueOf(json.optInt(key)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, json.optString(key));
            } else if (objOpt instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                ConvertUtils convertUtils = INSTANCE;
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(key);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(key)");
                linkedHashMap.put(key, convertUtils.jsonToMap(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                ConvertUtils convertUtils2 = INSTANCE;
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(key);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(key)");
                convertUtils2.getClass();
                linkedHashMap.put(key, LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Boolean.valueOf(json.optBoolean(key)));
            } else {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, null);
            }
        }
        return linkedHashMap;
    }

    public static JSONArray LIZIZ(int i, List list) throws JSONException {
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Float) {
                jSONArray.put(((Number) obj).floatValue());
            } else if (obj instanceof Long) {
                ConvertUtils convertUtils = INSTANCE;
                long jLongValue = ((Number) obj).longValue();
                convertUtils.getClass();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            jSONArray.put(jLongValue);
                        }
                    } else {
                        jSONArray.put(String.valueOf(jLongValue));
                    }
                } else {
                    jSONArray.put(jLongValue);
                }
            } else if (obj instanceof Integer) {
                jSONArray.put(((Number) obj).intValue());
            } else if (obj instanceof Double) {
                jSONArray.put(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                jSONArray.put(obj);
            } else if (obj instanceof Boolean) {
                jSONArray.put(((Boolean) obj).booleanValue());
            } else if (obj instanceof Map) {
                try {
                    ConvertUtils convertUtils2 = INSTANCE;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    convertUtils2.getClass();
                    jSONArray.put(LIZJ(i, (Map) obj));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.ut.con14", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj instanceof List) {
                try {
                    ConvertUtils convertUtils3 = INSTANCE;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                    convertUtils3.getClass();
                    jSONArray.put(LIZIZ(i, (List) obj));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.ut.con14", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj == null) {
                jSONArray.put(JSONObject.NULL);
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZJ(int i, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Long) {
                ConvertUtils convertUtils = INSTANCE;
                long jLongValue = ((Number) value).longValue();
                convertUtils.getClass();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            jSONObject.put(str, jLongValue);
                        }
                    } else {
                        jSONObject.put(str, String.valueOf(jLongValue));
                    }
                } else {
                    jSONObject.put(str, jLongValue);
                }
            } else if (value instanceof Float) {
                jSONObject.put(str, ((Number) value).floatValue());
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof JSONObject) {
                jSONObject.put(str, value);
            } else if (value instanceof JSONArray) {
                jSONObject.put(str, value);
            } else if (value instanceof Map) {
                try {
                    INSTANCE.getClass();
                    jSONObject.put(str, LIZJ(i, (Map) value));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.ut.con14", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof List) {
                try {
                    INSTANCE.getClass();
                    jSONObject.put(str, LIZIZ(i, (List) value));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.ut.con14", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value == null) {
                jSONObject.put(str, JSONObject.NULL);
            }
        }
        return jSONObject;
    }
}
