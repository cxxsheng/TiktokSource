package com.bytedance.oscar.filecache.strategy;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes43.dex */
public final class CleanStrategies {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CleanStrategies.class), "NOT_CLEAN", "getNOT_CLEAN()Lcom/bytedance/oscar/filecache/strategy/CleanStrategy;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CleanStrategies.class), "THREE_DAY", "getTHREE_DAY()Lcom/bytedance/oscar/filecache/strategy/CleanStrategy;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CleanStrategies.class), "THREE_DAY_FOR_DIR", "getTHREE_DAY_FOR_DIR()Lcom/bytedance/oscar/filecache/strategy/CleanStrategy;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CleanStrategies.class), "LAST_TEN", "getLAST_TEN()Lcom/bytedance/oscar/filecache/strategy/CleanStrategy;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CleanStrategies.class), "LAST_TEN_FOR_DIR", "getLAST_TEN_FOR_DIR()Lcom/bytedance/oscar/filecache/strategy/CleanStrategy;");
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CleanStrategies.class), "TEN_MB", "getTEN_MB()Lcom/bytedance/oscar/filecache/strategy/CleanStrategy;");
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CleanStrategies.class), "TEN_MB_FOR_DIR", "getTEN_MB_FOR_DIR()Lcom/bytedance/oscar/filecache/strategy/CleanStrategy;");
        Reflection.property1(propertyReference1Impl7);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
        new CleanStrategies();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(112));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(61));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(62));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(57));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(58));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(59));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(60));
    }
}
