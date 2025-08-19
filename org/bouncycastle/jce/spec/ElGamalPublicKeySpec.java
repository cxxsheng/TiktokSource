package org.bouncycastle.jce.spec;

import java.math.BigInteger;

/* loaded from: classes41.dex */
public class ElGamalPublicKeySpec extends ElGamalKeySpec {
    public BigInteger y;

    public ElGamalPublicKeySpec(BigInteger bigInteger, ElGamalParameterSpec elGamalParameterSpec) {
        super(elGamalParameterSpec);
        this.y = bigInteger;
    }

    public BigInteger getY() {
        return this.y;
    }
}
