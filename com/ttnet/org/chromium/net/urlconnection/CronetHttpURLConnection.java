package com.ttnet.org.chromium.net.urlconnection;

import android.net.TrafficStats;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.Logger;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.CronetException;
import com.ttnet.org.chromium.net.ExperimentalUrlRequest;
import com.ttnet.org.chromium.net.NetworkException;
import com.ttnet.org.chromium.net.RequestFinishedInfo;
import com.ttnet.org.chromium.net.UrlRequest;
import com.ttnet.org.chromium.net.UrlResponseInfo;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* loaded from: classes49.dex */
public class CronetHttpURLConnection extends HttpURLConnection {
    public static final String TAG = "CronetHttpURLConnection";
    public String mAuthCertPassword;
    public String mAuthCertUsername;
    public CookieHandler mCookieHandler;
    public final CronetEngine mCronetEngine;
    public volatile boolean mDisconnected;
    public IOException mException;
    public boolean mHasResponseHeadersOrCompleted;
    public CronetInputStream mInputStream;
    public int mInputStreamBufferSize;
    public final MessageLoop mMessageLoop;
    public boolean mOnRedirectCalled;
    public CronetOutputStream mOutputStream;
    public int mOutputStreamBufferSize;
    public UrlRequest mRequest;
    public int mRequestCookieSource;
    public RequestFinishedInfo.Listener mRequestFinishedListener;
    public int mRequestFlag;
    public final List<Pair<String, String>> mRequestHeaders;
    public int mRequestPriority;
    public int mRequestTimeout;
    public int mRequestTypeFlags;
    public List<Map.Entry<String, String>> mResponseHeadersList;
    public Map<String, List<String>> mResponseHeadersMap;
    public UrlResponseInfo mResponseInfo;
    public int mSocketConnectTimeout;
    public int mSocketReadTimeout;
    public int mSocketWriteTimeout;
    public long mThrottleNetSpeed;
    public int mTrafficStatsTag;
    public boolean mTrafficStatsTagSet;
    public int mTrafficStatsUid;
    public boolean mTrafficStatsUidSet;

    private List getAllHeadersAsList() {
        return com_ttnet_org_chromium_net_urlconnection_CronetHttpURLConnection_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_getAllHeadersAsList(this);
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return false;
    }

    public int getInputStreamBufferSize() {
        return this.mInputStreamBufferSize;
    }

    private boolean isChunkedUpload() {
        if (((HttpURLConnection) this).chunkLength > 0) {
            return true;
        }
        return false;
    }

    @Override // java.net.URLConnection
    public void connect() throws JSONException, IOException {
        getOutputStream();
        startRequest();
    }

    public String getFinalUrl() {
        return this.mRequest.getFinalUrl();
    }

    public void onUploadTimeout() {
        UrlRequest urlRequest = this.mRequest;
        if (urlRequest != null) {
            urlRequest.appTimeout();
        }
    }

