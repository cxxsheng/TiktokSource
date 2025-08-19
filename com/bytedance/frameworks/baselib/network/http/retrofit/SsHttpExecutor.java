package com.bytedance.frameworks.baselib.network.http.retrofit;

import X.C20214413wR;
import X.C20215213wZ;
import X.InterfaceC20215513wc;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.bytedance.frameworks.baselib.network.dispatcher.RequestQueue;
import com.bytedance.retrofit2.SsRunnable;
import java.util.concurrent.Executor;

/* loaded from: classes36.dex */
public class SsHttpExecutor implements Executor {
    public static volatile InterfaceC20215513wc sRequestQueue;

    public static void setRequestQueue(RequestQueue requestQueue) {
        sRequestQueue = requestQueue;
    }

    public static void setThreadPoolConfig(C20214413wR c20214413wR) {
        RequestQueue.setThreadPoolConfig(c20214413wR);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        boolean zIsStreaming;
        int requestDelayTime;
        if (runnable != null) {
            IRequest.Priority priority = IRequest.Priority.NORMAL;
            if (runnable instanceof SsRunnable) {
                SsRunnable ssRunnable = (SsRunnable) runnable;
                int iPriority = ssRunnable.priority();
                if (iPriority == 0) {
                    priority = IRequest.Priority.LOW;
                } else if (1 != iPriority) {
                    if (2 == iPriority) {
                        priority = IRequest.Priority.HIGH;
                    } else if (3 == iPriority) {
                        priority = IRequest.Priority.IMMEDIATE;
                    } else if (-1 == iPriority) {
                        priority = IRequest.Priority.LOWEST;
                    }
                }
                zIsStreaming = ssRunnable.isStreaming();
                requestDelayTime = ssRunnable.getRequestDelayTime();
            } else {
                zIsStreaming = false;
                requestDelayTime = 0;
            }
            if (sRequestQueue == null) {
                sRequestQueue = RequestQueue.getDefaultRequestQueue();
            }
            C20215213wZ c20215213wZ = new C20215213wZ("NetExecutor", priority, requestDelayTime, runnable);
            if (zIsStreaming) {
                sRequestQueue.addDownload(c20215213wZ);
            } else {
                sRequestQueue.add(c20215213wZ);
            }
        }
    }
}
