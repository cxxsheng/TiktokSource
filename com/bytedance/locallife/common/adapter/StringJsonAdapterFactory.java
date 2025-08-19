package com.bytedance.locallife.common.adapter;

import X.C1291030jak;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;

/* loaded from: classes21.dex */
public class StringJsonAdapterFactory implements TypeAdapterFactory {

    public static class Adapter<T> extends TypeAdapter<T> {
        public final Gson LIZ;
        public final TypeToken<T> LIZIZ;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
            }
            int i = C1291030jak.LIZ[jsonReader.peek().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return GsonProtectorUtils.fromJson(this.LIZ, jsonReader, this.LIZIZ.getType());
                }
                return GsonProtectorUtils.fromJson(this.LIZ, jsonReader.nextString(), this.LIZIZ.getType());
            }
            jsonReader.nextNull();
            return null;
        }

        public Adapter(Gson gson, TypeToken<T> typeToken) {
            this.LIZ = gson;
            this.LIZIZ = typeToken;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, T t2) {
            jsonWriter.value(GsonProtectorUtils.toJson(this.LIZ, t2));
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        return new Adapter(gson, typeToken);
    }
}
