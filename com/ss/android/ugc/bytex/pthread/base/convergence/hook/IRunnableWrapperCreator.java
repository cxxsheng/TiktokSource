package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import java.util.concurrent.Callable;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes21.dex */
public interface IRunnableWrapperCreator {
    Runnable findWrapper(ThreadPoolExecutor threadPoolExecutor, Runnable runnable);

    Runnable wrap(Runnable runnable, int i);

    <V> Callable<V> wrap(Callable<V> callable, int i);
}
