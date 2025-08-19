package com.squareup.okhttp;

import X.C1A7E;
import X.C1A7N;
import X.C1A88;
import X.InterfaceC2178601A7z;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes41.dex */
public class Call {
    public volatile boolean canceled;
    public final OkHttpClient client;
    public C1A7E engine;
    public boolean executed;
    public Request originalRequest;

    public boolean isCanceled() {
        return this.canceled;
    }

    public synchronized boolean isExecuted() {
        return this.executed;
    }

    public Object tag() {
        return this.originalRequest.tag();
    }

    public void cancel() throws IOException {
        this.canceled = true;
        C1A7E c1a7e = this.engine;
        if (c1a7e != null) {
            c1a7e.LIZ();
        }
    }

    public String toLoggableString() {
        String str;
        if (this.canceled) {
            str = "canceled call";
        } else {
            str = "call";
        }
        HttpUrl httpUrlLJIILJJIL = this.originalRequest.httpUrl().LJIILJJIL("/...");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" to ");
        sb.append(httpUrlLJIILJJIL);
        return StringBuilderCache.release(sb);
    }

    public Response execute() {
        synchronized (this) {
            if (!this.executed) {
                this.executed = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        try {
            this.client.getDispatcher().LIZIZ(this);
            Response responseWithInterceptorChain = getResponseWithInterceptorChain(false);
            if (responseWithInterceptorChain != null) {
                return responseWithInterceptorChain;
            }
            throw new IOException("Canceled");
        } finally {
            this.client.getDispatcher().LIZLLL(this);
        }
    }

    public void enqueue(C1A88 c1a88) {
        enqueue(c1a88, false);
    }

    public Response getResponseWithInterceptorChain(boolean z) {
        Request request = this.originalRequest;
        if (this.client.interceptors().size() > 0) {
            InterfaceC2178601A7z interfaceC2178601A7z = this.client.interceptors().get(0);
            Response responseIntercept = interfaceC2178601A7z.intercept();
            if (responseIntercept == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("application interceptor ");
                sb.append(interfaceC2178601A7z);
                sb.append(" returned null");
                throw new NullPointerException(StringBuilderCache.release(sb));
            }
            return responseIntercept;
        }
        return getResponse(request, z);
    }

    public Call(OkHttpClient okHttpClient, Request request) {
        this.client = okHttpClient.copyWithDefaults();
        this.originalRequest = request;
    }

    public void enqueue(C1A88 c1a88, boolean z) {
        synchronized (this) {
            if (!this.executed) {
                this.executed = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.client.getDispatcher().LIZ(new C1A7N(this, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.squareup.okhttp.Response getResponse(com.squareup.okhttp.Request r20, boolean r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.Call.getResponse(com.squareup.okhttp.Request, boolean):com.squareup.okhttp.Response");
    }
}
