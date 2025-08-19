package com.ss.ttvideoengine.net;

import X.InterfaceC457330Hpo;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionSpec;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TTHTTPNetwork extends TTVNetClient {
    public static OkHttpClient mClient;
    public Call mCall;
    public long mStartTime;
    public int mStatus;
    public static final MediaType JSON = MediaType.parse("application/json");
    public static boolean mIsRetryWhenFail = true;
    public static int mMaxRetryTimeOut = 10;
    public static boolean mTLSv1_2 = false;
    public static boolean mClientParamsChanged = false;

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void cancel() {
        Call call = this.mCall;
        if (call != null && !call.isCanceled()) {
            this.mCall.cancel();
        }
    }

    public TTHTTPNetwork() {
        if (mClient == null || mClientParamsChanged) {
            synchronized (TTHTTPNetwork.class) {
                setupClient();
            }
        }
    }

    private void setupClient() throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException {
        if (mClientParamsChanged) {
            mClient = null;
        }
        if (mClient == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            builder.connectTimeout(10L, timeUnit);
            builder.writeTimeout(10L, timeUnit);
            builder.readTimeout(10L, timeUnit);
            if (mTLSv1_2) {
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, null, null);
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    trustManagerFactory.init((KeyStore) null);
                    X509TrustManager x509TrustManager = (X509TrustManager) trustManagerFactory.getTrustManagers()[0];
                    ConnectionSpec connectionSpecBuild = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).build();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(connectionSpecBuild);
                    arrayList.add(ConnectionSpec.COMPATIBLE_TLS);
                    arrayList.add(ConnectionSpec.CLEARTEXT);
                    builder.connectionSpecs(arrayList);
                    final SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                    builder.sslSocketFactory(new SSLSocketFactory(socketFactory) { // from class: X.0HxC
                        public static final String[] LIZIZ = {"TLSv1", "TLSv1.1", "TLSv1.2", "TLSv1.3"};
                        public static final String[] LIZJ = {"TLSv1", "TLSv1.1", "TLSv1.2"};
                        public final SSLSocketFactory LIZ;

                        @Override // javax.net.ssl.SSLSocketFactory
                        public final String[] getDefaultCipherSuites() {
                            return this.LIZ.getDefaultCipherSuites();
                        }

                        @Override // javax.net.ssl.SSLSocketFactory
                        public final String[] getSupportedCipherSuites() {
                            return this.LIZ.getSupportedCipherSuites();
                        }

                        {
                            this.LIZ = socketFactory;
                        }

                        public static void LIZ(Socket socket) {
                            if (socket instanceof SSLSocket) {
                                if (Build.VERSION.SDK_INT >= 29) {
                                    ((SSLSocket) socket).setEnabledProtocols(LIZIZ);
                                } else {
                                    ((SSLSocket) socket).setEnabledProtocols(LIZJ);
                                }
                            }
                        }

                        @Override // javax.net.SocketFactory
                        public final Socket createSocket(String str, int i) throws IOException {
                            Socket socketCreateSocket = this.LIZ.createSocket(str, i);
                            LIZ(socketCreateSocket);
                            return socketCreateSocket;
                        }

                        @Override // javax.net.SocketFactory
                        public final Socket createSocket(InetAddress inetAddress, int i) throws IOException {
                            Socket socketCreateSocket = this.LIZ.createSocket(inetAddress, i);
                            LIZ(socketCreateSocket);
                            return socketCreateSocket;
                        }

                        @Override // javax.net.SocketFactory
                        public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
                            Socket socketCreateSocket = this.LIZ.createSocket(str, i, inetAddress, i2);
                            LIZ(socketCreateSocket);
                            return socketCreateSocket;
                        }

                        @Override // javax.net.SocketFactory
                        public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
                            Socket socketCreateSocket = this.LIZ.createSocket(inetAddress, i, inetAddress2, i2);
                            LIZ(socketCreateSocket);
                            return socketCreateSocket;
                        }

                        @Override // javax.net.ssl.SSLSocketFactory
                        public final Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
                            Socket socketCreateSocket = this.LIZ.createSocket(socket, str, i, z);
                            LIZ(socketCreateSocket);
                            return socketCreateSocket;
                        }
                    }, x509TrustManager);
                    TTVideoEngineLog.i("TTHTTPNetwork", "tls1.2 enabled");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ne.tth1", "set3cli", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.e("TTHTTPNetwork", "enable tls1.2 error");
                }
            }
            mClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
            mClientParamsChanged = false;
        }
    }

    public static void enableTLSv1_2(boolean z) {
        if (mTLSv1_2 != z) {
            mTLSv1_2 = z;
            mClientParamsChanged = true;
        }
    }

    public static void isRetryWhenFail(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isRetryWhenFail:");
            sb.append(i);
            TTVideoEngineLog.d("TTHTTPNetwork", StringBuilderCache.release(sb));
        }
        if (i >= 0) {
            boolean z = true;
            if (i <= 1) {
                if (i != 1) {
                    z = false;
                }
                mIsRetryWhenFail = z;
            }
        }
    }

    public static void setMaxRetryTimeOut(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMaxRetryTimeOut:");
            sb.append(i);
            TTVideoEngineLog.d("TTHTTPNetwork", StringBuilderCache.release(sb));
        }
        if (i >= 0 && i <= 60) {
            mMaxRetryTimeOut = i;
        } else {
            mMaxRetryTimeOut = 10;
        }
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, final TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        Call callNewCall = mClient.newCall(builder.build());
        this.mCall = callNewCall;
        callNewCall.enqueue(new Callback() { // from class: X.0IH0
            @Override // okhttp3.Callback
            public final void onFailure(Call call, IOException iOException) {
                this.LIZIZ.mStatus = 2;
                completionListener.onCompletion(null, new Error("", -9994, iOException.toString()));
            }

            @Override // okhttp3.Callback
            public final void onResponse(Call call, Response response) {
                int iCode;
                JSONObject jSONObject;
                try {
                    ResponseBody responseBodyBody = response.body();
                    try {
                        try {
                            jSONObject = new JSONObject(responseBodyBody.string());
                            iCode = -1;
                            e = null;
                            if (!response.isSuccessful()) {
                                e = new Exception("http fail");
                                iCode = response.code();
                            }
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.tt.ne.TTHTTPNetwork$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            TTVideoEngineLog.d(e);
                            iCode = -9979;
                            jSONObject = null;
                        }
                        if (responseBodyBody != null) {
                            try {
                                responseBodyBody.close();
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.tt.ne.TTHTTPNetwork$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (e == null) {
                            completionListener.onCompletion(jSONObject, null);
                        } else {
                            completionListener.onCompletion(jSONObject, new Error("", iCode, e.toString()));
                        }
                    } catch (Throwable th) {
                        if (responseBodyBody != null) {
                            try {
                                responseBodyBody.close();
                                throw th;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.tt.ne.TTHTTPNetwork$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        });
    }

    private void _startTask(Request request, final TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            int i = this.mStatus;
            if (i != 3 && i != 1) {
                this.mStatus = 1;
                Call callNewCall = mClient.newCall(request);
                this.mCall = callNewCall;
                callNewCall.enqueue(new Callback() { // from class: X.0IH1
                    @Override // okhttp3.Callback
                    public final void onFailure(Call call, IOException iOException) {
                        this.LIZIZ.mStatus = 2;
                        completionListener.onCompletion(null, new Error("", -9994, iOException.toString()));
                    }

                    /* JADX WARN: Removed duplicated region for block: B:21:0x0058 A[Catch: all -> 0x0088, TryCatch #3 {all -> 0x0088, blocks: (B:12:0x0017, B:13:0x0020, B:19:0x0052, B:21:0x0058, B:18:0x003d), top: B:45:0x0017 }] */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
                    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
                    /* JADX WARN: Removed duplicated region for block: B:50:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // okhttp3.Callback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onResponse(okhttp3.Call r12, okhttp3.Response r13) {
                        /*
                            r11 = this;
                            java.lang.Class<com.ss.ttvideoengine.net.TTHTTPNetwork> r3 = com.ss.ttvideoengine.net.TTHTTPNetwork.class
                            monitor-enter(r3)
                            com.ss.ttvideoengine.net.TTHTTPNetwork r2 = r11.LIZIZ     // Catch: java.lang.Throwable -> L9f
                            int r1 = r2.mStatus     // Catch: java.lang.Throwable -> L9f
                            r0 = 3
                            if (r1 != r0) goto Lc
                            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9f
                            return
                        Lc:
                            r0 = 2
                            r2.mStatus = r0     // Catch: java.lang.Throwable -> L9f
                            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9f
                            r7 = 0
                            okhttp3.ResponseBody r10 = r13.body()     // Catch: java.lang.Throwable -> L9d
                            r6 = -9994(0xffffffffffffd8f6, float:NaN)
                            java.lang.String r3 = r10.string()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L88
                            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L88
                            r5.<init>(r3)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L88
                            java.lang.String r2 = "TTHTTPNetwork"
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L88
                            java.lang.String r0 = "startTask onResponse body:"
                            r1.append(r0)     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L88
                            r1.append(r3)     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L88
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L88
                            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r2, r0)     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L88
                            r9 = -1
                            r8 = r7
                            goto L52
                        L39:
                            r4 = move-exception
                            goto L3d
                        L3b:
                            r4 = move-exception
                            r5 = r7
                        L3d:
                            java.lang.String r3 = "c.s.tt.ne.TTHTTPNetwork$2"
                            java.lang.String r2 = "ores1"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L88
                            java.lang.String r8 = r4.toString()     // Catch: java.lang.Throwable -> L88
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L88
                            r9 = -9994(0xffffffffffffd8f6, float:NaN)
                        L52:
                            boolean r0 = r13.isSuccessful()     // Catch: java.lang.Throwable -> L88
                            if (r0 != 0) goto L60
                            java.lang.String r8 = r13.message()     // Catch: java.lang.Throwable -> L88
                            int r9 = r13.code()     // Catch: java.lang.Throwable -> L88
                        L60:
                            if (r10 == 0) goto L73
                            r10.close()     // Catch: java.lang.Exception -> L66
                            goto L73
                        L66:
                            r4 = move-exception
                            java.lang.String r3 = "c.s.tt.ne.TTHTTPNetwork$2"
                            java.lang.String r2 = "ores1"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        L73:
                            if (r8 != 0) goto L7b
                            com.ss.ttvideoengine.net.TTVNetClient$CompletionListener r0 = r2
                            r0.onCompletion(r5, r7)
                            return
                        L7b:
                            com.ss.ttvideoengine.net.TTVNetClient$CompletionListener r2 = r2
                            com.ss.ttvideoengine.utils.Error r1 = new com.ss.ttvideoengine.utils.Error
                            java.lang.String r0 = ""
                            r1.<init>(r0, r6, r9, r8)
                            r2.onCompletion(r5, r1)
                            return
                        L88:
                            r0 = move-exception
                            if (r10 == 0) goto L9e
                            r10.close()     // Catch: java.lang.Exception -> L8f
                            throw r0
                        L8f:
                            r5 = move-exception
                            java.lang.String r4 = "c.s.tt.ne.TTHTTPNetwork$2"
                            java.lang.String r3 = "ores1"
                            java.lang.String r2 = "java/lang/Exception"
                            java.lang.String r1 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r2, r1)
                            throw r0
                        L9d:
                            r0 = move-exception
                        L9e:
                            throw r0
                        L9f:
                            r0 = move-exception
                            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9f
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0IH1.onResponse(okhttp3.Call, okhttp3.Response):void");
                    }
                });
                return;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_startTask status error, return. ");
                sb.append(this.mStatus);
                TTVideoEngineLog.i("TTHTTPNetwork", StringBuilderCache.release(sb));
            }
        }
    }

    private void _receivedError(Call call, IOException iOException, TTVNetClient.CompletionListener completionListener) throws InterruptedException {
        if (!mIsRetryWhenFail) {
            completionListener.onCompletion(null, new Error("", -9994, iOException.toString()));
            return;
        }
        Request request = call.request();
        if (SystemClock.elapsedRealtime() - this.mStartTime < (mMaxRetryTimeOut * 1000) - 500) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ne.tth1", "rec31", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            _startTask(request, completionListener);
            return;
        }
        completionListener.onCompletion(null, new Error("", -9994, iOException.toString()));
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    builder.header(entry.getKey(), entry.getValue());
                }
            }
        }
        _startTask(builder.build(), completionListener);
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    builder.addHeader(entry.getKey(), entry.getValue());
                }
            }
        }
        if (i == 1) {
            builder.post(RequestBody.create(JSON, String.valueOf(jSONObject)));
        }
        _startTask(builder.build(), completionListener);
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, final InterfaceC457330Hpo interfaceC457330Hpo) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    builder.addHeader(entry.getKey(), entry.getValue());
                }
            }
        }
        if (i == 1) {
            builder.post(RequestBody.create(JSON, String.valueOf(jSONObject)));
        }
        Call callNewCall = mClient.newCall(builder.build());
        this.mCall = callNewCall;
        callNewCall.enqueue(new Callback() { // from class: X.0IH2
            @Override // okhttp3.Callback
            public final void onFailure(Call call, IOException iOException) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startTask onFailure: ");
                    sb.append(iOException.toString());
                    TTVideoEngineLog.d("TTHTTPNetwork", StringBuilderCache.release(sb));
                }
                ((C0INV) interfaceC457330Hpo).LIZ(new Error("", -9994, iOException.toString()), null);
            }

            @Override // okhttp3.Callback
            public final void onResponse(Call call, Response response) {
                int iCode;
                String strMessage;
                try {
                    ResponseBody responseBodyBody = response.body();
                    try {
                        String strString = responseBodyBody.string();
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("startTask onResponse body:");
                            sb.append(strString);
                            TTVideoEngineLog.d("TTHTTPNetwork", StringBuilderCache.release(sb));
                        }
                        if (!response.isSuccessful()) {
                            strMessage = response.message();
                            iCode = response.code();
                        } else {
                            iCode = -1;
                            strMessage = null;
                        }
                        responseBodyBody.close();
                        if (strMessage == null) {
                            ((C0INV) interfaceC457330Hpo).LIZ(null, strString);
                            return;
                        }
                        if (iCode == -9979) {
                            ((C0INV) interfaceC457330Hpo).LIZ(new Error("", -9979, iCode, strMessage), null);
                        } else {
                            ((C0INV) interfaceC457330Hpo).LIZ(new Error("", -9994, iCode, strMessage), strString);
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        });
    }
}
