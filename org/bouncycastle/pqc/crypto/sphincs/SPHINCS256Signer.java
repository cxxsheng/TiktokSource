package org.bouncycastle.pqc.crypto.sphincs;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.pqc.crypto.MessageSigner;
import org.bouncycastle.pqc.crypto.sphincs.Tree;
import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public class SPHINCS256Signer implements MessageSigner {
    public final HashFunctions hashFunctions;
    public byte[] keyData;

    public SPHINCS256Signer(Digest digest, Digest digest2) {
        if (digest.getDigestSize() != 32) {
            throw new IllegalArgumentException("n-digest needs to produce 32 bytes of output");
        }
        if (digest2.getDigestSize() != 64) {
            throw new IllegalArgumentException("2n-digest needs to produce 64 bytes of output");
        }
        this.hashFunctions = new HashFunctions(digest, digest2);
    }

    public static void compute_authpath_wots(HashFunctions hashFunctions, byte[] bArr, byte[] bArr2, int i, Tree.leafaddr leafaddrVar, byte[] bArr3, byte[] bArr4, int i2) {
        HashFunctions hashFunctions2;
        byte[] bArr5;
        Tree.leafaddr leafaddrVar2 = new Tree.leafaddr(leafaddrVar);
        byte[] bArr6 = new byte[2048];
        byte[] bArr7 = new byte[1024];
        byte[] bArr8 = new byte[68608];
        leafaddrVar2.subleaf = 0L;
        while (true) {
            long j = leafaddrVar2.subleaf;
            hashFunctions2 = hashFunctions;
            if (j >= 32) {
                break;
            }
            Seed.get_seed(hashFunctions2, bArr7, (int) (j * 32), bArr3, leafaddrVar2);
            leafaddrVar2.subleaf++;
        }
        Wots wots = new Wots();
        leafaddrVar2.subleaf = 0L;
        while (true) {
            long j2 = leafaddrVar2.subleaf;
            bArr5 = bArr4;
            if (j2 >= 32) {
                break;
            }
            wots.wots_pkgen(hashFunctions2, bArr8, (int) (67 * j2 * 32), bArr7, (int) (j2 * 32), bArr5, 0);
            leafaddrVar2.subleaf++;
        }
        leafaddrVar2.subleaf = 0L;
        while (true) {
            long j3 = leafaddrVar2.subleaf;
            if (j3 >= 32) {
                break;
            }
            bArr5 = bArr5;
            Tree.l_tree(hashFunctions2, bArr6, (int) ((j3 * 32) + 1024), bArr8, (int) (j3 * 67 * 32), bArr5, 0);
            leafaddrVar2.subleaf++;
        }
        int i3 = 0;
        int i4 = 32;
        do {
            int i5 = 0;
            do {
                hashFunctions2 = hashFunctions2;
                hashFunctions2.hash_2n_n_mask(bArr6, ((i4 >>> 1) * 32) + ((i5 >>> 1) * 32), bArr6, (i4 * 32) + (i5 * 32), bArr5, (i3 + 7) * 2 * 32);
                i5 += 2;
            } while (i5 < i4);
            i3++;
            i4 >>>= 1;
        } while (i4 > 0);
        int i6 = (int) leafaddrVar.subleaf;
        for (int i7 = 0; i7 < i2; i7++) {
            System.arraycopy(bArr6, ((32 >>> i7) * 32) + (((i6 >>> i7) ^ 1) * 32), bArr2, i + (i7 * 32), 32);
        }
        System.arraycopy(bArr6, 32, bArr, 0, 32);
    }

    public static void validate_authpath(HashFunctions hashFunctions, byte[] bArr, byte[] bArr2, int i, byte[] bArr3, int i2, byte[] bArr4, int i3) {
        byte[] bArr5 = new byte[64];
        if ((i & 1) != 0) {
            int i4 = 0;
            do {
                bArr5[i4 + 32] = bArr2[i4];
                i4++;
            } while (i4 < 32);
            int i5 = 0;
            do {
                bArr5[i5] = bArr3[i2 + i5];
                i5++;
            } while (i5 < 32);
        } else {
            int i6 = 0;
            do {
                bArr5[i6] = bArr2[i6];
                i6++;
            } while (i6 < 32);
            int i7 = 0;
            do {
                bArr5[i7 + 32] = bArr3[i2 + i7];
                i7++;
            } while (i7 < 32);
        }
        int i8 = i2 + 32;
        for (int i9 = 0; i9 < i3 - 1; i9++) {
            i >>>= 1;
            if ((i & 1) != 0) {
                hashFunctions.hash_2n_n_mask(bArr5, 32, bArr5, 0, bArr4, (i9 + 7) * 2 * 32);
                int i10 = 0;
                do {
                    bArr5[i10] = bArr3[i8 + i10];
                    i10++;
                } while (i10 < 32);
            } else {
                hashFunctions.hash_2n_n_mask(bArr5, 0, bArr5, 0, bArr4, (i9 + 7) * 2 * 32);
                int i11 = 0;
                do {
                    bArr5[i11 + 32] = bArr3[i8 + i11];
                    i11++;
                } while (i11 < 32);
            }
            i8 += 32;
        }
        hashFunctions.hash_2n_n_mask(bArr, 0, bArr5, 0, bArr4, ((i3 + 7) - 1) * 2 * 32);
    }

    private void zerobytes(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 != i2; i3++) {
            bArr[i + i3] = 0;
        }
    }

    public byte[] crypto_sign(HashFunctions hashFunctions, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[41000];
        byte[] bArr4 = new byte[32];
        byte[] bArr5 = new byte[64];
        long[] jArr = new long[8];
        byte[] bArr6 = new byte[32];
        byte[] bArr7 = new byte[32];
        byte[] bArr8 = new byte[1024];
        byte[] bArr9 = new byte[1088];
        int i = 0;
        do {
            bArr9[i] = bArr2[i];
            i++;
        } while (i < 1088);
        System.arraycopy(bArr9, 1056, bArr3, 40968, 32);
        Digest messageHash = hashFunctions.getMessageHash();
        byte[] bArr10 = new byte[messageHash.getDigestSize()];
        messageHash.update(bArr3, 40968, 32);
        messageHash.update(bArr, 0, bArr.length);
        messageHash.doFinal(bArr10, 0);
        zerobytes(bArr3, 40968, 32);
        int i2 = 0;
        do {
            jArr[i2] = Pack.littleEndianToLong(bArr10, i2 * 8);
            i2++;
        } while (i2 != 8);
        long j = jArr[0] & 1152921504606846975L;
        System.arraycopy(bArr10, 16, bArr4, 0, 32);
        System.arraycopy(bArr4, 0, bArr3, 39912, 32);
        Tree.leafaddr leafaddrVar = new Tree.leafaddr();
        leafaddrVar.level = 11;
        leafaddrVar.subtree = 0L;
        leafaddrVar.subleaf = 0L;
        System.arraycopy(bArr9, 32, bArr3, 39944, 1024);
        Tree.treehash(hashFunctions, bArr3, 40968, 5, bArr9, leafaddrVar, bArr3, 39944);
        Digest messageHash2 = hashFunctions.getMessageHash();
        messageHash2.update(bArr3, 39912, 1088);
        messageHash2.update(bArr, 0, bArr.length);
        messageHash2.doFinal(bArr5, 0);
        Tree.leafaddr leafaddrVar2 = new Tree.leafaddr();
        leafaddrVar2.level = 12;
        leafaddrVar2.subleaf = (int) (j & 31);
        leafaddrVar2.subtree = j >>> 5;
        int i3 = 0;
        do {
            bArr3[i3] = bArr4[i3];
            i3++;
        } while (i3 < 32);
        System.arraycopy(bArr9, 32, bArr8, 0, 1024);
        int i4 = 0;
        do {
            bArr3[i4 + 32] = (byte) ((j >>> (i4 * 8)) & 255);
            i4++;
        } while (i4 < 8);
        Seed.get_seed(hashFunctions, bArr7, 0, bArr9, leafaddrVar2);
        new Horst();
        int iHorst_sign = 40 + Horst.horst_sign(hashFunctions, bArr3, 40, bArr6, bArr7, bArr8, bArr5);
        Wots wots = new Wots();
        int i5 = 0;
        do {
            leafaddrVar2.level = i5;
            Seed.get_seed(hashFunctions, bArr7, 0, bArr9, leafaddrVar2);
            wots.wots_sign(hashFunctions, bArr3, iHorst_sign, bArr6, bArr7, bArr8);
            int i6 = iHorst_sign + 2144;
            compute_authpath_wots(hashFunctions, bArr6, bArr3, i6, leafaddrVar2, bArr9, bArr8, 5);
            iHorst_sign = i6 + BalanceExecutionNormalLow.ID;
            long j2 = leafaddrVar2.subtree;
            leafaddrVar2.subleaf = (int) (j2 & 31);
            leafaddrVar2.subtree = j2 >>> 5;
            i5++;
            bArr8 = bArr8;
        } while (i5 < 12);
        zerobytes(bArr9, 0, 1088);
        return bArr3;
    }

    @Override // org.bouncycastle.pqc.crypto.MessageSigner
    public byte[] generateSignature(byte[] bArr) {
        return crypto_sign(this.hashFunctions, bArr, this.keyData);
    }

    @Override // org.bouncycastle.pqc.crypto.MessageSigner
    public void init(boolean z, CipherParameters cipherParameters) {
        if (!z) {
            this.keyData = ((SPHINCSPublicKeyParameters) cipherParameters).getKeyData();
        } else if (cipherParameters instanceof ParametersWithRandom) {
            this.keyData = ((SPHINCSPrivateKeyParameters) ((ParametersWithRandom) cipherParameters).getParameters()).getKeyData();
        } else {
            this.keyData = ((SPHINCSPrivateKeyParameters) cipherParameters).getKeyData();
        }
    }

    public boolean verify(HashFunctions hashFunctions, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[2144];
        byte[] bArr5 = new byte[32];
        byte[] bArr6 = new byte[32];
        byte[] bArr7 = new byte[41000];
        byte[] bArr8 = new byte[1056];
        if (bArr2.length != 41000) {
            throw new IllegalArgumentException("signature wrong size");
        }
        byte[] bArr9 = new byte[64];
        int i = 0;
        do {
            bArr8[i] = bArr3[i];
            i++;
        } while (i < 1056);
        byte[] bArr10 = new byte[32];
        int i2 = 0;
        do {
            bArr10[i2] = bArr2[i2];
            i2++;
        } while (i2 < 32);
        System.arraycopy(bArr2, 0, bArr7, 0, 41000);
        Digest messageHash = hashFunctions.getMessageHash();
        messageHash.update(bArr10, 0, 32);
        messageHash.update(bArr8, 0, 1056);
        messageHash.update(bArr, 0, bArr.length);
        messageHash.doFinal(bArr9, 0);
        long j = 0;
        int i3 = 0;
        do {
            j ^= (bArr7[i3 + 32] & 255) << (i3 * 8);
            i3++;
        } while (i3 < 8);
        new Horst();
        Horst.horst_verify(hashFunctions, bArr6, bArr7, 40, bArr8, bArr9);
        Wots wots = new Wots();
        int i4 = 0;
        int i5 = 13352;
        do {
            wots.wots_verify(hashFunctions, bArr4, bArr7, i5, bArr6, bArr8);
            int i6 = i5 + 2144;
            Tree.l_tree(hashFunctions, bArr5, 0, bArr4, 0, bArr8, 0);
            validate_authpath(hashFunctions, bArr6, bArr5, (int) (31 & j), bArr7, i6, bArr8, 5);
            j >>= 5;
            i5 = i6 + BalanceExecutionNormalLow.ID;
            i4++;
        } while (i4 < 12);
        boolean z = true;
        int i7 = 0;
        do {
            if (bArr6[i7] != bArr8[i7 + 1024]) {
                z = false;
            }
            i7++;
        } while (i7 < 32);
        return z;
    }

    @Override // org.bouncycastle.pqc.crypto.MessageSigner
    public boolean verifySignature(byte[] bArr, byte[] bArr2) {
        return verify(this.hashFunctions, bArr, bArr2, this.keyData);
    }
}
