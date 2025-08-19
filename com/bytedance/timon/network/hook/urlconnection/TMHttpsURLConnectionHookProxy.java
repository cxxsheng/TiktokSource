package com.bytedance.timon.network.hook.urlconnection;

import X.C1242550iKY;
import X.C1242600iKd;
import X.C1242820iKz;
import X.C1243050iLM;
import X.C1249990iWY;
import X.C1250030iWc;
import X.InterfaceC1255900ig5;
import com.GlobalProxyLancet;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timonbase.v2.kit.Stage;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class TMHttpsURLConnectionHookProxy extends HttpsURLConnection {
    public boolean LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final InterfaceC1255900ig5 LJ;
    public final HttpsURLConnection LJFF;

    public final URLConnectionRequestHookImpl LIZIZ() {
        return (URLConnectionRequestHookImpl) this.LIZIZ.getValue();
    }

    public final C1250030iWc LIZJ() {
        return (C1250030iWc) this.LIZJ.getValue();
    }

    @Override // java.net.URLConnection
    public final boolean getAllowUserInteraction() {
        return this.LJFF.getAllowUserInteraction();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final String getCipherSuite() {
        return this.LJFF.getCipherSuite();
    }

    @Override // java.net.URLConnection
    public final int getConnectTimeout() {
        return this.LJFF.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public final boolean getDefaultUseCaches() {
        return this.LJFF.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public final boolean getDoInput() {
        return this.LJFF.getDoInput();
    }

    @Override // java.net.URLConnection
    public final boolean getDoOutput() {
        return this.LJFF.getDoOutput();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final HostnameVerifier getHostnameVerifier() {
        return this.LJFF.getHostnameVerifier();
    }

    @Override // java.net.URLConnection
    public final long getIfModifiedSince() {
        return this.LJFF.getIfModifiedSince();
    }

    @Override // java.net.HttpURLConnection
    public final boolean getInstanceFollowRedirects() {
        return this.LJFF.getInstanceFollowRedirects();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Certificate[] getLocalCertificates() {
        return this.LJFF.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Principal getLocalPrincipal() {
        return this.LJFF.getLocalPrincipal();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Principal getPeerPrincipal() {
        return this.LJFF.getPeerPrincipal();
    }

    @Override // java.net.URLConnection
    public final int getReadTimeout() {
        return this.LJFF.getReadTimeout();
    }

    @Override // java.net.HttpURLConnection
    public final String getRequestMethod() {
        return this.LJFF.getRequestMethod();
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getRequestProperties() {
        return this.LJFF.getRequestProperties();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final SSLSocketFactory getSSLSocketFactory() {
        return this.LJFF.getSSLSocketFactory();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final Certificate[] getServerCertificates() {
        return this.LJFF.getServerCertificates();
    }

    @Override // java.net.URLConnection
    public final boolean getUseCaches() {
        return this.LJFF.getUseCaches();
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return this.LJFF.usingProxy();
    }

    @Override // java.net.URLConnection
    public final void connect() throws IOException {
        LIZ();
        this.LJFF.connect();
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() throws IOException {
        LIZ();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(this.LJFF);
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getHeaderFields() throws IOException {
        LIZ();
        Map<String, List<String>> headerFields = this.LJFF.getHeaderFields();
        Intrinsics.checkExpressionValueIsNotNull(headerFields, "originConnection.headerFields");
        return headerFields;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final Permission getPermission() throws IOException {
        Permission permission = this.LJFF.getPermission();
        Intrinsics.checkExpressionValueIsNotNull(permission, "originConnection.permission");
        return permission;
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() throws IOException {
        LIZ();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(this.LJFF);
    }

    @Override // java.net.HttpURLConnection
    public final String getResponseMessage() throws IOException {
        LIZ();
        return this.LJFF.getResponseMessage();
    }

    @Override // java.net.URLConnection
    public final URL getURL() {
        URL url = this.LJFF.getURL();
        Intrinsics.checkExpressionValueIsNotNull(url, "originConnection.url");
        return url;
    }

    @Override // java.net.URLConnection
    public final String toString() {
        String string = this.LJFF.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "originConnection.toString()");
        return string;
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() throws IOException {
        this.LJFF.disconnect();
        URLConnectionRequestHookImpl uRLConnectionRequestHookImplLIZIZ = LIZIZ();
        TMProxyOutputStream tMProxyOutputStream = uRLConnectionRequestHookImplLIZIZ.LIZLLL;
        if (tMProxyOutputStream != null) {
            tMProxyOutputStream.close();
        }
        uRLConnectionRequestHookImplLIZIZ.LIZLLL = null;
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() throws IOException {
        LIZ();
        OutputStream outputStream = this.LJFF.getOutputStream();
        URLConnectionRequestHookImpl uRLConnectionRequestHookImplLIZIZ = LIZIZ();
        Intrinsics.checkExpressionValueIsNotNull(outputStream, "outputStream");
        TMProxyOutputStream tMProxyOutputStream = uRLConnectionRequestHookImplLIZIZ.LIZLLL;
        if (tMProxyOutputStream == null) {
            TMProxyOutputStream tMProxyOutputStream2 = new TMProxyOutputStream(outputStream);
            uRLConnectionRequestHookImplLIZIZ.LIZLLL = tMProxyOutputStream2;
            return tMProxyOutputStream2;
        }
        return tMProxyOutputStream;
    }

    public final void LIZ() throws IOException {
        if (!this.LIZ) {
            this.LIZ = true;
            if (C1242820iKz.LIZIZ) {
                C1243050iLM c1243050iLM = new C1243050iLM(LIZIZ(), null);
                C1242600iKd c1242600iKd = C1242600iKd.LIZIZ;
                C1242550iKY c1242550iKYLIZIZ = c1242600iKd.LIZIZ(c1243050iLM);
                c1242600iKd.LIZ(Stage.NETWORK_BL_REQUEST, c1242550iKYLIZIZ);
                c1242600iKd.LIZJ(c1242550iKYLIZIZ);
                C1249990iWY c1249990iWY = (C1249990iWY) c1243050iLM.LJIIIZ;
                if (c1249990iWY.LIZJ) {
                    c1249990iWY.LJII(LIZIZ());
                }
            } else {
                this.LJ.LIZ(LIZIZ());
            }
            LIZIZ().LJI();
        }
        if (LIZIZ().LJIIL) {
            if (!C1242820iKz.LIZIZ) {
                this.LJ.LIZJ((AbsNetworkHookApi) this.LIZLLL.getValue());
            }
            throw new IOException("Timon network module drop this request.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f A[PHI: r2
      0x006f: PHI (r2v2 java.io.InputStream) = (r2v0 java.io.InputStream), (r2v3 java.io.InputStream) binds: [B:23:0x0099, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.net.URLConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.InputStream getInputStream() throws java.io.IOException {
        /*
            r6 = this;
            r6.LIZ()
            javax.net.ssl.HttpsURLConnection r0 = r6.LJFF
            java.io.InputStream r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(r0)
            kotlin.Lazy r0 = r6.LIZLLL
            java.lang.Object r1 = r0.getValue()
            X.0iLL r1 = (X.C1243040iLL) r1
            r0 = 1
            r1.LIZ = r0
            boolean r5 = X.C1242820iKz.LIZIZ
            if (r5 != 0) goto L21
            X.0ig5 r1 = r6.LJ
            com.bytedance.timon.network.hook.urlconnection.URLConnectionRequestHookImpl r0 = r6.LIZIZ()
            r1.LIZIZ(r0)
        L21:
            X.0iWc r0 = r6.LIZJ()
            r0.LIZJ = r2
            if (r5 == 0) goto L88
            X.0iLM r4 = new X.0iLM
            com.bytedance.timon.network.hook.urlconnection.URLConnectionRequestHookImpl r1 = r6.LIZIZ()
            X.0iWc r0 = r6.LIZJ()
            r4.<init>(r1, r0)
            X.0iKd r3 = X.C1242600iKd.LIZIZ
            X.0iKY r1 = r3.LIZIZ(r4)
            com.bytedance.timonbase.v2.kit.Stage r0 = com.bytedance.timonbase.v2.kit.Stage.NETWORK_BL_RESPONSE
            r3.LIZ(r0, r1)
            r3.LIZJ(r1)
            NetworkCallDataModifier extends X.0iKw<?, ?> r4 = r4.LJIIIZ
            X.0iWW r4 = (X.AbstractC1249970iWW) r4
            boolean r0 = r4.LIZJ
            if (r0 == 0) goto L85
            X.0iWc r3 = r6.LIZJ()
            X.0iWX r0 = r4.LIZIZ
            java.lang.Boolean r1 = r0.LJIIL
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L66
            X.0iWV<?> r0 = r4.LIZ
            if (r0 == 0) goto L86
            java.lang.String r0 = r0.LJFF()
        L64:
            r3.LIZIZ = r0
        L66:
            java.io.InputStream r0 = r3.LJI()
            if (r0 == 0) goto L85
        L6c:
            r2 = r0
            if (r5 != 0) goto L85
        L6f:
            X.0ig5 r1 = r6.LJ
            X.0iWc r0 = r6.LIZJ()
            r1.LIZIZ(r0)
            X.0ig5 r1 = r6.LJ
            kotlin.Lazy r0 = r6.LIZLLL
            java.lang.Object r0 = r0.getValue()
            com.bytedance.timon.network.hook.api.AbsNetworkHookApi r0 = (com.bytedance.timon.network.hook.api.AbsNetworkHookApi) r0
            r1.LIZJ(r0)
        L85:
            return r2
        L86:
            r0 = 0
            goto L64
        L88:
            X.0ig5 r1 = r6.LJ
            X.0iWc r0 = r6.LIZJ()
            r1.LIZ(r0)
            X.0iWc r0 = r6.LIZJ()
            java.io.InputStream r0 = r0.LJI()
            if (r0 == 0) goto L6f
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.hook.urlconnection.TMHttpsURLConnectionHookProxy.getInputStream():java.io.InputStream");
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        return this.LJFF.getRequestProperty(str);
    }

    @Override // java.net.URLConnection
    public final void setAllowUserInteraction(boolean z) {
        this.LJFF.setAllowUserInteraction(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setChunkedStreamingMode(int i) {
        this.LJFF.setChunkedStreamingMode(i);
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int i) {
        this.LJFF.setConnectTimeout(i);
    }

    @Override // java.net.URLConnection
    public final void setDefaultUseCaches(boolean z) {
        this.LJFF.setDefaultUseCaches(z);
    }

    @Override // java.net.URLConnection
    public final void setDoInput(boolean z) {
        this.LJFF.setDoInput(z);
    }

    @Override // java.net.URLConnection
    public final void setDoOutput(boolean z) {
        this.LJFF.setDoOutput(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(long j) {
        this.LJFF.setFixedLengthStreamingMode(j);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.LJFF.setHostnameVerifier(hostnameVerifier);
    }

    @Override // java.net.URLConnection
    public final void setIfModifiedSince(long j) {
        this.LJFF.setIfModifiedSince(j);
    }

    @Override // java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z) {
        this.LJFF.setInstanceFollowRedirects(z);
    }

    @Override // java.net.URLConnection
    public final void setReadTimeout(int i) {
        this.LJFF.setReadTimeout(i);
    }

    @Override // java.net.HttpURLConnection
    public final void setRequestMethod(String str) throws ProtocolException {
        this.LJFF.setRequestMethod(str);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public final void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.LJFF.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // java.net.URLConnection
    public final void setUseCaches(boolean z) {
        this.LJFF.setUseCaches(z);
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) throws IOException {
        LIZ();
        return this.LJFF.getHeaderField(str);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) throws IOException {
        LIZ();
        String headerFieldKey = this.LJFF.getHeaderFieldKey(i);
        Intrinsics.checkExpressionValueIsNotNull(headerFieldKey, "originConnection.getHeaderFieldKey(n)");
        return headerFieldKey;
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(int i) {
        this.LJFF.setFixedLengthStreamingMode(i);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) throws IOException {
        LIZ();
        return this.LJFF.getHeaderField(i);
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) throws JSONException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(this.LJFF, str, str2);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) throws JSONException {
        if (str != null) {
            HttpsURLConnection httpsURLConnection = this.LJFF;
            Locale locale = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpsURLConnection, lowerCase, str2);
        }
    }

    public TMHttpsURLConnectionHookProxy(InterfaceC1255900ig5 interfaceC1255900ig5, HttpsURLConnection httpsURLConnection) {
        super(httpsURLConnection.getURL());
        this.LJ = interfaceC1255900ig5;
        this.LJFF = httpsURLConnection;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 108));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 109));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 110));
    }
}
