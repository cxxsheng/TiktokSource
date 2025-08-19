package com.bytedance.ies.android.rifle.initializer;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class BulletCoreManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static volatile boolean LIZIZ;
    public static final Lazy LIZJ;
    public static final BulletCoreManager LIZLLL;

    public static String LIZ() {
        Lazy lazy = LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return (String) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BulletCoreManager.class), "bid", "getBid()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new BulletCoreManager();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(134));
    }
}
