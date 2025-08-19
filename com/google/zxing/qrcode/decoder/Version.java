package com.google.zxing.qrcode.decoder;

import X.C1779910wJG;
import X.C1779930wJI;
import com.google.zxing.common.BitMatrix;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.camera.sdk.BuildConfig;

/* loaded from: classes30.dex */
public final class Version {
    public static final int[] LIZLLL = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final Version[] LJ = LIZIZ();
    public final int LIZ;
    public final C1779910wJG[] LIZIZ;
    public final int LIZJ;
    public final int[] alignmentPatternCenters;

    public int[] getAlignmentPatternCenters() {
        return this.alignmentPatternCenters;
    }

    public static Version[] LIZIZ() {
        return new Version[]{new Version(1, new int[0], new C1779910wJG(7, new C1779930wJI(1, 19)), new C1779910wJG(10, new C1779930wJI(1, 16)), new C1779910wJG(13, new C1779930wJI(1, 13)), new C1779910wJG(17, new C1779930wJI(1, 9))), new Version(2, new int[]{6, 18}, new C1779910wJG(10, new C1779930wJI(1, 34)), new C1779910wJG(16, new C1779930wJI(1, 28)), new C1779910wJG(22, new C1779930wJI(1, 22)), new C1779910wJG(28, new C1779930wJI(1, 16))), new Version(3, new int[]{6, 22}, new C1779910wJG(15, new C1779930wJI(1, 55)), new C1779910wJG(26, new C1779930wJI(1, 44)), new C1779910wJG(18, new C1779930wJI(2, 17)), new C1779910wJG(22, new C1779930wJI(2, 13))), new Version(4, new int[]{6, 26}, new C1779910wJG(20, new C1779930wJI(1, 80)), new C1779910wJG(18, new C1779930wJI(2, 32)), new C1779910wJG(26, new C1779930wJI(2, 24)), new C1779910wJG(16, new C1779930wJI(4, 9))), new Version(5, new int[]{6, 30}, new C1779910wJG(26, new C1779930wJI(1, 108)), new C1779910wJG(24, new C1779930wJI(2, 43)), new C1779910wJG(18, new C1779930wJI(2, 15), new C1779930wJI(2, 16)), new C1779910wJG(22, new C1779930wJI(2, 11), new C1779930wJI(2, 12))), new Version(6, new int[]{6, 34}, new C1779910wJG(18, new C1779930wJI(2, 68)), new C1779910wJG(16, new C1779930wJI(4, 27)), new C1779910wJG(24, new C1779930wJI(4, 19)), new C1779910wJG(28, new C1779930wJI(4, 15))), new Version(7, new int[]{6, 22, 38}, new C1779910wJG(20, new C1779930wJI(2, 78)), new C1779910wJG(18, new C1779930wJI(4, 31)), new C1779910wJG(18, new C1779930wJI(2, 14), new C1779930wJI(4, 15)), new C1779910wJG(26, new C1779930wJI(4, 13), new C1779930wJI(1, 14))), new Version(8, new int[]{6, 24, 42}, new C1779910wJG(24, new C1779930wJI(2, 97)), new C1779910wJG(22, new C1779930wJI(2, 38), new C1779930wJI(2, 39)), new C1779910wJG(22, new C1779930wJI(4, 18), new C1779930wJI(2, 19)), new C1779910wJG(26, new C1779930wJI(4, 14), new C1779930wJI(2, 15))), new Version(9, new int[]{6, 26, 46}, new C1779910wJG(30, new C1779930wJI(2, 116)), new C1779910wJG(22, new C1779930wJI(3, 36), new C1779930wJI(2, 37)), new C1779910wJG(20, new C1779930wJI(4, 16), new C1779930wJI(4, 17)), new C1779910wJG(24, new C1779930wJI(4, 12), new C1779930wJI(4, 13))), new Version(10, new int[]{6, 28, 50}, new C1779910wJG(18, new C1779930wJI(2, 68), new C1779930wJI(2, 69)), new C1779910wJG(26, new C1779930wJI(4, 43), new C1779930wJI(1, 44)), new C1779910wJG(24, new C1779930wJI(6, 19), new C1779930wJI(2, 20)), new C1779910wJG(28, new C1779930wJI(6, 15), new C1779930wJI(2, 16))), new Version(11, new int[]{6, 30, 54}, new C1779910wJG(20, new C1779930wJI(4, 81)), new C1779910wJG(30, new C1779930wJI(1, 50), new C1779930wJI(4, 51)), new C1779910wJG(28, new C1779930wJI(4, 22), new C1779930wJI(4, 23)), new C1779910wJG(24, new C1779930wJI(3, 12), new C1779930wJI(8, 13))), new Version(12, new int[]{6, 32, 58}, new C1779910wJG(24, new C1779930wJI(2, 92), new C1779930wJI(2, 93)), new C1779910wJG(22, new C1779930wJI(6, 36), new C1779930wJI(2, 37)), new C1779910wJG(26, new C1779930wJI(4, 20), new C1779930wJI(6, 21)), new C1779910wJG(28, new C1779930wJI(7, 14), new C1779930wJI(4, 15))), new Version(13, new int[]{6, 34, 62}, new C1779910wJG(26, new C1779930wJI(4, 107)), new C1779910wJG(22, new C1779930wJI(8, 37), new C1779930wJI(1, 38)), new C1779910wJG(24, new C1779930wJI(8, 20), new C1779930wJI(4, 21)), new C1779910wJG(22, new C1779930wJI(12, 11), new C1779930wJI(4, 12))), new Version(14, new int[]{6, 26, 46, 66}, new C1779910wJG(30, new C1779930wJI(3, 115), new C1779930wJI(1, 116)), new C1779910wJG(24, new C1779930wJI(4, 40), new C1779930wJI(5, 41)), new C1779910wJG(20, new C1779930wJI(11, 16), new C1779930wJI(5, 17)), new C1779910wJG(24, new C1779930wJI(11, 12), new C1779930wJI(5, 13))), new Version(15, new int[]{6, 26, 48, 70}, new C1779910wJG(22, new C1779930wJI(5, 87), new C1779930wJI(1, 88)), new C1779910wJG(24, new C1779930wJI(5, 41), new C1779930wJI(5, 42)), new C1779910wJG(30, new C1779930wJI(5, 24), new C1779930wJI(7, 25)), new C1779910wJG(24, new C1779930wJI(11, 12), new C1779930wJI(7, 13))), new Version(16, new int[]{6, 26, 50, 74}, new C1779910wJG(24, new C1779930wJI(5, 98), new C1779930wJI(1, 99)), new C1779910wJG(28, new C1779930wJI(7, 45), new C1779930wJI(3, 46)), new C1779910wJG(24, new C1779930wJI(15, 19), new C1779930wJI(2, 20)), new C1779910wJG(30, new C1779930wJI(3, 15), new C1779930wJI(13, 16))), new Version(17, new int[]{6, 30, 54, 78}, new C1779910wJG(28, new C1779930wJI(1, 107), new C1779930wJI(5, 108)), new C1779910wJG(28, new C1779930wJI(10, 46), new C1779930wJI(1, 47)), new C1779910wJG(28, new C1779930wJI(1, 22), new C1779930wJI(15, 23)), new C1779910wJG(28, new C1779930wJI(2, 14), new C1779930wJI(17, 15))), new Version(18, new int[]{6, 30, 56, 82}, new C1779910wJG(30, new C1779930wJI(5, 120), new C1779930wJI(1, BuildConfig.VERSION_CODE)), new C1779910wJG(26, new C1779930wJI(9, 43), new C1779930wJI(4, 44)), new C1779910wJG(28, new C1779930wJI(17, 22), new C1779930wJI(1, 23)), new C1779910wJG(28, new C1779930wJI(2, 14), new C1779930wJI(19, 15))), new Version(19, new int[]{6, 30, 58, 86}, new C1779910wJG(28, new C1779930wJI(3, 113), new C1779930wJI(4, 114)), new C1779910wJG(26, new C1779930wJI(3, 44), new C1779930wJI(11, 45)), new C1779910wJG(26, new C1779930wJI(17, 21), new C1779930wJI(4, 22)), new C1779910wJG(26, new C1779930wJI(9, 13), new C1779930wJI(16, 14))), new Version(20, new int[]{6, 34, 62, 90}, new C1779910wJG(28, new C1779930wJI(3, 107), new C1779930wJI(5, 108)), new C1779910wJG(26, new C1779930wJI(3, 41), new C1779930wJI(13, 42)), new C1779910wJG(30, new C1779930wJI(15, 24), new C1779930wJI(5, 25)), new C1779910wJG(28, new C1779930wJI(15, 15), new C1779930wJI(10, 16))), new Version(21, new int[]{6, 28, 50, 72, 94}, new C1779910wJG(28, new C1779930wJI(4, 116), new C1779930wJI(4, 117)), new C1779910wJG(26, new C1779930wJI(17, 42)), new C1779910wJG(28, new C1779930wJI(17, 22), new C1779930wJI(6, 23)), new C1779910wJG(30, new C1779930wJI(19, 16), new C1779930wJI(6, 17))), new Version(22, new int[]{6, 26, 50, 74, 98}, new C1779910wJG(28, new C1779930wJI(2, 111), new C1779930wJI(7, 112)), new C1779910wJG(28, new C1779930wJI(17, 46)), new C1779910wJG(30, new C1779930wJI(7, 24), new C1779930wJI(16, 25)), new C1779910wJG(24, new C1779930wJI(34, 13))), new Version(23, new int[]{6, 30, 54, 78, 102}, new C1779910wJG(30, new C1779930wJI(4, BuildConfig.VERSION_CODE), new C1779930wJI(5, 122)), new C1779910wJG(28, new C1779930wJI(4, 47), new C1779930wJI(14, 48)), new C1779910wJG(30, new C1779930wJI(11, 24), new C1779930wJI(14, 25)), new C1779910wJG(30, new C1779930wJI(16, 15), new C1779930wJI(14, 16))), new Version(24, new int[]{6, 28, 54, 80, 106}, new C1779910wJG(30, new C1779930wJI(6, 117), new C1779930wJI(4, 118)), new C1779910wJG(28, new C1779930wJI(6, 45), new C1779930wJI(14, 46)), new C1779910wJG(30, new C1779930wJI(11, 24), new C1779930wJI(16, 25)), new C1779910wJG(30, new C1779930wJI(30, 16), new C1779930wJI(2, 17))), new Version(25, new int[]{6, 32, 58, 84, 110}, new C1779910wJG(26, new C1779930wJI(8, 106), new C1779930wJI(4, 107)), new C1779910wJG(28, new C1779930wJI(8, 47), new C1779930wJI(13, 48)), new C1779910wJG(30, new C1779930wJI(7, 24), new C1779930wJI(22, 25)), new C1779910wJG(30, new C1779930wJI(22, 15), new C1779930wJI(13, 16))), new Version(26, new int[]{6, 30, 58, 86, 114}, new C1779910wJG(28, new C1779930wJI(10, 114), new C1779930wJI(2, 115)), new C1779910wJG(28, new C1779930wJI(19, 46), new C1779930wJI(4, 47)), new C1779910wJG(28, new C1779930wJI(28, 22), new C1779930wJI(6, 23)), new C1779910wJG(30, new C1779930wJI(33, 16), new C1779930wJI(4, 17))), new Version(27, new int[]{6, 34, 62, 90, 118}, new C1779910wJG(30, new C1779930wJI(8, 122), new C1779930wJI(4, 123)), new C1779910wJG(28, new C1779930wJI(22, 45), new C1779930wJI(3, 46)), new C1779910wJG(30, new C1779930wJI(8, 23), new C1779930wJI(26, 24)), new C1779910wJG(30, new C1779930wJI(12, 15), new C1779930wJI(28, 16))), new Version(28, new int[]{6, 26, 50, 74, 98, 122}, new C1779910wJG(30, new C1779930wJI(3, 117), new C1779930wJI(10, 118)), new C1779910wJG(28, new C1779930wJI(3, 45), new C1779930wJI(23, 46)), new C1779910wJG(30, new C1779930wJI(4, 24), new C1779930wJI(31, 25)), new C1779910wJG(30, new C1779930wJI(11, 15), new C1779930wJI(31, 16))), new Version(29, new int[]{6, 30, 54, 78, 102, 126}, new C1779910wJG(30, new C1779930wJI(7, 116), new C1779930wJI(7, 117)), new C1779910wJG(28, new C1779930wJI(21, 45), new C1779930wJI(7, 46)), new C1779910wJG(30, new C1779930wJI(1, 23), new C1779930wJI(37, 24)), new C1779910wJG(30, new C1779930wJI(19, 15), new C1779930wJI(26, 16))), new Version(30, new int[]{6, 26, 52, 78, 104, 130}, new C1779910wJG(30, new C1779930wJI(5, 115), new C1779930wJI(10, 116)), new C1779910wJG(28, new C1779930wJI(19, 47), new C1779930wJI(10, 48)), new C1779910wJG(30, new C1779930wJI(15, 24), new C1779930wJI(25, 25)), new C1779910wJG(30, new C1779930wJI(23, 15), new C1779930wJI(25, 16))), new Version(31, new int[]{6, 30, 56, 82, 108, 134}, new C1779910wJG(30, new C1779930wJI(13, 115), new C1779930wJI(3, 116)), new C1779910wJG(28, new C1779930wJI(2, 46), new C1779930wJI(29, 47)), new C1779910wJG(30, new C1779930wJI(42, 24), new C1779930wJI(1, 25)), new C1779910wJG(30, new C1779930wJI(23, 15), new C1779930wJI(28, 16))), new Version(32, new int[]{6, 34, 60, 86, 112, 138}, new C1779910wJG(30, new C1779930wJI(17, 115)), new C1779910wJG(28, new C1779930wJI(10, 46), new C1779930wJI(23, 47)), new C1779910wJG(30, new C1779930wJI(10, 24), new C1779930wJI(35, 25)), new C1779910wJG(30, new C1779930wJI(19, 15), new C1779930wJI(35, 16))), new Version(33, new int[]{6, 30, 58, 86, 114, 142}, new C1779910wJG(30, new C1779930wJI(17, 115), new C1779930wJI(1, 116)), new C1779910wJG(28, new C1779930wJI(14, 46), new C1779930wJI(21, 47)), new C1779910wJG(30, new C1779930wJI(29, 24), new C1779930wJI(19, 25)), new C1779910wJG(30, new C1779930wJI(11, 15), new C1779930wJI(46, 16))), new Version(34, new int[]{6, 34, 62, 90, 118, 146}, new C1779910wJG(30, new C1779930wJI(13, 115), new C1779930wJI(6, 116)), new C1779910wJG(28, new C1779930wJI(14, 46), new C1779930wJI(23, 47)), new C1779910wJG(30, new C1779930wJI(44, 24), new C1779930wJI(7, 25)), new C1779910wJG(30, new C1779930wJI(59, 16), new C1779930wJI(1, 17))), new Version(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new C1779910wJG(30, new C1779930wJI(12, BuildConfig.VERSION_CODE), new C1779930wJI(7, 122)), new C1779910wJG(28, new C1779930wJI(12, 47), new C1779930wJI(26, 48)), new C1779910wJG(30, new C1779930wJI(39, 24), new C1779930wJI(14, 25)), new C1779910wJG(30, new C1779930wJI(22, 15), new C1779930wJI(41, 16))), new Version(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new C1779910wJG(30, new C1779930wJI(6, BuildConfig.VERSION_CODE), new C1779930wJI(14, 122)), new C1779910wJG(28, new C1779930wJI(6, 47), new C1779930wJI(34, 48)), new C1779910wJG(30, new C1779930wJI(46, 24), new C1779930wJI(10, 25)), new C1779910wJG(30, new C1779930wJI(2, 15), new C1779930wJI(64, 16))), new Version(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new C1779910wJG(30, new C1779930wJI(17, 122), new C1779930wJI(4, 123)), new C1779910wJG(28, new C1779930wJI(29, 46), new C1779930wJI(14, 47)), new C1779910wJG(30, new C1779930wJI(49, 24), new C1779930wJI(10, 25)), new C1779910wJG(30, new C1779930wJI(24, 15), new C1779930wJI(46, 16))), new Version(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new C1779910wJG(30, new C1779930wJI(4, 122), new C1779930wJI(18, 123)), new C1779910wJG(28, new C1779930wJI(13, 46), new C1779930wJI(32, 47)), new C1779910wJG(30, new C1779930wJI(48, 24), new C1779930wJI(14, 25)), new C1779910wJG(30, new C1779930wJI(42, 15), new C1779930wJI(32, 16))), new Version(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new C1779910wJG(30, new C1779930wJI(20, 117), new C1779930wJI(4, 118)), new C1779910wJG(28, new C1779930wJI(40, 47), new C1779930wJI(7, 48)), new C1779910wJG(30, new C1779930wJI(43, 24), new C1779930wJI(22, 25)), new C1779910wJG(30, new C1779930wJI(10, 15), new C1779930wJI(67, 16))), new Version(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new C1779910wJG(30, new C1779930wJI(19, 118), new C1779930wJI(6, 119)), new C1779910wJG(28, new C1779930wJI(18, 47), new C1779930wJI(31, 48)), new C1779910wJG(30, new C1779930wJI(34, 24), new C1779930wJI(34, 25)), new C1779910wJG(30, new C1779930wJI(20, 15), new C1779930wJI(61, 16)))};
    }

