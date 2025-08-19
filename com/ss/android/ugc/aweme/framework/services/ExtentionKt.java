package com.ss.android.ugc.aweme.framework.services;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes12.dex */
public final class ExtentionKt {
    public static final /* synthetic */ <T> T getService(KClass<T> kClass) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) serviceManager.getService(Object.class);
    }

    public static final /* synthetic */ <T> Set<T> getServices(KClass<T> kClass) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.reifiedOperationMarker(4, "T");
        Set<T> services = serviceManager.getServices(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(services, "ServiceManager.get().getServices(T::class.java)");
        return services;
    }

    public static final /* synthetic */ <T> T getService(Class<T> cls) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) serviceManager.getService(Object.class);
    }

    public static final /* synthetic */ <T> Set<T> getServices(Class<T> cls) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.reifiedOperationMarker(4, "T");
        Set<T> services = serviceManager.getServices(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(services, "ServiceManager.get().getServices(T::class.java)");
        return services;
    }
}
