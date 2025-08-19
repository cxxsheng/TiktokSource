package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DefaultThreadPoolExecutor implements Executor {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final Lazy mExecutor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1421));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DefaultThreadPoolExecutor.class), "mExecutor", "getMExecutor()Ljava/util/concurrent/ThreadPoolExecutor;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final ThreadPoolExecutor getMExecutor() {
        Lazy lazy = this.mExecutor$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (ThreadPoolExecutor) lazy.getValue();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        getMExecutor().execute(runnable);
    }
}
