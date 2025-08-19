package com.oplus.pantanal.seedling.convertor;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ConvertorFactory {
    public static final ConvertorFactory INSTANCE = new ConvertorFactory();
    public static final ConcurrentHashMap<Class<? extends IConvertor<?, ?>>, IConvertor<?, ?>> factoryCache = new ConcurrentHashMap<>();

    public final <T, R> IConvertor<T, R> get(Class<? extends IConvertor<T, R>> clazz) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ConcurrentHashMap<Class<? extends IConvertor<?, ?>>, IConvertor<?, ?>> concurrentHashMap = factoryCache;
        IConvertor<T, R> iConvertor = (IConvertor) concurrentHashMap.get(clazz);
        if (iConvertor != null) {
            return iConvertor;
        }
        IConvertor<T, R> convertor = clazz.newInstance();
        Intrinsics.checkNotNullExpressionValue(convertor, "convertor");
        concurrentHashMap.put(clazz, convertor);
        return convertor;
    }
}
