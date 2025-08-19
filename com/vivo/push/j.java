package com.vivo.push;

import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;

/* loaded from: classes43.dex */
public final class j implements Handler.Callback {
    public final /* synthetic */ i a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_vivo_push_j_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public j(i iVar) {
        this.a = iVar;
    }

    public final boolean com_vivo_push_j_fork_by_async_handleMessage(Message message) {
        if (message == null) {
            com.vivo.push.util.t.a("AidlManager", "handleMessage error : msg is null");
            return false;
        }
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                com.vivo.push.util.t.b("AidlManager", "unknow msg what [" + message.what + "]");
            } else {
                if (this.a.f.get() == 4) {
                    this.a.f();
                }
                this.a.a(1);
                return true;
            }
        } else {
            com.vivo.push.util.t.a("AidlManager", "In connect, bind core service time out");
            if (this.a.f.get() == 2) {
                this.a.a(1);
                return true;
            }
        }
        return true;
    }
}
