package com.vivo.push;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes43.dex */
public final class u extends TransmitHandler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_vivo_push_u_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public u(Looper looper) {
        super(looper);
    }

    public final void com_vivo_push_u_fork_by_async_handleMessage(Message message) {
        Object obj = message.obj;
        if (obj instanceof s) {
            s sVar = (s) obj;
            com.vivo.push.util.t.c("PushClientThread", "PushClientThread-handleMessage, task = ".concat(String.valueOf(sVar)));
            sVar.run();
        }
    }
}
