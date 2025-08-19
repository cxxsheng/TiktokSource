package com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;

/* loaded from: classes21.dex */
public final class GsonConverterFactory extends Converter.Factory {
    public final Gson gson;

    public static GsonConverterFactory create() {
        return create(new Gson());
    }

    public static GsonConverterFactory create(Gson gson) {
        return new GsonConverterFactory(gson);
    }

    public GsonConverterFactory(Gson gson) {
        if (gson != null) {
            this.gson = gson;
            return;
        }
        throw new NullPointerException("gson == null");
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        final TypeAdapter adapter = this.gson.getAdapter(TypeToken.get(type));
        final Gson gson = this.gson;
        return new Converter<TypedInput, T>(gson, adapter) { // from class: X.0jZG
            public final Gson LIZ;
            public final TypeAdapter<T> LIZIZ;

            @Override // com.bytedance.retrofit2.Converter
            public final Object convert(TypedInput typedInput) throws IOException {
                TypedInput typedInput2 = typedInput;
                String charset = "UTF-8";
                if (typedInput2.mimeType() != null) {
                    charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
                }
                InputStreamReader inputStreamReader = new InputStreamReader(typedInput2.in(), charset);
                try {
                    T tCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = this.LIZIZ.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(this.LIZ.newJsonReader(inputStreamReader));
                    try {
                        inputStreamReader.close();
                        return tCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.retrofit.con23.gs.gso2", "con1", "java/io/IOException", ProfileManager.VERSION);
                        return tCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___;
                    }
                } catch (Throwable th) {
                    try {
                        inputStreamReader.close();
                        throw th;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.retrofit.con23.gs.gso2", "con1", "java/io/IOException", ProfileManager.VERSION);
                        throw th;
                    }
                }
            }

            {
                this.LIZ = gson;
                this.LIZIZ = adapter;
            }
        };
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        final TypeAdapter adapter = this.gson.getAdapter(TypeToken.get(type));
        final Gson gson = this.gson;
        return new Converter<T, TypedOutput>(gson, adapter) { // from class: X.0jZk
            public static final Charset LIZJ = Charset.forName("UTF-8");
            public final Gson LIZ;
            public final TypeAdapter<T> LIZIZ;

            @Override // com.bytedance.retrofit2.Converter
            public final TypedOutput convert(Object obj) throws IOException {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(new OutputStreamWriter(byteArrayOutputStream, LIZJ));
                this.LIZIZ.write(jsonWriterNewJsonWriter, obj);
                jsonWriterNewJsonWriter.close();
                return new TypedByteArray("application/json; charset=UTF-8", byteArrayOutputStream.toByteArray(), new String[0]);
            }

            {
                this.LIZ = gson;
                this.LIZIZ = adapter;
            }
        };
    }
}
