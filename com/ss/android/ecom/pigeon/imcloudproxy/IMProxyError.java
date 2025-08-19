package com.ss.android.ecom.pigeon.imcloudproxy;

/* loaded from: classes19.dex */
public interface IMProxyError {
    long getCheck();

    String getCheckMsg();

    int getCode();

    String getLogId();

    int getStatus();

    String getStatusMsg();

    Throwable getThrowable();
}