    private long getStreamingModeContentLength() {
        long j = ((HttpURLConnection) this).fixedContentLength;
        long j2 = ((HttpURLConnection) this).fixedContentLengthLong;
        if (j2 != -1) {
            return j2;
        }
        return j;
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        UrlRequest urlRequest;
        if (((HttpURLConnection) this).connected && (urlRequest = this.mRequest) != null) {
            urlRequest.cancel();
            this.mDisconnected = true;
        }
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() throws JSONException {
        try {
            getResponse();
            return getAllHeaders();
        } catch (IOException unused) {
            return Collections.emptyMap();
        }
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws JSONException, IOException {
        getResponse();
        return this.mResponseInfo.getHttpStatusCode();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws JSONException, IOException {
        getResponse();
        return this.mResponseInfo.getHttpStatusText();
    }

    private void checkHasResponseHeaders() throws IOException {
        if (this.mHasResponseHeadersOrCompleted) {
            IOException iOException = this.mException;
            if (iOException == null) {
                if (this.mResponseInfo != null) {
                    return;
                } else {
                    throw new NullPointerException("Response info is null when there is no exception.");
                }
            }
            throw iOException;
        }
        throw new IllegalStateException("No response.");
    }

    private boolean checkTrafficStatsTag() {
        if (this.mTrafficStatsTagSet) {
            return true;
        }
        int threadStatsTag = TrafficStats.getThreadStatsTag();
        if (threadStatsTag != -1) {
            this.mTrafficStatsTag = threadStatsTag;
            this.mTrafficStatsTagSet = true;
        }
        return this.mTrafficStatsTagSet;
    }

    private boolean checkTrafficStatsUid() {
        if (this.mTrafficStatsUidSet) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        int threadStatsUid = TrafficStats.getThreadStatsUid();
        if (threadStatsUid != -1) {
            this.mTrafficStatsUid = threadStatsUid;
            this.mTrafficStatsUidSet = true;
        }
        return this.mTrafficStatsUidSet;
    }

    private boolean isAllowCredentials() {
        String requestProperty = getRequestProperty("x-ttnet-bypass-cookie");
        if (!TextUtils.isEmpty(requestProperty) && "0".equals(requestProperty)) {
            return false;
        }
        return true;
    }

    public int getCronetInternalErrorCode() {
        IOException iOException = this.mException;
        if (iOException instanceof NetworkException) {
            return ((NetworkException) iOException).getCronetInternalErrorCode();
        }
        if (iOException instanceof TTRequestCanceledException) {
            return ((TTRequestCanceledException) iOException).getCronetInternalErrorCode();
        }
        return 0;
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() throws JSONException {
        try {
            getResponse();
            if (this.mResponseInfo.getHttpStatusCode() < 400) {
                return null;
            }
            return this.mInputStream;
        } catch (IOException unused) {
            return null;
        }
    }

    public List<Map.Entry<String, String>> com_ttnet_org_chromium_net_urlconnection_CronetHttpURLConnection__getAllHeadersAsList$___twin___() {
        List<Map.Entry<String, String>> list = this.mResponseHeadersList;
        if (list != null) {
            return list;
        }
        this.mResponseHeadersList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = this.mResponseInfo.getAllHeadersAsList().iterator();
        while (it.hasNext()) {
            this.mResponseHeadersList.add(new AbstractMap.SimpleImmutableEntry(it.next()));
        }
        List<Map.Entry<String, String>> listUnmodifiableList = Collections.unmodifiableList(this.mResponseHeadersList);
        this.mResponseHeadersList = listUnmodifiableList;
        return listUnmodifiableList;
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws JSONException, IOException {
        getResponse();
        if (!((HttpURLConnection) this).instanceFollowRedirects && this.mOnRedirectCalled) {
            throw new IOException("Cannot read response body of a redirect.");
        }
        if (this.mResponseInfo.getHttpStatusCode() < 400) {
            return this.mInputStream;
        }
        throw new FileNotFoundException(((HttpURLConnection) this).url.toString());
    }

    private void getResponse() throws JSONException, IOException {
        CronetOutputStream cronetOutputStream = this.mOutputStream;
        if (cronetOutputStream != null) {
            cronetOutputStream.checkReceivedEnoughContent();
            if (isChunkedUpload()) {
                this.mOutputStream.close();
            }
        }
        if (!this.mHasResponseHeadersOrCompleted) {
            startRequest();
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getResponse loop url = ");
                sb.append(getURL().toString());
                Logger.d("CronetHttpURLConnection", StringBuilderCache.release(sb));
            }
            executeMessageLoop(getConnectTimeout() + getReadTimeout());
            this.mHasResponseHeadersOrCompleted = true;
        }
        checkHasResponseHeaders();
    }

    public Map<String, List<String>> getAllHeaders() {
        Map<String, List<String>> map = this.mResponseHeadersMap;
        if (map != null) {
            return map;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (Map.Entry entry : getAllHeadersAsList()) {
            ArrayList arrayList = new ArrayList();
            if (treeMap.containsKey(entry.getKey())) {
                arrayList.addAll((Collection) treeMap.get(entry.getKey()));
            }
            arrayList.add(entry.getValue());
            treeMap.put(entry.getKey(), Collections.unmodifiableList(arrayList));
        }
        Map<String, List<String>> mapUnmodifiableMap = Collections.unmodifiableMap(treeMap);
        this.mResponseHeadersMap = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        if (!((HttpURLConnection) this).connected) {
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for (Pair<String, String> pair : this.mRequestHeaders) {
                if (!treeMap.containsKey(pair.first)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(pair.second);
                    treeMap.put(pair.first, Collections.unmodifiableList(arrayList));
                } else {
                    throw new IllegalStateException("Should not have multiple values.");
                }
            }
            return Collections.unmodifiableMap(treeMap);
        }
        throw new IllegalStateException("Cannot access request headers after connection is set.");
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws JSONException, IOException {
        if (this.mOutputStream == null && ((HttpURLConnection) this).doOutput) {
            if (!((HttpURLConnection) this).connected) {
                if (isChunkedUpload()) {
                    this.mOutputStream = new CronetChunkedOutputStream(this, ((HttpURLConnection) this).chunkLength, this.mMessageLoop);
                    startRequest();
                } else {
                    long streamingModeContentLength = getStreamingModeContentLength();
                    if (streamingModeContentLength != -1) {
                        CronetFixedModeOutputStream cronetFixedModeOutputStream = new CronetFixedModeOutputStream(this, streamingModeContentLength, this.mOutputStreamBufferSize, this.mMessageLoop);
                        this.mOutputStream = cronetFixedModeOutputStream;
                        if (streamingModeContentLength == 0) {
                            setFixedLengthStreamingMode((int) cronetFixedModeOutputStream.getUploadDataProvider().getLength());
                            if (getRequestProperty("Content-Length") == null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(this, "Content-Length", Long.toString(this.mOutputStream.getUploadDataProvider().getLength()));
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(this, "Content-Length", Long.toString(this.mOutputStream.getUploadDataProvider().getLength()));
                            }
                        }
                        startRequest();
                    } else {
                        Log.d(TAG, "Outputstream is being buffered in memory.", new Object[0]);
                        String requestProperty = getRequestProperty("Content-Length");
                        if (requestProperty == null) {
                            this.mOutputStream = new CronetBufferedOutputStream(this);
                        } else {
                            this.mOutputStream = new CronetBufferedOutputStream(this, Long.parseLong(requestProperty));
                        }
                    }
                }
            } else {
                throw new ProtocolException("Cannot write to OutputStream after receiving response.");
            }
        }
        return this.mOutputStream;
    }

    private void startRequest() throws JSONException, IOException {
        String str;
        if (((HttpURLConnection) this).connected) {
            return;
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start request url = ");
            sb.append(getURL().toString());
            Logger.d("CronetHttpURLConnection", StringBuilderCache.release(sb));
        }
        ExperimentalUrlRequest.Builder builder = (ExperimentalUrlRequest.Builder) this.mCronetEngine.newUrlRequestBuilder(getURL().toString(), new CronetUrlRequestCallback(), this.mMessageLoop);
        if (((HttpURLConnection) this).doOutput) {
            if (((HttpURLConnection) this).method.equals("GET")) {
                ((HttpURLConnection) this).method = "POST";
            }
            CronetOutputStream cronetOutputStream = this.mOutputStream;
            if (cronetOutputStream != null) {
                builder.setUploadDataProvider(cronetOutputStream.getUploadDataProvider(), (Executor) this.mMessageLoop);
                if (getRequestProperty("Content-Length") == null && !isChunkedUpload()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(this, "Content-Length", Long.toString(this.mOutputStream.getUploadDataProvider().getLength()));
                }
                this.mOutputStream.setConnected();
            } else if (getRequestProperty("Content-Length") == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(this, "Content-Length", "0");
            }
            if (getRequestProperty("Content-Type") == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(this, "Content-Type", "application/x-www-form-urlencoded");
            }
        }
        long jNanoTime = System.nanoTime();
        Map<String, String> mapGetCookieMap = GetCookieMap(uri(getURL()));
        if (mapGetCookieMap != null && !mapGetCookieMap.isEmpty()) {
            for (Map.Entry<String, String> entry : mapGetCookieMap.entrySet()) {
                builder.addHeader(entry.getKey(), entry.getValue());
            }
        }
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000;
        for (Pair<String, String> pair : this.mRequestHeaders) {
            builder.addHeader((String) pair.first, (String) pair.second);
        }
        if (!getUseCaches()) {
            builder.disableCache();
        }
        builder.setHttpMethod(((HttpURLConnection) this).method);
        if (checkTrafficStatsTag()) {
            builder.setTrafficStatsTag(this.mTrafficStatsTag);
        }
        if (checkTrafficStatsUid()) {
            builder.setTrafficStatsUid(this.mTrafficStatsUid);
        }
        builder.setPriority(this.mRequestPriority);
        builder.setSocketConnectTimeout(this.mSocketConnectTimeout);
        builder.setSocketReadTimeout(this.mSocketReadTimeout);
        builder.setSocketWriteTimeout(this.mSocketWriteTimeout);
        builder.setRequestTimeout(this.mRequestTimeout);
        builder.setRequestFinishedListener(this.mRequestFinishedListener);
        ExperimentalUrlRequest experimentalUrlRequestBuild = builder.build();
        this.mRequest = experimentalUrlRequestBuild;
        int i = this.mRequestFlag;
        if (i != 0) {
            experimentalUrlRequestBuild.setRequestFlag(i);
        }
        int i2 = this.mRequestTypeFlags;
        if (i2 > 0) {
            this.mRequest.setRequestTypeFlags(i2);
        }
        String str2 = this.mAuthCertUsername;
        if (str2 != null && (str = this.mAuthCertPassword) != null) {
            this.mRequest.setAuthCredentials(str2, str);
        }
        this.mRequest.setAddCookieCostUs(jNanoTime2);
        this.mRequest.setRequestCookieSource(this.mRequestCookieSource);
        this.mRequest.start();
        long j = this.mThrottleNetSpeed;
        if (j > 0) {
            this.mRequest.setThrottleNetSpeed(j);
        }
        ((HttpURLConnection) this).connected = true;
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        super.setConnectTimeout(i);
    }

    public void setInputStreamBufferSize(int i) {
        this.mInputStreamBufferSize = i;
    }

    public void setOutputStreamBufferSize(int i) {
        this.mOutputStreamBufferSize = i;
    }

    public void setRequestFinishedListener(RequestFinishedInfo.Listener listener) {
        this.mRequestFinishedListener = listener;
    }

    public void setRequestFlag(int i) {
        this.mRequestFlag = i;
    }

    public void setRequestPriority(int i) {
        this.mRequestPriority = i;
    }

    public void setRequestTimeout(int i) {
        this.mRequestTimeout = i;
    }

    public void setSocketConnectTimeout(int i) {
        this.mSocketConnectTimeout = i;
    }

    public void setSocketReadTimeout(int i) {
        this.mSocketReadTimeout = i;
    }

    public void setSocketWriteTimeout(int i) {
        this.mSocketWriteTimeout = i;
    }

    public class CronetUrlRequestCallback extends UrlRequest.Callback {
        public CronetUrlRequestCallback() {
        }

        private void setResponseDataCompleted(IOException iOException) {
            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
            cronetHttpURLConnection.mException = iOException;
            CronetInputStream cronetInputStream = cronetHttpURLConnection.mInputStream;
            if (cronetInputStream != null) {
                cronetInputStream.setResponseDataCompleted(iOException);
            }
            CronetOutputStream cronetOutputStream = CronetHttpURLConnection.this.mOutputStream;
            if (cronetOutputStream != null) {
                cronetOutputStream.setRequestCompleted(iOException);
            }
            CronetHttpURLConnection cronetHttpURLConnection2 = CronetHttpURLConnection.this;
            cronetHttpURLConnection2.mHasResponseHeadersOrCompleted = true;
            cronetHttpURLConnection2.mMessageLoop.quit();
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
            setResponseDataCompleted(null);
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCanceled loop quit url = ");
                sb.append(CronetHttpURLConnection.this.getURL().toString());
                Logger.d("CronetHttpURLConnection", StringBuilderCache.release(sb));
            }
            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
            if (cronetHttpURLConnection.mException == null && !cronetHttpURLConnection.mOnRedirectCalled) {
                cronetHttpURLConnection.mException = new TTRequestCanceledException("request canceled, ErrorCode=11, InternalErrorCode=-999");
            }
            setResponseDataCompleted(CronetHttpURLConnection.this.mException);
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
            cronetHttpURLConnection.mResponseInfo = urlResponseInfo;
            cronetHttpURLConnection.mMessageLoop.quit();
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
            if (cronetException != null) {
                CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
                cronetHttpURLConnection.mException = cronetHttpURLConnection.tryConvertCronetException(cronetException);
                CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
                setResponseDataCompleted(cronetException);
                return;
            }
            throw new IllegalStateException("Exception cannot be null in onFailed.");
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) throws IOException {
            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
            cronetHttpURLConnection.mResponseInfo = urlResponseInfo;
            cronetHttpURLConnection.mHasResponseHeadersOrCompleted = true;
            if (urlResponseInfo != null) {
                long jNanoTime = System.nanoTime();
                CronetHttpURLConnection cronetHttpURLConnection2 = CronetHttpURLConnection.this;
                cronetHttpURLConnection2.saveResponseCookie(str, cronetHttpURLConnection2.getAllHeaders());
                long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000;
                if (urlRequest != null) {
                    urlRequest.setSaveCookieCostUs(jNanoTime2);
                }
            }
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResponseStarted loop quit url = ");
                sb.append(CronetHttpURLConnection.this.getURL().toString());
                Logger.d("CronetHttpURLConnection", StringBuilderCache.release(sb));
            }
            CronetHttpURLConnection.this.mMessageLoop.quit();
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str, String str2) throws IOException {
            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
            boolean z = true;
            cronetHttpURLConnection.mOnRedirectCalled = true;
            if (urlResponseInfo != null) {
                cronetHttpURLConnection.saveResponseCookie(str2, urlResponseInfo.getAllHeaders());
            }
            URL url = ((HttpURLConnection) CronetHttpURLConnection.this).url;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    url = new URL(str2);
                } catch (Throwable unused) {
                }
            }
            try {
                URL url2 = new URL(str);
                if (((HttpURLConnection) CronetHttpURLConnection.this).instanceFollowRedirects) {
                    ((HttpURLConnection) CronetHttpURLConnection.this).url = url2;
                }
                if (((HttpURLConnection) CronetHttpURLConnection.this).instanceFollowRedirects) {
                    if (CronetHttpURLConnection.this.mRequest != null) {
                        if (!"http".equals(url2.getProtocol()) || !"https".equals(url.getProtocol())) {
                            z = false;
                        }
                        if (!url2.getHost().equals(url.getHost()) || z) {
                            CronetHttpURLConnection.this.mRequest.RemoveRequestCookieHeader();
                            URL url3 = new URL(str);
                            CronetHttpURLConnection cronetHttpURLConnection2 = CronetHttpURLConnection.this;
                            Map<String, String> mapGetCookieMap = cronetHttpURLConnection2.GetCookieMap(cronetHttpURLConnection2.uri(url3));
                            if (mapGetCookieMap != null && !mapGetCookieMap.isEmpty()) {
                                for (Map.Entry<String, String> entry : mapGetCookieMap.entrySet()) {
                                    CronetHttpURLConnection.this.mRequest.AddRequestCookieHeader(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        CronetHttpURLConnection.this.mRequest.followRedirect();
                        return;
                    }
                    return;
                }
            } catch (MalformedURLException unused2) {
            }
            CronetHttpURLConnection cronetHttpURLConnection3 = CronetHttpURLConnection.this;
            cronetHttpURLConnection3.mResponseInfo = urlResponseInfo;
            UrlRequest urlRequest2 = cronetHttpURLConnection3.mRequest;
            if (urlRequest2 != null) {
                urlRequest2.cancel();
            }
        }
    }

    public void setRequestTypeFlags(int i) {
        this.mRequestTypeFlags = i | this.mRequestTypeFlags;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) throws JSONException {
        Map.Entry<String, String> headerFieldEntry = getHeaderFieldEntry(i);
        if (headerFieldEntry == null) {
            return null;
        }
        return headerFieldEntry.getValue();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) throws JSONException {
        Map.Entry<String, String> headerFieldEntry = getHeaderFieldEntry(i);
        if (headerFieldEntry == null) {
            return null;
        }
        return headerFieldEntry.getKey();
    }

    public void getMoreData(ByteBuffer byteBuffer) {
        UrlRequest urlRequest = this.mRequest;
        if (urlRequest == null) {
            return;
        }
        urlRequest.read(byteBuffer);
        executeMessageLoop(getReadTimeout());
    }

    public void setThrottleNetSpeed(long j) {
        this.mThrottleNetSpeed = j;
        UrlRequest urlRequest = this.mRequest;
        if (urlRequest != null) {
            urlRequest.setThrottleNetSpeed(j);
        }
    }

    private Map.Entry<String, String> getHeaderFieldEntry(int i) throws JSONException {
        try {
            getResponse();
            List allHeadersAsList = getAllHeadersAsList();
            if (i >= allHeadersAsList.size()) {
                return null;
            }
            return (Map.Entry) allHeadersAsList.get(i);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        int iFindRequestProperty = findRequestProperty(str);
        if (iFindRequestProperty >= 0) {
            return (String) this.mRequestHeaders.get(iFindRequestProperty).second;
        }
        return null;
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        if ("PATCH".equals(str)) {
            if (!((HttpURLConnection) this).connected) {
                ((HttpURLConnection) this).method = str;
                return;
            }
            throw new ProtocolException("Can't reset method: already connected");
        }
        super.setRequestMethod(str);
    }

    public void setTrafficStatsTag(int i) {
        if (!((HttpURLConnection) this).connected) {
            this.mTrafficStatsTagSet = true;
            this.mTrafficStatsTag = i;
            return;
        }
        throw new IllegalStateException("Cannot modify traffic stats tag after connection is made.");
    }

    public void setTrafficStatsUid(int i) {
        if (!((HttpURLConnection) this).connected) {
            this.mTrafficStatsUidSet = true;
            this.mTrafficStatsUid = i;
            return;
        }
        throw new IllegalStateException("Cannot modify traffic stats UID after connection is made.");
    }

    public static List com_ttnet_org_chromium_net_urlconnection_CronetHttpURLConnection_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_getAllHeadersAsList(CronetHttpURLConnection cronetHttpURLConnection) {
        List<Map.Entry<String, String>> list = cronetHttpURLConnection.mResponseHeadersList;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        UrlResponseInfo urlResponseInfo = cronetHttpURLConnection.mResponseInfo;
        if (urlResponseInfo == null) {
            return null;
        }
        Iterator<Map.Entry<String, String>> it = urlResponseInfo.getAllHeadersAsList().iterator();
        while (it.hasNext()) {
            arrayList.add(new AbstractMap.SimpleImmutableEntry(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private void executeMessageLoop(int i) throws InterruptedIOException {
        try {
            this.mMessageLoop.loop(i);
        } catch (SocketTimeoutException unused) {
            UrlRequest urlRequest = this.mRequest;
            if (urlRequest != null) {
                urlRequest.appTimeout();
                this.mMessageLoop.reset();
                this.mMessageLoop.loop(i / 2);
            }
        } catch (Exception e) {
            cancelWithException("Unexpected request usage, caught in CronetHttpURLConnection.", e);
            this.mMessageLoop.reset();
            this.mMessageLoop.loop(i / 2);
        }
    }

    private int findRequestProperty(String str) {
        for (int i = 0; i < this.mRequestHeaders.size(); i++) {
            if (((String) this.mRequestHeaders.get(i).first).equalsIgnoreCase(str)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) throws JSONException {
        try {
            getResponse();
            Map<String, List<String>> allHeaders = getAllHeaders();
            if (!allHeaders.containsKey(str)) {
                return null;
            }
            return allHeaders.get(str).get(r1.size() - 1);
        } catch (IOException unused) {
            return null;
        }
    }

    public URI uri(URL url) {
        if (url == null) {
            return null;
        }
        String string = url.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                try {
                    return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
                } catch (Exception unused) {
                    throw new RuntimeException(e);
                }
            } catch (Exception unused2) {
                return URI.create(string.substring(0, string.indexOf("?")));
            }
        }
    }

    public IOException tryConvertCronetException(CronetException cronetException) {
        if (!(cronetException instanceof NetworkException)) {
            return cronetException;
        }
        switch (((NetworkException) cronetException).getErrorCode()) {
            case 8:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reset by peer ");
                sb.append(cronetException.getMessage());
                break;
        }
        return cronetException;
    }

    public Map<String, String> GetCookieMap(URI uri) throws IOException {
        HashMap map = new HashMap();
        if ((this.mRequestTypeFlags & 2) <= 0 && isAllowCredentials()) {
            HashMap map2 = new HashMap();
            List<Pair<String, String>> list = this.mRequestHeaders;
            if (list != null) {
                for (Pair<String, String> pair : list) {
                    Object obj = pair.first;
                    Object obj2 = pair.second;
                    List linkedList = (List) map2.get(obj);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    linkedList.add(obj2);
                    map2.put(obj, linkedList);
                }
            }
            map2.put("x-tt-get-cookie-source", new LinkedList());
            Map<String, List<String>> map3 = null;
            try {
                if (this.mCookieHandler == null) {
                    this.mCookieHandler = CookieHandler.getDefault();
                }
                CookieHandler cookieHandler = this.mCookieHandler;
                if (cookieHandler != null) {
                    map3 = cookieHandler.get(uri, map2);
                }
            } catch (Exception e) {
                if (Logger.debug()) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Loading cookies failed for ");
                    sb.append(getURL().toString());
                    sb.append(" e = ");
                    sb.append(e.getMessage());
                    Logger.d(str, StringBuilderCache.release(sb));
                }
            }
            if (map3 != null && map3.size() > 0) {
                for (Map.Entry<String, List<String>> entry : map3.entrySet()) {
                    String key = entry.getKey();
                    int i = 0;
                    if ("x-tt-get-cookie-source".equals(key) && !entry.getValue().isEmpty()) {
                        try {
                            this.mRequestCookieSource = Integer.parseInt(entry.getValue().get(0));
                        } catch (Throwable unused) {
                            this.mRequestCookieSource = -1;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if ("X-SS-Cookie".equalsIgnoreCase(key) || "Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                        if (!entry.getValue().isEmpty()) {
                            for (String str2 : entry.getValue()) {
                                if (i > 0) {
                                    sb2.append("; ");
                                }
                                sb2.append(str2);
                                i++;
                            }
                            map.put(key, sb2.toString());
                        }
                    }
                }
            }
            return map;
        }
        if (Logger.debug()) {
            String str3 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Do not read cookie from TTNet, url:");
            sb3.append(uri);
            Logger.d(str3, StringBuilderCache.release(sb3));
        }
        return map;
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        setRequestPropertyInternal(str, str2, false);
    }

    public void cancelWithException(String str, Throwable th) {
        UrlRequest urlRequest = this.mRequest;
        if (urlRequest != null) {
            urlRequest.cancelWithException(str, th);
        }
    }

    public void setAuthCredentials(String str, String str2) {
        this.mAuthCertUsername = str;
        this.mAuthCertPassword = str2;
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        setRequestPropertyInternal(str, str2, true);
    }

    public void saveResponseCookie(String str, Map<String, List<String>> map) throws IOException {
        String string;
        if (!isAllowCredentials()) {
            if (Logger.debug()) {
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Do not write cookie from TTNet, url:");
                sb.append(str);
                Logger.d(str2, StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (Logger.debug()) {
            String str3 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Saving cookies for url: ");
            if (TextUtils.isEmpty(str)) {
                string = getURL().toString();
            } else {
                string = str;
            }
            sb2.append(string);
            Logger.d(str3, StringBuilderCache.release(sb2));
        }
        try {
            if (this.mCookieHandler == null) {
                this.mCookieHandler = CookieHandler.getDefault();
            }
            if (this.mCookieHandler != null) {
                if (TextUtils.isEmpty(str)) {
                    this.mCookieHandler.put(uri(getURL()), map);
                    return;
                }
                URI uri = uri(new URL(str));
                if ((this.mRequestTypeFlags & 1) == 1) {
                    TreeMap treeMap = new TreeMap(map);
                    treeMap.put("webview-origin-url", Collections.singletonList(getURL().getHost()));
                    this.mCookieHandler.put(uri, treeMap);
                    return;
                }
                this.mCookieHandler.put(uri, map);
            }
        } catch (Exception e) {
            if (Logger.debug()) {
                String str4 = TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Saving cookies failed for ");
                if (TextUtils.isEmpty(str)) {
                    str = getURL().toString();
                }
                sb3.append(str);
                sb3.append(" e = ");
                sb3.append(e.getMessage());
                Logger.d(str4, StringBuilderCache.release(sb3));
            }
        }
    }

    public CronetHttpURLConnection(URL url, CronetEngine cronetEngine, boolean z) {
        super(url);
        this.mCronetEngine = cronetEngine;
        this.mMessageLoop = new MessageLoop();
        if (z) {
            this.mInputStream = new CronetInputStreamWithTTBuffer(this);
        } else {
            this.mInputStream = new CronetInputStream(this);
        }
        this.mRequestHeaders = new ArrayList();
        this.mCookieHandler = CookieHandler.getDefault();
        this.mDisconnected = false;
        this.mRequestCookieSource = -1;
    }

    private final void setRequestPropertyInternal(String str, String str2, boolean z) {
        if (!((HttpURLConnection) this).connected) {
            int iFindRequestProperty = findRequestProperty(str);
            if (iFindRequestProperty >= 0) {
                if (z) {
                    this.mRequestHeaders.remove(iFindRequestProperty);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cannot add multiple headers of the same key, ");
                    sb.append(str);
                    sb.append(". crbug.com/432719.");
                    throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                }
            }
            this.mRequestHeaders.add(Pair.create(str, str2));
            return;
        }
        throw new IllegalStateException("Cannot modify request property after connection is made.");
    }
}
