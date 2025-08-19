package com.ss.android.ugc.aweme.utils;

import X.C09E0;
import X.C1290940jab;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes20.dex */
public class LiveStringJsonAdapterFactory implements TypeAdapterFactory {

    /* loaded from: classes21.dex */
    public static class Adapter<T> extends TypeAdapter<T> {
        public final Gson LIZ;
        public final TypeToken<T> LIZIZ;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final T com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
            int i = C1290940jab.LIZ[jsonReader.peek().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return (T) GsonProtectorUtils.fromJson(this.LIZ, jsonReader, this.LIZIZ.getType());
                }
                return (T) GsonProtectorUtils.fromJson(C09E0.LIZ(), jsonReader.nextString(), this.LIZIZ.getType());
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
