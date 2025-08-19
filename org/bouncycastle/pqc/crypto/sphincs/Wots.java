package org.bouncycastle.pqc.crypto.sphincs;

/* loaded from: classes41.dex */
public class Wots {
    public static void clear(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 != i2; i3++) {
            bArr[i3 + i] = 0;
        }
    }

    public static void expand_seed(byte[] bArr, int i, byte[] bArr2, int i2) {
        clear(bArr, i, 2144);
        Seed.prg(bArr, i, 2144L, bArr2, i2);
    }

    public static void gen_chain(HashFunctions hashFunctions, byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3, int i4) {
        int i5 = 0;
        do {
            bArr[i5 + i] = bArr2[i5 + i2];
            i5++;
        } while (i5 < 32);
        for (int i6 = 0; i6 < i4 && i6 < 16; i6++) {
            hashFunctions.hash_n_n_mask(bArr, i, bArr, i, bArr3, i3 + (i6 * 32));
        }
    }

    public void wots_pkgen(HashFunctions hashFunctions, byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3) {
        expand_seed(bArr, i, bArr2, i2);
        int i4 = 0;
        do {
            int i5 = i + (i4 * 32);
            gen_chain(hashFunctions, bArr, i5, bArr, i5, bArr3, i3, 15);
            i4++;
        } while (i4 < 67);
    }

    public void wots_sign(HashFunctions hashFunctions, byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int[] iArr = new int[67];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        do {
            byte b = bArr2[i3 / 2];
            iArr[i3] = b & 15;
            int i5 = (b & 255) >>> 4;
            iArr[i3 + 1] = i5;
            i4 = i4 + (15 - iArr[i3]) + (15 - i5);
            i3 += 2;
        } while (i3 < 64);
        while (i3 < 67) {
            iArr[i3] = i4 & 15;
            i4 >>>= 4;
            i3++;
        }
        expand_seed(bArr, i, bArr3, 0);
        do {
            int i6 = i + (i2 * 32);
            gen_chain(hashFunctions, bArr, i6, bArr, i6, bArr4, 0, iArr[i2]);
            i2++;
        } while (i2 < 67);
    }

    public void wots_verify(HashFunctions hashFunctions, byte[] bArr, byte[] bArr2, int i, byte[] bArr3, byte[] bArr4) {
        int[] iArr = new int[67];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        do {
            byte b = bArr3[i3 / 2];
            iArr[i3] = b & 15;
            int i5 = (b & 255) >>> 4;
            iArr[i3 + 1] = i5;
            i4 = i4 + (15 - iArr[i3]) + (15 - i5);
            i3 += 2;
        } while (i3 < 64);
        while (i3 < 67) {
            iArr[i3] = i4 & 15;
            i4 >>>= 4;
            i3++;
        }
        do {
            int i6 = i2 * 32;
            int i7 = iArr[i2];
            gen_chain(hashFunctions, bArr, i6, bArr2, i + i6, bArr4, i7 * 32, 15 - i7);
            i2++;
        } while (i2 < 67);
    }
}
