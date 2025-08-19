package com.bytedance.pia.core.utils;

import X.C1517010pTE;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class WorkerUtils {
    @JvmStatic
    public static final JsonObject LIZLLL(ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(readableMap, "<this>");
        JsonObject jsonObject = new JsonObject();
        ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(readableMap, jsonObject, 53);
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String key = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (key != null && !StringsKt__StringsKt.isBlank(key)) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                aLambdaS504S0200000_31.invoke(key);
            }
        }
        return jsonObject;
    }

    @JvmStatic
    public static final JavaOnlyArray LIZ(JsonArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "<this>");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next instanceof JsonNull) {
                javaOnlyArray.add(null);
            } else if (next instanceof JsonObject) {
                javaOnlyArray.add(LIZIZ((JsonObject) next));
            } else if (next instanceof JsonArray) {
                javaOnlyArray.add(LIZ((JsonArray) next));
            } else if (next instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) next;
                if (jsonPrimitive.isBoolean()) {
                    javaOnlyArray.add(Boolean.valueOf(jsonPrimitive.getAsBoolean()));
                } else if (jsonPrimitive.isString()) {
                    javaOnlyArray.add(jsonPrimitive.getAsString());
                } else if (jsonPrimitive.isNumber()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) jsonPrimitive.getAsNumber().toString(), '.', false, 2, (Object) null)) {
                        javaOnlyArray.add(Double.valueOf(jsonPrimitive.getAsNumber().doubleValue()));
                    } else {
                        javaOnlyArray.add(Long.valueOf(jsonPrimitive.getAsNumber().longValue()));
                    }
                }
            }
        }
        return javaOnlyArray;
    }

    @JvmStatic
    public static final JavaOnlyMap LIZIZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Set<String> setKeySet = jsonObject.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet()");
        for (String str : setKeySet) {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement instanceof JsonNull) {
                javaOnlyMap.put(str, null);
            } else if (jsonElement instanceof JsonObject) {
                javaOnlyMap.put(str, LIZIZ((JsonObject) jsonElement));
            } else if (jsonElement instanceof JsonArray) {
                javaOnlyMap.put(str, LIZ((JsonArray) jsonElement));
            } else if (jsonElement instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                if (jsonPrimitive.isBoolean()) {
                    javaOnlyMap.put(str, Boolean.valueOf(jsonPrimitive.getAsBoolean()));
                } else if (jsonPrimitive.isString()) {
                    javaOnlyMap.put(str, jsonPrimitive.getAsString());
                } else if (jsonPrimitive.isNumber()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) jsonPrimitive.getAsNumber().toString(), '.', false, 2, (Object) null)) {
                        javaOnlyMap.put(str, Double.valueOf(jsonPrimitive.getAsNumber().doubleValue()));
                    } else {
                        javaOnlyMap.put(str, Long.valueOf(jsonPrimitive.getAsNumber().longValue()));
                    }
                }
            }
        }
        return javaOnlyMap;
    }

    @JvmStatic
    public static final JsonArray LIZJ(ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(readableArray, "<this>");
        JsonArray jsonArray = new JsonArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray.getType(i);
            if (type != null) {
                switch (C1517010pTE.LIZ[type.ordinal()]) {
                    case 1:
                        jsonArray.add(JsonNull.INSTANCE);
                        break;
                    case 2:
                        jsonArray.add(Boolean.valueOf(readableArray.getBoolean(i)));
                        break;
                    case 3:
                        jsonArray.add(Integer.valueOf(readableArray.getInt(i)));
                        break;
                    case 4:
                        jsonArray.add(Long.valueOf(readableArray.getLong(i)));
                        break;
                    case 5:
                        jsonArray.add(Double.valueOf(readableArray.getDouble(i)));
                        break;
                    case 6:
                        jsonArray.add(readableArray.getString(i));
                        break;
                    case 7:
                        ReadableMap map = readableArray.getMap(i);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(index)");
                        jsonArray.add(LIZLLL(map));
                        break;
                    case 8:
                        ReadableArray array = readableArray.getArray(i);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(index)");
                        jsonArray.add(LIZJ(array));
                        break;
                }
            }
        }
        return jsonArray;
    }
}
