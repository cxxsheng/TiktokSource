package com.ss.android.ugc.bytex.async.stack;

import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class StackCarrier {
    public static final StackCarrier INSTANCE = new StackCarrier();

    @JvmStatic
    public static final void replay(Message message) {
    }

    @JvmStatic
    public static final void replay(Thread thread) {
    }

    @JvmStatic
    public static final void restore() {
    }

    @JvmStatic
    public static final void restore(Thread thread) {
    }

    @JvmStatic
    public static final void replay(IContextGetter iContextGetter) {
        AsyncContext asyncContextTestContext;
        if (!ConfigCenter.enable) {
            return;
        }
        AsyncContext asyncContext = iContextGetter.asyncContext();
        if (asyncContext != null) {
            AsyncContextManager.replay(asyncContext);
        }
        if (ConfigCenter.testMode() && (asyncContextTestContext = iContextGetter.testContext()) != null) {
            AsyncContextManager.replayLegacy(asyncContextTestContext);
        }
    }

    @JvmStatic
    public static final void restore(IContextGetter iContextGetter) {
        if (!ConfigCenter.enable) {
            return;
        }
        if (iContextGetter.asyncContext() != null) {
            AsyncContextManager.restore();
        }
        if (ConfigCenter.testMode() && iContextGetter.testContext() != null) {
            AsyncContextManager.restoreLegacy();
        }
    }
}
