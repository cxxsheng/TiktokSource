package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.TweakableBlockCipherParameters;

/* loaded from: classes41.dex */
public class ThreefishEngine implements BlockCipher {
    public static int[] MOD17;
    public static int[] MOD3;
    public static int[] MOD5;
    public static int[] MOD9;
    public int blocksizeBytes;
    public int blocksizeWords;
    public ThreefishCipher cipher;
    public long[] currentBlock;
    public boolean forEncryption;
    public long[] kw;

    /* renamed from: t, reason: collision with root package name */
    public long[] f14286t;

    public static final class Threefish1024Cipher extends ThreefishCipher {
        public Threefish1024Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // org.bouncycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        public void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f14287t;
            int[] iArr = ThreefishEngine.MOD17;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 33) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j = jArr[0];
            long jXorRotr = jArr[1];
            long j2 = jArr[2];
            long jXorRotr2 = jArr[3];
            long j3 = jArr[4];
            long jXorRotr3 = jArr[5];
            long j4 = jArr[6];
            long jXorRotr4 = jArr[7];
            long j5 = jArr[8];
            long jXorRotr5 = jArr[9];
            long j6 = jArr[10];
            long jXorRotr6 = jArr[11];
            long j7 = jArr[12];
            long jXorRotr7 = jArr[13];
            long j8 = jArr[14];
            long jXorRotr8 = jArr[15];
            int i = 19;
            do {
                int i2 = iArr[i];
                int i3 = iArr2[i];
                int i4 = i2 + 1;
                long j9 = j - jArr3[i4];
                int i5 = i2 + 2;
                long j10 = jXorRotr - jArr3[i5];
                int i6 = i2 + 3;
                long j11 = j2 - jArr3[i6];
                int i7 = i2 + 4;
                long j12 = jXorRotr2 - jArr3[i7];
                int i8 = i2 + 5;
                long j13 = j3 - jArr3[i8];
                int i9 = i2 + 6;
                long j14 = jXorRotr3 - jArr3[i9];
                int i10 = i2 + 7;
                long j15 = j4 - jArr3[i10];
                int i11 = i2 + 8;
                long j16 = jXorRotr4 - jArr3[i11];
                int i12 = i2 + 9;
                long j17 = j5 - jArr3[i12];
                int i13 = i2 + 10;
                long j18 = jXorRotr5 - jArr3[i13];
                int i14 = i2 + 11;
                long j19 = j6 - jArr3[i14];
                int i15 = i2 + 12;
                long j20 = jXorRotr6 - jArr3[i15];
                int i16 = i2 + 13;
                long j21 = j7 - jArr3[i16];
                int i17 = i2 + 14;
                int i18 = i3 + 1;
                long j22 = jXorRotr7 - (jArr3[i17] + jArr4[i18]);
                int i19 = i2 + 15;
                long j23 = j8 - (jArr3[i19] + jArr4[i3 + 2]);
                long j24 = i;
                long jXorRotr9 = ThreefishEngine.xorRotr(jXorRotr8 - ((jArr3[i2 + 16] + j24) + 1), 9, j9);
                long j25 = j9 - jXorRotr9;
                long jXorRotr10 = ThreefishEngine.xorRotr(j20, 48, j11);
                long j26 = j11 - jXorRotr10;
                long jXorRotr11 = ThreefishEngine.xorRotr(j22, 35, j15);
                long j27 = j15 - jXorRotr11;
                long jXorRotr12 = ThreefishEngine.xorRotr(j18, 52, j13);
                long j28 = j13 - jXorRotr12;
                long jXorRotr13 = ThreefishEngine.xorRotr(j10, 23, j23);
                long j29 = j23 - jXorRotr13;
                long jXorRotr14 = ThreefishEngine.xorRotr(j14, 31, j17);
                long j30 = j17 - jXorRotr14;
                long jXorRotr15 = ThreefishEngine.xorRotr(j12, 37, j19);
                long j31 = j19 - jXorRotr15;
                long jXorRotr16 = ThreefishEngine.xorRotr(j16, 20, j21);
                long j32 = j21 - jXorRotr16;
                long jXorRotr17 = ThreefishEngine.xorRotr(jXorRotr16, 31, j25);
                long j33 = j25 - jXorRotr17;
                long jXorRotr18 = ThreefishEngine.xorRotr(jXorRotr14, 44, j26);
                long j34 = j26 - jXorRotr18;
                long jXorRotr19 = ThreefishEngine.xorRotr(jXorRotr15, 47, j28);
                long j35 = j28 - jXorRotr19;
                long jXorRotr20 = ThreefishEngine.xorRotr(jXorRotr13, 46, j27);
                long j36 = j27 - jXorRotr20;
                long jXorRotr21 = ThreefishEngine.xorRotr(jXorRotr9, 19, j32);
                long j37 = j32 - jXorRotr21;
                long jXorRotr22 = ThreefishEngine.xorRotr(jXorRotr11, 42, j29);
                long j38 = j29 - jXorRotr22;
                long jXorRotr23 = ThreefishEngine.xorRotr(jXorRotr10, 44, j30);
                long j39 = j30 - jXorRotr23;
                long jXorRotr24 = ThreefishEngine.xorRotr(jXorRotr12, 25, j31);
                long j40 = j31 - jXorRotr24;
                long jXorRotr25 = ThreefishEngine.xorRotr(jXorRotr24, 16, j33);
                long j41 = j33 - jXorRotr25;
                long jXorRotr26 = ThreefishEngine.xorRotr(jXorRotr22, 34, j34);
                long j42 = j34 - jXorRotr26;
                long jXorRotr27 = ThreefishEngine.xorRotr(jXorRotr23, 56, j36);
                long j43 = j36 - jXorRotr27;
                long jXorRotr28 = ThreefishEngine.xorRotr(jXorRotr21, 51, j35);
                long j44 = j35 - jXorRotr28;
                long jXorRotr29 = ThreefishEngine.xorRotr(jXorRotr17, 4, j40);
                long j45 = j40 - jXorRotr29;
                long jXorRotr30 = ThreefishEngine.xorRotr(jXorRotr19, 53, j37);
                long j46 = j37 - jXorRotr30;
                long jXorRotr31 = ThreefishEngine.xorRotr(jXorRotr18, 42, j38);
                long j47 = j38 - jXorRotr31;
                long jXorRotr32 = ThreefishEngine.xorRotr(jXorRotr20, 41, j39);
                long j48 = j39 - jXorRotr32;
                long jXorRotr33 = ThreefishEngine.xorRotr(jXorRotr32, 41, j41);
                long jXorRotr34 = ThreefishEngine.xorRotr(jXorRotr30, 9, j42);
                long jXorRotr35 = ThreefishEngine.xorRotr(jXorRotr31, 37, j44);
                long jXorRotr36 = ThreefishEngine.xorRotr(jXorRotr29, 31, j43);
                long jXorRotr37 = ThreefishEngine.xorRotr(jXorRotr25, 12, j48);
                long jXorRotr38 = ThreefishEngine.xorRotr(jXorRotr27, 47, j45);
                long jXorRotr39 = ThreefishEngine.xorRotr(jXorRotr26, 44, j46);
                long jXorRotr40 = ThreefishEngine.xorRotr(jXorRotr28, 30, j47);
                long j49 = (j41 - jXorRotr33) - jArr3[i2];
                long j50 = jXorRotr33 - jArr3[i4];
                long j51 = (j42 - jXorRotr34) - jArr3[i5];
                long j52 = jXorRotr34 - jArr3[i6];
                long j53 = (j44 - jXorRotr35) - jArr3[i7];
                long j54 = jXorRotr35 - jArr3[i8];
                long j55 = (j43 - jXorRotr36) - jArr3[i9];
                long j56 = jXorRotr36 - jArr3[i10];
                long j57 = (j48 - jXorRotr37) - jArr3[i11];
                long j58 = jXorRotr37 - jArr3[i12];
                long j59 = (j45 - jXorRotr38) - jArr3[i13];
                long j60 = jXorRotr38 - jArr3[i14];
                long j61 = (j46 - jXorRotr39) - jArr3[i15];
                long j62 = jXorRotr39 - (jArr3[i16] + jArr4[i3]);
                long j63 = (j47 - jXorRotr40) - (jArr3[i17] + jArr4[i18]);
                long jXorRotr41 = ThreefishEngine.xorRotr(jXorRotr40 - (jArr3[i19] + j24), 5, j49);
                long j64 = j49 - jXorRotr41;
                long jXorRotr42 = ThreefishEngine.xorRotr(j60, 20, j51);
                long j65 = j51 - jXorRotr42;
                long jXorRotr43 = ThreefishEngine.xorRotr(j62, 48, j55);
                long j66 = j55 - jXorRotr43;
                long jXorRotr44 = ThreefishEngine.xorRotr(j58, 41, j53);
                long j67 = j53 - jXorRotr44;
                long jXorRotr45 = ThreefishEngine.xorRotr(j50, 47, j63);
                long j68 = j63 - jXorRotr45;
                long jXorRotr46 = ThreefishEngine.xorRotr(j54, 28, j57);
                long j69 = j57 - jXorRotr46;
                long jXorRotr47 = ThreefishEngine.xorRotr(j52, 16, j59);
                long j70 = j59 - jXorRotr47;
                long jXorRotr48 = ThreefishEngine.xorRotr(j56, 25, j61);
                long j71 = j61 - jXorRotr48;
                long jXorRotr49 = ThreefishEngine.xorRotr(jXorRotr48, 33, j64);
                long j72 = j64 - jXorRotr49;
                long jXorRotr50 = ThreefishEngine.xorRotr(jXorRotr46, 4, j65);
                long j73 = j65 - jXorRotr50;
                long jXorRotr51 = ThreefishEngine.xorRotr(jXorRotr47, 51, j67);
                long j74 = j67 - jXorRotr51;
                long jXorRotr52 = ThreefishEngine.xorRotr(jXorRotr45, 13, j66);
                long j75 = j66 - jXorRotr52;
                long jXorRotr53 = ThreefishEngine.xorRotr(jXorRotr41, 34, j71);
                long j76 = j71 - jXorRotr53;
                long jXorRotr54 = ThreefishEngine.xorRotr(jXorRotr43, 41, j68);
                long j77 = j68 - jXorRotr54;
                long jXorRotr55 = ThreefishEngine.xorRotr(jXorRotr42, 59, j69);
                long j78 = j69 - jXorRotr55;
                long jXorRotr56 = ThreefishEngine.xorRotr(jXorRotr44, 17, j70);
                long j79 = j70 - jXorRotr56;
                long jXorRotr57 = ThreefishEngine.xorRotr(jXorRotr56, 38, j72);
                long j80 = j72 - jXorRotr57;
                long jXorRotr58 = ThreefishEngine.xorRotr(jXorRotr54, 19, j73);
                long j81 = j73 - jXorRotr58;
                long jXorRotr59 = ThreefishEngine.xorRotr(jXorRotr55, 10, j75);
                long j82 = j75 - jXorRotr59;
                long jXorRotr60 = ThreefishEngine.xorRotr(jXorRotr53, 55, j74);
                long j83 = j74 - jXorRotr60;
                long jXorRotr61 = ThreefishEngine.xorRotr(jXorRotr49, 49, j79);
                long j84 = j79 - jXorRotr61;
                long jXorRotr62 = ThreefishEngine.xorRotr(jXorRotr51, 18, j76);
                long j85 = j76 - jXorRotr62;
                long jXorRotr63 = ThreefishEngine.xorRotr(jXorRotr50, 23, j77);
                long j86 = j77 - jXorRotr63;
                long jXorRotr64 = ThreefishEngine.xorRotr(jXorRotr52, 52, j78);
                long j87 = j78 - jXorRotr64;
                jXorRotr = ThreefishEngine.xorRotr(jXorRotr64, 24, j80);
                j = j80 - jXorRotr;
                jXorRotr2 = ThreefishEngine.xorRotr(jXorRotr62, 13, j81);
                j2 = j81 - jXorRotr2;
                jXorRotr3 = ThreefishEngine.xorRotr(jXorRotr63, 8, j83);
                j3 = j83 - jXorRotr3;
                jXorRotr4 = ThreefishEngine.xorRotr(jXorRotr61, 47, j82);
                j4 = j82 - jXorRotr4;
                jXorRotr5 = ThreefishEngine.xorRotr(jXorRotr57, 8, j87);
                j5 = j87 - jXorRotr5;
                jXorRotr6 = ThreefishEngine.xorRotr(jXorRotr59, 17, j84);
                j6 = j84 - jXorRotr6;
                jXorRotr7 = ThreefishEngine.xorRotr(jXorRotr58, 22, j85);
                j7 = j85 - jXorRotr7;
                jXorRotr8 = ThreefishEngine.xorRotr(jXorRotr60, 37, j86);
                j8 = j86 - jXorRotr8;
                i -= 2;
            } while (i >= 1);
            long j88 = j - jArr3[0];
            long j89 = jXorRotr - jArr3[1];
            long j90 = j2 - jArr3[2];
            long j91 = jXorRotr2 - jArr3[3];
            long j92 = j3 - jArr3[4];
            long j93 = jXorRotr3 - jArr3[5];
            long j94 = j4 - jArr3[6];
            long j95 = jXorRotr4 - jArr3[7];
            long j96 = j5 - jArr3[8];
            long j97 = jXorRotr5 - jArr3[9];
            long j98 = j6 - jArr3[10];
            long j99 = jXorRotr6 - jArr3[11];
            long j100 = j7 - jArr3[12];
            long j101 = jXorRotr7 - (jArr3[13] + jArr4[0]);
            long j102 = j8 - (jArr3[14] + jArr4[1]);
            long j103 = jXorRotr8 - jArr3[15];
            jArr2[0] = j88;
            jArr2[1] = j89;
            jArr2[2] = j90;
            jArr2[3] = j91;
            jArr2[4] = j92;
            jArr2[5] = j93;
            jArr2[6] = j94;
            jArr2[7] = j95;
            jArr2[8] = j96;
            jArr2[9] = j97;
            jArr2[10] = j98;
            jArr2[11] = j99;
            jArr2[12] = j100;
            jArr2[13] = j101;
            jArr2[14] = j102;
            jArr2[15] = j103;
        }

        @Override // org.bouncycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        public void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f14287t;
            int[] iArr = ThreefishEngine.MOD17;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 33) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j = jArr[0];
            int i = 1;
            long j2 = jArr[1];
            long j3 = jArr[2];
            long j4 = jArr[3];
            long j5 = jArr[4];
            long j6 = jArr[5];
            long j7 = jArr[6];
            long j8 = jArr[7];
            long j9 = jArr[8];
            long j10 = jArr[9];
            long j11 = jArr[10];
            long j12 = jArr[11];
            long j13 = jArr[12];
            long j14 = jArr[13];
            long j15 = jArr[14];
            long j16 = jArr[15];
            long j17 = j + jArr3[0];
            long j18 = j2 + jArr3[1];
            long j19 = j3 + jArr3[2];
            long j20 = j4 + jArr3[3];
            long j21 = j5 + jArr3[4];
            long j22 = j6 + jArr3[5];
            long j23 = j7 + jArr3[6];
            long j24 = j8 + jArr3[7];
            long j25 = j9 + jArr3[8];
            long j26 = j10 + jArr3[9];
            long j27 = j11 + jArr3[10];
            long j28 = j12 + jArr3[11];
            long j29 = j13 + jArr3[12];
            long j30 = j14 + jArr3[13] + jArr4[0];
            long j31 = j15 + jArr3[14] + jArr4[1];
            long j32 = j16 + jArr3[15];
            do {
                int i2 = iArr[i];
                int i3 = iArr2[i];
                long j33 = j17 + j18;
                long jRotlXor = ThreefishEngine.rotlXor(j18, 24, j33);
                long j34 = j19 + j20;
                long jRotlXor2 = ThreefishEngine.rotlXor(j20, 13, j34);
                long j35 = j21 + j22;
                long jRotlXor3 = ThreefishEngine.rotlXor(j22, 8, j35);
                long j36 = j23 + j24;
                long jRotlXor4 = ThreefishEngine.rotlXor(j24, 47, j36);
                long j37 = j25 + j26;
                long jRotlXor5 = ThreefishEngine.rotlXor(j26, 8, j37);
                long j38 = j27 + j28;
                long jRotlXor6 = ThreefishEngine.rotlXor(j28, 17, j38);
                long j39 = j29 + j30;
                long jRotlXor7 = ThreefishEngine.rotlXor(j30, 22, j39);
                long j40 = j31 + j32;
                long jRotlXor8 = ThreefishEngine.rotlXor(j32, 37, j40);
                long j41 = j33 + jRotlXor5;
                long jRotlXor9 = ThreefishEngine.rotlXor(jRotlXor5, 38, j41);
                long j42 = j34 + jRotlXor7;
                long jRotlXor10 = ThreefishEngine.rotlXor(jRotlXor7, 19, j42);
                long j43 = j36 + jRotlXor6;
                long jRotlXor11 = ThreefishEngine.rotlXor(jRotlXor6, 10, j43);
                long j44 = j35 + jRotlXor8;
                long jRotlXor12 = ThreefishEngine.rotlXor(jRotlXor8, 55, j44);
                long j45 = j38 + jRotlXor4;
                long jRotlXor13 = ThreefishEngine.rotlXor(jRotlXor4, 49, j45);
                long j46 = j39 + jRotlXor2;
                long jRotlXor14 = ThreefishEngine.rotlXor(jRotlXor2, 18, j46);
                long j47 = j40 + jRotlXor3;
                long jRotlXor15 = ThreefishEngine.rotlXor(jRotlXor3, 23, j47);
                long j48 = j37 + jRotlXor;
                long jRotlXor16 = ThreefishEngine.rotlXor(jRotlXor, 52, j48);
                long j49 = j41 + jRotlXor13;
                long jRotlXor17 = ThreefishEngine.rotlXor(jRotlXor13, 33, j49);
                long j50 = j42 + jRotlXor15;
                long jRotlXor18 = ThreefishEngine.rotlXor(jRotlXor15, 4, j50);
                long j51 = j44 + jRotlXor14;
                long jRotlXor19 = ThreefishEngine.rotlXor(jRotlXor14, 51, j51);
                long j52 = j43 + jRotlXor16;
                long jRotlXor20 = ThreefishEngine.rotlXor(jRotlXor16, 13, j52);
                long j53 = j46 + jRotlXor12;
                long jRotlXor21 = ThreefishEngine.rotlXor(jRotlXor12, 34, j53);
                long j54 = j47 + jRotlXor10;
                long jRotlXor22 = ThreefishEngine.rotlXor(jRotlXor10, 41, j54);
                long j55 = j48 + jRotlXor11;
                long jRotlXor23 = ThreefishEngine.rotlXor(jRotlXor11, 59, j55);
                long j56 = j45 + jRotlXor9;
                long jRotlXor24 = ThreefishEngine.rotlXor(jRotlXor9, 17, j56);
                long j57 = j49 + jRotlXor21;
                long jRotlXor25 = ThreefishEngine.rotlXor(jRotlXor21, 5, j57);
                long j58 = j50 + jRotlXor23;
                long jRotlXor26 = ThreefishEngine.rotlXor(jRotlXor23, 20, j58);
                long j59 = j52 + jRotlXor22;
                long jRotlXor27 = ThreefishEngine.rotlXor(jRotlXor22, 48, j59);
                long j60 = j51 + jRotlXor24;
                long jRotlXor28 = ThreefishEngine.rotlXor(jRotlXor24, 41, j60);
                long j61 = j54 + jRotlXor20;
                long jRotlXor29 = ThreefishEngine.rotlXor(jRotlXor20, 47, j61);
                long j62 = j55 + jRotlXor18;
                long jRotlXor30 = ThreefishEngine.rotlXor(jRotlXor18, 28, j62);
                long j63 = j56 + jRotlXor19;
                long jRotlXor31 = ThreefishEngine.rotlXor(jRotlXor19, 16, j63);
                long j64 = j53 + jRotlXor17;
                long jRotlXor32 = ThreefishEngine.rotlXor(jRotlXor17, 25, j64);
                long j65 = j57 + jArr3[i2];
                int i4 = i2 + 1;
                long j66 = jRotlXor29 + jArr3[i4];
                int i5 = i2 + 2;
                long j67 = j58 + jArr3[i5];
                int i6 = i2 + 3;
                long j68 = jRotlXor31 + jArr3[i6];
                int i7 = i2 + 4;
                long j69 = j60 + jArr3[i7];
                int i8 = i2 + 5;
                long j70 = jRotlXor30 + jArr3[i8];
                int i9 = i2 + 6;
                long j71 = j59 + jArr3[i9];
                int i10 = i2 + 7;
                long j72 = jRotlXor32 + jArr3[i10];
                int i11 = i2 + 8;
                long j73 = j62 + jArr3[i11];
                int i12 = i2 + 9;
                long j74 = jRotlXor28 + jArr3[i12];
                int i13 = i2 + 10;
                long j75 = j63 + jArr3[i13];
                int i14 = i2 + 11;
                long j76 = jRotlXor26 + jArr3[i14];
                int i15 = i2 + 12;
                long j77 = j64 + jArr3[i15];
                int i16 = i2 + 13;
                long j78 = jRotlXor27 + jArr3[i16] + jArr4[i3];
                int i17 = i2 + 14;
                int i18 = i3 + 1;
                long j79 = j61 + jArr3[i17] + jArr4[i18];
                int i19 = i2 + 15;
                long j80 = i;
                long j81 = jRotlXor25 + jArr3[i19] + j80;
                long j82 = j65 + j66;
                long jRotlXor33 = ThreefishEngine.rotlXor(j66, 41, j82);
                long j83 = j67 + j68;
                long jRotlXor34 = ThreefishEngine.rotlXor(j68, 9, j83);
                long j84 = j69 + j70;
                long jRotlXor35 = ThreefishEngine.rotlXor(j70, 37, j84);
                long j85 = j71 + j72;
                long jRotlXor36 = ThreefishEngine.rotlXor(j72, 31, j85);
                long j86 = j73 + j74;
                long jRotlXor37 = ThreefishEngine.rotlXor(j74, 12, j86);
                long j87 = j75 + j76;
                long jRotlXor38 = ThreefishEngine.rotlXor(j76, 47, j87);
                long j88 = j77 + j78;
                long jRotlXor39 = ThreefishEngine.rotlXor(j78, 44, j88);
                long j89 = j79 + j81;
                long jRotlXor40 = ThreefishEngine.rotlXor(j81, 30, j89);
                long j90 = j82 + jRotlXor37;
                long jRotlXor41 = ThreefishEngine.rotlXor(jRotlXor37, 16, j90);
                long j91 = j83 + jRotlXor39;
                long jRotlXor42 = ThreefishEngine.rotlXor(jRotlXor39, 34, j91);
                long j92 = j85 + jRotlXor38;
                long jRotlXor43 = ThreefishEngine.rotlXor(jRotlXor38, 56, j92);
                long j93 = j84 + jRotlXor40;
                long jRotlXor44 = ThreefishEngine.rotlXor(jRotlXor40, 51, j93);
                long j94 = j87 + jRotlXor36;
                long jRotlXor45 = ThreefishEngine.rotlXor(jRotlXor36, 4, j94);
                long j95 = j88 + jRotlXor34;
                long jRotlXor46 = ThreefishEngine.rotlXor(jRotlXor34, 53, j95);
                long j96 = j89 + jRotlXor35;
                long jRotlXor47 = ThreefishEngine.rotlXor(jRotlXor35, 42, j96);
                long j97 = j86 + jRotlXor33;
                long jRotlXor48 = ThreefishEngine.rotlXor(jRotlXor33, 41, j97);
                long j98 = j90 + jRotlXor45;
                long jRotlXor49 = ThreefishEngine.rotlXor(jRotlXor45, 31, j98);
                long j99 = j91 + jRotlXor47;
                long jRotlXor50 = ThreefishEngine.rotlXor(jRotlXor47, 44, j99);
                long j100 = j93 + jRotlXor46;
                long jRotlXor51 = ThreefishEngine.rotlXor(jRotlXor46, 47, j100);
                long j101 = j92 + jRotlXor48;
                long jRotlXor52 = ThreefishEngine.rotlXor(jRotlXor48, 46, j101);
                long j102 = j95 + jRotlXor44;
                long jRotlXor53 = ThreefishEngine.rotlXor(jRotlXor44, 19, j102);
                long j103 = j96 + jRotlXor42;
                long jRotlXor54 = ThreefishEngine.rotlXor(jRotlXor42, 42, j103);
                long j104 = j97 + jRotlXor43;
                long jRotlXor55 = ThreefishEngine.rotlXor(jRotlXor43, 44, j104);
                long j105 = j94 + jRotlXor41;
                long jRotlXor56 = ThreefishEngine.rotlXor(jRotlXor41, 25, j105);
                long j106 = j98 + jRotlXor53;
                long jRotlXor57 = ThreefishEngine.rotlXor(jRotlXor53, 9, j106);
                long j107 = j99 + jRotlXor55;
                long jRotlXor58 = ThreefishEngine.rotlXor(jRotlXor55, 48, j107);
                long j108 = j101 + jRotlXor54;
                long jRotlXor59 = ThreefishEngine.rotlXor(jRotlXor54, 35, j108);
                long j109 = j100 + jRotlXor56;
                long jRotlXor60 = ThreefishEngine.rotlXor(jRotlXor56, 52, j109);
                long j110 = j103 + jRotlXor52;
                long jRotlXor61 = ThreefishEngine.rotlXor(jRotlXor52, 23, j110);
                long j111 = j104 + jRotlXor50;
                long jRotlXor62 = ThreefishEngine.rotlXor(jRotlXor50, 31, j111);
                long j112 = j105 + jRotlXor51;
                long jRotlXor63 = ThreefishEngine.rotlXor(jRotlXor51, 37, j112);
                long j113 = j102 + jRotlXor49;
                long jRotlXor64 = ThreefishEngine.rotlXor(jRotlXor49, 20, j113);
                long j114 = jArr3[i4] + j106;
                j18 = jRotlXor61 + jArr3[i5];
                j19 = j107 + jArr3[i6];
                j20 = jRotlXor63 + jArr3[i7];
                long j115 = jArr3[i8] + j109;
                j22 = jRotlXor62 + jArr3[i9];
                j23 = j108 + jArr3[i10];
                j24 = jRotlXor64 + jArr3[i11];
                j25 = j111 + jArr3[i12];
                j26 = jRotlXor60 + jArr3[i13];
                j27 = j112 + jArr3[i14];
                j28 = jRotlXor58 + jArr3[i15];
                j29 = j113 + jArr3[i16];
                j30 = jRotlXor59 + jArr3[i17] + jArr4[i18];
                j31 = j110 + jArr3[i19] + jArr4[i3 + 2];
                j32 = jRotlXor57 + jArr3[i2 + 16] + j80 + 1;
                i += 2;
                j21 = j115;
                j17 = j114;
            } while (i < 20);
            jArr2[0] = j17;
            jArr2[1] = j18;
            jArr2[2] = j19;
            jArr2[3] = j20;
            jArr2[4] = j21;
            jArr2[5] = j22;
            jArr2[6] = j23;
            jArr2[7] = j24;
            jArr2[8] = j25;
            jArr2[9] = j26;
            jArr2[10] = j27;
            jArr2[11] = j28;
            jArr2[12] = j29;
            jArr2[13] = j30;
            jArr2[14] = j31;
            jArr2[15] = j32;
        }
    }

    public static final class Threefish256Cipher extends ThreefishCipher {
        public Threefish256Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // org.bouncycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        public void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f14287t;
            int[] iArr = ThreefishEngine.MOD5;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j = jArr[0];
            long jXorRotr = jArr[1];
            long j2 = jArr[2];
            long jXorRotr2 = jArr[3];
            int i = 17;
            do {
                int i2 = iArr[i];
                int i3 = iArr2[i];
                int i4 = i2 + 1;
                long j3 = j - jArr3[i4];
                int i5 = i2 + 2;
                int i6 = i3 + 1;
                long j4 = jXorRotr - (jArr3[i5] + jArr4[i6]);
                int i7 = i2 + 3;
                long j5 = j2 - (jArr3[i7] + jArr4[i3 + 2]);
                long j6 = i;
                long jXorRotr3 = ThreefishEngine.xorRotr(jXorRotr2 - ((jArr3[i2 + 4] + j6) + 1), 32, j3);
                long j7 = j3 - jXorRotr3;
                long jXorRotr4 = ThreefishEngine.xorRotr(j4, 32, j5);
                long j8 = j5 - jXorRotr4;
                long jXorRotr5 = ThreefishEngine.xorRotr(jXorRotr4, 58, j7);
                long j9 = j7 - jXorRotr5;
                long jXorRotr6 = ThreefishEngine.xorRotr(jXorRotr3, 22, j8);
                long j10 = j8 - jXorRotr6;
                long jXorRotr7 = ThreefishEngine.xorRotr(jXorRotr6, 46, j9);
                long j11 = j9 - jXorRotr7;
                long jXorRotr8 = ThreefishEngine.xorRotr(jXorRotr5, 12, j10);
                long j12 = j10 - jXorRotr8;
                long jXorRotr9 = ThreefishEngine.xorRotr(jXorRotr8, 25, j11);
                long jXorRotr10 = ThreefishEngine.xorRotr(jXorRotr7, 33, j12);
                long j13 = (j11 - jXorRotr9) - jArr3[i2];
                long j14 = jXorRotr9 - (jArr3[i4] + jArr4[i3]);
                long j15 = (j12 - jXorRotr10) - (jArr3[i5] + jArr4[i6]);
                long jXorRotr11 = ThreefishEngine.xorRotr(jXorRotr10 - (jArr3[i7] + j6), 5, j13);
                long j16 = j13 - jXorRotr11;
                long jXorRotr12 = ThreefishEngine.xorRotr(j14, 37, j15);
                long j17 = j15 - jXorRotr12;
                long jXorRotr13 = ThreefishEngine.xorRotr(jXorRotr12, 23, j16);
                long j18 = j16 - jXorRotr13;
                long jXorRotr14 = ThreefishEngine.xorRotr(jXorRotr11, 40, j17);
                long j19 = j17 - jXorRotr14;
                long jXorRotr15 = ThreefishEngine.xorRotr(jXorRotr14, 52, j18);
                long j20 = j18 - jXorRotr15;
                long jXorRotr16 = ThreefishEngine.xorRotr(jXorRotr13, 57, j19);
                long j21 = j19 - jXorRotr16;
                jXorRotr = ThreefishEngine.xorRotr(jXorRotr16, 14, j20);
                j = j20 - jXorRotr;
                jXorRotr2 = ThreefishEngine.xorRotr(jXorRotr15, 16, j21);
                j2 = j21 - jXorRotr2;
                i -= 2;
            } while (i >= 1);
            long j22 = j - jArr3[0];
            long j23 = jXorRotr - (jArr3[1] + jArr4[0]);
            long j24 = j2 - (jArr3[2] + jArr4[1]);
            long j25 = jXorRotr2 - jArr3[3];
            jArr2[0] = j22;
            jArr2[1] = j23;
            jArr2[2] = j24;
            jArr2[3] = j25;
        }

        @Override // org.bouncycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        public void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f14287t;
            int[] iArr = ThreefishEngine.MOD5;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j = jArr[0];
            long j2 = jArr[1];
            long j3 = jArr[2];
            long j4 = jArr[3];
            long j5 = j + jArr3[0];
            long j6 = j2 + jArr3[1] + jArr4[0];
            long j7 = j3 + jArr3[2] + jArr4[1];
            long j8 = j4 + jArr3[3];
            int i = 1;
            do {
                int i2 = iArr[i];
                int i3 = iArr2[i];
                long j9 = j5 + j6;
                long jRotlXor = ThreefishEngine.rotlXor(j6, 14, j9);
                long j10 = j7 + j8;
                long jRotlXor2 = ThreefishEngine.rotlXor(j8, 16, j10);
                long j11 = j9 + jRotlXor2;
                long jRotlXor3 = ThreefishEngine.rotlXor(jRotlXor2, 52, j11);
                long j12 = j10 + jRotlXor;
                long jRotlXor4 = ThreefishEngine.rotlXor(jRotlXor, 57, j12);
                long j13 = j11 + jRotlXor4;
                long jRotlXor5 = ThreefishEngine.rotlXor(jRotlXor4, 23, j13);
                long j14 = j12 + jRotlXor3;
                long jRotlXor6 = ThreefishEngine.rotlXor(jRotlXor3, 40, j14);
                long j15 = j13 + jRotlXor6;
                long jRotlXor7 = ThreefishEngine.rotlXor(jRotlXor6, 5, j15);
                long j16 = j14 + jRotlXor5;
                long jRotlXor8 = ThreefishEngine.rotlXor(jRotlXor5, 37, j16);
                long j17 = j15 + jArr3[i2];
                int i4 = i2 + 1;
                long j18 = jRotlXor8 + jArr3[i4] + jArr4[i3];
                int i5 = i2 + 2;
                int i6 = i3 + 1;
                long j19 = j16 + jArr3[i5] + jArr4[i6];
                int i7 = i2 + 3;
                long j20 = i;
                long j21 = jRotlXor7 + jArr3[i7] + j20;
                long j22 = j17 + j18;
                long jRotlXor9 = ThreefishEngine.rotlXor(j18, 25, j22);
                long j23 = j19 + j21;
                long jRotlXor10 = ThreefishEngine.rotlXor(j21, 33, j23);
                long j24 = j22 + jRotlXor10;
                long jRotlXor11 = ThreefishEngine.rotlXor(jRotlXor10, 46, j24);
                long j25 = j23 + jRotlXor9;
                long jRotlXor12 = ThreefishEngine.rotlXor(jRotlXor9, 12, j25);
                long j26 = j24 + jRotlXor12;
                long jRotlXor13 = ThreefishEngine.rotlXor(jRotlXor12, 58, j26);
                long j27 = j25 + jRotlXor11;
                long jRotlXor14 = ThreefishEngine.rotlXor(jRotlXor11, 22, j27);
                long j28 = j26 + jRotlXor14;
                long jRotlXor15 = ThreefishEngine.rotlXor(jRotlXor14, 32, j28);
                long j29 = j27 + jRotlXor13;
                long jRotlXor16 = ThreefishEngine.rotlXor(jRotlXor13, 32, j29);
                j5 = j28 + jArr3[i4];
                j6 = jRotlXor16 + jArr3[i5] + jArr4[i6];
                j7 = j29 + jArr3[i7] + jArr4[i3 + 2];
                j8 = jRotlXor15 + jArr3[i2 + 4] + j20 + 1;
                i += 2;
            } while (i < 18);
            jArr2[0] = j5;
            jArr2[1] = j6;
            jArr2[2] = j7;
            jArr2[3] = j8;
        }
    }

    public static final class Threefish512Cipher extends ThreefishCipher {
        public Threefish512Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        @Override // org.bouncycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        public void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f14287t;
            int[] iArr = ThreefishEngine.MOD9;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j = jArr[0];
            long jXorRotr = jArr[1];
            long j2 = jArr[2];
            long jXorRotr2 = jArr[3];
            long j3 = jArr[4];
            long jXorRotr3 = jArr[5];
            long j4 = jArr[6];
            long jXorRotr4 = jArr[7];
            int i = 17;
            do {
                int i2 = iArr[i];
                int i3 = iArr2[i];
                int i4 = i2 + 1;
                long j5 = j - jArr3[i4];
                int i5 = i2 + 2;
                long j6 = jXorRotr - jArr3[i5];
                int i6 = i2 + 3;
                long j7 = j2 - jArr3[i6];
                int i7 = i2 + 4;
                long j8 = jXorRotr2 - jArr3[i7];
                int i8 = i2 + 5;
                long j9 = j3 - jArr3[i8];
                int i9 = i2 + 6;
                int i10 = i3 + 1;
                long j10 = jXorRotr3 - (jArr3[i9] + jArr4[i10]);
                int i11 = i2 + 7;
                long j11 = j4 - (jArr3[i11] + jArr4[i3 + 2]);
                long j12 = i;
                long j13 = jXorRotr4 - ((jArr3[i2 + 8] + j12) + 1);
                long jXorRotr5 = ThreefishEngine.xorRotr(j6, 8, j11);
                long j14 = j11 - jXorRotr5;
                long jXorRotr6 = ThreefishEngine.xorRotr(j13, 35, j5);
                long j15 = j5 - jXorRotr6;
                long jXorRotr7 = ThreefishEngine.xorRotr(j10, 56, j7);
                long j16 = j7 - jXorRotr7;
                long jXorRotr8 = ThreefishEngine.xorRotr(j8, 22, j9);
                long j17 = j9 - jXorRotr8;
                long jXorRotr9 = ThreefishEngine.xorRotr(jXorRotr5, 25, j17);
                long j18 = j17 - jXorRotr9;
                long jXorRotr10 = ThreefishEngine.xorRotr(jXorRotr8, 29, j14);
                long j19 = j14 - jXorRotr10;
                long jXorRotr11 = ThreefishEngine.xorRotr(jXorRotr7, 39, j15);
                long j20 = j15 - jXorRotr11;
                long jXorRotr12 = ThreefishEngine.xorRotr(jXorRotr6, 43, j16);
                long j21 = j16 - jXorRotr12;
                long jXorRotr13 = ThreefishEngine.xorRotr(jXorRotr9, 13, j21);
                long j22 = j21 - jXorRotr13;
                long jXorRotr14 = ThreefishEngine.xorRotr(jXorRotr12, 50, j18);
                long j23 = j18 - jXorRotr14;
                long jXorRotr15 = ThreefishEngine.xorRotr(jXorRotr11, 10, j19);
                long j24 = j19 - jXorRotr15;
                long jXorRotr16 = ThreefishEngine.xorRotr(jXorRotr10, 17, j20);
                long j25 = j20 - jXorRotr16;
                long jXorRotr17 = ThreefishEngine.xorRotr(jXorRotr13, 39, j25);
                long jXorRotr18 = ThreefishEngine.xorRotr(jXorRotr16, 30, j22);
                long jXorRotr19 = ThreefishEngine.xorRotr(jXorRotr15, 34, j23);
                long jXorRotr20 = ThreefishEngine.xorRotr(jXorRotr14, 24, j24);
                long j26 = (j25 - jXorRotr17) - jArr3[i2];
                long j27 = jXorRotr17 - jArr3[i4];
                long j28 = (j22 - jXorRotr18) - jArr3[i5];
                long j29 = jXorRotr18 - jArr3[i6];
                long j30 = (j23 - jXorRotr19) - jArr3[i7];
                long j31 = jXorRotr19 - (jArr3[i8] + jArr4[i3]);
                long j32 = (j24 - jXorRotr20) - (jArr3[i9] + jArr4[i10]);
                long j33 = jXorRotr20 - (jArr3[i11] + j12);
                long jXorRotr21 = ThreefishEngine.xorRotr(j27, 44, j32);
                long j34 = j32 - jXorRotr21;
                long jXorRotr22 = ThreefishEngine.xorRotr(j33, 9, j26);
                long j35 = j26 - jXorRotr22;
                long jXorRotr23 = ThreefishEngine.xorRotr(j31, 54, j28);
                long j36 = j28 - jXorRotr23;
                long jXorRotr24 = ThreefishEngine.xorRotr(j29, 56, j30);
                long j37 = j30 - jXorRotr24;
                long jXorRotr25 = ThreefishEngine.xorRotr(jXorRotr21, 17, j37);
                long j38 = j37 - jXorRotr25;
                long jXorRotr26 = ThreefishEngine.xorRotr(jXorRotr24, 49, j34);
                long j39 = j34 - jXorRotr26;
                long jXorRotr27 = ThreefishEngine.xorRotr(jXorRotr23, 36, j35);
                long j40 = j35 - jXorRotr27;
                long jXorRotr28 = ThreefishEngine.xorRotr(jXorRotr22, 39, j36);
                long j41 = j36 - jXorRotr28;
                long jXorRotr29 = ThreefishEngine.xorRotr(jXorRotr25, 33, j41);
                long j42 = j41 - jXorRotr29;
                long jXorRotr30 = ThreefishEngine.xorRotr(jXorRotr28, 27, j38);
                long j43 = j38 - jXorRotr30;
                long jXorRotr31 = ThreefishEngine.xorRotr(jXorRotr27, 14, j39);
                long j44 = j39 - jXorRotr31;
                long jXorRotr32 = ThreefishEngine.xorRotr(jXorRotr26, 42, j40);
                long j45 = j40 - jXorRotr32;
                jXorRotr = ThreefishEngine.xorRotr(jXorRotr29, 46, j45);
                j = j45 - jXorRotr;
                jXorRotr2 = ThreefishEngine.xorRotr(jXorRotr32, 36, j42);
                j2 = j42 - jXorRotr2;
                jXorRotr3 = ThreefishEngine.xorRotr(jXorRotr31, 19, j43);
                j3 = j43 - jXorRotr3;
                jXorRotr4 = ThreefishEngine.xorRotr(jXorRotr30, 37, j44);
                j4 = j44 - jXorRotr4;
                i -= 2;
            } while (i >= 1);
            long j46 = j - jArr3[0];
            long j47 = jXorRotr - jArr3[1];
            long j48 = j2 - jArr3[2];
            long j49 = jXorRotr2 - jArr3[3];
            long j50 = j3 - jArr3[4];
            long j51 = jXorRotr3 - (jArr3[5] + jArr4[0]);
            long j52 = j4 - (jArr3[6] + jArr4[1]);
            long j53 = jXorRotr4 - jArr3[7];
            jArr2[0] = j46;
            jArr2[1] = j47;
            jArr2[2] = j48;
            jArr2[3] = j49;
            jArr2[4] = j50;
            jArr2[5] = j51;
            jArr2[6] = j52;
            jArr2[7] = j53;
        }

        @Override // org.bouncycastle.crypto.engines.ThreefishEngine.ThreefishCipher
        public void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.f14287t;
            int[] iArr = ThreefishEngine.MOD9;
            int[] iArr2 = ThreefishEngine.MOD3;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            }
            if (jArr4.length != 5) {
                throw new IllegalArgumentException();
            }
            long j = jArr[0];
            long j2 = jArr[1];
            long j3 = jArr[2];
            long j4 = jArr[3];
            long j5 = jArr[4];
            long j6 = jArr[5];
            long j7 = jArr[6];
            long j8 = jArr[7];
            long j9 = j + jArr3[0];
            long j10 = j2 + jArr3[1];
            long j11 = j3 + jArr3[2];
            long j12 = j4 + jArr3[3];
            long j13 = j5 + jArr3[4];
            long j14 = j6 + jArr3[5] + jArr4[0];
            long j15 = j7 + jArr3[6] + jArr4[1];
            long j16 = j8 + jArr3[7];
            int i = 1;
            do {
                int i2 = iArr[i];
                int i3 = iArr2[i];
                long j17 = j9 + j10;
                long jRotlXor = ThreefishEngine.rotlXor(j10, 46, j17);
                long j18 = j11 + j12;
                long jRotlXor2 = ThreefishEngine.rotlXor(j12, 36, j18);
                long j19 = j13 + j14;
                long jRotlXor3 = ThreefishEngine.rotlXor(j14, 19, j19);
                long j20 = j15 + j16;
                long jRotlXor4 = ThreefishEngine.rotlXor(j16, 37, j20);
                long j21 = j18 + jRotlXor;
                long jRotlXor5 = ThreefishEngine.rotlXor(jRotlXor, 33, j21);
                long j22 = j19 + jRotlXor4;
                long jRotlXor6 = ThreefishEngine.rotlXor(jRotlXor4, 27, j22);
                long j23 = j20 + jRotlXor3;
                long jRotlXor7 = ThreefishEngine.rotlXor(jRotlXor3, 14, j23);
                long j24 = j17 + jRotlXor2;
                long jRotlXor8 = ThreefishEngine.rotlXor(jRotlXor2, 42, j24);
                long j25 = j22 + jRotlXor5;
                long jRotlXor9 = ThreefishEngine.rotlXor(jRotlXor5, 17, j25);
                long j26 = j23 + jRotlXor8;
                long jRotlXor10 = ThreefishEngine.rotlXor(jRotlXor8, 49, j26);
                long j27 = j24 + jRotlXor7;
                long jRotlXor11 = ThreefishEngine.rotlXor(jRotlXor7, 36, j27);
                long j28 = j21 + jRotlXor6;
                long jRotlXor12 = ThreefishEngine.rotlXor(jRotlXor6, 39, j28);
                long j29 = j26 + jRotlXor9;
                long jRotlXor13 = ThreefishEngine.rotlXor(jRotlXor9, 44, j29);
                long j30 = j27 + jRotlXor12;
                long jRotlXor14 = ThreefishEngine.rotlXor(jRotlXor12, 9, j30);
                long j31 = j28 + jRotlXor11;
                long jRotlXor15 = ThreefishEngine.rotlXor(jRotlXor11, 54, j31);
                long j32 = j25 + jRotlXor10;
                long jRotlXor16 = ThreefishEngine.rotlXor(jRotlXor10, 56, j32);
                long j33 = j30 + jArr3[i2];
                int i4 = i2 + 1;
                long j34 = jRotlXor13 + jArr3[i4];
                int i5 = i2 + 2;
                long j35 = j31 + jArr3[i5];
                int i6 = i2 + 3;
                long j36 = jRotlXor16 + jArr3[i6];
                int i7 = i2 + 4;
                long j37 = j32 + jArr3[i7];
                int i8 = i2 + 5;
                long j38 = jRotlXor15 + jArr3[i8] + jArr4[i3];
                int i9 = i2 + 6;
                int i10 = i3 + 1;
                long j39 = j29 + jArr3[i9] + jArr4[i10];
                int i11 = i2 + 7;
                long j40 = i;
                long j41 = jRotlXor14 + jArr3[i11] + j40;
                long j42 = j33 + j34;
                long jRotlXor17 = ThreefishEngine.rotlXor(j34, 39, j42);
                long j43 = j35 + j36;
                long jRotlXor18 = ThreefishEngine.rotlXor(j36, 30, j43);
                long j44 = j37 + j38;
                long jRotlXor19 = ThreefishEngine.rotlXor(j38, 34, j44);
                long j45 = j39 + j41;
                long jRotlXor20 = ThreefishEngine.rotlXor(j41, 24, j45);
                long j46 = j43 + jRotlXor17;
                long jRotlXor21 = ThreefishEngine.rotlXor(jRotlXor17, 13, j46);
                long j47 = j44 + jRotlXor20;
                long jRotlXor22 = ThreefishEngine.rotlXor(jRotlXor20, 50, j47);
                long j48 = j45 + jRotlXor19;
                long jRotlXor23 = ThreefishEngine.rotlXor(jRotlXor19, 10, j48);
                long j49 = j42 + jRotlXor18;
                long jRotlXor24 = ThreefishEngine.rotlXor(jRotlXor18, 17, j49);
                long j50 = j47 + jRotlXor21;
                long jRotlXor25 = ThreefishEngine.rotlXor(jRotlXor21, 25, j50);
                long j51 = j48 + jRotlXor24;
                long jRotlXor26 = ThreefishEngine.rotlXor(jRotlXor24, 29, j51);
                long j52 = j49 + jRotlXor23;
                long jRotlXor27 = ThreefishEngine.rotlXor(jRotlXor23, 39, j52);
                long j53 = j46 + jRotlXor22;
                long jRotlXor28 = ThreefishEngine.rotlXor(jRotlXor22, 43, j53);
                long j54 = j51 + jRotlXor25;
                long jRotlXor29 = ThreefishEngine.rotlXor(jRotlXor25, 8, j54);
                long j55 = j52 + jRotlXor28;
                long jRotlXor30 = ThreefishEngine.rotlXor(jRotlXor28, 35, j55);
                long j56 = j53 + jRotlXor27;
                long jRotlXor31 = ThreefishEngine.rotlXor(jRotlXor27, 56, j56);
                long j57 = j50 + jRotlXor26;
                long jRotlXor32 = ThreefishEngine.rotlXor(jRotlXor26, 22, j57);
                j9 = j55 + jArr3[i4];
                j10 = jRotlXor29 + jArr3[i5];
                j11 = j56 + jArr3[i6];
                j12 = jRotlXor32 + jArr3[i7];
                j13 = j57 + jArr3[i8];
                j14 = jRotlXor31 + jArr3[i9] + jArr4[i10];
                j15 = j54 + jArr3[i11] + jArr4[i3 + 2];
                j16 = jRotlXor30 + jArr3[i2 + 8] + j40 + 1;
                i += 2;
            } while (i < 18);
            jArr2[0] = j9;
            jArr2[1] = j10;
            jArr2[2] = j11;
            jArr2[3] = j12;
            jArr2[4] = j13;
            jArr2[5] = j14;
            jArr2[6] = j15;
            jArr2[7] = j16;
        }
    }

    public static abstract class ThreefishCipher {
        public final long[] kw;

        /* renamed from: t, reason: collision with root package name */
        public final long[] f14287t;

        public ThreefishCipher(long[] jArr, long[] jArr2) {
            this.kw = jArr;
            this.f14287t = jArr2;
        }

        public abstract void decryptBlock(long[] jArr, long[] jArr2);

        public abstract void encryptBlock(long[] jArr, long[] jArr2);
    }

    static {
        int[] iArr = new int[80];
        MOD9 = iArr;
        MOD17 = new int[iArr.length];
        MOD5 = new int[iArr.length];
        MOD3 = new int[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = MOD9;
            if (i >= iArr2.length) {
                return;
            }
            MOD17[i] = i % 17;
            iArr2[i] = i % 9;
            MOD5[i] = i % 5;
            MOD3[i] = i % 3;
            i++;
        }
    }

    public ThreefishEngine(int i) {
        ThreefishCipher threefish256Cipher;
        long[] jArr = new long[5];
        this.f14286t = jArr;
        int i2 = i / 8;
        this.blocksizeBytes = i2;
        int i3 = i2 / 8;
        this.blocksizeWords = i3;
        this.currentBlock = new long[i3];
        long[] jArr2 = new long[(i3 * 2) + 1];
        this.kw = jArr2;
        if (i == 256) {
            threefish256Cipher = new Threefish256Cipher(jArr2, jArr);
        } else if (i == 512) {
            threefish256Cipher = new Threefish512Cipher(jArr2, jArr);
        } else {
            if (i != 1024) {
                throw new IllegalArgumentException("Invalid blocksize - Threefish is defined with block size of 256, 512, or 1024 bits");
            }
            threefish256Cipher = new Threefish1024Cipher(jArr2, jArr);
        }
        this.cipher = threefish256Cipher;
    }

    public static long bytesToWord(byte[] bArr, int i) {
        if (i + 8 > bArr.length) {
            throw new IllegalArgumentException();
        }
        long j = (bArr[i] & 255) | ((bArr[r1] & 255) << 8) | ((bArr[r6] & 255) << 16);
        long j2 = j | ((bArr[r5] & 255) << 24);
        long j3 = j2 | ((bArr[r6] & 255) << 32);
        int i2 = i + 1 + 1 + 1 + 1 + 1 + 1;
        return ((bArr[i2 + 1] & 255) << 56) | j3 | ((bArr[r5] & 255) << 40) | ((bArr[i2] & 255) << 48);
    }

    public static long rotlXor(long j, int i, long j2) {
        return ((j >>> (-i)) | (j << i)) ^ j2;
    }

    private void setKey(long[] jArr) {
        if (jArr.length != this.blocksizeWords) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Threefish key must be same size as block (");
            sb.append(this.blocksizeWords);
            sb.append(" words)");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        long j = 2004413935125273122L;
        int i = 0;
        while (true) {
            int i2 = this.blocksizeWords;
            if (i >= i2) {
                long[] jArr2 = this.kw;
                jArr2[i2] = j;
                System.arraycopy(jArr2, 0, jArr2, i2 + 1, i2);
                return;
            } else {
                long[] jArr3 = this.kw;
                long j2 = jArr[i];
                jArr3[i] = j2;
                j ^= j2;
                i++;
            }
        }
    }

    private void setTweak(long[] jArr) {
        if (jArr.length != 2) {
            throw new IllegalArgumentException("Tweak must be 2 words.");
        }
        long[] jArr2 = this.f14286t;
        long j = jArr[0];
        jArr2[0] = j;
        long j2 = jArr[1];
        jArr2[1] = j2;
        jArr2[2] = j ^ j2;
        jArr2[3] = j;
        jArr2[4] = j2;
    }

    public static void wordToBytes(long j, byte[] bArr, int i) {
        if (i + 8 > bArr.length) {
            throw new IllegalArgumentException();
        }
        int i2 = i + 1;
        bArr[i] = (byte) j;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (j >> 8);
        int i4 = i3 + 1;
        bArr[i3] = (byte) (j >> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (j >> 24);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (j >> 32);
        int i7 = i6 + 1;
        bArr[i6] = (byte) (j >> 40);
        bArr[i7] = (byte) (j >> 48);
        bArr[i7 + 1] = (byte) (j >> 56);
    }

    public static long xorRotr(long j, int i, long j2) {
        long j3 = j ^ j2;
        return (j3 << (-i)) | (j3 >>> i);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Threefish-");
        sb.append(this.blocksizeBytes * 8);
        return StringBuilderCache.release(sb);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.blocksizeBytes;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        byte[] key;
        byte[] tweak;
        long[] jArr;
        long[] jArr2 = null;
        if (cipherParameters instanceof TweakableBlockCipherParameters) {
            TweakableBlockCipherParameters tweakableBlockCipherParameters = (TweakableBlockCipherParameters) cipherParameters;
            key = tweakableBlockCipherParameters.getKey().getKey();
            tweak = tweakableBlockCipherParameters.getTweak();
        } else {
            if (!(cipherParameters instanceof KeyParameter)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid parameter passed to Threefish init - ");
                sb.append(cipherParameters.getClass().getName());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            key = ((KeyParameter) cipherParameters).getKey();
            tweak = null;
        }
        if (key == null) {
            jArr = null;
        } else {
            if (key.length != this.blocksizeBytes) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Threefish key must be same size as block (");
                sb2.append(this.blocksizeBytes);
                sb2.append(" bytes)");
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
            int i = this.blocksizeWords;
            jArr = new long[i];
            for (int i2 = 0; i2 < i; i2++) {
                jArr[i2] = bytesToWord(key, i2 * 8);
            }
        }
        if (tweak != null) {
            if (tweak.length != 16) {
                throw new IllegalArgumentException("Threefish tweak must be 16 bytes");
            }
            jArr2 = new long[]{bytesToWord(tweak, 0), bytesToWord(tweak, 8)};
        }
        init(z, jArr, jArr2);
    }

    public void init(boolean z, long[] jArr, long[] jArr2) {
        this.forEncryption = z;
        if (jArr != null) {
            setKey(jArr);
        }
        if (jArr2 != null) {
            setTweak(jArr2);
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = this.blocksizeBytes;
        if (i + i3 > bArr.length) {
            throw new DataLengthException("Input buffer too short");
        }
        if (i3 + i2 > bArr2.length) {
            throw new OutputLengthException("Output buffer too short");
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.blocksizeBytes; i5 += 8) {
            this.currentBlock[i5 >> 3] = bytesToWord(bArr, i + i5);
        }
        long[] jArr = this.currentBlock;
        processBlock(jArr, jArr);
        while (true) {
            int i6 = this.blocksizeBytes;
            if (i4 >= i6) {
                return i6;
            }
            wordToBytes(this.currentBlock[i4 >> 3], bArr2, i2 + i4);
            i4 += 8;
        }
    }

    public int processBlock(long[] jArr, long[] jArr2) {
        long[] jArr3 = this.kw;
        int i = this.blocksizeWords;
        if (jArr3[i] == 0) {
            throw new IllegalStateException("Threefish engine not initialised");
        }
        if (jArr.length != i) {
            throw new DataLengthException("Input buffer too short");
        }
        if (jArr2.length != i) {
            throw new OutputLengthException("Output buffer too short");
        }
        if (this.forEncryption) {
            this.cipher.encryptBlock(jArr, jArr2);
        } else {
            this.cipher.decryptBlock(jArr, jArr2);
        }
        return this.blocksizeWords;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
