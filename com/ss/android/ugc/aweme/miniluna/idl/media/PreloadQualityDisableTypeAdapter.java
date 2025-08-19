package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PreloadQualityDisableTypeAdapter extends TypeAdapter<PreloadQualityDisableType> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final PreloadQualityDisableType com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader jsonReader) {
        JsonToken jsonTokenPeek;
        if (jsonReader != null && (jsonTokenPeek = jsonReader.peek()) != null) {
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
            } else {
                String strNextString = jsonReader.nextString();
                PreloadQualityDisableType.Companion.getClass();
                for (PreloadQualityDisableType preloadQualityDisableType : PreloadQualityDisableType.values()) {
                    if (Intrinsics.areEqual(preloadQualityDisableType.getValue(), strNextString)) {
                        return preloadQualityDisableType;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, PreloadQualityDisableType preloadQualityDisableType) {
        PreloadQualityDisableType preloadQualityDisableType2 = preloadQualityDisableType;
        if (preloadQualityDisableType2 == null) {
            if (jsonWriter != null) {
                jsonWriter.nullValue();
            }
        } else {
            if (jsonWriter == null) {
                return;
            }
            jsonWriter.value(preloadQualityDisableType2.getValue());
        }
    }
}
