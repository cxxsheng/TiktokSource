package com.bytedance.reparo.core;

import X.C638602Uj;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class PatchConstructorHelper {
    public static Map<String, Class> sOriginClassMap = new HashMap();

    public static void collectConstructorClass(Constructor constructor) {
        Class declaringClass = constructor.getDeclaringClass();
        sOriginClassMap.put(declaringClass.getName(), declaringClass);
    }

    public static void changeInstanceDeclaringClass(String str, Object obj) {
        if (!C638602Uj.LJI() || Build.VERSION.SDK_INT >= 26 || TextUtils.isEmpty(str) || !sOriginClassMap.containsKey(str)) {
            return;
        }
        Class cls = sOriginClassMap.get(str);
        if (cls.isInstance(obj)) {
            return;
        }
        synchronized (obj) {
            try {
                Field declaredField = Object.class.getDeclaredField("shadow$_klass_");
                declaredField.setAccessible(true);
                declaredField.set(obj, cls);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.PatchConstructorHelper", "changeInstanceDeclaringClass", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
