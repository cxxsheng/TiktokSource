package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.GsonKt;
import com.google.gson.TypeAdapter;
import com.google.gson.patch.PatchTree;
import com.google.gson.patch.PatchTypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public class PatchTypeAdapterWrapper<T> extends PatchTypeAdapter<T> {
    public final TypeAdapter<T> elementTypeAdapter;
    public final Gson gson;
    public final TypeAdapter<T> wrapperTypeAdapter;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
        return com_google_gson_internal_bind_PatchTypeAdapterWrapper_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
    }

    public T com_google_gson_internal_bind_PatchTypeAdapterWrapper__read$___twin___(JsonReader jsonReader) {
        return this.wrapperTypeAdapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t2) {
        this.wrapperTypeAdapter.write(jsonWriter, t2);
    }

    public static Object com_google_gson_internal_bind_PatchTypeAdapterWrapper_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(PatchTypeAdapterWrapper patchTypeAdapterWrapper, JsonReader jsonReader) {
        if (patchTypeAdapterWrapper == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }
        return patchTypeAdapterWrapper.com_google_gson_internal_bind_PatchTypeAdapterWrapper__read$___twin___(jsonReader);
    }

    public PatchTypeAdapterWrapper(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.gson = gson;
        this.elementTypeAdapter = typeAdapter;
        this.wrapperTypeAdapter = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
    }

    @Override // com.google.gson.patch.PatchTypeAdapter
    public T apply(PatchTree patchTree, T t2, Map<Object, Set<String>> map) {
        return (T) GsonKt.applyPatch(this.elementTypeAdapter, this.gson, patchTree, t2, map);
    }
}
