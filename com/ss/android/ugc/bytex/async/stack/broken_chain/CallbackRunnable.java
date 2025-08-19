package com.ss.android.ugc.bytex.async.stack.broken_chain;

import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes16.dex */
public final class CallbackRunnable implements Runnable {
    public final AsyncContext asyncContext = CallbackContextCarrier.INSTANCE.capture();
    public final Runnable origin;

    public final AsyncContext getAsyncContext() {
        return this.asyncContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zReplay = CallbackContextCarrier.replay(this.asyncContext);
        try {
            this.origin.run();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public CallbackRunnable(Runnable runnable) {
        this.origin = runnable;
    }
}
