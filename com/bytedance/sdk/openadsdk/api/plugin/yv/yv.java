package com.bytedance.sdk.openadsdk.api.plugin.yv;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* loaded from: classes3.dex */
public final class yv implements HostnameVerifier {
    public static final yv yv = new yv();
    public static final Pattern fo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static boolean yv(String str) {
        return fo.matcher(str).matches();
    }

    private boolean fo(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        List<String> listYv = yv(x509Certificate, 7);
        int size = listYv.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(listYv.get(i))) {
                return true;
            }
        }
        return false;
    }

    private boolean yv(String str, X509Certificate x509Certificate) {
        if (yv(str)) {
            return fo(str, x509Certificate);
        }
        return z(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return yv(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.yv.yv", MicroConstants.Key.VERSION, "javax/net/ssl/SSLException", ProfileManager.VERSION);
            return false;
        }
    }

    private boolean z(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        String strYv;
        String lowerCase = str.toLowerCase(Locale.US);
        List<String> listYv = yv(x509Certificate, 2);
        int size = listYv.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            if (yv(lowerCase, listYv.get(i))) {
                return true;
            }
            i++;
            z = true;
        }
        if (z || (strYv = new fo(x509Certificate.getSubjectX500Principal()).yv("cn")) == null) {
            return false;
        }
        return yv(lowerCase, strYv);
    }

    public static List<String> yv(X509Certificate x509Certificate, int i) throws CertificateParsingException {
        Integer num;
        Object obj;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (obj = list.get(1)) != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.yv.yv", "yv", "java/security/cert/CertificateParsingException", ProfileManager.VERSION);
            return Collections.emptyList();
        }
    }

    private boolean yv(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('.');
                str = StringBuilderCache.release(sb);
            }
            if (!str2.endsWith(".")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append('.');
                str2 = StringBuilderCache.release(sb2);
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String strSubstring = lowerCase.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            if (length > 0 && str.lastIndexOf(46, length - 1) != -1) {
                return false;
            }
            return true;
        }
        return false;
    }
}
