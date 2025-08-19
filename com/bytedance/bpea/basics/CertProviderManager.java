package com.bytedance.bpea.basics;

import X.InterfaceC1245440iPD;

/* loaded from: classes21.dex */
public final class CertProviderManager implements InterfaceC1245440iPD {
    public static final CertProviderManager INSTANCE = new CertProviderManager();
    public static InterfaceC1245440iPD certProvider;

    public final void setCertProvider(InterfaceC1245440iPD interfaceC1245440iPD) throws BPEAException {
        if (certProvider == null) {
            certProvider = interfaceC1245440iPD;
            return;
        }
        throw new BPEAException(-1, "certProvider is already exist");
    }

    @Override // X.InterfaceC1245440iPD
    public Cert findCert(String str) {
        InterfaceC1245440iPD interfaceC1245440iPD = certProvider;
        if (interfaceC1245440iPD != null) {
            return interfaceC1245440iPD.findCert(str);
        }
        return null;
    }

    @Override // X.InterfaceC1245440iPD
    public Cert findCert(String str, String str2) {
        InterfaceC1245440iPD interfaceC1245440iPD = certProvider;
        if (interfaceC1245440iPD != null) {
            return interfaceC1245440iPD.findCert(str, str2);
        }
        return null;
    }
}
