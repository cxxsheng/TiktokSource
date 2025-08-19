package com.bytedance.lighten.core.config;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ILightenConfigOutServiceKt {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;

    public static final ILightenConfigOutService LIZ() {
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return (ILightenConfigOutService) lazy.getValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(ILightenConfigOutServiceKt.class, "lighten-core_release"), "LightenConfigOutService", "getLightenConfigOutService()Lcom/bytedance/lighten/core/config/ILightenConfigOutService;");
        Reflection.property0(propertyReference0Impl);
        LIZ = new KProperty[]{propertyReference0Impl};
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(222));
    }
}
