package com.bytedance.libcore.utils;

import com.GlobalProxyLancet;
import com.bytedance.libcore.datastore.RunnableType;
import com.bytedance.libcore.runnable.ScalpelRunnableCollector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Callable;

/* loaded from: classes21.dex */
public class ScalpelRunnableStatistic {
    public static boolean disableMainThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && ScalpelRunnableCollector.LJ.get() <= 0) {
            return true;
        }
        return false;
    }

    public static void outer(Callable callable) {
        if (disableMainThread()) {
            return;
        }
        ScalpelRunnableCollector.LIZIZ(callable.hashCode());
    }

    public static void enter(Callable callable) {
        if (disableMainThread()) {
            return;
        }
        ScalpelRunnableCollector.LIZ(callable.hashCode(), callable.getClass().getName(), false, RunnableType.Callable);
    }

    public static void outer(Runnable runnable) {
        if (disableMainThread()) {
            return;
        }
        ScalpelRunnableCollector.LIZIZ(runnable.hashCode());
    }

    public static void enter(Runnable runnable) {
        if (disableMainThread()) {
            return;
        }
        ScalpelRunnableCollector.LIZ(runnable.hashCode(), runnable.getClass().getName(), false, RunnableType.Runnable);
    }

    public static void enterCallable(String str) {
        if (disableMainThread()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(str);
        ScalpelRunnableCollector.LIZ(StringBuilderCache.release(sb).hashCode(), str, true, RunnableType.Callable);
    }

    public static void enterRunnable(String str) {
        if (disableMainThread()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(str);
        ScalpelRunnableCollector.LIZ(StringBuilderCache.release(sb).hashCode(), str, true, RunnableType.Runnable);
    }

    public static void outer(String str) {
        if (disableMainThread()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(str);
        ScalpelRunnableCollector.LIZIZ(StringBuilderCache.release(sb).hashCode());
    }
}
