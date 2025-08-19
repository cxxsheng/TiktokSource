package com.ss.android.ugc.aweme.miniluna.idl.type;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetLyricTypeAdapter extends TypeAdapter<NetLyricType> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final NetLyricType com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader jsonReader) {
        JsonToken jsonTokenPeek;
        if (jsonReader != null && (jsonTokenPeek = jsonReader.peek()) != null) {
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
            } else {
                String strNextString = jsonReader.nextString();
                NetLyricType.Companion.getClass();
                for (NetLyricType netLyricType : NetLyricType.values()) {
                    if (Intrinsics.areEqual(netLyricType.getValue(), strNextString)) {
                        return netLyricType;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, NetLyricType netLyricType) {
        NetLyricType netLyricType2 = netLyricType;
        if (netLyricType2 == null) {
            if (jsonWriter != null) {
                jsonWriter.nullValue();
            }
        } else {
            if (jsonWriter == null) {
                return;
            }
            jsonWriter.value(netLyricType2.getValue());
        }
    }
}
