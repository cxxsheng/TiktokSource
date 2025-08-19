package com.bytedance.common.jato.threads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes.dex */
public class ThreadSuspensionManager implements Handler.Callback {
    public Handler mWorkHandler;
    public HandlerThread mWorkHandlerThread;

    public static class Inner {
        public static final ThreadSuspensionManager instance = new ThreadSuspensionManager();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_common_jato_threads_ThreadSuspensionManager_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static ThreadSuspensionManager getIns() {
        return Inner.instance;
    }

    public ThreadSuspensionManager() {
        init();
    }

    private void init() {
        if (JatoNativeLoader.loadLibrary() && this.mWorkHandlerThread == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("thread_suspend_interval");
            this.mWorkHandlerThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.mWorkHandlerThread.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "ThreadSuspensionManager_init_mWorkHandler");
            this.mWorkHandler = transmitHandler;
        }
    }

    public void suspendGC(long j) {
        Handler handler = this.mWorkHandler;
        if (handler != null && !QmiHandler.hasMessages2(handler, 1002) && !QmiHandler.hasMessages2(this.mWorkHandler, 1001)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1001;
            messageObtain.arg1 = (int) j;
            this.mWorkHandler.sendMessage(messageObtain);
        }
    }

    public void suspendJIT(long j) {
        Handler handler = this.mWorkHandler;
        if (handler != null && !QmiHandler.hasMessages2(handler, 1004) && !QmiHandler.hasMessages2(this.mWorkHandler, 1003)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1003;
            messageObtain.arg1 = (int) j;
            this.mWorkHandler.sendMessage(messageObtain);
        }
    }

    public boolean com_bytedance_common_jato_threads_ThreadSuspensionManager_fork_by_async_handleMessage(Message message) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        switch (message.what) {
            case 1001:
                if (!QmiHandler.hasMessages2(this.mWorkHandler, 1002) && (i = message.arg1) > 0 && ThreadCore.blockGc()) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 1002;
                    this.mWorkHandler.sendMessageDelayed(messageObtain, i);
                    break;
                }
                break;
            case 1002:
                ThreadCore.resumeGc();
                break;
            case 1003:
                if (!QmiHandler.hasMessages2(this.mWorkHandler, 1004) && (i2 = message.arg1) > 0) {
                    ThreadCore.blockJit();
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 1004;
                    this.mWorkHandler.sendMessageDelayed(messageObtain2, i2);
                    break;
                }
                break;
            case 1004:
                ThreadCore.resumeJit();
                break;
            case 1005:
                if (!QmiHandler.hasMessages2(this.mWorkHandler, 1006) && (i3 = message.arg1) > 0) {
                    Object obj = message.obj;
                    if (obj instanceof String[]) {
                        String[] strArr = (String[]) obj;
                        int length = strArr.length;
                        while (i4 < length) {
                            String str = strArr[i4];
                            if (!"thread_suspend_interval".equals(str)) {
                                ThreadCore.suspendThread(str);
                            }
                            i4++;
                        }
                        Message messageObtain3 = Message.obtain();
                        messageObtain3.what = 1006;
                        messageObtain3.obj = strArr;
                        this.mWorkHandler.sendMessageDelayed(messageObtain3, i3);
                        break;
                    }
                }
                break;
            case 1006:
                Object obj2 = message.obj;
                if (obj2 instanceof String[]) {
                    String[] strArr2 = (String[]) obj2;
                    int length2 = strArr2.length;
                    while (i4 < length2) {
                        String str2 = strArr2[i4];
                        if (!"thread_suspend_interval".equals(str2)) {
                            ThreadCore.resumeThread(str2);
                        }
                        i4++;
                    }
                    break;
                }
                break;
        }
        return true;
    }

    public void suspendThread(long j, String[] strArr) {
        Handler handler = this.mWorkHandler;
        if (handler != null && !QmiHandler.hasMessages2(handler, 1006) && !QmiHandler.hasMessages2(this.mWorkHandler, 1005)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1005;
            messageObtain.arg1 = (int) j;
            messageObtain.obj = strArr;
            this.mWorkHandler.sendMessage(messageObtain);
        }
    }
}
