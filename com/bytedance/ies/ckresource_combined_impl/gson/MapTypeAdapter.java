package com.bytedance.ies.ckresource_combined_impl.gson;

import X.C0DZT;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.ArrayList;

/* loaded from: classes53.dex */
public class MapTypeAdapter extends TypeAdapter<Object> {
    public final TypeAdapter<Object> LIZ = new Gson().getAdapter(Object.class);

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }
        return LIZ(jsonReader);
    }

    public final Object LIZ(JsonReader jsonReader) {
        switch (C0DZT.LIZ[jsonReader.peek().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    arrayList.add(com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader));
                }
                jsonReader.endArray();
                return arrayList;
            case 2:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    linkedTreeMap.put(jsonReader.nextName(), com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader));
                }
                jsonReader.endObject();
                return linkedTreeMap;
            case 3:
                return jsonReader.nextString();
            case 4:
                String strNextString = jsonReader.nextString();
                if (!strNextString.contains(".") && !strNextString.contains("e") && !strNextString.contains("E")) {
                    if (Long.parseLong(strNextString) <= 2147483647L) {
                        return Integer.valueOf(Integer.parseInt(strNextString));
                    }
                    return Long.valueOf(Long.parseLong(strNextString));
                }
                return Double.valueOf(Double.parseDouble(strNextString));
            case 5:
                return Boolean.valueOf(jsonReader.nextBoolean());
            case 6:
                jsonReader.nextNull();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) {
        this.LIZ.write(jsonWriter, obj);
    }
}
