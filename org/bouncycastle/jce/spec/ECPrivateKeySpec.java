package org.bouncycastle.jce.spec;

import java.math.BigInteger;

/* loaded from: classes41.dex */
public class ECPrivateKeySpec extends ECKeySpec {
    public BigInteger d;

    public ECPrivateKeySpec(BigInteger bigInteger, ECParameterSpec eCParameterSpec) {
        super(eCParameterSpec);
        this.d = bigInteger;
    }

    public BigInteger getD() {
        return this.d;
    }
}
