package com.bytedance.ugc.ugcwidget;

import X.InterfaceC460160HuN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class UGCServiceManager {
    public static InterfaceC460160HuN callback;
    public static final Map<Class, Object> implMap = new ConcurrentHashMap();

    public static void setCallback(InterfaceC460160HuN interfaceC460160HuN) {
    }

    public static <T> T getService(Class<T> cls) {
        Map<Class, Object> map = implMap;
        T t2 = (T) map.get(cls);
        if (t2 == null) {
            try {
                t2 = (T) checkClass(cls).newInstance(new Object[0]);
                map.put(cls, t2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.u.ugcwidget.UGCServiceManager", "gser", "java/lang/Throwable", ProfileManager.VERSION);
                throw new RuntimeException("UGCServiceManager UNKNOWN exception found with ".concat(cls.getName()), th);
            }
        }
        return t2;
    }

    public static <T> Constructor<T> checkClass(Class<T> cls) {
        int modifiers = cls.getModifiers();
        if (!Modifier.isAbstract(modifiers)) {
            if (!Modifier.isInterface(modifiers)) {
                try {
                    return cls.getConstructor(new Class[0]);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.u.ugcwidget.UGCServiceManager", "checkClass", "java/lang/Throwable", ProfileManager.VERSION);
                    throw new RuntimeException("UGCServiceManager NO matched public constructor found with".concat(cls.getName()));
                }
            }
            throw new RuntimeException("UGCServiceManager DO NOT support interface class with ".concat(cls.getName()));
        }
        throw new RuntimeException("UGCServiceManager DO NOT support abstract class with ".concat(cls.getName()));
    }
}
