package com.squareup.wire;

import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import okio.ByteString;

/* loaded from: classes21.dex */
public class ByteStringTypeAdapter extends TypeAdapter<ByteString> {
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, okio.ByteString] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public /* bridge */ /* synthetic */ ByteString com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
        return com_squareup_wire_ByteStringTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public ByteString com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        return ByteString.decodeBase64(jsonReader.nextString());
    }

    public static Object com_squareup_wire_ByteStringTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(ByteStringTypeAdapter byteStringTypeAdapter, JsonReader jsonReader) {
        if (byteStringTypeAdapter == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
        }
        return byteStringTypeAdapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, ByteString byteString) {
        if (byteString == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.value(byteString.base64());
        }
    }
}
