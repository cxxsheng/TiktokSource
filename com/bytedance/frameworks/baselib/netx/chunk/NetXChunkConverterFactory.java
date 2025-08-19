package com.bytedance.frameworks.baselib.netx.chunk;

import com.bytedance.frameworks.baselib.netx.chunk.INetXChunkSource;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkInject;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class NetXChunkConverterFactory extends Converter.Factory {
    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<TypedInput, ?> responseBodyConverter(final Type type, final Annotation[] annotationArr, final Retrofit retrofit) {
        if ((type instanceof Class) && INetXChunkSource.class.isAssignableFrom((Class) type)) {
            return new Converter<TypedInput, INetXChunkSource>(type, annotationArr, retrofit) { // from class: X.0jZZ
                public final Type LIZ;
                public final Annotation[] LIZIZ;
                public final Retrofit LIZJ;

                @Override // com.bytedance.retrofit2.Converter
                public final INetXChunkSource convert(TypedInput typedInput) {
                    TypedInput value = typedInput;
                    Intrinsics.checkNotNullParameter(value, "value");
                    NetXChunkInject.LIZ.getClass();
                    return ((NetXChunkInject) NetXChunkInject.Companion.LIZ.getValue()).LIZ(this.LIZ, this.LIZIZ, this.LIZJ, value);
                }

                {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(annotationArr, "annotations");
                    Intrinsics.checkNotNullParameter(retrofit, "retrofit");
                    this.LIZ = type;
                    this.LIZIZ = annotationArr;
                    this.LIZJ = retrofit;
                }
            };
        }
        return null;
    }
}
