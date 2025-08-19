package okhttp3.internal.platform;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes21.dex */
public class OptionalMethod<T> {
    public final String methodName;
    public final Class[] methodParams;
    public final Class<?> returnType;

    public boolean isSupported(T t2) {
        if (getMethod(t2.getClass()) != null) {
            return true;
        }
        return false;
    }

    private Method getMethod(Class<?> cls) {
        Method publicMethod;
        Class<?> cls2;
        String str = this.methodName;
        if (str == null || ((publicMethod = getPublicMethod(cls, str, this.methodParams)) != null && (cls2 = this.returnType) != null && !cls2.isAssignableFrom(publicMethod.getReturnType()))) {
            return null;
        }
        return publicMethod;
    }

    public Object invokeOptional(T t2, Object... objArr) {
        Method method = getMethod(t2.getClass());
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        if (method == null) {
            return null;
        }
        try {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, objArr);
            return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (IllegalAccessException unused) {
            return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        }
    }

    public Object invokeOptionalWithoutCheckedException(T t2, Object... objArr) {
        try {
            return invokeOptional(t2, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw targetException;
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object invokeWithoutCheckedException(T t2, Object... objArr) {
        try {
            return invoke(t2, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw targetException;
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object invoke(T t2, Object... objArr) {
        Method method = getMethod(t2.getClass());
        if (method != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, objArr);
            } catch (IllegalAccessException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpectedly could not call: ");
                sb.append(method);
                AssertionError assertionError = new AssertionError(StringBuilderCache.release(sb));
                assertionError.initCause(e);
                throw assertionError;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Method ");
        sb2.append(this.methodName);
        sb2.append(" not supported for object ");
        sb2.append(t2);
        throw new AssertionError(StringBuilderCache.release(sb2));
    }

    public OptionalMethod(Class<?> cls, String str, Class... clsArr) {
        this.returnType = cls;
        this.methodName = str;
        this.methodParams = clsArr;
    }

    public static Method getPublicMethod(Class<?> cls, String str, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        try {
            Method method = cls.getMethod(str, clsArr);
            if ((method.getModifiers() & 1) == 0) {
                return null;
            }
            return method;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
