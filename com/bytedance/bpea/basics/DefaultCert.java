package com.bytedance.bpea.basics;

import X.C1250450iXI;

/* loaded from: classes21.dex */
public final class DefaultCert extends BaseCert {
    public static final C1250450iXI Companion = new Object() { // from class: X.0iXI
    };
    public final String auth;
    public final String token;

    @Override // com.bytedance.bpea.basics.BaseCert, com.bytedance.bpea.basics.Cert
    public String authKey() {
        return this.auth;
    }

    public final String getAuth() {
        return this.auth;
    }

    public final String getToken() {
        return this.token;
    }

    public DefaultCert(String str, String str2) {
        super(str, "DefaultCert");
        this.token = str;
        this.auth = str2;
    }
}
