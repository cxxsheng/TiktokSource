package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* loaded from: classes41.dex */
public class DSAPrivateKeyParameters extends DSAKeyParameters {
    public BigInteger x;

    public DSAPrivateKeyParameters(BigInteger bigInteger, DSAParameters dSAParameters) {
        super(true, dSAParameters);
        this.x = bigInteger;
    }

    public BigInteger getX() {
        return this.x;
    }
}
