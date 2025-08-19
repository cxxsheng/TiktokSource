package org.bouncycastle.pqc.crypto.sphincs;

/* loaded from: classes41.dex */
public class Horst {
    public static void expand_seed(byte[] bArr, byte[] bArr2) {
        Seed.prg(bArr, 0, 2097152L, bArr2, 0);
    }

    public static int horst_sign(HashFunctions hashFunctions, byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        byte[] bArr6 = new byte[2097152];
        byte[] bArr7 = new byte[4194272];
        expand_seed(bArr6, bArr3);
        int i2 = 0;
        for (int i3 = 0; i3 < 65536; i3++) {
            hashFunctions.hash_n_n(bArr7, (65535 + i3) * 32, bArr6, i3 * 32);
        }
        for (int i4 = 0; i4 < 16; i4++) {
            int i5 = 16 - i4;
            long j = (1 << i5) - 1;
            int i6 = 1 << (i5 - 1);
            long j2 = i6 - 1;
            for (int i7 = 0; i7 < i6; i7++) {
                hashFunctions.hash_2n_n_mask(bArr7, (int) ((i7 + j2) * 32), bArr7, (int) (((i7 * 2) + j) * 32), bArr4, i4 * 2 * 32);
            }
        }
        int i8 = 2016;
        do {
            bArr[i] = bArr7[i8];
            i8++;
            i++;
        } while (i8 < 4064);
        int i9 = 0;
        do {
            int i10 = i9 * 2;
            int i11 = (bArr5[i10] & 255) + ((bArr5[i10 + 1] & 255) << 8);
            int i12 = 0;
            do {
                bArr[i] = bArr6[(i11 * 32) + i12];
                i12++;
                i++;
            } while (i12 < 32);
            int i13 = i11 + 65535;
            int i14 = 0;
            do {
                int i15 = (i13 & 1) != 0 ? i13 + 1 : i13 - 1;
                int i16 = 0;
                do {
                    bArr[i] = bArr7[(i15 * 32) + i16];
                    i16++;
                    i++;
                } while (i16 < 32);
                i13 = (i15 - 1) / 2;
                i14++;
            } while (i14 < 10);
            i9++;
        } while (i9 < 32);
        do {
            bArr2[i2] = bArr7[i2];
            i2++;
        } while (i2 < 32);
        return 13312;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b9, code lost:
    
        r6 = r6 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int horst_verify(org.bouncycastle.pqc.crypto.sphincs.HashFunctions r24, byte[] r25, byte[] r26, int r27, byte[] r28, byte[] r29) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.sphincs.Horst.horst_verify(org.bouncycastle.pqc.crypto.sphincs.HashFunctions, byte[], byte[], int, byte[], byte[]):int");
    }
}
