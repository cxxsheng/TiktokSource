package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;

/* loaded from: classes21.dex */
public class AsyncStackRunnable implements Runnable {
    public final AsyncContext asyncContext;
    public final Runnable origin;
    public final AsyncContext testContext;

    public final AsyncContext getAsyncContext() {
        return this.asyncContext;
    }

    public final Runnable getOrigin() {
        return this.origin;
    }

    public final AsyncContext getTestContext() {
        return this.testContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zReplayLegacy;
        boolean zReplay = AsyncContextManager.replay(this.asyncContext);
        if (ConfigCenter.testMode()) {
            zReplayLegacy = AsyncContextManager.replayLegacy(this.testContext);
        } else {
            zReplayLegacy = false;
        }
        try {
            this.origin.run();
        } finally {
            if (zReplay) {
                AsyncContextManager.restore();
            }
            if (zReplayLegacy) {
                AsyncContextManager.restoreLegacy();
            }
        }
    }

    public AsyncStackRunnable(Runnable runnable, AsyncContext asyncContext, AsyncContext asyncContext2) {
        this.origin = runnable;
        this.asyncContext = asyncContext;
        this.testContext = asyncContext2;
    }
}
