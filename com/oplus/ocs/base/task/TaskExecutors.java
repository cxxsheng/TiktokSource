package com.oplus.ocs.base.task;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* loaded from: classes42.dex */
public class TaskExecutors {
    public static final Executor MAIN_THREAD = new MainExecutor();
    public static final Executor CURRENT_THREAD = new r();

    public static class MainExecutor implements Executor {
        public Handler a;

        public MainExecutor() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TaskExecutors$MainExecutor_<init>_a");
            this.a = transmitHandler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            com.oplus.ocs.base.utils.d.a(runnable);
            this.a.post(runnable);
        }
    }
}
