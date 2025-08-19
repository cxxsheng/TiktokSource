package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;

/* loaded from: classes41.dex */
public class PKCS7Padding implements BlockCipherPadding {
    @Override // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i) {
        byte length = (byte) (bArr.length - i);
        while (i < bArr.length) {
            bArr[i] = length;
            i++;
        }
        return length;
    }

    @Override // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return "PKCS7";
    }

    @Override // org.bouncycastle.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom) {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // org.bouncycastle.crypto.paddings.BlockCipherPadding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int padCount(byte[] r7) throws org.bouncycastle.crypto.InvalidCipherTextException {
        /*
            r6 = this;
            int r1 = r7.length
            r0 = 1
            int r1 = r1 - r0
            r0 = r7[r1]
            r5 = r0 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r5
            int r0 = r7.length
            if (r5 <= r0) goto L25
            r3 = 1
        Lc:
            r0 = 0
        Ld:
            r3 = r3 | r0
            r2 = 0
        Lf:
            int r0 = r7.length
            if (r2 >= r0) goto L2a
            int r0 = r7.length
            int r0 = r0 - r2
            if (r0 > r5) goto L23
            r1 = 1
        L17:
            r0 = r7[r2]
            if (r0 == r4) goto L21
            r0 = 1
        L1c:
            r1 = r1 & r0
            r3 = r3 | r1
            int r2 = r2 + 1
            goto Lf
        L21:
            r0 = 0
            goto L1c
        L23:
            r1 = 0
            goto L17
        L25:
            r3 = 0
            if (r5 != 0) goto Lc
            r0 = 1
            goto Ld
        L2a:
            if (r3 != 0) goto L2d
            return r5
        L2d:
            org.bouncycastle.crypto.InvalidCipherTextException r1 = new org.bouncycastle.crypto.InvalidCipherTextException
            java.lang.String r0 = "pad block corrupted"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.paddings.PKCS7Padding.padCount(byte[]):int");
    }
}
