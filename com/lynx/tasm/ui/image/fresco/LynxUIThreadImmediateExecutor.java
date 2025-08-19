package com.lynx.tasm.ui.image.fresco;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.executors.HandlerExecutorServiceImpl;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes21.dex */
public class LynxUIThreadImmediateExecutor extends HandlerExecutorServiceImpl {
    public static Handler mHandler;
    public static volatile LynxUIThreadImmediateExecutor sInstance;

    public static LynxUIThreadImmediateExecutor getInstance() {
        if (sInstance == null) {
            synchronized (LynxUIThreadImmediateExecutor.class) {
                if (sInstance == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "LynxUIThreadImmediateExecutor_getInstance_mHandler");
                    TransmitHandler transmitHandler2 = transmitHandler;
                    mHandler = transmitHandler2;
                    sInstance = new LynxUIThreadImmediateExecutor(transmitHandler2);
                }
            }
        }
        return sInstance;
    }

    public LynxUIThreadImmediateExecutor(Handler handler) {
        super(handler);
    }

    @Override // com.facebook.common.executors.HandlerExecutorServiceImpl, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (isHandlerThread()) {
            runnable.run();
            return;
        }
        Handler handler = mHandler;
        if (handler == null) {
            return;
        }
        Message messageObtain = Message.obtain(handler, runnable);
        messageObtain.setAsynchronous(true);
        AsyncStackHandler.sendMessageAtFrontOfQueue(mHandler, messageObtain);
    }
}
