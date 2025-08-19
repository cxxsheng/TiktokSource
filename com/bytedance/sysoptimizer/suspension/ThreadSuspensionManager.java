package com.bytedance.sysoptimizer.suspension;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes4.dex */
public class ThreadSuspensionManager {
    public static ThreadSuspensionHandler mHanderThread;
    public static final Handler mMainHandler;

    public static void start(SuspensionParam suspensionParam, ThreadSuspendedCallback threadSuspendedCallback, Runnable runnable) {
    }

    public static void stop() {
        Handler handler = mMainHandler;
        QmiHandler.removeMessages2(handler, 0);
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        handler.sendMessage(messageObtain);
    }

    public static void stopTask() {
        ThreadSuspensionHandler threadSuspensionHandler = mHanderThread;
        if (threadSuspensionHandler != null) {
            threadSuspensionHandler.stopTask();
            mHanderThread = null;
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.bytedance.sysoptimizer.suspension.ThreadSuspensionManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_bytedance_sysoptimizer_suspension_ThreadSuspensionManager$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_bytedance_sysoptimizer_suspension_ThreadSuspensionManager$1_fork_by_async_handleMessage(Message message) {
                if (message.what == 0) {
                    ThreadSuspensionManager.stopTask();
                }
                super.handleMessage(message);
            }
        };
        QmiHandler.setName2(transmitHandler, "ThreadSuspensionManager_<clinit>_mMainHandler");
        mMainHandler = transmitHandler;
    }
}
