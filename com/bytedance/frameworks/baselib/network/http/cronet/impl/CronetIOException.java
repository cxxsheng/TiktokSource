package com.bytedance.frameworks.baselib.network.http.cronet.impl;

import X.C2178031A5u;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.retrofit2.ttnet.TTNetExceptionStorage;
import java.net.URL;

/* loaded from: classes41.dex */
public class CronetIOException extends TTNetExceptionStorage {
    public final int cronetInternalErrorCode;
    public C2178031A5u cronetInternalExtraInfo;
    public int statusCode;

    public int getCronetInternalErrorCode() {
        return this.cronetInternalErrorCode;
    }

    public C2178031A5u getCronetRequestExtraInfo() {
        return this.cronetInternalExtraInfo;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public BaseHttpRequestInfo getRequestInfo() {
        return (BaseHttpRequestInfo) this.infoObj;
    }

    public String getRequestLog() {
        return getRequestInfo().requestLog;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CronetIOException(Exception exc, BaseHttpRequestInfo baseHttpRequestInfo, int i) {
        Throwable cause;
        String string;
        String message = exc.getMessage();
        if (exc.getCause() == null) {
            cause = exc;
        } else {
            cause = exc.getCause();
        }
        super(message, cause);
        URL url = baseHttpRequestInfo.url;
        if (url != null) {
            string = url.toString();
        } else {
            string = "";
        }
        super.setInfo(false, true, string, baseHttpRequestInfo.traceCode, baseHttpRequestInfo);
        this.cronetInternalErrorCode = i;
        if (exc instanceof HttpResponseException) {
            this.statusCode = ((HttpResponseException) exc).getStatusCode();
        }
        Object obj = baseHttpRequestInfo.metrics.networklib.misc.requestExtraInfo;
        if (obj instanceof C2178031A5u) {
            this.cronetInternalExtraInfo = (C2178031A5u) obj;
        }
    }
}
