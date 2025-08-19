package com.ss.android.ugc.bytex.pthread.base.convergence.helper;

import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class ThreadCleaner {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final ThreadCleaner INSTANCE;
    public static final Lazy sThreadExitMethod$delegate;
    public static final Lazy sThreadLocalsField$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ThreadCleaner.class), "sThreadLocalsField", "getSThreadLocalsField()Ljava/lang/reflect/Field;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ThreadCleaner.class), "sThreadExitMethod", "getSThreadExitMethod()Ljava/lang/reflect/Method;");
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        INSTANCE = new ThreadCleaner();
        sThreadLocalsField$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1423));
        sThreadExitMethod$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1422));
    }

    private final Method getSThreadExitMethod() {
        Lazy lazy = sThreadExitMethod$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Method) lazy.getValue();
    }

    private final Field getSThreadLocalsField() {
        Lazy lazy = sThreadLocalsField$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Field) lazy.getValue();
    }

    public final void clearThread(Thread thread) {
        Method sThreadExitMethod;
        if (thread == null || (sThreadExitMethod = INSTANCE.getSThreadExitMethod()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sThreadExitMethod, thread, new Object[0]);
    }

    public final void clearTls() throws IllegalAccessException, IllegalArgumentException {
        Field sThreadLocalsField = getSThreadLocalsField();
        if (sThreadLocalsField != null) {
            sThreadLocalsField.set(Thread.currentThread(), null);
        }
    }
}