    public final String toString() {
        return String.valueOf(this.LIZ);
    }

    public final BitMatrix LIZ() {
        int i = (this.LIZ * 4) + 17;
        BitMatrix bitMatrix = new BitMatrix(i, i);
        bitMatrix.LJIIIIZZ(0, 0, 9, 9);
        int i2 = i - 8;
        bitMatrix.LJIIIIZZ(i2, 0, 8, 9);
        bitMatrix.LJIIIIZZ(0, i2, 9, 8);
        int length = this.alignmentPatternCenters.length;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = this.alignmentPatternCenters[i3] - 2;
            for (int i5 = 0; i5 < length; i5++) {
                if ((i3 != 0 || (i5 != 0 && i5 != length - 1)) && (i3 != length - 1 || i5 != 0)) {
                    bitMatrix.LJIIIIZZ(this.alignmentPatternCenters[i5] - 2, i4, 5, 5);
                }
            }
        }
        int i6 = i - 17;
        bitMatrix.LJIIIIZZ(6, 9, 1, i6);
        bitMatrix.LJIIIIZZ(9, 6, i6, 1);
        if (this.LIZ > 6) {
            int i7 = i - 11;
            bitMatrix.LJIIIIZZ(i7, 0, 3, 6);
            bitMatrix.LJIIIIZZ(0, i7, 6, 3);
        }
        return bitMatrix;
    }

    public static Version LIZLLL(int i) {
        if (i > 0 && i <= 40) {
            return LJ[i - 1];
        }
        throw new IllegalArgumentException();
    }

    public static Version LIZJ(int i) {
        int i2 = UserPublishActiveness.INVALID_VALUE;
        int i3 = 0;
        int i4 = 0;
        do {
            int i5 = LIZLLL[i3];
            if (i5 == i) {
                return LIZLLL(i3 + 7);
            }
            int iBitCount = Integer.bitCount(i5 ^ i);
            if (iBitCount < i2) {
                i4 = i3 + 7;
                i2 = iBitCount;
            }
            i3++;
        } while (i3 < 34);
        if (i2 <= 3) {
            return LIZLLL(i4);
        }
        return null;
    }

    public Version(int i, int[] iArr, C1779910wJG... c1779910wJGArr) {
        this.LIZ = i;
        this.alignmentPatternCenters = iArr;
        this.LIZIZ = c1779910wJGArr;
        C1779910wJG c1779910wJG = c1779910wJGArr[0];
        int i2 = c1779910wJG.LIZ;
        int i3 = 0;
        for (C1779930wJI c1779930wJI : c1779910wJG.LIZIZ) {
            i3 += c1779930wJI.LIZ * (c1779930wJI.LIZIZ + i2);
        }
        this.LIZJ = i3;
    }
}
