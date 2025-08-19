package com.ss.videoarch.strategy.network;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class LSSDKConfig {
    public static String TAG = "VeLSSettingsManager";
    public final String mApiHost;
    public final List<Pair<String, String>> mCommonParams;
    public final ThreadPoolExecutor mCustomThreadPool;
    public final IHttpExecutor mHttpExecutor;

    public static class Builder {
        public String mApiHost;
        public List<Pair<String, String>> mCommonParams = new ArrayList();
        public ThreadPoolExecutor mCustomThreadPool;
        public IHttpExecutor mHttpExecutor;

        public LSSDKConfig build() {
            return new LSSDKConfig(this);
        }

        public Builder setApiHost(String str) {
            this.mApiHost = str;
            return this;
        }

        public Builder setCommonParams(List<Pair<String, String>> list) {
            this.mCommonParams = list;
            return this;
        }

        public Builder setCustomThreadPool(ThreadPoolExecutor threadPoolExecutor) {
            this.mCustomThreadPool = threadPoolExecutor;
            return this;
        }

        public Builder setHttpExecutor(IHttpExecutor iHttpExecutor) {
            this.mHttpExecutor = iHttpExecutor;
            return this;
        }
    }

    public LSSDKConfig(Builder builder) {
        this.mApiHost = builder.mApiHost;
        IHttpExecutor iHttpExecutor = builder.mHttpExecutor;
        if (iHttpExecutor == null) {
            this.mHttpExecutor = new DefaultHttpExecutor();
        } else {
            this.mHttpExecutor = iHttpExecutor;
        }
        this.mCommonParams = builder.mCommonParams;
        this.mCustomThreadPool = builder.mCustomThreadPool;
    }

    public static class DefaultHttpExecutor implements IHttpExecutor {
        public int SEND_REQUEST_TIMEOUT = 5;

        @Override // com.ss.videoarch.strategy.network.IHttpExecutor
        public String executeGet(String str) throws ProtocolException {
            HttpURLConnection httpURLConnection = getHttpURLConnection("GET", str);
            if (httpURLConnection == null) {
                return null;
            }
            try {
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                        return "{}";
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.n.LSSDKConfig$DefaultHttpExecutor", "exeg", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return null;
            } finally {
                httpURLConnection.disconnect();
            }
        }

        private HttpURLConnection getHttpURLConnection(String str, String str2) throws ProtocolException {
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2 = null;
            try {
                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str2));
            } catch (Exception e) {
                e = e;
            }
            try {
                httpURLConnection.setRequestMethod(str);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(this.SEND_REQUEST_TIMEOUT * 1000);
                httpURLConnection.setReadTimeout(this.SEND_REQUEST_TIMEOUT * 1000);
                httpURLConnection.setDoInput(true);
                return httpURLConnection;
            } catch (Exception e2) {
                e = e2;
                httpURLConnection2 = httpURLConnection;
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.n.LSSDKConfig$DefaultHttpExecutor", "getHttpURLConnection", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return httpURLConnection2;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.ss.videoarch.strategy.network.IHttpExecutor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String executePost(java.lang.String r12, byte[] r13, java.lang.String r14, java.lang.String r15) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.String r5 = "java/io/IOException"
                java.lang.String r4 = "1"
                java.lang.String r3 = "exepo"
                java.lang.String r2 = "c.s.vid8.str.n.LSSDKConfig$DefaultHttpExecutor"
                java.lang.String r0 = "POST"
                java.net.HttpURLConnection r10 = r11.getHttpURLConnection(r0, r12)
                r9 = 0
                if (r10 != 0) goto L12
                return r9
            L12:
                java.io.OutputStream r8 = r10.getOutputStream()     // Catch: java.lang.Exception -> L72 java.lang.Throwable -> L9d
                r8.write(r13)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(r10)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                r0 = 200(0xc8, float:2.8E-43)
                if (r1 != r0) goto L60
                java.io.InputStream r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(r10)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6f
                java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
                java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
                r0.<init>(r6)     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
                r7.<init>(r0)     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
                r1.<init>()     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
            L34:
                java.lang.String r0 = r7.readLine()     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
                if (r0 == 0) goto L3e
                r1.append(r0)     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
                goto L34
            L3e:
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L5e java.lang.Throwable -> L9b
                r8.close()     // Catch: java.io.IOException -> L46
                goto L4d
            L46:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            L4d:
                if (r6 == 0) goto L5a
                r6.close()     // Catch: java.io.IOException -> L53
                goto L5a
            L53:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            L5a:
                r10.disconnect()
                return r1
            L5e:
                r1 = move-exception
                goto L75
            L60:
                r8.close()     // Catch: java.io.IOException -> L64
                goto L97
            L64:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                goto L97
            L6c:
                r1 = move-exception
                r6 = r9
                goto La0
            L6f:
                r1 = move-exception
                r6 = r9
                goto L75
            L72:
                r1 = move-exception
                r6 = r9
                r8 = r9
            L75:
                java.lang.String r0 = "java/lang/Exception"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L9b
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L9b
                if (r8 == 0) goto L8a
                r8.close()     // Catch: java.io.IOException -> L83
                goto L8a
            L83:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            L8a:
                if (r6 == 0) goto L97
                r6.close()     // Catch: java.io.IOException -> L90
                goto L97
            L90:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            L97:
                r10.disconnect()
                return r9
            L9b:
                r1 = move-exception
                goto La0
            L9d:
                r1 = move-exception
                r8 = r9
                r6 = r8
            La0:
                if (r8 == 0) goto Lad
                r8.close()     // Catch: java.io.IOException -> La6
                goto Lad
            La6:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            Lad:
                if (r6 == 0) goto Lba
                r6.close()     // Catch: java.io.IOException -> Lb3
                goto Lba
            Lb3:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            Lba:
                r10.disconnect()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.network.LSSDKConfig.DefaultHttpExecutor.executePost(java.lang.String, byte[], java.lang.String, java.lang.String):java.lang.String");
        }
    }
}
