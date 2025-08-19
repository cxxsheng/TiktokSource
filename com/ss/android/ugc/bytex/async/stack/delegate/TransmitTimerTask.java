package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import java.util.TimerTask;

/* loaded from: classes6.dex */
public abstract class TransmitTimerTask extends TimerTask implements IContextGetter {
    public final AsyncContext asyncContext;
    public final AsyncContext testContext;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter
    public AsyncContext asyncContext() {
        return this.asyncContext;
    }

    public final AsyncContext getAsyncContext() {
        return this.asyncContext;
    }

    public final AsyncContext getTestContext() {
        return this.testContext;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter
    public AsyncContext testContext() {
        return this.testContext;
    }

    public TransmitTimerTask() {
        AsyncContext asyncContextCapture;
        AsyncContext asyncContextCaptureLegacy = null;
        if (ConfigCenter.enable) {
            asyncContextCapture = AsyncContextManager.capture();
        } else {
            asyncContextCapture = null;
        }
        this.asyncContext = asyncContextCapture;
        if (ConfigCenter.enable && ConfigCenter.testMode()) {
            asyncContextCaptureLegacy = AsyncContextManager.captureLegacy();
        }
        this.testContext = asyncContextCaptureLegacy;
    }
}
