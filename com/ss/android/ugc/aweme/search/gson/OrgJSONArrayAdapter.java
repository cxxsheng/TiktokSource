package com.ss.android.ugc.aweme.search.gson;

import X.C345490DZo;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes53.dex */
public final class OrgJSONArrayAdapter extends TypeAdapter<JSONArray> {
    static {
        new OrgJSONArrayAdapter();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final JSONArray com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        return C345490DZo.LIZ(reader);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, JSONArray jSONArray) {
        JSONArray jSONArray2 = jSONArray;
        Intrinsics.checkNotNullParameter(out, "out");
        if (jSONArray2 == null) {
            out.nullValue();
        } else {
            out.value(jSONArray2.toString());
        }
    }
}
