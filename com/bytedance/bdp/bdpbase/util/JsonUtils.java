package com.bytedance.bdp.bdpbase.util;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class JsonUtils {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void forEachJSONObject(JSONArray jSONArray, Function2<? super Integer, ? super JSONObject, Unit> function2) {
        Companion.forEachJSONObject(jSONArray, function2);
    }

    @JvmStatic
    public static final ArrayList<String> jsonArray2List(JSONArray jSONArray, boolean z) {
        return Companion.jsonArray2List(jSONArray, z);
    }

    @JvmStatic
    public static final HashMap<String, String> jsonObject2Map(JSONObject jSONObject) {
        return Companion.jsonObject2Map(jSONObject);
    }

    @JvmStatic
    public static final List<Object> jsonToList(JSONArray jSONArray) {
        return Companion.jsonToList(jSONArray);
    }

    @JvmStatic
    public static final Map<String, Object> jsonToMap(JSONObject jSONObject) {
        return Companion.jsonToMap(jSONObject);
    }

    @JvmStatic
    public static final JSONArray parseJsonArray(String str) {
        return Companion.parseJsonArray(str);
    }

    @JvmStatic
    public static final void safePutAll(JSONObject jSONObject, JSONObject jSONObject2) {
        Companion.safePutAll(jSONObject, jSONObject2);
    }

    @JvmStatic
    public static final void safePutObj(JSONObject jSONObject, String str, Object obj) {
        Companion.safePutObj(jSONObject, str, obj);
    }

    @JvmStatic
    public static final void safePutStr(JSONObject jSONObject, String str, String str2) throws JSONException {
        Companion.safePutStr(jSONObject, str, str2);
    }

    @JvmStatic
    public static final JSONArray safeToJsonArray(String str) {
        return Companion.safeToJsonArray(str);
    }

    @JvmStatic
    public static final JSONObject safeToJsonObj(String str) {
        return Companion.safeToJsonObj(str);
    }

    @JvmStatic
    public static final JSONObject safeToJsonObj(Map<String, ? extends Object> map) {
        return Companion.safeToJsonObj(map);
    }

    /* loaded from: classes21.dex */
    public static final class Companion {
        @JvmStatic
        public final JSONArray parseJsonArray(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                return new JSONArray(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.jso5", "parseJsonArray", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }

        @JvmStatic
        public final JSONArray safeToJsonArray(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                return new JSONArray(json);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.jso5", "saftjar", "java/lang/Exception", ProfileManager.VERSION);
                return new JSONArray();
            }
        }

        @JvmStatic
        public final JSONObject safeToJsonObj(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.jso5", "saftjobj", "java/lang/Exception", ProfileManager.VERSION);
                return new JSONObject();
            }
        }

        public static Object LIZ(JsonPrimitive jsonPrimitive) {
            if (jsonPrimitive == null) {
                return null;
            }
            if (jsonPrimitive.isNumber()) {
                return jsonPrimitive.getAsNumber();
            }
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            if (!jsonPrimitive.isString()) {
                return null;
            }
            return jsonPrimitive.getAsString();
        }

        public final Set<String> jsonArrayToSet(JSONArray jSONArray) {
            if (jSONArray == null) {
                Set<String> setEmptySet = Collections.emptySet();
                Intrinsics.checkNotNullExpressionValue(setEmptySet, "emptySet()");
                return setEmptySet;
            }
            int length = jSONArray.length();
            HashSet hashSet = new HashSet(length);
            for (int i = 0; i < length; i++) {
                hashSet.add(jSONArray.optString(i));
            }
            return hashSet;
        }

        @JvmStatic
        public final HashMap<String, String> jsonObject2Map(JSONObject jSONObject) {
            Iterator<String> itKeys;
            HashMap<String, String> map = new HashMap<>();
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    String strOptString = jSONObject.optString(key);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(key)");
                    map.put(key, strOptString);
                }
            }
            return map;
        }

        @JvmStatic
        public final JSONObject safeToJsonObj(Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            try {
                return new JSONObject(map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.jso5", "saftjobj", "java/lang/Exception", ProfileManager.VERSION);
                return new JSONObject();
            }
        }

        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0047: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17104967), block:B:17:0x0047 */
        public final JSONObject readJSONObject(InputStream stream) throws Throwable {
            JsonReader jsonReader;
            Closeable closeable;
            Intrinsics.checkNotNullParameter(stream, "stream");
            Closeable closeable2 = null;
            try {
                try {
                    jsonReader = new JsonReader(new BufferedReader(new InputStreamReader(stream)));
                    try {
                        Object objFromJson = new Gson().fromJson(jsonReader, JsonObject.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(reader, JsonObject::class.java)");
                        JSONObject jSONObject = JsonUtils.Companion.toJSONObject((JsonObject) objFromJson);
                        IOUtils.close(jsonReader);
                        return jSONObject;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.jso5", "reajsonob", "java/lang/Exception", ProfileManager.VERSION);
                        IOUtils.close(jsonReader);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    IOUtils.close(closeable2);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                jsonReader = null;
            } catch (Throwable th2) {
                th = th2;
                IOUtils.close(closeable2);
                throw th;
            }
        }

        public final JSONObject toJSONObject(JsonObject jsonObject) throws JSONException {
            if (jsonObject == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                Intrinsics.checkNotNullExpressionValue(entry, "src.entrySet()");
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (value.isJsonObject()) {
                    jSONObject.putOpt(key, toJSONObject(value.getAsJsonObject()));
                } else if (value.isJsonArray()) {
                    jSONObject.putOpt(key, toJsonArray(value.getAsJsonArray()));
                } else if (value.isJsonPrimitive()) {
                    jSONObject.putOpt(key, LIZ(value.getAsJsonPrimitive()));
                }
            }
            return jSONObject;
        }

        public final JSONArray toJsonArray(JsonArray jsonArray) {
            if (jsonArray == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                if (next.isJsonObject()) {
                    jSONArray.put(toJSONObject(next.getAsJsonObject()));
                } else if (next.isJsonArray()) {
                    jSONArray.put(toJsonArray(next.getAsJsonArray()));
                } else if (next.isJsonPrimitive()) {
                    jSONArray.put(LIZ(next.getAsJsonPrimitive()));
                } else if (next.isJsonNull()) {
                    jSONArray.put((Object) null);
                }
            }
            return jSONArray;
        }

        @JvmStatic
        public final List<Object> jsonToList(JSONArray json) {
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
                    Companion companion = JsonUtils.Companion;
                    JSONObject jSONObjectOptJSONObject = json.optJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(index)");
                    arrayList.add(companion.jsonToMap(jSONObjectOptJSONObject));
                } else if (objOpt instanceof JSONArray) {
                    Companion companion2 = JsonUtils.Companion;
                    JSONArray jSONArrayOptJSONArray = json.optJSONArray(i);
                    Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(index)");
                    arrayList.add(companion2.jsonToList(jSONArrayOptJSONArray));
                } else if (objOpt instanceof Boolean) {
                    arrayList.add(Boolean.valueOf(json.optBoolean(i)));
                }
            }
            return arrayList;
        }

        @JvmStatic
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
                    String strOptString = json.optString(key);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(key)");
                    linkedHashMap.put(key, strOptString);
                } else if (objOpt instanceof JSONObject) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    Companion companion = JsonUtils.Companion;
                    JSONObject jSONObjectOptJSONObject = json.optJSONObject(key);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(key)");
                    linkedHashMap.put(key, companion.jsonToMap(jSONObjectOptJSONObject));
                } else if (objOpt instanceof JSONArray) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    Companion companion2 = JsonUtils.Companion;
                    JSONArray jSONArrayOptJSONArray = json.optJSONArray(key);
                    Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(key)");
                    linkedHashMap.put(key, companion2.jsonToList(jSONArrayOptJSONArray));
                } else if (objOpt instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    linkedHashMap.put(key, Boolean.valueOf(json.optBoolean(key)));
                }
            }
            return linkedHashMap;
        }

        public final void forEachJSONObject(JSONArray jSONArray, Function1<? super JSONObject, Unit> action) {
            Intrinsics.checkNotNullParameter(jSONArray, "<this>");
            Intrinsics.checkNotNullParameter(action, "action");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(idx)");
                action.invoke(jSONObjectOptJSONObject);
            }
        }

        @JvmStatic
        public final ArrayList<String> jsonArray2List(JSONArray jSONArray, boolean z) {
            ArrayList<String> arrayList = new ArrayList<>();
            if (jSONArray == null) {
                return arrayList;
            }
            if (z) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String item = jSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(item, "item");
                    if (item.length() > 0) {
                        arrayList.add(item);
                    }
                }
            } else {
                int length2 = jSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList.add(jSONArray.optString(i2));
                }
            }
            return arrayList;
        }

        @JvmStatic
        public final void safePutAll(JSONObject dst, JSONObject src) {
            Intrinsics.checkNotNullParameter(dst, "dst");
            Intrinsics.checkNotNullParameter(src, "src");
            Iterator<String> itKeys = src.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                safePutObj(dst, next, src.opt(next));
            }
        }

        @JvmStatic
        public final void forEachJSONObject(JSONArray jSONArray, Function2<? super Integer, ? super JSONObject, Unit> action) {
            Intrinsics.checkNotNullParameter(jSONArray, "<this>");
            Intrinsics.checkNotNullParameter(action, "action");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Integer numValueOf = Integer.valueOf(i);
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(idx)");
                action.invoke(numValueOf, jSONObjectOptJSONObject);
            }
        }

        @JvmStatic
        public final void safePutObj(JSONObject jsonOb, String str, Object obj) {
            Intrinsics.checkNotNullParameter(jsonOb, "jsonOb");
            try {
                jsonOb.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.jso5", "safpuobj", "org/json/JSONException", ProfileManager.VERSION);
            }
        }

        @JvmStatic
        public final void safePutStr(JSONObject jsonOb, String str, String str2) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonOb, "jsonOb");
            try {
                jsonOb.put(str, str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.jso5", "safpustr2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
