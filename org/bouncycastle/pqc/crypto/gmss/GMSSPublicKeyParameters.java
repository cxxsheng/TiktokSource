package org.bouncycastle.pqc.crypto.gmss;

/* loaded from: classes41.dex */
public class GMSSPublicKeyParameters extends GMSSKeyParameters {
    public byte[] gmssPublicKey;

    public GMSSPublicKeyParameters(byte[] bArr, GMSSParameters gMSSParameters) {
        super(false, gMSSParameters);
        this.gmssPublicKey = bArr;
    }

    public byte[] getPublicKey() {
        return this.gmssPublicKey;
    }
}
