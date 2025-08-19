package com.ss.android.ugc.effectmanager.common;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes19.dex */
public class WeakHandler extends TransmitHandler {
    public IHandler mHandler;

    public interface IHandler {
        void handleMsg(Message message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_ss_android_ugc_effectmanager_common_WeakHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public WeakHandler(IHandler iHandler) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        this.mHandler = iHandler;
    }

    public void com_ss_android_ugc_effectmanager_common_WeakHandler_fork_by_async_handleMessage(Message message) {
        IHandler iHandler = this.mHandler;
        if (iHandler != null && message != null) {
            iHandler.handleMsg(message);
        }
    }

    public WeakHandler(Looper looper, IHandler iHandler) {
        super(looper);
        this.mHandler = iHandler;
    }
}
