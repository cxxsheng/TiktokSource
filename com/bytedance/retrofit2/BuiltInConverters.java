package com.bytedance.retrofit2;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;

/* loaded from: classes21.dex */
public final class BuiltInConverters extends Converter.Factory {
    public boolean checkForKotlinUnit = true;

    public static final class ObjectConverter implements Converter<Object, Object> {
        public static final ObjectConverter INSTANCE = new ObjectConverter();

        @Override // com.bytedance.retrofit2.Converter
        public Object convert(Object obj) {
            return obj;
        }
    }

    public static final class HeaderConverter implements Converter<Header, Header> {
        public static final HeaderConverter INSTANCE = new HeaderConverter();

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public Header convert2(Header header) {
            return header;
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* bridge */ /* synthetic */ Header convert(Header header) {
            Header header2 = header;
            convert2(header2);
            return header2;
        }
    }

    public static final class RequestBodyConverter implements Converter<TypedOutput, TypedOutput> {
        public static final RequestBodyConverter INSTANCE = new RequestBodyConverter();

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public TypedOutput convert2(TypedOutput typedOutput) {
            return typedOutput;
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* bridge */ /* synthetic */ TypedOutput convert(TypedOutput typedOutput) {
            TypedOutput typedOutput2 = typedOutput;
            convert2(typedOutput2);
            return typedOutput2;
        }
    }

    public static final class StreamingResponseBodyConverter implements Converter<TypedInput, TypedInput> {
        public static final StreamingResponseBodyConverter INSTANCE = new StreamingResponseBodyConverter();

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public TypedInput convert2(TypedInput typedInput) {
            return typedInput;
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* bridge */ /* synthetic */ TypedInput convert(TypedInput typedInput) {
            TypedInput typedInput2 = typedInput;
            convert2(typedInput2);
            return typedInput2;
        }
    }

    public static final class StringConverter implements Converter<String, String> {
        public static final StringConverter INSTANCE = new StringConverter();

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public String convert2(String str) {
            return str;
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* bridge */ /* synthetic */ String convert(String str) {
            String str2 = str;
            convert2(str2);
            return str2;
        }
    }

    public static final class ToStringConverter implements Converter<Object, String> {
        public static final ToStringConverter INSTANCE = new ToStringConverter();

        @Override // com.bytedance.retrofit2.Converter
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    public static final class VoidResponseBodyConverter implements Converter<TypedInput, Void> {
        public static final VoidResponseBodyConverter INSTANCE = new VoidResponseBodyConverter();

        @Override // com.bytedance.retrofit2.Converter
        public Void convert(TypedInput typedInput) throws IOException {
            InputStream inputStreamIn = typedInput.in();
            if (inputStreamIn != null) {
                inputStreamIn.close();
                return null;
            }
            return null;
        }
    }

    public static final class UnitResponseBodyConverter implements Converter<TypedInput, Unit> {
        public static final UnitResponseBodyConverter INSTANCE = new UnitResponseBodyConverter();

        @Override // com.bytedance.retrofit2.Converter
        public Unit convert(TypedInput typedInput) throws IOException {
            try {
                typedInput.in().close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.BuiltInConverters$UnitResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return Unit.INSTANCE;
        }
    }

    public static final class BufferingResponseBodyConverter implements Converter<TypedInput, TypedInput> {
        public static final BufferingResponseBodyConverter INSTANCE = new BufferingResponseBodyConverter();

        @Override // com.bytedance.retrofit2.Converter
        public TypedInput convert(TypedInput typedInput) throws IOException {
            if (typedInput != null && !(typedInput instanceof TypedByteArray)) {
                String strMimeType = typedInput.mimeType();
                InputStream inputStreamIn = typedInput.in();
                try {
                    TypedByteArray typedByteArray = new TypedByteArray(strMimeType, Utils.streamToBytes(inputStreamIn), new String[0]);
                    if (inputStreamIn != null) {
                        try {
                            inputStreamIn.close();
                            return typedByteArray;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ret.BuiltInConverters$BufferingResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
                        }
                    }
                    return typedByteArray;
                } catch (Throwable th) {
                    if (inputStreamIn != null) {
                        try {
                            inputStreamIn.close();
                            throw th;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ret.BuiltInConverters$BufferingResponseBodyConverter", "con1", "java/io/IOException", ProfileManager.VERSION);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
            return typedInput;
        }
    }

    public static final class StringResponseBodyConverter implements Converter<TypedInput, String> {
        public static final StringResponseBodyConverter INSTANCE = new StringResponseBodyConverter();

        @Override // com.bytedance.retrofit2.Converter
        public String convert(TypedInput typedInput) {
            if (typedInput instanceof TypedByteArray) {
                String charset = "UTF-8";
                if (typedInput.mimeType() != null) {
                    charset = MimeUtil.parseCharset(typedInput.mimeType(), "UTF-8");
                }
                return new String(((TypedByteArray) typedInput).getBytes(), charset);
            }
            return null;
        }
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, Header> headerConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == Header.class) {
            return HeaderConverter.INSTANCE;
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, Object> objectConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == Object.class) {
            return ObjectConverter.INSTANCE;
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, String> stringConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == String.class) {
            return StringConverter.INSTANCE;
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == TypedInput.class) {
            if (Utils.isAnnotationPresent(annotationArr, Streaming.class)) {
                return StreamingResponseBodyConverter.INSTANCE;
            }
            return BufferingResponseBodyConverter.INSTANCE;
        }
        if (type == String.class) {
            return StringResponseBodyConverter.INSTANCE;
        }
        if (type == Void.class) {
            return VoidResponseBodyConverter.INSTANCE;
        }
        if (this.checkForKotlinUnit && type == Unit.class) {
            try {
                return UnitResponseBodyConverter.INSTANCE;
            } catch (NoClassDefFoundError e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.BuiltInConverters", "res1bocon35", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                this.checkForKotlinUnit = false;
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (TypedOutput.class.isAssignableFrom(Utils.getRawType(type))) {
            return RequestBodyConverter.INSTANCE;
        }
        return null;
    }
}
