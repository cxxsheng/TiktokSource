package com.ss.android.ugc.dynamic.network.adapter;

import X.C0DZK;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class StringToActivityInfoFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        return new TypeAdapter<T>() { // from class: com.ss.android.ugc.dynamic.network.adapter.StringToActivityInfoFactory.create.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final T com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader reader) {
                int i;
                Intrinsics.checkNotNullParameter(reader, "reader");
                JsonToken jsonTokenPeek = reader.peek();
                if (jsonTokenPeek == null) {
                    i = -1;
                } else {
                    i = C0DZK.LIZ[jsonTokenPeek.ordinal()];
                }
                if (i != 1) {
                    if (i == 2) {
                        T t2 = (T) GsonProtectorUtils.fromJson(gson, reader, type.getType());
                        Intrinsics.checkNotNullExpressionValue(t2, "fromJson(...)");
                        return t2;
                    }
                    throw new IllegalArgumentException();
                }
                T t3 = (T) GsonProtectorUtils.fromJson(gson, reader.nextString(), type.getType());
                Intrinsics.checkNotNullExpressionValue(t3, "fromJson(...)");
                return t3;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter out, T value) throws IOException {
                Intrinsics.checkNotNullParameter(out, "out");
                Intrinsics.checkNotNullParameter(value, "value");
                out.jsonValue(GsonProtectorUtils.toJson(gson, value));
            }
        };
    }
}
