package com.ss.edgeai.remote;

import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* loaded from: classes21.dex */
public final class EdgeAiConverterFactory extends Converter.Factory {
    public final Gson gson;

    public static EdgeAiConverterFactory create() {
        return create(new Gson());
    }

    public static EdgeAiConverterFactory create(Gson gson) {
        return new EdgeAiConverterFactory(gson);
    }

    public EdgeAiConverterFactory(Gson gson) {
        if (gson != null) {
            this.gson = gson;
            return;
        }
        throw new NullPointerException("null");
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new EdgeAiResponseBodyConverter(this.gson, this.gson.getAdapter(TypeToken.get(type)));
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new EdgeAiRequestBodyConverter(this.gson, this.gson.getAdapter(TypeToken.get(type)));
    }
}
