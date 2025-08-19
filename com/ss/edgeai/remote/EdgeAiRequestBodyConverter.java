package com.ss.edgeai.remote;

import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* loaded from: classes21.dex */
public final class EdgeAiRequestBodyConverter<T> implements Converter<T, TypedOutput> {
    public final TypeAdapter<T> adapter;
    public final Gson gson;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.retrofit2.Converter
    public /* bridge */ /* synthetic */ TypedOutput convert(Object obj) {
        return convert((EdgeAiRequestBodyConverter<T>) obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.retrofit2.Converter
    public TypedOutput convert(T t2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        JsonWriter jsonWriterNewJsonWriter = this.gson.newJsonWriter(new OutputStreamWriter(byteArrayOutputStream, Charset.forName("UTF-8")));
        this.adapter.write(jsonWriterNewJsonWriter, t2);
        jsonWriterNewJsonWriter.close();
        return new TypedByteArray("application/json; charset=UTF-8", byteArrayOutputStream.toByteArray(), new String[0]);
    }

    public EdgeAiRequestBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.gson = gson;
        this.adapter = typeAdapter;
    }
}
