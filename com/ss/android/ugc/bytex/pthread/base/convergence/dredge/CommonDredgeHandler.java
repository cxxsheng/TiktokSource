package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import android.os.Handler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class CommonDredgeHandler {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final CommonDredgeHandler INSTANCE;
    public static final Lazy sHandler$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CommonDredgeHandler.class), "sHandler", "getSHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        INSTANCE = new CommonDredgeHandler();
        sHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(673));
    }

    private final Handler getSHandler() {
        Lazy lazy = sHandler$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Handler) lazy.getValue();
    }

    public final Handler getHandler() {
        return getSHandler();
    }
}
