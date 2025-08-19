package com.ss.android.ugc.aweme.net.interceptor;

import com.GlobalProxyLancet;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class FeedRetryInterceptorTTNet implements Interceptor {
    public static final Pattern a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*/aweme/v\\d/feed.*");

    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r11) throws java.lang.Exception {
        /*
            r10 = this;
            com.bytedance.retrofit2.client.Request r0 = r11.request()     // Catch: java.lang.Exception -> L9
            com.bytedance.retrofit2.SsResponse r0 = r11.proceed(r0)     // Catch: java.lang.Exception -> L9
            return r0
        L9:
            r3 = move-exception
            java.lang.String r9 = "c.s.a.u.aw.ne.int2.fee153"
            java.lang.String r8 = "int"
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r6 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r9, r8, r7, r6)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 != 0) goto Lb4
            com.bytedance.retrofit2.client.Request r1 = r11.request()
            com.bytedance.ttnet.http.RequestContext r0 = new com.bytedance.ttnet.http.RequestContext
            r0.<init>()
            com.bytedance.retrofit2.client.Request$Builder r4 = r1.newBuilder()
            r4.setExtraInfo(r0)
            java.lang.String r5 = r1.getUrl()
            r2 = 0
            java.util.regex.Pattern r0 = com.ss.android.ugc.aweme.net.interceptor.FeedRetryInterceptorTTNet.a     // Catch: java.lang.Exception -> Lac
            java.util.regex.Matcher r0 = r0.matcher(r5)     // Catch: java.lang.Exception -> Lac
            boolean r0 = r0.matches()     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto Lb3
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto La3
            java.lang.String r0 = "https"
            boolean r0 = r5.startsWith(r0)
            r1 = r0 ^ 1
            boolean r0 = r3 instanceof javax.net.ssl.SSLException
            if (r0 != 0) goto L51
            boolean r0 = r3 instanceof java.security.GeneralSecurityException
            if (r0 != 0) goto L51
            r2 = 1
        L51:
            com.ss.android.common.util.NetworkUtils.filterUrl(r5)
            r3 = r5
            if (r1 == 0) goto L99
            if (r2 == 0) goto L9f
            java.lang.String r2 = "both"
        L5b:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L70
            X.0nU4 r1 = new X.0nU4
            r1.<init>(r3)
            java.lang.String r0 = "retry_reason"
            r1.LIZLLL(r0, r2)
            java.lang.String r3 = r1.LJ()
        L70:
            r4.url(r3)
            com.ss.android.common.util.NetworkUtils.filterUrl(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L8d
            X.0nU4 r2 = new X.0nU4
            r2.<init>(r5)
            java.lang.String r1 = "retry_type"
            java.lang.String r0 = "first_retry"
            r2.LIZLLL(r1, r0)
            java.lang.String r5 = r2.LJ()
        L8d:
            r4.url(r5)
            com.bytedance.retrofit2.client.Request r0 = r4.build()
            com.bytedance.retrofit2.SsResponse r0 = r11.proceed(r0)
            return r0
        L99:
            if (r2 == 0) goto L9f
            java.lang.String r2 = "protocol"
            goto L5b
        L9f:
            java.lang.String r2 = "ssl"
            goto L5b
        La3:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "url is empty!"
            r1.<init>(r0)
            throw r1
        Lac:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r9, r8, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lb3:
            throw r3
        Lb4:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.net.interceptor.FeedRetryInterceptorTTNet.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }
}
