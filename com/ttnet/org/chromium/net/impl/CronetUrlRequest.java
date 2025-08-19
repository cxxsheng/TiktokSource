package com.ttnet.org.chromium.net.impl;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.net.CronetException;
import com.ttnet.org.chromium.net.InlineExecutionProhibitedException;
import com.ttnet.org.chromium.net.RequestFinishedInfo;
import com.ttnet.org.chromium.net.UploadDataProvider;
import com.ttnet.org.chromium.net.UrlRequest;
import com.ttnet.org.chromium.net.impl.CronetLogger;
import com.ttnet.org.chromium.net.impl.VersionSafeCallbacks;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes49.dex */
public final class CronetUrlRequest extends UrlRequestBase {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public long mAddCookieCostUs;
    public final boolean mAllowDirectExecutor;
    public String mAuthCertPassword;
    public String mAuthCertUsername;
    public final VersionSafeCallbacks.UrlRequestCallback mCallback;
    public final int mCronetEngineId;
    public String mCronetMapKey;
    public final boolean mDisableCache;
    public final boolean mDisableConnectionMigration;
    public CronetException mException;
    public final Executor mExecutor;
    public String mFinalUrl;
    public int mFinishedReason;
    public final int mIdempotency;
    public String mInitialMethod;
    public final String mInitialUrl;
    public final CronetLogger mLogger;
    public CronetMetrics mMetrics;
    public final long mNetworkHandle;
    public Runnable mOnDestroyedCallbackForTesting;
    public OnReadCompletedRunnable mOnReadCompletedTask;
    public final int mPriority;
    public boolean mQuicConnectionMigrationAttempted;
    public boolean mQuicConnectionMigrationSuccessful;
    public final Collection<Object> mRequestAnnotations;
    public final CronetUrlRequestContext mRequestContext;
    public int mRequestCookieSource;
    public final VersionSafeCallbacks.RequestFinishedInfoListener mRequestFinishedListener;
    public int mRequestFlag;
    public final HeadersList mRequestHeaders;
    public int mRequestTimeout;
    public int mRequestTypeFlags;
    public UrlResponseInfoImpl mResponseInfo;
    public long mSaveCookieCostUs;
    public int mSocketConnectTimeout;
    public int mSocketReadTimeout;
    public int mSocketWriteTimeout;
    public boolean mStarted;
    public long mThrottleNetSpeed;
    public final int mTrafficStatsTag;
    public final boolean mTrafficStatsTagSet;
    public final int mTrafficStatsUid;
    public final boolean mTrafficStatsUidSet;
    public CronetUploadDataStream mUploadDataStream;
    public final List<String> mUrlChain;
    public long mUrlRequestAdapter;
    public final Object mUrlRequestAdapterLock = new Object();
    public boolean mWaitingOnRead;
    public boolean mWaitingOnRedirect;

    /* loaded from: classes21.dex */
    public static final class HeadersList extends ArrayList<Map.Entry<String, String>> {
    }

    public interface Natives {
        void abortWhenUploadException(long j, CronetUrlRequest cronetUrlRequest);

        void addRequestCookieHeader(long j, CronetUrlRequest cronetUrlRequest, String str, String str2);

        boolean addRequestHeader(long j, CronetUrlRequest cronetUrlRequest, String str, String str2);

        void appTimeout(long j, CronetUrlRequest cronetUrlRequest);

        long createRequestAdapter(CronetUrlRequest cronetUrlRequest, long j, String str, int i, int i2, boolean z, boolean z2, boolean z3, int i3, boolean z4, int i4, int i5, long j2);

        void destroy(long j, CronetUrlRequest cronetUrlRequest, boolean z);

        void followDeferredRedirect(long j, CronetUrlRequest cronetUrlRequest);

        void getStatus(long j, CronetUrlRequest cronetUrlRequest, VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener);

        boolean readData(long j, CronetUrlRequest cronetUrlRequest, ByteBuffer byteBuffer, int i, int i2);

