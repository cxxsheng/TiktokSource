package com.bytedance.badger;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class BadgerKt {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(BadgerKt.class, "badger-api_release"), "core", "getCore()Lcom/bytedance/badger/IBadger;");
        Reflection.property0(propertyReference0Impl);
        LIZ = new KProperty[]{propertyReference0Impl};
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(430));
    }
}
