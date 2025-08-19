package com.tt.miniapp.util;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class WeakHandler extends TransmitHandler {
    public WeakReference<IHandler> mRef;

    public interface IHandler {
        void handleMsg(Message message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_tt_miniapp_util_WeakHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void com_tt_miniapp_util_WeakHandler_fork_by_async_handleMessage(Message message) {
        IHandler iHandler = this.mRef.get();
        if (iHandler != null && message != null) {
            iHandler.handleMsg(message);
        }
    }

    public WeakHandler(IHandler iHandler) {
        this.mRef = new WeakReference<>(iHandler);
    }

    public WeakHandler(Looper looper, IHandler iHandler) {
        super(looper);
        this.mRef = new WeakReference<>(iHandler);
    }
}
