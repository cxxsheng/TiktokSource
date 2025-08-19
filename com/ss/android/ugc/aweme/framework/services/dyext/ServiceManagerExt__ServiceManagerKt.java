package com.ss.android.ugc.aweme.framework.services.dyext;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.framework.services.DowngradeImplManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes47.dex */
public final /* synthetic */ class ServiceManagerExt__ServiceManagerKt {
    public static final <T> T getOrDowngrade(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (T) getOrDowngrade$ServiceManagerExt__ServiceManagerKt(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final <T> T getOrDowngrade$ServiceManagerExt__ServiceManagerKt(Class<T> cls) {
        T t2 = (T) getOrNull$ServiceManagerExt__ServiceManagerKt(cls);
        if (t2 == null) {
            return (T) DowngradeImplManager.getInstance().getDowngradeImpl(cls);
        }
        return t2;
    }

    public static final <T> T getOrNull(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (T) getOrNull$ServiceManagerExt__ServiceManagerKt(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final <T> T getOrNull$ServiceManagerExt__ServiceManagerKt(Class<T> cls) {
        Hive.INSTANCE.getClass();
        return (T) Hive.LIZIZ(cls);
    }

    public static final boolean isReady(String pluginPackageName) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        Hive.INSTANCE.getClass();
        return Hive.LIZJ(pluginPackageName);
    }

    public static final <T> T getOrDowngrade(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (T) getOrDowngrade$ServiceManagerExt__ServiceManagerKt(cls);
    }

    public static final <T> T getOrNull(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (T) getOrNull$ServiceManagerExt__ServiceManagerKt(cls);
    }

    public static final <T> T getOrElse(Class<T> cls, Function0<? extends T> defaultGetter) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(defaultGetter, "defaultGetter");
        return (T) getOrElse$ServiceManagerExt__ServiceManagerKt(cls, defaultGetter);
    }

    public static final <T> T getOrElse$ServiceManagerExt__ServiceManagerKt(Class<T> cls, Function0<? extends T> function0) {
        T t2 = (T) getOrNull$ServiceManagerExt__ServiceManagerKt(cls);
        if (t2 == null) {
            return function0.invoke();
        }
        return t2;
    }

    public static final <T> T getOrDefault(Class<T> cls, T t2) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(t2, "default");
        T t3 = (T) getOrNull$ServiceManagerExt__ServiceManagerKt(cls);
        if (t3 != null) {
            return t3;
        }
        return t2;
    }

    public static final <T> T getOrElse(KClass<T> kClass, Function0<? extends T> defaultGetter) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(defaultGetter, "defaultGetter");
        return (T) getOrElse$ServiceManagerExt__ServiceManagerKt(JvmClassMappingKt.getJavaClass((KClass) kClass), defaultGetter);
    }

    public static final boolean isReady(ServiceManager serviceManager, String pluginPackageName) {
        Intrinsics.checkNotNullParameter(serviceManager, "<this>");
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        Hive.INSTANCE.getClass();
        return Hive.LIZJ(pluginPackageName);
    }

    public static final <T> T getOrDefault(KClass<T> kClass, T t2) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(t2, "default");
        T t3 = (T) getOrNull$ServiceManagerExt__ServiceManagerKt(JvmClassMappingKt.getJavaClass((KClass) kClass));
        if (t3 != null) {
            return t3;
        }
        return t2;
    }

    public static final <T> T getOrDowngrade(ServiceManager serviceManager, KClass<T> clz) {
        Intrinsics.checkNotNullParameter(serviceManager, "<this>");
        Intrinsics.checkNotNullParameter(clz, "clz");
        return (T) getOrDowngrade$ServiceManagerExt__ServiceManagerKt(JvmClassMappingKt.getJavaClass((KClass) clz));
    }

    public static final <T> T getOrNull(ServiceManager serviceManager, KClass<T> clz) {
        Intrinsics.checkNotNullParameter(serviceManager, "<this>");
        Intrinsics.checkNotNullParameter(clz, "clz");
        return (T) getOrNull$ServiceManagerExt__ServiceManagerKt(JvmClassMappingKt.getJavaClass((KClass) clz));
    }

    public static final <T> T getOrElse(ServiceManager serviceManager, KClass<T> clz, Function0<? extends T> defaultGetter) {
        Intrinsics.checkNotNullParameter(serviceManager, "<this>");
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(defaultGetter, "defaultGetter");
        return (T) getOrElse$ServiceManagerExt__ServiceManagerKt(JvmClassMappingKt.getJavaClass((KClass) clz), defaultGetter);
    }

    public static final <T> T getOrDefault(ServiceManager serviceManager, KClass<T> clz, T t2) {
        Intrinsics.checkNotNullParameter(serviceManager, "<this>");
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(t2, "default");
        T t3 = (T) serviceManager.getServiceForReal(JvmClassMappingKt.getJavaClass((KClass) clz));
        if (t3 != null) {
            return t3;
        }
        return t2;
    }
}