        void removeRequestCookieHeader(long j, CronetUrlRequest cronetUrlRequest);

        void setAuthCredentials(long j, CronetUrlRequest cronetUrlRequest, String str, String str2);

        boolean setHttpMethod(long j, CronetUrlRequest cronetUrlRequest, String str);

        void setRequestTimeout(long j, CronetUrlRequest cronetUrlRequest, int i);

        void setRequestTypeFlags(long j, CronetUrlRequest cronetUrlRequest, int i);

        void setSocketTimeout(long j, CronetUrlRequest cronetUrlRequest, int i, int i2, int i3);

        void setThrottleNetSpeed(long j, CronetUrlRequest cronetUrlRequest, long j2);

        void start(long j, CronetUrlRequest cronetUrlRequest);
    }

    public static int convertIdempotency(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    public static int convertRequestPriority(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 4 ? 4 : 5;
        }
        return 3;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public String getFinalUrl() {
        return this.mFinalUrl;
    }

    private void onCanceled() {
        CronetUrlRequestMapping.RemoveRequest(this.mCronetMapKey);
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    cronetUrlRequest.mCallback.onCanceled(cronetUrlRequest, cronetUrlRequest.mResponseInfo);
                    CronetUrlRequest.this.maybeReportMetrics();
                } catch (Exception e) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onCanceled method", e);
                }
            }
        });
    }

    public long getUrlRequestAdapterForTesting() {
        long j;
        synchronized (this.mUrlRequestAdapterLock) {
            j = this.mUrlRequestAdapter;
        }
        return j;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public boolean isDone() {
        boolean zIsDoneLocked;
        synchronized (this.mUrlRequestAdapterLock) {
            zIsDoneLocked = isDoneLocked();
        }
        return zIsDoneLocked;
    }

    public boolean isDoneLocked() {
        if (this.mStarted && this.mUrlRequestAdapter == 0) {
            return true;
        }
        return false;
    }

    private void checkNotStarted() {
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mStarted || isDoneLocked()) {
                throw new IllegalStateException("Request is already started.");
            }
        }
    }

    private RequestFinishedInfo getRequestFinishedInfo() {
        return new RequestFinishedInfoImpl(this.mInitialUrl, this.mRequestAnnotations, this.mMetrics, this.mFinishedReason, this.mResponseInfo, this.mException);
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void RemoveRequestCookieHeader() {
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mUrlRequestAdapter == 0) {
                return;
            }
            CronetUrlRequestJni.get().removeRequestCookieHeader(this.mUrlRequestAdapter, this);
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void appTimeout() {
        CronetUrlRequestMapping.RemoveRequest(this.mCronetMapKey);
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mUrlRequestAdapter == 0) {
                return;
            }
            CronetUrlRequestJni.get().appTimeout(this.mUrlRequestAdapter, this);
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void cancel() {
        synchronized (this.mUrlRequestAdapterLock) {
            if (!isDoneLocked() && this.mStarted) {
                destroyRequestAdapterLocked(2);
            }
        }
    }

    public void checkCallingThread() {
        if (!this.mAllowDirectExecutor && this.mRequestContext.isNetworkThread(ThreadMethodProxy.currentThread())) {
            throw new InlineExecutionProhibitedException();
        }
    }

    public void startInternalLocked() {
        String str = this.mCronetMapKey;
        if (str != null) {
            CronetUrlRequestMapping.AddRequest(str, this);
        }
        CronetUrlRequestJni.get().start(this.mUrlRequestAdapter, this);
    }

    public final class OnReadCompletedRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public ByteBuffer mByteBuffer;

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.this.checkCallingThread();
            ByteBuffer byteBuffer = this.mByteBuffer;
            this.mByteBuffer = null;
            try {
                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if (CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    cronetUrlRequest.mWaitingOnRead = true;
                    cronetUrlRequest.mCallback.onReadCompleted(cronetUrlRequest, cronetUrlRequest.mResponseInfo, byteBuffer);
                }
            } catch (Exception e) {
                CronetUrlRequest.this.onCallbackException(e);
            }
        }

        public OnReadCompletedRunnable() {
        }
    }

    private void onNativeAdapterDestroyed() {
        synchronized (this.mUrlRequestAdapterLock) {
            Runnable runnable = this.mOnDestroyedCallbackForTesting;
            if (runnable != null) {
                runnable.run();
            }
            if (this.mException == null) {
                return;
            }
            try {
                this.mExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                            cronetUrlRequest.mCallback.onFailed(cronetUrlRequest, cronetUrlRequest.mResponseInfo, cronetUrlRequest.mException);
                            CronetUrlRequest.this.maybeReportMetrics();
                        } catch (Exception e) {
                            Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onFailed method", e);
                        }
                    }
                });
            } catch (RejectedExecutionException e) {
                Log.e(CronetUrlRequestContext.LOG_TAG, "Exception posting task to executor", e);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void followRedirect() {
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mWaitingOnRedirect) {
                this.mWaitingOnRedirect = false;
                if (isDoneLocked()) {
                    return;
                }
                CronetUrlRequestJni.get().followDeferredRedirect(this.mUrlRequestAdapter, this);
                return;
            }
            throw new IllegalStateException("No redirect to follow.");
        }
    }

    public void maybeReportMetrics() {
        if (this.mMetrics != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    this.mLogger.logCronetTrafficInfo(this.mCronetEngineId, buildCronetTrafficInfo());
                } catch (RuntimeException e) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Error while trying to log CronetTrafficInfo: ", e);
                }
            }
            final RequestFinishedInfoImpl requestFinishedInfoImpl = new RequestFinishedInfoImpl(this.mInitialUrl, this.mRequestAnnotations, this.mMetrics, this.mFinishedReason, this.mResponseInfo, this.mException);
            this.mRequestContext.reportRequestFinished(requestFinishedInfoImpl);
            VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener = this.mRequestFinishedListener;
            if (requestFinishedInfoListener != null) {
                try {
                    requestFinishedInfoListener.getExecutor().execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            CronetUrlRequest.this.mRequestFinishedListener.onRequestFinished(requestFinishedInfoImpl);
                        }
                    });
                } catch (RejectedExecutionException e2) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception posting task to executor", e2);
                }
            }
        }
    }

    private CronetLogger.CronetTrafficInfo buildCronetTrafficInfo() {
        Map<String, List<String>> mapEmptyMap;
        String negotiatedProtocol;
        boolean zWasCached;
        int httpStatusCode;
        long jEstimateHeadersSizeInBytes;
        long jMax;
        long jEstimateHeadersSizeInBytes2;
        long jMax2;
        Duration durationOfSeconds;
        Duration durationOfSeconds2;
        UrlResponseInfoImpl urlResponseInfoImpl = this.mResponseInfo;
        if (urlResponseInfoImpl != null) {
            mapEmptyMap = urlResponseInfoImpl.getAllHeaders();
            negotiatedProtocol = this.mResponseInfo.getNegotiatedProtocol();
            httpStatusCode = this.mResponseInfo.getHttpStatusCode();
            zWasCached = this.mResponseInfo.wasCached();
        } else {
            mapEmptyMap = Collections.emptyMap();
            negotiatedProtocol = "";
            zWasCached = false;
            httpStatusCode = 0;
        }
        long jLongValue = this.mMetrics.getSentByteCount().longValue();
        if (zWasCached && jLongValue == 0) {
            jEstimateHeadersSizeInBytes = 0;
            jMax = 0;
        } else {
            jEstimateHeadersSizeInBytes = estimateHeadersSizeInBytes(this.mRequestHeaders);
            jMax = Math.max(0L, jLongValue - jEstimateHeadersSizeInBytes);
        }
        long jLongValue2 = this.mMetrics.getReceivedByteCount().longValue();
        if (zWasCached && jLongValue2 == 0) {
            jEstimateHeadersSizeInBytes2 = 0;
            jMax2 = 0;
        } else {
            jEstimateHeadersSizeInBytes2 = estimateHeadersSizeInBytes(mapEmptyMap);
            jMax2 = Math.max(0L, jLongValue2 - jEstimateHeadersSizeInBytes2);
        }
        if (this.mMetrics.getRequestStart() != null && this.mMetrics.getResponseStart() != null) {
            durationOfSeconds = Duration.ofMillis(this.mMetrics.getResponseStart().getTime() - this.mMetrics.getRequestStart().getTime());
        } else {
            durationOfSeconds = Duration.ofSeconds(0L);
        }
        if (this.mMetrics.getRequestStart() != null && this.mMetrics.getRequestEnd() != null) {
            durationOfSeconds2 = Duration.ofMillis(this.mMetrics.getRequestEnd().getTime() - this.mMetrics.getRequestStart().getTime());
        } else {
            durationOfSeconds2 = Duration.ofSeconds(0L);
        }
        return new CronetLogger.CronetTrafficInfo(jEstimateHeadersSizeInBytes, jMax, jEstimateHeadersSizeInBytes2, jMax2, httpStatusCode, durationOfSeconds, durationOfSeconds2, negotiatedProtocol, this.mQuicConnectionMigrationAttempted, this.mQuicConnectionMigrationSuccessful);
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void start() throws Throwable {
        int i;
        synchronized (this.mUrlRequestAdapterLock) {
            try {
                try {
                    checkNotStarted();
                    try {
                        try {
                            try {
                                try {
                                    this.mUrlRequestAdapter = CronetUrlRequestJni.get().createRequestAdapter(this, this.mRequestContext.getUrlRequestContextAdapter(), this.mInitialUrl, this.mPriority, this.mRequestFlag, this.mDisableCache, this.mDisableConnectionMigration, this.mTrafficStatsTagSet, this.mTrafficStatsTag, this.mTrafficStatsUidSet, this.mTrafficStatsUid, this.mIdempotency, this.mNetworkHandle);
                                    this.mRequestContext.onRequestStarted();
                                    if (this.mInitialMethod != null && !CronetUrlRequestJni.get().setHttpMethod(this.mUrlRequestAdapter, this, this.mInitialMethod)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Invalid http method ");
                                        sb.append(this.mInitialMethod);
                                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                    }
                                    Iterator<Map.Entry<String, String>> it = this.mRequestHeaders.iterator();
                                    boolean z = false;
                                    while (it.hasNext()) {
                                        Map.Entry<String, String> next = it.next();
                                        if (next.getKey().equalsIgnoreCase("Content-Type") && !next.getValue().isEmpty()) {
                                            z = true;
                                        }
                                        if (next.getKey().equalsIgnoreCase("Tt-Map-Key") && !next.getValue().isEmpty()) {
                                            this.mCronetMapKey = next.getValue();
                                        }
                                        if (!CronetUrlRequestJni.get().addRequestHeader(this.mUrlRequestAdapter, this, next.getKey(), next.getValue())) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Invalid header ");
                                            sb2.append(next.getKey());
                                            sb2.append("=");
                                            sb2.append(next.getValue());
                                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                                        }
                                    }
                                    Natives natives = CronetUrlRequestJni.get();
                                    long j = this.mUrlRequestAdapter;
                                    i = this.mSocketConnectTimeout;
                                    natives.setSocketTimeout(j, this, i, this.mSocketReadTimeout, this.mSocketWriteTimeout);
                                    CronetUrlRequestJni.get().setRequestTimeout(this.mUrlRequestAdapter, this, this.mRequestTimeout);
                                    if (this.mThrottleNetSpeed > 0) {
                                        CronetUrlRequestJni.get().setThrottleNetSpeed(this.mUrlRequestAdapter, this, this.mThrottleNetSpeed);
                                    }
                                    if (this.mRequestTypeFlags > 0) {
                                        CronetUrlRequestJni.get().setRequestTypeFlags(this.mUrlRequestAdapter, this, this.mRequestTypeFlags);
                                    }
                                    if (this.mAuthCertUsername != null && this.mAuthCertPassword != null) {
                                        CronetUrlRequestJni.get().setAuthCredentials(this.mUrlRequestAdapter, this, this.mAuthCertUsername, this.mAuthCertPassword);
                                    }
                                    CronetUploadDataStream cronetUploadDataStream = this.mUploadDataStream;
                                    if (cronetUploadDataStream != null) {
                                        try {
                                            if (z) {
                                                this.mStarted = true;
                                                cronetUploadDataStream.postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.1
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        CronetUrlRequest.this.mUploadDataStream.initializeWithRequest();
                                                        synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                                                            if (CronetUrlRequest.this.isDoneLocked()) {
                                                                return;
                                                            }
                                                            CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                                                            cronetUrlRequest.mUploadDataStream.attachNativeAdapterToRequest(cronetUrlRequest.mUrlRequestAdapter);
                                                            CronetUrlRequest.this.startInternalLocked();
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
                                        } catch (RuntimeException e) {
                                            e = e;
                                            destroyRequestAdapterLocked(i);
                                            throw e;
                                        }
                                    }
                                    this.mStarted = true;
                                    startInternalLocked();
                                } catch (RuntimeException e2) {
                                    e = e2;
                                    i = 1;
                                    destroyRequestAdapterLocked(i);
                                    throw e;
                                }
                            } catch (RuntimeException e3) {
                                e = e3;
                                i = 1;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (RuntimeException e4) {
                            e = e4;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (RuntimeException e5) {
                        e = e5;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setAddCookieCostUs(long j) {
        this.mAddCookieCostUs = j;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setRequestCookieSource(int i) {
        this.mRequestCookieSource = i;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setRequestFlag(int i) {
        this.mRequestFlag = i;
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setRequestTimeout(int i) {
        this.mRequestTimeout = i;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setSaveCookieCostUs(long j) {
        this.mSaveCookieCostUs = j;
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketConnectTimeout(int i) {
        this.mSocketConnectTimeout = i;
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketReadTimeout(int i) {
        this.mSocketReadTimeout = i;
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketWriteTimeout(int i) {
        this.mSocketWriteTimeout = i;
    }

    public void setOnDestroyedUploadCallbackForTesting(Runnable runnable) {
        this.mUploadDataStream.setOnDestroyedCallbackForTesting(runnable);
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setRequestTypeFlags(int i) {
        this.mRequestTypeFlags = i | this.mRequestTypeFlags;
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setHttpMethod(String str) {
        checkNotStarted();
        if (str != null) {
            this.mInitialMethod = str;
            return;
        }
        throw new NullPointerException("Method is required.");
    }

    public void setOnDestroyedCallbackForTesting(Runnable runnable) {
        synchronized (this.mUrlRequestAdapterLock) {
            this.mOnDestroyedCallbackForTesting = runnable;
        }
    }

    private void failWithException(CronetException cronetException) {
        synchronized (this.mUrlRequestAdapterLock) {
            if (isDoneLocked()) {
                return;
            }
            this.mException = cronetException;
            destroyRequestAdapterLocked(1);
        }
    }

    private void onSucceeded(long j) {
        this.mResponseInfo.setReceivedByteCount(j);
        CronetUrlRequestMapping.RemoveRequest(this.mCronetMapKey);
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if (CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.this.destroyRequestAdapterLocked(0);
                    try {
                        CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                        cronetUrlRequest.mCallback.onSucceeded(cronetUrlRequest, cronetUrlRequest.mResponseInfo);
                        CronetUrlRequest.this.maybeReportMetrics();
                    } catch (Exception e) {
                        Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onSucceeded method", e);
                    }
                }
            }
        });
    }

    private void postTaskToExecutor(Runnable runnable) {
        try {
            this.mExecutor.execute(runnable);
        } catch (RejectedExecutionException e) {
            Log.e(CronetUrlRequestContext.LOG_TAG, "Exception posting task to executor", e);
            failWithException(new CronetExceptionImpl("Exception posting task to executor", e));
        }
    }

    public void onCallbackException(Exception exc) {
        CallbackExceptionImpl callbackExceptionImpl = new CallbackExceptionImpl("Exception received from UrlRequest.Callback", exc);
        Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in CalledByNative method", exc);
        failWithException(callbackExceptionImpl);
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setThrottleNetSpeed(long j) {
        synchronized (this.mUrlRequestAdapterLock) {
            this.mThrottleNetSpeed = j;
            if (this.mUrlRequestAdapter != 0) {
                CronetUrlRequestJni.get().setThrottleNetSpeed(this.mUrlRequestAdapter, this, j);
            }
        }
    }

    public static long estimateHeadersSizeInBytes(HeadersList headersList) {
        long length = 0;
        if (headersList == null) {
            return 0L;
        }
        Iterator<Map.Entry<String, String>> it = headersList.iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if (next.getKey() != null) {
                length += r0.length();
            }
            if (next.getValue() != null) {
                length += next.getValue().length();
            }
        }
        return length;
    }

    public void destroyRequestAdapterLocked(int i) {
        boolean z;
        this.mFinishedReason = i;
        if (this.mUrlRequestAdapter == 0) {
            return;
        }
        this.mRequestContext.onRequestDestroyed();
        Natives natives = CronetUrlRequestJni.get();
        long j = this.mUrlRequestAdapter;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        natives.destroy(j, this, z);
        this.mUrlRequestAdapter = 0L;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void getStatus(UrlRequest.StatusListener statusListener) {
        final VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener = new VersionSafeCallbacks.UrlRequestStatusListener(statusListener);
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mUrlRequestAdapter != 0) {
                CronetUrlRequestJni.get().getStatus(this.mUrlRequestAdapter, this, urlRequestStatusListener);
            } else {
                postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        urlRequestStatusListener.onStatus(-1);
                    }
                });
            }
        }
    }

    public void onUploadException(Throwable th) {
        Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in upload method", th);
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mUrlRequestAdapter == 0) {
                return;
            }
            CronetUrlRequestJni.get().abortWhenUploadException(this.mUrlRequestAdapter, this);
        }
    }

    public static long estimateHeadersSizeInBytes(Map<String, List<String>> map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                length += r0.length();
            }
            if (entry.getValue() != null) {
                while (entry.getValue().iterator().hasNext()) {
                    length += r2.next().length();
                }
            }
        }
        return length;
    }

    private int mapUrlRequestErrorToApiErrorCode(int i) {
        switch (i) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            default:
                String str = CronetUrlRequestContext.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown error code: ");
                sb.append(i);
                Log.e(str, StringBuilderCache.release(sb), new Object[0]);
                return i;
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void read(ByteBuffer byteBuffer) {
        Preconditions.checkHasRemaining(byteBuffer);
        Preconditions.checkDirect(byteBuffer);
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mWaitingOnRead) {
                this.mWaitingOnRead = false;
                if (isDoneLocked()) {
                    return;
                }
                if (CronetUrlRequestJni.get().readData(this.mUrlRequestAdapter, this, byteBuffer, byteBuffer.position(), byteBuffer.limit())) {
                    return;
                }
                this.mWaitingOnRead = true;
                throw new IllegalArgumentException("Unable to call native read");
            }
            throw new IllegalStateException("Unexpected read attempt.");
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setAuthCredentials(String str, String str2) {
        this.mAuthCertUsername = str;
        this.mAuthCertPassword = str2;
    }

    private void onStatus(final VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener, final int i) {
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                urlRequestStatusListener.onStatus(UrlRequestBase.convertLoadState(i));
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void cancelWithException(String str, Throwable th) {
        failWithException(new CronetExceptionImpl(str, th));
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void AddRequestCookieHeader(String str, String str2) {
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mUrlRequestAdapter == 0) {
                return;
            }
            CronetUrlRequestJni.get().addRequestCookieHeader(this.mUrlRequestAdapter, this, str, str2);
        }
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor) {
        if (uploadDataProvider != null) {
            if (this.mInitialMethod == null) {
                this.mInitialMethod = "POST";
            }
            this.mUploadDataStream = new CronetUploadDataStream(uploadDataProvider, executor, this);
            return;
        }
        throw new NullPointerException("Invalid UploadDataProvider.");
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void addHeader(String str, String str2) {
        checkNotStarted();
        if (str != null) {
            if (str2 != null) {
                this.mRequestHeaders.add(new AbstractMap.SimpleImmutableEntry(str, str2));
                return;
            }
            throw new NullPointerException("Invalid header value.");
        }
        throw new NullPointerException("Invalid header name.");
    }

    private String[] addSecurityFactor(String str, String[] strArr) {
        HashMap map = new HashMap();
        int i = 0;
        for (int i2 = 0; i2 < strArr.length; i2 += 2) {
            map.put(strArr[i2].toLowerCase(Locale.US), strArr[i2 + 1]);
        }
        Map<String, String> mapOnCallToAddSecurityFactor = this.mRequestContext.onCallToAddSecurityFactor(str, map);
        if (mapOnCallToAddSecurityFactor == null) {
            return null;
        }
        String[] strArr2 = new String[mapOnCallToAddSecurityFactor.size() * 2];
        for (Map.Entry<String, String> entry : mapOnCallToAddSecurityFactor.entrySet()) {
            strArr2[i] = entry.getKey();
            strArr2[i + 1] = entry.getValue();
            i += 2;
        }
        return strArr2;
    }

    private void onReadCompleted(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        this.mResponseInfo.setReceivedByteCount(j);
        if (byteBuffer.position() == i2 && byteBuffer.limit() == i3) {
            if (this.mOnReadCompletedTask == null) {
                this.mOnReadCompletedTask = new OnReadCompletedRunnable();
            }
            byteBuffer.position(i2 + i);
            OnReadCompletedRunnable onReadCompletedRunnable = this.mOnReadCompletedTask;
            onReadCompletedRunnable.mByteBuffer = byteBuffer;
            postTaskToExecutor(onReadCompletedRunnable);
            return;
        }
        failWithException(new CronetExceptionImpl("ByteBuffer modified externally during read", null));
    }

    private void onError(int i, int i2, int i3, String str, long j) {
        UrlResponseInfoImpl urlResponseInfoImpl = this.mResponseInfo;
        if (urlResponseInfoImpl != null) {
            urlResponseInfoImpl.setReceivedByteCount(j);
        }
        CronetUrlRequestMapping.RemoveRequest(this.mCronetMapKey);
        if (i != 10 && i != 3) {
            int iMapUrlRequestErrorToApiErrorCode = mapUrlRequestErrorToApiErrorCode(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception in CronetUrlRequest: ");
            sb.append(str);
            failWithException(new NetworkExceptionImpl(StringBuilderCache.release(sb), iMapUrlRequestErrorToApiErrorCode, i2));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Exception in CronetUrlRequest: ");
        sb2.append(str);
        failWithException(new QuicExceptionImpl(StringBuilderCache.release(sb2), i, i2, i3));
    }

    private UrlResponseInfoImpl prepareResponseInfoOnNetworkThread(int i, String str, String[] strArr, boolean z, String str2, String str3, long j) {
        HeadersList headersList = new HeadersList();
        for (int i2 = 0; i2 < strArr.length; i2 += 2) {
            headersList.add(new AbstractMap.SimpleImmutableEntry(strArr[i2], strArr[i2 + 1]));
        }
        return new UrlResponseInfoImpl(new ArrayList(this.mUrlChain), i, str, headersList, z, str2, str3, j);
    }

    private void onResponseStarted(int i, String str, String[] strArr, boolean z, String str2, String str3, long j, final String str4) {
        this.mResponseInfo = prepareResponseInfoOnNetworkThread(i, str, strArr, z, str2, str3, j);
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CronetUrlRequest.this.checkCallingThread();
                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if (CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    cronetUrlRequest.mWaitingOnRead = true;
                    try {
                        cronetUrlRequest.mCallback.onResponseStarted(cronetUrlRequest, cronetUrlRequest.mResponseInfo, str4);
                    } catch (Exception e) {
                        CronetUrlRequest.this.onCallbackException(e);
                    }
                }
            }
        });
    }

    private void onRedirectReceived(final String str, int i, String str2, String[] strArr, boolean z, String str3, String str4, long j, final String str5) {
        final UrlResponseInfoImpl urlResponseInfoImplPrepareResponseInfoOnNetworkThread = prepareResponseInfoOnNetworkThread(i, str2, strArr, z, str3, str4, j);
        this.mResponseInfo = urlResponseInfoImplPrepareResponseInfoOnNetworkThread;
        this.mUrlChain.add(str);
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.CronetUrlRequest.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CronetUrlRequest.this.checkCallingThread();
                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if (CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    cronetUrlRequest.mWaitingOnRedirect = true;
                    try {
                        cronetUrlRequest.mCallback.onRedirectReceived(cronetUrlRequest, urlResponseInfoImplPrepareResponseInfoOnNetworkThread, str, str5);
                    } catch (Exception e) {
                        CronetUrlRequest.this.onCallbackException(e);
                    }
                }
            }
        });
    }

    public CronetUrlRequest(CronetUrlRequestContext cronetUrlRequestContext, String str, int i, UrlRequest.Callback callback, Executor executor, Collection<Object> collection, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5, int i3, RequestFinishedInfo.Listener listener, int i4, long j) {
        VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener;
        ArrayList arrayList = new ArrayList();
        this.mUrlChain = arrayList;
        this.mRequestHeaders = new HeadersList();
        if (str != null) {
            if (callback != null) {
                if (executor != null) {
                    this.mAllowDirectExecutor = z3;
                    this.mRequestContext = cronetUrlRequestContext;
                    this.mCronetEngineId = cronetUrlRequestContext.getCronetEngineId();
                    this.mLogger = cronetUrlRequestContext.getCronetLogger();
                    this.mInitialUrl = str;
                    arrayList.add(str);
                    this.mPriority = convertRequestPriority(i);
                    this.mCallback = new VersionSafeCallbacks.UrlRequestCallback(callback);
                    this.mExecutor = executor;
                    this.mRequestAnnotations = collection;
                    this.mDisableCache = z;
                    this.mDisableConnectionMigration = z2;
                    this.mTrafficStatsTagSet = z4;
                    this.mTrafficStatsTag = i2;
                    this.mTrafficStatsUidSet = z5;
                    this.mTrafficStatsUid = i3;
                    if (listener != null) {
                        requestFinishedInfoListener = new VersionSafeCallbacks.RequestFinishedInfoListener(listener);
                    } else {
                        requestFinishedInfoListener = null;
                    }
                    this.mRequestFinishedListener = requestFinishedInfoListener;
                    this.mIdempotency = convertIdempotency(i4);
                    this.mNetworkHandle = j;
                    return;
                }
                throw new NullPointerException("Executor is required");
            }
            throw new NullPointerException("Listener is required");
        }
        throw new NullPointerException("URL is required");
    }

    private void onMetricsCollected(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z, long j14, long j15, String str, long j16, long j17, String str2, String str3, String str4, String str5, boolean z2, boolean z3, int i, boolean z4, boolean z5) {
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mMetrics == null) {
                CronetMetrics cronetMetrics = new CronetMetrics(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, z, j14, j15, str, j16, j17, str2, str3, this.mAddCookieCostUs, this.mSaveCookieCostUs, this.mRequestCookieSource, z2, z3, i);
                this.mMetrics = cronetMetrics;
                cronetMetrics.setRequestLog(str5);
                this.mFinalUrl = str4;
                this.mQuicConnectionMigrationAttempted = z4;
                this.mQuicConnectionMigrationSuccessful = z5;
            } else {
                throw new IllegalStateException("Metrics collection should only happen once.");
            }
        }
    }
}
