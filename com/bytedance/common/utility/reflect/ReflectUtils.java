package com.bytedance.common.utility.reflect;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class ReflectUtils {
    public static Object getFiledValue(Object obj, Class<?> cls) {
        if (obj != null && cls != null) {
            try {
                Field[] declaredFields = obj.getClass().getDeclaredFields();
                for (int i = 0; i < declaredFields.length; i++) {
                    declaredFields[i].setAccessible(true);
                    if (declaredFields[i].getType().getName().equals(cls.getName())) {
                        return declaredFields[i].get(obj);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.ref24.ref14", "gfil5va", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return null;
    }

    public static Object invokeMethod(Class<?> cls, String str, Object... objArr) {
        return invokeMethod(cls, str, null, null, objArr);
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>[] clsArr) {
        Method declaredMethod = null;
        if (cls != null && !StringUtils.isEmpty(str)) {
            try {
                declaredMethod = cls.getMethod(str, clsArr);
                return declaredMethod;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.ref24.ref14", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    return declaredMethod;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.com.uti1.ref24.ref14", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return declaredMethod;
    }

    public static Object invokeMethod(Class<?> cls, String str, Class<?>[] clsArr, Object[] objArr, Object... objArr2) {
        if (cls != null && !StringUtils.isEmpty(str)) {
            if (clsArr == null) {
                clsArr = new Class[0];
            }
            if (objArr == null) {
                objArr = new Object[0];
            }
            try {
                Method method = getMethod(cls, str, clsArr);
                if (method == null) {
                    return null;
                }
                method.setAccessible(true);
                if (objArr2 != null && objArr2.length > 0) {
                    return method.invoke(objArr2[0], objArr);
                }
                return method.invoke(null, objArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.ref24.ref14", "inv1met", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
