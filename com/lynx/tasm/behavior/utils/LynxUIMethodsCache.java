package com.lynx.tasm.behavior.utils;

import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class LynxUIMethodsCache {
    public static HashMap<Class, HashMap<String, Method>> CLASS_METHODS_CACHE = new HashMap<>();

    public static HashMap<String, Method> getNativeMethodsForLynxUIClass(Class<? extends LynxBaseUI> cls) {
        if (cls == null) {
            return null;
        }
        return extractNativeMethodsForLynxUIClass(cls);
    }

    public static HashMap<String, Method> extractNativeMethodsForLynxUIClass(Class<?> cls) throws SecurityException {
        if (CLASS_METHODS_CACHE.containsKey(cls)) {
            return CLASS_METHODS_CACHE.get(cls);
        }
        HashMap<String, Method> map = new HashMap<>();
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getAnnotation(LynxUIMethod.class) != null) {
                map.put(method.getName(), method);
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            map.putAll(extractNativeMethodsForLynxUIClass(superclass));
        }
        CLASS_METHODS_CACHE.put(cls, map);
        return map;
    }
}
