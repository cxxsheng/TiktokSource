package com.ss.android.ugc.bytex.async.stack;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;

/* loaded from: classes21.dex */
public class AsyncStackHandler {
    public static Handler createAsync(Looper looper) {
        if (!ConfigCenter.enable) {
            return Handler.createAsync(looper);
        }
        TransmitHandler transmitHandler = new TransmitHandler(looper, true);
        QmiHandler.setName2(transmitHandler, "AsyncStackHandler_createAsync");
        return transmitHandler;
    }

    public static Message wrapMessageIfNeed(Message message) {
        AsyncContext asyncContextCaptureLegacy;
        if (!ConfigCenter.enable) {
            return message;
        }
        if (ConfigCenter.enableNodeMode) {
            AsyncContext asyncContextCapture = AsyncContextManager.capture();
            if (asyncContextCapture != null) {
                Bundle data = message.getData();
                if (message.sendingUid != -1) {
                    data.setClassLoader(AsyncStackHandler.class.getClassLoader());
                }
                data.putSerializable("async_context_key_v2", asyncContextCapture);
            }
            if (ConfigCenter.testMode() && (asyncContextCaptureLegacy = AsyncContextManager.captureLegacy()) != null) {
                Bundle data2 = message.getData();
                if (message.sendingUid != -1) {
                    data2.setClassLoader(AsyncStackHandler.class.getClassLoader());
                }
                data2.putSerializable("async_context_key", asyncContextCaptureLegacy);
            }
        } else {
            AsyncContext asyncContextCapture2 = AsyncContextManager.capture();
            if (asyncContextCapture2 != null) {
                Bundle data3 = message.getData();
                if (message.sendingUid != -1) {
                    data3.setClassLoader(AsyncStackHandler.class.getClassLoader());
                }
                data3.putSerializable("async_context_key", asyncContextCapture2);
                return message;
            }
        }
        return message;
    }

    public static void send(Messenger messenger, Message message) throws RemoteException {
        wrapMessageIfNeed(message);
        messenger.send(message);
    }

    public static boolean postAtFrontOfQueue(Handler handler, Runnable runnable) {
        if (handler instanceof TransmitHandler) {
            return ((TransmitHandler) handler).postAtFrontOfQueue2(runnable);
        }
        return QmiHandler.postAtFrontOfQueue2(handler, runnable);
    }

    public static boolean sendMessageAtFrontOfQueue(Handler handler, Message message) {
        if (handler instanceof TransmitHandler) {
            return ((TransmitHandler) handler).sendMessageAtFrontOfQueue2(message);
        }
        return QmiHandler.sendMessageAtFrontOfQueue2(handler, message);
    }

    public static Handler createAsync(Looper looper, Handler.Callback callback) {
        if (!ConfigCenter.enable) {
            return Handler.createAsync(looper, callback);
        }
        TransmitHandler transmitHandler = new TransmitHandler(looper, callback, true);
        QmiHandler.setName2(transmitHandler, "AsyncStackHandler_createAsync");
        return transmitHandler;
    }
}
