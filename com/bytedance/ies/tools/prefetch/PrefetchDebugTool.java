package com.bytedance.ies.tools.prefetch;

import X.C02LA;
import X.C02N7;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class PrefetchDebugTool {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final PrefetchDebugTool LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrefetchDebugTool.class), "configMap", "getConfigMap()Ljava/util/concurrent/ConcurrentHashMap;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrefetchDebugTool.class), "cacheMap", "getCacheMap()Ljava/util/concurrent/ConcurrentHashMap;");
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LIZLLL = new PrefetchDebugTool();
        LIZIZ = LazyKt__LazyJVMKt.lazy((PrefetchDebugTool$configMap$2) new Function0<ConcurrentHashMap<String, ArrayList<C02LA>>>() { // from class: com.bytedance.ies.tools.prefetch.PrefetchDebugTool$configMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConcurrentHashMap<String, ArrayList<C02LA>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy((PrefetchDebugTool$cacheMap$2) new Function0<ConcurrentHashMap<String, C02N7<String, PrefetchProcess>>>() { // from class: com.bytedance.ies.tools.prefetch.PrefetchDebugTool$cacheMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConcurrentHashMap<String, C02N7<String, PrefetchProcess>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
    }
}
