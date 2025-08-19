package com.taobao.accs.net;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.data.Message;

/* loaded from: classes3.dex */
public class v implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Message a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ u c;

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.c.f14191t) {
            this.c.a(this.a);
            if (this.c.f14191t.size() == 0) {
                this.c.f14191t.add(this.a);
            } else {
                Message message = (Message) this.c.f14191t.getFirst();
                if (this.a.getType() != 1 && this.a.getType() != 0) {
                    if (this.a.getType() == 2 && message.getType() == 2) {
                        if (!message.force && this.a.force) {
                            this.c.f14191t.removeFirst();
                            this.c.f14191t.addFirst(this.a);
                        }
                    } else {
                        this.c.f14191t.addLast(this.a);
                    }
                } else {
                    this.c.f14191t.addLast(this.a);
                    if (message.getType() == 2) {
                        this.c.f14191t.removeFirst();
                    }
                }
            }
            if (this.b || this.c.s == 3) {
                try {
                    this.c.f14191t.notifyAll();
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public v(u uVar, Message message, boolean z) {
        this.c = uVar;
        this.a = message;
        this.b = z;
    }
}
