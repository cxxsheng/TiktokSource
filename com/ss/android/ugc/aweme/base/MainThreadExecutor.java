package com.ss.android.ugc.aweme.base;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* loaded from: classes45.dex */
public final class MainThreadExecutor implements Executor {
    public static final MainThreadExecutor INSTANCE = new MainThreadExecutor();
    public final TransmitHandler a;

    public MainThreadExecutor() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainThreadExecutor_<init>_handler");
        this.a = transmitHandler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void LIZ(long j, Runnable runnable) {
        this.a.postDelayed(runnable, j);
    }
}
