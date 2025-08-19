package com.bytedance.common.jato.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class UnsafeProxy {
    public static Object sUnsafe;
    public static Class sUnsafeClass;

    static {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
            sUnsafeClass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            sUnsafe = getUnsafe(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.uti.UnsafeProxy", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static Object getUnsafe(Class<?> cls) {
        return invokeStaticMethod(getMethod(cls, "getUnsafe", new Class[0]), new Object[0]);
    }

    public static long objectFieldOffset(Field field) {
        Object objInvokeMethod = invokeMethod(getMethod(sUnsafeClass, "objectFieldOffset", Field.class), sUnsafe, field);
        if (objInvokeMethod == null) {
            return 0L;
        }
        return ((Long) objInvokeMethod).longValue();
    }

    public static Object invokeStaticMethod(Method method, Object... objArr) {
        return invokeMethod(method, null, objArr);
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            if (clsArr != null) {
                return cls.getDeclaredMethod(str, clsArr);
            }
            return cls.getDeclaredMethod(str, new Class[0]);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.uti.UnsafeProxy", "gmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Object invokeMethod(Method method, Object obj, Object... objArr) {
        if (method != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.uti.UnsafeProxy", "inv1met", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    public static long putObject(Object obj, long j, Object obj2) {
        Object objInvokeMethod = invokeMethod(getMethod(sUnsafeClass, "putObject", Object.class, Long.TYPE, Object.class), sUnsafe, obj, Long.valueOf(j), obj2);
        if (objInvokeMethod == null) {
            return 0L;
        }
        return ((Long) objInvokeMethod).longValue();
    }
}
