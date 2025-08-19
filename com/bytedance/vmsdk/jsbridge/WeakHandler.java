package com.bytedance.vmsdk.jsbridge;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class WeakHandler extends TransmitHandler {
    public WeakReference<IHandler> mRef;

    public interface IHandler {
        void handleMsg(Message message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_bytedance_vmsdk_jsbridge_WeakHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void com_bytedance_vmsdk_jsbridge_WeakHandler_fork_by_async_handleMessage(Message message) {
        IHandler iHandler = this.mRef.get();
        if (iHandler != null && message != null) {
            iHandler.handleMsg(message);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WeakHandler(IHandler iHandler) {
        Looper looperMyLooper;
        if (Looper.myLooper() == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        } else {
            looperMyLooper = Looper.myLooper();
        }
        this(looperMyLooper, iHandler);
    }

    public WeakHandler(Looper looper, IHandler iHandler) {
        super(looper);
        this.mRef = new WeakReference<>(iHandler);
    }
}
