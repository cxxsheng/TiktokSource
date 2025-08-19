package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IDelegate;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class ThreadPoolRunnable extends AsyncStackRunnable implements IDelegate<Runnable> {
    public static final Companion Companion = new Companion();

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IDelegate
    public Runnable origin() {
        return getOrigin();
    }

    public int hashCode() {
        return getOrigin().hashCode();
    }

    public static final class Companion {
        public final Runnable get(Runnable runnable) {
            AsyncContext asyncContextCaptureLegacy;
            if (runnable instanceof ThreadPoolRunnable) {
                return runnable;
            }
            AsyncContext asyncContextCapture = AsyncContextManager.capture();
            if (ConfigCenter.testMode()) {
                asyncContextCaptureLegacy = AsyncContextManager.captureLegacy();
            } else {
                asyncContextCaptureLegacy = null;
            }
            if (asyncContextCapture == null && asyncContextCaptureLegacy == null) {
                return runnable;
            }
            return new ThreadPoolRunnable(runnable, asyncContextCapture, asyncContextCaptureLegacy);
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof ThreadPoolRunnable) && Intrinsics.areEqual(getOrigin(), ((AsyncStackRunnable) obj).getOrigin())) {
            return true;
        }
        return false;
    }

    public ThreadPoolRunnable(Runnable runnable, AsyncContext asyncContext, AsyncContext asyncContext2) {
        super(runnable, asyncContext, asyncContext2);
    }
}
