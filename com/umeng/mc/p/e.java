package com.umeng.mc.p;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.umeng.message.common.UPLog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class e {
    public static Class<?> a(String str) {
        ClassLoader contextClassLoader = ThreadMethodProxy.currentThread().getContextClassLoader();
        if (contextClassLoader == null) {
            contextClassLoader = e.class.getClassLoader();
        }
        try {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, true, contextClassLoader);
            } catch (Throwable unused) {
                return null;
            }
        } catch (Throwable unused2) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, true, e.class.getClassLoader());
        }
    }

    public static Object a(Field field, Object obj) {
        if (field != null) {
            try {
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                return field.get(obj);
            } catch (Throwable th) {
                UPLog.e("", "getFiledValue failed:", th.getMessage());
                return null;
            }
        }
        return null;
    }

    public static Field a(String str, String str2) {
        Class<?> clsA;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsA = a(str)) == null) {
            return null;
        }
        try {
            return clsA.getField(str2);
        } catch (Throwable th) {
            UPLog.e("", "getFiled failed, cls:", str, " filed:", str2, " msg:", th.getMessage());
            return null;
        }
    }

    public static Object a(String str, Class<?>[] clsArr, Object[] objArr) {
        Class<?> clsA = a(str);
        if (clsA != null) {
            try {
                return clsA.getConstructor(clsArr).newInstance(objArr);
            } catch (Throwable th) {
                UPLog.e("", "newInstance failed, cls:", str, " msg:", th.getMessage());
                return null;
            }
        }
        return null;
    }

    public static Object a(Method method, Object obj, Object[] objArr) {
        if (method == null) {
            return null;
        }
        try {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
        } catch (Throwable th) {
            UPLog.e("", "invoke failed:", th.getMessage());
            return null;
        }
    }

    public static Method a(String str, String str2, Class<?>... clsArr) {
        Class<?> clsA;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsA = a(str)) == null) {
            return null;
        }
        try {
            return clsA.getDeclaredMethod(str2, clsArr);
        } catch (Throwable th) {
            UPLog.e("", "getMethod failed, cls:", str, " method:", str2, " msg:", th.getMessage());
            return null;
        }
    }

    public static Object a(String str, String str2, Class<?>[] clsArr, Object obj, Object[] objArr) {
        Method methodA = a(str, str2, clsArr);
        if (methodA != null) {
            return a(methodA, obj, objArr);
        }
        return null;
    }
}
