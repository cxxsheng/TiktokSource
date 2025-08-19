package com.oplus.ocs.base.common;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes30.dex */
public class a extends TransmitHandler {
    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public void dispatchMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_oplus_ocs_base_common_a_fork_by_async_dispatchMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public void com_oplus_ocs_base_common_a_fork_by_async_dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }

    public a(Looper looper) {
        super(looper);
    }

    public a(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }
}
