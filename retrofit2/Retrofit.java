package retrofit2;

import X.AbstractC1637480sbX;
import X.AbstractC19877812jF;
import X.C19878312jK;
import X.C19878412jL;
import X.C19882112jw;
import X.InterfaceC1637510sba;
import com.GlobalProxyLancet;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* loaded from: classes35.dex */
public final class Retrofit {
    public final HttpUrl baseUrl;
    public final List<AbstractC1637480sbX> callAdapterFactories;
    public final Call.Factory callFactory;
    public final Executor callbackExecutor;
    public final List<Converter.Factory> converterFactories;
    public final Map<Method, AbstractC19877812jF<?>> serviceMethodCache = new ConcurrentHashMap();
    public final boolean validateEagerly;

    public HttpUrl baseUrl() {
        return this.baseUrl;
    }

    public List<AbstractC1637480sbX> callAdapterFactories() {
        return this.callAdapterFactories;
    }

    public Call.Factory callFactory() {
        return this.callFactory;
    }

    public Executor callbackExecutor() {
        return this.callbackExecutor;
    }

    public List<Converter.Factory> converterFactories() {
        return this.converterFactories;
    }

    public C19878312jK newBuilder() {
        return new C19878312jK(this);
    }

    private void eagerlyValidateMethods(Class<?> cls) throws SecurityException {
        C19878412jL c19878412jL = C19878412jL.LIZ;
        for (Method method : cls.getDeclaredMethods()) {
            if (!c19878412jL.LJI(method) && !Modifier.isStatic(method.getModifiers())) {
                loadServiceMethod(method);
            }
        }
    }

    public <T> T create(final Class<T> cls) throws SecurityException {
        if (cls.isInterface()) {
            if (cls.getInterfaces().length <= 0) {
                if (this.validateEagerly) {
                    eagerlyValidateMethods(cls);
                }
                return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.12jY
                    public final C19878412jL a = C19878412jL.LIZ;
                    public final Object[] b = new Object[0];

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        if (method.getDeclaringClass() == Object.class) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, objArr);
                        }
                        if (this.a.LJI(method)) {
                            return this.a.LJFF(method, cls, obj, objArr);
                        }
                        AbstractC19877812jF<?> abstractC19877812jFLoadServiceMethod = this.d.loadServiceMethod(method);
                        if (objArr == null) {
                            objArr = this.b;
                        }
                        return abstractC19877812jFLoadServiceMethod.LIZ(objArr);
                    }
                });
            }
            throw new IllegalArgumentException("API interfaces must not extend other interfaces.");
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public AbstractC19877812jF<?> loadServiceMethod(Method method) {
        AbstractC19877812jF<?> abstractC19877812jFLIZIZ;
        AbstractC19877812jF<?> abstractC19877812jF = this.serviceMethodCache.get(method);
        if (abstractC19877812jF != null) {
            return abstractC19877812jF;
        }
        synchronized (this.serviceMethodCache) {
            abstractC19877812jFLIZIZ = this.serviceMethodCache.get(method);
            if (abstractC19877812jFLIZIZ == null) {
                abstractC19877812jFLIZIZ = AbstractC19877812jF.LIZIZ(this, method);
                this.serviceMethodCache.put(method, abstractC19877812jFLIZIZ);
            }
        }
        return abstractC19877812jFLIZIZ;
    }

    public InterfaceC1637510sba<?, ?> callAdapter(Type type, Annotation[] annotationArr) {
        return nextCallAdapter(null, type, annotationArr);
    }

    public <T> Converter<ResponseBody, T> responseBodyConverter(Type type, Annotation[] annotationArr) {
        return nextResponseBodyConverter(null, type, annotationArr);
    }

    public <T> Converter<T, String> stringConverter(Type type, Annotation[] annotationArr) {
        C19882112jw.LIZ(type, "type == null");
        C19882112jw.LIZ(annotationArr, "annotations == null");
        int size = this.converterFactories.size();
        for (int i = 0; i < size; i++) {
            Converter<T, String> converter = (Converter<T, String>) this.converterFactories.get(i).stringConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        return new Converter<Object, String>() { // from class: X.12jf
            @Override // retrofit2.Converter
            public final String convert(Object obj) {
                return obj.toString();
            }
        };
    }

    public <T> Converter<T, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return nextRequestBodyConverter(null, type, annotationArr, annotationArr2);
    }

    public InterfaceC1637510sba<?, ?> nextCallAdapter(AbstractC1637480sbX abstractC1637480sbX, Type type, Annotation[] annotationArr) {
        C19882112jw.LIZ(type, "returnType == null");
        C19882112jw.LIZ(annotationArr, "annotations == null");
        int iIndexOf = this.callAdapterFactories.indexOf(abstractC1637480sbX) + 1;
        int size = this.callAdapterFactories.size();
        for (int i = iIndexOf; i < size; i++) {
            InterfaceC1637510sba<?, ?> interfaceC1637510sbaLIZ = this.callAdapterFactories.get(i).LIZ(type, annotationArr);
            if (interfaceC1637510sbaLIZ != null) {
                return interfaceC1637510sbaLIZ;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (abstractC1637480sbX != null) {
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

    public <T> Converter<ResponseBody, T> nextResponseBodyConverter(Converter.Factory factory, Type type, Annotation[] annotationArr) {
        C19882112jw.LIZ(type, "type == null");
        C19882112jw.LIZ(annotationArr, "annotations == null");
        int iIndexOf = this.converterFactories.indexOf(factory) + 1;
        int size = this.converterFactories.size();
        for (int i = iIndexOf; i < size; i++) {
            Converter<ResponseBody, T> converter = (Converter<ResponseBody, T>) this.converterFactories.get(i).responseBodyConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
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

    public <T> Converter<T, RequestBody> nextRequestBodyConverter(Converter.Factory factory, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        C19882112jw.LIZ(type, "type == null");
        C19882112jw.LIZ(annotationArr, "parameterAnnotations == null");
        C19882112jw.LIZ(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.converterFactories.indexOf(factory) + 1;
        int size = this.converterFactories.size();
        for (int i = iIndexOf; i < size; i++) {
            Converter<T, RequestBody> converter = (Converter<T, RequestBody>) this.converterFactories.get(i).requestBodyConverter(type, annotationArr, annotationArr2, this);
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

    public Retrofit(Call.Factory factory, HttpUrl httpUrl, List<Converter.Factory> list, List<AbstractC1637480sbX> list2, Executor executor, boolean z) {
        this.callFactory = factory;
        this.baseUrl = httpUrl;
        this.converterFactories = list;
        this.callAdapterFactories = list2;
        this.callbackExecutor = executor;
        this.validateEagerly = z;
    }
}
