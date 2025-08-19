package com.bytedance.retrofit2;

import X.C3118012r;
import com.GlobalProxyLancet;
import com.bytedance.retrofit2.BuiltInConverters;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.cache.ICacheServer;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.monitor.TTNetMonitorInterceptor;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class Retrofit {
    public static volatile CopyOnWriteArrayList<Interceptor> sCommonInterceptors;
    public final ICacheServer cacheServer;
    public final List<CallAdapter.Factory> callAdapterFactories;
    public final Executor callbackExecutor;
    public final Client.Provider clientProvider;
    public final List<Converter.Factory> converterFactories;
    public final Executor httpExecutor;
    public final List<Interceptor> interceptors;
    public final Endpoint server;
    public final Map<Method, ServiceMethod<?>> serviceMethodCache;
    public final ConcurrentHashMap<Method, Object> serviceMethodCacheNew;
    public final boolean validateEagerly;

    public static final class Builder {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public ICacheServer cacheServer;
        public final List<CallAdapter.Factory> callAdapterFactories;
        public Executor callbackExecutor;
        public Client.Provider clientProvider;
        public final List<Converter.Factory> converterFactories;
        public Endpoint endpoint;
        public Executor httpExecutor;
        public final List<Interceptor> interceptors;
        public final Platform platform;
        public boolean validateEagerly;

        public Retrofit build() {
            return com_bytedance_retrofit2_Retrofit$Builder_com_ss_android_ugc_aweme_net_lancet_RetrofitFactoryLancet_build(this);
        }

        public List<CallAdapter.Factory> callAdapterFactories() {
            return this.callAdapterFactories;
        }

        public List<Converter.Factory> converterFactories() {
            return this.converterFactories;
        }

        public Builder() {
            this(Platform.get());
        }

        public Retrofit com_bytedance_retrofit2_Retrofit$Builder__build$___twin___() {
            if (this.endpoint != null) {
                if (this.clientProvider != null) {
                    if (this.httpExecutor != null) {
                        Executor executorDefaultCallbackExecutor = this.callbackExecutor;
                        if (executorDefaultCallbackExecutor == null) {
                            executorDefaultCallbackExecutor = this.platform.defaultCallbackExecutor();
                        }
                        ArrayList arrayList = new ArrayList(this.callAdapterFactories);
                        arrayList.addAll(this.platform.defaultCallAdapterFactories(executorDefaultCallbackExecutor));
                        ArrayList arrayList2 = new ArrayList(this.converterFactories.size() + 1 + this.platform.defaultConverterFactoriesSize());
                        arrayList2.add(new BuiltInConverters());
                        arrayList2.addAll(this.converterFactories);
                        arrayList2.addAll(this.platform.defaultConverterFactories());
                        if (Retrofit.sCommonInterceptors != null) {
                            Iterator<Interceptor> it = Retrofit.sCommonInterceptors.iterator();
                            while (it.hasNext()) {
                                Interceptor next = it.next();
                                if (!this.interceptors.contains(next)) {
                                    this.interceptors.add(next);
                                }
                            }
                        }
                        return new Retrofit(this.endpoint, this.clientProvider, this.interceptors, arrayList2, arrayList, this.httpExecutor, executorDefaultCallbackExecutor, this.validateEagerly, this.cacheServer);
                    }
                    throw new IllegalStateException("HttpExecutor may not be null.");
                }
                throw new IllegalStateException("ClientProvider may not be null.");
            }
            throw new IllegalStateException("Endpoint may not be null.");
        }

        public Builder cacheServer(ICacheServer iCacheServer) {
            this.cacheServer = iCacheServer;
            return this;
        }

        public Builder validateEagerly(boolean z) {
            this.validateEagerly = z;
            return this;
        }

        public Builder addCallAdapterFactory(CallAdapter.Factory factory) {
            List<CallAdapter.Factory> list = this.callAdapterFactories;
            Utils.checkNotNull(factory, "factory == null");
            list.add(factory);
            return this;
        }

        public Builder addConverterFactory(Converter.Factory factory) {
            List<Converter.Factory> list = this.converterFactories;
            Utils.checkNotNull(factory, "factory == null");
            list.add(factory);
            return this;
        }

        public Builder addInterceptor(Interceptor interceptor) {
            Utils.checkNotNull(interceptor, "interceptor == null");
            this.interceptors.add(interceptor);
            return this;
        }

        public Builder callbackExecutor(Executor executor) {
            Utils.checkNotNull(executor, "executor == null");
            this.callbackExecutor = executor;
            return this;
        }

        public Builder client(Client.Provider provider) {
            Utils.checkNotNull(provider, "provider == null");
            provider(provider);
            return this;
        }

        public Builder httpExecutor(Executor executor) {
            Utils.checkNotNull(executor, "httpExecutor == null");
            this.httpExecutor = executor;
            return this;
        }

        public Builder provider(Client.Provider provider) {
            Utils.checkNotNull(provider, "provider == null");
            this.clientProvider = provider;
            return this;
        }

        public Builder removeInterceptor(Interceptor interceptor) {
            Utils.checkNotNull(interceptor, "interceptor == null");
            this.interceptors.remove(interceptor);
            return this;
        }

        public Builder setEndpoint(Endpoint endpoint) {
            if (endpoint != null) {
                this.endpoint = endpoint;
                return this;
            }
            throw new NullPointerException("Endpoint may not be null.");
        }

        public Builder(Platform platform) {
            this.interceptors = new CopyOnWriteArrayList();
            this.converterFactories = new ArrayList();
            this.callAdapterFactories = new ArrayList();
            this.platform = platform;
        }

        public Builder setEndpoint(String str) {
            if (str != null && str.trim().length() != 0) {
                this.endpoint = Endpoints.newFixedEndpoint(str);
                return this;
            }
            throw new NullPointerException("Endpoint may not be blank.");
        }

        public static Retrofit com_bytedance_retrofit2_Retrofit$Builder_com_ss_android_ugc_aweme_net_lancet_RetrofitFactoryLancet_build(Builder builder) {
            if (!NetWorkMonitorGlobalConfig.isReady()) {
                return builder.com_bytedance_retrofit2_Retrofit$Builder__build$___twin___();
            }
            Retrofit retrofitCom_bytedance_retrofit2_Retrofit$Builder__build$___twin___ = builder.com_bytedance_retrofit2_Retrofit$Builder__build$___twin___();
            if (retrofitCom_bytedance_retrofit2_Retrofit$Builder__build$___twin___.interceptors() != null) {
                retrofitCom_bytedance_retrofit2_Retrofit$Builder__build$___twin___.interceptors().add(new TTNetMonitorInterceptor());
                if (!C3118012r.LIZ) {
                    final Interceptor interceptor = retrofitCom_bytedance_retrofit2_Retrofit$Builder__build$___twin___.interceptors().get(0);
                    retrofitCom_bytedance_retrofit2_Retrofit$Builder__build$___twin___.interceptors().set(0, new Interceptor(interceptor) { // from class: X.0HOV
                        public final Interceptor a;

                        {
                            Intrinsics.checkNotNullParameter(interceptor, "firstInterceptor");
                            this.a = interceptor;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:13:0x0060, code lost:
                        
                            if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r2, (java.lang.CharSequence) "application/json", false, 2, (java.lang.Object) null) == false) goto L35;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
                        /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
                        @Override // com.bytedance.retrofit2.intercept.Interceptor
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r12) {
                            /*
                                r11 = this;
                                java.lang.String r0 = "chain"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                                com.bytedance.retrofit2.client.Request r6 = r12.request()
                                kotlin.Lazy r0 = com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob.LIZ
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                                java.lang.String r0 = "request"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                int r0 = com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob.LIZ()
                                r5 = 0
                                java.lang.String r3 = "POST"
                                if (r0 == 0) goto Lfc
                                kotlin.Lazy r0 = com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob.LIZJ
                                java.lang.Object r1 = r0.getValue()
                                java.lang.Object[] r1 = (java.lang.Object[]) r1
                                java.lang.String r0 = r6.getPath()
                                boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
                                if (r0 != 0) goto Lfc
                                java.lang.String r1 = "GET"
                                java.lang.String r0 = r6.getMethod()
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                r4 = 0
                                if (r0 != 0) goto L62
                                java.lang.String r0 = r6.getMethod()
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                                if (r0 == 0) goto Lfc
                                com.bytedance.retrofit2.mime.TypedOutput r0 = r6.getBody()
                                java.lang.String r2 = r0.mimeType()
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                                java.lang.String r0 = "application/x-www-form-urlencoded"
                                r1 = 2
                                boolean r0 = kotlin.text.StringsKt.contains$default(r2, r0, r4, r1, r5)
                                if (r0 != 0) goto L62
                                java.lang.String r0 = "application/json"
                                boolean r0 = kotlin.text.StringsKt.contains$default(r2, r0, r4, r1, r5)
                                if (r0 == 0) goto Lfc
                            L62:
                                com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                                android.app.Activity r0 = r0.getCurrentActivity()
                                if (r0 == 0) goto L76
                                android.content.ComponentName r0 = r0.getComponentName()
                                if (r0 == 0) goto L76
                                java.lang.String r10 = r0.getClassName()
                                if (r10 != 0) goto L79
                            L76:
                                java.lang.String r10 = "unknown"
                            L79:
                                long r7 = java.lang.System.currentTimeMillis()
                                com.bytedance.retrofit2.intercept.Interceptor r0 = r11.a
                                com.bytedance.retrofit2.SsResponse r2 = r0.intercept(r12)
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                                java.lang.String r0 = "response"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                                java.util.List r0 = r2.headers()
                                java.util.Iterator r5 = r0.iterator()
                            L94:
                                boolean r0 = r5.hasNext()
                                if (r0 == 0) goto Lfb
                                java.lang.Object r4 = r5.next()
                                com.bytedance.retrofit2.client.Header r4 = (com.bytedance.retrofit2.client.Header) r4
                                java.lang.String r1 = r4.getName()
                                java.lang.String r0 = "x-tt-logid"
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                                if (r0 == 0) goto L94
                                java.lang.String r9 = r4.getValue()
                                kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
                                r5.<init>()
                                java.lang.String r0 = r6.getUrl()
                                r5.element = r0
                                java.lang.String r0 = r6.getMethod()
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                                if (r0 == 0) goto Leb
                                com.bytedance.retrofit2.mime.TypedOutput r0 = r6.getBody()
                                if (r0 == 0) goto Leb
                                java.lang.String r3 = r0.md5Stub()
                                if (r3 == 0) goto Leb
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                T r0 = r5.element
                                java.lang.String r0 = (java.lang.String) r0
                                r1.append(r0)
                                java.lang.String r0 = "&postbodymd5="
                                r1.append(r0)
                                r1.append(r3)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                r5.element = r0
                            Leb:
                                kotlin.Lazy r0 = com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob.LJ
                                java.lang.Object r0 = r0.getValue()
                                android.os.Handler r0 = (android.os.Handler) r0
                                X.02HH r4 = new X.02HH
                                r4.<init>()
                                r0.post(r4)
                            Lfb:
                                return r2
                            Lfc:
                                com.bytedance.retrofit2.intercept.Interceptor r0 = r11.a
                                com.bytedance.retrofit2.SsResponse r0 = r0.intercept(r12)
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C0HOV.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
                        }
                    });
                }
            }
            return retrofitCom_bytedance_retrofit2_Retrofit$Builder__build$___twin___;
        }

        public Builder(Retrofit retrofit) {
            this.interceptors = new CopyOnWriteArrayList();
            this.converterFactories = new ArrayList();
            this.callAdapterFactories = new ArrayList();
            this.platform = Platform.get();
            this.clientProvider = retrofit.clientProvider;
            this.endpoint = retrofit.server;
            for (int i = 1; i < retrofit.interceptors.size() - this.platform.defaultConverterFactoriesSize(); i++) {
                this.interceptors.add(retrofit.interceptors.get(i));
            }
            int size = retrofit.converterFactories.size() - this.platform.defaultConverterFactoriesSize();
            for (int i2 = 1; i2 < size; i2++) {
                this.converterFactories.add(retrofit.converterFactories.get(i2));
            }
            int size2 = retrofit.callAdapterFactories.size() - this.platform.defaultCallAdapterFactoriesSize();
            for (int i3 = 0; i3 < size2; i3++) {
                this.callAdapterFactories.add(retrofit.callAdapterFactories.get(i3));
            }
            this.httpExecutor = retrofit.httpExecutor;
            this.callbackExecutor = retrofit.callbackExecutor;
            this.validateEagerly = retrofit.validateEagerly;
            this.cacheServer = retrofit.cacheServer;
        }
    }

    public ICacheServer cacheServer() {
        return this.cacheServer;
    }

    public List<CallAdapter.Factory> callAdapterFactories() {
        return this.callAdapterFactories;
    }

    public Executor callbackExecutor() {
        return this.callbackExecutor;
    }

    public Client.Provider clientProvider() {
        return this.clientProvider;
    }

    public List<Converter.Factory> converterFactories() {
        return this.converterFactories;
    }

    public Executor httpExecutor() {
        return this.httpExecutor;
    }

    public List<Interceptor> interceptors() {
        return this.interceptors;
    }

    public Endpoint server() {
        return this.server;
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public static void setCommonInterceptor(CopyOnWriteArrayList<Interceptor> copyOnWriteArrayList) {
        sCommonInterceptors = copyOnWriteArrayList;
    }

    public <T> T create(final Class<T> cls) throws SecurityException {
        Utils.validateServiceInterface(cls);
        if (this.validateEagerly) {
            eagerlyValidateMethods(cls);
        }
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.bytedance.retrofit2.Retrofit.1
            public final Platform platform = Platform.get();
            public final Object[] emptyArgs = new Object[0];

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                if (method.getDeclaringClass() == Object.class) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, objArr);
                }
                if (this.platform.isDefaultMethod(method)) {
                    return this.platform.invokeDefaultMethod(method, cls, obj, objArr);
                }
                ServiceMethod<?> serviceMethodLoadServiceMethod = Retrofit.this.loadServiceMethod(method);
                if (objArr == null) {
                    objArr = this.emptyArgs;
                }
                return serviceMethodLoadServiceMethod.invoke(objArr);
            }
        });
    }

    private void eagerlyValidateMethods(Class<?> cls) throws SecurityException {
        Platform platform = Platform.get();
        for (Method method : cls.getDeclaredMethods()) {
            if (!platform.isDefaultMethod(method) && !Modifier.isStatic(method.getModifiers())) {
                loadServiceMethod(method);
            }
        }
    }

    public ServiceMethod<?> loadServiceMethod(Method method) {
        ServiceMethod<?> annotations;
        if (RetrofitConfig.isLoadServiceMethodOptOpen()) {
            return loadServiceMethodNew(method);
        }
        ServiceMethod<?> serviceMethod = this.serviceMethodCache.get(method);
        if (serviceMethod != null) {
            if (serviceMethod instanceof HttpServiceMethod) {
                RetrofitMetrics retrofitMetrics = new RetrofitMetrics();
                retrofitMetrics.bizInvokeRetrofitRequestInterfaceStart(true);
                ((HttpServiceMethod) serviceMethod).requestFactory.setRetrofitMetrics(retrofitMetrics);
            }
            return serviceMethod;
        }
        synchronized (this.serviceMethodCache) {
            annotations = this.serviceMethodCache.get(method);
            if (annotations == null) {
                RetrofitMetrics retrofitMetrics2 = new RetrofitMetrics();
                retrofitMetrics2.bizInvokeRetrofitRequestInterfaceStart(false);
                annotations = ServiceMethod.parseAnnotations(this, method, retrofitMetrics2);
                this.serviceMethodCache.put(method, annotations);
            }
        }
        return annotations;
    }

    public ServiceMethod<?> loadServiceMethodNew(Method method) {
        ServiceMethod<?> serviceMethod;
        Object objPutIfAbsent = this.serviceMethodCacheNew.get(method);
        if (objPutIfAbsent instanceof ServiceMethod) {
            if (objPutIfAbsent instanceof HttpServiceMethod) {
                RetrofitMetrics retrofitMetrics = new RetrofitMetrics();
                retrofitMetrics.bizInvokeRetrofitRequestInterfaceStart(true);
                ((HttpServiceMethod) objPutIfAbsent).requestFactory.setRetrofitMetrics(retrofitMetrics);
            }
            return (ServiceMethod) objPutIfAbsent;
        }
        if (objPutIfAbsent == null) {
            Object obj = new Object();
            synchronized (obj) {
                objPutIfAbsent = this.serviceMethodCacheNew.putIfAbsent(method, obj);
                if (objPutIfAbsent == null) {
                    RetrofitMetrics retrofitMetrics2 = new RetrofitMetrics();
                    retrofitMetrics2.bizInvokeRetrofitRequestInterfaceStart(false);
                    ServiceMethod<?> annotations = ServiceMethod.parseAnnotations(this, method, retrofitMetrics2);
                    this.serviceMethodCacheNew.put(method, annotations);
                    return annotations;
                }
            }
        }
        synchronized (objPutIfAbsent) {
            serviceMethod = (ServiceMethod) this.serviceMethodCacheNew.get(method);
        }
        return serviceMethod;
    }

    public CallAdapter<?, ?> callAdapter(Type type, Annotation[] annotationArr) {
        return nextCallAdapter(null, type, annotationArr);
    }

    public <T> Converter<TypedInput, T> responseBodyConverter(Type type, Annotation[] annotationArr) {
        return nextResponseBodyConverter(null, type, annotationArr);
    }

    public <T> Converter<T, Header> headerConverter(Type type, Annotation[] annotationArr) {
        Utils.checkNotNull(type, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int size = this.converterFactories.size();
        for (int i = 0; i < size; i++) {
            Converter<T, Header> converter = (Converter<T, Header>) this.converterFactories.get(i).headerConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        throw new IllegalArgumentException("Could not locate header converter");
    }

    public <T> Converter<T, Object> objectConverter(Type type, Annotation[] annotationArr) {
        Utils.checkNotNull(type, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int size = this.converterFactories.size();
        for (int i = 0; i < size; i++) {
            Converter<T, Object> converter = (Converter<T, Object>) this.converterFactories.get(i).objectConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        throw new IllegalArgumentException("Could not locate object converter");
    }

    public <T> Converter<T, String> stringConverter(Type type, Annotation[] annotationArr) {
        Utils.checkNotNull(type, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int size = this.converterFactories.size();
        for (int i = 0; i < size; i++) {
            Converter<T, String> converter = (Converter<T, String>) this.converterFactories.get(i).stringConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        return BuiltInConverters.ToStringConverter.INSTANCE;
    }

    public <T> Converter<T, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return nextRequestBodyConverter(null, type, annotationArr, annotationArr2);
    }

    public CallAdapter<?, ?> nextCallAdapter(CallAdapter.Factory factory, Type type, Annotation[] annotationArr) {
        Utils.checkNotNull(type, "returnType == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int iIndexOf = this.callAdapterFactories.indexOf(factory) + 1;
        int size = this.callAdapterFactories.size();
        for (int i = iIndexOf; i < size; i++) {
            CallAdapter<?, ?> callAdapter = this.callAdapterFactories.get(i).get(type, annotationArr, this);
            if (callAdapter != null) {
                return callAdapter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.callAdapterFactories.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.callAdapterFactories.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.callAdapterFactories.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> Converter<TypedInput, T> nextResponseBodyConverter(Converter.Factory factory, Type type, Annotation[] annotationArr) {
        Utils.checkNotNull(type, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int iIndexOf = this.converterFactories.indexOf(factory) + 1;
        int size = this.converterFactories.size();
        for (int i = iIndexOf; i < size; i++) {
            Converter<TypedInput, T> converter = (Converter<TypedInput, T>) this.converterFactories.get(i).responseBodyConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate TypedInput converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.converterFactories.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.converterFactories.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.converterFactories.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> Converter<T, TypedOutput> nextRequestBodyConverter(Converter.Factory factory, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Utils.checkNotNull(type, "type == null");
        Utils.checkNotNull(annotationArr, "parameterAnnotations == null");
        Utils.checkNotNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.converterFactories.indexOf(factory) + 1;
        int size = this.converterFactories.size();
        for (int i = iIndexOf; i < size; i++) {
            Converter<T, TypedOutput> converter = (Converter<T, TypedOutput>) this.converterFactories.get(i).requestBodyConverter(type, annotationArr, annotationArr2, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.converterFactories.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.converterFactories.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.converterFactories.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public Retrofit(Endpoint endpoint, Client.Provider provider, List<Interceptor> list, List<Converter.Factory> list2, List<CallAdapter.Factory> list3, Executor executor, Executor executor2, boolean z) {
        this(endpoint, provider, list, list2, list3, executor, executor2, z, null);
    }

    public Retrofit(Endpoint endpoint, Client.Provider provider, List<Interceptor> list, List<Converter.Factory> list2, List<CallAdapter.Factory> list3, Executor executor, Executor executor2, boolean z, ICacheServer iCacheServer) {
        this.serviceMethodCache = new ConcurrentHashMap();
        this.serviceMethodCacheNew = new ConcurrentHashMap<>();
        this.server = endpoint;
        this.clientProvider = provider;
        this.interceptors = list;
        this.converterFactories = Collections.unmodifiableList(list2);
        this.callAdapterFactories = Collections.unmodifiableList(list3);
        this.httpExecutor = executor;
        this.callbackExecutor = executor2;
        this.validateEagerly = z;
        this.cacheServer = iCacheServer;
    }
}
