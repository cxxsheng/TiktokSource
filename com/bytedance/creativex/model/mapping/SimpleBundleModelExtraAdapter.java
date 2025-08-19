package com.bytedance.creativex.model.mapping;

import X.C637020Orx;
import X.InterfaceC701290RWa;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.Serializable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SimpleBundleModelExtraAdapter extends TypeAdapter<Bundle> {
    public final Gson LIZ;
    public final InterfaceC701290RWa LIZIZ;

    /* JADX WARN: Type inference failed for: r3v1, types: [android.os.Bundle, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Bundle com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader reader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(reader);
        }
        Intrinsics.checkNotNullParameter(reader, "reader");
        Bundle bundle = new Bundle(SimpleBundleModelExtraAdapter.class.getClassLoader());
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            InterfaceC701290RWa interfaceC701290RWa = this.LIZIZ;
            Intrinsics.checkNotNull(strNextName);
            Object objFromJson = GsonProtectorUtils.fromJson(this.LIZ, reader.nextString(), (Class<Object>) interfaceC701290RWa.get(strNextName));
            if (objFromJson == null) {
                bundle.putSerializable(strNextName, null);
            } else if (objFromJson instanceof Parcelable) {
                bundle.putParcelable(strNextName, (Parcelable) objFromJson);
            } else if (objFromJson instanceof Serializable) {
                bundle.putSerializable(strNextName, (Serializable) objFromJson);
            } else if (objFromJson instanceof Byte) {
                bundle.putByte(strNextName, ((Number) objFromJson).byteValue());
            } else if (objFromJson instanceof Character) {
                bundle.putChar(strNextName, ((Character) objFromJson).charValue());
            } else if (objFromJson instanceof Boolean) {
                bundle.putBoolean(strNextName, ((Boolean) objFromJson).booleanValue());
            } else if (objFromJson instanceof Integer) {
                bundle.putInt(strNextName, ((Number) objFromJson).intValue());
            } else if (objFromJson instanceof Short) {
                bundle.putShort(strNextName, ((Number) objFromJson).shortValue());
            } else if (objFromJson instanceof Long) {
                bundle.putLong(strNextName, ((Number) objFromJson).longValue());
            } else if (objFromJson instanceof Float) {
                bundle.putFloat(strNextName, ((Number) objFromJson).floatValue());
            } else if (objFromJson instanceof Double) {
                bundle.putDouble(strNextName, ((Number) objFromJson).doubleValue());
            } else if (objFromJson instanceof String) {
                bundle.putString(strNextName, (String) objFromJson);
            } else {
                "type not supported yet".toString();
                throw new IllegalStateException("type not supported yet");
            }
        }
        reader.endObject();
        return bundle;
    }

    public SimpleBundleModelExtraAdapter(Gson gson, C637020Orx mapping) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        this.LIZ = gson;
        this.LIZIZ = mapping;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, Bundle bundle) {
        Bundle bundle2 = bundle;
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(bundle2, "bundle");
        out.beginObject();
        if (bundle2.getClassLoader() == null) {
            bundle2.setClassLoader(SimpleBundleModelExtraAdapter.class.getClassLoader());
        }
        Set<String> setKeySet = bundle2.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            InterfaceC701290RWa interfaceC701290RWa = this.LIZIZ;
            Intrinsics.checkNotNull(str);
            Class<?> cls = interfaceC701290RWa.get(str);
            Object obj = bundle2.get(str);
            out.name(str);
            out.value(GsonProtectorUtils.toJson(this.LIZ, obj, cls));
        }
        out.endObject();
    }
}
