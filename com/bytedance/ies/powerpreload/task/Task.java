package com.bytedance.ies.powerpreload.task;

import X.C1882130yy8;
import X.C1882240yyJ;
import X.C1882290yyO;
import X.C969170bDc;
import X.InterfaceC1882230yyI;
import X.InterfaceC1882340yyT;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.ies.powerpreload.outer.PreloadInitConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public abstract class Task<T extends InterfaceC1882230yyI> implements InterfaceC1882230yyI, Runnable {
    public static final /* synthetic */ KProperty[] f;
    public CallbackRunnable _d_p;
    public final C969170bDc a = new C969170bDc(AFLambdaS335S0000000_37.get$arr$(101));
    public final C969170bDc b = new C969170bDc(AFLambdaS335S0000000_37.get$arr$(102));
    public final T c;
    public final C1882240yyJ d;
    public final Bundle e;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(Task.class), "owner", "getOwner()Landroid/app/Activity;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(Task.class), "stubOwner", "getStubOwner()Landroidx/fragment/app/Fragment;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        f = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    public void LIZ(Bundle bundle) {
    }

    public abstract Object LIZIZ();

    @Override // X.InterfaceC1882230yyI
    public final boolean enable(Bundle bundle) {
        return true;
    }

    public void onDetach() {
        C969170bDc c969170bDc = this.a;
        KProperty[] kPropertyArr = f;
        if (c969170bDc.LIZ.get() != null) {
            C969170bDc c969170bDc2 = this.a;
            c969170bDc2.getClass();
            c969170bDc2.LIZ = new WeakReference<>(null);
        }
        if (this.b.LIZ.get() != null) {
            C969170bDc c969170bDc3 = this.b;
            c969170bDc3.getClass();
            c969170bDc3.LIZ = new WeakReference<>(null);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task(preload=");
        sb.append(this.c);
        sb.append(", relationData=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1882340yyT<?> interfaceC1882340yyT;
        TaskTraceMetric taskTraceMetricLIZ;
        TaskTraceMetric taskTraceMetricLIZ2;
        Set<Class<?>> setKeySet;
        TaskTraceMetric taskTraceMetricLIZ3;
        TaskTraceMetric taskTraceMetricLIZ4;
        Bundle bundle = this.e;
        if (bundle != null && (taskTraceMetricLIZ4 = C1882290yyO.LIZ(bundle)) != null) {
            taskTraceMetricLIZ4.b = SystemClock.elapsedRealtime();
        }
        Object objLIZIZ = LIZIZ();
        Bundle bundle2 = this.e;
        if (bundle2 != null && (taskTraceMetricLIZ3 = C1882290yyO.LIZ(bundle2)) != null) {
            taskTraceMetricLIZ3.c = SystemClock.elapsedRealtime();
        }
        if (objLIZIZ != null) {
            PreloadInitConfig preloadInitConfig = C1882130yy8.LIZ;
            if (preloadInitConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            HashMap<Class<?>, InterfaceC1882340yyT<?>> map = preloadInitConfig.LJ;
            Object obj = null;
            if (map != null && (setKeySet = map.keySet()) != null) {
                Iterator<T> it = setKeySet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((Class) next).isAssignableFrom(objLIZIZ.getClass())) {
                        obj = next;
                        break;
                    }
                }
            }
            PreloadInitConfig preloadInitConfig2 = C1882130yy8.LIZ;
            if (preloadInitConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            HashMap<Class<?>, InterfaceC1882340yyT<?>> map2 = preloadInitConfig2.LJ;
            if (map2 != null && (interfaceC1882340yyT = map2.get(obj)) != null) {
                Bundle bundle3 = this.e;
                if (bundle3 != null && (taskTraceMetricLIZ2 = C1882290yyO.LIZ(bundle3)) != null) {
                    taskTraceMetricLIZ2.d = SystemClock.elapsedRealtime();
                }
                interfaceC1882340yyT.LIZ(objLIZIZ);
                Bundle bundle4 = this.e;
                if (bundle4 != null && (taskTraceMetricLIZ = C1882290yyO.LIZ(bundle4)) != null) {
                    taskTraceMetricLIZ.e = SystemClock.elapsedRealtime();
                }
            }
        }
    }

    public Task(T t2, C1882240yyJ c1882240yyJ, Bundle bundle) {
        this.c = t2;
        this.d = c1882240yyJ;
        this.e = bundle;
    }
}
