package com.bytedance.ies.android.rifle.container.loader;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class RifleContainerLoaderDispatcher {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final RifleContainerLoaderDispatcher LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RifleContainerLoaderDispatcher.class), "containerLoaderMap", "getContainerLoaderMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZJ = new RifleContainerLoaderDispatcher();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(130));
    }
}
