package com.huawei.secure.android.common.ssl.hostname;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.ssl.util.g;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* loaded from: classes3.dex */
public class BrowserCompatHostnameVerifier implements HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) throws CertificateParsingException {
        try {
            X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verify: certificate is : ");
            sb.append(x509Certificate.getSubjectDN().getName());
            g.a("", StringBuilderCache.release(sb));
            b.a(str, x509Certificate, false);
            return true;
        } catch (SSLException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SSLException : ");
            sb2.append(e.getMessage());
            g.b("", StringBuilderCache.release(sb2));
            return false;
        }
    }
}
