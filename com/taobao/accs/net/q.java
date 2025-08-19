package com.taobao.accs.net;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class q implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ k a;

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.g) {
            try {
                Session session = SessionCenter.getInstance(this.a.i.getAppKey()).get(this.a.g(), ConnType.TypeLevel.SPDY, 0L);
                if (session != null) {
                    ALog.e(this.a.c(), "try session ping", new Object[0]);
                    int pingTimeout = this.a.i.getPingTimeout();
                    if (pingTimeout > 0) {
                        session.ping(true, pingTimeout);
                    } else {
                        session.ping(true);
                    }
                }
            } catch (Exception e) {
                ALog.e(this.a.c(), "ping error", e, new Object[0]);
            }
        }
    }

    public q(k kVar) {
        this.a = kVar;
    }
}
