package com.bytedance.bpea.basics;

/* loaded from: classes21.dex */
public final class CertProviderManagerKt {
    public static final Cert findCert(String str) {
        Cert certFindCert = CertProviderManager.INSTANCE.findCert(str);
        if (certFindCert == null) {
            return new DefaultCert(str, null);
        }
        return certFindCert;
    }

    public static final Cert findCert(String str, String str2) {
        Cert certFindCert = CertProviderManager.INSTANCE.findCert(str, str2);
        if (certFindCert == null) {
            return new DefaultCert(str, str2);
        }
        return certFindCert;
    }
}
