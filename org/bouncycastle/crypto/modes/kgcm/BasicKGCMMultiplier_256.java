package org.bouncycastle.crypto.modes.kgcm;

/* loaded from: classes41.dex */
public class BasicKGCMMultiplier_256 implements KGCMMultiplier {
    public final long[] H = new long[4];

    @Override // org.bouncycastle.crypto.modes.kgcm.KGCMMultiplier
    public void init(long[] jArr) {
        KGCMUtil_256.copy(jArr, this.H);
    }

    @Override // org.bouncycastle.crypto.modes.kgcm.KGCMMultiplier
    public void multiplyH(long[] jArr) {
        KGCMUtil_256.multiply(jArr, this.H, jArr);
    }
}
