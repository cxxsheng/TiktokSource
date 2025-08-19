package org.bouncycastle.pqc.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;

/* loaded from: classes41.dex */
public class SPHINCS256KeyGenParameterSpec implements AlgorithmParameterSpec {
    public final String treeHash;

    public SPHINCS256KeyGenParameterSpec() {
        this("SHA512-256");
    }

    public SPHINCS256KeyGenParameterSpec(String str) {
        this.treeHash = str;
    }

    public String getTreeDigest() {
        return this.treeHash;
    }
}
