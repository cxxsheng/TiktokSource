package com.ss.android.ugc.aweme.net;

import com.google.gson.Gson;
import com.google.gson.GsonKt;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.patch.PatchTree;
import com.google.gson.patch.PatchTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public final class CollectionTypeAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(final Gson gson, TypeToken<T> typeToken) {
        if (!Collection.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        final TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        return new PatchTypeAdapter<T>() { // from class: com.ss.android.ugc.aweme.net.CollectionTypeAdapterFactory.1
            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.Collection] */
            /* JADX WARN: Type inference failed for: r2v2, types: [T, java.util.ArrayList] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final T com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                ?? r2 = (T) ((Collection) delegateAdapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader));
                if (r2 instanceof ArrayList) {
                    ?? r22 = (T) ((ArrayList) r2);
                    for (int size = r22.size() - 1; size >= 0; size--) {
                        if (r22.get(size) == null) {
                            r22.remove(size);
                        }
                    }
                    return r22;
                }
                Iterator it = r2.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        it.remove();
                    }
                }
                return r2;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter jsonWriter, T t2) {
                if (t2 == null) {
                    jsonWriter.nullValue();
                } else {
                    delegateAdapter.write(jsonWriter, t2);
                }
            }

            @Override // com.google.gson.patch.PatchTypeAdapter
            public final T apply(PatchTree patchTree, T t2, Map<Object, Set<String>> map) {
                return (T) GsonKt.applyPatch(delegateAdapter, gson, patchTree, t2, map);
            }
        };
    }
}
