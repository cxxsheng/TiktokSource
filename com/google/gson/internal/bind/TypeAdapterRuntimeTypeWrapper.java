package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes21.dex */
public final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {
    public final Gson context;
    public final TypeAdapter<T> delegate;
    public final Type type;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        return com_google_gson_internal_bind_TypeAdapterRuntimeTypeWrapper_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) {
        com_google_gson_internal_bind_TypeAdapterRuntimeTypeWrapper_com_ss_android_ugc_aweme_lancet_GsonOptLancet_write(this, jsonWriter, obj);
    }

    public T com_google_gson_internal_bind_TypeAdapterRuntimeTypeWrapper__read$___twin___(JsonReader jsonReader) {
        return this.delegate.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
    }

    public static Object com_google_gson_internal_bind_TypeAdapterRuntimeTypeWrapper_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(TypeAdapterRuntimeTypeWrapper typeAdapterRuntimeTypeWrapper, JsonReader jsonReader) {
        if (typeAdapterRuntimeTypeWrapper == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
        }
        return typeAdapterRuntimeTypeWrapper.com_google_gson_internal_bind_TypeAdapterRuntimeTypeWrapper__read$___twin___(jsonReader);
    }

    private Type getRuntimeTypeIfMoreSpecific(Type type, Object obj) {
        if (obj != null) {
            if (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) {
                return obj.getClass();
            }
            return type;
        }
        return type;
    }

    public void com_google_gson_internal_bind_TypeAdapterRuntimeTypeWrapper__write$___twin___(JsonWriter jsonWriter, T t2) {
        TypeAdapter adapter = this.delegate;
        Type runtimeTypeIfMoreSpecific = getRuntimeTypeIfMoreSpecific(this.type, t2);
        if (runtimeTypeIfMoreSpecific != this.type) {
            adapter = this.context.getAdapter(TypeToken.get(runtimeTypeIfMoreSpecific));
            if (adapter instanceof ReflectiveTypeAdapterFactory.Adapter) {
                TypeAdapter typeAdapter = this.delegate;
                if (!(typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter)) {
                    adapter = typeAdapter;
                }
            }
        }
        adapter.write(jsonWriter, t2);
    }

    public TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.context = gson;
        this.delegate = typeAdapter;
        this.type = type;
    }

    public static void com_google_gson_internal_bind_TypeAdapterRuntimeTypeWrapper_com_ss_android_ugc_aweme_lancet_GsonOptLancet_write(TypeAdapterRuntimeTypeWrapper typeAdapterRuntimeTypeWrapper, JsonWriter jsonWriter, Object obj) {
        OptTypeAdapterRuntimeTypeWrapper.write(typeAdapterRuntimeTypeWrapper.context, typeAdapterRuntimeTypeWrapper.delegate, typeAdapterRuntimeTypeWrapper.type, jsonWriter, obj);
    }
}
