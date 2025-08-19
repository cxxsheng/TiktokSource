package com.bytedance.ies.bullet.lynx.util;

import X.C1516240pRz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.Arguments;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class JsonConvertHelper {
    public static final JsonConvertHelper INSTANCE = new JsonConvertHelper();

    public final WritableArray LIZ(JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        WritableArray writableArray = Arguments.createArray();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jsonArray.get(i);
            if (obj != null) {
                if (!(obj instanceof Float) && !(obj instanceof Double)) {
                    if (obj instanceof Long) {
                        if (IConditionCallKt.fixJsonLong2Double()) {
                            writableArray.pushLong(JSONArrayProtectorUtils.getLong(jsonArray, i));
                        } else {
                            writableArray.pushDouble(JSONArrayProtectorUtils.getLong(jsonArray, i));
                        }
                    } else if (obj instanceof Number) {
                        writableArray.pushInt(JSONArrayProtectorUtils.getInt(jsonArray, i));
                    } else if (obj instanceof String) {
                        writableArray.pushString(JSONArrayProtectorUtils.getString(jsonArray, i));
                    } else if (obj instanceof Boolean) {
                        writableArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jsonArray, i));
                    } else if (obj instanceof JSONObject) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jsonArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonArray.getJSONObject(i)");
                        writableArray.pushMap(jsonToReact(jSONObject));
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = JSONArrayProtectorUtils.getJSONArray(jsonArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonArray.getJSONArray(i)");
                        writableArray.pushArray(LIZ(jSONArray));
                    } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                        writableArray.pushNull();
                    }
                } else {
                    writableArray.pushDouble(JSONArrayProtectorUtils.getDouble(jsonArray, i));
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(writableArray, "writableArray");
        return writableArray;
    }

    public final WritableMap jsonToReact(JSONObject jsonObject) throws JSONException {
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
                    if (IConditionCallKt.fixJsonLong2Double()) {
                        writableMap.putLong(str, JSONObjectProtectorUtils.getLong(jsonObject, str));
                    } else {
                        writableMap.putDouble(str, JSONObjectProtectorUtils.getLong(jsonObject, str));
                    }
                } else if (obj instanceof Number) {
                    writableMap.putInt(str, JSONObjectProtectorUtils.getInt(jsonObject, str));
                } else if (obj instanceof String) {
                    writableMap.putString(str, JSONObjectProtectorUtils.getString(jsonObject, str));
                } else if (obj instanceof Boolean) {
                    writableMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jsonObject, str));
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jsonObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject.getJSONObject(key)");
                    writableMap.putMap(str, jsonToReact(jSONObject));
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jsonObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonObject.getJSONArray(key)");
                    writableMap.putArray(str, LIZ(jSONArray));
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

    public static JSONArray LIZIZ(ReadableArray readableArray) throws JSONException {
        int i;
        Object objCreateFailure;
        int iIntValue;
        Object objCreateFailure2;
        double dDoubleValue;
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(readableArray, "readableArray");
        JSONArray jSONArray = new JSONArray();
        int size = readableArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ReadableType type = readableArray.getType(i2);
            if (type == null) {
                i = -1;
            } else {
                i = C1516240pRz.LIZ[type.ordinal()];
            }
            switch (i) {
                case 1:
                    jSONArray.put(readableArray.getBoolean(i2));
                    break;
                case 2:
                    try {
                        objCreateFailure = Integer.valueOf(readableArray.getInt(i2));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.uti.jso4", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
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
                        objCreateFailure2 = Double.valueOf(readableArray.getDouble(i2));
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ly.uti.jso4", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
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
                        numberValueOf = Integer.valueOf(iIntValue);
                    } else {
                        long j = (long) dDoubleValue;
                        if (Double.compare(dDoubleValue, j) == 0) {
                            numberValueOf = Long.valueOf(j);
                        } else {
                            numberValueOf = Double.valueOf(dDoubleValue);
                        }
                    }
                    if (numberValueOf instanceof Double) {
                        jSONArray.put(numberValueOf.doubleValue());
                        break;
                    } else if (numberValueOf instanceof Long) {
                        jSONArray.put(numberValueOf.longValue());
                        break;
                    } else if (numberValueOf instanceof Integer) {
                        jSONArray.put(numberValueOf.intValue());
                        break;
                    } else {
                        break;
                    }
                case 4:
                    jSONArray.put(readableArray.getLong(i2));
                    break;
                case 5:
                    jSONArray.put(readableArray.getString(i2));
                    break;
                case 6:
                    ReadableMap map = readableArray.getMap(i2);
                    Intrinsics.checkNotNullExpressionValue(map, "readableArray.getMap(i)");
                    jSONArray.put(LIZJ(map));
                    break;
                case 7:
                    ReadableArray array = readableArray.getArray(i2);
                    Intrinsics.checkNotNullExpressionValue(array, "readableArray.getArray(i)");
                    jSONArray.put(LIZIZ(array));
                    break;
                case 8:
                    jSONArray.put(JSONObject.NULL);
                    break;
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZJ(ReadableMap readableMap) throws JSONException {
        int i;
        Object objCreateFailure;
        int iIntValue;
        Object objCreateFailure2;
        double dDoubleValue;
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(readableMap, "readableMap");
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String key = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(key);
            if (type == null) {
                i = -1;
            } else {
                i = C1516240pRz.LIZ[type.ordinal()];
            }
            switch (i) {
                case 1:
                    jSONObject.put(key, readableMap.getBoolean(key));
                    break;
                case 2:
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    try {
                        objCreateFailure = Integer.valueOf(readableMap.getInt(key));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.uti.jso4", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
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
                        objCreateFailure2 = Double.valueOf(readableMap.getDouble(key));
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ly.uti.jso4", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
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
                        numberValueOf = Integer.valueOf(iIntValue);
                    } else {
                        long j = (long) dDoubleValue;
                        if (Double.compare(dDoubleValue, j) == 0) {
                            numberValueOf = Long.valueOf(j);
                        } else {
                            numberValueOf = Double.valueOf(dDoubleValue);
                        }
                    }
                    if (numberValueOf instanceof Double) {
                        jSONObject.put(key, numberValueOf.doubleValue());
                        break;
                    } else if (numberValueOf instanceof Long) {
                        jSONObject.put(key, numberValueOf.longValue());
                        break;
                    } else if (!(numberValueOf instanceof Integer)) {
                        break;
                    } else {
                        jSONObject.put(key, numberValueOf.intValue());
                        break;
                    }
                case 3:
                    jSONObject.put(key, readableMap.getInt(key));
                    break;
                case 4:
                    jSONObject.put(key, readableMap.getLong(key));
                    break;
                case 5:
                    jSONObject.put(key, readableMap.getString(key));
                    break;
                case 6:
                    ReadableMap map = readableMap.getMap(key);
                    Intrinsics.checkNotNullExpressionValue(map, "readableMap.getMap(key)");
                    jSONObject.put(key, LIZJ(map));
                    break;
                case 7:
                    ReadableArray array = readableMap.getArray(key);
                    Intrinsics.checkNotNullExpressionValue(array, "readableMap.getArray(key)");
                    jSONObject.put(key, LIZIZ(array));
                    break;
                case 8:
                    jSONObject.put(key, JSONObject.NULL);
                    break;
            }
        }
        return jSONObject;
    }
}
