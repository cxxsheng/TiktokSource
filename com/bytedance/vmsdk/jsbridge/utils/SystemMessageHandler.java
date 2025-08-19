package com.bytedance.vmsdk.jsbridge.utils;

import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class SystemMessageHandler extends TransmitHandler {
    public boolean mHasMethodBeenFound;
    public boolean mIsRunning = true;
    public Method mMessageMethodSetAsynchronous;
    public long mMessagePumpDelegateNative;

    private native void nativeRunWork(long j);

    private void stop() {
        this.mIsRunning = false;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_bytedance_vmsdk_jsbridge_utils_SystemMessageHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    private void findMethodSetAsynchronous() {
        if (this.mHasMethodBeenFound) {
            return;
        }
        this.mHasMethodBeenFound = true;
    }

    private void scheduleWork() {
        sendMessage(obtainAsyncMessage(1));
    }

    public SystemMessageHandler(long j) {
        this.mMessagePumpDelegateNative = j;
    }

    public static SystemMessageHandler create(long j) {
        SystemMessageHandler systemMessageHandler = new SystemMessageHandler(j);
        QmiHandler.setName2(systemMessageHandler, "SystemMessageHandler_create");
        return systemMessageHandler;
    }

    private Message obtainAsyncMessage(int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.setAsynchronous(true);
        return messageObtain;
    }

    public void com_bytedance_vmsdk_jsbridge_utils_SystemMessageHandler_fork_by_async_handleMessage(Message message) {
        if (this.mIsRunning) {
            nativeRunWork(this.mMessagePumpDelegateNative);
        }
    }
}
