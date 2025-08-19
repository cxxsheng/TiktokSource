package com.ss.android.ugc.bytex.async.stack;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class TransmitHandler extends QmiHandler {
    public boolean mAsynchronous;

    public TransmitHandler() {
    }

    public TransmitHandler(Looper looper) {
        super(looper);
    }

    public TransmitHandler(Handler.Callback callback) {
        super(callback);
    }

    public final boolean postAtFrontOfQueue2(Runnable runnable) {
        Message messageObtain = Message.obtain(this, runnable);
        Intrinsics.checkExpressionValueIsNotNull(messageObtain, "Message.obtain(this, r)");
        return sendMessageAtFrontOfQueue2(messageObtain);
    }

    public final boolean sendMessageAtFrontOfQueue2(Message message) {
        if (this.mAsynchronous) {
            message.setAsynchronous(true);
        }
        AsyncStackHandler.wrapMessageIfNeed(message);
        return QmiHandler.sendMessageAtFrontOfQueue2(this, message);
    }

    @Override // com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public void dispatchMessage(Message message) {
        boolean zReplay;
        boolean zReplayLegacy;
        if (ConfigCenter.enableNodeMode) {
            zReplay = replayNode(message);
        } else {
            zReplay = replay(message);
        }
        if (ConfigCenter.testMode()) {
            zReplayLegacy = replayLegacy(message);
        } else {
            zReplayLegacy = false;
        }
        try {
            super.dispatchMessage(message);
        } finally {
            if (zReplay) {
                AsyncContextManager.restore();
            }
            if (zReplayLegacy) {
                AsyncContextManager.restoreLegacy();
            }
        }
    }

    public final boolean replay(Message message) {
        Bundle bundlePeekData;
        Serializable serializable;
        if (ConfigCenter.enable && (bundlePeekData = message.peekData()) != null) {
            if (message.sendingUid != -1) {
                bundlePeekData.setClassLoader(AsyncContext.class.getClassLoader());
            }
            if (bundlePeekData.containsKey("async_context_key") && (serializable = bundlePeekData.getSerializable("async_context_key")) != null) {
                return AsyncContextManager.replay((AsyncContext) serializable);
            }
        }
        return false;
    }

    public final boolean replayLegacy(Message message) {
        Bundle bundlePeekData;
        Serializable serializable;
        if (ConfigCenter.enable && (bundlePeekData = message.peekData()) != null) {
            if (message.sendingUid != -1) {
                bundlePeekData.setClassLoader(AsyncContext.class.getClassLoader());
            }
            if (bundlePeekData.containsKey("async_context_key") && (serializable = bundlePeekData.getSerializable("async_context_key")) != null) {
                return AsyncContextManager.replayLegacy((AsyncContext) serializable);
            }
        }
        return false;
    }

    public final boolean replayNode(Message message) {
        Bundle bundlePeekData;
        Serializable serializable;
        if (ConfigCenter.enable && (bundlePeekData = message.peekData()) != null) {
            if (message.sendingUid != -1) {
                bundlePeekData.setClassLoader(AsyncContext.class.getClassLoader());
            }
            if (bundlePeekData.containsKey("async_context_key_v2") && (serializable = bundlePeekData.getSerializable("async_context_key_v2")) != null) {
                return AsyncContextManager.replay((AsyncContext) serializable);
            }
        }
        return false;
    }

    public TransmitHandler(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }

    @Override // com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public boolean sendMessageAtTime(Message message, long j) {
        if (this.mAsynchronous) {
            message.setAsynchronous(true);
        }
        AsyncStackHandler.wrapMessageIfNeed(message);
        return super.sendMessageAtTime(message, j);
    }

    public TransmitHandler(Looper looper, boolean z) {
        super(looper);
        this.mAsynchronous = z;
    }

    public TransmitHandler(Looper looper, Handler.Callback callback, boolean z) {
        super(looper, callback);
        this.mAsynchronous = z;
    }
}
