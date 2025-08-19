package com.ss.android.ugc.aweme.familiar.performance.gson;

import X.C1024450cem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.familiar.performance.exp.FamiliarFirstFrameDurationOptExp;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class FamiliarFeedCollectionTypeAdapterFactory implements TypeAdapterFactory {
    public static boolean a;
    public static boolean b;
    public static int c;

    static {
        int i = 1;
        if ((FamiliarFirstFrameDurationOptExp.LIZ() & 8) == 0) {
            i = 4;
        }
        c = i;
    }

    public static final class Adapter<E> extends TypeAdapter<Collection<E>> {
        public final FamiliarTypeAdapterRuntimeTypeWrapper LIZ;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            ArrayList arrayList = new ArrayList();
            jsonReader.beginArray();
            boolean z = FamiliarFeedCollectionTypeAdapterFactory.a;
            int i = 0;
            boolean z2 = false;
            while (jsonReader.hasNext()) {
                i++;
                if (StoryExpService.INSTANCE.isNewStoryListEnable()) {
                    arrayList.add(this.LIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader));
                } else if (z && z2 && arrayList.size() >= FamiliarFeedCollectionTypeAdapterFactory.c) {
                    jsonReader.skipValue();
                    FamiliarFeedCollectionTypeAdapterFactory.b = true;
                } else {
                    T tCom_google_gson_DefaultDateTypeAdapter__read$___twin___ = this.LIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
                    if (tCom_google_gson_DefaultDateTypeAdapter__read$___twin___ instanceof FamiliarFeed) {
                        z2 = true;
                    }
                    arrayList.add(tCom_google_gson_DefaultDateTypeAdapter__read$___twin___);
                }
            }
            if (z && z2 && i == 3 && !StoryExpService.INSTANCE.isNewStoryListEnable()) {
                C1024450cem.LIZIZ = true;
            }
            jsonReader.endArray();
            FamiliarFeedCollectionTypeAdapterFactory.a = false;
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
            this.LIZ = new FamiliarTypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        try {
            Type collectionElementType = C$Gson$Types.getCollectionElementType(type, rawType);
            if (!FamiliarFeed.class.equals(collectionElementType)) {
                return null;
            }
            return new Adapter(gson, gson.getAdapter(TypeToken.get(collectionElementType)), collectionElementType);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.pe.gs.fam18", "c", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
