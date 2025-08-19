package com.huawei.secure.android.common.ssl.util;

import android.net.http.SslCertificate;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.ByteArrayInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public class b {
    public static X509Certificate a(String str) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(str.getBytes()));
        } catch (CertificateException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generateX509FromStr: CertificateException");
            sb.append(e.getMessage());
            g.b("b", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static X509Certificate a(SslCertificate sslCertificate) {
        byte[] byteArray = SslCertificate.saveState(sslCertificate).getByteArray("x509-certificate");
        if (byteArray == null) {
            return null;
        }
        try {
            return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(byteArray));
        } catch (CertificateException e) {
            g.a("b", BgAudioManagerClient.API_CALLBACK_EXCEPTION, e);
            return null;
        }
    }

    public static boolean a(X509Certificate x509Certificate) {
        if (x509Certificate == null || x509Certificate.getBasicConstraints() == -1) {
            return false;
        }
        return x509Certificate.getKeyUsage()[5];
    }

    public static boolean a(X509Certificate[] x509CertificateArr) {
        for (int i = 0; i < x509CertificateArr.length - 1; i++) {
            if (!a(x509CertificateArr[i])) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(X509Certificate[] x509CertificateArr) throws CertificateNotYetValidException, CertificateExpiredException {
        Date date = new Date();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            try {
                x509Certificate.checkValidity(date);
            } catch (CertificateExpiredException e) {
                e = e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verifyCertificateDate: exception : ");
                sb.append(e.getMessage());
                g.b("b", StringBuilderCache.release(sb));
                return false;
            } catch (CertificateNotYetValidException e2) {
                e = e2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("verifyCertificateDate: exception : ");
                sb2.append(e.getMessage());
                g.b("b", StringBuilderCache.release(sb2));
                return false;
            } catch (Exception e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("verifyCertificateDate : exception : ");
                sb3.append(e3.getMessage());
                g.b("b", StringBuilderCache.release(sb3));
                return false;
            }
        }
        return true;
    }

    public static boolean a(X509Certificate[] x509CertificateArr, X509CRL x509crl) {
        ArrayList arrayList = new ArrayList();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            arrayList.add(x509Certificate.getSerialNumber());
        }
        if (x509crl != null) {
            try {
                Set<? extends X509CRLEntry> revokedCertificates = x509crl.getRevokedCertificates();
                if (revokedCertificates != null && !revokedCertificates.isEmpty()) {
                    Iterator<? extends X509CRLEntry> it = revokedCertificates.iterator();
                    while (it.hasNext()) {
                        if (arrayList.contains(it.next().getSerialNumber())) {
                            g.b("b", "verify: certificate revoked");
                            return false;
                        }
                    }
                    return true;
                }
                return true;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verify: revoked verify exception : ");
                sb.append(e.getMessage());
                g.b("b", StringBuilderCache.release(sb));
                return false;
            }
        }
        return true;
    }

    public static boolean a(X509Certificate x509Certificate, X509Certificate x509Certificate2) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        try {
            x509Certificate2.verify(x509Certificate.getPublicKey());
            if (b(new X509Certificate[]{x509Certificate, x509Certificate2})) {
                return true;
            }
            g.b("b", "verify: date not right");
            return false;
        } catch (InvalidKeyException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verify: publickey InvalidKeyException ");
            sb.append(e.getMessage());
            g.b("b", StringBuilderCache.release(sb));
            return false;
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("verify: publickey NoSuchAlgorithmException ");
            sb2.append(e2.getMessage());
            g.b("b", StringBuilderCache.release(sb2));
            return false;
        } catch (NoSuchProviderException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("verify: publickey NoSuchProviderException ");
            sb3.append(e3.getMessage());
            g.b("b", StringBuilderCache.release(sb3));
            return false;
        } catch (SignatureException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("verify: publickey SignatureException ");
            sb4.append(e4.getMessage());
            g.b("b", StringBuilderCache.release(sb4));
            return false;
        } catch (CertificateException e5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("verify: publickey CertificateException ");
            sb5.append(e5.getMessage());
            g.b("b", StringBuilderCache.release(sb5));
            return false;
        } catch (Exception e6) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("verify: Exception ");
            sb6.append(e6.getMessage());
            g.b("b", StringBuilderCache.release(sb6));
            return false;
        }
    }

    public static boolean a(X509Certificate x509Certificate, X509Certificate[] x509CertificateArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        Principal principal = null;
        int i = 0;
        while (i < x509CertificateArr.length) {
            X509Certificate x509Certificate2 = x509CertificateArr[i];
            Principal issuerDN = x509Certificate2.getIssuerDN();
            Principal subjectDN = x509Certificate2.getSubjectDN();
            if (principal != null) {
                if (issuerDN.equals(principal)) {
                    x509CertificateArr[i].verify(x509CertificateArr[i - 1].getPublicKey());
                } else {
                    g.b("b", "verify: principalIssuer not match");
                    return false;
                }
            }
            i++;
            principal = subjectDN;
        }
        if (!a(x509Certificate, x509CertificateArr[0]) || !b(x509CertificateArr) || !a(x509Certificate) || !a(x509CertificateArr)) {
            return false;
        }
        return true;
    }

    public static boolean a(X509Certificate x509Certificate, String str) {
        if (!str.equals(x509Certificate.getSubjectDN().getName())) {
            g.b("b", "verify: subject name is error");
            return false;
        }
        return true;
    }

    public static boolean a(X509Certificate x509Certificate, X509Certificate[] x509CertificateArr, X509CRL x509crl, String str) {
        if (a(x509Certificate, x509CertificateArr) || a(x509CertificateArr, x509crl) || !a(x509CertificateArr[x509CertificateArr.length - 1], str) || !b(x509CertificateArr)) {
            return false;
        }
        return true;
    }
}
