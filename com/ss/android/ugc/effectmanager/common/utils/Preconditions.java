package com.ss.android.ugc.effectmanager.common.utils;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes.dex */
public final class Preconditions {
    public static void checkUiThread() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == threadCurrentThread) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Method cannot be called off the main application thread (on: ");
        sb.append(threadCurrentThread.getName());
        sb.append(")");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static <T> T checkNotNull(T t2) {
        if (t2 != null) {
            return t2;
        }
        throw null;
    }

    public static void checkState(boolean z) {
        if (z) {
        } else {
            throw new IllegalStateException();
        }
    }

    public static <T> T checkNotNull(T t2, Object obj) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(String.valueOf(obj));
    }
}
