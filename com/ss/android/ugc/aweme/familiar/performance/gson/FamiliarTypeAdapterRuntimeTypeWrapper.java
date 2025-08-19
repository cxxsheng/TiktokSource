package com.ss.android.ugc.aweme.familiar.performance.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes21.dex */
public final class FamiliarTypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {
    public final Gson LIZ;
    public final TypeAdapter<T> LIZIZ;
    public final Type LIZJ;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final T com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
        return this.LIZIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, T t2) {
        TypeAdapter adapter = this.LIZIZ;
        Type type = this.LIZJ;
        if (t2 != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t2.getClass();
        }
        if (type != this.LIZJ) {
            adapter = this.LIZ.getAdapter(TypeToken.get(type));
            if (adapter instanceof ReflectiveTypeAdapterFactory.Adapter) {
                TypeAdapter typeAdapter = this.LIZIZ;
                if (!(typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter)) {
                    adapter = typeAdapter;
                }
            }
        }
        adapter.write(jsonWriter, t2);
    }

    public FamiliarTypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.LIZ = gson;
        this.LIZIZ = typeAdapter;
        this.LIZJ = type;
    }
}
