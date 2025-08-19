package com.vivo.push.util;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes3.dex */
public final class h implements ThreadFactory {
    public final /* synthetic */ String a;

    public h(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        TransmitThread transmitThread = new TransmitThread(runnable);
        ThreadMethodProxy.setName(transmitThread, this.a);
        transmitThread.setDaemon(true);
        return transmitThread;
    }
}
