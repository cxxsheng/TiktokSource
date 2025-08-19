package com.ss.android.ugc.aweme.filter.repository.internal.filterbox;

import X.C345890DaS;
import X.C345900DaT;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FilterBoxEffectNetListResponseTypeAdapter implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(type.getRawType(), C345900DaT.class)) {
            return null;
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new FilterEffectTypeAdapterFactory());
        final TypeAdapter<T> adapter = gsonBuilder.create().getAdapter(C345890DaS.class);
        return new TypeAdapter<T>() { // from class: com.ss.android.ugc.aweme.filter.repository.internal.filterbox.FilterBoxEffectNetListResponseTypeAdapter.create.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final T com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
                return (T) adapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter jsonWriter, T t2) {
                TypeAdapter<C345890DaS> typeAdapter = adapter;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.filter.repository.internal.filterbox.FilterBoxEffectNetListResponse2");
                typeAdapter.write(jsonWriter, t2);
            }
        };
    }
}
