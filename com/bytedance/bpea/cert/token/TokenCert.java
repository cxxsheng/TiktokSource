package com.bytedance.bpea.cert.token;

import com.bytedance.bpea.basics.BaseCert;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class TokenCert extends BaseCert {
    public static final Companion Companion = new Companion();
    public String authKey;
    public final String token;

    private Object[] getObjects() {
        return new Object[]{this.token};
    }

    @JvmStatic
    public static final TokenCert with(String str) {
        return Companion.with(str);
    }

    public final TokenCert copy(String str) {
        return new TokenCert(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TokenCert) {
            return CheckNpe.checkEqual(((TokenCert) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.bytedance.bpea.basics.BaseCert
    public String toString() {
        return CheckNpe.toStringFormat("TokenCert:%s", getObjects());
    }

    @Override // com.bytedance.bpea.basics.BaseCert, com.bytedance.bpea.basics.Cert
    public String authKey() {
        return this.authKey;
    }

    public final String getToken() {
        return this.token;
    }

    public final TokenCert auth(String str) {
        this.authKey = str;
        return this;
    }

    /* loaded from: classes18.dex */
    public static final class Companion {
        @JvmStatic
        public final TokenCert with(String str) {
            return new TokenCert(str);
        }
    }

    public TokenCert(String str) {
        super(str, "TokenCert");
        this.token = str;
    }
}
