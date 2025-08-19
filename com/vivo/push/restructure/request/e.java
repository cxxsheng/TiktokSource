package com.vivo.push.restructure.request;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.vivo.push.util.g;

/* loaded from: classes43.dex */
public final class e extends TransmitHandler {
    public final /* synthetic */ d a;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_vivo_push_restructure_request_e_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void com_vivo_push_restructure_request_e_fork_by_async_handleMessage(Message message) {
        int i = message.what;
        if (this.a.a.containsKey(Integer.valueOf(i))) {
            g.a().execute(new f(this, (b) this.a.a.remove(Integer.valueOf(i))));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, Looper looper) {
        super(looper);
        this.a = dVar;
    }
}
