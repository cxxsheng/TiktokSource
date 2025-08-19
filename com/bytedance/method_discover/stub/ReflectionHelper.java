package com.bytedance.method_discover.stub;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ReflectionHelper {
    public static String getConstructorSignature(Constructor<?> constructor) {
        StringBuilder sb = new StringBuilder("(");
        for (Class<?> cls : constructor.getParameterTypes()) {
            sb.append(getTypeSignature(cls));
        }
        sb.append(")V");
        return sb.toString();
    }

    public static String getMethodSignature(Method method) {
        StringBuilder sb = new StringBuilder("(");
        for (Class<?> cls : method.getParameterTypes()) {
            sb.append(getTypeSignature(cls));
        }
        sb.append(")");
        sb.append(getTypeSignature(method.getReturnType()));
        return sb.toString();
    }

    public static Map<String, String> getMethodsInfo(String str) throws SecurityException {
        HashMap map = new HashMap();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str.replace('/', '.'));
            for (Method method : clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethods()) {
                map.put(method.getName(), getMethodSignature(method));
            }
            for (Constructor<?> constructor : clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructors()) {
                map.put("<init>", getConstructorSignature(constructor));
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.method_discover.stub.ReflectionHelper", "getMethodsInfo", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return map;
    }

    public static String getTypeSignature(Class<?> cls) {
        if (cls.isArray()) {
            return cls.getName();
        }
        if (cls == Void.TYPE) {
            return "V";
        }
        if (cls == Integer.TYPE) {
            return "I";
        }
        if (cls == Byte.TYPE) {
            return "B";
        }
        if (cls == Short.TYPE) {
            return "S";
        }
        if (cls == Long.TYPE) {
            return "J";
        }
        if (cls == Float.TYPE) {
            return "F";
        }
        if (cls == Double.TYPE) {
            return "D";
        }
        if (cls == Character.TYPE) {
            return "C";
        }
        if (cls == Boolean.TYPE) {
            return "Z";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("L");
        sb.append(cls.getName().replace('.', '/'));
        sb.append(";");
        return StringBuilderCache.release(sb);
    }
}
