package com.bytedance.retrofit2;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.ParameterHandler;
import com.bytedance.retrofit2.cache.ICacheServer;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.PartMap;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.QueryName;
import com.bytedance.retrofit2.http.RequestPriority;
import com.bytedance.retrofit2.http.ServiceType;
import com.bytedance.retrofit2.http.Tag;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.http.ext.QueryObject;
import com.bytedance.retrofit2.http.ext.QueryParamObject;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.DELETE;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Streaming;

/* loaded from: classes35.dex */
public final class RequestFactory<T> {
    public final boolean addCommonParam;
    public final ICacheServer cacheServer;
    public final Client.Provider clientProvider;
    public final int commonParamLevel;
    public final String contentTypeHeader;
    public final boolean enableRecordFormFields;
    public final Object extraInfo;
    public final boolean hasBody;
    public final List<Header> headers;
    public final Executor httpExecutor;
    public final String httpMethod;
    public final List<Interceptor> interceptors;
    public final boolean isFormEncoded;
    public final boolean isKotlinSuspendFunction;
    public final boolean isMultipart;
    public final boolean isResponseStreaming;
    public final int maxLength;
    public final Method method;
    public final ParameterHandler<?>[] parameterHandlers;
    public final int priorityLevel;
    public final String relativeUrl;
    public final int requestPriorityLevel;
    public Converter<TypedInput, T> responseConverter;
    public RetrofitMetrics retrofitMetrics;
    public final Endpoint server;
    public final String serviceType;

    public RetrofitMetrics getRetrofitMetrics() {
        return this.retrofitMetrics;
    }

    public static final class Builder<T> {
        public int commonParamLevel;
        public String contentTypeHeader;
        public boolean enableRecordFormFields;
        public Object extraInfo;
        public boolean gotBody;
        public boolean gotField;
        public boolean gotMethod;
        public boolean gotPart;
        public boolean gotPath;
        public boolean gotQuery;
        public boolean gotQueryMap;
        public boolean gotQueryName;
        public boolean gotUrl;
        public boolean hasBody;
        public List<Header> headers;
        public String httpMethod;
        public boolean isCustomMethod;
        public boolean isFormEncoded;
        public boolean isKotlinSuspendFunction;
        public boolean isMultipart;
        public boolean isResponseStreaming;
        public final Method method;
        public final Annotation[] methodAnnotations;
        public String methodParamName;
        public final Annotation[][] parameterAnnotationsArray;
        public ParameterHandler<?>[] parameterHandlers;
        public final Type[] parameterTypes;
        public String relativeUrl;
        public Set<String> relativeUrlParamNames;
        public Converter<TypedInput, T> responseConverter;
        public final Retrofit retrofit;
        public final RetrofitMetrics retrofitMetrics;
        public static final Pattern PARAM_URL_REGEX = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        public static final Pattern PARAM_NAME_REGEX = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-zA-Z][a-zA-Z0-9_-]*");
        public int priorityLevel = 1;
        public String serviceType = "";
        public int maxLength = -1;
        public boolean addCommonParam = true;
        public int requestPriorityLevel = 3;

