package com.vivo.push;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.listener.IPushQueryActionListener;

/* loaded from: classes43.dex */
public final class b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IPushQueryActionListener a;
    public final /* synthetic */ a b;

    @Override // java.lang.Runnable
    public final void run() {
        String strB = com.vivo.push.restructure.a.a().h().b();
        IPushQueryActionListener iPushQueryActionListener = this.a;
        if (iPushQueryActionListener != null) {
            iPushQueryActionListener.onSuccess(strB);
        }
    }

    public b(a aVar, IPushQueryActionListener iPushQueryActionListener) {
        this.b = aVar;
        this.a = iPushQueryActionListener;
    }
}
