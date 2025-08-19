package com.bytedance.locallife.aweme.groupon.utils;

import X.C3150013x;
import X.C345450DZk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;

/* loaded from: classes53.dex */
public final class JsonParseUtils {
    public static final TypeAdapter<Boolean> LIZ = new TypeAdapter<Boolean>() { // from class: com.bytedance.locallife.aweme.groupon.utils.JsonParseUtils.1
        /* JADX WARN: Type inference failed for: r0v18, types: [com.google.gson.JsonElement, java.lang.Boolean] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Boolean com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
            }
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = C345450DZk.LIZ[jsonTokenPeek.ordinal()];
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.ut.JsonParseUtils$1", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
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
    public static final TypeAdapter<Integer> LIZIZ = new TypeAdapter<Integer>() { // from class: com.bytedance.locallife.aweme.groupon.utils.JsonParseUtils.2
        /* JADX WARN: Type inference failed for: r0v26, types: [com.google.gson.JsonElement, java.lang.Integer] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Integer com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
            }
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = C345450DZk.LIZ[jsonTokenPeek.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            String strNextString = jsonReader.nextString();
                            if (((Boolean) C3150013x.LIZ.getValue()).booleanValue()) {
                                try {
                                    return Integer.valueOf(Integer.parseInt(strNextString));
                                } catch (NumberFormatException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.ut.JsonParseUtils$2", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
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
                        CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.ut.JsonParseUtils$2", "rea", "java/lang/NumberFormatException", ProfileManager.VERSION);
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

    public static Gson LIZ() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        TypeAdapter<Boolean> typeAdapter = LIZ;
        gsonBuilder.registerTypeAdapter(Boolean.class, typeAdapter);
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, typeAdapter);
        TypeAdapter<Integer> typeAdapter2 = LIZIZ;
        gsonBuilder.registerTypeAdapter(Integer.class, typeAdapter2);
        gsonBuilder.registerTypeAdapter(Integer.TYPE, typeAdapter2);
        gsonBuilder.setLenient();
        return gsonBuilder.create();
    }
}
