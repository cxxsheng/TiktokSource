package com.bytedance.sdk.xbridge.cn.platform.lynx;

import X.C1516190pRu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.lynx.jsbridge.Arguments;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxConvertUtils {
    public static final LynxConvertUtils INSTANCE = new LynxConvertUtils();

    public final JavaOnlyArray LIZIZ(JSONArray jSONArray) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONArray) {
                javaOnlyArray.add(LIZIZ((JSONArray) objOpt));
            } else if (objOpt instanceof JSONObject) {
                javaOnlyArray.add(convertJSONObject2JavaOnlyMap((JSONObject) objOpt));
            } else {
                javaOnlyArray.add(objOpt);
            }
        }
        return javaOnlyArray;
    }

    public final JavaOnlyMap convertJSONObject2JavaOnlyMap(JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Iterator<String> itKeys = obj.keys();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = obj.opt(next);
            if (objOpt instanceof JSONObject) {
                javaOnlyMap.put(next, convertJSONObject2JavaOnlyMap((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                javaOnlyMap.put(next, LIZIZ((JSONArray) objOpt));
            } else {
                javaOnlyMap.put(next, objOpt);
            }
        }
        return javaOnlyMap;
    }

    public static Number LJII(Number rawNumber) {
        Object objCreateFailure;
        int iIntValue;
        Object objCreateFailure2;
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(rawNumber, "rawNumber");
        try {
            objCreateFailure = Integer.valueOf(rawNumber.intValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pla.ly.lyn5", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        try {
            objCreateFailure2 = Double.valueOf(rawNumber.doubleValue());
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.xb.cn.pla.ly.lyn5", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        Double d = (Double) obj;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        if (Double.compare(iIntValue, dDoubleValue) == 0) {
            return Integer.valueOf(iIntValue);
        }
        long j = (long) dDoubleValue;
        if (Double.compare(dDoubleValue, j) == 0) {
            return Long.valueOf(j);
        }
        return Double.valueOf(dDoubleValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static Object LJIIIZ(Object obj) {
        Object map;
        if (obj instanceof ReadableArray) {
            ReadableArray readableArray = (ReadableArray) obj;
            int size = readableArray.size();
            map = new ArrayList();
            for (int i = 0; i < size; i++) {
                Dynamic dynamic = readableArray.getDynamic(i);
                Intrinsics.checkNotNullExpressionValue(dynamic, "value.getDynamic(i)");
                map.add(LJIIIZ(LJIIIIZZ(dynamic)));
            }
        } else if (obj instanceof ReadableMap) {
            ReadableMap value = (ReadableMap) obj;
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = value.keySetIterator();
            map = new HashMap();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String key = readableMapKeySetIteratorKeySetIterator.nextKey();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Dynamic dynamic2 = value.getDynamic(key);
                Intrinsics.checkNotNullExpressionValue(dynamic2, "value.getDynamic(key)");
                map.put(key, LJIIIZ(LJIIIIZZ(dynamic2)));
            }
        } else {
            if (obj instanceof Number) {
                return LJII((Number) obj);
            }
            return obj;
        }
        return map;
    }

    @JvmStatic
    public static final List<Object> LIZJ(JavaOnlyArray javaOnlyArray) {
        int i;
        ArrayList arrayList = new ArrayList();
        int size = javaOnlyArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object value = javaOnlyArray.get(i2);
            try {
                ReadableType type = javaOnlyArray.getType(i2);
                if (type != null) {
                    i = C1516190pRu.LIZ[type.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 2) {
                    if (i != 6) {
                        if (i != 7) {
                            Intrinsics.checkNotNullExpressionValue(value, "value");
                            arrayList.add(value);
                        } else {
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyArray");
                            arrayList.add(LIZJ((JavaOnlyArray) value));
                        }
                    } else {
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                        arrayList.add(LIZLLL((JavaOnlyMap) value));
                    }
                } else {
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Number");
                    INSTANCE.getClass();
                    arrayList.add(LJII((Number) value));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pla.ly.lyn5", "con1jaonlartli", "java/lang/Throwable", ProfileManager.VERSION);
                XBridge.LIZ("convertJavaOnlyArrayToList " + th);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final Map<String, Object> LIZLLL(JavaOnlyMap map) {
        int i;
        Intrinsics.checkNotNullParameter(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map.isEmpty()) {
            return linkedHashMap;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String nextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            Object obj = map.get(nextKey);
            try {
                ReadableType type = map.getType(nextKey);
                if (type != null) {
                    i = C1516190pRu.LIZ[type.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 2) {
                    if (i != 6) {
                        if (i != 7) {
                            Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                            linkedHashMap.put(nextKey, obj);
                        } else {
                            Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyArray");
                            linkedHashMap.put(nextKey, LIZJ((JavaOnlyArray) obj));
                        }
                    } else {
                        Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                        linkedHashMap.put(nextKey, LIZLLL((JavaOnlyMap) obj));
                    }
                } else {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
                    Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                    INSTANCE.getClass();
                    linkedHashMap.put(nextKey, LJII((Number) obj));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pla.ly.lyn5", "con1jaonlmatma", "java/lang/Throwable", ProfileManager.VERSION);
                XBridge.LIZ("convertJavaOnlyMapToMap " + th);
            }
        }
        return linkedHashMap;
    }

    public static Object LJIIIIZZ(Dynamic dynamic) {
        Intrinsics.checkNotNullParameter(dynamic, "<this>");
        XBridge.INSTANCE.getClass();
        if (XBridge.LJ) {
            ReadableType type = dynamic.getType();
            if (type == null) {
                return null;
            }
            switch (C1516190pRu.LIZ[type.ordinal()]) {
                case 1:
                    return dynamic.asString();
                case 2:
                    return LJII(Double.valueOf(dynamic.asDouble()));
                case 3:
                    return LJII(Long.valueOf(dynamic.asLong()));
                case 4:
                    return LJII(Integer.valueOf(dynamic.asInt()));
                case 5:
                    return Boolean.valueOf(dynamic.asBoolean());
                case 6:
                    return dynamic.asMap();
                case 7:
                    return dynamic.asArray();
                default:
                    return null;
            }
        }
        ReadableType type2 = dynamic.getType();
        if (type2 == null) {
            return null;
        }
        int i = C1516190pRu.LIZ[type2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            return null;
                        }
                        return dynamic.asArray();
                    }
                    return dynamic.asMap();
                }
                return Boolean.valueOf(dynamic.asBoolean());
            }
            return LJII(Double.valueOf(dynamic.asDouble()));
        }
        return dynamic.asString();
    }

    public static WritableArray LJIIJ(JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        WritableArray writableArray = Arguments.createArray();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jsonArray.get(i);
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (obj instanceof Long) {
                    writableArray.pushDouble(JSONArrayProtectorUtils.getLong(jsonArray, i));
                } else if (obj instanceof Number) {
                    writableArray.pushInt(JSONArrayProtectorUtils.getInt(jsonArray, i));
                } else if (obj instanceof String) {
                    writableArray.pushString(JSONArrayProtectorUtils.getString(jsonArray, i));
                } else if (obj instanceof Boolean) {
                    writableArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jsonArray, i));
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jsonArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonArray.getJSONObject(i)");
                    writableArray.pushMap(LJIIJJI(jSONObject));
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray = JSONArrayProtectorUtils.getJSONArray(jsonArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonArray.getJSONArray(i)");
                    writableArray.pushArray(LJIIJ(jSONArray));
                } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                    writableArray.pushNull();
                }
            } else {
                writableArray.pushDouble(JSONArrayProtectorUtils.getDouble(jsonArray, i));
            }
        }
        Intrinsics.checkNotNullExpressionValue(writableArray, "writableArray");
        return writableArray;
    }

    public static WritableMap LJIIJJI(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        WritableMap writableMap = Arguments.createMap();
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
            String str = next;
            Object obj = jsonObject.get(str);
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (obj instanceof Long) {
                    writableMap.putDouble(str, JSONObjectProtectorUtils.getLong(jsonObject, str));
                } else if (obj instanceof Number) {
                    writableMap.putInt(str, JSONObjectProtectorUtils.getInt(jsonObject, str));
                } else if (obj instanceof String) {
                    writableMap.putString(str, JSONObjectProtectorUtils.getString(jsonObject, str));
                } else if (obj instanceof Boolean) {
                    writableMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jsonObject, str));
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jsonObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject.getJSONObject(key)");
                    writableMap.putMap(str, LJIIJJI(jSONObject));
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jsonObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonObject.getJSONArray(key)");
                    writableMap.putArray(str, LJIIJ(jSONArray));
                } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                    writableMap.putNull(str);
                }
            } else {
                writableMap.putDouble(str, JSONObjectProtectorUtils.getDouble(jsonObject, str));
            }
        }
        Intrinsics.checkNotNullExpressionValue(writableMap, "writableMap");
        return writableMap;
    }

    @JvmStatic
    public static final JavaOnlyArray LIZ(int i, List sourceArray) {
        Intrinsics.checkNotNullParameter(sourceArray, "sourceArray");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = sourceArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = sourceArray.get(i2);
            if (obj instanceof Map) {
                try {
                    javaOnlyArray.pushMap(LJI(i, (Map) obj));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pla.ly.lyn5", "con1artjaonlar", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj instanceof List) {
                try {
                    javaOnlyArray.pushArray(LIZ(i, (List) obj));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.pla.ly.lyn5", "con1artjaonlar", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj instanceof Boolean) {
                javaOnlyArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                javaOnlyArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                LynxConvertUtils lynxConvertUtils = INSTANCE;
                long jLongValue = ((Number) obj).longValue();
                lynxConvertUtils.getClass();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            javaOnlyArray.pushLong(jLongValue);
                        }
                    } else {
                        javaOnlyArray.pushString(String.valueOf(jLongValue));
                    }
                } else {
                    javaOnlyArray.pushDouble(jLongValue);
                }
            } else if (obj instanceof Float) {
                javaOnlyArray.pushDouble(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                javaOnlyArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyArray.pushString((String) obj);
            } else {
                javaOnlyArray.pushString(obj.toString());
            }
        }
        return javaOnlyArray;
    }

    @JvmStatic
    public static final JavaOnlyArray LJ(JSONArray jsonArray, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jsonArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = jsonArray.get(i2);
            if (obj instanceof JSONObject) {
                javaOnlyArray.pushMap(LJFF(i, (JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                javaOnlyArray.pushArray(LJ((JSONArray) obj, i));
            } else if (obj instanceof Boolean) {
                javaOnlyArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                javaOnlyArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                LynxConvertUtils lynxConvertUtils = INSTANCE;
                long jLongValue = ((Number) obj).longValue();
                lynxConvertUtils.getClass();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            javaOnlyArray.pushLong(jLongValue);
                        }
                    } else {
                        javaOnlyArray.pushString(String.valueOf(jLongValue));
                    }
                } else {
                    javaOnlyArray.pushDouble(jLongValue);
                }
            } else if (obj instanceof Float) {
                javaOnlyArray.pushDouble(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                javaOnlyArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyArray.pushString((String) obj);
            } else {
                javaOnlyArray.pushString(obj.toString());
            }
        }
        return javaOnlyArray;
    }

    @JvmStatic
    public static final JavaOnlyMap LJFF(int i, JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            String str = next;
            Object obj = jsonObject.get(str);
            if (obj instanceof JSONObject) {
                javaOnlyMap.putMap(str, LJFF(i, (JSONObject) obj));
            } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                javaOnlyMap.putMap(str, null);
            } else if (obj instanceof JSONArray) {
                javaOnlyMap.putArray(str, LJ((JSONArray) obj, i));
            } else if (obj instanceof Boolean) {
                javaOnlyMap.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                javaOnlyMap.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                LynxConvertUtils lynxConvertUtils = INSTANCE;
                long jLongValue = ((Number) obj).longValue();
                lynxConvertUtils.getClass();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            javaOnlyMap.putLong(str, jLongValue);
                        }
                    } else {
                        javaOnlyMap.putString(str, String.valueOf(jLongValue));
                    }
                } else {
                    javaOnlyMap.putDouble(str, jLongValue);
                }
            } else if (obj instanceof Float) {
                javaOnlyMap.putDouble(str, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                javaOnlyMap.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyMap.putString(str, (String) obj);
            } else {
                javaOnlyMap.putString(str, obj.toString());
            }
        }
        return javaOnlyMap;
    }

    @JvmStatic
    public static final JavaOnlyMap LJI(int i, Map source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        for (Map.Entry entry : source.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                try {
                    javaOnlyMap.putMap(str, LJI(i, (Map) value));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pla.ly.lyn5", "con1matjaonlma", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof List) {
                try {
                    javaOnlyMap.putArray(str, LIZ(i, (List) value));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.pla.ly.lyn5", "con1matjaonlma", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof Boolean) {
                javaOnlyMap.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                javaOnlyMap.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Long) {
                LynxConvertUtils lynxConvertUtils = INSTANCE;
                long jLongValue = ((Number) value).longValue();
                lynxConvertUtils.getClass();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            javaOnlyMap.putLong(str, jLongValue);
                        }
                    } else {
                        javaOnlyMap.putString(str, String.valueOf(jLongValue));
                    }
                } else {
                    javaOnlyMap.putDouble(str, jLongValue);
                }
            } else if (value instanceof Float) {
                javaOnlyMap.putDouble(str, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                javaOnlyMap.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                javaOnlyMap.putString(str, (String) value);
            } else if (value instanceof JSONObject) {
                javaOnlyMap.putMap(str, LJFF(i, (JSONObject) value));
            } else if (value instanceof JSONArray) {
                javaOnlyMap.putArray(str, LJ((JSONArray) value, i));
            } else if (value != null && !Intrinsics.areEqual(value, JSONObject.NULL)) {
                javaOnlyMap.putString(str, value.toString());
            } else {
                javaOnlyMap.putNull(str);
            }
        }
        return javaOnlyMap;
    }
}
