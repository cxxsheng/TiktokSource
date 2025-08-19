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
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public final class PatchCollectionTypeAdapterFactory implements TypeAdapterFactory {

    public static final class Adapter<E> extends PatchTypeAdapter<Collection<E>> {
        public final Gson LIZ;
        public final TypeAdapter<Collection<E>> LIZIZ;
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
        public final Object apply(PatchTree patchTree, Object obj, Map map) throws NumberFormatException {
            Collection collection = (Collection) obj;
            if (collection instanceof List) {
                GsonPatchMerger.applyPatchToList(this.LIZ, patchTree, (List) collection, this.LIZJ, map);
                return collection;
            }
            ArrayList arrayList = new ArrayList(collection);
            GsonPatchMerger.applyPatchToList(this.LIZ, patchTree, arrayList, this.LIZJ, map);
            collection.clear();
            collection.addAll(arrayList);
            return collection;
        }

        public Adapter(Gson gson, TypeAdapter<Collection<E>> typeAdapter, TypeAdapter<E> typeAdapter2, Type type) {
            this.LIZ = gson;
            this.LIZIZ = typeAdapter;
            this.LIZJ = new PatchTypeAdapterWrapper(gson, typeAdapter2, type);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        Type collectionElementType = C$Gson$Types.getCollectionElementType(type, rawType);
        return new Adapter(gson, delegateAdapter, gson.getAdapter(TypeToken.get(collectionElementType)), collectionElementType);
    }
}
