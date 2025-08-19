package com.bytedance.retrofit2;

import com.bytedance.retrofit2.CallAdapter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* loaded from: classes35.dex */
public final class DefaultCallAdapterFactory extends CallAdapter.Factory {
    public static final CallAdapter.Factory INSTANCE = new DefaultCallAdapterFactory();

    @Override // com.bytedance.retrofit2.CallAdapter.Factory
    public CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (CallAdapter.Factory.getRawType(type) != Call.class) {
            return null;
        }
        final Type callResponseType = Utils.getCallResponseType(type);
        return new CallAdapter<Object, Call<?>>() { // from class: com.bytedance.retrofit2.DefaultCallAdapterFactory.1
            @Override // com.bytedance.retrofit2.CallAdapter
            public Call<?> adapt(Call<Object> call) {
                return call;
            }

            @Override // com.bytedance.retrofit2.CallAdapter
            public Type responseType() {
                return callResponseType;
            }

            @Override // com.bytedance.retrofit2.CallAdapter
            /* renamed from: adapt, reason: avoid collision after fix types in other method */
            public /* bridge */ /* synthetic */ Call<?> adapt2(Call<Object> call) {
                adapt(call);
                return call;
            }
        };
    }
}
