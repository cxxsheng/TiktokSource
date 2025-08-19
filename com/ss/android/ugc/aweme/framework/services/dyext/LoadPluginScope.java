package com.ss.android.ugc.aweme.framework.services.dyext;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.Deprecated;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Deprecated(message = "use Hive.getPlugin")
/* loaded from: classes45.dex */
public final class LoadPluginScope {
    public final <T> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ServiceManager.get().getService(clazz);
    }

    public final <T> T getService(KClass<T> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        T t2 = (T) ServiceManager.get().getService(JvmClassMappingKt.getJavaClass((KClass) klass));
        Intrinsics.checkNotNullExpressionValue(t2, "getService(...)");
        return t2;
    }
}
