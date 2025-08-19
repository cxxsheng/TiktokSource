package com.ss.android.ugc.aweme.json;

import X.C1290730jaG;
import X.C345510DZq;
import Y.AComparatorS80S0000000_27;
import androidx.core.util.Pair;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class JsonElementSortNameTypeAdapter extends TypeAdapter<JsonElement> {
    public static final AComparatorS80S0000000_27 LIZ = new AComparatorS80S0000000_27(20);
    public static final JsonElementSortNameTypeAdapter INSTANCE = new JsonElementSortNameTypeAdapter();

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public JsonElement com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
        switch (C345510DZq.LIZ[jsonReader.peek().ordinal()]) {
            case 1:
                return new JsonPrimitive(jsonReader.nextString());
            case 2:
                return new JsonPrimitive((Number) new LazilyParsedNumber(jsonReader.nextString()));
            case 3:
                return new JsonPrimitive(Boolean.valueOf(jsonReader.nextBoolean()));
            case 4:
                jsonReader.nextNull();
                return JsonNull.INSTANCE;
            case 5:
                JsonArray jsonArray = new JsonArray();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonArray.add(com_google_gson_Gson$5__read$___twin___(jsonReader));
                }
                jsonReader.endArray();
                return jsonArray;
            case 6:
                JsonObject jsonObject = new JsonObject();
                jsonReader.beginObject();
                if (jsonReader instanceof C1290730jaG) {
                    ArrayList arrayList = new ArrayList();
                    while (jsonReader.hasNext()) {
                        arrayList.add(new Pair(jsonReader.nextName(), com_google_gson_Gson$5__read$___twin___(jsonReader)));
                    }
                    Collections.sort(arrayList, LIZ);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        jsonObject.add((String) pair.first, (JsonElement) pair.second);
                    }
                } else {
                    while (jsonReader.hasNext()) {
                        jsonObject.add(jsonReader.nextName(), com_google_gson_Gson$5__read$___twin___(jsonReader));
                    }
                }
                jsonReader.endObject();
                return jsonObject;
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, JsonElement jsonElement) {
        throw new UnsupportedOperationException("write error");
    }
}
