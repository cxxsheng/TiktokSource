package com.ss.android.ugc.aweme.miniluna.idl.type;

import X.C2188471AeA;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetMediaTypeAdapter extends TypeAdapter<NetMediaType> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final NetMediaType com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader jsonReader) {
        JsonToken jsonTokenPeek;
        if (jsonReader != null && (jsonTokenPeek = jsonReader.peek()) != null) {
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            if (Intrinsics.areEqual(strNextString, "jay_mv")) {
                return NetMediaType.MV;
            }
            NetMediaType.Companion.getClass();
            return C2188471AeA.LIZ(strNextString);
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, NetMediaType netMediaType) {
        NetMediaType netMediaType2 = netMediaType;
        if (netMediaType2 == null) {
            if (jsonWriter != null) {
                jsonWriter.nullValue();
            }
        } else {
            if (Intrinsics.areEqual(netMediaType2.getServerValue(), "jay_mv")) {
                netMediaType2 = NetMediaType.MV;
            }
            if (jsonWriter == null) {
                return;
            }
            jsonWriter.value(netMediaType2.getServerValue());
        }
    }
}
