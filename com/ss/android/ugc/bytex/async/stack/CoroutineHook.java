package com.ss.android.ugc.bytex.async.stack;

import com.ss.android.ugc.bytex.async.stack.delegate.CoroutineRunnable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes6.dex */
public final class CoroutineHook {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void dispatch(CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext, Runnable runnable) {
        Companion.dispatch(coroutineDispatcher, coroutineContext, runnable);
    }

    public static final class Companion {
        @JvmStatic
        public final void dispatch(CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext, Runnable runnable) {
            if (ConfigCenter.enable) {
                coroutineDispatcher.mo3551dispatch(coroutineContext, CoroutineRunnable.Companion.get(runnable));
            } else {
                coroutineDispatcher.mo3551dispatch(coroutineContext, runnable);
            }
        }
    }
}
