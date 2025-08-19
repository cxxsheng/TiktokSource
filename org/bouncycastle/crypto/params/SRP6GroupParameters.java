package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* loaded from: classes41.dex */
public class SRP6GroupParameters {
    public BigInteger N;
    public BigInteger g;

    public SRP6GroupParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this.N = bigInteger;
        this.g = bigInteger2;
    }

    public BigInteger getG() {
        return this.g;
    }

    public BigInteger getN() {
        return this.N;
    }
}
