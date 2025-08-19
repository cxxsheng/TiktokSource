package com.huawei.secure.android.common.ssl.hostname;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.ssl.util.g;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;

/* loaded from: classes3.dex */
public class b {
    public static final Pattern a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
    public static final String[] b;

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        b = strArr;
        Arrays.sort(strArr);
    }

    public static boolean c(String str) {
        return a.matcher(str).matches();
    }

    public static int b(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '.') {
                i++;
            }
        }
        return i;
    }

    public static boolean a(String str) {
        int length = str.length();
        if (length < 7 || length > 9) {
            return true;
        }
        int i = length - 3;
        if (str.charAt(i) != '.') {
            return true;
        }
        if (Arrays.binarySearch(b, str.substring(2, i)) < 0) {
            return true;
        }
        return false;
    }

    public static String[] b(X509Certificate x509Certificate) throws CertificateParsingException {
        Collection<List<?>> subjectAlternativeNames;
        LinkedList linkedList = new LinkedList();
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (CertificateParsingException e) {
            g.a("", "Error parsing certificate.", e);
            subjectAlternativeNames = null;
        }
        if (subjectAlternativeNames != null) {
            for (List<?> list : subjectAlternativeNames) {
                if (((Integer) list.get(0)).intValue() == 2) {
                    linkedList.add(list.get(1));
                }
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        String[] strArr = new String[linkedList.size()];
        linkedList.toArray(strArr);
        return strArr;
    }

    public static String[] a(X509Certificate x509Certificate) {
        List<String> listB = new a(x509Certificate.getSubjectX500Principal()).b("cn");
        if (!listB.isEmpty()) {
            String[] strArr = new String[listB.size()];
            listB.toArray(strArr);
            return strArr;
        }
        return null;
    }

    public static final void a(String str, X509Certificate x509Certificate, boolean z) throws SSLException, CertificateParsingException {
        String[] strArrA = a(x509Certificate);
        String[] strArrB = b(x509Certificate);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cn is : ");
        sb.append(Arrays.toString(strArrA));
        g.a("", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("san is : ");
        sb2.append(Arrays.toString(strArrB));
        g.a("", StringBuilderCache.release(sb2));
        a(str, strArrA, strArrB, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x003b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.String r7, java.lang.String[] r8, java.lang.String[] r9, boolean r10) throws javax.net.ssl.SSLException {
        /*
            java.util.LinkedList r5 = new java.util.LinkedList
            r5.<init>()
            r1 = 0
            if (r8 == 0) goto L12
            int r0 = r8.length
            if (r0 <= 0) goto L12
            r0 = r8[r1]
            if (r0 == 0) goto L12
            r5.add(r0)
        L12:
            if (r9 == 0) goto L22
            int r2 = r9.length
            r1 = 0
        L16:
            if (r1 >= r2) goto L22
            r0 = r9[r1]
            if (r0 == 0) goto L1f
            r5.add(r0)
        L1f:
            int r1 = r1 + 1
            goto L16
        L22:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Lc0
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            r3.<init>()
            java.lang.String r1 = r7.trim()
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r4 = r1.toLowerCase(r0)
            java.util.Iterator r6 = r5.iterator()
        L3b:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r5 = r1.toLowerCase(r0)
            java.lang.String r0 = " <"
            r3.append(r0)
            r3.append(r5)
            r0 = 62
            r3.append(r0)
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L65
            java.lang.String r0 = " OR"
            r3.append(r0)
        L65:
            java.lang.String r0 = "*."
            boolean r0 = r5.startsWith(r0)
            r2 = 1
            if (r0 == 0) goto L9b
            r1 = 46
            r0 = 2
            int r1 = r5.indexOf(r1, r0)
            r0 = -1
            if (r1 == r0) goto L9b
            boolean r0 = a(r5)
            if (r0 == 0) goto L9b
            boolean r0 = c(r7)
            if (r0 != 0) goto L9b
            java.lang.String r0 = r5.substring(r2)
            boolean r0 = r4.endsWith(r0)
            if (r0 == 0) goto L9f
            if (r10 == 0) goto L9a
            int r1 = b(r4)
            int r0 = b(r5)
            if (r1 != r0) goto L3b
        L9a:
            return
        L9b:
            boolean r0 = r4.equals(r5)
        L9f:
            if (r0 == 0) goto L3b
            return
        La2:
            javax.net.ssl.SSLException r2 = new javax.net.ssl.SSLException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hostname in certificate didn't match: <"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = "> !="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        Lc0:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Certificate for <"
            r1.<init>(r0)
            r1.append(r7)
            java.lang.String r0 = "> doesn't contain CN or DNS subjectAlt"
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            javax.net.ssl.SSLException r0 = new javax.net.ssl.SSLException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.ssl.hostname.b.a(java.lang.String, java.lang.String[], java.lang.String[], boolean):void");
    }
}
