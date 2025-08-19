package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class InstrumentationLogger {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(674));
    public final List<Instrumentation> instrumentations;
    public final long interval;
    public final Function0<String> summarize;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(InstrumentationLogger.class), "handler", "getHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentationLogger(List<? extends Instrumentation> list, long j, Function0<String> function0) {
        this.instrumentations = list;
        this.interval = j;
        this.summarize = function0;
    }

    public final Handler getHandler() {
        Lazy lazy = this.handler$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Handler) lazy.getValue();
    }

    public final void start() {
        getHandler().postDelayed(new Runnable() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.executor.InstrumentationLogger.start.1
            @Override // java.lang.Runnable
            public void run() {
                for (Instrumentation instrumentation : InstrumentationLogger.this.instrumentations) {
                    instrumentation.getName();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" pending: ");
                    sb.append(instrumentation.getPendingSize());
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" waiter: ");
                    sb2.append(instrumentation.getWaiterSize());
                    StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" release: ");
                    sb3.append(instrumentation.getReleaseSize());
                    StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" size: ");
                    sb4.append(instrumentation.getThreadSize());
                    StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" maxSize: ");
                    sb5.append(instrumentation.getMaxThreadSize());
                    StringBuilderCache.release(sb5);
                    for (Map.Entry<String, String> entry : instrumentation.extra().entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(' ');
                        sb6.append(key);
                        sb6.append(": ");
                        sb6.append(value);
                        StringBuilderCache.release(sb6);
                    }
                }
                InstrumentationLogger.this.getHandler().postDelayed(this, InstrumentationLogger.this.interval);
            }
        }, this.interval);
    }
}
