package com.ttnet.org.chromium.net;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* loaded from: classes49.dex */
public abstract class UrlRequest {

    public static abstract class Builder {
        public abstract Builder addHeader(String str, String str2);

        public abstract Builder allowDirectExecutor();

        public abstract UrlRequest build();

        public abstract Builder disableCache();

        public abstract Builder setHttpMethod(String str);

        public abstract Builder setPriority(int i);

        public abstract Builder setRequestTimeout(int i);

        public abstract Builder setSocketConnectTimeout(int i);

        public abstract Builder setSocketReadTimeout(int i);

        public abstract Builder setSocketWriteTimeout(int i);

        public abstract Builder setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor);
    }

    public static abstract class Callback {
        public void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        }

        public abstract void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException);

        public abstract void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer);

        public abstract void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str, String str2);

        public abstract void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str);

        public abstract void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo);
    }

    public static class Status {
    }

    public static abstract class StatusListener {
        public abstract void onStatus(int i);
    }

    public abstract void AddRequestCookieHeader(String str, String str2);

    public abstract void RemoveRequestCookieHeader();

    public void appTimeout() {
    }

    public abstract void cancel();

    public void cancelWithException(String str, Throwable th) {
    }

    public abstract void followRedirect();

    public abstract String getFinalUrl();

    public abstract void getStatus(StatusListener statusListener);

    public abstract boolean isDone();

    public abstract void read(ByteBuffer byteBuffer);

    public abstract void setAddCookieCostUs(long j);

    public abstract void setAuthCredentials(String str, String str2);

    public abstract void setRequestCookieSource(int i);

    public void setRequestFlag(int i) {
    }

    public abstract void setRequestTypeFlags(int i);

    public abstract void setSaveCookieCostUs(long j);

    public abstract void setThrottleNetSpeed(long j);

    public abstract void start();
}
