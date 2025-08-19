package org.bouncycastle.jce.spec;

import java.security.spec.KeySpec;

/* loaded from: classes41.dex */
public class ElGamalKeySpec implements KeySpec {
    public ElGamalParameterSpec spec;

    public ElGamalKeySpec(ElGamalParameterSpec elGamalParameterSpec) {
        this.spec = elGamalParameterSpec;
    }

    public ElGamalParameterSpec getParams() {
        return this.spec;
    }
}
