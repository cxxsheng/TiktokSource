package com.bytedance.retrofit2;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Utils;
import com.bytedance.retrofit2.mime.TypedInput;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;
import okhttp3.Response;

/* loaded from: classes35.dex */
public abstract class HttpServiceMethod<ResponseT, ReturnT> extends ServiceMethod<ReturnT> {
    public final RequestFactory<ReturnT> requestFactory;

    public abstract ReturnT adapt(Call<ResponseT> call, Object[] objArr);

    public HttpServiceMethod(RequestFactory<ReturnT> requestFactory) {
        this.requestFactory = requestFactory;
    }

    @Override // com.bytedance.retrofit2.ServiceMethod
    public final ReturnT invoke(Object[] objArr) {
        return adapt(new SsHttpCall(this.requestFactory, objArr), objArr);
    }

    public static final class CallAdapted<ResponseT, ReturnT> extends HttpServiceMethod<ResponseT, ReturnT> {
        public final CallAdapter<ResponseT, ReturnT> callAdapter;

        public CallAdapted(RequestFactory requestFactory, CallAdapter<ResponseT, ReturnT> callAdapter) {
            super(requestFactory);
            this.callAdapter = callAdapter;
        }

        @Override // com.bytedance.retrofit2.HttpServiceMethod
        public ReturnT adapt(Call<ResponseT> call, Object[] objArr) {
            return this.callAdapter.adapt2(call);
        }
    }

    public static final class SuspendForResponse<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
        public final CallAdapter<ResponseT, Call<ResponseT>> callAdapter;

        public SuspendForResponse(RequestFactory requestFactory, CallAdapter<ResponseT, Call<ResponseT>> callAdapter) {
            super(requestFactory);
            this.callAdapter = callAdapter;
        }

        @Override // com.bytedance.retrofit2.HttpServiceMethod
        public Object adapt(Call<ResponseT> call, Object[] objArr) {
            Call<ResponseT> callAdapt = this.callAdapter.adapt2(call);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.awaitResponse(callAdapt, continuation);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.HttpServiceMethod$SuspendForResponse", "adapt", "java/lang/Exception", ProfileManager.VERSION);
                return KotlinExtensions.suspendAndThrow(e, continuation);
            }
        }
    }

    public static final class SuspendForBody<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
        public final CallAdapter<ResponseT, Call<ResponseT>> callAdapter;
        public final boolean isNullable;

        @Override // com.bytedance.retrofit2.HttpServiceMethod
        public Object adapt(Call<ResponseT> call, Object[] objArr) {
            Call<ResponseT> callAdapt = this.callAdapter.adapt2(call);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                if (this.isNullable) {
                    return KotlinExtensions.awaitNullable(callAdapt, continuation);
                }
                return KotlinExtensions.await(callAdapt, continuation);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.HttpServiceMethod$SuspendForBody", "adapt", "java/lang/Exception", ProfileManager.VERSION);
                return KotlinExtensions.suspendAndThrow(e, continuation);
            }
        }

        public SuspendForBody(RequestFactory requestFactory, CallAdapter<ResponseT, Call<ResponseT>> callAdapter, boolean z) {
            super(requestFactory);
            this.callAdapter = callAdapter;
            this.isNullable = z;
        }
    }

    public static <ResponseT> Converter<TypedInput, ResponseT> createResponseConverter(Retrofit retrofit, Method method, Type type) {
        try {
            return retrofit.responseBodyConverter(type, method.getAnnotations());
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.HttpServiceMethod", "createResponseConverter", "java/lang/RuntimeException", ProfileManager.VERSION);
            throw Utils.methodError(method, e, "Unable to create converter for %s", type);
        }
    }

    public static <ResponseT, ReturnT> HttpServiceMethod<ResponseT, ReturnT> parseAnnotations(Retrofit retrofit, Method method, RequestFactory requestFactory) {
        Type genericReturnType;
        boolean z;
        boolean z2 = requestFactory.isKotlinSuspendFunction;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type parameterLowerBound = Utils.getParameterLowerBound(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (Utils.getRawType(parameterLowerBound) == SsResponse.class && (parameterLowerBound instanceof ParameterizedType)) {
                parameterLowerBound = Utils.getParameterUpperBound(0, (ParameterizedType) parameterLowerBound);
                z = true;
            } else {
                z = false;
            }
            genericReturnType = new Utils.ParameterizedTypeImpl(null, Call.class, parameterLowerBound);
            annotations = SkipCallbackExecutorImpl.ensurePresent(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        CallAdapter callAdapterCreateCallAdapter = createCallAdapter(retrofit, method, genericReturnType, annotations);
        Type typeResponseType = callAdapterCreateCallAdapter.responseType();
        if (typeResponseType != Response.class) {
            if (typeResponseType != SsResponse.class) {
                if (typeResponseType != com.bytedance.retrofit2.client.Response.class) {
                    if (requestFactory.httpMethod.equals("HEAD") && !Void.class.equals(typeResponseType)) {
                        throw Utils.methodError(method, "HEAD method must use Void as response type.", new Object[0]);
                    }
                    requestFactory.responseConverter = createResponseConverter(retrofit, method, typeResponseType);
                    if (!z2) {
                        return new CallAdapted(requestFactory, callAdapterCreateCallAdapter);
                    }
                    if (z) {
                        return new SuspendForResponse(requestFactory, callAdapterCreateCallAdapter);
                    }
                    return new SuspendForBody(requestFactory, callAdapterCreateCallAdapter, false);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("'");
                sb.append(Utils.getRawType(typeResponseType).getName());
                sb.append("' is not a valid response body type.");
                throw Utils.methodError(method, StringBuilderCache.release(sb), new Object[0]);
            }
            throw Utils.methodError(method, "Response must include generic type (e.g., SsResponse<String>)", new Object[0]);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("'");
        sb2.append(Utils.getRawType(typeResponseType).getName());
        sb2.append("' is not a valid response body type. Did you mean ResponseBody?");
        throw Utils.methodError(method, StringBuilderCache.release(sb2), new Object[0]);
    }

    public static <ResponseT, ReturnT> CallAdapter<ResponseT, ReturnT> createCallAdapter(Retrofit retrofit, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (CallAdapter<ResponseT, ReturnT>) retrofit.callAdapter(type, annotationArr);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.HttpServiceMethod", "createCallAdapter", "java/lang/RuntimeException", ProfileManager.VERSION);
            throw Utils.methodError(method, e, "Unable to create call adapter for %s", type);
        }
    }
}
