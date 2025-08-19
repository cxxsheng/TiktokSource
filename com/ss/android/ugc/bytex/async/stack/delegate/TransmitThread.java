package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2;

/* loaded from: classes21.dex */
public class TransmitThread extends PthreadThreadV2 implements IContextGetter {
    public AsyncContext asyncContext;
    public AsyncContext testContext;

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

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        boolean zReplayLegacy;
        boolean zReplay = AsyncContextManager.replay(this.asyncContext);
        if (ConfigCenter.testMode()) {
            zReplayLegacy = AsyncContextManager.replayLegacy(this.testContext);
            this.testContext = null;
        } else {
            zReplayLegacy = false;
        }
        this.asyncContext = null;
        try {
            super.run();
        } finally {
            if (zReplay) {
                AsyncContextManager.restore();
            }
            if (zReplayLegacy) {
                AsyncContextManager.restoreLegacy();
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadProxyWrapper, java.lang.Thread
    public void start() {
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
        super.start();
    }

    public TransmitThread() {
        super("ransmitThread");
    }

    public final void setAsyncContext(AsyncContext asyncContext) {
        this.asyncContext = asyncContext;
    }

    public final void setTestContext(AsyncContext asyncContext) {
        this.testContext = asyncContext;
    }

    public TransmitThread(String str) {
        super(str);
    }

    public TransmitThread(Runnable runnable) {
        super(runnable, "ransmitThread");
    }

    public TransmitThread(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }

    public TransmitThread(Runnable runnable, String str) {
        super(runnable, str);
    }

    public TransmitThread(ThreadGroup threadGroup, Runnable runnable) {
        super(threadGroup, runnable, "ransmitThread");
    }

    public TransmitThread(ThreadGroup threadGroup, Runnable runnable, String str) {
        super(threadGroup, runnable, str);
    }

    public TransmitThread(ThreadGroup threadGroup, Runnable runnable, String str, long j) {
        super(threadGroup, runnable, str, j);
    }
}
