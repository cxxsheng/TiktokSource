package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class HandlerProxy extends Handler {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final Looper sMainLooper;
    public final Lazy executor$delegate;
    public final boolean isMainThread;

    public static final class Companion {
    }

    public HandlerProxy() {
        this.executor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(286));
        this.isMainThread = Intrinsics.areEqual(sMainLooper, getLooper());
    }

    public HandlerProxy(Handler.Callback callback) {
        super(callback);
        this.executor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(286));
        this.isMainThread = Intrinsics.areEqual(sMainLooper, getLooper());
    }

    public HandlerProxy(Looper looper) {
        super(looper);
        this.executor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(286));
        this.isMainThread = Intrinsics.areEqual(sMainLooper, getLooper());
    }

    public HandlerProxy(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.executor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(286));
        this.isMainThread = Intrinsics.areEqual(sMainLooper, getLooper());
    }

    private final Executor getExecutor() {
        Lazy lazy = this.executor$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Executor) lazy.getValue();
    }

    @Override // android.os.Handler
    public void dispatchMessage(final Message message) {
        Executor executor = getExecutor();
        if (this.isMainThread || executor == null) {
            super.dispatchMessage(message);
        } else {
            executor.execute(new Runnable() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerProxy.dispatchMessage.1
                @Override // java.lang.Runnable
                public final void run() {
                    HandlerProxy.super.dispatchMessage(message);
                }
            });
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(HandlerProxy.class), "executor", "getExecutor()Ljava/util/concurrent/Executor;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
        sMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
    }
}
