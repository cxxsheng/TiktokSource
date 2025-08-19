package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import java.util.concurrent.Callable;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class AsyncStackCallable<V> implements Callable<V> {
    public static final Companion Companion = new Companion();
    public final AsyncContext asyncContext;
    public final Callable<V> origin;
    public final AsyncContext testContext;

    @JvmStatic
    public static final <V> Callable<V> get(Callable<V> callable) {
        return Companion.get(callable);
    }

    public final Callable<V> origin() {
        return this.origin;
    }

    @Override // java.util.concurrent.Callable
    public V call() {
        boolean zReplayLegacy;
        boolean zReplay = AsyncContextManager.replay(this.asyncContext);
        if (ConfigCenter.testMode()) {
            zReplayLegacy = AsyncContextManager.replayLegacy(this.testContext);
        } else {
            zReplayLegacy = false;
        }
        try {
            return this.origin.call();
        } finally {
            if (zReplay) {
                AsyncContextManager.restore();
            }
            if (zReplayLegacy) {
                AsyncContextManager.restoreLegacy();
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final <V> Callable<V> get(Callable<V> callable) {
            AsyncContext asyncContextCaptureLegacy;
            AsyncContext asyncContextCapture = AsyncContextManager.capture();
            if (ConfigCenter.testMode()) {
                asyncContextCaptureLegacy = AsyncContextManager.captureLegacy();
            } else {
                asyncContextCaptureLegacy = null;
            }
            if ((asyncContextCapture != null || asyncContextCaptureLegacy != null) && !(callable instanceof AsyncStackCallable)) {
                return new AsyncStackCallable(callable, asyncContextCapture, asyncContextCaptureLegacy);
            }
            return callable;
        }
    }

    public AsyncStackCallable(Callable<V> callable, AsyncContext asyncContext, AsyncContext asyncContext2) {
        this.origin = callable;
        this.asyncContext = asyncContext;
        this.testContext = asyncContext2;
    }
}
