package com.ss.android.ugc.aweme.search.op.utils;

import X.C1217330hfs;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class SearchJson {
    public static final SearchJson LIZ = new SearchJson();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchJson$gson$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.search.op.utils.SearchJson$gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            GsonBuilder gsonBuilder = new GsonBuilder();
            Class cls = Boolean.TYPE;
            SearchJson.BooleanAdapter booleanAdapter = SearchJson.BooleanAdapter.LIZ;
            gsonBuilder.registerTypeAdapter(cls, booleanAdapter);
            gsonBuilder.registerTypeAdapter(cls, booleanAdapter);
            Class cls2 = Integer.TYPE;
            SearchJson.IntegerAdapter integerAdapter = SearchJson.IntegerAdapter.LIZ;
            gsonBuilder.registerTypeAdapter(cls2, integerAdapter);
            gsonBuilder.registerTypeAdapter(cls2, integerAdapter);
            Class cls3 = Long.TYPE;
            SearchJson.LongAdapter longAdapter = SearchJson.LongAdapter.LIZ;
            gsonBuilder.registerTypeAdapter(cls3, longAdapter);
            gsonBuilder.registerTypeAdapter(cls3, longAdapter);
            gsonBuilder.registerTypeAdapter(String.class, SearchJson.StringAdapter.LIZ);
            gsonBuilder.registerTypeAdapter(JSONObject.class, SearchJson.JSONObjectAdapter.LIZ);
            gsonBuilder.registerTypeAdapter(JSONArray.class, SearchJson.JSONArrayAdapter.LIZ);
            return gsonBuilder.create();
        }
    });

    public static Gson LIZLLL() {
        return (Gson) LIZIZ.getValue();
    }

    public static String LJI(Object obj) {
        String json = GsonProtectorUtils.toJson(LIZLLL(), obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static JSONObject LJ(String str) {
        if (str != null) {
            try {
                return new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.ut.SearchJson", "job", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return new JSONObject();
    }

    public static JSONObject LIZ(Gson gson, Object obj) {
        if (obj != null) {
            if (gson == null) {
                try {
                    LIZ.getClass();
                    gson = LIZLLL();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.ut.SearchJson", "anyTojsonObject", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(gson, obj);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return jSONObjectAnyToJSONObject;
        }
        return new JSONObject();
    }

    public static Object LIZJ(Object obj, Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (obj == null) {
            return null;
        }
        try {
            if (obj instanceof String) {
                return LIZLLL().fromJson((String) obj, type);
            }
            if (obj instanceof Reader) {
                return LIZLLL().fromJson((Reader) obj, type);
            }
            if (obj instanceof InputStream) {
                return LIZLLL().fromJson(new InputStreamReader((InputStream) obj), type);
            }
            return LIZLLL().fromJson(LJI(obj), type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.ut.SearchJson", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
    }

    public static final class JSONArrayAdapter implements JsonSerializer<JSONArray>, JsonDeserializer<JSONArray> {
        public static final JSONArrayAdapter LIZ = new JSONArrayAdapter();

        @Override // com.google.gson.JsonDeserializer
        public final JSONArray deserialize(JsonElement element, Type typeOfT, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            return C1217330hfs.LIZ(element);
        }

        @Override // com.google.gson.JsonSerializer
        public final JsonElement serialize(JSONArray jSONArray, Type typeOfSrc, JsonSerializationContext context) {
            JSONArray src = jSONArray;
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
            Intrinsics.checkNotNullParameter(context, "context");
            return C1217330hfs.LIZJ(src);
        }
    }

    public static final class JSONObjectAdapter implements JsonSerializer<JSONObject>, JsonDeserializer<JSONObject> {
        public static final JSONObjectAdapter LIZ = new JSONObjectAdapter();

        @Override // com.google.gson.JsonDeserializer
        public final JSONObject deserialize(JsonElement element, Type typeOfT, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            return C1217330hfs.LIZIZ(element);
        }

        @Override // com.google.gson.JsonSerializer
        public final JsonElement serialize(JSONObject jSONObject, Type typeOfSrc, JsonSerializationContext context) {
            JSONObject src = jSONObject;
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
            Intrinsics.checkNotNullParameter(context, "context");
            return C1217330hfs.LIZLLL(src);
        }
    }

    public static JSONObject LJFF(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (str == null) {
            return jSONObject;
        }
        try {
            jSONObject.put(str, obj);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.op.ut.SearchJson", "pu", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static final class BooleanAdapter implements JsonDeserializer<Boolean> {
        public static final BooleanAdapter LIZ = new BooleanAdapter();

        @Override // com.google.gson.JsonDeserializer
        public final Boolean deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            Lazy lazy = SearchTool.LIZ;
            String str = C1217330hfs.LJ(json);
            Intrinsics.checkNotNullParameter(str, "str");
            boolean z = true;
            if (!Intrinsics.areEqual(ProfileManager.VERSION, str) && !StringsKt__StringsJVMKt.equals("true", str, true)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    public static final class StringAdapter implements JsonDeserializer<String> {
        public static final StringAdapter LIZ = new StringAdapter();

        @Override // com.google.gson.JsonDeserializer
        public final String deserialize(JsonElement jsonElement, Type typeOfT, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            if (jsonElement instanceof JsonPrimitive) {
                String asString = jsonElement.getAsString();
                Intrinsics.checkNotNull(asString);
                return asString;
            }
            if (jsonElement instanceof JsonObject) {
                return String.valueOf(C1217330hfs.LIZIZ(jsonElement));
            }
            if (jsonElement instanceof JsonArray) {
                return String.valueOf(C1217330hfs.LIZ(jsonElement));
            }
            return "";
        }
    }

    public static final class IntegerAdapter implements JsonDeserializer<Integer> {
        public static final IntegerAdapter LIZ = new IntegerAdapter();

        @Override // com.google.gson.JsonDeserializer
        public final Integer deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            int i;
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            Lazy lazy = SearchTool.LIZ;
            String str = C1217330hfs.LJ(json);
            Intrinsics.checkNotNullParameter(str, "str");
            try {
                i = Integer.parseInt(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea36", "paint3", "java/lang/Throwable", ProfileManager.VERSION);
                double d = 0;
                try {
                    d = Double.parseDouble(str);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ut.sea36", "padou1", "java/lang/Throwable", ProfileManager.VERSION);
                }
                i = (int) (d + 0.5d);
            }
            return Integer.valueOf(i);
        }
    }

    public static final class LongAdapter implements JsonDeserializer<Long> {
        public static final LongAdapter LIZ = new LongAdapter();

        @Override // com.google.gson.JsonDeserializer
        public final Long deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            long j;
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            Lazy lazy = SearchTool.LIZ;
            String str = C1217330hfs.LJ(json);
            Intrinsics.checkNotNullParameter(str, "str");
            try {
                j = Long.parseLong(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea36", "palon", "java/lang/Throwable", ProfileManager.VERSION);
                double d = 0L;
                try {
                    d = Double.parseDouble(str);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ut.sea36", "padou1", "java/lang/Throwable", ProfileManager.VERSION);
                }
                j = (int) (d + 0.5d);
            }
            return Long.valueOf(j);
        }
    }

    public static void LJII(JSONObject dataMap, final Class objectClass, Function1 action) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullExpressionValue(Flowable.LJIL(dataMap).map(new AFunctionS475S0100000_43((Function1) new Function1<JSONObject, Object>() { // from class: com.ss.android.ugc.aweme.search.op.utils.SearchJson$transSync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(JSONObject jSONObject) {
                JSONObject it = jSONObject;
                Intrinsics.checkNotNullParameter(it, "it");
                SearchJson searchJson = SearchJson.LIZ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(it);
                Class<Object> cls = objectClass;
                searchJson.getClass();
                return SearchJson.LIZJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, cls);
            }
        }, 52)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS903S0100000_19(action, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 573), 222), new AConsumerS130S0100000_43((Function1) AFLambdaS356S0000000_4.get$arr$(553), 222)), "subscribe(...)");
    }
}
