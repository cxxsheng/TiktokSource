package com.huawei.hms.common.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.core.aidl.d;
import com.huawei.hms.support.log.HMSLog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes3.dex */
public class RequestManager implements Handler.Callback {
    public static Handler mHandler;
    public static volatile RequestManager mInstance;
    public static final Object LOCK_OBJECT = new Object();
    public static Queue<HuaweiApi.RequestHandler> requestQueue = new ConcurrentLinkedQueue();
    public static Map<String, HuaweiApi.RequestHandler> connectedReqMap = new LinkedHashMap();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_huawei_hms_common_internal_RequestManager_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static Handler getHandler() {
        return mHandler;
    }

    private void handleConnectSuspend() {
        HMSLog.i("RequestManager", "NOTIFY_CONNECT_SUSPENDED.");
        while (!requestQueue.isEmpty()) {
            requestQueue.poll().onConnectionSuspended(1);
        }
        notifyRunningRequestConnectSuspend();
    }

    public static RequestManager getInstance() {
        synchronized (LOCK_OBJECT) {
            if (mInstance == null) {
                HandlerThread handlerThread = new HandlerThread("RequestManager");
                handlerThread.start();
                mInstance = new RequestManager(handlerThread.getLooper());
            }
        }
        return mInstance;
    }

    private void handleConnectSuccess() {
        while (!requestQueue.isEmpty()) {
            HuaweiApi.RequestHandler requestHandlerPoll = requestQueue.poll();
            if (requestHandlerPoll != null) {
                Object client = requestHandlerPoll.getClient();
                if (client instanceof BaseHmsClient) {
                    BaseHmsClient baseHmsClient = (BaseHmsClient) client;
                    baseHmsClient.setService(d.a.a(baseHmsClient.getAdapter().getServiceBinder()));
                    requestHandlerPoll.onConnected();
                }
            }
        }
    }

    private void notifyRunningRequestConnectSuspend() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyRunningRequestConnectSuspend, connectedReqMap.size(): ");
        sb.append(connectedReqMap.size());
        HMSLog.i("RequestManager", StringBuilderCache.release(sb));
        Iterator<Map.Entry<String, HuaweiApi.RequestHandler>> it = connectedReqMap.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().onConnectionSuspended(1);
            } catch (RuntimeException e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NOTIFY_CONNECT_SUSPENDED Exception: ");
                sb2.append(e.getMessage());
                HMSLog.e("RequestManager", StringBuilderCache.release(sb2));
            }
            it.remove();
        }
    }

    public static void addRequestToQueue(HuaweiApi.RequestHandler requestHandler) {
        requestQueue.add(requestHandler);
    }

    public RequestManager(Looper looper) {
        TransmitHandler transmitHandler = new TransmitHandler(looper, this);
        QmiHandler.setName2(transmitHandler, "RequestManager_<init>_mHandler");
        mHandler = transmitHandler;
    }

    public static void removeReqByTransId(final String str) {
        if (mHandler == null) {
            return;
        }
        HMSLog.i("RequestManager", "removeReqByTransId");
        mHandler.post(new Runnable() { // from class: com.huawei.hms.common.internal.RequestManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RequestManager.connectedReqMap.remove(str);
            }
        });
    }

    private void handleConnectFailed(Message message) {
        HMSLog.i("RequestManager", "NOTIFY_CONNECT_FAILED.");
        while (!requestQueue.isEmpty()) {
            HuaweiApi.RequestHandler requestHandlerPoll = requestQueue.poll();
            Object obj = message.obj;
            if (obj == null) {
                requestHandlerPoll.onConnectionFailed(new ConnectionResult(message.arg1));
            } else if (obj instanceof ConnectionResult) {
                requestHandlerPoll.onConnectionFailed((ConnectionResult) obj);
            } else {
                requestHandlerPoll.onConnectionFailed(new ConnectionResult(8));
            }
        }
    }

    public boolean com_huawei_hms_common_internal_RequestManager_fork_by_async_handleMessage(Message message) {
        if (message == null) {
            return false;
        }
        HMSLog.i("RequestManager", "RequestManager handleMessage.");
        switch (message.what) {
            case 10011:
                handleConnectSuccess();
                break;
            case 10012:
                handleConnectFailed(message);
                break;
            case 10013:
                handleConnectSuspend();
                break;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleMessage unknown msg:");
                sb.append(message.what);
                HMSLog.i("RequestManager", StringBuilderCache.release(sb));
                break;
        }
        return false;
    }

    public static void addToConnectedReqMap(final String str, final HuaweiApi.RequestHandler requestHandler) {
        if (mHandler == null) {
            return;
        }
        HMSLog.i("RequestManager", "addToConnectedReqMap");
        mHandler.post(new Runnable() { // from class: com.huawei.hms.common.internal.RequestManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RequestManager.connectedReqMap.put(str, requestHandler);
            }
        });
    }
}
