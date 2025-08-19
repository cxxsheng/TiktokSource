package com.ss.android.ugc.aweme.follow.gson;

import X.C20135913jm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class FollowFeedCollectionTypeAdapterFactory implements TypeAdapterFactory {
    public static boolean a = false;
    public static boolean b = true;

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
            boolean z = FollowFeedCollectionTypeAdapterFactory.a;
            boolean z2 = false;
            while (jsonReader.hasNext()) {
                if (z && z2 && arrayList.size() >= 1) {
                    jsonReader.skipValue();
                } else {
                    E eCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ = this.LIZ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
                    if (eCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ instanceof FollowFeed) {
                        if (z && FollowFeedCollectionTypeAdapterFactory.b) {
                            FollowFeedCollectionTypeAdapterFactory.b = false;
                            C20135913jm.LIZ(((BaseFlowFeed) eCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___).getAweme());
                        }
                        z2 = true;
                    }
                    arrayList.add(eCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___);
                }
            }
            jsonReader.endArray();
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
        try {
            Type collectionElementType = C$Gson$Types.getCollectionElementType(type, rawType);
            if (!FollowFeed.class.equals(collectionElementType)) {
                return null;
            }
            return new Adapter(gson, gson.getAdapter(TypeToken.get(collectionElementType)), collectionElementType);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fo.gs.fol41", "c", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCollectionElementType() throwable: ");
            sb.append(th.getMessage());
            CrashlyticsWrapper.log("FollowFeedCollectionTypeAdapterFactory", StringBuilderCache.release(sb));
            return null;
        }
    }
}
