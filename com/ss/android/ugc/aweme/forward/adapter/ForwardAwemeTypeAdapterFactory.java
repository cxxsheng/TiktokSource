package com.ss.android.ugc.aweme.forward.adapter;

import X.C1093580eSH;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ForwardAwemeTypeAdapterFactory implements TypeAdapterFactory {

    /* loaded from: classes49.dex */
    public static final class AwemeTypeAdapter<T> extends TypeAdapter<T> {
        public final TypeAdapter<T> LIZ;

        public AwemeTypeAdapter(TypeAdapter<T> delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.LIZ = delegate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final T com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader reader) {
            ?? r3;
            Video video;
            int width;
            Intrinsics.checkNotNullParameter(reader, "reader");
            T tCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = this.LIZ.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(reader);
            if (!(tCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ instanceof Aweme) || (r3 = (T) ((Aweme) tCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___)) == 0) {
                return null;
            }
            if (C1093580eSH.LIZIZ.getCommonService().LIZIZ(r3) && (video = r3.getVideo()) != null) {
                Video video2 = r3.getVideo();
                if (video2 != null) {
                    width = video2.getWidth();
                } else {
                    width = LivePhotoEditExperiments.DEFAULT;
                }
                video.setHeight((int) ((width * 4.0f) / 3.0f));
            }
            return r3;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter out, T t2) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.LIZ.write(out, t2);
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Aweme.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, type);
        Intrinsics.checkNotNullExpressionValue(delegateAdapter, "getDelegateAdapter(...)");
        return new AwemeTypeAdapter(delegateAdapter);
    }
}
