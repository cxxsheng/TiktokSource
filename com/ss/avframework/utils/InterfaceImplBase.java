package com.ss.avframework.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class InterfaceImplBase implements InvocationHandler {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public int mHashCode;
    public final Class<?> mMyClazz;
    public WeakReference<Object> mProxy;
    public String mToString;

    public Object getProxy() {
        WeakReference<Object> weakReference = this.mProxy;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public Class<?>[] getAlterParameterTypes(Method method) throws Exception {
        throw new Exception();
    }

    public Method getAlterMethod(Method method) {
        try {
            return this.mMyClazz.getMethod(method.getName(), getAlterParameterTypes(method));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.InterfaceImplBase", "getAlterMethod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public InterfaceImplBase(String str) {
        this.mMyClazz = getClass();
        this.mHashCode = 0;
        this.mToString = "";
        try {
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceImplBase.class.getClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str)}, this);
            if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                this.mProxy = new WeakReference<>(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.InterfaceImplBase", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private Method findMethod(Method method) {
        try {
            return this.mMyClazz.getMethod(method.getName(), method.getParameterTypes());
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.InterfaceImplBase", "finmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            Method alterMethod = getAlterMethod(method);
            if (alterMethod != null) {
                return alterMethod;
            }
            return null;
        }
    }

    public InterfaceImplBase(Class<?> cls) {
        this.mMyClazz = getClass();
        this.mHashCode = 0;
        this.mToString = "";
        try {
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceImplBase.class.getClassLoader(), new Class[]{cls}, this);
            if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                this.mHashCode = hashCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(cls.getName());
                sb.append("@");
                sb.append(this.mHashCode);
                this.mToString = StringBuilderCache.release(sb);
                this.mProxy = new WeakReference<>(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.InterfaceImplBase", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private Object getDefaultValueOfType(Class<?> cls) {
        if (!cls.isPrimitive() || cls == Void.TYPE) {
            return null;
        }
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Character.TYPE) {
            return (char) 0;
        }
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        return null;
    }

    private Object preProcess(Object obj, Method method, Object[] objArr) throws Exception {
        String name = method.getName();
        if (name.equals("toString")) {
            return this.mToString;
        }
        if (name.equals("equals") && objArr != null && objArr.length > 0) {
            boolean z = false;
            if (obj == objArr[0]) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        if (name.equals("hashCode")) {
            return Integer.valueOf(this.mHashCode);
        }
        throw new Exception();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        try {
            return preProcess(obj, method, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.InterfaceImplBase", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                Method methodFindMethod = findMethod(method);
                if (methodFindMethod != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodFindMethod, this, objArr);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.ut.InterfaceImplBase", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return getDefaultValueOfType(method.getReturnType());
        }
    }
}
