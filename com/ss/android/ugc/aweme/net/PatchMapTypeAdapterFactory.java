package com.ss.android.ugc.aweme.net;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.bind.PatchTypeAdapterWrapper;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.patch.GsonPatchMerger;
import com.google.gson.patch.PatchTree;
import com.google.gson.patch.PatchTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Type;
import java.util.Map;

/* loaded from: classes21.dex */
public class PatchMapTypeAdapterFactory implements TypeAdapterFactory {

    public final class Adapter<K, V> extends PatchTypeAdapter<Map<K, V>> {
        public final Gson LIZ;
        public final TypeAdapter<Map<K, V>> LIZIZ;
        public final PatchTypeAdapterWrapper LIZJ;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            return this.LIZIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Object obj) {
            this.LIZIZ.write(jsonWriter, obj);
        }

        @Override // com.google.gson.patch.PatchTypeAdapter
        public final Object apply(PatchTree patchTree, Object obj, Map map) {
            Map map2 = (Map) obj;
            GsonPatchMerger.applyPatchToMap(this.LIZ, patchTree, map2, this.LIZJ, map);
            return map2;
        }

        public Adapter(Gson gson, Type type, TypeAdapter typeAdapter, Type type2, TypeAdapter typeAdapter2, TypeAdapter typeAdapter3) {
            this.LIZ = gson;
            this.LIZIZ = typeAdapter3;
            new PatchTypeAdapterWrapper(gson, typeAdapter, type);
            this.LIZJ = new PatchTypeAdapterWrapper(gson, typeAdapter2, type2);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        TypeAdapter<Boolean> adapter;
        Type type = typeToken.getType();
        if (!Map.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        Type[] mapKeyAndValueTypes = C$Gson$Types.getMapKeyAndValueTypes(type, C$Gson$Types.getRawType(type));
        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        Type type2 = mapKeyAndValueTypes[0];
        if (type2 != Boolean.TYPE && type2 != Boolean.class) {
            adapter = gson.getAdapter(TypeToken.get(type2));
        } else {
            adapter = TypeAdapters.BOOLEAN_AS_STRING;
        }
        return new Adapter(gson, mapKeyAndValueTypes[0], adapter, mapKeyAndValueTypes[1], gson.getAdapter(TypeToken.get(mapKeyAndValueTypes[1])), delegateAdapter);
    }
}
