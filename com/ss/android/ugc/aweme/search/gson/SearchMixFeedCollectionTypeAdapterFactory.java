package com.ss.android.ugc.aweme.search.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes21.dex */
public final class SearchMixFeedCollectionTypeAdapterFactory implements TypeAdapterFactory {

    public static final class Adapter<E> extends TypeAdapter<Collection<E>> {
        public final TypeAdapter<E> LIZ;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            ArrayList arrayList = new ArrayList();
            jsonReader.beginArray();
            int i = 0;
            while (jsonReader.hasNext()) {
                E eCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ = this.LIZ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
                if (eCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ instanceof SearchMixFeed) {
                    BaseFlowFeed baseFlowFeed = (BaseFlowFeed) eCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___;
                    if (arrayList.isEmpty()) {
                        baseFlowFeed.getFeedType();
                    }
                }
                arrayList.add(eCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___);
                i++;
            }
            jsonReader.endArray();
            if (arrayList.isEmpty()) {
                return arrayList;
            }
            Iterator<E> it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof SearchMixFeed) {
                    ((SearchMixFeed) next).actualItemCount = i;
                }
            }
            return arrayList;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Object obj) {
            Collection collection = (Collection) obj;
            if (collection == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginArray();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.LIZ.write(jsonWriter, it.next());
            }
            jsonWriter.endArray();
        }

        public Adapter(Gson gson, TypeAdapter typeAdapter, Type type) {
            this.LIZ = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type collectionElementType = C$Gson$Types.getCollectionElementType(type, rawType);
        if (!SearchMixFeed.class.equals(collectionElementType)) {
            return null;
        }
        return new Adapter(gson, gson.getAdapter(TypeToken.get(collectionElementType)), collectionElementType);
    }
}
