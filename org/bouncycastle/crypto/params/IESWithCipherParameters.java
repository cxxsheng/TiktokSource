package org.bouncycastle.crypto.params;

/* loaded from: classes41.dex */
public class IESWithCipherParameters extends IESParameters {
    public int cipherKeySize;

    public IESWithCipherParameters(byte[] bArr, byte[] bArr2, int i, int i2) {
        super(bArr, bArr2, i);
        this.cipherKeySize = i2;
    }

    public int getCipherKeySize() {
        return this.cipherKeySize;
    }
}
