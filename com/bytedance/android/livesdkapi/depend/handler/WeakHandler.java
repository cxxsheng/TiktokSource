package com.bytedance.android.livesdkapi.depend.handler;

import X.C936980aNh;
import X.InterfaceC925620a5N;
import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* loaded from: classes52.dex */
public class WeakHandler extends TransmitHandler {
    public WeakReference<IHandler> mRef;

    public interface IHandler {
        void handleMsg(Message message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_bytedance_android_livesdkapi_depend_handler_WeakHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public WeakHandler(IHandler iHandler) {
        this.mRef = new WeakReference<>(iHandler);
    }

    public void com_bytedance_android_livesdkapi_depend_handler_WeakHandler_fork_by_async_handleMessage(Message message) {
        IHandler iHandler = this.mRef.get();
        if (iHandler != null && message != null) {
            iHandler.handleMsg(message);
            return;
        }
        InterfaceC925620a5N interfaceC925620a5NLIZJ = C936980aNh.LIZJ();
        if (interfaceC925620a5NLIZJ == null) {
            return;
        }
        interfaceC925620a5NLIZJ.e("WeakHandler", "[GIFT_MSG_MAIN] Error!!!! mRef handler is null");
    }

    public WeakHandler(Looper looper, IHandler iHandler) {
        super(looper);
        this.mRef = new WeakReference<>(iHandler);
    }
}
