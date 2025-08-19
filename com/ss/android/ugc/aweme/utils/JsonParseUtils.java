package com.ss.android.ugc.aweme.utils;

import X.C3150013x;
import X.C345460DZl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class JsonParseUtils {
    public static final TypeAdapter<Boolean> LIZ = new TypeAdapter<Boolean>() { // from class: com.ss.android.ugc.aweme.utils.JsonParseUtils.1
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Boolean com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = C345460DZl.LIZ[jsonTokenPeek.ordinal()];
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString()));
                        }
                        throw new IllegalStateException("Expected BOOLEAN or NUMBER but was " + jsonTokenPeek);
                    }
                    try {
                        if (jsonReader.nextInt() == 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.JsonParseUtils$1", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        throw new JsonSyntaxException(e);
                    }
                }
                jsonReader.nextNull();
                return null;
            }
            return Boolean.valueOf(jsonReader.nextBoolean());
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Boolean bool) {
            Boolean bool2 = bool;
            if (bool2 == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(bool2);
            }
        }
    };
    public static final TypeAdapter<Integer> LIZIZ = new TypeAdapter<Integer>() { // from class: com.ss.android.ugc.aweme.utils.JsonParseUtils.2
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Integer com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = C345460DZl.LIZ[jsonTokenPeek.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            String strNextString = jsonReader.nextString();
                            if (((Boolean) C3150013x.LIZ.getValue()).booleanValue()) {
                                try {
                                    return Integer.valueOf(Integer.parseInt(strNextString));
                                } catch (NumberFormatException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.JsonParseUtils$2", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                    return Integer.valueOf(Boolean.parseBoolean(strNextString) ? 1 : 0);
                                }
                            }
                            return Integer.valueOf(Boolean.parseBoolean(strNextString) ? 1 : 0);
                        }
                        throw new IllegalStateException("Expected BOOLEAN or NUMBER but was " + jsonTokenPeek);
                    }
                    try {
                        return Integer.valueOf(jsonReader.nextInt());
                    } catch (NumberFormatException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.JsonParseUtils$2", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        throw new JsonSyntaxException(e2);
                    }
                }
                jsonReader.nextNull();
                return null;
            }
            return Integer.valueOf(jsonReader.nextBoolean() ? 1 : 0);
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Integer num) {
            Integer num2 = num;
            if (num2 == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(num2);
            }
        }
    };

    public static GsonBuilder createAdapterGsonBuilder() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        TypeAdapter<Boolean> typeAdapter = LIZ;
        gsonBuilder.registerTypeAdapter(Boolean.class, typeAdapter);
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, typeAdapter);
        TypeAdapter<Integer> typeAdapter2 = LIZIZ;
        gsonBuilder.registerTypeAdapter(Integer.class, typeAdapter2);
        gsonBuilder.registerTypeAdapter(Integer.TYPE, typeAdapter2);
        gsonBuilder.setLenient();
        return gsonBuilder;
    }

    public static String LIZLLL(Object obj) {
        return GsonProtectorUtils.toJson(createAdapterGsonBuilder().create(), obj);
    }

    public static <T> T LIZJ(String str, Class<T> cls) {
        Gson gsonCreate = createAdapterGsonBuilder().create();
        if (cls == null) {
            return (T) new JsonObject();
        }
        return (T) GsonProtectorUtils.fromJson(gsonCreate, str, (Class) cls);
    }

    public static <T> List<T> LIZIZ(String str, Class<T> cls) {
        try {
            return (List) GsonProtectorUtils.fromJson(createAdapterGsonBuilder().create(), str, C$Gson$Types.newParameterizedTypeWithOwner(null, ArrayList.class, cls));
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.jso19", "paar", "java/lang/NullPointerException", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static boolean LIZ(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject.isNull(str)) {
            return z;
        }
        int iOptInt = jSONObject.optInt(str, -1);
        if (iOptInt >= 1) {
            return true;
        }
        if (iOptInt == 0) {
            return false;
        }
        return jSONObject.optBoolean(str, z);
    }
}
