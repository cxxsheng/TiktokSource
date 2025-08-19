package retrofit2;

import X.C19882112jw;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes21.dex */
public interface Converter<F, T> {
    T convert(F f);

    /* loaded from: classes35.dex */
    public static abstract class Factory {
        public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
            return null;
        }

        public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
            return null;
        }

        public Converter<?, String> stringConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
            return null;
        }

        public static Class<?> getRawType(Type type) {
            return C19882112jw.LJFF(type);
        }

        public static Type getParameterUpperBound(int i, ParameterizedType parameterizedType) {
            return C19882112jw.LJ(i, parameterizedType);
        }
    }
}
