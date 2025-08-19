package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* loaded from: classes41.dex */
public class ECPrivateKeyParameters extends ECKeyParameters {
    public final BigInteger d;

    public ECPrivateKeyParameters(BigInteger bigInteger, ECDomainParameters eCDomainParameters) {
        super(true, eCDomainParameters);
        eCDomainParameters.validatePrivateScalar(bigInteger);
        this.d = bigInteger;
    }

    public BigInteger getD() {
        return this.d;
    }
}
