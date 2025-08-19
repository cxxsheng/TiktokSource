package com.bytedance.pia.core.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class GsonUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(218));
    public static final JsonParser LIZIZ = new JsonParser();

    @Target(allowedTargets = {AnnotationTarget.FIELD})
    @Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes26.dex */
    public @interface Exclude {
    }

    public static final Gson LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-gson>(...)");
        return (Gson) value;
    }

    public static final class JSONArrayAdapter extends TypeAdapter<JSONArray> {
        public static final JSONArrayAdapter LIZ = new JSONArrayAdapter();

        /* JADX WARN: Type inference failed for: r1v2, types: [com.google.gson.JsonElement, org.json.JSONArray] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final JSONArray com_google_gson_Gson$5__read$___twin___(JsonReader reader) {
            JsonArray asJsonArray;
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(reader);
            }
            Intrinsics.checkNotNullParameter(reader, "reader");
            JsonElement jsonElement = GsonUtils.LIZIZ.parse(reader);
            if (!jsonElement.isJsonArray() || (asJsonArray = jsonElement.getAsJsonArray()) == null) {
                return null;
            }
            return GsonUtils.LJFF(asJsonArray);
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter out, JSONArray jSONArray) {
            JSONArray value = jSONArray;
            Intrinsics.checkNotNullParameter(out, "out");
            Intrinsics.checkNotNullParameter(value, "value");
            GsonUtils.LJII(out, value);
        }
    }

    public static final class JSONObjectAdapter extends TypeAdapter<JSONObject> {
        public static final JSONObjectAdapter LIZ = new JSONObjectAdapter();

        /* JADX WARN: Type inference failed for: r1v2, types: [com.google.gson.JsonElement, org.json.JSONObject] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final JSONObject com_google_gson_Gson$5__read$___twin___(JsonReader reader) {
            JsonObject asJsonObject;
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(reader);
            }
            Intrinsics.checkNotNullParameter(reader, "reader");
            JsonElement jsonElement = GsonUtils.LIZIZ.parse(reader);
            if (!jsonElement.isJsonObject() || (asJsonObject = jsonElement.getAsJsonObject()) == null) {
                return null;
            }
            return GsonUtils.LJI(asJsonObject);
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter out, JSONObject jSONObject) {
            JSONObject value = jSONObject;
            Intrinsics.checkNotNullParameter(out, "out");
            Intrinsics.checkNotNullParameter(value, "value");
            GsonUtils.LJIIIIZZ(out, value);
        }
    }

    @JvmStatic
    public static final JSONArray LJFF(JsonArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "<this>");
        JSONArray jSONArray = new JSONArray();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement value = it.next();
            if (value instanceof JsonObject) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                jSONArray.put(LJI((JsonObject) value));
            } else if (value instanceof JsonArray) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                jSONArray.put(LJFF((JsonArray) value));
            } else if (value instanceof JsonNull) {
                jSONArray.put(JSONObject.NULL);
            } else if (value instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) value;
                if (jsonPrimitive.isBoolean()) {
                    jSONArray.put(jsonPrimitive.getAsBoolean());
                } else if (jsonPrimitive.isString()) {
                    jSONArray.put(jsonPrimitive.getAsString());
                } else if (jsonPrimitive.isNumber()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) jsonPrimitive.getAsNumber().toString(), '.', false, 2, (Object) null)) {
                        jSONArray.put(jsonPrimitive.getAsNumber().doubleValue());
                    } else {
                        jSONArray.put(jsonPrimitive.getAsNumber().longValue());
                    }
                }
            }
        }
        return jSONArray;
    }

    @JvmStatic
    public static final JSONObject LJI(JsonObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        JSONObject jSONObject = new JSONObject();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet()");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNullExpressionValue(entry, "(key, value)");
            String str = (String) entry.getKey();
            JsonElement value = (JsonElement) entry.getValue();
            if (value instanceof JsonObject) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                jSONObject.put(str, LJI((JsonObject) value));
            } else if (value instanceof JsonArray) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                jSONObject.put(str, LJFF((JsonArray) value));
            } else if (value instanceof JsonNull) {
                jSONObject.put(str, JSONObject.NULL);
            } else if (value instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) value;
                if (jsonPrimitive.isBoolean()) {
                    jSONObject.put(str, jsonPrimitive.getAsBoolean());
                } else if (jsonPrimitive.isString()) {
                    jSONObject.put(str, jsonPrimitive.getAsString());
                } else if (jsonPrimitive.isNumber()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) jsonPrimitive.getAsNumber().toString(), '.', false, 2, (Object) null)) {
                        jSONObject.put(str, jsonPrimitive.getAsNumber().doubleValue());
                    } else {
                        jSONObject.put(str, jsonPrimitive.getAsNumber().longValue());
                    }
                }
            }
        }
        return jSONObject;
    }

    public static void LJII(JsonWriter jsonWriter, JSONArray jSONArray) {
        jsonWriter.beginArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            LIZLLL(jsonWriter, jSONArray.opt(i));
        }
        jsonWriter.endArray();
    }

    @JvmStatic
    public static final <T> T LIZ(String str, Class<T> type) {
        boolean z;
        T t2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            t2 = (T) LIZIZ().fromJson(str, (Class) type);
            Result.m1866constructorimpl(t2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.GsonUtils", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            t2 = (T) ResultKt.createFailure(th);
            Result.m1866constructorimpl(t2);
        }
        if (Result.m1872isFailureimpl(t2)) {
            return null;
        }
        return t2;
    }

    public static void LIZLLL(JsonWriter jsonWriter, Object obj) {
        if (obj instanceof Boolean) {
            jsonWriter.value(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return;
        }
        if (obj instanceof String) {
            jsonWriter.value((String) obj);
            return;
        }
        if (obj instanceof JSONObject) {
            LJIIIIZZ(jsonWriter, (JSONObject) obj);
        } else if (obj instanceof JSONArray) {
            LJII(jsonWriter, (JSONArray) obj);
        } else {
            jsonWriter.nullValue();
        }
    }

    public static void LJIIIIZZ(JsonWriter jsonWriter, JSONObject jSONObject) {
        jsonWriter.beginObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "value.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jsonWriter.name(next);
            LIZLLL(jsonWriter, jSONObject.opt(next));
        }
        jsonWriter.endObject();
    }

    public static void LIZJ(JSONObject jSONObject, JSONObject jSONObject2) {
        Object obj;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "merge.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                LJ(next, jSONObject2.get(next), jSONObject);
            }
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.GsonUtils", "mergeJSONObject$anniex_release", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(obj) != null) {
            new JSONObject();
        }
    }

    public static void LJ(String key, Object obj, JSONObject jSONObject) {
        Object obj2;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objPut = jSONObject;
        if (obj != null) {
            try {
                objPut = jSONObject.put(key, obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.GsonUtils", "safelyPut$anniex_release", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj2 = objCreateFailure;
            }
        }
        Result.m1866constructorimpl(objPut);
        obj2 = objPut;
        if (Result.m1869exceptionOrNullimpl(obj2) != null) {
            new JSONObject();
        }
    }
}
