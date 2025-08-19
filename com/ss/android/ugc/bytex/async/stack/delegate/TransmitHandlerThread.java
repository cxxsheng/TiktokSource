package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes21.dex */
public class TransmitHandlerThread extends PthreadHandlerThreadV2 implements IContextGetter {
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

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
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

    public final void setAsyncContext(AsyncContext asyncContext) {
        this.asyncContext = asyncContext;
    }

    public final void setTestContext(AsyncContext asyncContext) {
        this.testContext = asyncContext;
    }

    public TransmitHandlerThread(String str) {
        super(str);
    }

    public TransmitHandlerThread(String str, int i) {
        super(str, i);
    }
}
