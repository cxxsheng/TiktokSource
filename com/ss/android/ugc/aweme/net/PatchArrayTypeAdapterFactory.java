package com.ss.android.ugc.aweme.net;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.bind.PatchTypeAdapterWrapper;
import com.google.gson.patch.GsonPatchMerger;
import com.google.gson.patch.PatchTree;
import com.google.gson.patch.PatchTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public final class PatchArrayTypeAdapterFactory implements TypeAdapterFactory {

    public static final class Adapter<E> extends PatchTypeAdapter<Object> {
        public final Gson LIZ;
        public final TypeAdapter<Object> LIZIZ;
        public final PatchTypeAdapterWrapper LIZJ;
        public final Class<E> LIZLLL;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            return this.LIZIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Object obj) {
            this.LIZIZ.write(jsonWriter, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.patch.PatchTypeAdapter
        public final Object apply(PatchTree patchTree, Object obj, Map<Object, Set<String>> map) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
            ArrayList arrayList = new ArrayList();
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                arrayList.add(Array.get(obj, i));
            }
            GsonPatchMerger.applyPatchToList(this.LIZ, patchTree, arrayList, this.LIZJ, map);
            int size = arrayList.size();
            Object objNewInstance = Array.newInstance((Class<?>) this.LIZLLL, size);
            for (int i2 = 0; i2 < size; i2++) {
                Array.set(objNewInstance, i2, arrayList.get(i2));
            }
            return objNewInstance;
        }

        public Adapter(Gson gson, TypeAdapter<Object> typeAdapter, TypeAdapter<E> typeAdapter2, Class<E> cls) {
            this.LIZ = gson;
            this.LIZIZ = typeAdapter;
            this.LIZLLL = cls;
            this.LIZJ = new PatchTypeAdapterWrapper(gson, typeAdapter2, cls);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
            return null;
        }
        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        Type arrayComponentType = C$Gson$Types.getArrayComponentType(type);
        return new Adapter(gson, delegateAdapter, gson.getAdapter(TypeToken.get(arrayComponentType)), C$Gson$Types.getRawType(arrayComponentType));
    }
}
