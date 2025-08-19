package com.bytedance.creativex.model.mapping;

import X.C637020Orx;
import X.InterfaceC701290RWa;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class OnlySerializableModelExtraAdapter extends TypeAdapter<HashMap<String, Serializable>> {
    public final Gson LIZ;
    public final InterfaceC701290RWa LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.gson.JsonElement, java.util.HashMap<java.lang.String, java.io.Serializable>] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final HashMap<String, Serializable> com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader reader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(reader);
        }
        Intrinsics.checkNotNullParameter(reader, "reader");
        HashMap<String, Serializable> map = new HashMap<>();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            InterfaceC701290RWa interfaceC701290RWa = this.LIZIZ;
            Intrinsics.checkNotNull(strNextName);
            Object objFromJson = GsonProtectorUtils.fromJson(this.LIZ, reader.nextString(), (Class<Object>) interfaceC701290RWa.get(strNextName));
            if (objFromJson == null) {
                map.put(strNextName, objFromJson);
            } else if (objFromJson instanceof Serializable) {
                map.put(strNextName, objFromJson);
            } else {
                "type not supported yet".toString();
                throw new IllegalStateException("type not supported yet");
            }
        }
        reader.endObject();
        return map;
    }

    public OnlySerializableModelExtraAdapter(Gson gson, C637020Orx mapping) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        this.LIZ = gson;
        this.LIZIZ = mapping;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, HashMap<String, Serializable> map) {
        HashMap<String, Serializable> map2 = map;
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(map2, "map");
        out.beginObject();
        for (Map.Entry<String, Serializable> entry : map2.entrySet()) {
            String key = entry.getKey();
            Serializable value = entry.getValue();
            Class<?> cls = this.LIZIZ.get(key);
            out.name(key);
            out.value(GsonProtectorUtils.toJson(this.LIZ, value, cls));
        }
        out.endObject();
    }
}
