package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import kotlin.jvm.JvmStatic;

/* loaded from: classes6.dex */
public final class CoroutineRunnable extends AsyncStackRunnable {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final Runnable get(Runnable runnable) {
        return Companion.get(runnable);
    }

    public static final class Companion {
        @JvmStatic
        public final Runnable get(Runnable runnable) {
            AsyncContext asyncContextCaptureLegacy;
            AsyncContext asyncContextCapture = AsyncContextManager.capture();
            if (ConfigCenter.testMode()) {
                asyncContextCaptureLegacy = AsyncContextManager.captureLegacy();
            } else {
                asyncContextCaptureLegacy = null;
            }
            if ((asyncContextCapture != null || asyncContextCaptureLegacy != null) && !(runnable instanceof CoroutineRunnable)) {
                return new CoroutineRunnable(runnable, asyncContextCapture, asyncContextCaptureLegacy);
            }
            return runnable;
        }
    }

    public CoroutineRunnable(Runnable runnable, AsyncContext asyncContext, AsyncContext asyncContext2) {
        super(runnable, asyncContext, asyncContext2);
    }
}
