package com.ss.android.ugc.aweme.search.sse.common;

import X.C1291250jb6;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SseBusinessDataTypeAdapterFactory implements TypeAdapterFactory {
    public final Map<String, SseBusinessDataType> dataTypeMap = new LinkedHashMap();

    public SseBusinessDataTypeAdapterFactory() {
        ServiceManager.get();
        Set<SseBusinessDataType> setCom_ss_android_ugc_aweme_search_sse_common_SseBusinessDataType = MonsterSingleTon.com_ss_android_ugc_aweme_search_sse_common_SseBusinessDataType(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_search_sse_common_SseBusinessDataType, "getServices(...)");
        for (SseBusinessDataType sseBusinessDataType : setCom_ss_android_ugc_aweme_search_sse_common_SseBusinessDataType) {
            this.dataTypeMap.put(sseBusinessDataType.getType(), sseBusinessDataType);
        }
    }

    private final void initTypeAdapters(Gson gson) {
        Iterator<SseBusinessDataType> it = this.dataTypeMap.values().iterator();
        while (it.hasNext()) {
            gson.getAdapter(it.next().getDataType());
        }
    }

    public static final class Adapter extends TypeAdapter<C1291250jb6> {
        public final Gson LIZ;
        public final Map<String, SseBusinessDataType> LIZIZ;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final C1291250jb6 com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader reader) {
            SseBusinessDataType sseBusinessDataType;
            Class<?> dataType;
            String string;
            Class<?> dataType2;
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            C1291250jb6 c1291250jb6 = new C1291250jb6();
            reader.beginObject();
            while (reader.hasNext()) {
                String strNextName = reader.nextName();
                if (Intrinsics.areEqual(strNextName, "type")) {
                    c1291250jb6.LIZLLL(Integer.valueOf(reader.nextInt()));
                } else if (Intrinsics.areEqual(strNextName, "data")) {
                    Integer numLIZIZ = c1291250jb6.LIZIZ();
                    if (numLIZIZ != null) {
                        string = numLIZIZ.toString();
                    } else {
                        string = null;
                    }
                    SseBusinessDataType sseBusinessDataType2 = this.LIZIZ.get(string);
                    if (sseBusinessDataType2 == null || (dataType2 = sseBusinessDataType2.getDataType()) == null) {
                        dataType2 = Object.class;
                    }
                    TypeAdapter adapter = this.LIZ.getAdapter(dataType2);
                    if (adapter != null) {
                        c1291250jb6.LIZJ(adapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(reader));
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("No TypeAdapter for data type ");
                        sb.append(string);
                        sb.append(". ");
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                } else {
                    reader.skipValue();
                }
            }
            if ((c1291250jb6.LIZ() instanceof LinkedTreeMap) && c1291250jb6.LIZIZ() != null && (sseBusinessDataType = this.LIZIZ.get(String.valueOf(c1291250jb6.LIZIZ()))) != null && (dataType = sseBusinessDataType.getDataType()) != null) {
                Gson gson = this.LIZ;
                c1291250jb6.LIZJ(GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, c1291250jb6.LIZ()), (Class) dataType));
            }
            reader.endObject();
            return c1291250jb6;
        }

        public Adapter(Gson gson, Map<String, SseBusinessDataType> dataTypeMap) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(dataTypeMap, "dataTypeMap");
            this.LIZ = gson;
            this.LIZIZ = dataTypeMap;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, C1291250jb6 c1291250jb6) throws IOException {
            C1291250jb6 c1291250jb62 = c1291250jb6;
            if (c1291250jb62 != null && jsonWriter != null) {
                jsonWriter.beginObject();
                jsonWriter.name("type");
                jsonWriter.value(c1291250jb62.LIZIZ());
                jsonWriter.name("data");
                if (c1291250jb62.LIZ() == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.jsonValue(GsonProtectorUtils.toJson(this.LIZ, c1291250jb62.LIZ()));
                }
                jsonWriter.endObject();
            }
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Class<? super T> rawType = typeToken.getRawType();
        Intrinsics.checkNotNullExpressionValue(rawType, "getRawType(...)");
        if (!C1291250jb6.class.isAssignableFrom(rawType)) {
            return null;
        }
        initTypeAdapters(gson);
        return new Adapter(gson, this.dataTypeMap);
    }
}
