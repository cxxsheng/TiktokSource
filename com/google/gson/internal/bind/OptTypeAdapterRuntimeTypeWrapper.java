package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.OptReflectiveTypeAdapterFactoryV2;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes21.dex */
public final class OptTypeAdapterRuntimeTypeWrapper {
    public static Type getRuntimeTypeIfMoreSpecific(Type type, Object obj) {
        if (obj != null) {
            if (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) {
                return obj.getClass();
            }
            return type;
        }
        return type;
    }

    public static void write(Gson gson, TypeAdapter typeAdapter, Type type, JsonWriter jsonWriter, Object obj) {
        Type runtimeTypeIfMoreSpecific = getRuntimeTypeIfMoreSpecific(type, obj);
        if (runtimeTypeIfMoreSpecific != type) {
            TypeAdapter adapter = gson.getAdapter(TypeToken.get(runtimeTypeIfMoreSpecific));
            if ((!(adapter instanceof ReflectiveTypeAdapterFactory.Adapter) && !(adapter instanceof OptReflectiveTypeAdapterFactory.Adapter) && !(adapter instanceof OptReflectiveTypeAdapterFactoryV2.Adapter)) || (typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter) || (typeAdapter instanceof OptReflectiveTypeAdapterFactory.Adapter) || (typeAdapter instanceof OptReflectiveTypeAdapterFactoryV2.Adapter)) {
                typeAdapter = adapter;
            }
        }
        typeAdapter.write(jsonWriter, obj);
    }
}