        public RequestFactory build() {
            for (Annotation annotation : this.methodAnnotations) {
                parseMethodAnnotation(annotation);
                if (Platform.squareRetrofitExists()) {
                    parseSquareMethodAnnotation(annotation);
                }
            }
            if (this.httpMethod != null) {
                if (!this.hasBody && !this.isCustomMethod) {
                    if (!this.isMultipart) {
                        if (this.isFormEncoded) {
                            throw Utils.methodError(this.method, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                        }
                    } else {
                        throw Utils.methodError(this.method, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.parameterAnnotationsArray.length;
                this.parameterHandlers = new ParameterHandler[length];
                int i = length - 1;
                int i2 = 0;
                while (true) {
                    boolean z = true;
                    if (i2 >= length) {
                        break;
                    }
                    ParameterHandler<?>[] parameterHandlerArr = this.parameterHandlers;
                    Type type = this.parameterTypes[i2];
                    Annotation[] annotationArr = this.parameterAnnotationsArray[i2];
                    if (i2 != i) {
                        z = false;
                    }
                    parameterHandlerArr[i2] = parseParameter(i2, type, annotationArr, z);
                    i2++;
                }
                if (this.relativeUrl == null && !this.gotUrl) {
                    throw Utils.methodError(this.method, "Missing either @%s URL or @Url parameter.", this.httpMethod);
                }
                if (!this.isFormEncoded) {
                    if (!this.isMultipart && !this.hasBody && !this.isCustomMethod && this.gotBody) {
                        throw Utils.methodError(this.method, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                    }
                } else if (!this.gotField) {
                    throw Utils.methodError(this.method, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (this.isMultipart && !this.gotPart) {
                    throw Utils.methodError(this.method, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                return new RequestFactory(this);
            }
            throw Utils.methodError(this.method, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }

        private ParameterHandler<?> bodyAdapt(Type type) {
            if (RequestBody.class.isAssignableFrom(Utils.getRawType(type))) {
                return ParameterHandler.ConverterBody.INSTANCE;
            }
            return null;
        }

        public static String parseMethodParameters(String str) {
            try {
                Matcher matcher = PARAM_URL_REGEX.matcher(str);
                if (matcher.find()) {
                    return matcher.group(1);
                }
                return null;
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.RequestFactory$Builder", "parseMethodParameters", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                return null;
            }
        }

        public static Class<?> boxIfPrimitive(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            if (Short.TYPE == cls) {
                return Short.class;
            }
            return cls;
        }

        public static Set<String> parsePathParameters(String str) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                Matcher matcher = PARAM_URL_REGEX.matcher(str);
                while (matcher.find()) {
                    linkedHashSet.add(matcher.group(1));
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.RequestFactory$Builder", "parsePathParameters", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
            return linkedHashSet;
        }

        private List<Header> parseHeaders(String[] strArr) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf != -1 && iIndexOf != 0 && iIndexOf != str.length() - 1) {
                    String strSubstring = str.substring(0, iIndexOf);
                    String strTrim = str.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        this.contentTypeHeader = strTrim;
                    } else {
                        arrayList.add(new Header(strSubstring, strTrim));
                    }
                } else {
                    throw Utils.methodError(this.method, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
            }
            return arrayList;
        }

        private void parseSquareMethodAnnotation(Annotation annotation) {
            if (annotation instanceof DELETE) {
                parseHttpMethodAndPath("DELETE", ((DELETE) annotation).value(), false);
                return;
            }
            if (annotation instanceof GET) {
                parseHttpMethodAndPath("GET", ((GET) annotation).value(), false);
                return;
            }
            if (annotation instanceof HEAD) {
                parseHttpMethodAndPath("HEAD", ((HEAD) annotation).value(), false);
                return;
            }
            if (annotation instanceof PATCH) {
                parseHttpMethodAndPath("PATCH", ((PATCH) annotation).value(), true);
                return;
            }
            if (annotation instanceof POST) {
                parseHttpMethodAndPath("POST", ((POST) annotation).value(), true);
                return;
            }
            if (annotation instanceof PUT) {
                parseHttpMethodAndPath("PUT", ((PUT) annotation).value(), true);
                return;
            }
            if (annotation instanceof OPTIONS) {
                parseHttpMethodAndPath("OPTIONS", ((OPTIONS) annotation).value(), false);
                return;
            }
            if (annotation instanceof HTTP) {
                HTTP http = (HTTP) annotation;
                parseHttpMethodAndPath(http.method(), http.path(), http.hasBody());
                return;
            }
            if (annotation instanceof Headers) {
                String[] strArrValue = ((Headers) annotation).value();
                if (strArrValue.length != 0) {
                    this.headers = parseHeaders(strArrValue);
                    return;
                }
                throw Utils.methodError(this.method, "@Headers annotation is empty.", new Object[0]);
            }
            if (annotation instanceof Multipart) {
                if (!this.isFormEncoded) {
                    this.isMultipart = true;
                    return;
                }
                throw Utils.methodError(this.method, "Only one encoding annotation is allowed.", new Object[0]);
            }
            if (annotation instanceof FormUrlEncoded) {
                if (!this.isMultipart) {
                    this.isFormEncoded = true;
                    return;
                }
                throw Utils.methodError(this.method, "Only one encoding annotation is allowed.", new Object[0]);
            }
            if (!(annotation instanceof Streaming)) {
                return;
            }
            this.isResponseStreaming = true;
        }

        private void parseMethodAnnotation(Annotation annotation) {
            if (annotation instanceof com.bytedance.retrofit2.http.DELETE) {
                parseHttpMethodAndPath("DELETE", ((com.bytedance.retrofit2.http.DELETE) annotation).value(), false);
                return;
            }
            if (annotation instanceof com.bytedance.retrofit2.http.GET) {
                parseHttpMethodAndPath("GET", ((com.bytedance.retrofit2.http.GET) annotation).value(), false);
                return;
            }
            if (annotation instanceof com.bytedance.retrofit2.http.HEAD) {
                parseHttpMethodAndPath("HEAD", ((com.bytedance.retrofit2.http.HEAD) annotation).value(), false);
                return;
            }
            if (annotation instanceof com.bytedance.retrofit2.http.PATCH) {
                parseHttpMethodAndPath("PATCH", ((com.bytedance.retrofit2.http.PATCH) annotation).value(), true);
                return;
            }
            if (annotation instanceof com.bytedance.retrofit2.http.POST) {
                parseHttpMethodAndPath("POST", ((com.bytedance.retrofit2.http.POST) annotation).value(), true);
                return;
            }
            if (annotation instanceof com.bytedance.retrofit2.http.PUT) {
                parseHttpMethodAndPath("PUT", ((com.bytedance.retrofit2.http.PUT) annotation).value(), true);
                return;
            }
            if (annotation instanceof com.bytedance.retrofit2.http.OPTIONS) {
                parseHttpMethodAndPath("OPTIONS", ((com.bytedance.retrofit2.http.OPTIONS) annotation).value(), false);
                return;
            }
            if (annotation instanceof com.bytedance.retrofit2.http.HTTP) {
                com.bytedance.retrofit2.http.HTTP http = (com.bytedance.retrofit2.http.HTTP) annotation;
                parseHttpMethodAndPath(http.method(), http.path(), http.hasBody());
                return;
            }
            if (annotation instanceof com.bytedance.retrofit2.http.Headers) {
                String[] strArrValue = ((com.bytedance.retrofit2.http.Headers) annotation).value();
                if (strArrValue.length != 0) {
                    this.headers = parseHeaders(strArrValue);
                    return;
                }
                throw Utils.methodError(this.method, "@Headers annotation is empty.", new Object[0]);
            }
            if (annotation instanceof com.bytedance.retrofit2.http.Multipart) {
                if (!this.isFormEncoded) {
                    this.isMultipart = true;
                    return;
                }
                throw Utils.methodError(this.method, "Only one encoding annotation is allowed.", new Object[0]);
            }
            if (annotation instanceof com.bytedance.retrofit2.http.FormUrlEncoded) {
                if (!this.isMultipart) {
                    this.isFormEncoded = true;
                    this.enableRecordFormFields = ((com.bytedance.retrofit2.http.FormUrlEncoded) annotation).enableRecord();
                    return;
                }
                throw Utils.methodError(this.method, "Only one encoding annotation is allowed.", new Object[0]);
            }
            if (annotation instanceof com.bytedance.retrofit2.http.Streaming) {
                this.isResponseStreaming = true;
                return;
            }
            if (annotation instanceof Priority) {
                this.priorityLevel = ((Priority) annotation).value();
            } else if (annotation instanceof ServiceType) {
                this.serviceType = ((ServiceType) annotation).value();
            } else {
                if (!(annotation instanceof RequestPriority)) {
                    return;
                }
                this.requestPriorityLevel = ((RequestPriority) annotation).value();
            }
        }

        private ParameterHandler<?> partMapAdapt(ParameterizedType parameterizedType, Annotation annotation) {
            if (RequestBody.class.isAssignableFrom(Utils.getRawType(Utils.getParameterUpperBound(1, parameterizedType)))) {
                return new ParameterHandler.ConverterPartMap(((PartMap) annotation).encoding());
            }
            return null;
        }

        private void validateResolvableType(int i, Type type) {
            if (!Utils.hasUnresolvableType(type)) {
            } else {
                throw Utils.parameterError(this.method, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        private okhttp3.Headers getRequestBodyHeader(String str, String str2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("form-data; name=\"");
            sb.append(str);
            sb.append("\"");
            return okhttp3.Headers.of("Content-Disposition", StringBuilderCache.release(sb), "Content-Transfer-Encoding", str2);
        }

        private void validateMethodName(int i, String str) {
            try {
                if (!PARAM_NAME_REGEX.matcher(str).matches()) {
                    throw Utils.parameterError(this.method, i, "@Method parameter name must match %s. Found: %s", PARAM_URL_REGEX.pattern(), str);
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.RequestFactory$Builder", "validateMethodName", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                if (e.getMessage().contains("@Method parameter name must match")) {
                    throw e;
                }
            }
            String str2 = this.methodParamName;
            if (str2 != null && !str2.equals(str)) {
                throw Utils.parameterError(this.method, i, "Method \"%s\" does not contain \"{%s}\".", this.httpMethod, str);
            }
        }

        private void validatePathName(int i, String str) {
            try {
                if (!PARAM_NAME_REGEX.matcher(str).matches()) {
                    throw Utils.parameterError(this.method, i, "@Path parameter name must match %s. Found: %s", PARAM_URL_REGEX.pattern(), str);
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.RequestFactory$Builder", "validatePathName", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                if (e.getMessage().contains("@Path parameter name must match")) {
                    throw e;
                }
            }
            if (this.relativeUrlParamNames.contains(str)) {
            } else {
                throw Utils.parameterError(this.method, i, "URL \"%s\" does not contain \"{%s}\".", this.relativeUrl, str);
            }
        }

        public Builder(Retrofit retrofit, Method method, RetrofitMetrics retrofitMetrics) {
            this.retrofit = retrofit;
            this.method = method;
            this.methodAnnotations = method.getAnnotations();
            this.parameterTypes = method.getGenericParameterTypes();
            this.parameterAnnotationsArray = method.getParameterAnnotations();
            this.retrofitMetrics = retrofitMetrics;
        }

        private void parseHttpMethodAndPath(String str, String str2, boolean z) {
            String str3 = this.httpMethod;
            if (str3 == null) {
                this.httpMethod = str;
                if (str != null) {
                    this.methodParamName = parseMethodParameters(str);
                }
                if (this.methodParamName != null) {
                    this.isCustomMethod = true;
                }
                this.hasBody = z;
                if (str2.isEmpty()) {
                    return;
                }
                int iIndexOf = str2.indexOf(63);
                if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                    try {
                        String strSubstring = str2.substring(iIndexOf + 1);
                        if (PARAM_URL_REGEX.matcher(strSubstring).find()) {
                            throw Utils.methodError(this.method, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                        }
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ret.RequestFactory$Builder", "parseHttpMethodAndPath", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        if (e.getMessage().contains("URL query string")) {
                            throw e;
                        }
                    }
                }
                this.relativeUrl = str2;
                this.relativeUrlParamNames = parsePathParameters(str2);
                return;
            }
            throw Utils.methodError(this.method, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        private ParameterHandler<?> partAdapt(Type type, String str, String str2) {
            Class<?> rawType = Utils.getRawType(type);
            if (TextUtils.isEmpty(str)) {
                if (Iterable.class.isAssignableFrom(rawType)) {
                    if ((type instanceof ParameterizedType) && MultipartBody.Part.class.isAssignableFrom(Utils.getRawType(Utils.getParameterUpperBound(0, (ParameterizedType) type)))) {
                        return ParameterHandler.ConverterRawPart.INSTANCE.iterable();
                    }
                } else if (rawType.isArray()) {
                    if (MultipartBody.Part.class.isAssignableFrom(rawType.getComponentType())) {
                        return ParameterHandler.ConverterRawPart.INSTANCE.array();
                    }
                } else if (MultipartBody.Part.class.isAssignableFrom(rawType)) {
                    return ParameterHandler.ConverterRawPart.INSTANCE;
                }
            } else if (Iterable.class.isAssignableFrom(rawType)) {
                if ((type instanceof ParameterizedType) && RequestBody.class.isAssignableFrom(Utils.getRawType(Utils.getParameterUpperBound(0, (ParameterizedType) type)))) {
                    return new ParameterHandler.ConverterPart(getRequestBodyHeader(str, str2)).iterable();
                }
            } else if (rawType.isArray()) {
                if (RequestBody.class.isAssignableFrom(boxIfPrimitive(rawType.getComponentType()))) {
                    return new ParameterHandler.ConverterPart(getRequestBodyHeader(str, str2)).array();
                }
            } else if (RequestBody.class.isAssignableFrom(rawType)) {
                return new ParameterHandler.ConverterPart(getRequestBodyHeader(str, str2));
            }
            return null;
        }

        private ParameterHandler<?> parseParameter(int i, Type type, Annotation[] annotationArr, boolean z) {
            if (annotationArr != null) {
                ParameterHandler<?> parameterHandler = null;
                for (Annotation annotation : annotationArr) {
                    ParameterHandler<?> parameterAnnotation = parseParameterAnnotation(i, type, annotationArr, annotation);
                    if (parameterAnnotation != null || (Platform.squareRetrofitExists() && (parameterAnnotation = parseSquareParameterAnnotation(i, type, annotationArr, annotation)) != null)) {
                        if (parameterHandler == null) {
                            parameterHandler = parameterAnnotation;
                        } else {
                            throw Utils.parameterError(this.method, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                    }
                }
                if (parameterHandler != null) {
                    return parameterHandler;
                }
            }
            if (z) {
                try {
                    if (Utils.getRawType(type) == Continuation.class) {
                        this.isKotlinSuspendFunction = true;
                        return null;
                    }
                } catch (NoClassDefFoundError e) {
                    CatcherTrace.reportThrowable(e, "c.b.ret.RequestFactory$Builder", "parseParameter", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                }
            }
            throw Utils.parameterError(this.method, i, "No Retrofit annotation found.", new Object[0]);
        }

        private ParameterHandler<?> parseParameterAnnotation(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof Url) {
                validateResolvableType(i, type);
                if (!this.gotUrl) {
                    if (!this.gotPath) {
                        if (!this.gotQuery) {
                            if (this.relativeUrl == null) {
                                if (!this.gotQueryName) {
                                    if (!this.gotQueryMap) {
                                        this.gotUrl = true;
                                        if (type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                                            return new ParameterHandler.RelativeUrl(this.method, i);
                                        }
                                        throw Utils.parameterError(this.method, i, "@Url must be String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                    }
                                    throw Utils.parameterError(this.method, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                throw Utils.parameterError(this.method, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                            }
                            throw Utils.parameterError(this.method, i, "@Url cannot be used with @%s URL", this.httpMethod);
                        }
                        throw Utils.parameterError(this.method, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "Multiple @Url method annotations found.", new Object[0]);
            }
            if (annotation instanceof Path) {
                validateResolvableType(i, type);
                if (!this.gotQuery) {
                    if (!this.gotUrl) {
                        if (this.relativeUrl != null) {
                            if (!this.gotQueryName) {
                                if (!this.gotQueryMap) {
                                    this.gotPath = true;
                                    Path path = (Path) annotation;
                                    String strValue = path.value();
                                    validatePathName(i, strValue);
                                    return new ParameterHandler.Path(this.method, i, strValue, this.retrofit.stringConverter(type, annotationArr), path.encode());
                                }
                                throw Utils.parameterError(this.method, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                            }
                            throw Utils.parameterError(this.method, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                        }
                        throw Utils.parameterError(this.method, i, "@Path can only be used with relative url on @%s", this.httpMethod);
                    }
                    throw Utils.parameterError(this.method, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "A @Path parameter must not come after a @Query.", new Object[0]);
            }
            if (annotation instanceof Query) {
                validateResolvableType(i, type);
                Query query = (Query) annotation;
                String strValue2 = query.value();
                boolean zEncode = query.encode();
                Class<?> rawType = Utils.getRawType(type);
                this.gotQuery = true;
                if (Iterable.class.isAssignableFrom(rawType)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.Query(strValue2, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr), zEncode).iterable();
                    }
                    Method method = this.method;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(rawType.getSimpleName());
                    sb.append(" must include generic type (e.g., ");
                    sb.append(rawType.getSimpleName());
                    sb.append("<String>)");
                    throw Utils.parameterError(method, i, StringBuilderCache.release(sb), new Object[0]);
                }
                if (rawType.isArray()) {
                    return new ParameterHandler.Query(strValue2, this.retrofit.stringConverter(boxIfPrimitive(rawType.getComponentType()), annotationArr), zEncode).array();
                }
                return new ParameterHandler.Query(strValue2, this.retrofit.stringConverter(type, annotationArr), zEncode);
            }
            if (annotation instanceof QueryName) {
                validateResolvableType(i, type);
                boolean zEncoded = ((QueryName) annotation).encoded();
                Class<?> rawType2 = Utils.getRawType(type);
                this.gotQueryName = true;
                if (Iterable.class.isAssignableFrom(rawType2)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.QueryName(this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr), zEncoded).iterable();
                    }
                    Method method2 = this.method;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(rawType2.getSimpleName());
                    sb2.append(" must include generic type (e.g., ");
                    sb2.append(rawType2.getSimpleName());
                    sb2.append("<String>)");
                    throw Utils.parameterError(method2, i, StringBuilderCache.release(sb2), new Object[0]);
                }
                if (rawType2.isArray()) {
                    return new ParameterHandler.QueryName(this.retrofit.stringConverter(boxIfPrimitive(rawType2.getComponentType()), annotationArr), zEncoded).array();
                }
                return new ParameterHandler.QueryName(this.retrofit.stringConverter(type, annotationArr), zEncoded);
            }
            if (annotation instanceof QueryMap) {
                validateResolvableType(i, type);
                Class<?> rawType3 = Utils.getRawType(type);
                this.gotQueryMap = true;
                if (Map.class.isAssignableFrom(rawType3)) {
                    Type supertype = Utils.getSupertype(type, rawType3, Map.class);
                    if (supertype instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) supertype;
                        Type parameterUpperBound = Utils.getParameterUpperBound(0, parameterizedType);
                        if (String.class == parameterUpperBound) {
                            return new ParameterHandler.QueryMap(this.method, i, this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType), annotationArr), ((QueryMap) annotation).encode());
                        }
                        Method method3 = this.method;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("@QueryMap keys must be of type String: ");
                        sb3.append(parameterUpperBound);
                        throw Utils.parameterError(method3, i, StringBuilderCache.release(sb3), new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@QueryMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof com.bytedance.retrofit2.http.Header) {
                validateResolvableType(i, type);
                String strValue3 = ((com.bytedance.retrofit2.http.Header) annotation).value();
                Class<?> rawType4 = Utils.getRawType(type);
                if (Iterable.class.isAssignableFrom(rawType4)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.Header(strValue3, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr)).iterable();
                    }
                    Method method4 = this.method;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(rawType4.getSimpleName());
                    sb4.append(" must include generic type (e.g., ");
                    sb4.append(rawType4.getSimpleName());
                    sb4.append("<String>)");
                    throw Utils.parameterError(method4, i, StringBuilderCache.release(sb4), new Object[0]);
                }
                if (rawType4.isArray()) {
                    return new ParameterHandler.Header(strValue3, this.retrofit.stringConverter(boxIfPrimitive(rawType4.getComponentType()), annotationArr)).array();
                }
                return new ParameterHandler.Header(strValue3, this.retrofit.stringConverter(type, annotationArr));
            }
            if (annotation instanceof HeaderList) {
                Class<?> rawType5 = Utils.getRawType(type);
                if (List.class.isAssignableFrom(rawType5)) {
                    Type supertype2 = Utils.getSupertype(type, rawType5, List.class);
                    if (supertype2 instanceof ParameterizedType) {
                        Type parameterUpperBound2 = Utils.getParameterUpperBound(0, (ParameterizedType) supertype2);
                        if (Header.class == parameterUpperBound2) {
                            return new ParameterHandler.HeaderList(this.retrofit.headerConverter(parameterUpperBound2, annotationArr));
                        }
                        Method method5 = this.method;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("@HeaderList keys must be of type retrofit.client.Header: ");
                        sb5.append(parameterUpperBound2);
                        throw Utils.parameterError(method5, i, StringBuilderCache.release(sb5), new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "List must include generic types (e.g., List<Header>)", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@HeaderList parameter type must be List.", new Object[0]);
            }
            if (annotation instanceof HeaderMap) {
                validateResolvableType(i, type);
                Class<?> rawType6 = Utils.getRawType(type);
                if (Map.class.isAssignableFrom(rawType6)) {
                    Type supertype3 = Utils.getSupertype(type, rawType6, Map.class);
                    if (supertype3 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) supertype3;
                        Type parameterUpperBound3 = Utils.getParameterUpperBound(0, parameterizedType2);
                        if (String.class == parameterUpperBound3) {
                            return new ParameterHandler.HeaderMap(this.method, i, this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType2), annotationArr));
                        }
                        Method method6 = this.method;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("@HeaderMap keys must be of type String: ");
                        sb6.append(parameterUpperBound3);
                        throw Utils.parameterError(method6, i, StringBuilderCache.release(sb6), new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@HeaderMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof Field) {
                validateResolvableType(i, type);
                if (this.isFormEncoded) {
                    Field field = (Field) annotation;
                    String strValue4 = field.value();
                    boolean zEncode2 = field.encode();
                    this.gotField = true;
                    Class<?> rawType7 = Utils.getRawType(type);
                    if (Iterable.class.isAssignableFrom(rawType7)) {
                        if (type instanceof ParameterizedType) {
                            return new ParameterHandler.Field(strValue4, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr), zEncode2).iterable();
                        }
                        Method method7 = this.method;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(rawType7.getSimpleName());
                        sb7.append(" must include generic type (e.g., ");
                        sb7.append(rawType7.getSimpleName());
                        sb7.append("<String>)");
                        throw Utils.parameterError(method7, i, StringBuilderCache.release(sb7), new Object[0]);
                    }
                    if (rawType7.isArray()) {
                        return new ParameterHandler.Field(strValue4, this.retrofit.stringConverter(boxIfPrimitive(rawType7.getComponentType()), annotationArr), zEncode2).array();
                    }
                    return new ParameterHandler.Field(strValue4, this.retrofit.stringConverter(type, annotationArr), zEncode2);
                }
                throw Utils.parameterError(this.method, i, "@Field parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof FieldMap) {
                validateResolvableType(i, type);
                if (this.isFormEncoded) {
                    Class<?> rawType8 = Utils.getRawType(type);
                    if (Map.class.isAssignableFrom(rawType8)) {
                        Type supertype4 = Utils.getSupertype(type, rawType8, Map.class);
                        if (supertype4 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) supertype4;
                            Type parameterUpperBound4 = Utils.getParameterUpperBound(0, parameterizedType3);
                            if (String.class == parameterUpperBound4) {
                                Converter<T, String> converterStringConverter = this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType3), annotationArr);
                                this.gotField = true;
                                return new ParameterHandler.FieldMap(this.method, i, converterStringConverter, ((FieldMap) annotation).encode());
                            }
                            Method method8 = this.method;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("@FieldMap keys must be of type String: ");
                            sb8.append(parameterUpperBound4);
                            throw Utils.parameterError(method8, i, StringBuilderCache.release(sb8), new Object[0]);
                        }
                        throw Utils.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof Part) {
                if (this.isMultipart) {
                    Part part = (Part) annotation;
                    this.gotPart = true;
                    ParameterHandler<?> parameterHandlerPartAdapt = partAdapt(type, part.value(), part.encoding());
                    if (parameterHandlerPartAdapt != null) {
                        return parameterHandlerPartAdapt;
                    }
                    return new ParameterHandler.Part(this.method, i, part.value(), this.retrofit.requestBodyConverter(type, annotationArr, this.methodAnnotations));
                }
                throw Utils.parameterError(this.method, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof PartMap) {
                validateResolvableType(i, type);
                if (this.isMultipart) {
                    this.gotPart = true;
                    Class<?> rawType9 = Utils.getRawType(type);
                    if (Map.class.isAssignableFrom(rawType9)) {
                        Type supertype5 = Utils.getSupertype(type, rawType9, Map.class);
                        if (supertype5 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType4 = (ParameterizedType) supertype5;
                            Type parameterUpperBound5 = Utils.getParameterUpperBound(0, parameterizedType4);
                            if (String.class == parameterUpperBound5) {
                                ParameterHandler<?> parameterHandlerPartMapAdapt = partMapAdapt(parameterizedType4, annotation);
                                if (parameterHandlerPartMapAdapt != null) {
                                    return parameterHandlerPartMapAdapt;
                                }
                                return new ParameterHandler.PartMap(this.method, i, this.retrofit.requestBodyConverter(Utils.getParameterUpperBound(1, parameterizedType4), annotationArr, this.methodAnnotations), ((PartMap) annotation).encoding());
                            }
                            Method method9 = this.method;
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("@PartMap keys must be of type String: ");
                            sb9.append(parameterUpperBound5);
                            throw Utils.parameterError(method9, i, StringBuilderCache.release(sb9), new Object[0]);
                        }
                        throw Utils.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof Body) {
                validateResolvableType(i, type);
                if (!this.isFormEncoded && !this.isMultipart) {
                    if (!this.gotBody) {
                        ParameterHandler<?> parameterHandlerBodyAdapt = bodyAdapt(type);
                        if (parameterHandlerBodyAdapt != null) {
                            this.gotBody = true;
                            return parameterHandlerBodyAdapt;
                        }
                        try {
                            Converter<T, TypedOutput> converterRequestBodyConverter = this.retrofit.requestBodyConverter(type, annotationArr, this.methodAnnotations);
                            this.gotBody = true;
                            return new ParameterHandler.Body(this.method, i, this.isCustomMethod, converterRequestBodyConverter);
                        } catch (RuntimeException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ret.RequestFactory$Builder", "parseParameterAnnotation", "java/lang/RuntimeException", ProfileManager.VERSION);
                            throw Utils.parameterError(this.method, e, i, "Unable to create @Body converter for %s", type);
                        }
                    }
                    throw Utils.parameterError(this.method, i, "Multiple @Body method annotations found.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
            }
            if (annotation instanceof com.bytedance.retrofit2.http.Method) {
                if (!this.gotMethod) {
                    this.gotMethod = true;
                    String strValue5 = ((com.bytedance.retrofit2.http.Method) annotation).value();
                    validateMethodName(i, strValue5);
                    return new ParameterHandler.Method(strValue5, this.retrofit.stringConverter(type, annotationArr));
                }
                throw Utils.parameterError(this.method, i, "Multiple @Method method annotations found.", new Object[0]);
            }
            if (annotation instanceof MaxLength) {
                try {
                    return new ParameterHandler.MaxLength(this.retrofit.stringConverter(type, annotationArr));
                } catch (RuntimeException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ret.RequestFactory$Builder", "parseParameterAnnotation", "java/lang/RuntimeException", ProfileManager.VERSION);
                    throw Utils.parameterError(this.method, e2, i, "Unable to create @MaxLength converter for %s", type);
                }
            }
            if (annotation instanceof AddCommonParam) {
                this.commonParamLevel = ((AddCommonParam) annotation).level();
                try {
                    return new ParameterHandler.AddCommonParam(this.retrofit.stringConverter(type, annotationArr));
                } catch (RuntimeException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ret.RequestFactory$Builder", "parseParameterAnnotation", "java/lang/RuntimeException", ProfileManager.VERSION);
                    throw Utils.parameterError(this.method, e3, i, "Unable to create @AddCommonParam converter for %s", type);
                }
            }
            if (annotation instanceof ExtraInfo) {
                try {
                    return new ParameterHandler.ExtraInfo(this.retrofit.objectConverter(type, annotationArr));
                } catch (RuntimeException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.ret.RequestFactory$Builder", "parseParameterAnnotation", "java/lang/RuntimeException", ProfileManager.VERSION);
                    throw Utils.parameterError(this.method, e4, i, "Unable to create @ExtraInfo converter for %s", type);
                }
            }
            if (annotation instanceof QueryObject) {
                if (QueryParamObject.class.isAssignableFrom(Utils.getRawType(type))) {
                    return new ParameterHandler.QueryObject();
                }
                throw Utils.parameterError(this.method, i, "Unable to create @QueryObject for %s not QueryParamObject type", type);
            }
            if (annotation instanceof Tag) {
                validateResolvableType(i, type);
                Class<?> rawType10 = Utils.getRawType(type);
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    ParameterHandler<?> parameterHandler = this.parameterHandlers[i2];
                    if ((parameterHandler instanceof ParameterHandler.Tag) && ((ParameterHandler.Tag) parameterHandler).cls.equals(rawType10)) {
                        Method method10 = this.method;
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("@Tag type ");
                        sb10.append(rawType10.getName());
                        sb10.append(" is duplicate of parameter #");
                        sb10.append(i2 + 1);
                        sb10.append(" and would always overwrite its value.");
                        throw Utils.parameterError(method10, i, StringBuilderCache.release(sb10), new Object[0]);
                    }
                }
                return new ParameterHandler.Tag(rawType10);
            }
            return null;
        }

        private ParameterHandler<?> parseSquareParameterAnnotation(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof retrofit2.http.Url) {
                validateResolvableType(i, type);
                if (!this.gotUrl) {
                    if (!this.gotPath) {
                        if (!this.gotQuery) {
                            if (!this.gotQueryName) {
                                if (!this.gotQueryMap) {
                                    if (this.relativeUrl == null) {
                                        this.gotUrl = true;
                                        if (type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                                            return new ParameterHandler.RelativeUrl(this.method, i);
                                        }
                                        throw Utils.parameterError(this.method, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                    }
                                    throw Utils.parameterError(this.method, i, "@Url cannot be used with @%s URL", this.httpMethod);
                                }
                                throw Utils.parameterError(this.method, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                            }
                            throw Utils.parameterError(this.method, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                        }
                        throw Utils.parameterError(this.method, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "Multiple @Url method annotations found.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.Path) {
                validateResolvableType(i, type);
                if (!this.gotQuery) {
                    if (!this.gotQueryName) {
                        if (!this.gotQueryMap) {
                            if (!this.gotUrl) {
                                if (this.relativeUrl != null) {
                                    this.gotPath = true;
                                    String strValue = ((retrofit2.http.Path) annotation).value();
                                    validatePathName(i, strValue);
                                    return new ParameterHandler.Path(this.method, i, strValue, this.retrofit.stringConverter(type, annotationArr), !r4.encoded());
                                }
                                throw Utils.parameterError(this.method, i, "@Path can only be used with relative url on @%s", this.httpMethod);
                            }
                            throw Utils.parameterError(this.method, i, "@Path parameters may not be used with @Url.", new Object[0]);
                        }
                        throw Utils.parameterError(this.method, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "A @Path parameter must not come after a @Query.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.Query) {
                validateResolvableType(i, type);
                retrofit2.http.Query query = (retrofit2.http.Query) annotation;
                String strValue2 = query.value();
                boolean zEncoded = query.encoded();
                Class<?> rawType = Utils.getRawType(type);
                this.gotQuery = true;
                if (Iterable.class.isAssignableFrom(rawType)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.Query(strValue2, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr), !zEncoded).iterable();
                    }
                    Method method = this.method;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(rawType.getSimpleName());
                    sb.append(" must include generic type (e.g., ");
                    sb.append(rawType.getSimpleName());
                    sb.append("<String>)");
                    throw Utils.parameterError(method, i, StringBuilderCache.release(sb), new Object[0]);
                }
                if (rawType.isArray()) {
                    return new ParameterHandler.Query(strValue2, this.retrofit.stringConverter(boxIfPrimitive(rawType.getComponentType()), annotationArr), !zEncoded).array();
                }
                return new ParameterHandler.Query(strValue2, this.retrofit.stringConverter(type, annotationArr), !zEncoded);
            }
            if (annotation instanceof retrofit2.http.QueryName) {
                validateResolvableType(i, type);
                boolean zEncoded2 = ((retrofit2.http.QueryName) annotation).encoded();
                Class<?> rawType2 = Utils.getRawType(type);
                this.gotQueryName = true;
                if (Iterable.class.isAssignableFrom(rawType2)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.QueryName(this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr), zEncoded2).iterable();
                    }
                    Method method2 = this.method;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(rawType2.getSimpleName());
                    sb2.append(" must include generic type (e.g., ");
                    sb2.append(rawType2.getSimpleName());
                    sb2.append("<String>)");
                    throw Utils.parameterError(method2, i, StringBuilderCache.release(sb2), new Object[0]);
                }
                if (rawType2.isArray()) {
                    return new ParameterHandler.QueryName(this.retrofit.stringConverter(boxIfPrimitive(rawType2.getComponentType()), annotationArr), zEncoded2).array();
                }
                return new ParameterHandler.QueryName(this.retrofit.stringConverter(type, annotationArr), zEncoded2);
            }
            if (annotation instanceof retrofit2.http.QueryMap) {
                validateResolvableType(i, type);
                Class<?> rawType3 = Utils.getRawType(type);
                this.gotQueryMap = true;
                if (Map.class.isAssignableFrom(rawType3)) {
                    Type supertype = Utils.getSupertype(type, rawType3, Map.class);
                    if (supertype instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) supertype;
                        Type parameterUpperBound = Utils.getParameterUpperBound(0, parameterizedType);
                        if (String.class == parameterUpperBound) {
                            return new ParameterHandler.QueryMap(this.method, i, this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType), annotationArr), !((retrofit2.http.QueryMap) annotation).encoded());
                        }
                        Method method3 = this.method;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("@QueryMap keys must be of type String: ");
                        sb3.append(parameterUpperBound);
                        throw Utils.parameterError(method3, i, StringBuilderCache.release(sb3), new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@QueryMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.Header) {
                validateResolvableType(i, type);
                String strValue3 = ((retrofit2.http.Header) annotation).value();
                Class<?> rawType4 = Utils.getRawType(type);
                if (Iterable.class.isAssignableFrom(rawType4)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.Header(strValue3, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr)).iterable();
                    }
                    Method method4 = this.method;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(rawType4.getSimpleName());
                    sb4.append(" must include generic type (e.g., ");
                    sb4.append(rawType4.getSimpleName());
                    sb4.append("<String>)");
                    throw Utils.parameterError(method4, i, StringBuilderCache.release(sb4), new Object[0]);
                }
                if (rawType4.isArray()) {
                    return new ParameterHandler.Header(strValue3, this.retrofit.stringConverter(boxIfPrimitive(rawType4.getComponentType()), annotationArr)).array();
                }
                return new ParameterHandler.Header(strValue3, this.retrofit.stringConverter(type, annotationArr));
            }
            if (annotation instanceof retrofit2.http.HeaderMap) {
                validateResolvableType(i, type);
                Class<?> rawType5 = Utils.getRawType(type);
                if (Map.class.isAssignableFrom(rawType5)) {
                    Type supertype2 = Utils.getSupertype(type, rawType5, Map.class);
                    if (supertype2 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) supertype2;
                        Type parameterUpperBound2 = Utils.getParameterUpperBound(0, parameterizedType2);
                        if (String.class == parameterUpperBound2) {
                            return new ParameterHandler.HeaderMap(this.method, i, this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType2), annotationArr));
                        }
                        Method method5 = this.method;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("@HeaderMap keys must be of type String: ");
                        sb5.append(parameterUpperBound2);
                        throw Utils.parameterError(method5, i, StringBuilderCache.release(sb5), new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@HeaderMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.Field) {
                validateResolvableType(i, type);
                if (this.isFormEncoded) {
                    retrofit2.http.Field field = (retrofit2.http.Field) annotation;
                    String strValue4 = field.value();
                    boolean zEncoded3 = field.encoded();
                    this.gotField = true;
                    Class<?> rawType6 = Utils.getRawType(type);
                    if (Iterable.class.isAssignableFrom(rawType6)) {
                        if (type instanceof ParameterizedType) {
                            return new ParameterHandler.Field(strValue4, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr), !zEncoded3).iterable();
                        }
                        Method method6 = this.method;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(rawType6.getSimpleName());
                        sb6.append(" must include generic type (e.g., ");
                        sb6.append(rawType6.getSimpleName());
                        sb6.append("<String>)");
                        throw Utils.parameterError(method6, i, StringBuilderCache.release(sb6), new Object[0]);
                    }
                    if (rawType6.isArray()) {
                        return new ParameterHandler.Field(strValue4, this.retrofit.stringConverter(boxIfPrimitive(rawType6.getComponentType()), annotationArr), !zEncoded3).array();
                    }
                    return new ParameterHandler.Field(strValue4, this.retrofit.stringConverter(type, annotationArr), !zEncoded3);
                }
                throw Utils.parameterError(this.method, i, "@Field parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.FieldMap) {
                validateResolvableType(i, type);
                if (this.isFormEncoded) {
                    Class<?> rawType7 = Utils.getRawType(type);
                    if (Map.class.isAssignableFrom(rawType7)) {
                        Type supertype3 = Utils.getSupertype(type, rawType7, Map.class);
                        if (supertype3 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) supertype3;
                            Type parameterUpperBound3 = Utils.getParameterUpperBound(0, parameterizedType3);
                            if (String.class == parameterUpperBound3) {
                                Converter<T, String> converterStringConverter = this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType3), annotationArr);
                                this.gotField = true;
                                return new ParameterHandler.FieldMap(this.method, i, converterStringConverter, !((retrofit2.http.FieldMap) annotation).encoded());
                            }
                            Method method7 = this.method;
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("@FieldMap keys must be of type String: ");
                            sb7.append(parameterUpperBound3);
                            throw Utils.parameterError(method7, i, StringBuilderCache.release(sb7), new Object[0]);
                        }
                        throw Utils.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.Part) {
                if (this.isMultipart) {
                    retrofit2.http.Part part = (retrofit2.http.Part) annotation;
                    this.gotPart = true;
                    ParameterHandler<?> parameterHandlerPartAdapt = partAdapt(type, part.value(), part.encoding());
                    if (parameterHandlerPartAdapt != null) {
                        return parameterHandlerPartAdapt;
                    }
                    return new ParameterHandler.Part(this.method, i, part.value(), this.retrofit.requestBodyConverter(type, annotationArr, this.methodAnnotations));
                }
                throw Utils.parameterError(this.method, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.PartMap) {
                validateResolvableType(i, type);
                if (this.isMultipart) {
                    this.gotPart = true;
                    Class<?> rawType8 = Utils.getRawType(type);
                    if (Map.class.isAssignableFrom(rawType8)) {
                        Type supertype4 = Utils.getSupertype(type, rawType8, Map.class);
                        if (supertype4 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType4 = (ParameterizedType) supertype4;
                            Type parameterUpperBound4 = Utils.getParameterUpperBound(0, parameterizedType4);
                            if (String.class == parameterUpperBound4) {
                                Type parameterUpperBound5 = Utils.getParameterUpperBound(1, parameterizedType4);
                                if (!MultipartBody.Part.class.isAssignableFrom(Utils.getRawType(parameterUpperBound5))) {
                                    return new ParameterHandler.PartMap(this.method, i, this.retrofit.requestBodyConverter(parameterUpperBound5, annotationArr, this.methodAnnotations), ((retrofit2.http.PartMap) annotation).encoding());
                                }
                                throw Utils.parameterError(this.method, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            Method method8 = this.method;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("@PartMap keys must be of type String: ");
                            sb8.append(parameterUpperBound4);
                            throw Utils.parameterError(method8, i, StringBuilderCache.release(sb8), new Object[0]);
                        }
                        throw Utils.parameterError(this.method, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw Utils.parameterError(this.method, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.Body) {
                validateResolvableType(i, type);
                if (!this.isFormEncoded && !this.isMultipart) {
                    if (!this.gotBody) {
                        ParameterHandler<?> parameterHandlerBodyAdapt = bodyAdapt(type);
                        if (parameterHandlerBodyAdapt != null) {
                            this.gotBody = true;
                            return parameterHandlerBodyAdapt;
                        }
                        try {
                            Converter<T, TypedOutput> converterRequestBodyConverter = this.retrofit.requestBodyConverter(type, annotationArr, this.methodAnnotations);
                            this.gotBody = true;
                            return new ParameterHandler.Body(this.method, i, this.isCustomMethod, converterRequestBodyConverter);
                        } catch (RuntimeException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ret.RequestFactory$Builder", "parseSquareParameterAnnotation", "java/lang/RuntimeException", ProfileManager.VERSION);
                            throw Utils.parameterError(this.method, e, i, "Unable to create @Body converter for %s", type);
                        }
                    }
                    throw Utils.parameterError(this.method, i, "Multiple @Body method annotations found.", new Object[0]);
                }
                throw Utils.parameterError(this.method, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
            }
            if (annotation instanceof retrofit2.http.Tag) {
                validateResolvableType(i, type);
                Class<?> rawType9 = Utils.getRawType(type);
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    ParameterHandler<?> parameterHandler = this.parameterHandlers[i2];
                    if ((parameterHandler instanceof ParameterHandler.Tag) && ((ParameterHandler.Tag) parameterHandler).cls.equals(rawType9)) {
                        Method method9 = this.method;
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("@Tag type ");
                        sb9.append(rawType9.getName());
                        sb9.append(" is duplicate of parameter #");
                        sb9.append(i2 + 1);
                        sb9.append(" and would always overwrite its value.");
                        throw Utils.parameterError(method9, i, StringBuilderCache.release(sb9), new Object[0]);
                    }
                }
                return new ParameterHandler.Tag(rawType9);
            }
            return null;
        }
    }

    public void setRetrofitMetrics(RetrofitMetrics retrofitMetrics) {
        this.retrofitMetrics = retrofitMetrics;
    }

    public T toResponse(TypedInput typedInput) {
        return this.responseConverter.convert(typedInput);
    }

    public RequestFactory(Builder builder) {
        this.clientProvider = builder.retrofit.clientProvider();
        this.interceptors = builder.retrofit.interceptors();
        this.httpExecutor = builder.retrofit.httpExecutor();
        this.server = builder.retrofit.server();
        this.responseConverter = builder.responseConverter;
        this.httpMethod = builder.httpMethod;
        this.relativeUrl = builder.relativeUrl;
        this.hasBody = builder.hasBody;
        this.isFormEncoded = builder.isFormEncoded;
        this.isMultipart = builder.isMultipart;
        this.parameterHandlers = builder.parameterHandlers;
        this.headers = builder.headers;
        this.contentTypeHeader = builder.contentTypeHeader;
        this.priorityLevel = builder.priorityLevel;
        this.requestPriorityLevel = builder.requestPriorityLevel;
        this.serviceType = builder.serviceType;
        boolean z = builder.isResponseStreaming;
        this.isResponseStreaming = z;
        this.maxLength = builder.maxLength;
        this.addCommonParam = builder.addCommonParam;
        this.commonParamLevel = builder.commonParamLevel;
        this.extraInfo = builder.extraInfo;
        this.method = builder.method;
        this.cacheServer = builder.retrofit.cacheServer();
        this.isKotlinSuspendFunction = builder.isKotlinSuspendFunction;
        RetrofitMetrics retrofitMetrics = builder.retrofitMetrics;
        this.retrofitMetrics = retrofitMetrics;
        retrofitMetrics.isResponseStreaming = z;
        this.enableRecordFormFields = builder.enableRecordFormFields;
    }

    public Request toRequest(ExpandCallback expandCallback, Object... objArr) {
        int length;
        RequestBuilder requestBuilder = new RequestBuilder(this.httpMethod, this.server, this.relativeUrl, this.headers, this.contentTypeHeader, this.priorityLevel, this.requestPriorityLevel, this.isResponseStreaming, this.maxLength, this.addCommonParam, this.commonParamLevel, this.extraInfo, this.hasBody, this.isFormEncoded, this.isMultipart, this.serviceType, this.enableRecordFormFields);
        ParameterHandler<?>[] parameterHandlerArr = this.parameterHandlers;
        if (objArr != null) {
            length = objArr.length;
        } else {
            length = 0;
        }
        if (length == parameterHandlerArr.length) {
            if (this.isKotlinSuspendFunction) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(objArr[i]);
                parameterHandlerArr[i].apply(requestBuilder, objArr[i]);
            }
            requestBuilder.addTag(Invocation.class, new Invocation(this.method, arrayList));
            return requestBuilder.build(expandCallback);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Argument count (");
        sb.append(length);
        sb.append(") doesn't match expected count (");
        sb.append(parameterHandlerArr.length);
        sb.append(")");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static RequestFactory parseAnnotations(Retrofit retrofit, Method method, RetrofitMetrics retrofitMetrics) {
        return new Builder(retrofit, method, retrofitMetrics).build();
    }
}
