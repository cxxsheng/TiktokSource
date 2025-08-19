package com.bytedance.ies.ugc.aweme.plugin.v2.ext;

import com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask;
import com.ss.android.ugc.aweme.framework.services.DowngradeImplManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes47.dex */
public final class ServiceManagerExt {
    public static final <T> T getOrDowngrade(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (T) LIZIZ(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final <T> T getOrNull(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Hive.INSTANCE.getClass();
        return (T) Hive.LIZIZ(clz);
    }

    public static final <T> SPILoadTask<T> loadService(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return Hive.INSTANCE.loadService(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final <T> T LIZIZ(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        T t2 = (T) getOrNull(clz);
        if (t2 == null) {
            return (T) DowngradeImplManager.getInstance().getDowngradeImpl(clz);
        }
        return t2;
    }

    public static final <T> T getOrNull(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (T) getOrNull(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final <T> T LIZ(KClass<T> kClass, T t2) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(t2, "default");
        T t3 = (T) getOrNull(JvmClassMappingKt.getJavaClass((KClass) kClass));
        if (t3 != null) {
            return t3;
        }
        return t2;
    }

    public static final <T> T getOrDowngrade(ServiceManager serviceManager, KClass<T> clz) {
        Intrinsics.checkNotNullParameter(serviceManager, "<this>");
        Intrinsics.checkNotNullParameter(clz, "clz");
        return (T) LIZIZ(JvmClassMappingKt.getJavaClass((KClass) clz));
    }

    public static final <T> T getOrNull(ServiceManager serviceManager, KClass<T> clz) {
        Intrinsics.checkNotNullParameter(serviceManager, "<this>");
        Intrinsics.checkNotNullParameter(clz, "clz");
        return (T) getOrNull(JvmClassMappingKt.getJavaClass((KClass) clz));
    }
}
