package com.ss.android.ugc.aweme.search.gson;

import X.C227500nW;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SearchDynamicPatchTypeAdapterFactory implements TypeAdapterFactory {

    public static final class Adapter extends TypeAdapter<DynamicPatch> {
        public final Gson LIZ;
        public final TypeAdapter<DynamicPatch> LIZIZ;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final DynamicPatch com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader reader) {
            List<JsonElement> awemeListElement;
            Object objFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            DynamicPatch dynamicPatchCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ = this.LIZIZ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(reader);
            if (C227500nW.LIZ && (awemeListElement = dynamicPatchCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___.getAwemeListElement()) != null) {
                ArrayList arrayList = new ArrayList();
                for (JsonElement jsonElement : awemeListElement) {
                    if (jsonElement != null && (objFromJson = GsonProtectorUtils.fromJson(this.LIZ, jsonElement, (Class<Object>) Aweme.class)) != null) {
                        arrayList.add(objFromJson);
                    }
                }
                dynamicPatchCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___.setAwemeList(arrayList);
                dynamicPatchCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___.setAwemeListElement(null);
            }
            return dynamicPatchCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___;
        }

        public Adapter(Gson gson, TypeAdapter<DynamicPatch> backupAdapter) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(backupAdapter, "backupAdapter");
            this.LIZ = gson;
            this.LIZIZ = backupAdapter;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter out, DynamicPatch dynamicPatch) {
            Intrinsics.checkNotNullParameter(out, "out");
            if (dynamicPatch == null) {
                out.nullValue();
            } else {
                this.LIZIZ.write(out, dynamicPatch);
            }
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Class<? super T> rawType = typeToken.getRawType();
        Intrinsics.checkNotNullExpressionValue(rawType, "getRawType(...)");
        if (!DynamicPatch.class.isAssignableFrom(rawType)) {
            return null;
        }
        TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        Intrinsics.checkNotNull(delegateAdapter, "null cannot be cast to non-null type com.google.gson.TypeAdapter<com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch>");
        return new Adapter(gson, delegateAdapter);
    }
}
