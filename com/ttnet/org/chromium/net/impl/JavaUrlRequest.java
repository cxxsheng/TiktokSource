package com.ttnet.org.chromium.net.impl;

import android.net.TrafficStats;
import android.os.Build;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ttnet.org.chromium.net.CronetException;
import com.ttnet.org.chromium.net.InlineExecutionProhibitedException;
import com.ttnet.org.chromium.net.ThreadStatsUid;
import com.ttnet.org.chromium.net.UploadDataProvider;
import com.ttnet.org.chromium.net.UrlRequest;
import com.ttnet.org.chromium.net.UrlResponseInfo;
import com.ttnet.org.chromium.net.impl.CronetLogger;
import com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils;
import com.ttnet.org.chromium.net.impl.VersionSafeCallbacks;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.time.Duration;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* loaded from: classes49.dex */
public final class JavaUrlRequest extends UrlRequestBase {
    public static final String TAG = "JavaUrlRequest";
    public final boolean mAllowDirectExecutor;
    public final AsyncUrlRequestCallback mCallbackAsync;
    public final int mCronetEngineId;
    public String mCurrentUrl;
    public HttpURLConnection mCurrentUrlConnection;
    public final Executor mExecutor;
    public String mInitialMethod;
    public final CronetLogger mLogger;
    public OutputStreamDataSink mOutputStreamDataSink;
    public String mPendingRedirectUrl;
    public ReadableByteChannel mResponseChannel;
    public VersionSafeCallbacks.UploadDataProviderWrapper mUploadDataProvider;
    public Executor mUploadExecutor;
    public UrlResponseInfoImpl mUrlResponseInfo;
    public final String mUserAgent;
    public final Map<String, String> mRequestHeaders = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    public final List<String> mUrlChain = new ArrayList();
    public final AtomicInteger mState = new AtomicInteger(0);
    public final AtomicBoolean mUploadProviderClosed = new AtomicBoolean(false);
    public volatile int mAdditionalStatusDetails = -1;

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void AddRequestCookieHeader(String str, String str2) {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void RemoveRequestCookieHeader() {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public String getFinalUrl() {
        return "";
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setAddCookieCostUs(long j) {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setAuthCredentials(String str, String str2) {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setRequestCookieSource(int i) {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setRequestTimeout(int i) {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setRequestTypeFlags(int i) {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setSaveCookieCostUs(long j) {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketConnectTimeout(int i) {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketReadTimeout(int i) {
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setSocketWriteTimeout(int i) {
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void setThrottleNetSpeed(long j) {
    }

    /* loaded from: classes41.dex */
    public final class OutputStreamDataSink extends JavaUploadDataSinkBase {
        public WritableByteChannel mOutputChannel;
        public final AtomicBoolean mOutputChannelClosed;
        public final HttpURLConnection mUrlConnection;
        public OutputStream mUrlConnectionOutputStream;

        @Override // com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase
        public void finish() {
            closeOutputChannel();
            JavaUrlRequest.this.fireGetHeaders();
        }

        public void closeOutputChannel() {
            if (this.mOutputChannel != null && this.mOutputChannelClosed.compareAndSet(false, true)) {
                this.mOutputChannel.close();
            }
        }

        @Override // com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase
        public void initializeRead() throws IOException {
            if (this.mOutputChannel == null) {
                JavaUrlRequest.this.mAdditionalStatusDetails = 10;
                this.mUrlConnection.setDoOutput(true);
                this.mUrlConnection.connect();
                JavaUrlRequest.this.mAdditionalStatusDetails = 12;
                OutputStream outputStream = this.mUrlConnection.getOutputStream();
                this.mUrlConnectionOutputStream = outputStream;
                this.mOutputChannel = Channels.newChannel(outputStream);
            }
        }

        @Override // com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase
        public Runnable getErrorSettingRunnable(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
            return JavaUrlRequest.this.errorSetting(checkedRunnable);
        }

        @Override // com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase
        public Runnable getUploadErrorSettingRunnable(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
            return JavaUrlRequest.this.uploadErrorSetting(checkedRunnable);
        }

        @Override // com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase
        public void processUploadError(Throwable th) {
            JavaUrlRequest.this.enterUploadErrorState(th);
        }

        @Override // com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase
        public void initializeStart(long j) {
            if (j > 0) {
                this.mUrlConnection.setFixedLengthStreamingMode(j);
            } else {
                this.mUrlConnection.setChunkedStreamingMode(8192);
            }
        }

        @Override // com.ttnet.org.chromium.net.impl.JavaUploadDataSinkBase
        public int processSuccessfulRead(ByteBuffer byteBuffer) throws IOException {
            int iWrite = 0;
            while (byteBuffer.hasRemaining()) {
                iWrite += this.mOutputChannel.write(byteBuffer);
            }
            this.mUrlConnectionOutputStream.flush();
            return iWrite;
        }

        public OutputStreamDataSink(Executor executor, Executor executor2, HttpURLConnection httpURLConnection, VersionSafeCallbacks.UploadDataProviderWrapper uploadDataProviderWrapper) {
            super(executor, executor2, uploadDataProviderWrapper);
            this.mOutputChannelClosed = new AtomicBoolean(false);
            this.mUrlConnection = httpURLConnection;
        }
    }

    private void fireDisconnect() {
        this.mExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                OutputStreamDataSink outputStreamDataSink = JavaUrlRequest.this.mOutputStreamDataSink;
                if (outputStreamDataSink != null) {
                    try {
                        outputStreamDataSink.closeOutputChannel();
                    } catch (IOException unused) {
                    }
                }
                HttpURLConnection httpURLConnection = JavaUrlRequest.this.mCurrentUrlConnection;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    JavaUrlRequest.this.mCurrentUrlConnection = null;
                }
            }
        });
    }

    public void closeResponseChannel() {
        this.mExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ReadableByteChannel readableByteChannel = JavaUrlRequest.this.mResponseChannel;
                if (readableByteChannel != null) {
                    try {
                        readableByteChannel.close();
                    } catch (IOException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    JavaUrlRequest.this.mResponseChannel = null;
                }
            }
        });
    }

    public void fireOpenConnection() {
        this.mExecutor.execute(errorSetting(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.7
            @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
            public void run() throws JSONException, IOException {
                if (JavaUrlRequest.this.mState.get() == 8) {
                    return;
                }
                URL url = new URL(JavaUrlRequest.this.mCurrentUrl);
                HttpURLConnection httpURLConnection = JavaUrlRequest.this.mCurrentUrlConnection;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    JavaUrlRequest.this.mCurrentUrlConnection = null;
                }
                JavaUrlRequest.this.mCurrentUrlConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
                boolean z = false;
                JavaUrlRequest.this.mCurrentUrlConnection.setInstanceFollowRedirects(false);
                if (!JavaUrlRequest.this.mRequestHeaders.containsKey("User-Agent")) {
                    JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                    javaUrlRequest.mRequestHeaders.put("User-Agent", javaUrlRequest.mUserAgent);
                }
                for (Map.Entry<String, String> entry : JavaUrlRequest.this.mRequestHeaders.entrySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(JavaUrlRequest.this.mCurrentUrlConnection, entry.getKey(), entry.getValue());
                }
                JavaUrlRequest javaUrlRequest2 = JavaUrlRequest.this;
                if (javaUrlRequest2.mInitialMethod == null) {
                    javaUrlRequest2.mInitialMethod = "GET";
                }
                javaUrlRequest2.mCurrentUrlConnection.setRequestMethod(javaUrlRequest2.mInitialMethod);
                JavaUrlRequest javaUrlRequest3 = JavaUrlRequest.this;
                VersionSafeCallbacks.UploadDataProviderWrapper uploadDataProviderWrapper = javaUrlRequest3.mUploadDataProvider;
                if (uploadDataProviderWrapper != null) {
                    javaUrlRequest3.mOutputStreamDataSink = javaUrlRequest3.new OutputStreamDataSink(javaUrlRequest3.mUploadExecutor, javaUrlRequest3.mExecutor, javaUrlRequest3.mCurrentUrlConnection, uploadDataProviderWrapper);
                    JavaUrlRequest javaUrlRequest4 = JavaUrlRequest.this;
                    OutputStreamDataSink outputStreamDataSink = javaUrlRequest4.mOutputStreamDataSink;
                    if (javaUrlRequest4.mUrlChain.size() == 1) {
                        z = true;
                    }
                    outputStreamDataSink.start(z);
                    return;
                }
                javaUrlRequest3.mAdditionalStatusDetails = 10;
                JavaUrlRequest.this.mCurrentUrlConnection.connect();
                JavaUrlRequest.this.fireGetHeaders();
            }
        }));
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void followRedirect() {
        transitionStates(3, 1, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                javaUrlRequest.mCurrentUrl = javaUrlRequest.mPendingRedirectUrl;
                javaUrlRequest.mPendingRedirectUrl = null;
                javaUrlRequest.fireOpenConnection();
            }
        });
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void start() {
        this.mAdditionalStatusDetails = 10;
        transitionStates(0, 1, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                javaUrlRequest.mUrlChain.add(javaUrlRequest.mCurrentUrl);
                JavaUrlRequest.this.fireOpenConnection();
            }
        });
    }

    public final class AsyncUrlRequestCallback {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final VersionSafeCallbacks.UrlRequestCallback mCallback;
        public final Executor mFallbackExecutor;
        public final Executor mUserExecutor;

        public void maybeReportMetrics() {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                    javaUrlRequest.mLogger.logCronetTrafficInfo(javaUrlRequest.mCronetEngineId, buildCronetTrafficInfo());
                } catch (RuntimeException unused) {
                }
            }
        }

        private CronetLogger.CronetTrafficInfo buildCronetTrafficInfo() {
            Map<String, List<String>> mapEmptyMap;
            String negotiatedProtocol;
            boolean zWasCached;
            int httpStatusCode;
            long jEstimateHeadersSizeInBytes;
            long j;
            long jEstimateHeadersSizeInBytesList;
            long contentLengthString;
            UrlResponseInfoImpl urlResponseInfoImpl = JavaUrlRequest.this.mUrlResponseInfo;
            if (urlResponseInfoImpl != null) {
                mapEmptyMap = urlResponseInfoImpl.getAllHeaders();
                negotiatedProtocol = JavaUrlRequest.this.mUrlResponseInfo.getNegotiatedProtocol();
                httpStatusCode = JavaUrlRequest.this.mUrlResponseInfo.getHttpStatusCode();
                zWasCached = JavaUrlRequest.this.mUrlResponseInfo.wasCached();
            } else {
                mapEmptyMap = Collections.emptyMap();
                negotiatedProtocol = "";
                zWasCached = false;
                httpStatusCode = 0;
            }
            if (zWasCached) {
                jEstimateHeadersSizeInBytes = 0;
                j = 0;
                contentLengthString = 0;
                jEstimateHeadersSizeInBytesList = 0;
            } else {
                jEstimateHeadersSizeInBytes = JavaUrlRequest.estimateHeadersSizeInBytes(JavaUrlRequest.this.mRequestHeaders);
                j = -1;
                jEstimateHeadersSizeInBytesList = JavaUrlRequest.estimateHeadersSizeInBytesList(mapEmptyMap);
                if (mapEmptyMap.containsKey("Content-Length")) {
                    contentLengthString = JavaUrlRequest.parseContentLengthString(mapEmptyMap.get("Content-Length").get(0));
                } else {
                    contentLengthString = -1;
                }
            }
            return new CronetLogger.CronetTrafficInfo(jEstimateHeadersSizeInBytes, j, jEstimateHeadersSizeInBytesList, contentLengthString, httpStatusCode, Duration.ofSeconds(0L), Duration.ofSeconds(0L), negotiatedProtocol, false, false);
        }

        public void onCanceled(final UrlResponseInfo urlResponseInfo) {
            JavaUrlRequest.this.closeResponseChannel();
            this.mUserExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                        asyncUrlRequestCallback.mCallback.onCanceled(JavaUrlRequest.this, urlResponseInfo);
                        AsyncUrlRequestCallback.this.maybeReportMetrics();
                    } catch (Exception unused) {
                    }
                }
            });
        }

        public void onResponseStarted(UrlResponseInfo urlResponseInfo) {
            execute(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.3
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
                public void run() {
                    if (JavaUrlRequest.this.mState.compareAndSet(1, 4)) {
                        AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                        VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = asyncUrlRequestCallback.mCallback;
                        JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                        urlRequestCallback.onResponseStarted(javaUrlRequest, javaUrlRequest.mUrlResponseInfo, "");
                    }
                }
            });
        }

        public void onSucceeded(final UrlResponseInfo urlResponseInfo) {
            this.mUserExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                        asyncUrlRequestCallback.mCallback.onSucceeded(JavaUrlRequest.this, urlResponseInfo);
                        AsyncUrlRequestCallback.this.maybeReportMetrics();
                    } catch (Exception unused) {
                    }
                }
            });
        }

        public void execute(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
            try {
                this.mUserExecutor.execute(JavaUrlRequest.this.userErrorSetting(checkedRunnable));
            } catch (RejectedExecutionException e) {
                JavaUrlRequest.this.enterErrorState(new CronetExceptionImpl("Exception posting task to executor", e));
            }
        }

        public void onReadCompleted(final UrlResponseInfo urlResponseInfo, final ByteBuffer byteBuffer) {
            execute(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.4
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
                public void run() {
                    if (JavaUrlRequest.this.mState.compareAndSet(5, 4)) {
                        AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                        asyncUrlRequestCallback.mCallback.onReadCompleted(JavaUrlRequest.this, urlResponseInfo, byteBuffer);
                    }
                }
            });
        }

        public void onRedirectReceived(final UrlResponseInfo urlResponseInfo, final String str) {
            execute(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.2
                @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
                public void run() {
                    AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                    asyncUrlRequestCallback.mCallback.onRedirectReceived(JavaUrlRequest.this, urlResponseInfo, str, "");
                }
            });
        }

        public void sendStatus(final VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener, final int i) {
            this.mUserExecutor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    urlRequestStatusListener.onStatus(i);
                }
            });
        }

        public void onFailed(final UrlResponseInfo urlResponseInfo, final CronetException cronetException) {
            JavaUrlRequest.this.closeResponseChannel();
            Runnable runnable = new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.AsyncUrlRequestCallback.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AsyncUrlRequestCallback asyncUrlRequestCallback = AsyncUrlRequestCallback.this;
                        asyncUrlRequestCallback.mCallback.onFailed(JavaUrlRequest.this, urlResponseInfo, cronetException);
                        AsyncUrlRequestCallback.this.maybeReportMetrics();
                    } catch (Exception unused) {
                    }
                }
            };
            try {
                this.mUserExecutor.execute(runnable);
            } catch (InlineExecutionProhibitedException unused) {
                Executor executor = this.mFallbackExecutor;
                if (executor != null) {
                    executor.execute(runnable);
                }
            }
        }

        public AsyncUrlRequestCallback(UrlRequest.Callback callback, Executor executor) {
            this.mCallback = new VersionSafeCallbacks.UrlRequestCallback(callback);
            if (JavaUrlRequest.this.mAllowDirectExecutor) {
                this.mUserExecutor = executor;
                this.mFallbackExecutor = null;
            } else {
                this.mUserExecutor = new JavaUrlRequestUtils.DirectPreventingExecutor(executor);
                this.mFallbackExecutor = executor;
            }
        }
    }

    private void checkNotStarted() {
        int i = this.mState.get();
        if (i == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request is already started. State is: ");
        sb.append(i);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void fireCloseUploadDataProvider() {
        if (this.mUploadDataProvider != null && this.mUploadProviderClosed.compareAndSet(false, true)) {
            try {
                this.mUploadExecutor.execute(uploadErrorSetting(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.5
                    @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
                    public void run() {
                        JavaUrlRequest.this.mUploadDataProvider.close();
                    }
                }));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public void fireGetHeaders() {
        this.mAdditionalStatusDetails = 13;
        this.mExecutor.execute(errorSetting(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.4
            @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
            public void run() {
                ReadableByteChannel readableByteChannelWrap;
                List<String> list;
                if (JavaUrlRequest.this.mCurrentUrlConnection == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                String headerField = "http/1.1";
                int i = 0;
                while (true) {
                    String headerFieldKey = JavaUrlRequest.this.mCurrentUrlConnection.getHeaderFieldKey(i);
                    if (headerFieldKey == null) {
                        break;
                    }
                    if ("X-Android-Selected-Transport".equalsIgnoreCase(headerFieldKey)) {
                        headerField = JavaUrlRequest.this.mCurrentUrlConnection.getHeaderField(i);
                    }
                    if (!headerFieldKey.startsWith("X-Android")) {
                        arrayList.add(new AbstractMap.SimpleEntry(headerFieldKey, JavaUrlRequest.this.mCurrentUrlConnection.getHeaderField(i)));
                    }
                    i++;
                }
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(JavaUrlRequest.this.mCurrentUrlConnection);
                JavaUrlRequest.this.mUrlResponseInfo = new UrlResponseInfoImpl(new ArrayList(JavaUrlRequest.this.mUrlChain), iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, JavaUrlRequest.this.mCurrentUrlConnection.getResponseMessage(), Collections.unmodifiableList(arrayList), false, headerField, "", 0L);
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode >= 300 && iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode < 400 && (list = JavaUrlRequest.this.mUrlResponseInfo.getAllHeaders().get("location")) != null) {
                    JavaUrlRequest.this.fireRedirectReceived(list.get(0));
                    return;
                }
                JavaUrlRequest.this.fireCloseUploadDataProvider();
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode >= 400) {
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(JavaUrlRequest.this.mCurrentUrlConnection);
                    JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                    if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream == null) {
                        readableByteChannelWrap = null;
                    } else {
                        readableByteChannelWrap = InputStreamChannel.wrap(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream);
                    }
                    javaUrlRequest.mResponseChannel = readableByteChannelWrap;
                    JavaUrlRequest javaUrlRequest2 = JavaUrlRequest.this;
                    javaUrlRequest2.mCallbackAsync.onResponseStarted(javaUrlRequest2.mUrlResponseInfo);
                    return;
                }
                JavaUrlRequest javaUrlRequest3 = JavaUrlRequest.this;
                javaUrlRequest3.mResponseChannel = InputStreamChannel.wrap(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(javaUrlRequest3.mCurrentUrlConnection));
                JavaUrlRequest javaUrlRequest4 = JavaUrlRequest.this;
                javaUrlRequest4.mCallbackAsync.onResponseStarted(javaUrlRequest4.mUrlResponseInfo);
            }
        }));
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public boolean isDone() {
        int i = this.mState.get();
        if (i != 7 && i != 6 && i != 8) {
            return false;
        }
        return true;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void cancel() {
        int andSet = this.mState.getAndSet(8);
        if (andSet != 1 && andSet != 2 && andSet != 3 && andSet != 4 && andSet != 5) {
            return;
        }
        fireDisconnect();
        fireCloseUploadDataProvider();
        this.mCallbackAsync.onCanceled(this.mUrlResponseInfo);
    }

    public static long parseContentLengthString(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public Runnable errorSetting(final JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        return new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    checkedRunnable.run();
                } catch (Throwable th) {
                    JavaUrlRequest.this.enterCronetErrorState(th);
                }
            }
        };
    }

    public Runnable uploadErrorSetting(final JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        return new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    checkedRunnable.run();
                } catch (Throwable th) {
                    JavaUrlRequest.this.enterUploadErrorState(th);
                }
            }
        };
    }

    public Runnable userErrorSetting(final JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        return new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    checkedRunnable.run();
                } catch (Throwable th) {
                    JavaUrlRequest.this.enterUserErrorState(th);
                }
            }
        };
    }

    public void enterCronetErrorState(Throwable th) {
        enterErrorState(new CronetExceptionImpl("System error", th));
    }

    public void enterUploadErrorState(Throwable th) {
        enterErrorState(new CallbackExceptionImpl("Exception received from UploadDataProvider", th));
    }

    public void enterUserErrorState(Throwable th) {
        enterErrorState(new CallbackExceptionImpl("Exception received from UrlRequest.Callback", th));
    }

    public void fireRedirectReceived(final String str) {
        transitionStates(1, 2, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                javaUrlRequest.mPendingRedirectUrl = URI.create(javaUrlRequest.mCurrentUrl).resolve(str).toString();
                JavaUrlRequest javaUrlRequest2 = JavaUrlRequest.this;
                javaUrlRequest2.mUrlChain.add(javaUrlRequest2.mPendingRedirectUrl);
                JavaUrlRequest.this.transitionStates(2, 3, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.6.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        JavaUrlRequest javaUrlRequest3 = JavaUrlRequest.this;
                        javaUrlRequest3.mCallbackAsync.onRedirectReceived(javaUrlRequest3.mUrlResponseInfo, javaUrlRequest3.mPendingRedirectUrl);
                    }
                });
            }
        });
    }

    /* loaded from: classes48.dex */
    public static final class SerializingExecutor implements Executor {
        public boolean mRunning;
        public final Executor mUnderlyingExecutor;
        public final Runnable mRunTasks = new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.SerializingExecutor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                boolean z2;
                synchronized (SerializingExecutor.this.mTaskQueue) {
                    SerializingExecutor serializingExecutor = SerializingExecutor.this;
                    if (serializingExecutor.mRunning) {
                        return;
                    }
                    Runnable runnablePollFirst = serializingExecutor.mTaskQueue.pollFirst();
                    SerializingExecutor serializingExecutor2 = SerializingExecutor.this;
                    if (runnablePollFirst != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    serializingExecutor2.mRunning = z;
                    while (runnablePollFirst != null) {
                        try {
                            runnablePollFirst.run();
                            synchronized (SerializingExecutor.this.mTaskQueue) {
                                runnablePollFirst = SerializingExecutor.this.mTaskQueue.pollFirst();
                                SerializingExecutor serializingExecutor3 = SerializingExecutor.this;
                                if (runnablePollFirst != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                serializingExecutor3.mRunning = z2;
                            }
                        } catch (Throwable th) {
                            synchronized (SerializingExecutor.this.mTaskQueue) {
                                SerializingExecutor.this.mRunning = false;
                                try {
                                    SerializingExecutor.this.mUnderlyingExecutor.execute(SerializingExecutor.this.mRunTasks);
                                } catch (RejectedExecutionException unused) {
                                }
                                throw th;
                            }
                        }
                    }
                }
            }
        };
        public final ArrayDeque<Runnable> mTaskQueue = new ArrayDeque<>();

        public SerializingExecutor(Executor executor) {
            this.mUnderlyingExecutor = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            synchronized (this.mTaskQueue) {
                this.mTaskQueue.addLast(runnable);
                try {
                    this.mUnderlyingExecutor.execute(this.mRunTasks);
                } catch (RejectedExecutionException unused) {
                    this.mTaskQueue.removeLast();
                }
            }
        }
    }

    public void enterErrorState(CronetException cronetException) {
        if (setTerminalState(6)) {
            fireDisconnect();
            fireCloseUploadDataProvider();
            this.mCallbackAsync.onFailed(this.mUrlResponseInfo, cronetException);
        }
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void read(final ByteBuffer byteBuffer) {
        Preconditions.checkDirect(byteBuffer);
        Preconditions.checkHasRemaining(byteBuffer);
        transitionStates(4, 5, new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                javaUrlRequest.mExecutor.execute(javaUrlRequest.errorSetting(new JavaUrlRequestUtils.CheckedRunnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.11.1
                    @Override // com.ttnet.org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
                    public void run() throws IOException {
                        int i;
                        AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                        ReadableByteChannel readableByteChannel = JavaUrlRequest.this.mResponseChannel;
                        if (readableByteChannel == null) {
                            i = -1;
                        } else {
                            i = readableByteChannel.read(byteBuffer);
                        }
                        AnonymousClass11 anonymousClass112 = AnonymousClass11.this;
                        JavaUrlRequest.this.processReadResult(i, byteBuffer);
                    }
                }));
            }
        });
    }

    public static long estimateHeadersSizeInBytes(Map<String, String> map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                length += r0.length();
            }
            if (entry.getValue() != null) {
                length += r0.length();
            }
        }
        return length;
    }

    private boolean setTerminalState(int i) {
        int i2;
        do {
            i2 = this.mState.get();
            if (i2 != 0) {
                if (i2 == 6 || i2 == 7 || i2 == 8) {
                    return false;
                }
            } else {
                throw new IllegalStateException("Can't enter error state before start");
            }
        } while (!this.mState.compareAndSet(i2, i));
        return true;
    }

    public static long estimateHeadersSizeInBytesList(Map<String, List<String>> map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                length += r0.length();
            }
            if (entry.getValue() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    if (it.next() != null) {
                        length += r0.length();
                    }
                }
            }
        }
        return length;
    }

    private boolean isValidHeaderName(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ',' && cCharAt != '/' && cCharAt != '{' && cCharAt != '}') {
                switch (cCharAt) {
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                    case '(':
                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                        break;
                    default:
                        switch (cCharAt) {
                            case ':':
                            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                            case '<':
                            case '=':
                            case BaseNotice.CREATOR /* 62 */:
                            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                            case '@':
                                break;
                            default:
                                switch (cCharAt) {
                                    case '[':
                                    case '\\':
                                    case ']':
                                        break;
                                    default:
                                        if (Character.isISOControl(cCharAt) || Character.isWhitespace(cCharAt)) {
                                            break;
                                        }
                                        break;
                                }
                        }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.ttnet.org.chromium.net.UrlRequest
    public void getStatus(UrlRequest.StatusListener statusListener) {
        int i = this.mState.get();
        int i2 = this.mAdditionalStatusDetails;
        switch (i) {
            case 0:
            case 6:
            case 7:
            case 8:
                i2 = -1;
                break;
            case 1:
                break;
            case 2:
            case 3:
            case 4:
                i2 = 0;
                break;
            case 5:
                i2 = 14;
                break;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Switch is exhaustive: ");
                sb.append(i);
                throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        this.mCallbackAsync.sendStatus(new VersionSafeCallbacks.UrlRequestStatusListener(statusListener), i2);
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setHttpMethod(String str) {
        checkNotStarted();
        if (str != null) {
            if (!"OPTIONS".equalsIgnoreCase(str) && !"GET".equalsIgnoreCase(str) && !"HEAD".equalsIgnoreCase(str) && !"POST".equalsIgnoreCase(str) && !"PUT".equalsIgnoreCase(str) && !"DELETE".equalsIgnoreCase(str) && !"TRACE".equalsIgnoreCase(str) && !"PATCH".equalsIgnoreCase(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid http method ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            this.mInitialMethod = str;
            return;
        }
        throw new NullPointerException("Method is required.");
    }

    public void processReadResult(int i, ByteBuffer byteBuffer) {
        if (i != -1) {
            this.mCallbackAsync.onReadCompleted(this.mUrlResponseInfo, byteBuffer);
            return;
        }
        ReadableByteChannel readableByteChannel = this.mResponseChannel;
        if (readableByteChannel != null) {
            readableByteChannel.close();
        }
        if (!this.mState.compareAndSet(5, 7)) {
            return;
        }
        fireDisconnect();
        this.mCallbackAsync.onSucceeded(this.mUrlResponseInfo);
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor) {
        if (uploadDataProvider != null) {
            if (this.mRequestHeaders.containsKey("Content-Type")) {
                checkNotStarted();
                if (this.mInitialMethod == null) {
                    this.mInitialMethod = "POST";
                }
                this.mUploadDataProvider = new VersionSafeCallbacks.UploadDataProviderWrapper(uploadDataProvider);
                if (this.mAllowDirectExecutor) {
                    this.mUploadExecutor = executor;
                    return;
                } else {
                    this.mUploadExecutor = new JavaUrlRequestUtils.DirectPreventingExecutor(executor);
                    return;
                }
            }
            throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
        }
        throw new NullPointerException("Invalid UploadDataProvider.");
    }

    @Override // com.ttnet.org.chromium.net.impl.UrlRequestBase
    public void addHeader(String str, String str2) {
        checkNotStarted();
        if (isValidHeaderName(str) && !str2.contains("\r\n")) {
            if (this.mRequestHeaders.containsKey(str)) {
                this.mRequestHeaders.remove(str);
            }
            this.mRequestHeaders.put(str, str2);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid header ");
            sb.append(str);
            sb.append("=");
            sb.append(str2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public void transitionStates(int i, int i2, Runnable runnable) {
        if (!this.mState.compareAndSet(i, i2)) {
            int i3 = this.mState.get();
            if (i3 != 8 && i3 != 6) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid state transition - expected ");
                sb.append(i);
                sb.append(" but was ");
                sb.append(i3);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            return;
        }
        runnable.run();
    }

    public JavaUrlRequest(JavaCronetEngine javaCronetEngine, UrlRequest.Callback callback, final Executor executor, Executor executor2, String str, String str2, boolean z, boolean z2, int i, final boolean z3, final int i2) {
        final int threadStatsTag = i;
        if (str != null) {
            if (callback != null) {
                if (executor != null) {
                    if (executor2 != null) {
                        this.mAllowDirectExecutor = z;
                        this.mCallbackAsync = new AsyncUrlRequestCallback(callback, executor2);
                        threadStatsTag = z2 ? threadStatsTag : TrafficStats.getThreadStatsTag();
                        this.mExecutor = new SerializingExecutor(new Executor() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.1
                            @Override // java.util.concurrent.Executor
                            public void execute(final Runnable runnable) {
                                executor.execute(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.JavaUrlRequest.1.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        int threadStatsTag2 = TrafficStats.getThreadStatsTag();
                                        TrafficStats.setThreadStatsTag(threadStatsTag);
                                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                        if (z3) {
                                            ThreadStatsUid.set(i2);
                                        }
                                        try {
                                            runnable.run();
                                        } finally {
                                            if (z3) {
                                                ThreadStatsUid.clear();
                                            }
                                            TrafficStats.setThreadStatsTag(threadStatsTag2);
                                        }
                                    }
                                });
                            }
                        });
                        this.mCronetEngineId = javaCronetEngine.getCronetEngineId();
                        this.mLogger = javaCronetEngine.getCronetLogger();
                        this.mCurrentUrl = str;
                        this.mUserAgent = str2;
                        return;
                    }
                    throw new NullPointerException("userExecutor is required");
                }
                throw new NullPointerException("Executor is required");
            }
            throw new NullPointerException("Listener is required");
        }
        throw new NullPointerException("URL is required");
    }
}
