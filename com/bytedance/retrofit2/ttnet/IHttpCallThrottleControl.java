package com.bytedance.retrofit2.ttnet;

import com.bytedance.retrofit2.client.Request;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public interface IHttpCallThrottleControl {

    /* renamed from: com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl$-CC, reason: invalid class name */
    /* loaded from: classes41.dex */
    public final /* synthetic */ class CC {
        public static Request $default$setOriginalRequestProperties(IHttpCallThrottleControl iHttpCallThrottleControl, Request request) {
            return request;
        }
    }

    boolean maybeDropRequestOrAsyncDelay(Request request, Executor executor, Runnable runnable);

    void maybeDropRequestOrBlockingDelay(Request request);

    void notifyRequestCompleted(Request request);

    Request setOriginalRequestProperties(Request request);
}
