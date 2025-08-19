package com.ss.android.ugc.aweme.search.gson;

import X.C345490DZo;
import com.GlobalProxyLancet;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrgJSONObjectAdapter extends TypeAdapter<JSONObject> {
    static {
        new OrgJSONObjectAdapter();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final JSONObject com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        return C345490DZo.LIZIZ(reader);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(out, "out");
        if (jSONObject2 == null) {
            out.nullValue();
        } else {
            out.value(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
    }
}
