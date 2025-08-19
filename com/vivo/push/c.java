package com.vivo.push;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class c implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IPushActionListener a;
    public final /* synthetic */ a b;

    @Override // java.lang.Runnable
    public final void run() {
        int iA = com.vivo.push.restructure.a.a().h().a();
        IPushActionListener iPushActionListener = this.a;
        if (iPushActionListener != null) {
            iPushActionListener.onStateChanged(iA);
        }
    }

    public c(a aVar, IPushActionListener iPushActionListener) {
        this.b = aVar;
        this.a = iPushActionListener;
    }
}
