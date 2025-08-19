package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import com.ss.android.ugc.aweme.lancet.GsonOptLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {
    public static final TypeAdapterFactory FACTORY = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            Type type = typeToken.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type arrayComponentType = C$Gson$Types.getArrayComponentType(type);
            return new ArrayTypeAdapter(gson, gson.getAdapter(TypeToken.get(arrayComponentType)), C$Gson$Types.getRawType(arrayComponentType));
        }
    };
    public final Class<E> componentType;
    public final TypeAdapter<E> componentTypeAdapter;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        return com_google_gson_internal_bind_ArrayTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
    }

    public Object com_google_gson_internal_bind_ArrayTypeAdapter__read$___twin___(JsonReader jsonReader) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(this.componentTypeAdapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader));
        }
        jsonReader.endArray();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.componentType, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    public static Object com_google_gson_internal_bind_ArrayTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(ArrayTypeAdapter arrayTypeAdapter, JsonReader jsonReader) {
        if (arrayTypeAdapter == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
        }
        return com_google_gson_internal_bind_ArrayTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read(arrayTypeAdapter, jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.componentTypeAdapter.write(jsonWriter, Array.get(obj, i));
        }
        jsonWriter.endArray();
    }

    public static Object com_google_gson_internal_bind_ArrayTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read(ArrayTypeAdapter arrayTypeAdapter, JsonReader jsonReader) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return arrayTypeAdapter.com_google_gson_internal_bind_ArrayTypeAdapter__read$___twin___(jsonReader);
        }
        if (!GsonOptLancet.sIsOpenNormalOpt) {
            return arrayTypeAdapter.com_google_gson_internal_bind_ArrayTypeAdapter__read$___twin___(jsonReader);
        }
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(arrayTypeAdapter.componentTypeAdapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader));
        }
        jsonReader.endArray();
        int size = arrayList.size();
        Class<E> cls = arrayTypeAdapter.componentType;
        if (cls.isPrimitive()) {
            Object objNewInstance = Array.newInstance((Class<?>) cls, size);
            for (int i = 0; i < size; i++) {
                Array.set(objNewInstance, i, arrayList.get(i));
            }
            return objNewInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
    }

    public ArrayTypeAdapter(Gson gson, TypeAdapter<E> typeAdapter, Class<E> cls) {
        this.componentTypeAdapter = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, cls);
        this.componentType = cls;
    }
}
